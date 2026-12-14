package com.google.android.libraries.navigation.internal.er;

import com.google.android.libraries.navigation.internal.acr.m;
import com.google.android.libraries.navigation.internal.en.t;
import com.google.android.libraries.navigation.internal.vc.i;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.fk;
import com.google.android.libraries.navigation.internal.yc.fo;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final fo f24141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f24142b;

    public a(i iVar) {
        this.f24142b = iVar;
        fk fkVar = new fk();
        for (t tVar : t.values()) {
            m mVar = tVar.aw;
            Integer numValueOf = mVar == null ? null : Integer.valueOf(mVar.eP);
            if (numValueOf != null) {
                fkVar.f(numValueOf, Integer.valueOf(tVar.av));
            }
        }
        this.f24141a = fkVar.d();
    }

    public static final boolean c(int i7) {
        return c.f24144a.contains(Integer.valueOf(i7));
    }

    public static final boolean d(int i7) {
        return e.f24146a.contains(Integer.valueOf(i7));
    }

    public static final boolean e(int i7) {
        return !d.f24145a.contains(Integer.valueOf(i7));
    }

    public final ez a() {
        return this.f24142b.a();
    }

    public final fo b() {
        return this.f24141a;
    }
}
