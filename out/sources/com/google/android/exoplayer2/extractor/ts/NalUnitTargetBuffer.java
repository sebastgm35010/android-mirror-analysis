package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.util.Assertions;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class NalUnitTargetBuffer {
    private boolean isCompleted;
    private boolean isFilling;
    public byte[] nalData;
    public int nalLength;
    private final int targetType;

    public NalUnitTargetBuffer(int i7, int i8) {
        this.targetType = i7;
        byte[] bArr = new byte[i8 + 3];
        this.nalData = bArr;
        bArr[2] = 1;
    }

    public void appendToNalUnit(byte[] bArr, int i7, int i8) {
        if (this.isFilling) {
            int i9 = i8 - i7;
            byte[] bArr2 = this.nalData;
            int length = bArr2.length;
            int i10 = this.nalLength;
            if (length < i10 + i9) {
                this.nalData = Arrays.copyOf(bArr2, (i10 + i9) * 2);
            }
            System.arraycopy(bArr, i7, this.nalData, this.nalLength, i9);
            this.nalLength += i9;
        }
    }

    public boolean endNalUnit(int i7) {
        if (!this.isFilling) {
            return false;
        }
        this.nalLength -= i7;
        this.isFilling = false;
        this.isCompleted = true;
        return true;
    }

    public boolean isCompleted() {
        return this.isCompleted;
    }

    public void reset() {
        this.isFilling = false;
        this.isCompleted = false;
    }

    public void startNalUnit(int i7) {
        Assertions.checkState(!this.isFilling);
        boolean z6 = i7 == this.targetType;
        this.isFilling = z6;
        if (z6) {
            this.nalLength = 3;
            this.isCompleted = false;
        }
    }
}
