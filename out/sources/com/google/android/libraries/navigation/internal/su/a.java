package com.google.android.libraries.navigation.internal.su;

import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yu.cg;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bd f36161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cg f36162b;

    public a(bd bdVar) {
        this.f36161a = bdVar;
        this.f36162b = cg.OKAY;
    }

    public a(cg cgVar) {
        ar.k(cgVar != cg.OKAY);
        this.f36161a = null;
        this.f36162b = cgVar;
    }
}
