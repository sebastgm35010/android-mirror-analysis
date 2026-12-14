package com.google.android.libraries.navigation.internal.cf;

import com.google.android.libraries.navigation.internal.hm.x;
import com.google.android.libraries.navigation.internal.mu.ah;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ah f21560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ah f21561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.bq.b f21562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.bq.b f21563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.bq.b f21564e;

    private d(String str, String str2, com.google.android.libraries.navigation.internal.bq.d dVar, com.google.android.libraries.navigation.internal.bq.b bVar) {
        b bVar2 = new b(this);
        this.f21563d = bVar2;
        c cVar = new c(this);
        this.f21564e = cVar;
        this.f21562c = bVar;
        x xVar = x.f26013c;
        this.f21560a = dVar.d(str, xVar, bVar2);
        this.f21561b = dVar.d(str2, xVar, cVar);
    }

    public static ah a(String str, String str2, com.google.android.libraries.navigation.internal.bq.d dVar, com.google.android.libraries.navigation.internal.bq.b bVar) {
        if (str == null) {
            return null;
        }
        return str2 == null ? dVar.d(str, x.f26013c, bVar) : new d(str, str2, dVar, bVar).c();
    }

    private final ah c() {
        ah ahVar = this.f21560a;
        if (ahVar == null) {
            return null;
        }
        ah ahVar2 = this.f21561b;
        return ahVar2 == null ? ahVar : new com.google.android.libraries.navigation.internal.aj.b(ahVar, ahVar2);
    }

    public final void b() {
        ah ahVarC = c();
        if (ahVarC != null) {
            this.f21562c.a(ahVarC);
        }
    }
}
