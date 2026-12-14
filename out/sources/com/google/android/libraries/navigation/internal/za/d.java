package com.google.android.libraries.navigation.internal.za;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f42208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f42209b = 0;

    public d(int i7) {
        this.f42208a = new int[i7];
    }

    public final e a() {
        return this.f42209b == 0 ? e.f42210a : new e(this.f42208a, 0, this.f42209b);
    }

    public final void b(int i7) {
        int i8 = this.f42209b;
        int i9 = i8 + 1;
        int[] iArr = this.f42208a;
        int length = iArr.length;
        if (i9 > length) {
            int i10 = length + (length >> 1) + 1;
            if (i10 < i9) {
                int iHighestOneBit = Integer.highestOneBit(i8);
                i10 = iHighestOneBit + iHighestOneBit;
            }
            if (i10 < 0) {
                i10 = Integer.MAX_VALUE;
            }
            this.f42208a = Arrays.copyOf(iArr, i10);
        }
        int[] iArr2 = this.f42208a;
        int i11 = this.f42209b;
        iArr2[i11] = i7;
        this.f42209b = i11 + 1;
    }
}
