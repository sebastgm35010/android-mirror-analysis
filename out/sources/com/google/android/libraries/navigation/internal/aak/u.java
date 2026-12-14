package com.google.android.libraries.navigation.internal.aak;

import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.ace.fu;
import java.io.IOException;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Comparator f7628a = new Comparator() { // from class: com.google.android.libraries.navigation.internal.aak.s
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((u) obj2).f7632d.compareTo(((u) obj).f7632d);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Comparator f7629b = new Comparator() { // from class: com.google.android.libraries.navigation.internal.aak.t
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            u uVar = (u) obj;
            u uVar2 = (u) obj2;
            int iCompare = Integer.compare(uVar2.f7634f, uVar.f7634f);
            return (iCompare == 0 && (iCompare = Float.compare(uVar.f7636h, uVar2.f7636h)) == 0) ? uVar2.f7632d.compareTo(uVar.f7632d) : iCompare;
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final com.google.android.libraries.geo.mapcore.api.model.o f7630i = new com.google.android.libraries.geo.mapcore.api.model.v();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.nu.aq f7631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final String f7632d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @VisibleForTesting
    final int f7634f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @VisibleForTesting
    final com.google.android.libraries.geo.mapcore.api.model.z f7635g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f7633e = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @VisibleForTesting
    float f7636h = 0.0f;

    public u(com.google.android.libraries.navigation.internal.nu.aq aqVar) {
        com.google.android.libraries.geo.mapcore.api.model.z zVar;
        this.f7631c = aqVar;
        ed edVar = (ed) aqVar.b().r();
        this.f7634f = edVar.f11881o ^ Integer.MIN_VALUE;
        com.google.android.libraries.navigation.internal.ace.d dVar = edVar.f11871e;
        dVar = dVar == null ? com.google.android.libraries.navigation.internal.ace.d.f11756a : dVar;
        com.google.android.libraries.navigation.internal.aad.s.j(dVar);
        com.google.android.libraries.navigation.internal.ace.f fVar = dVar.f11759c;
        fVar = fVar == null ? com.google.android.libraries.navigation.internal.ace.f.f11996a : fVar;
        com.google.android.libraries.navigation.internal.aad.s.j(fVar);
        com.google.android.libraries.navigation.internal.adh.x xVar = fVar.f11999c;
        com.google.android.libraries.navigation.internal.aad.s.j(xVar);
        try {
            zVar = f7630i.g(xVar);
        } catch (IOException unused) {
            zVar = new com.google.android.libraries.geo.mapcore.api.model.z(0, 0);
        }
        this.f7635g = zVar;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.bh.U);
        edVar.h(bhVarS);
        Object objK = edVar.A.k(bhVarS.f15126d);
        this.f7632d = ((fu) (objK == null ? bhVarS.f15124b : bhVarS.c(objK))).f12093c;
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.aad.aj ajVarF = com.google.android.libraries.navigation.internal.aad.aj.f(this);
        ajVarF.g("pickObject", this.f7631c);
        com.google.android.libraries.navigation.internal.aad.aj ajVarC = ajVarF.c("zWithinGrade", this.f7634f);
        ajVarC.g("featureLocation", this.f7635g);
        ajVarC.g("featureId", this.f7632d);
        return ajVarC.b("squaredDistanceToPickLocation", this.f7636h).e("hasBeenSelectedThisCycle", this.f7633e).toString();
    }
}
