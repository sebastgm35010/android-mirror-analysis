package com.google.android.libraries.navigation.internal.aaf;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class cs extends com.google.android.libraries.navigation.internal.lr.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final hw f6468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aak.af f6469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aak.ac f6470c;

    public cs(@NonNull com.google.android.libraries.navigation.internal.aak.af afVar, @NonNull com.google.android.libraries.navigation.internal.aak.ac acVar, @NonNull hw hwVar) {
        com.google.android.libraries.navigation.internal.aad.s.k(afVar, "indoorState");
        this.f6469b = afVar;
        com.google.android.libraries.navigation.internal.aad.s.k(acVar, "indoorBuilding");
        this.f6470c = acVar;
        acVar.c();
        com.google.android.libraries.navigation.internal.aad.s.k(hwVar, "log");
        this.f6468a = hwVar;
    }

    private final String g() {
        return ((com.google.android.libraries.geo.mapcore.api.model.j) this.f6470c.c()).f();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.j
    public final int a() {
        this.f6468a.c(com.google.android.libraries.navigation.internal.aav.b.INDOOR_GET_ACTIVE_LEVEL);
        return this.f6469b.b(this.f6470c);
    }

    @Override // com.google.android.libraries.navigation.internal.lr.j
    public final int b() {
        this.f6468a.c(com.google.android.libraries.navigation.internal.aav.b.INDOOR_GET_DEFAULT_LEVEL);
        return this.f6470c.a();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.j
    public final int c() {
        return hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.lr.j
    public final List d() {
        com.google.android.libraries.navigation.internal.yc.er erVarB = this.f6470c.b();
        ArrayList arrayList = new ArrayList(erVarB.size());
        int size = erVarB.size();
        for (int i7 = 0; i7 < size; i7++) {
            arrayList.add(new ct(this.f6469b, (com.google.android.libraries.navigation.internal.aak.ad) erVarB.get(i7), this.f6468a));
        }
        return arrayList;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.j
    public final boolean e(com.google.android.libraries.navigation.internal.lr.j jVar) {
        return equals(jVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof cs) {
            return this.f6470c.c().equals(((cs) obj).f6470c.c());
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.j
    public final boolean f() {
        this.f6468a.c(com.google.android.libraries.navigation.internal.aav.b.INDOOR_IS_UNDERGROUND);
        return this.f6470c.d();
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{g()});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.aad.aj ajVarF = com.google.android.libraries.navigation.internal.aad.aj.f(this);
        ajVarF.g("id", g());
        return ajVarF.c("number of level: ", this.f6470c.b().size()).toString();
    }
}
