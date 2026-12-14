package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
final class fq implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final er f39905a;

    public fq(er erVar) {
        this.f39905a = erVar;
    }

    Object readResolve() {
        if (this.f39905a.isEmpty()) {
            return fr.f39906a;
        }
        return ht.i(this.f39905a, er.q(ln.f40139a)) ? fr.f39907b : new fr(this.f39905a);
    }
}
