package com.google.android.libraries.navigation.internal.ui;

import com.google.android.libraries.navigation.internal.mu.ah;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements com.google.android.libraries.navigation.internal.tr.a.InterfaceC0117a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f37470a = com.google.android.libraries.navigation.internal.w.a.f38137g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f37471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f37472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f37473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f37474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f37475f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f37476g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f37477h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f37478i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f37479j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final ah[] f37480k = new ah[16];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int[] f37481l = new int[16];

    static {
        int i7 = com.google.android.libraries.navigation.internal.w.a.f38138h;
        f37471b = i7;
        f37472c = com.google.android.libraries.navigation.internal.ef.c.f23757p;
        f37473d = i7;
        f37474e = com.google.android.libraries.navigation.internal.ef.c.f23758q;
        f37475f = com.google.android.libraries.navigation.internal.w.a.f38139i;
        f37476g = com.google.android.libraries.navigation.internal.f.b.f24214p;
        f37477h = com.google.android.libraries.navigation.internal.f.b.f24215q;
        f37478i = com.google.android.libraries.navigation.internal.ef.c.f23759r;
        f37479j = com.google.android.libraries.navigation.internal.f.b.E;
    }

    public c(b bVar) {
        for (int i7 = 0; i7 < 16; i7++) {
            ah[] ahVarArr = this.f37480k;
            ah ahVar = bVar.f37468a[i7];
            ar.q(ahVar);
            ahVarArr[i7] = ahVar;
            this.f37481l[i7] = bVar.f37469b[i7];
        }
    }

    public static int c(boolean z6, boolean z7, boolean z8, boolean z9) {
        return (true != z6 ? 0 : 8) + (true != z7 ? 0 : 4) + (true == z8 ? 2 : 0) + (z9 ? 1 : 0);
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a.InterfaceC0117a
    public final ah a(boolean z6, boolean z7, boolean z8, boolean z9) {
        return this.f37480k[c(z6, z7, z8, z9)];
    }

    @Override // com.google.android.libraries.navigation.internal.tr.a.InterfaceC0117a
    public final int b(boolean z6, boolean z7, boolean z8) {
        return this.f37481l[c(false, z6, z7, z8)];
    }
}
