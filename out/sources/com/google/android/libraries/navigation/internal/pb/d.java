package com.google.android.libraries.navigation.internal.pb;

import com.google.android.libraries.geo.mapcore.api.model.i;
import com.google.android.libraries.navigation.internal.acn.g;
import com.google.android.libraries.navigation.internal.acn.h;
import com.google.android.libraries.navigation.internal.adh.bi;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements Serializable, Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f31050a = new d(new i(0, 0), 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f31051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f31052c;

    public d(i iVar, int i7) {
        this.f31051b = iVar;
        this.f31052c = i7;
    }

    public static d a(h hVar) {
        i iVarA;
        if (hVar == null || (hVar.f13253b & 1) == 0 || (iVarA = i.a(hVar.f13254c)) == null) {
            return null;
        }
        return new d(iVarA, (hVar.f13253b & 2) != 0 ? (int) (((double) hVar.f13255d) * 1000.0d) : Integer.MIN_VALUE);
    }

    public static d b(com.google.android.libraries.navigation.internal.abv.h hVar) {
        if (hVar == null) {
            return null;
        }
        i iVarA = i.a(hVar.f11149c);
        int i7 = (hVar.f11148b & 2) != 0 ? hVar.f11150d : Integer.MIN_VALUE;
        if (iVarA != null) {
            return new d(iVarA, i7);
        }
        return null;
    }

    public final com.google.android.libraries.navigation.internal.abh.b c() {
        com.google.android.libraries.navigation.internal.abh.a aVar = (com.google.android.libraries.navigation.internal.abh.a) com.google.android.libraries.navigation.internal.abh.b.f10492a.q();
        if (!aVar.f15117b.G()) {
            aVar.x();
        }
        i iVar = this.f31051b;
        com.google.android.libraries.navigation.internal.abh.b bVar = (com.google.android.libraries.navigation.internal.abh.b) aVar.f15117b;
        bVar.f10494b |= 1;
        bVar.f10495c = iVar.f3756c;
        return (com.google.android.libraries.navigation.internal.abh.b) aVar.v();
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f31051b.compareTo(((d) obj).f31051b);
    }

    public final h d() {
        g gVar = (g) h.f13251a.q();
        String strF = this.f31051b.f();
        if (!gVar.f15117b.G()) {
            gVar.x();
        }
        bi biVar = gVar.f15117b;
        h hVar = (h) biVar;
        hVar.f13253b |= 1;
        hVar.f13254c = strF;
        int i7 = this.f31052c;
        if (i7 != Integer.MIN_VALUE) {
            float f7 = i7;
            if (!biVar.G()) {
                gVar.x();
            }
            h hVar2 = (h) gVar.f15117b;
            hVar2.f13253b |= 2;
            hVar2.f13255d = f7 * 0.001f;
        }
        return (h) gVar.v();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            return this.f31051b.equals(((d) obj).f31051b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f31051b.hashCode();
    }

    public final String toString() {
        i iVar = this.f31051b;
        return "{" + d.class.getSimpleName() + ":id=" + String.valueOf(iVar) + ", levelNumberE3=" + this.f31052c + "}";
    }
}
