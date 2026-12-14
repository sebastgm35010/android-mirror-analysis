package com.google.android.libraries.navigation.internal.rs;

import com.google.android.libraries.navigation.internal.adh.x;
import com.google.android.libraries.navigation.internal.bs.bs;
import com.google.android.libraries.navigation.internal.bs.z;
import com.google.android.libraries.navigation.internal.ef.g;
import com.google.android.libraries.navigation.internal.sy.e;
import com.google.android.libraries.navigation.internal.sy.r;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;
import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.mapbox.maps.plugin.locationcomponent.ModelSourceWrapper;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ez f34791g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f34792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f34793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f34794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final bs f34795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f34796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f34797f;

    static {
        ev evVar = new ev();
        evVar.e(b.DEFAULT_NONE, -1);
        evVar.e(b.PAH_DEE, Integer.valueOf(g.f23823d));
        evVar.e(b.PAH_DUM, Integer.valueOf(g.f23824e));
        evVar.e(b.DRING_DRING, Integer.valueOf(g.f23829j));
        evVar.e(b.TAH_LAH_LAH, Integer.valueOf(g.f23830k));
        evVar.e(b.DING_DEE, Integer.valueOf(g.f23827h));
        f34791g = evVar.d();
    }

    public d(c cVar, bs bsVar, String str, z zVar, x xVar, int i7) {
        this.f34794c = cVar;
        this.f34795d = bsVar;
        this.f34796e = i7;
        this.f34792a = new e(str, xVar);
        this.f34793b = zVar;
    }

    public static int a(b bVar) {
        Integer num = (Integer) f34791g.get(bVar);
        return num != null ? num.intValue() : g.f23828i;
    }

    public static d b(bs bsVar, String str, z zVar, x xVar) {
        c cVar = c.UNKNOWN;
        int iOrdinal = bsVar.f21073a.ordinal();
        if (iOrdinal == 0) {
            cVar = c.PREPARE;
        } else if (iOrdinal == 1) {
            cVar = c.ACT;
        } else if (iOrdinal == 2) {
            cVar = c.SUCCESS;
        } else if (iOrdinal == 3) {
            cVar = c.OTHER_WITH_LOCALIZED_NAME;
        }
        return new d(cVar, bsVar, str, zVar, xVar, -1);
    }

    public final String c() {
        return ((e) this.f34792a).f36266a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            return ((d) obj).f34792a.equals(this.f34792a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f34792a.hashCode();
    }

    public final String toString() {
        ak akVarB = al.b(this);
        akVarB.h();
        akVarB.g("type", this.f34794c);
        akVarB.g(ModelSourceWrapper.URL, null);
        akVarB.g("structuredSpokenText", this.f34792a);
        akVarB.g("cannedMessage", this.f34793b);
        return akVarB.toString();
    }
}
