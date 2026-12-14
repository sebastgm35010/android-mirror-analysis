package com.google.android.libraries.navigation.internal.ui;

import com.google.android.libraries.navigation.internal.mu.ae;
import com.google.android.libraries.navigation.internal.mu.ah;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ah[] f37468a = new ah[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f37469b = new int[16];

    public final void a(boolean z6, boolean z7, boolean z8, int i7) {
        int i8 = c.f37470a;
        ae aeVar = new ae(i7);
        ah[] ahVarArr = this.f37468a;
        int iC = c.c(z6, z7, true, z8);
        ahVarArr[iC] = aeVar;
        this.f37469b[iC] = 0;
    }

    public final void b(boolean z6, boolean z7, boolean z8, boolean z9, int i7, int i8) {
        ah[] ahVarArr = this.f37468a;
        int iC = c.c(z6, z7, z8, z9);
        ahVarArr[iC] = com.google.android.libraries.navigation.internal.mu.j.g(i7);
        this.f37469b[iC] = i8;
    }

    public final void c() {
        int i7 = c.f37470a;
        b(true, false, true, false, i7, 0);
        b(true, true, true, false, i7, 0);
        int i8 = c.f37471b;
        b(true, false, true, true, i8, 0);
        b(true, true, true, true, i8, 0);
        int i9 = c.f37476g;
        b(true, false, false, false, i9, 0);
        b(true, true, false, false, i9, 0);
        int i10 = c.f37477h;
        b(true, false, false, true, i10, 0);
        b(true, true, false, true, i10, 0);
        b(false, true, true, false, c.f37472c, 3);
        b(false, false, true, false, c.f37473d, 0);
        b(false, true, true, true, c.f37474e, 3);
        b(false, false, true, true, c.f37475f, 0);
        int i11 = c.f37478i;
        b(false, true, false, false, i11, 3);
        b(false, true, false, true, i11, 3);
        int i12 = c.f37479j;
        b(false, false, false, false, i12, 0);
        b(false, false, false, true, i12, 0);
    }
}
