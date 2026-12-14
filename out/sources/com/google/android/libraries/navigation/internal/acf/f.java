package com.google.android.libraries.navigation.internal.acf;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12524b = 0;

    @Override // com.google.android.libraries.navigation.internal.acf.d
    public final void c() {
        this.f12524b = 0;
    }

    public final void f(int i7, int i8) {
        if (this.f12520a == null) {
            int[] iArr = new int[16];
            this.f12520a = iArr;
            Arrays.fill(iArr, -1);
        }
        int i9 = this.f12524b;
        int i10 = i9 + i9;
        int[] iArr2 = this.f12520a;
        int length = iArr2.length;
        if (i10 == length) {
            int[] iArr3 = new int[length + length];
            this.f12520a = iArr3;
            System.arraycopy(iArr2, 0, iArr3, 0, length);
            int[] iArr4 = this.f12520a;
            Arrays.fill(iArr4, length, iArr4.length, -1);
        }
        int[] iArr5 = this.f12520a;
        int i11 = this.f12524b;
        int i12 = i11 + i11;
        iArr5[i12] = i7;
        iArr5[i12 + 1] = i8;
        this.f12524b = i11 + 1;
    }
}
