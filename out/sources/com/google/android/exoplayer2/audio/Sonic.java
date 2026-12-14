package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Assertions;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class Sonic {
    private static final int AMDF_FREQUENCY = 4000;
    private static final int BYTES_PER_SAMPLE = 2;
    private static final int MAXIMUM_PITCH = 400;
    private static final int MINIMUM_PITCH = 65;
    private final int channelCount;
    private final short[] downSampleBuffer;
    private short[] inputBuffer;
    private int inputFrameCount;
    private final int inputSampleRateHz;
    private int maxDiff;
    private final int maxPeriod;
    private final int maxRequiredFrameCount;
    private int minDiff;
    private final int minPeriod;
    private int newRatePosition;
    private int oldRatePosition;
    private short[] outputBuffer;
    private int outputFrameCount;
    private final float pitch;
    private short[] pitchBuffer;
    private int pitchFrameCount;
    private int prevMinDiff;
    private int prevPeriod;
    private final float rate;
    private int remainingInputToCopyFrameCount;
    private final float speed;

    public Sonic(int i7, int i8, float f7, float f8, int i9) {
        this.inputSampleRateHz = i7;
        this.channelCount = i8;
        this.speed = f7;
        this.pitch = f8;
        this.rate = i7 / i9;
        this.minPeriod = i7 / 400;
        int i10 = i7 / 65;
        this.maxPeriod = i10;
        int i11 = i10 * 2;
        this.maxRequiredFrameCount = i11;
        this.downSampleBuffer = new short[i11];
        this.inputBuffer = new short[i11 * i8];
        this.outputBuffer = new short[i11 * i8];
        this.pitchBuffer = new short[i11 * i8];
    }

    private void adjustRate(float f7, int i7) {
        int i8;
        int i9;
        if (this.outputFrameCount == i7) {
            return;
        }
        int i10 = this.inputSampleRateHz;
        int i11 = (int) (i10 / f7);
        while (true) {
            if (i11 <= 16384 && i10 <= 16384) {
                break;
            }
            i11 /= 2;
            i10 /= 2;
        }
        moveNewSamplesToPitchBuffer(i7);
        int i12 = 0;
        while (true) {
            int i13 = this.pitchFrameCount;
            if (i12 >= i13 - 1) {
                removePitchFrames(i13 - 1);
                return;
            }
            while (true) {
                i8 = this.oldRatePosition;
                int i14 = (i8 + 1) * i11;
                i9 = this.newRatePosition;
                if (i14 <= i9 * i10) {
                    break;
                }
                this.outputBuffer = ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, 1);
                int i15 = 0;
                while (true) {
                    int i16 = this.channelCount;
                    if (i15 < i16) {
                        this.outputBuffer[(this.outputFrameCount * i16) + i15] = interpolate(this.pitchBuffer, (i16 * i12) + i15, i10, i11);
                        i15++;
                    }
                }
                this.newRatePosition++;
                this.outputFrameCount++;
            }
            int i17 = i8 + 1;
            this.oldRatePosition = i17;
            if (i17 == i10) {
                this.oldRatePosition = 0;
                Assertions.checkState(i9 == i11);
                this.newRatePosition = 0;
            }
            i12++;
        }
    }

    private void changeSpeed(float f7) {
        int iSkipPitchPeriod;
        int i7 = this.inputFrameCount;
        if (i7 < this.maxRequiredFrameCount) {
            return;
        }
        int i8 = 0;
        do {
            if (this.remainingInputToCopyFrameCount > 0) {
                iSkipPitchPeriod = copyInputToOutput(i8);
            } else {
                int iFindPitchPeriod = findPitchPeriod(this.inputBuffer, i8);
                iSkipPitchPeriod = ((double) f7) > 1.0d ? iFindPitchPeriod + skipPitchPeriod(this.inputBuffer, i8, f7, iFindPitchPeriod) : insertPitchPeriod(this.inputBuffer, i8, f7, iFindPitchPeriod);
            }
            i8 += iSkipPitchPeriod;
        } while (this.maxRequiredFrameCount + i8 <= i7);
        removeProcessedInputFrames(i8);
    }

    private int copyInputToOutput(int i7) {
        int iMin = Math.min(this.maxRequiredFrameCount, this.remainingInputToCopyFrameCount);
        copyToOutput(this.inputBuffer, i7, iMin);
        this.remainingInputToCopyFrameCount -= iMin;
        return iMin;
    }

    private void copyToOutput(short[] sArr, int i7, int i8) {
        short[] sArrEnsureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, i8);
        this.outputBuffer = sArrEnsureSpaceForAdditionalFrames;
        int i9 = this.channelCount;
        System.arraycopy(sArr, i7 * i9, sArrEnsureSpaceForAdditionalFrames, this.outputFrameCount * i9, i9 * i8);
        this.outputFrameCount += i8;
    }

    private void downSampleInput(short[] sArr, int i7, int i8) {
        int i9 = this.maxRequiredFrameCount / i8;
        int i10 = this.channelCount;
        int i11 = i8 * i10;
        int i12 = i7 * i10;
        for (int i13 = 0; i13 < i9; i13++) {
            int i14 = 0;
            for (int i15 = 0; i15 < i11; i15++) {
                i14 += sArr[(i13 * i11) + i12 + i15];
            }
            this.downSampleBuffer[i13] = (short) (i14 / i11);
        }
    }

    private short[] ensureSpaceForAdditionalFrames(short[] sArr, int i7, int i8) {
        int length = sArr.length;
        int i9 = this.channelCount;
        int i10 = length / i9;
        return i7 + i8 <= i10 ? sArr : Arrays.copyOf(sArr, (((i10 * 3) / 2) + i8) * i9);
    }

    private int findPitchPeriod(short[] sArr, int i7) {
        int iFindPitchPeriodInRange;
        int i8 = this.inputSampleRateHz;
        int i9 = i8 > AMDF_FREQUENCY ? i8 / AMDF_FREQUENCY : 1;
        if (this.channelCount == 1 && i9 == 1) {
            iFindPitchPeriodInRange = findPitchPeriodInRange(sArr, i7, this.minPeriod, this.maxPeriod);
        } else {
            downSampleInput(sArr, i7, i9);
            int iFindPitchPeriodInRange2 = findPitchPeriodInRange(this.downSampleBuffer, 0, this.minPeriod / i9, this.maxPeriod / i9);
            if (i9 != 1) {
                int i10 = iFindPitchPeriodInRange2 * i9;
                int i11 = i9 * 4;
                int i12 = i10 - i11;
                int i13 = i10 + i11;
                int i14 = this.minPeriod;
                if (i12 < i14) {
                    i12 = i14;
                }
                int i15 = this.maxPeriod;
                if (i13 > i15) {
                    i13 = i15;
                }
                if (this.channelCount == 1) {
                    iFindPitchPeriodInRange = findPitchPeriodInRange(sArr, i7, i12, i13);
                } else {
                    downSampleInput(sArr, i7, 1);
                    iFindPitchPeriodInRange = findPitchPeriodInRange(this.downSampleBuffer, 0, i12, i13);
                }
            } else {
                iFindPitchPeriodInRange = iFindPitchPeriodInRange2;
            }
        }
        int i16 = previousPeriodBetter(this.minDiff, this.maxDiff) ? this.prevPeriod : iFindPitchPeriodInRange;
        this.prevMinDiff = this.minDiff;
        this.prevPeriod = iFindPitchPeriodInRange;
        return i16;
    }

    private int findPitchPeriodInRange(short[] sArr, int i7, int i8, int i9) {
        int i10 = i7 * this.channelCount;
        int i11 = 255;
        int i12 = 1;
        int i13 = 0;
        int i14 = 0;
        while (i8 <= i9) {
            int iAbs = 0;
            for (int i15 = 0; i15 < i8; i15++) {
                iAbs += Math.abs(sArr[i10 + i15] - sArr[(i10 + i8) + i15]);
            }
            if (iAbs * i13 < i12 * i8) {
                i13 = i8;
                i12 = iAbs;
            }
            if (iAbs * i11 > i14 * i8) {
                i11 = i8;
                i14 = iAbs;
            }
            i8++;
        }
        this.minDiff = i12 / i13;
        this.maxDiff = i14 / i11;
        return i13;
    }

    private int insertPitchPeriod(short[] sArr, int i7, float f7, int i8) {
        int i9;
        if (f7 < 0.5f) {
            i9 = (int) ((i8 * f7) / (1.0f - f7));
        } else {
            this.remainingInputToCopyFrameCount = (int) ((i8 * ((2.0f * f7) - 1.0f)) / (1.0f - f7));
            i9 = i8;
        }
        int i10 = i8 + i9;
        short[] sArrEnsureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, i10);
        this.outputBuffer = sArrEnsureSpaceForAdditionalFrames;
        int i11 = this.channelCount;
        System.arraycopy(sArr, i7 * i11, sArrEnsureSpaceForAdditionalFrames, this.outputFrameCount * i11, i11 * i8);
        overlapAdd(i9, this.channelCount, this.outputBuffer, this.outputFrameCount + i8, sArr, i7 + i8, sArr, i7);
        this.outputFrameCount += i10;
        return i9;
    }

    private short interpolate(short[] sArr, int i7, int i8, int i9) {
        short s6 = sArr[i7];
        short s7 = sArr[i7 + this.channelCount];
        int i10 = this.newRatePosition * i8;
        int i11 = this.oldRatePosition;
        int i12 = i11 * i9;
        int i13 = (i11 + 1) * i9;
        int i14 = i13 - i10;
        int i15 = i13 - i12;
        return (short) (((s6 * i14) + ((i15 - i14) * s7)) / i15);
    }

    private void moveNewSamplesToPitchBuffer(int i7) {
        int i8 = this.outputFrameCount - i7;
        short[] sArrEnsureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.pitchBuffer, this.pitchFrameCount, i8);
        this.pitchBuffer = sArrEnsureSpaceForAdditionalFrames;
        short[] sArr = this.outputBuffer;
        int i9 = this.channelCount;
        System.arraycopy(sArr, i7 * i9, sArrEnsureSpaceForAdditionalFrames, this.pitchFrameCount * i9, i9 * i8);
        this.outputFrameCount = i7;
        this.pitchFrameCount += i8;
    }

    private static void overlapAdd(int i7, int i8, short[] sArr, int i9, short[] sArr2, int i10, short[] sArr3, int i11) {
        for (int i12 = 0; i12 < i8; i12++) {
            int i13 = (i9 * i8) + i12;
            int i14 = (i11 * i8) + i12;
            int i15 = (i10 * i8) + i12;
            for (int i16 = 0; i16 < i7; i16++) {
                sArr[i13] = (short) (((sArr2[i15] * (i7 - i16)) + (sArr3[i14] * i16)) / i7);
                i13 += i8;
                i15 += i8;
                i14 += i8;
            }
        }
    }

    private boolean previousPeriodBetter(int i7, int i8) {
        return i7 != 0 && this.prevPeriod != 0 && i8 <= i7 * 3 && i7 * 2 > this.prevMinDiff * 3;
    }

    private void processStreamInput() {
        int i7 = this.outputFrameCount;
        float f7 = this.speed;
        float f8 = this.pitch;
        float f9 = f7 / f8;
        float f10 = this.rate * f8;
        double d7 = f9;
        if (d7 > 1.00001d || d7 < 0.99999d) {
            changeSpeed(f9);
        } else {
            copyToOutput(this.inputBuffer, 0, this.inputFrameCount);
            this.inputFrameCount = 0;
        }
        if (f10 != 1.0f) {
            adjustRate(f10, i7);
        }
    }

    private void removePitchFrames(int i7) {
        if (i7 == 0) {
            return;
        }
        short[] sArr = this.pitchBuffer;
        int i8 = this.channelCount;
        System.arraycopy(sArr, i7 * i8, sArr, 0, (this.pitchFrameCount - i7) * i8);
        this.pitchFrameCount -= i7;
    }

    private void removeProcessedInputFrames(int i7) {
        int i8 = this.inputFrameCount - i7;
        short[] sArr = this.inputBuffer;
        int i9 = this.channelCount;
        System.arraycopy(sArr, i7 * i9, sArr, 0, i9 * i8);
        this.inputFrameCount = i8;
    }

    private int skipPitchPeriod(short[] sArr, int i7, float f7, int i8) {
        int i9;
        if (f7 >= 2.0f) {
            i9 = (int) (i8 / (f7 - 1.0f));
        } else {
            this.remainingInputToCopyFrameCount = (int) ((i8 * (2.0f - f7)) / (f7 - 1.0f));
            i9 = i8;
        }
        short[] sArrEnsureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, i9);
        this.outputBuffer = sArrEnsureSpaceForAdditionalFrames;
        overlapAdd(i9, this.channelCount, sArrEnsureSpaceForAdditionalFrames, this.outputFrameCount, sArr, i7, sArr, i7 + i8);
        this.outputFrameCount += i9;
        return i9;
    }

    public void flush() {
        this.inputFrameCount = 0;
        this.outputFrameCount = 0;
        this.pitchFrameCount = 0;
        this.oldRatePosition = 0;
        this.newRatePosition = 0;
        this.remainingInputToCopyFrameCount = 0;
        this.prevPeriod = 0;
        this.prevMinDiff = 0;
        this.minDiff = 0;
        this.maxDiff = 0;
    }

    public void getOutput(ShortBuffer shortBuffer) {
        int iMin = Math.min(shortBuffer.remaining() / this.channelCount, this.outputFrameCount);
        shortBuffer.put(this.outputBuffer, 0, this.channelCount * iMin);
        int i7 = this.outputFrameCount - iMin;
        this.outputFrameCount = i7;
        short[] sArr = this.outputBuffer;
        int i8 = this.channelCount;
        System.arraycopy(sArr, iMin * i8, sArr, 0, i7 * i8);
    }

    public int getOutputSize() {
        return this.outputFrameCount * this.channelCount * 2;
    }

    public int getPendingInputBytes() {
        return this.inputFrameCount * this.channelCount * 2;
    }

    public void queueEndOfStream() {
        int i7;
        int i8 = this.inputFrameCount;
        float f7 = this.speed;
        float f8 = this.pitch;
        int i9 = this.outputFrameCount + ((int) ((((i8 / (f7 / f8)) + this.pitchFrameCount) / (this.rate * f8)) + 0.5f));
        this.inputBuffer = ensureSpaceForAdditionalFrames(this.inputBuffer, i8, (this.maxRequiredFrameCount * 2) + i8);
        int i10 = 0;
        while (true) {
            i7 = this.maxRequiredFrameCount;
            int i11 = this.channelCount;
            if (i10 >= i7 * 2 * i11) {
                break;
            }
            this.inputBuffer[(i11 * i8) + i10] = 0;
            i10++;
        }
        this.inputFrameCount += i7 * 2;
        processStreamInput();
        if (this.outputFrameCount > i9) {
            this.outputFrameCount = i9;
        }
        this.inputFrameCount = 0;
        this.remainingInputToCopyFrameCount = 0;
        this.pitchFrameCount = 0;
    }

    public void queueInput(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining();
        int i7 = this.channelCount;
        int i8 = iRemaining / i7;
        short[] sArrEnsureSpaceForAdditionalFrames = ensureSpaceForAdditionalFrames(this.inputBuffer, this.inputFrameCount, i8);
        this.inputBuffer = sArrEnsureSpaceForAdditionalFrames;
        shortBuffer.get(sArrEnsureSpaceForAdditionalFrames, this.inputFrameCount * this.channelCount, ((i7 * i8) * 2) / 2);
        this.inputFrameCount += i8;
        processStreamInput();
    }
}
