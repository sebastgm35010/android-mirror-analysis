package com.google.android.exoplayer2.extractor.mp4;

import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.audio.Ac4Util;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ExtractorUtil;
import com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.metadata.mp4.SmtaMetadataEntry;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.AvcConfig;
import com.google.android.exoplayer2.video.ColorInfo;
import com.google.android.exoplayer2.video.DolbyVisionConfig;
import com.google.android.exoplayer2.video.HevcConfig;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class AtomParsers {
    private static final int MAX_GAPLESS_TRIM_SIZE_SAMPLES = 4;
    private static final String TAG = "AtomParsers";
    private static final int TYPE_clcp = 1668047728;
    private static final int TYPE_mdta = 1835299937;
    private static final int TYPE_meta = 1835365473;
    private static final int TYPE_nclc = 1852009571;
    private static final int TYPE_nclx = 1852009592;
    private static final int TYPE_sbtl = 1935832172;
    private static final int TYPE_soun = 1936684398;
    private static final int TYPE_subt = 1937072756;
    private static final int TYPE_text = 1952807028;
    private static final int TYPE_vide = 1986618469;
    private static final byte[] opusMagic = Util.getUtf8Bytes("OpusHead");

    private static final class ChunkIterator {
        private final ParsableByteArray chunkOffsets;
        private final boolean chunkOffsetsAreLongs;
        public int index;
        public final int length;
        private int nextSamplesPerChunkChangeIndex;
        public int numSamples;
        public long offset;
        private int remainingSamplesPerChunkChanges;
        private final ParsableByteArray stsc;

        public ChunkIterator(ParsableByteArray parsableByteArray, ParsableByteArray parsableByteArray2, boolean z6) throws ParserException {
            this.stsc = parsableByteArray;
            this.chunkOffsets = parsableByteArray2;
            this.chunkOffsetsAreLongs = z6;
            parsableByteArray2.setPosition(12);
            this.length = parsableByteArray2.readUnsignedIntToInt();
            parsableByteArray.setPosition(12);
            this.remainingSamplesPerChunkChanges = parsableByteArray.readUnsignedIntToInt();
            ExtractorUtil.checkContainerInput(parsableByteArray.readInt() == 1, "first_chunk must be 1");
            this.index = -1;
        }

        public boolean moveNext() {
            int i7 = this.index + 1;
            this.index = i7;
            if (i7 == this.length) {
                return false;
            }
            this.offset = this.chunkOffsetsAreLongs ? this.chunkOffsets.readUnsignedLongToLong() : this.chunkOffsets.readUnsignedInt();
            if (this.index == this.nextSamplesPerChunkChangeIndex) {
                this.numSamples = this.stsc.readUnsignedIntToInt();
                this.stsc.skipBytes(4);
                int i8 = this.remainingSamplesPerChunkChanges - 1;
                this.remainingSamplesPerChunkChanges = i8;
                this.nextSamplesPerChunkChangeIndex = i8 > 0 ? this.stsc.readUnsignedIntToInt() - 1 : -1;
            }
            return true;
        }
    }

    private static final class EsdsData {
        private final int bitrate;
        private final byte[] initializationData;
        private final String mimeType;
        private final int peakBitrate;

        public EsdsData(String str, byte[] bArr, int i7, int i8) {
            this.mimeType = str;
            this.initializationData = bArr;
            this.bitrate = i7;
            this.peakBitrate = i8;
        }
    }

    private interface SampleSizeBox {
        int getFixedSampleSize();

        int getSampleCount();

        int readNextSampleSize();
    }

    private static final class StsdData {
        public static final int STSD_HEADER_SIZE = 8;

        @Nullable
        public Format format;
        public int nalUnitLengthFieldLength;
        public int requiredSampleTransformation = 0;
        public final TrackEncryptionBox[] trackEncryptionBoxes;

        public StsdData(int i7) {
            this.trackEncryptionBoxes = new TrackEncryptionBox[i7];
        }
    }

    static final class StszSampleSizeBox implements SampleSizeBox {
        private final ParsableByteArray data;
        private final int fixedSampleSize;
        private final int sampleCount;

        public StszSampleSizeBox(Atom.LeafAtom leafAtom, Format format) {
            ParsableByteArray parsableByteArray = leafAtom.data;
            this.data = parsableByteArray;
            parsableByteArray.setPosition(12);
            int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
            if (MimeTypes.AUDIO_RAW.equals(format.sampleMimeType)) {
                int pcmFrameSize = Util.getPcmFrameSize(format.pcmEncoding, format.channelCount);
                if (unsignedIntToInt == 0 || unsignedIntToInt % pcmFrameSize != 0) {
                    Log.w(AtomParsers.TAG, "Audio sample size mismatch. stsd sample size: " + pcmFrameSize + ", stsz sample size: " + unsignedIntToInt);
                    unsignedIntToInt = pcmFrameSize;
                }
            }
            this.fixedSampleSize = unsignedIntToInt == 0 ? -1 : unsignedIntToInt;
            this.sampleCount = parsableByteArray.readUnsignedIntToInt();
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int getFixedSampleSize() {
            return this.fixedSampleSize;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int getSampleCount() {
            return this.sampleCount;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int readNextSampleSize() {
            int i7 = this.fixedSampleSize;
            return i7 == -1 ? this.data.readUnsignedIntToInt() : i7;
        }
    }

    static final class Stz2SampleSizeBox implements SampleSizeBox {
        private int currentByte;
        private final ParsableByteArray data;
        private final int fieldSize;
        private final int sampleCount;
        private int sampleIndex;

        public Stz2SampleSizeBox(Atom.LeafAtom leafAtom) {
            ParsableByteArray parsableByteArray = leafAtom.data;
            this.data = parsableByteArray;
            parsableByteArray.setPosition(12);
            this.fieldSize = parsableByteArray.readUnsignedIntToInt() & 255;
            this.sampleCount = parsableByteArray.readUnsignedIntToInt();
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int getFixedSampleSize() {
            return -1;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int getSampleCount() {
            return this.sampleCount;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int readNextSampleSize() {
            int i7 = this.fieldSize;
            if (i7 == 8) {
                return this.data.readUnsignedByte();
            }
            if (i7 == 16) {
                return this.data.readUnsignedShort();
            }
            int i8 = this.sampleIndex;
            this.sampleIndex = i8 + 1;
            if (i8 % 2 != 0) {
                return this.currentByte & 15;
            }
            int unsignedByte = this.data.readUnsignedByte();
            this.currentByte = unsignedByte;
            return (unsignedByte & PsExtractor.VIDEO_STREAM_MASK) >> 4;
        }
    }

    private static final class TkhdData {
        private final long duration;
        private final int id;
        private final int rotationDegrees;

        public TkhdData(int i7, long j7, int i8) {
            this.id = i7;
            this.duration = j7;
            this.rotationDegrees = i8;
        }
    }

    private AtomParsers() {
    }

    private static ByteBuffer allocateHdrStaticInfo() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    private static boolean canApplyEditWithGaplessInfo(long[] jArr, long j7, long j8, long j9) {
        int length = jArr.length - 1;
        return jArr[0] <= j8 && j8 < jArr[Util.constrainValue(4, 0, length)] && jArr[Util.constrainValue(jArr.length - 4, 0, length)] < j9 && j9 <= j7;
    }

    private static int findBoxPosition(ParsableByteArray parsableByteArray, int i7, int i8, int i9) throws ParserException {
        int position = parsableByteArray.getPosition();
        ExtractorUtil.checkContainerInput(position >= i8, null);
        while (position - i8 < i9) {
            parsableByteArray.setPosition(position);
            int i10 = parsableByteArray.readInt();
            ExtractorUtil.checkContainerInput(i10 > 0, "childAtomSize must be positive");
            if (parsableByteArray.readInt() == i7) {
                return position;
            }
            position += i10;
        }
        return -1;
    }

    private static int getTrackTypeForHdlr(int i7) {
        if (i7 == TYPE_soun) {
            return 1;
        }
        if (i7 == TYPE_vide) {
            return 2;
        }
        if (i7 == TYPE_text || i7 == TYPE_sbtl || i7 == TYPE_subt || i7 == TYPE_clcp) {
            return 3;
        }
        return i7 == 1835365473 ? 5 : -1;
    }

    public static void maybeSkipRemainingMetaAtomHeaderBytes(ParsableByteArray parsableByteArray) {
        int position = parsableByteArray.getPosition();
        parsableByteArray.skipBytes(4);
        if (parsableByteArray.readInt() != 1751411826) {
            position += 4;
        }
        parsableByteArray.setPosition(position);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0166  */
    /* JADX WARN: Code duplicated, block: B:102:0x016f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0171  */
    /* JADX WARN: Code duplicated, block: B:106:0x0180  */
    /* JADX WARN: Code duplicated, block: B:110:0x019c  */
    /* JADX WARN: Code duplicated, block: B:115:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:147:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:149:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:151:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:153:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:155:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:171:0x0303 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x0303 A[SYNTHETIC] */
    private static void parseAudioSampleEntry(ParsableByteArray parsableByteArray, int i7, int i8, int i9, int i10, String str, boolean z6, @Nullable DrmInitData drmInitData, StsdData stsdData, int i11) throws ParserException {
        int unsignedShort;
        int unsignedFixedPoint1616;
        int i12;
        int unsignedIntToInt;
        String str2;
        String str3;
        int i13;
        String str4;
        EsdsData esdsFromParent;
        String str5;
        List<byte[]> listOf;
        int i14;
        boolean z7;
        int i15;
        char c7;
        int iFindBoxPosition;
        byte[] bArr;
        int i16 = i8;
        int i17 = i9;
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        parsableByteArray.setPosition(i16 + 16);
        if (z6) {
            unsignedShort = parsableByteArray.readUnsignedShort();
            parsableByteArray.skipBytes(6);
        } else {
            parsableByteArray.skipBytes(8);
            unsignedShort = 0;
        }
        if (unsignedShort == 0 || unsignedShort == 1) {
            int unsignedShort2 = parsableByteArray.readUnsignedShort();
            parsableByteArray.skipBytes(6);
            unsignedFixedPoint1616 = parsableByteArray.readUnsignedFixedPoint1616();
            parsableByteArray.setPosition(parsableByteArray.getPosition() - 4);
            i12 = parsableByteArray.readInt();
            if (unsignedShort == 1) {
                parsableByteArray.skipBytes(16);
            }
            unsignedIntToInt = unsignedShort2;
        } else {
            if (unsignedShort != 2) {
                return;
            }
            parsableByteArray.skipBytes(16);
            unsignedFixedPoint1616 = (int) Math.round(parsableByteArray.readDouble());
            unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
            parsableByteArray.skipBytes(20);
            i12 = 0;
        }
        int position = parsableByteArray.getPosition();
        int iIntValue = i7;
        if (iIntValue == 1701733217) {
            Pair<Integer, TrackEncryptionBox> sampleEntryEncryptionData = parseSampleEntryEncryptionData(parsableByteArray, i16, i17);
            if (sampleEntryEncryptionData != null) {
                iIntValue = ((Integer) sampleEntryEncryptionData.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((TrackEncryptionBox) sampleEntryEncryptionData.second).schemeType);
                stsdData.trackEncryptionBoxes[i11] = (TrackEncryptionBox) sampleEntryEncryptionData.second;
            }
            parsableByteArray.setPosition(position);
        }
        if (iIntValue == 1633889587) {
            str2 = MimeTypes.AUDIO_AC3;
        } else if (iIntValue == 1700998451) {
            str2 = MimeTypes.AUDIO_E_AC3;
        } else if (iIntValue == 1633889588) {
            str2 = MimeTypes.AUDIO_AC4;
        } else if (iIntValue == 1685353315) {
            str2 = MimeTypes.AUDIO_DTS;
        } else if (iIntValue == 1685353320 || iIntValue == 1685353324) {
            str2 = MimeTypes.AUDIO_DTS_HD;
        } else if (iIntValue == 1685353317) {
            str2 = MimeTypes.AUDIO_DTS_EXPRESS;
        } else if (iIntValue == 1685353336) {
            str2 = MimeTypes.AUDIO_DTS_X;
        } else if (iIntValue == 1935764850) {
            str2 = MimeTypes.AUDIO_AMR_NB;
        } else {
            if (iIntValue != 1935767394) {
                str3 = MimeTypes.AUDIO_RAW;
                if (iIntValue == 1819304813 || iIntValue == 1936684916) {
                    i13 = 2;
                } else if (iIntValue == 1953984371) {
                    i13 = 268435456;
                } else if (iIntValue == 778924082 || iIntValue == 778924083) {
                    str2 = MimeTypes.AUDIO_MPEG;
                } else if (iIntValue == 1835557169) {
                    str2 = MimeTypes.AUDIO_MPEGH_MHA1;
                } else if (iIntValue == 1835560241) {
                    str2 = MimeTypes.AUDIO_MPEGH_MHM1;
                } else if (iIntValue == 1634492771) {
                    str2 = MimeTypes.AUDIO_ALAC;
                } else if (iIntValue == 1634492791) {
                    str2 = MimeTypes.AUDIO_ALAW;
                } else if (iIntValue == 1970037111) {
                    str2 = MimeTypes.AUDIO_MLAW;
                } else if (iIntValue == 1332770163) {
                    str2 = MimeTypes.AUDIO_OPUS;
                } else if (iIntValue == 1716281667) {
                    str2 = MimeTypes.AUDIO_FLAC;
                } else if (iIntValue == 1835823201) {
                    str2 = MimeTypes.AUDIO_TRUEHD;
                } else {
                    i13 = -1;
                    str3 = null;
                }
                str4 = str3;
                esdsFromParent = null;
                str5 = null;
                listOf = null;
                while (position - i16 < i17) {
                    parsableByteArray.setPosition(position);
                    i14 = parsableByteArray.readInt();
                    if (i14 > 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    ExtractorUtil.checkContainerInput(z7, "childAtomSize must be positive");
                    i15 = parsableByteArray.readInt();
                    if (i15 == 1835557187) {
                        int i18 = i14 - 13;
                        byte[] bArr2 = new byte[i18];
                        parsableByteArray.setPosition(position + 13);
                        parsableByteArray.readBytes(bArr2, 0, i18);
                        listOf = ImmutableList.of(bArr2);
                    } else {
                        if (i15 != 1702061171 || (z6 && i15 == 2002876005)) {
                            c7 = 24931;
                            if (i15 == 1702061171) {
                                iFindBoxPosition = position;
                            } else {
                                iFindBoxPosition = findBoxPosition(parsableByteArray, Atom.TYPE_esds, position, i14);
                            }
                            if (iFindBoxPosition != -1) {
                                esdsFromParent = parseEsdsFromParent(parsableByteArray, iFindBoxPosition);
                                str4 = esdsFromParent.mimeType;
                                bArr = esdsFromParent.initializationData;
                                if (bArr != null) {
                                    if (MimeTypes.AUDIO_AAC.equals(str4)) {
                                        AacUtil.Config audioSpecificConfig = AacUtil.parseAudioSpecificConfig(bArr);
                                        unsignedFixedPoint1616 = audioSpecificConfig.sampleRateHz;
                                        unsignedIntToInt = audioSpecificConfig.channelCount;
                                        str5 = audioSpecificConfig.codecs;
                                    }
                                    listOf = ImmutableList.of(bArr);
                                }
                            }
                        } else {
                            if (i15 == 1684103987) {
                                parsableByteArray.setPosition(position + 8);
                                stsdData.format = Ac3Util.parseAc3AnnexFFormat(parsableByteArray, Integer.toString(i10), str, drmInitDataCopyWithSchemeType);
                            } else if (i15 == 1684366131) {
                                parsableByteArray.setPosition(position + 8);
                                stsdData.format = Ac3Util.parseEAc3AnnexFFormat(parsableByteArray, Integer.toString(i10), str, drmInitDataCopyWithSchemeType);
                            } else if (i15 == 1684103988) {
                                parsableByteArray.setPosition(position + 8);
                                stsdData.format = Ac4Util.parseAc4AnnexEFormat(parsableByteArray, Integer.toString(i10), str, drmInitDataCopyWithSchemeType);
                            } else if (i15 == 1684892784) {
                                if (i12 <= 0) {
                                    throw ParserException.createForMalformedContainer("Invalid sample rate for Dolby TrueHD MLP stream: " + i12, null);
                                }
                                unsignedFixedPoint1616 = i12;
                                unsignedIntToInt = 2;
                                c7 = 24931;
                            } else if (i15 == 1684305011) {
                                stsdData.format = new Format.Builder().setId(i10).setSampleMimeType(str4).setChannelCount(unsignedIntToInt).setSampleRate(unsignedFixedPoint1616).setDrmInitData(drmInitDataCopyWithSchemeType).setLanguage(str).build();
                            } else if (i15 == 1682927731) {
                                int i19 = i14 - 8;
                                byte[] bArr3 = opusMagic;
                                byte[] bArrCopyOf = Arrays.copyOf(bArr3, bArr3.length + i19);
                                parsableByteArray.setPosition(position + 8);
                                parsableByteArray.readBytes(bArrCopyOf, bArr3.length, i19);
                                listOf = OpusUtil.buildInitializationData(bArrCopyOf);
                            } else if (i15 == 1684425825) {
                                byte[] bArr4 = new byte[i14 - 8];
                                bArr4[0] = 102;
                                bArr4[1] = 76;
                                bArr4[2] = 97;
                                bArr4[3] = 67;
                                parsableByteArray.setPosition(position + 12);
                                parsableByteArray.readBytes(bArr4, 4, i14 - 12);
                                listOf = ImmutableList.of(bArr4);
                                c7 = 24931;
                            } else if (i15 == 1634492771) {
                                int i20 = i14 - 12;
                                byte[] bArr5 = new byte[i20];
                                parsableByteArray.setPosition(position + 12);
                                parsableByteArray.readBytes(bArr5, 0, i20);
                                Pair<Integer, Integer> alacAudioSpecificConfig = CodecSpecificDataUtil.parseAlacAudioSpecificConfig(bArr5);
                                int iIntValue2 = ((Integer) alacAudioSpecificConfig.first).intValue();
                                int iIntValue3 = ((Integer) alacAudioSpecificConfig.second).intValue();
                                listOf = ImmutableList.of(bArr5);
                                c7 = 24931;
                                unsignedIntToInt = iIntValue3;
                                unsignedFixedPoint1616 = iIntValue2;
                            } else {
                                c7 = 24931;
                            }
                            c7 = 24931;
                        }
                        position += i14;
                        i16 = i8;
                        i17 = i9;
                    }
                    c7 = 24931;
                    position += i14;
                    i16 = i8;
                    i17 = i9;
                }
                if (stsdData.format == null || str4 == null) {
                }
                Format.Builder language = new Format.Builder().setId(i10).setSampleMimeType(str4).setCodecs(str5).setChannelCount(unsignedIntToInt).setSampleRate(unsignedFixedPoint1616).setPcmEncoding(i13).setInitializationData(listOf).setDrmInitData(drmInitDataCopyWithSchemeType).setLanguage(str);
                if (esdsFromParent != null) {
                    language.setAverageBitrate(esdsFromParent.bitrate).setPeakBitrate(esdsFromParent.peakBitrate);
                }
                stsdData.format = language.build();
                return;
            }
            str2 = MimeTypes.AUDIO_AMR_WB;
        }
        str3 = str2;
        i13 = -1;
        str4 = str3;
        esdsFromParent = null;
        str5 = null;
        listOf = null;
        while (position - i16 < i17) {
            parsableByteArray.setPosition(position);
            i14 = parsableByteArray.readInt();
            if (i14 > 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            ExtractorUtil.checkContainerInput(z7, "childAtomSize must be positive");
            i15 = parsableByteArray.readInt();
            if (i15 == 1835557187) {
                int i110 = i14 - 13;
                byte[] bArr6 = new byte[i110];
                parsableByteArray.setPosition(position + 13);
                parsableByteArray.readBytes(bArr6, 0, i110);
                listOf = ImmutableList.of(bArr6);
            } else {
                if (i15 != 1702061171) {
                    c7 = 24931;
                    if (i15 == 1702061171) {
                        iFindBoxPosition = position;
                    } else {
                        iFindBoxPosition = findBoxPosition(parsableByteArray, Atom.TYPE_esds, position, i14);
                    }
                    if (iFindBoxPosition != -1) {
                        esdsFromParent = parseEsdsFromParent(parsableByteArray, iFindBoxPosition);
                        str4 = esdsFromParent.mimeType;
                        bArr = esdsFromParent.initializationData;
                        if (bArr != null) {
                            if (MimeTypes.AUDIO_AAC.equals(str4)) {
                                AacUtil.Config audioSpecificConfig2 = AacUtil.parseAudioSpecificConfig(bArr);
                                unsignedFixedPoint1616 = audioSpecificConfig2.sampleRateHz;
                                unsignedIntToInt = audioSpecificConfig2.channelCount;
                                str5 = audioSpecificConfig2.codecs;
                            }
                            listOf = ImmutableList.of(bArr);
                        }
                    }
                } else {
                    c7 = 24931;
                    if (i15 == 1702061171) {
                        iFindBoxPosition = position;
                    } else {
                        iFindBoxPosition = findBoxPosition(parsableByteArray, Atom.TYPE_esds, position, i14);
                    }
                    if (iFindBoxPosition != -1) {
                        esdsFromParent = parseEsdsFromParent(parsableByteArray, iFindBoxPosition);
                        str4 = esdsFromParent.mimeType;
                        bArr = esdsFromParent.initializationData;
                        if (bArr != null) {
                            if (MimeTypes.AUDIO_AAC.equals(str4)) {
                                AacUtil.Config audioSpecificConfig3 = AacUtil.parseAudioSpecificConfig(bArr);
                                unsignedFixedPoint1616 = audioSpecificConfig3.sampleRateHz;
                                unsignedIntToInt = audioSpecificConfig3.channelCount;
                                str5 = audioSpecificConfig3.codecs;
                            }
                            listOf = ImmutableList.of(bArr);
                        }
                    }
                }
                position += i14;
                i16 = i8;
                i17 = i9;
            }
            c7 = 24931;
            position += i14;
            i16 = i8;
            i17 = i9;
        }
        if (stsdData.format == null) {
        }
    }

    @Nullable
    static Pair<Integer, TrackEncryptionBox> parseCommonEncryptionSinfFromParent(ParsableByteArray parsableByteArray, int i7, int i8) throws ParserException {
        int i9 = i7 + 8;
        int i10 = -1;
        int i11 = 0;
        String string = null;
        Integer numValueOf = null;
        while (i9 - i7 < i8) {
            parsableByteArray.setPosition(i9);
            int i12 = parsableByteArray.readInt();
            int i13 = parsableByteArray.readInt();
            if (i13 == 1718775137) {
                numValueOf = Integer.valueOf(parsableByteArray.readInt());
            } else if (i13 == 1935894637) {
                parsableByteArray.skipBytes(4);
                string = parsableByteArray.readString(4);
            } else if (i13 == 1935894633) {
                i10 = i9;
                i11 = i12;
            }
            i9 += i12;
        }
        if (!C.CENC_TYPE_cenc.equals(string) && !C.CENC_TYPE_cbc1.equals(string) && !C.CENC_TYPE_cens.equals(string) && !C.CENC_TYPE_cbcs.equals(string)) {
            return null;
        }
        ExtractorUtil.checkContainerInput(numValueOf != null, "frma atom is mandatory");
        ExtractorUtil.checkContainerInput(i10 != -1, "schi atom is mandatory");
        TrackEncryptionBox schiFromParent = parseSchiFromParent(parsableByteArray, i10, i11, string);
        ExtractorUtil.checkContainerInput(schiFromParent != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, (TrackEncryptionBox) Util.castNonNull(schiFromParent));
    }

    @Nullable
    private static Pair<long[], long[]> parseEdts(Atom.ContainerAtom containerAtom) {
        Atom.LeafAtom leafAtomOfType = containerAtom.getLeafAtomOfType(Atom.TYPE_elst);
        if (leafAtomOfType == null) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafAtomOfType.data;
        parsableByteArray.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        long[] jArr = new long[unsignedIntToInt];
        long[] jArr2 = new long[unsignedIntToInt];
        for (int i7 = 0; i7 < unsignedIntToInt; i7++) {
            jArr[i7] = fullAtomVersion == 1 ? parsableByteArray.readUnsignedLongToLong() : parsableByteArray.readUnsignedInt();
            jArr2[i7] = fullAtomVersion == 1 ? parsableByteArray.readLong() : parsableByteArray.readInt();
            if (parsableByteArray.readShort() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            parsableByteArray.skipBytes(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static EsdsData parseEsdsFromParent(ParsableByteArray parsableByteArray, int i7) {
        parsableByteArray.setPosition(i7 + 12);
        parsableByteArray.skipBytes(1);
        parseExpandableClassSize(parsableByteArray);
        parsableByteArray.skipBytes(2);
        int unsignedByte = parsableByteArray.readUnsignedByte();
        if ((unsignedByte & 128) != 0) {
            parsableByteArray.skipBytes(2);
        }
        if ((unsignedByte & 64) != 0) {
            parsableByteArray.skipBytes(parsableByteArray.readUnsignedShort());
        }
        if ((unsignedByte & 32) != 0) {
            parsableByteArray.skipBytes(2);
        }
        parsableByteArray.skipBytes(1);
        parseExpandableClassSize(parsableByteArray);
        String mimeTypeFromMp4ObjectType = MimeTypes.getMimeTypeFromMp4ObjectType(parsableByteArray.readUnsignedByte());
        if (MimeTypes.AUDIO_MPEG.equals(mimeTypeFromMp4ObjectType) || MimeTypes.AUDIO_DTS.equals(mimeTypeFromMp4ObjectType) || MimeTypes.AUDIO_DTS_HD.equals(mimeTypeFromMp4ObjectType)) {
            return new EsdsData(mimeTypeFromMp4ObjectType, null, -1, -1);
        }
        parsableByteArray.skipBytes(4);
        int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        int unsignedIntToInt2 = parsableByteArray.readUnsignedIntToInt();
        parsableByteArray.skipBytes(1);
        int expandableClassSize = parseExpandableClassSize(parsableByteArray);
        byte[] bArr = new byte[expandableClassSize];
        parsableByteArray.readBytes(bArr, 0, expandableClassSize);
        if (unsignedIntToInt2 <= 0) {
            unsignedIntToInt2 = -1;
        }
        return new EsdsData(mimeTypeFromMp4ObjectType, bArr, unsignedIntToInt2, unsignedIntToInt > 0 ? unsignedIntToInt : -1);
    }

    private static int parseExpandableClassSize(ParsableByteArray parsableByteArray) {
        int unsignedByte = parsableByteArray.readUnsignedByte();
        int i7 = unsignedByte & 127;
        while ((unsignedByte & 128) == 128) {
            unsignedByte = parsableByteArray.readUnsignedByte();
            i7 = (i7 << 7) | (unsignedByte & 127);
        }
        return i7;
    }

    private static int parseHdlr(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(16);
        return parsableByteArray.readInt();
    }

    @Nullable
    private static Metadata parseIlst(ParsableByteArray parsableByteArray, int i7) {
        parsableByteArray.skipBytes(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray.getPosition() < i7) {
            Metadata.Entry ilstElement = MetadataUtil.parseIlstElement(parsableByteArray);
            if (ilstElement != null) {
                arrayList.add(ilstElement);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static Pair<Long, String> parseMdhd(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        parsableByteArray.skipBytes(fullAtomVersion == 0 ? 8 : 16);
        long unsignedInt = parsableByteArray.readUnsignedInt();
        parsableByteArray.skipBytes(fullAtomVersion == 0 ? 4 : 8);
        int unsignedShort = parsableByteArray.readUnsignedShort();
        return Pair.create(Long.valueOf(unsignedInt), "" + ((char) (((unsignedShort >> 10) & 31) + 96)) + ((char) (((unsignedShort >> 5) & 31) + 96)) + ((char) ((unsignedShort & 31) + 96)));
    }

    @Nullable
    public static Metadata parseMdtaFromMeta(Atom.ContainerAtom containerAtom) {
        Atom.LeafAtom leafAtomOfType = containerAtom.getLeafAtomOfType(Atom.TYPE_hdlr);
        Atom.LeafAtom leafAtomOfType2 = containerAtom.getLeafAtomOfType(Atom.TYPE_keys);
        Atom.LeafAtom leafAtomOfType3 = containerAtom.getLeafAtomOfType(Atom.TYPE_ilst);
        if (leafAtomOfType == null || leafAtomOfType2 == null || leafAtomOfType3 == null || parseHdlr(leafAtomOfType.data) != TYPE_mdta) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafAtomOfType2.data;
        parsableByteArray.setPosition(12);
        int i7 = parsableByteArray.readInt();
        String[] strArr = new String[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            int i9 = parsableByteArray.readInt();
            parsableByteArray.skipBytes(4);
            strArr[i8] = parsableByteArray.readString(i9 - 8);
        }
        ParsableByteArray parsableByteArray2 = leafAtomOfType3.data;
        parsableByteArray2.setPosition(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray2.bytesLeft() > 8) {
            int position = parsableByteArray2.getPosition();
            int i10 = parsableByteArray2.readInt();
            int i11 = parsableByteArray2.readInt() - 1;
            if (i11 < 0 || i11 >= i7) {
                Log.w(TAG, "Skipped metadata with unknown key index: " + i11);
            } else {
                MdtaMetadataEntry mdtaMetadataEntryFromIlst = MetadataUtil.parseMdtaMetadataEntryFromIlst(parsableByteArray2, position + i10, strArr[i11]);
                if (mdtaMetadataEntryFromIlst != null) {
                    arrayList.add(mdtaMetadataEntryFromIlst);
                }
            }
            parsableByteArray2.setPosition(position + i10);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static void parseMetaDataSampleEntry(ParsableByteArray parsableByteArray, int i7, int i8, int i9, StsdData stsdData) {
        parsableByteArray.setPosition(i8 + 16);
        if (i7 == 1835365492) {
            parsableByteArray.readNullTerminatedString();
            String nullTerminatedString = parsableByteArray.readNullTerminatedString();
            if (nullTerminatedString != null) {
                stsdData.format = new Format.Builder().setId(i9).setSampleMimeType(nullTerminatedString).build();
            }
        }
    }

    private static long parseMvhd(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        parsableByteArray.skipBytes(Atom.parseFullAtomVersion(parsableByteArray.readInt()) != 0 ? 16 : 8);
        return parsableByteArray.readUnsignedInt();
    }

    private static float parsePaspFromParent(ParsableByteArray parsableByteArray, int i7) {
        parsableByteArray.setPosition(i7 + 8);
        return parsableByteArray.readUnsignedIntToInt() / parsableByteArray.readUnsignedIntToInt();
    }

    @Nullable
    private static byte[] parseProjFromParent(ParsableByteArray parsableByteArray, int i7, int i8) {
        int i9 = i7 + 8;
        while (i9 - i7 < i8) {
            parsableByteArray.setPosition(i9);
            int i10 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1886547818) {
                return Arrays.copyOfRange(parsableByteArray.getData(), i9, i10 + i9);
            }
            i9 += i10;
        }
        return null;
    }

    @Nullable
    private static Pair<Integer, TrackEncryptionBox> parseSampleEntryEncryptionData(ParsableByteArray parsableByteArray, int i7, int i8) throws ParserException {
        Pair<Integer, TrackEncryptionBox> commonEncryptionSinfFromParent;
        int position = parsableByteArray.getPosition();
        while (position - i7 < i8) {
            parsableByteArray.setPosition(position);
            int i9 = parsableByteArray.readInt();
            ExtractorUtil.checkContainerInput(i9 > 0, "childAtomSize must be positive");
            if (parsableByteArray.readInt() == 1936289382 && (commonEncryptionSinfFromParent = parseCommonEncryptionSinfFromParent(parsableByteArray, position, i9)) != null) {
                return commonEncryptionSinfFromParent;
            }
            position += i9;
        }
        return null;
    }

    @Nullable
    private static TrackEncryptionBox parseSchiFromParent(ParsableByteArray parsableByteArray, int i7, int i8, String str) {
        int i9;
        int i10;
        int i11 = i7 + 8;
        while (true) {
            byte[] bArr = null;
            if (i11 - i7 >= i8) {
                return null;
            }
            parsableByteArray.setPosition(i11);
            int i12 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1952804451) {
                int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
                parsableByteArray.skipBytes(1);
                if (fullAtomVersion == 0) {
                    parsableByteArray.skipBytes(1);
                    i10 = 0;
                    i9 = 0;
                } else {
                    int unsignedByte = parsableByteArray.readUnsignedByte();
                    i9 = unsignedByte & 15;
                    i10 = (unsignedByte & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                }
                boolean z6 = parsableByteArray.readUnsignedByte() == 1;
                int unsignedByte2 = parsableByteArray.readUnsignedByte();
                byte[] bArr2 = new byte[16];
                parsableByteArray.readBytes(bArr2, 0, 16);
                if (z6 && unsignedByte2 == 0) {
                    int unsignedByte3 = parsableByteArray.readUnsignedByte();
                    bArr = new byte[unsignedByte3];
                    parsableByteArray.readBytes(bArr, 0, unsignedByte3);
                }
                return new TrackEncryptionBox(z6, str, unsignedByte2, bArr2, i10, i9, bArr);
            }
            i11 += i12;
        }
    }

    @Nullable
    private static Metadata parseSmta(ParsableByteArray parsableByteArray, int i7) {
        parsableByteArray.skipBytes(12);
        while (parsableByteArray.getPosition() < i7) {
            int position = parsableByteArray.getPosition();
            int i8 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1935766900) {
                if (i8 < 14) {
                    return null;
                }
                parsableByteArray.skipBytes(5);
                int unsignedByte = parsableByteArray.readUnsignedByte();
                if (unsignedByte != 12 && unsignedByte != 13) {
                    return null;
                }
                float f7 = unsignedByte == 12 ? 240.0f : 120.0f;
                parsableByteArray.skipBytes(1);
                return new Metadata(new SmtaMetadataEntry(f7, parsableByteArray.readUnsignedByte()));
            }
            parsableByteArray.setPosition(position + i8);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:150:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:151:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:155:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:157:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:165:0x0412  */
    /* JADX WARN: Code duplicated, block: B:166:0x0414  */
    /* JADX WARN: Code duplicated, block: B:168:0x0418  */
    /* JADX WARN: Code duplicated, block: B:173:0x0434  */
    /* JADX WARN: Code duplicated, block: B:176:0x0439  */
    /* JADX WARN: Code duplicated, block: B:177:0x043c  */
    /* JADX WARN: Code duplicated, block: B:179:0x043f  */
    /* JADX WARN: Code duplicated, block: B:180:0x0442  */
    /* JADX WARN: Code duplicated, block: B:182:0x0445  */
    /* JADX WARN: Code duplicated, block: B:183:0x0447  */
    /* JADX WARN: Code duplicated, block: B:185:0x044b  */
    /* JADX WARN: Code duplicated, block: B:186:0x044e  */
    /* JADX WARN: Code duplicated, block: B:190:0x045d  */
    /* JADX WARN: Code duplicated, block: B:192:0x046b  */
    /* JADX WARN: Code duplicated, block: B:193:0x047b  */
    /* JADX WARN: Code duplicated, block: B:196:0x0483  */
    /* JADX WARN: Code duplicated, block: B:198:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:200:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:201:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:211:0x0429 A[EDGE_INSN: B:211:0x0429->B:170:0x0429 BREAK  A[LOOP:2: B:153:0x03c8->B:169:0x0422], SYNTHETIC] */
    private static TrackSampleTable parseStbl(Track track, Atom.ContainerAtom containerAtom, GaplessInfoHolder gaplessInfoHolder) throws ParserException {
        SampleSizeBox stz2SampleSizeBox;
        boolean z6;
        int unsignedIntToInt;
        int unsignedIntToInt2;
        int unsignedIntToInt3;
        int i7;
        int i8;
        int i9;
        boolean z7;
        int i10;
        Track track2;
        int i11;
        long[] jArr;
        int[] iArr;
        int i12;
        long j7;
        long[] jArr2;
        int[] iArr2;
        int i13;
        int i14;
        int i15;
        int i16;
        long[] jArr3;
        boolean z8;
        int[] iArr3;
        int[] iArr4;
        long[] jArr4;
        int i17;
        boolean z9;
        int i18;
        int i19;
        long[] jArr5;
        long[] jArr6;
        int[] iArr5;
        int i20;
        boolean z10;
        long[] jArr7;
        int[] iArr6;
        int i21;
        int[] iArr7;
        long[] jArr8;
        int i22;
        int[] iArr8;
        long j8;
        int i23;
        long j9;
        int i24;
        int i25;
        int[] iArr9;
        int i26;
        int i27;
        int i28;
        long j10;
        boolean z11;
        int i29;
        int i30;
        int i31;
        boolean z12;
        Atom.LeafAtom leafAtomOfType = containerAtom.getLeafAtomOfType(Atom.TYPE_stsz);
        if (leafAtomOfType != null) {
            stz2SampleSizeBox = new StszSampleSizeBox(leafAtomOfType, track.format);
        } else {
            Atom.LeafAtom leafAtomOfType2 = containerAtom.getLeafAtomOfType(Atom.TYPE_stz2);
            if (leafAtomOfType2 == null) {
                throw ParserException.createForMalformedContainer("Track has no sample table size information", null);
            }
            stz2SampleSizeBox = new Stz2SampleSizeBox(leafAtomOfType2);
        }
        int sampleCount = stz2SampleSizeBox.getSampleCount();
        if (sampleCount == 0) {
            return new TrackSampleTable(track, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        Atom.LeafAtom leafAtomOfType3 = containerAtom.getLeafAtomOfType(Atom.TYPE_stco);
        if (leafAtomOfType3 == null) {
            leafAtomOfType3 = (Atom.LeafAtom) Assertions.checkNotNull(containerAtom.getLeafAtomOfType(Atom.TYPE_co64));
            z6 = true;
        } else {
            z6 = false;
        }
        ParsableByteArray parsableByteArray = leafAtomOfType3.data;
        ParsableByteArray parsableByteArray2 = ((Atom.LeafAtom) Assertions.checkNotNull(containerAtom.getLeafAtomOfType(Atom.TYPE_stsc))).data;
        ParsableByteArray parsableByteArray3 = ((Atom.LeafAtom) Assertions.checkNotNull(containerAtom.getLeafAtomOfType(Atom.TYPE_stts))).data;
        Atom.LeafAtom leafAtomOfType4 = containerAtom.getLeafAtomOfType(Atom.TYPE_stss);
        ParsableByteArray parsableByteArray4 = leafAtomOfType4 != null ? leafAtomOfType4.data : null;
        Atom.LeafAtom leafAtomOfType5 = containerAtom.getLeafAtomOfType(Atom.TYPE_ctts);
        ParsableByteArray parsableByteArray5 = leafAtomOfType5 != null ? leafAtomOfType5.data : null;
        ChunkIterator chunkIterator = new ChunkIterator(parsableByteArray2, parsableByteArray, z6);
        parsableByteArray3.setPosition(12);
        int unsignedIntToInt4 = parsableByteArray3.readUnsignedIntToInt() - 1;
        int unsignedIntToInt5 = parsableByteArray3.readUnsignedIntToInt();
        int unsignedIntToInt6 = parsableByteArray3.readUnsignedIntToInt();
        if (parsableByteArray5 != null) {
            parsableByteArray5.setPosition(12);
            unsignedIntToInt = parsableByteArray5.readUnsignedIntToInt();
        } else {
            unsignedIntToInt = 0;
        }
        if (parsableByteArray4 != null) {
            parsableByteArray4.setPosition(12);
            unsignedIntToInt3 = parsableByteArray4.readUnsignedIntToInt();
            if (unsignedIntToInt3 > 0) {
                unsignedIntToInt2 = parsableByteArray4.readUnsignedIntToInt() - 1;
            } else {
                unsignedIntToInt2 = -1;
                parsableByteArray4 = null;
            }
        } else {
            unsignedIntToInt2 = -1;
            unsignedIntToInt3 = 0;
        }
        int fixedSampleSize = stz2SampleSizeBox.getFixedSampleSize();
        String str = track.format.sampleMimeType;
        if (fixedSampleSize != -1 && (MimeTypes.AUDIO_RAW.equals(str) || MimeTypes.AUDIO_MLAW.equals(str) || MimeTypes.AUDIO_ALAW.equals(str)) && unsignedIntToInt4 == 0 && unsignedIntToInt == 0 && unsignedIntToInt3 == 0) {
            int i32 = chunkIterator.length;
            long[] jArr9 = new long[i32];
            int[] iArr10 = new int[i32];
            while (chunkIterator.moveNext()) {
                int i33 = chunkIterator.index;
                jArr9[i33] = chunkIterator.offset;
                iArr10[i33] = chunkIterator.numSamples;
            }
            FixedSampleSizeRechunker.Results resultsRechunk = FixedSampleSizeRechunker.rechunk(fixedSampleSize, jArr9, iArr10, unsignedIntToInt6);
            long[] jArr10 = resultsRechunk.offsets;
            int[] iArr11 = resultsRechunk.sizes;
            int i34 = resultsRechunk.maximumSize;
            long[] jArr11 = resultsRechunk.timestamps;
            int[] iArr12 = resultsRechunk.flags;
            long j11 = resultsRechunk.duration;
            track2 = track;
            i11 = sampleCount;
            jArr = jArr10;
            iArr = iArr11;
            i12 = i34;
            iArr2 = iArr12;
            j7 = j11;
            jArr2 = jArr11;
        } else {
            long[] jArrCopyOf = new long[sampleCount];
            int[] iArrCopyOf = new int[sampleCount];
            long[] jArrCopyOf2 = new long[sampleCount];
            int[] iArrCopyOf2 = new int[sampleCount];
            int unsignedIntToInt7 = unsignedIntToInt2;
            int i35 = 0;
            int i36 = 0;
            int i37 = 0;
            int i38 = 0;
            int unsignedIntToInt8 = 0;
            long j12 = 0;
            long j13 = 0;
            int i39 = unsignedIntToInt;
            int i40 = unsignedIntToInt6;
            int i41 = unsignedIntToInt5;
            int i42 = unsignedIntToInt4;
            int i43 = unsignedIntToInt3;
            while (true) {
                i7 = i42;
                if (i35 >= sampleCount) {
                    i8 = i41;
                    i9 = i38;
                    break;
                }
                long j14 = j13;
                int i44 = i38;
                boolean zMoveNext = true;
                while (i44 == 0) {
                    zMoveNext = chunkIterator.moveNext();
                    if (!zMoveNext) {
                        break;
                    }
                    int i45 = i41;
                    long j15 = chunkIterator.offset;
                    i44 = chunkIterator.numSamples;
                    j14 = j15;
                    i41 = i45;
                    i40 = i40;
                    sampleCount = sampleCount;
                }
                int i46 = sampleCount;
                i8 = i41;
                int i47 = i40;
                if (!zMoveNext) {
                    Log.w(TAG, "Unexpected end of chunk data");
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i35);
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i35);
                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i35);
                    iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i35);
                    sampleCount = i35;
                    i9 = i44;
                    break;
                }
                if (parsableByteArray5 != null) {
                    while (unsignedIntToInt8 == 0 && i39 > 0) {
                        unsignedIntToInt8 = parsableByteArray5.readUnsignedIntToInt();
                        i37 = parsableByteArray5.readInt();
                        i39--;
                    }
                    unsignedIntToInt8--;
                }
                int i48 = i37;
                jArrCopyOf[i35] = j14;
                int nextSampleSize = stz2SampleSizeBox.readNextSampleSize();
                iArrCopyOf[i35] = nextSampleSize;
                if (nextSampleSize > i36) {
                    i36 = nextSampleSize;
                }
                jArrCopyOf2[i35] = j12 + ((long) i48);
                iArrCopyOf2[i35] = parsableByteArray4 == null ? 1 : 0;
                if (i35 == unsignedIntToInt7) {
                    iArrCopyOf2[i35] = 1;
                    i43--;
                    if (i43 > 0) {
                        unsignedIntToInt7 = ((ParsableByteArray) Assertions.checkNotNull(parsableByteArray4)).readUnsignedIntToInt() - 1;
                    }
                }
                int i49 = unsignedIntToInt7;
                j12 += (long) i47;
                int unsignedIntToInt9 = i8 - 1;
                if (unsignedIntToInt9 != 0 || i7 <= 0) {
                    i13 = i47;
                    i14 = i7;
                } else {
                    unsignedIntToInt9 = parsableByteArray3.readUnsignedIntToInt();
                    i13 = parsableByteArray3.readInt();
                    i14 = i7 - 1;
                }
                int i50 = unsignedIntToInt9;
                long j16 = j14 + ((long) iArrCopyOf[i35]);
                i38 = i44 - 1;
                i35++;
                j13 = j16;
                unsignedIntToInt7 = i49;
                i40 = i13;
                sampleCount = i46;
                i37 = i48;
                i42 = i14;
                i41 = i50;
            }
            long j17 = j12 + ((long) i37);
            if (parsableByteArray5 == null) {
                z7 = true;
                break;
            }
            while (true) {
                if (i39 <= 0) {
                    z7 = true;
                    break;
                }
                if (parsableByteArray5.readUnsignedIntToInt() != 0) {
                    z7 = false;
                    break;
                }
                parsableByteArray5.readInt();
                i39--;
            }
            if (i43 == 0 && i8 == 0 && i9 == 0 && i7 == 0) {
                i10 = unsignedIntToInt8;
                if (i10 == 0 && z7) {
                    track2 = track;
                }
                i11 = sampleCount;
                jArr = jArrCopyOf;
                iArr = iArrCopyOf;
                i12 = i36;
                j7 = j17;
                jArr2 = jArrCopyOf2;
                iArr2 = iArrCopyOf2;
            } else {
                i10 = unsignedIntToInt8;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Inconsistent stbl box for track ");
            track2 = track;
            sb.append(track2.id);
            sb.append(": remainingSynchronizationSamples ");
            sb.append(i43);
            sb.append(", remainingSamplesAtTimestampDelta ");
            sb.append(i8);
            sb.append(", remainingSamplesInChunk ");
            sb.append(i9);
            sb.append(", remainingTimestampDeltaChanges ");
            sb.append(i7);
            sb.append(", remainingSamplesAtTimestampOffset ");
            sb.append(i10);
            sb.append(!z7 ? ", ctts invalid" : "");
            Log.w(TAG, sb.toString());
            i11 = sampleCount;
            jArr = jArrCopyOf;
            iArr = iArrCopyOf;
            i12 = i36;
            j7 = j17;
            jArr2 = jArrCopyOf2;
            iArr2 = iArrCopyOf2;
        }
        long jScaleLargeTimestamp = Util.scaleLargeTimestamp(j7, 1000000L, track2.timescale);
        long[] jArr12 = track2.editListDurations;
        if (jArr12 == null) {
            Util.scaleLargeTimestampsInPlace(jArr2, 1000000L, track2.timescale);
            return new TrackSampleTable(track, jArr, iArr, i12, jArr2, iArr2, jScaleLargeTimestamp);
        }
        if (jArr12.length == 1 && track2.type == 1 && jArr2.length >= 2) {
            long j18 = ((long[]) Assertions.checkNotNull(track2.editListMediaTimes))[0];
            long jScaleLargeTimestamp2 = j18 + Util.scaleLargeTimestamp(track2.editListDurations[0], track2.timescale, track2.movieTimescale);
            i15 = i11;
            if (canApplyEditWithGaplessInfo(jArr2, j7, j18, jScaleLargeTimestamp2)) {
                long jScaleLargeTimestamp3 = Util.scaleLargeTimestamp(j18 - jArr2[0], track2.format.sampleRate, track2.timescale);
                i16 = i12;
                long jScaleLargeTimestamp4 = Util.scaleLargeTimestamp(j7 - jScaleLargeTimestamp2, track2.format.sampleRate, track2.timescale);
                if ((jScaleLargeTimestamp3 != 0 || jScaleLargeTimestamp4 != 0) && jScaleLargeTimestamp3 <= 2147483647L && jScaleLargeTimestamp4 <= 2147483647L) {
                    gaplessInfoHolder.encoderDelay = (int) jScaleLargeTimestamp3;
                    gaplessInfoHolder.encoderPadding = (int) jScaleLargeTimestamp4;
                    Util.scaleLargeTimestampsInPlace(jArr2, 1000000L, track2.timescale);
                    return new TrackSampleTable(track, jArr, iArr, i16, jArr2, iArr2, Util.scaleLargeTimestamp(track2.editListDurations[0], 1000000L, track2.movieTimescale));
                }
            }
            jArr3 = track2.editListDurations;
            if (jArr3.length != 1 && jArr3[0] == 0) {
                long j19 = ((long[]) Assertions.checkNotNull(track2.editListMediaTimes))[0];
                for (int i51 = 0; i51 < jArr2.length; i51++) {
                    jArr2[i51] = Util.scaleLargeTimestamp(jArr2[i51] - j19, 1000000L, track2.timescale);
                }
                return new TrackSampleTable(track, jArr, iArr, i16, jArr2, iArr2, Util.scaleLargeTimestamp(j7 - j19, 1000000L, track2.timescale));
            }
            if (track2.type == 1) {
                z8 = true;
            } else {
                z8 = false;
            }
            iArr3 = new int[jArr3.length];
            iArr4 = new int[jArr3.length];
            jArr4 = (long[]) Assertions.checkNotNull(track2.editListMediaTimes);
            i17 = 0;
            z9 = false;
            i18 = 0;
            i19 = 0;
            while (true) {
                jArr5 = track2.editListDurations;
                if (i17 < jArr5.length) {
                    break;
                }
                long[] jArr13 = jArr;
                int[] iArr13 = iArr;
                j10 = jArr4[i17];
                if (j10 != -1) {
                    i30 = i19;
                    boolean z13 = z9;
                    int i52 = i18;
                    long jScaleLargeTimestamp5 = Util.scaleLargeTimestamp(jArr5[i17], track2.timescale, track2.movieTimescale);
                    iArr3[i17] = Util.binarySearchFloor(jArr2, j10, true, true);
                    iArr4[i17] = Util.binarySearchCeil(jArr2, j10 + jScaleLargeTimestamp5, z8, false);
                    while (true) {
                        i31 = iArr3[i17];
                        i29 = iArr4[i17];
                        if (i31 >= i29 || (iArr2[i31] & 1) != 0) {
                            break;
                        }
                        iArr3[i17] = i31 + 1;
                    }
                    i18 = i52 + (i29 - i31);
                    if (i30 != i31) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z11 = z13 | z12;
                } else {
                    z11 = z9;
                    i29 = i19;
                }
                i17++;
                z9 = z11;
                i19 = i29;
                jArr = jArr13;
                iArr = iArr13;
            }
            jArr6 = jArr;
            iArr5 = iArr;
            boolean z14 = z9;
            i20 = 0;
            z10 = z14 | (i18 != i15);
            if (z10) {
                jArr7 = new long[i18];
            } else {
                jArr7 = jArr6;
            }
            if (z10) {
                iArr6 = new int[i18];
            } else {
                iArr6 = iArr5;
            }
            if (z10) {
                i21 = 0;
            } else {
                i21 = i16;
            }
            if (z10) {
                iArr7 = new int[i18];
            } else {
                iArr7 = iArr2;
            }
            jArr8 = new long[i18];
            i22 = i21;
            iArr8 = iArr5;
            j8 = 0;
            i23 = 0;
            while (i20 < track2.editListDurations.length) {
                j9 = track2.editListMediaTimes[i20];
                i24 = iArr3[i20];
                int[] iArr14 = iArr3;
                i25 = iArr4[i20];
                int[] iArr15 = iArr4;
                if (z10) {
                    int i53 = i25 - i24;
                    System.arraycopy(jArr6, i24, jArr7, i23, i53);
                    iArr9 = iArr8;
                    System.arraycopy(iArr9, i24, iArr6, i23, i53);
                    System.arraycopy(iArr2, i24, iArr7, i23, i53);
                } else {
                    iArr9 = iArr8;
                }
                i26 = i22;
                while (i24 < i25) {
                    i27 = i26;
                    int i54 = i25;
                    long[] jArr14 = jArr2;
                    int[] iArr16 = iArr2;
                    int[] iArr17 = iArr7;
                    long j20 = j8;
                    jArr8[i23] = Util.scaleLargeTimestamp(j8, 1000000L, track2.movieTimescale) + Util.scaleLargeTimestamp(Math.max(0L, jArr2[i24] - j9), 1000000L, track2.timescale);
                    if (z10) {
                        i28 = i27;
                        if (iArr6[i23] > i28) {
                            i26 = iArr9[i24];
                        }
                        i23++;
                        i24++;
                        i25 = i54;
                        j8 = j20;
                        jArr2 = jArr14;
                        iArr2 = iArr16;
                        iArr7 = iArr17;
                    } else {
                        i28 = i27;
                    }
                    i26 = i28;
                    i23++;
                    i24++;
                    i25 = i54;
                    j8 = j20;
                    jArr2 = jArr14;
                    iArr2 = iArr16;
                    iArr7 = iArr17;
                }
                long[] jArr15 = jArr2;
                long j21 = j8 + track2.editListDurations[i20];
                i20++;
                i22 = i26;
                iArr8 = iArr9;
                j8 = j21;
                iArr3 = iArr14;
                jArr2 = jArr15;
                iArr2 = iArr2;
                iArr4 = iArr15;
                jArr6 = jArr6;
                iArr7 = iArr7;
            }
            return new TrackSampleTable(track, jArr7, iArr6, i22, jArr8, iArr7, Util.scaleLargeTimestamp(j8, 1000000L, track2.movieTimescale));
        }
        i15 = i11;
        i16 = i12;
        jArr3 = track2.editListDurations;
        if (jArr3.length != 1) {
        }
        if (track2.type == 1) {
            z8 = true;
        } else {
            z8 = false;
        }
        iArr3 = new int[jArr3.length];
        iArr4 = new int[jArr3.length];
        jArr4 = (long[]) Assertions.checkNotNull(track2.editListMediaTimes);
        i17 = 0;
        z9 = false;
        i18 = 0;
        i19 = 0;
        while (true) {
            jArr5 = track2.editListDurations;
            if (i17 < jArr5.length) {
                break;
                break;
            }
            long[] jArr16 = jArr;
            int[] iArr18 = iArr;
            j10 = jArr4[i17];
            if (j10 != -1) {
                i30 = i19;
                boolean z15 = z9;
                int i55 = i18;
                long jScaleLargeTimestamp6 = Util.scaleLargeTimestamp(jArr5[i17], track2.timescale, track2.movieTimescale);
                iArr3[i17] = Util.binarySearchFloor(jArr2, j10, true, true);
                iArr4[i17] = Util.binarySearchCeil(jArr2, j10 + jScaleLargeTimestamp6, z8, false);
                while (true) {
                    i31 = iArr3[i17];
                    i29 = iArr4[i17];
                    if (i31 >= i29) {
                        break;
                    }
                    break;
                    break;
                    iArr3[i17] = i31 + 1;
                }
                i18 = i55 + (i29 - i31);
                if (i30 != i31) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                z11 = z15 | z12;
            } else {
                z11 = z9;
                i29 = i19;
            }
            i17++;
            z9 = z11;
            i19 = i29;
            jArr = jArr16;
            iArr = iArr18;
        }
        jArr6 = jArr;
        iArr5 = iArr;
        boolean z16 = z9;
        i20 = 0;
        z10 = z16 | (i18 != i15);
        if (z10) {
            jArr7 = new long[i18];
        } else {
            jArr7 = jArr6;
        }
        if (z10) {
            iArr6 = new int[i18];
        } else {
            iArr6 = iArr5;
        }
        if (z10) {
            i21 = 0;
        } else {
            i21 = i16;
        }
        if (z10) {
            iArr7 = new int[i18];
        } else {
            iArr7 = iArr2;
        }
        jArr8 = new long[i18];
        i22 = i21;
        iArr8 = iArr5;
        j8 = 0;
        i23 = 0;
        while (i20 < track2.editListDurations.length) {
            j9 = track2.editListMediaTimes[i20];
            i24 = iArr3[i20];
            int[] iArr19 = iArr3;
            i25 = iArr4[i20];
            int[] iArr110 = iArr4;
            if (z10) {
                int i56 = i25 - i24;
                System.arraycopy(jArr6, i24, jArr7, i23, i56);
                iArr9 = iArr8;
                System.arraycopy(iArr9, i24, iArr6, i23, i56);
                System.arraycopy(iArr2, i24, iArr7, i23, i56);
            } else {
                iArr9 = iArr8;
            }
            i26 = i22;
            while (i24 < i25) {
                i27 = i26;
                int i57 = i25;
                long[] jArr17 = jArr2;
                int[] iArr111 = iArr2;
                int[] iArr112 = iArr7;
                long j22 = j8;
                jArr8[i23] = Util.scaleLargeTimestamp(j8, 1000000L, track2.movieTimescale) + Util.scaleLargeTimestamp(Math.max(0L, jArr2[i24] - j9), 1000000L, track2.timescale);
                if (z10) {
                    i28 = i27;
                    if (iArr6[i23] > i28) {
                        i26 = iArr9[i24];
                    }
                    i23++;
                    i24++;
                    i25 = i57;
                    j8 = j22;
                    jArr2 = jArr17;
                    iArr2 = iArr111;
                    iArr7 = iArr112;
                } else {
                    i28 = i27;
                }
                i26 = i28;
                i23++;
                i24++;
                i25 = i57;
                j8 = j22;
                jArr2 = jArr17;
                iArr2 = iArr111;
                iArr7 = iArr112;
            }
            long[] jArr18 = jArr2;
            long j23 = j8 + track2.editListDurations[i20];
            i20++;
            i22 = i26;
            iArr8 = iArr9;
            j8 = j23;
            iArr3 = iArr19;
            jArr2 = jArr18;
            iArr2 = iArr2;
            iArr4 = iArr110;
            jArr6 = jArr6;
            iArr7 = iArr7;
        }
        return new TrackSampleTable(track, jArr7, iArr6, i22, jArr8, iArr7, Util.scaleLargeTimestamp(j8, 1000000L, track2.movieTimescale));
    }

    private static StsdData parseStsd(ParsableByteArray parsableByteArray, int i7, int i8, String str, @Nullable DrmInitData drmInitData, boolean z6) throws ParserException {
        int i9;
        parsableByteArray.setPosition(12);
        int i10 = parsableByteArray.readInt();
        StsdData stsdData = new StsdData(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            int position = parsableByteArray.getPosition();
            int i12 = parsableByteArray.readInt();
            ExtractorUtil.checkContainerInput(i12 > 0, "childAtomSize must be positive");
            int i13 = parsableByteArray.readInt();
            if (i13 == 1635148593 || i13 == 1635148595 || i13 == 1701733238 || i13 == 1831958048 || i13 == 1836070006 || i13 == 1752589105 || i13 == 1751479857 || i13 == 1932670515 || i13 == 1211250227 || i13 == 1987063864 || i13 == 1987063865 || i13 == 1635135537 || i13 == 1685479798 || i13 == 1685479729 || i13 == 1685481573 || i13 == 1685481521) {
                i9 = position;
                parseVideoSampleEntry(parsableByteArray, i13, i9, i12, i7, i8, drmInitData, stsdData, i11);
            } else if (i13 == 1836069985 || i13 == 1701733217 || i13 == 1633889587 || i13 == 1700998451 || i13 == 1633889588 || i13 == 1835823201 || i13 == 1685353315 || i13 == 1685353317 || i13 == 1685353320 || i13 == 1685353324 || i13 == 1685353336 || i13 == 1935764850 || i13 == 1935767394 || i13 == 1819304813 || i13 == 1936684916 || i13 == 1953984371 || i13 == 778924082 || i13 == 778924083 || i13 == 1835557169 || i13 == 1835560241 || i13 == 1634492771 || i13 == 1634492791 || i13 == 1970037111 || i13 == 1332770163 || i13 == 1716281667) {
                i9 = position;
                parseAudioSampleEntry(parsableByteArray, i13, position, i12, i7, str, z6, drmInitData, stsdData, i11);
            } else {
                if (i13 == 1414810956 || i13 == 1954034535 || i13 == 2004251764 || i13 == 1937010800 || i13 == 1664495672) {
                    parseTextSampleEntry(parsableByteArray, i13, position, i12, i7, str, stsdData);
                } else if (i13 == 1835365492) {
                    parseMetaDataSampleEntry(parsableByteArray, i13, position, i7, stsdData);
                } else if (i13 == 1667329389) {
                    stsdData.format = new Format.Builder().setId(i7).setSampleMimeType(MimeTypes.APPLICATION_CAMERA_MOTION).build();
                }
                i9 = position;
            }
            parsableByteArray.setPosition(i9 + i12);
        }
        return stsdData;
    }

    private static void parseTextSampleEntry(ParsableByteArray parsableByteArray, int i7, int i8, int i9, int i10, String str, StsdData stsdData) {
        parsableByteArray.setPosition(i8 + 16);
        String str2 = MimeTypes.APPLICATION_TTML;
        ImmutableList immutableListOf = null;
        long j7 = Long.MAX_VALUE;
        if (i7 != 1414810956) {
            if (i7 == 1954034535) {
                int i11 = i9 - 16;
                byte[] bArr = new byte[i11];
                parsableByteArray.readBytes(bArr, 0, i11);
                immutableListOf = ImmutableList.of(bArr);
                str2 = MimeTypes.APPLICATION_TX3G;
            } else if (i7 == 2004251764) {
                str2 = MimeTypes.APPLICATION_MP4VTT;
            } else if (i7 == 1937010800) {
                j7 = 0;
            } else {
                if (i7 != 1664495672) {
                    throw new IllegalStateException();
                }
                stsdData.requiredSampleTransformation = 1;
                str2 = MimeTypes.APPLICATION_MP4CEA608;
            }
        }
        stsdData.format = new Format.Builder().setId(i10).setSampleMimeType(str2).setLanguage(str).setSubsampleOffsetUs(j7).setInitializationData(immutableListOf).build();
    }

    private static TkhdData parseTkhd(ParsableByteArray parsableByteArray) {
        long j7;
        parsableByteArray.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        parsableByteArray.skipBytes(fullAtomVersion == 0 ? 8 : 16);
        int i7 = parsableByteArray.readInt();
        parsableByteArray.skipBytes(4);
        int position = parsableByteArray.getPosition();
        int i8 = fullAtomVersion == 0 ? 4 : 8;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            j7 = C.TIME_UNSET;
            if (i10 >= i8) {
                parsableByteArray.skipBytes(i8);
                break;
            }
            if (parsableByteArray.getData()[position + i10] != -1) {
                long unsignedInt = fullAtomVersion == 0 ? parsableByteArray.readUnsignedInt() : parsableByteArray.readUnsignedLongToLong();
                if (unsignedInt == 0) {
                    break;
                }
                j7 = unsignedInt;
                break;
            }
            i10++;
        }
        parsableByteArray.skipBytes(16);
        int i11 = parsableByteArray.readInt();
        int i12 = parsableByteArray.readInt();
        parsableByteArray.skipBytes(4);
        int i13 = parsableByteArray.readInt();
        int i14 = parsableByteArray.readInt();
        if (i11 == 0 && i12 == 65536 && i13 == -65536 && i14 == 0) {
            i9 = 90;
        } else if (i11 == 0 && i12 == -65536 && i13 == 65536 && i14 == 0) {
            i9 = SubsamplingScaleImageView.ORIENTATION_270;
        } else if (i11 == -65536 && i12 == 0 && i13 == 0 && i14 == -65536) {
            i9 = 180;
        }
        return new TkhdData(i7, j7, i9);
    }

    @Nullable
    private static Track parseTrak(Atom.ContainerAtom containerAtom, Atom.LeafAtom leafAtom, long j7, @Nullable DrmInitData drmInitData, boolean z6, boolean z7) throws ParserException {
        long[] jArr;
        long[] jArr2;
        Atom.ContainerAtom containerAtomOfType;
        Pair<long[], long[]> edts;
        Atom.ContainerAtom containerAtom2 = (Atom.ContainerAtom) Assertions.checkNotNull(containerAtom.getContainerAtomOfType(Atom.TYPE_mdia));
        int trackTypeForHdlr = getTrackTypeForHdlr(parseHdlr(((Atom.LeafAtom) Assertions.checkNotNull(containerAtom2.getLeafAtomOfType(Atom.TYPE_hdlr))).data));
        if (trackTypeForHdlr == -1) {
            return null;
        }
        TkhdData tkhd = parseTkhd(((Atom.LeafAtom) Assertions.checkNotNull(containerAtom.getLeafAtomOfType(Atom.TYPE_tkhd))).data);
        long jScaleLargeTimestamp = C.TIME_UNSET;
        long j8 = j7 == C.TIME_UNSET ? tkhd.duration : j7;
        long mvhd = parseMvhd(leafAtom.data);
        if (j8 != C.TIME_UNSET) {
            jScaleLargeTimestamp = Util.scaleLargeTimestamp(j8, 1000000L, mvhd);
        }
        long j9 = jScaleLargeTimestamp;
        Atom.ContainerAtom containerAtom3 = (Atom.ContainerAtom) Assertions.checkNotNull(((Atom.ContainerAtom) Assertions.checkNotNull(containerAtom2.getContainerAtomOfType(Atom.TYPE_minf))).getContainerAtomOfType(Atom.TYPE_stbl));
        Pair<Long, String> mdhd = parseMdhd(((Atom.LeafAtom) Assertions.checkNotNull(containerAtom2.getLeafAtomOfType(Atom.TYPE_mdhd))).data);
        StsdData stsd = parseStsd(((Atom.LeafAtom) Assertions.checkNotNull(containerAtom3.getLeafAtomOfType(Atom.TYPE_stsd))).data, tkhd.id, tkhd.rotationDegrees, (String) mdhd.second, drmInitData, z7);
        if (z6 || (containerAtomOfType = containerAtom.getContainerAtomOfType(Atom.TYPE_edts)) == null || (edts = parseEdts(containerAtomOfType)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) edts.first;
            jArr2 = (long[]) edts.second;
            jArr = jArr3;
        }
        if (stsd.format == null) {
            return null;
        }
        return new Track(tkhd.id, trackTypeForHdlr, ((Long) mdhd.first).longValue(), mvhd, j9, stsd.format, stsd.requiredSampleTransformation, stsd.trackEncryptionBoxes, stsd.nalUnitLengthFieldLength, jArr, jArr2);
    }

    public static List<TrackSampleTable> parseTraks(Atom.ContainerAtom containerAtom, GaplessInfoHolder gaplessInfoHolder, long j7, @Nullable DrmInitData drmInitData, boolean z6, boolean z7, Function<Track, Track> function) throws ParserException {
        Track trackApply;
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < containerAtom.containerChildren.size(); i7++) {
            Atom.ContainerAtom containerAtom2 = containerAtom.containerChildren.get(i7);
            if (containerAtom2.type == 1953653099 && (trackApply = function.apply(parseTrak(containerAtom2, (Atom.LeafAtom) Assertions.checkNotNull(containerAtom.getLeafAtomOfType(Atom.TYPE_mvhd)), j7, drmInitData, z6, z7))) != null) {
                arrayList.add(parseStbl(trackApply, (Atom.ContainerAtom) Assertions.checkNotNull(((Atom.ContainerAtom) Assertions.checkNotNull(((Atom.ContainerAtom) Assertions.checkNotNull(containerAtom2.getContainerAtomOfType(Atom.TYPE_mdia))).getContainerAtomOfType(Atom.TYPE_minf))).getContainerAtomOfType(Atom.TYPE_stbl)), gaplessInfoHolder));
            }
        }
        return arrayList;
    }

    public static Pair<Metadata, Metadata> parseUdta(Atom.LeafAtom leafAtom) {
        ParsableByteArray parsableByteArray = leafAtom.data;
        parsableByteArray.setPosition(8);
        Metadata udtaMeta = null;
        Metadata smta = null;
        while (parsableByteArray.bytesLeft() >= 8) {
            int position = parsableByteArray.getPosition();
            int i7 = parsableByteArray.readInt();
            int i8 = parsableByteArray.readInt();
            if (i8 == 1835365473) {
                parsableByteArray.setPosition(position);
                udtaMeta = parseUdtaMeta(parsableByteArray, position + i7);
            } else if (i8 == 1936553057) {
                parsableByteArray.setPosition(position);
                smta = parseSmta(parsableByteArray, position + i7);
            }
            parsableByteArray.setPosition(position + i7);
        }
        return Pair.create(udtaMeta, smta);
    }

    @Nullable
    private static Metadata parseUdtaMeta(ParsableByteArray parsableByteArray, int i7) {
        parsableByteArray.skipBytes(8);
        maybeSkipRemainingMetaAtomHeaderBytes(parsableByteArray);
        while (parsableByteArray.getPosition() < i7) {
            int position = parsableByteArray.getPosition();
            int i8 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == 1768715124) {
                parsableByteArray.setPosition(position);
                return parseIlst(parsableByteArray, position + i8);
            }
            parsableByteArray.setPosition(position + i8);
        }
        return null;
    }

    private static void parseVideoSampleEntry(ParsableByteArray parsableByteArray, int i7, int i8, int i9, int i10, int i11, @Nullable DrmInitData drmInitData, StsdData stsdData, int i12) throws ParserException {
        String str;
        DrmInitData drmInitData2;
        byte[] bArr;
        float f7;
        List<byte[]> list;
        String str2;
        int i13 = i8;
        int i14 = i9;
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        StsdData stsdData2 = stsdData;
        parsableByteArray.setPosition(i13 + 16);
        parsableByteArray.skipBytes(16);
        int unsignedShort = parsableByteArray.readUnsignedShort();
        int unsignedShort2 = parsableByteArray.readUnsignedShort();
        parsableByteArray.skipBytes(50);
        int position = parsableByteArray.getPosition();
        int iIntValue = i7;
        if (iIntValue == 1701733238) {
            Pair<Integer, TrackEncryptionBox> sampleEntryEncryptionData = parseSampleEntryEncryptionData(parsableByteArray, i13, i14);
            if (sampleEntryEncryptionData != null) {
                iIntValue = ((Integer) sampleEntryEncryptionData.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((TrackEncryptionBox) sampleEntryEncryptionData.second).schemeType);
                stsdData2.trackEncryptionBoxes[i12] = (TrackEncryptionBox) sampleEntryEncryptionData.second;
            }
            parsableByteArray.setPosition(position);
        }
        String str3 = MimeTypes.VIDEO_H263;
        if (iIntValue == 1831958048) {
            str = MimeTypes.VIDEO_MPEG;
        } else {
            str = iIntValue == 1211250227 ? MimeTypes.VIDEO_H263 : null;
        }
        float paspFromParent = 1.0f;
        byte[] projFromParent = null;
        String str4 = null;
        List<byte[]> listOf = null;
        int i15 = -1;
        int iIsoColorPrimariesToColorSpace = -1;
        int i16 = -1;
        int iIsoTransferCharacteristicsToColorTransfer = -1;
        ByteBuffer byteBufferAllocateHdrStaticInfo = null;
        EsdsData esdsFromParent = null;
        boolean z6 = false;
        while (true) {
            if (position - i13 >= i14) {
                drmInitData2 = drmInitDataCopyWithSchemeType;
                break;
            }
            parsableByteArray.setPosition(position);
            int position2 = parsableByteArray.getPosition();
            String str5 = str3;
            int i17 = parsableByteArray.readInt();
            if (i17 == 0) {
                drmInitData2 = drmInitDataCopyWithSchemeType;
                if (parsableByteArray.getPosition() - i13 == i14) {
                    break;
                }
            } else {
                drmInitData2 = drmInitDataCopyWithSchemeType;
            }
            ExtractorUtil.checkContainerInput(i17 > 0, "childAtomSize must be positive");
            int i18 = parsableByteArray.readInt();
            if (i18 == 1635148611) {
                ExtractorUtil.checkContainerInput(str == null, null);
                parsableByteArray.setPosition(position2 + 8);
                AvcConfig avcConfig = AvcConfig.parse(parsableByteArray);
                listOf = avcConfig.initializationData;
                stsdData2.nalUnitLengthFieldLength = avcConfig.nalUnitLengthFieldLength;
                if (!z6) {
                    paspFromParent = avcConfig.pixelWidthHeightRatio;
                }
                str4 = avcConfig.codecs;
                str2 = MimeTypes.VIDEO_H264;
            } else if (i18 == 1752589123) {
                ExtractorUtil.checkContainerInput(str == null, null);
                parsableByteArray.setPosition(position2 + 8);
                HevcConfig hevcConfig = HevcConfig.parse(parsableByteArray);
                listOf = hevcConfig.initializationData;
                stsdData2.nalUnitLengthFieldLength = hevcConfig.nalUnitLengthFieldLength;
                if (!z6) {
                    paspFromParent = hevcConfig.pixelWidthHeightRatio;
                }
                str4 = hevcConfig.codecs;
                str2 = MimeTypes.VIDEO_H265;
            } else {
                if (i18 == 1685480259 || i18 == 1685485123) {
                    unsignedShort2 = unsignedShort2;
                    iIntValue = iIntValue;
                    bArr = projFromParent;
                    f7 = paspFromParent;
                    list = listOf;
                    DolbyVisionConfig dolbyVisionConfig = DolbyVisionConfig.parse(parsableByteArray);
                    if (dolbyVisionConfig != null) {
                        str4 = dolbyVisionConfig.codecs;
                        str = MimeTypes.VIDEO_DOLBY_VISION;
                    }
                } else if (i18 == 1987076931) {
                    ExtractorUtil.checkContainerInput(str == null, null);
                    str2 = iIntValue == 1987063864 ? MimeTypes.VIDEO_VP8 : MimeTypes.VIDEO_VP9;
                } else {
                    if (i18 == 1635135811) {
                        ExtractorUtil.checkContainerInput(str == null, null);
                        str2 = MimeTypes.VIDEO_AV1;
                    } else if (i18 == 1668050025) {
                        if (byteBufferAllocateHdrStaticInfo == null) {
                            byteBufferAllocateHdrStaticInfo = allocateHdrStaticInfo();
                        }
                        ByteBuffer byteBuffer = byteBufferAllocateHdrStaticInfo;
                        byteBuffer.position(21);
                        byteBuffer.putShort(parsableByteArray.readShort());
                        byteBuffer.putShort(parsableByteArray.readShort());
                        byteBufferAllocateHdrStaticInfo = byteBuffer;
                    } else if (i18 == 1835295606) {
                        if (byteBufferAllocateHdrStaticInfo == null) {
                            byteBufferAllocateHdrStaticInfo = allocateHdrStaticInfo();
                        }
                        ByteBuffer byteBuffer2 = byteBufferAllocateHdrStaticInfo;
                        short s6 = parsableByteArray.readShort();
                        short s7 = parsableByteArray.readShort();
                        short s8 = parsableByteArray.readShort();
                        short s9 = parsableByteArray.readShort();
                        short s10 = parsableByteArray.readShort();
                        List<byte[]> list2 = listOf;
                        short s11 = parsableByteArray.readShort();
                        byte[] bArr2 = projFromParent;
                        short s12 = parsableByteArray.readShort();
                        float f8 = paspFromParent;
                        short s13 = parsableByteArray.readShort();
                        long unsignedInt = parsableByteArray.readUnsignedInt();
                        long unsignedInt2 = parsableByteArray.readUnsignedInt();
                        byteBuffer2.position(1);
                        byteBuffer2.putShort(s10);
                        byteBuffer2.putShort(s11);
                        byteBuffer2.putShort(s6);
                        byteBuffer2.putShort(s7);
                        byteBuffer2.putShort(s8);
                        byteBuffer2.putShort(s9);
                        byteBuffer2.putShort(s12);
                        byteBuffer2.putShort(s13);
                        byteBuffer2.putShort((short) (unsignedInt / WorkRequest.MIN_BACKOFF_MILLIS));
                        byteBuffer2.putShort((short) (unsignedInt2 / WorkRequest.MIN_BACKOFF_MILLIS));
                        byteBufferAllocateHdrStaticInfo = byteBuffer2;
                        listOf = list2;
                        projFromParent = bArr2;
                        paspFromParent = f8;
                    } else {
                        unsignedShort2 = unsignedShort2;
                        iIntValue = iIntValue;
                        bArr = projFromParent;
                        f7 = paspFromParent;
                        list = listOf;
                        if (i18 == 1681012275) {
                            ExtractorUtil.checkContainerInput(str == null, null);
                            str = str5;
                        } else if (i18 == 1702061171) {
                            ExtractorUtil.checkContainerInput(str == null, null);
                            esdsFromParent = parseEsdsFromParent(parsableByteArray, position2);
                            String str6 = esdsFromParent.mimeType;
                            byte[] bArr3 = esdsFromParent.initializationData;
                            listOf = bArr3 != null ? ImmutableList.of(bArr3) : list;
                            str = str6;
                            projFromParent = bArr;
                            paspFromParent = f7;
                        } else if (i18 == 1885434736) {
                            paspFromParent = parsePaspFromParent(parsableByteArray, position2);
                            listOf = list;
                            projFromParent = bArr;
                            z6 = true;
                        } else {
                            if (i18 == 1937126244) {
                                projFromParent = parseProjFromParent(parsableByteArray, position2, i17);
                                listOf = list;
                            } else if (i18 == 1936995172) {
                                int unsignedByte = parsableByteArray.readUnsignedByte();
                                parsableByteArray.skipBytes(3);
                                if (unsignedByte == 0) {
                                    int unsignedByte2 = parsableByteArray.readUnsignedByte();
                                    if (unsignedByte2 == 0) {
                                        i15 = 0;
                                    } else if (unsignedByte2 == 1) {
                                        i15 = 1;
                                    } else if (unsignedByte2 == 2) {
                                        i15 = 2;
                                    } else if (unsignedByte2 == 3) {
                                        i15 = 3;
                                    }
                                }
                            } else if (i18 == 1668246642) {
                                int i19 = parsableByteArray.readInt();
                                if (i19 == TYPE_nclx || i19 == TYPE_nclc) {
                                    int unsignedShort3 = parsableByteArray.readUnsignedShort();
                                    int unsignedShort4 = parsableByteArray.readUnsignedShort();
                                    parsableByteArray.skipBytes(2);
                                    boolean z7 = i17 == 19 && (parsableByteArray.readUnsignedByte() & 128) != 0;
                                    iIsoColorPrimariesToColorSpace = ColorInfo.isoColorPrimariesToColorSpace(unsignedShort3);
                                    i16 = z7 ? 1 : 2;
                                    iIsoTransferCharacteristicsToColorTransfer = ColorInfo.isoTransferCharacteristicsToColorTransfer(unsignedShort4);
                                } else {
                                    Log.w(TAG, "Unsupported color type: " + Atom.getAtomTypeString(i19));
                                }
                            }
                            paspFromParent = f7;
                        }
                    }
                    position += i17;
                    i13 = i8;
                    i14 = i9;
                    stsdData2 = stsdData;
                    str3 = str5;
                    drmInitDataCopyWithSchemeType = drmInitData2;
                    iIntValue = iIntValue;
                    unsignedShort2 = unsignedShort2;
                }
                listOf = list;
                projFromParent = bArr;
                paspFromParent = f7;
                position += i17;
                i13 = i8;
                i14 = i9;
                stsdData2 = stsdData;
                str3 = str5;
                drmInitDataCopyWithSchemeType = drmInitData2;
                iIntValue = iIntValue;
                unsignedShort2 = unsignedShort2;
            }
            str = str2;
            position += i17;
            i13 = i8;
            i14 = i9;
            stsdData2 = stsdData;
            str3 = str5;
            drmInitDataCopyWithSchemeType = drmInitData2;
            iIntValue = iIntValue;
            unsignedShort2 = unsignedShort2;
        }
        int i20 = unsignedShort2;
        byte[] bArr4 = projFromParent;
        float f9 = paspFromParent;
        List<byte[]> list3 = listOf;
        if (str == null) {
            return;
        }
        Format.Builder drmInitData3 = new Format.Builder().setId(i10).setSampleMimeType(str).setCodecs(str4).setWidth(unsignedShort).setHeight(i20).setPixelWidthHeightRatio(f9).setRotationDegrees(i11).setProjectionData(bArr4).setStereoMode(i15).setInitializationData(list3).setDrmInitData(drmInitData2);
        int i21 = iIsoColorPrimariesToColorSpace;
        int i22 = i16;
        int i23 = iIsoTransferCharacteristicsToColorTransfer;
        if (i21 != -1 || i22 != -1 || i23 != -1 || byteBufferAllocateHdrStaticInfo != null) {
            drmInitData3.setColorInfo(new ColorInfo(i21, i22, i23, byteBufferAllocateHdrStaticInfo != null ? byteBufferAllocateHdrStaticInfo.array() : null));
        }
        if (esdsFromParent != null) {
            drmInitData3.setAverageBitrate(esdsFromParent.bitrate).setPeakBitrate(esdsFromParent.peakBitrate);
        }
        stsdData.format = drmInitData3.build();
    }
}
