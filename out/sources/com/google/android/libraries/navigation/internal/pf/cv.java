package com.google.android.libraries.navigation.internal.pf;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes4.dex */
public final class cv {
    public static final cw a(com.google.android.libraries.navigation.internal.oj.t tVar, boolean z6) {
        Rect rectB;
        int iQ;
        int iP;
        int i7;
        int i8;
        com.google.android.libraries.navigation.internal.oj.k kVar = tVar.f30015b;
        if (kVar != null) {
            com.google.android.libraries.navigation.internal.ya.ar.q(kVar);
            rectB = kVar.b();
        } else {
            rectB = null;
        }
        if (z6) {
            com.google.android.libraries.navigation.internal.ya.ar.q(rectB);
            i8 = rectB.left;
            com.google.android.libraries.navigation.internal.ya.ar.q(rectB);
            i7 = rectB.top;
            com.google.android.libraries.navigation.internal.ya.ar.q(rectB);
            iQ = rectB.right;
            com.google.android.libraries.navigation.internal.ya.ar.q(rectB);
            iP = rectB.bottom;
        } else {
            iQ = tVar.q() + 200;
            iP = tVar.p() + 100;
            i7 = -100;
            i8 = -200;
        }
        return new cw(new com.google.android.libraries.navigation.internal.pi.a(i8, i7, iQ, iP), rectB != null ? new com.google.android.libraries.navigation.internal.pi.a(rectB.left, rectB.top, rectB.right, rectB.bottom) : new com.google.android.libraries.navigation.internal.pi.a(0.0f, 0.0f, tVar.q(), tVar.p()));
    }
}
