package com.google.android.libraries.navigation.internal.p002do;

import com.google.android.libraries.navigation.internal.it.a;
import com.google.android.libraries.navigation.internal.kh.c;
import com.google.android.libraries.navigation.internal.kh.f;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;

/* JADX INFO: loaded from: classes4.dex */
public final class ar extends c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23025a;

    public ar(String str) {
        this.f23025a = str;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.c
    public final f c() {
        f fVar = new f("restart");
        fVar.n("type", this.f23025a);
        return fVar;
    }

    public final String toString() {
        ak akVarB = al.b(this);
        akVarB.g("type", this.f23025a);
        return akVarB.toString();
    }
}
