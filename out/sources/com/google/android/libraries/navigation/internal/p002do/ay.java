package com.google.android.libraries.navigation.internal.p002do;

import com.google.android.libraries.navigation.internal.it.a;
import com.google.android.libraries.navigation.internal.kh.c;
import com.google.android.libraries.navigation.internal.kh.f;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;

/* JADX INFO: loaded from: classes4.dex */
public final class ay extends c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f23026a;

    public ay(String str) {
        this.f23026a = str;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.c, com.google.android.libraries.navigation.internal.kh.a
    public final boolean ai() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.c
    public final f c() {
        f fVar = new f("tiles");
        fVar.n("state", this.f23026a);
        return fVar;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.c, com.google.android.libraries.navigation.internal.kh.a
    public final String e() {
        return "tiles";
    }

    public final String toString() {
        ak akVarB = al.b(this);
        akVarB.g("state", this.f23026a);
        return akVarB.toString();
    }
}
