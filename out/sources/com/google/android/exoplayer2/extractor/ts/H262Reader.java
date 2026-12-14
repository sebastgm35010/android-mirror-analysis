package com.google.android.exoplayer2.extractor.ts;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public final class H262Reader implements ElementaryStreamReader {
    private static final double[] FRAME_RATE_VALUES = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    private static final int START_EXTENSION = 181;
    private static final int START_GROUP = 184;
    private static final int START_PICTURE = 0;
    private static final int START_SEQUENCE_HEADER = 179;
    private static final int START_USER_DATA = 178;
    private final CsdBuffer csdBuffer;
    private String formatId;
    private long frameDurationUs;
    private boolean hasOutputFormat;
    private TrackOutput output;
    private long pesTimeUs;
    private final boolean[] prefixFlags;
    private boolean sampleHasPicture;
    private boolean sampleIsKeyframe;
    private long samplePosition;
    private long sampleTimeUs;
    private boolean startedFirstSample;
    private long totalBytesWritten;

    @Nullable
    private final NalUnitTargetBuffer userData;

    @Nullable
    private final ParsableByteArray userDataParsable;

    @Nullable
    private final UserDataReader userDataReader;

    private static final class CsdBuffer {
        private static final byte[] START_CODE = {0, 0, 1};
        public byte[] data;
        private boolean isFilling;
        public int length;
        public int sequenceExtensionPosition;

        public CsdBuffer(int i7) {
            this.data = new byte[i7];
        }

        public void onData(byte[] bArr, int i7, int i8) {
            if (this.isFilling) {
                int i9 = i8 - i7;
                byte[] bArr2 = this.data;
                int length = bArr2.length;
                int i10 = this.length;
                if (length < i10 + i9) {
                    this.data = Arrays.copyOf(bArr2, (i10 + i9) * 2);
                }
                System.arraycopy(bArr, i7, this.data, this.length, i9);
                this.length += i9;
            }
        }

        public boolean onStartCode(int i7, int i8) {
            if (this.isFilling) {
                int i9 = this.length - i8;
                this.length = i9;
                if (this.sequenceExtensionPosition != 0 || i7 != H262Reader.START_EXTENSION) {
                    this.isFilling = false;
                    return true;
                }
                this.sequenceExtensionPosition = i9;
            } else if (i7 == H262Reader.START_SEQUENCE_HEADER) {
                this.isFilling = true;
            }
            byte[] bArr = START_CODE;
            onData(bArr, 0, bArr.length);
            return false;
        }

        public void reset() {
            this.isFilling = false;
            this.length = 0;
            this.sequenceExtensionPosition = 0;
        }
    }

    public H262Reader() {
        this(null);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0073  */
    /* JADX WARN: Code duplicated, block: B:16:0x0078  */
    /* JADX WARN: Code duplicated, block: B:18:0x0087  */
    /* JADX WARN: Code duplicated, block: B:20:0x0098  */
    private static Pair<Format, Long> parseCsdBuffer(CsdBuffer csdBuffer, String str) {
        float f7;
        int i7;
        float f8;
        int i8;
        long j7;
        double[] dArr;
        double d7;
        int i9;
        int i10;
        byte[] bArrCopyOf = Arrays.copyOf(csdBuffer.data, csdBuffer.length);
        int i11 = bArrCopyOf[4] & 255;
        byte b7 = bArrCopyOf[5];
        int i12 = (i11 << 4) | ((b7 & 255) >> 4);
        int i13 = ((b7 & 15) << 8) | (bArrCopyOf[6] & 255);
        int i14 = (bArrCopyOf[7] & 240) >> 4;
        if (i14 == 2) {
            f7 = i13 * 4;
            i7 = i12 * 3;
        } else {
            if (i14 != 3) {
                if (i14 != 4) {
                    f8 = 1.0f;
                } else {
                    f7 = i13 * 121;
                    i7 = i12 * 100;
                }
                Format formatBuild = new Format.Builder().setId(str).setSampleMimeType(MimeTypes.VIDEO_MPEG2).setWidth(i12).setHeight(i13).setPixelWidthHeightRatio(f8).setInitializationData(Collections.singletonList(bArrCopyOf)).build();
                i8 = (bArrCopyOf[7] & 15) - 1;
                if (i8 >= 0) {
                    dArr = FRAME_RATE_VALUES;
                    if (i8 < dArr.length) {
                        d7 = dArr[i8];
                        byte b8 = bArrCopyOf[csdBuffer.sequenceExtensionPosition + 9];
                        i9 = (b8 & 96) >> 5;
                        i10 = b8 & 31;
                        if (i9 != i10) {
                            d7 *= (((double) i9) + 1.0d) / ((double) (i10 + 1));
                        }
                        j7 = (long) (1000000.0d / d7);
                    } else {
                        j7 = 0;
                    }
                } else {
                    j7 = 0;
                }
                return Pair.create(formatBuild, Long.valueOf(j7));
            }
            f7 = i13 * 16;
            i7 = i12 * 9;
        }
        f8 = f7 / i7;
        Format formatBuild2 = new Format.Builder().setId(str).setSampleMimeType(MimeTypes.VIDEO_MPEG2).setWidth(i12).setHeight(i13).setPixelWidthHeightRatio(f8).setInitializationData(Collections.singletonList(bArrCopyOf)).build();
        i8 = (bArrCopyOf[7] & 15) - 1;
        if (i8 >= 0) {
            dArr = FRAME_RATE_VALUES;
            if (i8 < dArr.length) {
                d7 = dArr[i8];
                byte b9 = bArrCopyOf[csdBuffer.sequenceExtensionPosition + 9];
                i9 = (b9 & 96) >> 5;
                i10 = b9 & 31;
                if (i9 != i10) {
                    d7 *= (((double) i9) + 1.0d) / ((double) (i10 + 1));
                }
                j7 = (long) (1000000.0d / d7);
            } else {
                j7 = 0;
            }
        } else {
            j7 = 0;
        }
        return Pair.create(formatBuild2, Long.valueOf(j7));
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0112  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void consume(ParsableByteArray parsableByteArray) {
        boolean z6;
        int i7;
        Assertions.checkStateNotNull(this.output);
        int position = parsableByteArray.getPosition();
        int iLimit = parsableByteArray.limit();
        byte[] data = parsableByteArray.getData();
        this.totalBytesWritten += (long) parsableByteArray.bytesLeft();
        this.output.sampleData(parsableByteArray, parsableByteArray.bytesLeft());
        while (true) {
            int iFindNalUnit = NalUnitUtil.findNalUnit(data, position, iLimit, this.prefixFlags);
            if (iFindNalUnit == iLimit) {
                break;
            }
            int i8 = iFindNalUnit + 3;
            int i9 = parsableByteArray.getData()[i8] & 255;
            int i10 = iFindNalUnit - position;
            if (!this.hasOutputFormat) {
                if (i10 > 0) {
                    this.csdBuffer.onData(data, position, iFindNalUnit);
                }
                if (this.csdBuffer.onStartCode(i9, i10 < 0 ? -i10 : 0)) {
                    Pair<Format, Long> csdBuffer = parseCsdBuffer(this.csdBuffer, (String) Assertions.checkNotNull(this.formatId));
                    this.output.format((Format) csdBuffer.first);
                    this.frameDurationUs = ((Long) csdBuffer.second).longValue();
                    this.hasOutputFormat = true;
                }
            }
            NalUnitTargetBuffer nalUnitTargetBuffer = this.userData;
            if (nalUnitTargetBuffer != null) {
                if (i10 > 0) {
                    nalUnitTargetBuffer.appendToNalUnit(data, position, iFindNalUnit);
                    i7 = 0;
                } else {
                    i7 = -i10;
                }
                if (this.userData.endNalUnit(i7)) {
                    NalUnitTargetBuffer nalUnitTargetBuffer2 = this.userData;
                    ((ParsableByteArray) Util.castNonNull(this.userDataParsable)).reset(this.userData.nalData, NalUnitUtil.unescapeStream(nalUnitTargetBuffer2.nalData, nalUnitTargetBuffer2.nalLength));
                    ((UserDataReader) Util.castNonNull(this.userDataReader)).consume(this.sampleTimeUs, this.userDataParsable);
                }
                if (i9 == START_USER_DATA && parsableByteArray.getData()[iFindNalUnit + 2] == 1) {
                    this.userData.startNalUnit(i9);
                }
            }
            if (i9 == 0 || i9 == START_SEQUENCE_HEADER) {
                int i11 = iLimit - iFindNalUnit;
                if (this.sampleHasPicture && this.hasOutputFormat) {
                    long j7 = this.sampleTimeUs;
                    if (j7 != C.TIME_UNSET) {
                        this.output.sampleMetadata(j7, this.sampleIsKeyframe ? 1 : 0, ((int) (this.totalBytesWritten - this.samplePosition)) - i11, i11, null);
                    }
                }
                if (!this.startedFirstSample || this.sampleHasPicture) {
                    this.samplePosition = this.totalBytesWritten - ((long) i11);
                    long j8 = this.pesTimeUs;
                    if (j8 == C.TIME_UNSET) {
                        long j9 = this.sampleTimeUs;
                        j8 = j9 != C.TIME_UNSET ? j9 + this.frameDurationUs : -9223372036854775807L;
                    }
                    this.sampleTimeUs = j8;
                    this.sampleIsKeyframe = false;
                    this.pesTimeUs = C.TIME_UNSET;
                    z6 = true;
                    this.startedFirstSample = true;
                } else {
                    z6 = true;
                }
                this.sampleHasPicture = i9 == 0 ? z6 : false;
            } else if (i9 == START_GROUP) {
                this.sampleIsKeyframe = true;
            }
            position = i8;
        }
        if (!this.hasOutputFormat) {
            this.csdBuffer.onData(data, position, iLimit);
        }
        NalUnitTargetBuffer nalUnitTargetBuffer3 = this.userData;
        if (nalUnitTargetBuffer3 != null) {
            nalUnitTargetBuffer3.appendToNalUnit(data, position, iLimit);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void createTracks(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.generateNewId();
        this.formatId = trackIdGenerator.getFormatId();
        this.output = extractorOutput.track(trackIdGenerator.getTrackId(), 2);
        UserDataReader userDataReader = this.userDataReader;
        if (userDataReader != null) {
            userDataReader.createTracks(extractorOutput, trackIdGenerator);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void packetFinished() {
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void packetStarted(long j7, int i7) {
        this.pesTimeUs = j7;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.ElementaryStreamReader
    public void seek() {
        NalUnitUtil.clearPrefixFlags(this.prefixFlags);
        this.csdBuffer.reset();
        NalUnitTargetBuffer nalUnitTargetBuffer = this.userData;
        if (nalUnitTargetBuffer != null) {
            nalUnitTargetBuffer.reset();
        }
        this.totalBytesWritten = 0L;
        this.startedFirstSample = false;
        this.pesTimeUs = C.TIME_UNSET;
        this.sampleTimeUs = C.TIME_UNSET;
    }

    H262Reader(@Nullable UserDataReader userDataReader) {
        this.userDataReader = userDataReader;
        this.prefixFlags = new boolean[4];
        this.csdBuffer = new CsdBuffer(128);
        if (userDataReader != null) {
            this.userData = new NalUnitTargetBuffer(START_USER_DATA, 128);
            this.userDataParsable = new ParsableByteArray();
        } else {
            this.userData = null;
            this.userDataParsable = null;
        }
        this.pesTimeUs = C.TIME_UNSET;
        this.sampleTimeUs = C.TIME_UNSET;
    }
}
