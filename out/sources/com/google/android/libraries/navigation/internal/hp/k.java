package com.google.android.libraries.navigation.internal.hp;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f26048b;

    public k(int i7) {
        this.f26048b = new int[i7];
    }

    public final void a(int i7) {
        int i8 = this.f26047a;
        int[] iArr = this.f26048b;
        int length = iArr.length;
        if (i8 >= length) {
            int[] iArr2 = new int[length + length];
            System.arraycopy(iArr, 0, iArr2, 0, length);
            this.f26048b = iArr2;
        }
        int[] iArr3 = this.f26048b;
        int i9 = this.f26047a;
        this.f26047a = i9 + 1;
        iArr3[i9] = i7;
    }

    public final void b(int i7) {
        while (true) {
            int[] iArr = this.f26048b;
            int length = iArr.length;
            if (i7 <= length) {
                return;
            } else {
                this.f26048b = Arrays.copyOf(iArr, length + length);
            }
        }
    }

    public final boolean c() {
        return this.f26047a == 0;
    }

    public final int[] d() {
        int i7 = this.f26047a;
        int[] iArr = new int[i7];
        System.arraycopy(this.f26048b, 0, iArr, 0, i7);
        return iArr;
    }

    public k() {
        this(16);
    }
}
