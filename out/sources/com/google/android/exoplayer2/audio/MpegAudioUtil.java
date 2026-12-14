package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes3.dex */
public final class MpegAudioUtil {
    public static final int MAX_FRAME_SIZE_BYTES = 4096;
    private static final int SAMPLES_PER_FRAME_L1 = 384;
    private static final int SAMPLES_PER_FRAME_L2 = 1152;
    private static final int SAMPLES_PER_FRAME_L3_V1 = 1152;
    private static final int SAMPLES_PER_FRAME_L3_V2 = 576;
    private static final String[] MIME_TYPE_BY_LAYER = {MimeTypes.AUDIO_MPEG_L1, MimeTypes.AUDIO_MPEG_L2, MimeTypes.AUDIO_MPEG};
    private static final int[] SAMPLING_RATE_V1 = {44100, OpusUtil.SAMPLE_RATE, 32000};
    private static final int[] BITRATE_V1_L1 = {32000, 64000, 96000, 128000, 160000, DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 288000, 320000, 352000, 384000, 416000, 448000};
    private static final int[] BITRATE_V2_L1 = {32000, OpusUtil.SAMPLE_RATE, 56000, 64000, Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 144000, 160000, 176000, DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND};
    private static final int[] BITRATE_V1_L2 = {32000, OpusUtil.SAMPLE_RATE, 56000, 64000, Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 160000, DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 320000, 384000};
    public static final int MAX_RATE_BYTES_PER_SECOND = 40000;
    private static final int[] BITRATE_V1_L3 = {32000, MAX_RATE_BYTES_PER_SECOND, OpusUtil.SAMPLE_RATE, 56000, 64000, Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 160000, DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 320000};
    private static final int[] BITRATE_V2 = {8000, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 24000, 32000, MAX_RATE_BYTES_PER_SECOND, OpusUtil.SAMPLE_RATE, 56000, 64000, Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, 128000, 144000, 160000};

    public static final class Header {
        public int bitrate;
        public int channels;
        public int frameSize;

        @Nullable
        public String mimeType;
        public int sampleRate;
        public int samplesPerFrame;
        public int version;

        public boolean setForHeaderData(int i7) {
            int i8;
            int i9;
            int i10;
            int i11;
            if (!MpegAudioUtil.isMagicPresent(i7) || (i8 = (i7 >>> 19) & 3) == 1 || (i9 = (i7 >>> 17) & 3) == 0 || (i10 = (i7 >>> 12) & 15) == 0 || i10 == 15 || (i11 = (i7 >>> 10) & 3) == 3) {
                return false;
            }
            this.version = i8;
            this.mimeType = MpegAudioUtil.MIME_TYPE_BY_LAYER[3 - i9];
            int i12 = MpegAudioUtil.SAMPLING_RATE_V1[i11];
            this.sampleRate = i12;
            if (i8 == 2) {
                this.sampleRate = i12 / 2;
            } else if (i8 == 0) {
                this.sampleRate = i12 / 4;
            }
            int i13 = (i7 >>> 9) & 1;
            this.samplesPerFrame = MpegAudioUtil.getFrameSizeInSamples(i8, i9);
            if (i9 == 3) {
                int i14 = i8 == 3 ? MpegAudioUtil.BITRATE_V1_L1[i10 - 1] : MpegAudioUtil.BITRATE_V2_L1[i10 - 1];
                this.bitrate = i14;
                this.frameSize = (((i14 * 12) / this.sampleRate) + i13) * 4;
            } else {
                if (i8 == 3) {
                    int i15 = i9 == 2 ? MpegAudioUtil.BITRATE_V1_L2[i10 - 1] : MpegAudioUtil.BITRATE_V1_L3[i10 - 1];
                    this.bitrate = i15;
                    this.frameSize = ((i15 * 144) / this.sampleRate) + i13;
                } else {
                    int i16 = MpegAudioUtil.BITRATE_V2[i10 - 1];
                    this.bitrate = i16;
                    this.frameSize = (((i9 == 1 ? 72 : 144) * i16) / this.sampleRate) + i13;
                }
            }
            this.channels = ((i7 >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }
    }

    private MpegAudioUtil() {
    }

    public static int getFrameSize(int i7) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        if (!isMagicPresent(i7) || (i8 = (i7 >>> 19) & 3) == 1 || (i9 = (i7 >>> 17) & 3) == 0 || (i10 = (i7 >>> 12) & 15) == 0 || i10 == 15 || (i11 = (i7 >>> 10) & 3) == 3) {
            return -1;
        }
        int i13 = SAMPLING_RATE_V1[i11];
        if (i8 == 2) {
            i13 /= 2;
        } else if (i8 == 0) {
            i13 /= 4;
        }
        int i14 = (i7 >>> 9) & 1;
        if (i9 == 3) {
            return ((((i8 == 3 ? BITRATE_V1_L1[i10 - 1] : BITRATE_V2_L1[i10 - 1]) * 12) / i13) + i14) * 4;
        }
        if (i8 == 3) {
            i12 = i9 == 2 ? BITRATE_V1_L2[i10 - 1] : BITRATE_V1_L3[i10 - 1];
        } else {
            i12 = BITRATE_V2[i10 - 1];
        }
        if (i8 == 3) {
            return ((i12 * 144) / i13) + i14;
        }
        return (((i9 == 1 ? 72 : 144) * i12) / i13) + i14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getFrameSizeInSamples(int i7, int i8) {
        if (i8 == 1) {
            if (i7 == 3) {
                return 1152;
            }
            return SAMPLES_PER_FRAME_L3_V2;
        }
        if (i8 == 2) {
            return 1152;
        }
        if (i8 == 3) {
            return SAMPLES_PER_FRAME_L1;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isMagicPresent(int i7) {
        return (i7 & (-2097152)) == -2097152;
    }

    public static int parseMpegAudioFrameSampleCount(int i7) {
        int i8;
        int i9;
        if (!isMagicPresent(i7) || (i8 = (i7 >>> 19) & 3) == 1 || (i9 = (i7 >>> 17) & 3) == 0) {
            return -1;
        }
        int i10 = (i7 >>> 12) & 15;
        int i11 = (i7 >>> 10) & 3;
        if (i10 == 0 || i10 == 15 || i11 == 3) {
            return -1;
        }
        return getFrameSizeInSamples(i8, i9);
    }
}
