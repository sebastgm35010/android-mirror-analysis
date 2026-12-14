package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.common.primitives.SignedBytes;
import com.google.logging.type.LogSeverity;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class Ac4Util {
    public static final int AC40_SYNCWORD = 44096;
    public static final int AC41_SYNCWORD = 44097;
    private static final int CHANNEL_COUNT_2 = 2;
    public static final int HEADER_SIZE_FOR_PARSER = 16;
    public static final int MAX_RATE_BYTES_PER_SECOND = 336000;
    private static final int[] SAMPLE_COUNT = {PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT, 2000, 1920, 1601, 1600, 1001, 1000, 960, LogSeverity.EMERGENCY_VALUE, LogSeverity.EMERGENCY_VALUE, 480, 400, 400, 2048};
    public static final int SAMPLE_HEADER_SIZE = 7;

    public static final class SyncFrameInfo {
        public final int bitstreamVersion;
        public final int channelCount;
        public final int frameSize;
        public final int sampleCount;
        public final int sampleRate;

        private SyncFrameInfo(int i7, int i8, int i9, int i10, int i11) {
            this.bitstreamVersion = i7;
            this.channelCount = i8;
            this.sampleRate = i9;
            this.frameSize = i10;
            this.sampleCount = i11;
        }
    }

    private Ac4Util() {
    }

    public static void getAc4SampleHeader(int i7, ParsableByteArray parsableByteArray) {
        parsableByteArray.reset(7);
        byte[] data = parsableByteArray.getData();
        data[0] = -84;
        data[1] = SignedBytes.MAX_POWER_OF_TWO;
        data[2] = -1;
        data[3] = -1;
        data[4] = (byte) ((i7 >> 16) & 255);
        data[5] = (byte) ((i7 >> 8) & 255);
        data[6] = (byte) (i7 & 255);
    }

    public static Format parseAc4AnnexEFormat(ParsableByteArray parsableByteArray, String str, String str2, @Nullable DrmInitData drmInitData) {
        parsableByteArray.skipBytes(1);
        return new Format.Builder().setId(str).setSampleMimeType(MimeTypes.AUDIO_AC4).setChannelCount(2).setSampleRate(((parsableByteArray.readUnsignedByte() & 32) >> 5) == 1 ? OpusUtil.SAMPLE_RATE : 44100).setDrmInitData(drmInitData).setLanguage(str2).build();
    }

    public static int parseAc4SyncframeAudioSampleCount(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return parseAc4SyncframeInfo(new ParsableBitArray(bArr)).sampleCount;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0082  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0090  */
    public static SyncFrameInfo parseAc4SyncframeInfo(ParsableBitArray parsableBitArray) {
        int i7;
        int i8;
        int bits = parsableBitArray.readBits(16);
        int bits2 = parsableBitArray.readBits(16);
        if (bits2 == 65535) {
            bits2 = parsableBitArray.readBits(24);
            i7 = 7;
        } else {
            i7 = 4;
        }
        int i9 = bits2 + i7;
        if (bits == 44097) {
            i9 += 2;
        }
        int i10 = i9;
        int bits3 = parsableBitArray.readBits(2);
        if (bits3 == 3) {
            bits3 += readVariableBits(parsableBitArray, 2);
        }
        int i11 = bits3;
        int bits4 = parsableBitArray.readBits(10);
        if (parsableBitArray.readBit() && parsableBitArray.readBits(3) > 0) {
            parsableBitArray.skipBits(2);
        }
        int i12 = parsableBitArray.readBit() ? 48000 : 44100;
        int bits5 = parsableBitArray.readBits(4);
        if (i12 == 44100 && bits5 == 13) {
            i8 = SAMPLE_COUNT[bits5];
        } else if (i12 == 48000) {
            int[] iArr = SAMPLE_COUNT;
            if (bits5 < iArr.length) {
                int i13 = iArr[bits5];
                int i14 = bits4 % 5;
                if (i14 == 1) {
                    if (bits5 != 3 || bits5 == 8) {
                        i13++;
                    }
                } else if (i14 != 2) {
                    if (i14 != 3) {
                        if (i14 == 4 && (bits5 == 3 || bits5 == 8 || bits5 == 11)) {
                            i13++;
                        }
                    } else if (bits5 != 3) {
                        i13++;
                    } else {
                        i13++;
                    }
                } else if (bits5 == 8 || bits5 == 11) {
                    i13++;
                }
                i8 = i13;
            } else {
                i8 = 0;
            }
        } else {
            i8 = 0;
        }
        return new SyncFrameInfo(i11, 2, i12, i10, i8);
    }

    public static int parseAc4SyncframeSize(byte[] bArr, int i7) {
        int i8 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i9 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        if (i9 == 65535) {
            i9 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        } else {
            i8 = 4;
        }
        if (i7 == 44097) {
            i8 += 2;
        }
        return i9 + i8;
    }

    private static int readVariableBits(ParsableBitArray parsableBitArray, int i7) {
        int i8 = 0;
        while (true) {
            int bits = i8 + parsableBitArray.readBits(i7);
            if (!parsableBitArray.readBit()) {
                return bits;
            }
            i8 = (bits + 1) << i7;
        }
    }
}
