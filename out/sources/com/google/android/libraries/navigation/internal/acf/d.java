package com.google.android.libraries.navigation.internal.acf;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int[] f12520a;

    protected d() {
        this.f12520a = null;
    }

    public final int a(int i7) {
        return this.f12520a[i7 + i7 + 1];
    }

    public final int b(int i7) {
        return this.f12520a[i7 + i7];
    }

    public void c() {
        Arrays.fill(this.f12520a, -1);
    }

    public final void d(int i7, int i8, int i9) {
        int[] iArr = this.f12520a;
        int i10 = i7 + i7;
        iArr[i10] = i8;
        iArr[i10 + 1] = i9;
    }

    public final boolean e(int i7) {
        return this.f12520a[i7 + i7] != -1;
    }

    public d(int i7) {
        int[] iArr = new int[i7 + i7];
        this.f12520a = iArr;
        Arrays.fill(iArr, -1);
    }
}
