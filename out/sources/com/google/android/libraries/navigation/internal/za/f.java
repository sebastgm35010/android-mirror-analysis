package com.google.android.libraries.navigation.internal.za;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f42215b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long[] f42214a = new long[10];

    public f(int i7) {
    }

    public final g a() {
        return this.f42215b == 0 ? g.f42216a : new g(this.f42214a, this.f42215b);
    }

    public final void b(long j7) {
        int i7 = this.f42215b;
        int i8 = i7 + 1;
        long[] jArr = this.f42214a;
        int length = jArr.length;
        if (i8 > length) {
            int i9 = length + (length >> 1) + 1;
            if (i9 < i8) {
                int iHighestOneBit = Integer.highestOneBit(i7);
                i9 = iHighestOneBit + iHighestOneBit;
            }
            if (i9 < 0) {
                i9 = Integer.MAX_VALUE;
            }
            this.f42214a = Arrays.copyOf(jArr, i9);
        }
        long[] jArr2 = this.f42214a;
        int i10 = this.f42215b;
        jArr2[i10] = j7;
        this.f42215b = i10 + 1;
    }
}
