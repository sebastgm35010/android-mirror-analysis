package com.google.android.libraries.navigation.internal.aaf;

import androidx.annotation.NonNull;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ct extends com.google.android.libraries.navigation.internal.lr.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final hw f6471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.aak.af f6472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.aak.ad f6473c;

    public ct(@NonNull com.google.android.libraries.navigation.internal.aak.af afVar, @NonNull com.google.android.libraries.navigation.internal.aak.ad adVar, @NonNull hw hwVar) {
        com.google.android.libraries.navigation.internal.aad.s.k(afVar, "indoorState");
        this.f6472b = afVar;
        com.google.android.libraries.navigation.internal.aad.s.k(adVar, "indoorLevel");
        this.f6473c = adVar;
        com.google.android.libraries.navigation.internal.aad.s.k(adVar.a(), "indoorLevel.getId()");
        com.google.android.libraries.navigation.internal.aad.s.k(hwVar, "log");
        this.f6471a = hwVar;
    }

    private final String f() {
        return String.valueOf(this.f6473c.a());
    }

    @Override // com.google.android.libraries.navigation.internal.lr.l
    public final int a() {
        return hashCode();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.l
    @NonNull
    public final String b() {
        return this.f6473c.b();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.l
    @NonNull
    public final String c() {
        return this.f6473c.c();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.l
    public final void d() {
        this.f6471a.c(com.google.android.libraries.navigation.internal.aav.b.INDOOR_ACTIVATE_LEVEL);
        this.f6472b.a(this.f6473c.a());
    }

    @Override // com.google.android.libraries.navigation.internal.lr.l
    public final boolean e(com.google.android.libraries.navigation.internal.lr.l lVar) {
        return equals(lVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ct) {
            return this.f6473c.a().equals(((ct) obj).f6473c.a());
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{f()});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.aad.aj ajVarF = com.google.android.libraries.navigation.internal.aad.aj.f(this);
        ajVarF.g("id", f());
        ajVarF.g("name", b());
        ajVarF.g("shortName", c());
        return ajVarF.toString();
    }
}
