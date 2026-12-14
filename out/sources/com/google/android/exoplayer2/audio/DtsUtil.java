package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;
import androidx.mediarouter.media.MediaRouterJellybean;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableBitArray;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class DtsUtil {
    public static final int DTS_HD_MAX_RATE_BYTES_PER_SECOND = 2250000;
    public static final int DTS_MAX_RATE_BYTES_PER_SECOND = 192000;
    private static final byte FIRST_BYTE_14B_BE = 31;
    private static final byte FIRST_BYTE_14B_LE = -1;
    private static final byte FIRST_BYTE_BE = 127;
    private static final byte FIRST_BYTE_LE = -2;
    private static final int SYNC_VALUE_14B_BE = 536864768;
    private static final int SYNC_VALUE_14B_LE = -14745368;
    private static final int SYNC_VALUE_BE = 2147385345;
    private static final int SYNC_VALUE_LE = -25230976;
    private static final int[] CHANNELS_BY_AMODE = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    private static final int[] SAMPLE_RATE_BY_SFREQ = {-1, 8000, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, OpusUtil.SAMPLE_RATE, -1, -1};
    private static final int[] TWICE_BITRATE_KBPS_BY_RATE = {64, 112, 128, PsExtractor.AUDIO_STREAM, 224, 256, 384, 448, 512, 640, 768, MediaRouterJellybean.DEVICE_OUT_BLUETOOTH, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    private DtsUtil() {
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0060  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    public static int getDtsFrameSize(byte[] bArr) {
        int i7;
        byte b7;
        int i8;
        int i9;
        byte b8;
        boolean z6 = false;
        byte b9 = bArr[0];
        if (b9 != -2) {
            if (b9 == -1) {
                i9 = ((bArr[7] & 3) << 12) | ((bArr[6] & 255) << 4);
                b8 = bArr[9];
            } else if (b9 != 31) {
                i7 = ((bArr[5] & 3) << 12) | ((bArr[6] & 255) << 4);
                b7 = bArr[7];
            } else {
                i9 = ((bArr[6] & 3) << 12) | ((bArr[7] & 255) << 4);
                b8 = bArr[8];
            }
            i8 = (((b8 & 60) >> 2) | i9) + 1;
            z6 = true;
            if (z6) {
                return (i8 * 16) / 14;
            }
            return i8;
        }
        i7 = ((bArr[4] & 3) << 12) | ((bArr[7] & 255) << 4);
        b7 = bArr[6];
        i8 = (((b7 & 240) >> 4) | i7) + 1;
        if (z6) {
            return (i8 * 16) / 14;
        }
        return i8;
    }

    private static ParsableBitArray getNormalizedFrameHeader(byte[] bArr) {
        if (bArr[0] == 127) {
            return new ParsableBitArray(bArr);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        if (isLittleEndianFrameHeader(bArrCopyOf)) {
            for (int i7 = 0; i7 < bArrCopyOf.length - 1; i7 += 2) {
                byte b7 = bArrCopyOf[i7];
                int i8 = i7 + 1;
                bArrCopyOf[i7] = bArrCopyOf[i8];
                bArrCopyOf[i8] = b7;
            }
        }
        ParsableBitArray parsableBitArray = new ParsableBitArray(bArrCopyOf);
        if (bArrCopyOf[0] == 31) {
            ParsableBitArray parsableBitArray2 = new ParsableBitArray(bArrCopyOf);
            while (parsableBitArray2.bitsLeft() >= 16) {
                parsableBitArray2.skipBits(2);
                parsableBitArray.putInt(parsableBitArray2.readBits(14), 14);
            }
        }
        parsableBitArray.reset(bArrCopyOf);
        return parsableBitArray;
    }

    private static boolean isLittleEndianFrameHeader(byte[] bArr) {
        byte b7 = bArr[0];
        return b7 == -2 || b7 == -1;
    }

    public static boolean isSyncWord(int i7) {
        return i7 == SYNC_VALUE_BE || i7 == SYNC_VALUE_LE || i7 == SYNC_VALUE_14B_BE || i7 == SYNC_VALUE_14B_LE;
    }

    public static int parseDtsAudioSampleCount(byte[] bArr) {
        int i7;
        byte b7;
        int i8;
        byte b8;
        byte b9 = bArr[0];
        if (b9 != -2) {
            if (b9 == -1) {
                i7 = (bArr[4] & 7) << 4;
                b8 = bArr[7];
            } else if (b9 != 31) {
                i7 = (bArr[4] & 1) << 6;
                b7 = bArr[5];
            } else {
                i7 = (bArr[5] & 7) << 4;
                b8 = bArr[6];
            }
            i8 = b8 & 60;
            return (((i8 >> 2) | i7) + 1) * 32;
        }
        i7 = (bArr[5] & 1) << 6;
        b7 = bArr[4];
        i8 = b7 & 252;
        return (((i8 >> 2) | i7) + 1) * 32;
    }

    public static Format parseDtsFormat(byte[] bArr, @Nullable String str, @Nullable String str2, @Nullable DrmInitData drmInitData) {
        ParsableBitArray normalizedFrameHeader = getNormalizedFrameHeader(bArr);
        normalizedFrameHeader.skipBits(60);
        int i7 = CHANNELS_BY_AMODE[normalizedFrameHeader.readBits(6)];
        int i8 = SAMPLE_RATE_BY_SFREQ[normalizedFrameHeader.readBits(4)];
        int bits = normalizedFrameHeader.readBits(5);
        int[] iArr = TWICE_BITRATE_KBPS_BY_RATE;
        int i9 = bits >= iArr.length ? -1 : (iArr[bits] * 1000) / 2;
        normalizedFrameHeader.skipBits(10);
        return new Format.Builder().setId(str).setSampleMimeType(MimeTypes.AUDIO_DTS).setAverageBitrate(i9).setChannelCount(i7 + (normalizedFrameHeader.readBits(2) > 0 ? 1 : 0)).setSampleRate(i8).setDrmInitData(drmInitData).setLanguage(str2).build();
    }

    public static int parseDtsAudioSampleCount(ByteBuffer byteBuffer) {
        int i7;
        byte b7;
        int i8;
        byte b8;
        int iPosition = byteBuffer.position();
        byte b9 = byteBuffer.get(iPosition);
        if (b9 != -2) {
            if (b9 == -1) {
                i7 = (byteBuffer.get(iPosition + 4) & 7) << 4;
                b8 = byteBuffer.get(iPosition + 7);
            } else if (b9 != 31) {
                i7 = (byteBuffer.get(iPosition + 4) & 1) << 6;
                b7 = byteBuffer.get(iPosition + 5);
            } else {
                i7 = (byteBuffer.get(iPosition + 5) & 7) << 4;
                b8 = byteBuffer.get(iPosition + 6);
            }
            i8 = b8 & 60;
            return (((i8 >> 2) | i7) + 1) * 32;
        }
        i7 = (byteBuffer.get(iPosition + 5) & 1) << 6;
        b7 = byteBuffer.get(iPosition + 4);
        i8 = b7 & 252;
        return (((i8 >> 2) | i7) + 1) * 32;
    }
}
