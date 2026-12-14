package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Util;
import com.google.common.primitives.Ints;

/* JADX INFO: loaded from: classes3.dex */
public class DefaultAudioTrackBufferSizeProvider implements DefaultAudioSink.AudioTrackBufferSizeProvider {
    private static final int AC3_BUFFER_MULTIPLICATION_FACTOR = 2;
    private static final int MAX_PCM_BUFFER_DURATION_US = 750000;
    private static final int MIN_PCM_BUFFER_DURATION_US = 250000;
    private static final int OFFLOAD_BUFFER_DURATION_US = 50000000;
    private static final int PASSTHROUGH_BUFFER_DURATION_US = 250000;
    private static final int PCM_BUFFER_MULTIPLICATION_FACTOR = 4;
    public final int ac3BufferMultiplicationFactor;
    protected final int maxPcmBufferDurationUs;
    protected final int minPcmBufferDurationUs;
    protected final int offloadBufferDurationUs;
    protected final int passthroughBufferDurationUs;
    protected final int pcmBufferMultiplicationFactor;

    public static class Builder {
        private int minPcmBufferDurationUs = 250000;
        private int maxPcmBufferDurationUs = DefaultAudioTrackBufferSizeProvider.MAX_PCM_BUFFER_DURATION_US;
        private int pcmBufferMultiplicationFactor = 4;
        private int passthroughBufferDurationUs = 250000;
        private int offloadBufferDurationUs = DefaultAudioTrackBufferSizeProvider.OFFLOAD_BUFFER_DURATION_US;
        private int ac3BufferMultiplicationFactor = 2;

        public DefaultAudioTrackBufferSizeProvider build() {
            return new DefaultAudioTrackBufferSizeProvider(this);
        }

        public Builder setAc3BufferMultiplicationFactor(int i7) {
            this.ac3BufferMultiplicationFactor = i7;
            return this;
        }

        public Builder setMaxPcmBufferDurationUs(int i7) {
            this.maxPcmBufferDurationUs = i7;
            return this;
        }

        public Builder setMinPcmBufferDurationUs(int i7) {
            this.minPcmBufferDurationUs = i7;
            return this;
        }

        public Builder setOffloadBufferDurationUs(int i7) {
            this.offloadBufferDurationUs = i7;
            return this;
        }

        public Builder setPassthroughBufferDurationUs(int i7) {
            this.passthroughBufferDurationUs = i7;
            return this;
        }

        public Builder setPcmBufferMultiplicationFactor(int i7) {
            this.pcmBufferMultiplicationFactor = i7;
            return this;
        }
    }

    protected DefaultAudioTrackBufferSizeProvider(Builder builder) {
        this.minPcmBufferDurationUs = builder.minPcmBufferDurationUs;
        this.maxPcmBufferDurationUs = builder.maxPcmBufferDurationUs;
        this.pcmBufferMultiplicationFactor = builder.pcmBufferMultiplicationFactor;
        this.passthroughBufferDurationUs = builder.passthroughBufferDurationUs;
        this.offloadBufferDurationUs = builder.offloadBufferDurationUs;
        this.ac3BufferMultiplicationFactor = builder.ac3BufferMultiplicationFactor;
    }

    protected static int durationUsToBytes(int i7, int i8, int i9) {
        return Ints.checkedCast(((((long) i7) * ((long) i8)) * ((long) i9)) / 1000000);
    }

    protected static int getMaximumEncodedRateBytesPerSecond(int i7) {
        switch (i7) {
            case 5:
                return Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND;
            case 6:
            case 18:
                return Ac3Util.E_AC3_MAX_RATE_BYTES_PER_SECOND;
            case 7:
                return DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND;
            case 8:
                return DtsUtil.DTS_HD_MAX_RATE_BYTES_PER_SECOND;
            case 9:
                return MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND;
            case 10:
                return 100000;
            case 11:
                return AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND;
            case 12:
                return AacUtil.AAC_HE_V2_MAX_RATE_BYTES_PER_SECOND;
            case 13:
            default:
                throw new IllegalArgumentException();
            case 14:
                return Ac3Util.TRUEHD_MAX_RATE_BYTES_PER_SECOND;
            case 15:
                return 8000;
            case 16:
                return AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND;
            case 17:
                return Ac4Util.MAX_RATE_BYTES_PER_SECOND;
        }
    }

    protected int get1xBufferSizeInBytes(int i7, int i8, int i9, int i10, int i11) {
        if (i9 == 0) {
            return getPcmBufferSizeInBytes(i7, i11, i10);
        }
        if (i9 == 1) {
            return getOffloadBufferSizeInBytes(i8);
        }
        if (i9 == 2) {
            return getPassthroughBufferSizeInBytes(i8);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.exoplayer2.audio.DefaultAudioSink.AudioTrackBufferSizeProvider
    public int getBufferSizeInBytes(int i7, int i8, int i9, int i10, int i11, double d7) {
        return (((Math.max(i7, (int) (((double) get1xBufferSizeInBytes(i7, i8, i9, i10, i11)) * d7)) + i10) - 1) / i10) * i10;
    }

    protected int getOffloadBufferSizeInBytes(int i7) {
        return Ints.checkedCast((((long) this.offloadBufferDurationUs) * ((long) getMaximumEncodedRateBytesPerSecond(i7))) / 1000000);
    }

    protected int getPassthroughBufferSizeInBytes(int i7) {
        int i8 = this.passthroughBufferDurationUs;
        if (i7 == 5) {
            i8 *= this.ac3BufferMultiplicationFactor;
        }
        return Ints.checkedCast((((long) i8) * ((long) getMaximumEncodedRateBytesPerSecond(i7))) / 1000000);
    }

    protected int getPcmBufferSizeInBytes(int i7, int i8, int i9) {
        return Util.constrainValue(i7 * this.pcmBufferMultiplicationFactor, durationUsToBytes(this.minPcmBufferDurationUs, i8, i9), durationUsToBytes(this.maxPcmBufferDurationUs, i8, i9));
    }
}
