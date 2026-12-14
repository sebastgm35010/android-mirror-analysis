package com.google.android.libraries.navigation.internal.ro;

import java.io.File;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class en implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f34558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f34560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f34561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final cn f34562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hi.d f34563f;

    public en(File file, cn cnVar, com.google.android.libraries.navigation.internal.hi.d dVar, boolean z6) {
        this.f34560c = file;
        this.f34562e = cnVar;
        this.f34563f = dVar;
        this.f34559b = z6 ? b.f34304b : b.f34303a;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.c
    public final long a() {
        c cVar = this.f34558a;
        if (cVar != null) {
            return cVar.a();
        }
        return -1L;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.c
    public final void b() {
        c cVar = this.f34558a;
        if (cVar != null) {
            ((cm) cVar).f();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ro.c
    public final void c(a aVar) {
        c cVar = this.f34558a;
        if (cVar == null) {
            aVar.a(this);
        } else {
            cVar.c(new em(this, aVar));
            this.f34561d++;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ro.c
    public final boolean d() {
        c cVarB = this.f34562e.b(this.f34560c, com.google.android.libraries.navigation.internal.rp.r.a(this.f34563f), this.f34559b);
        this.f34558a = cVarB;
        if (cVarB != null) {
            return cVarB.d();
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.ro.c
    public final int e() {
        return this.f34559b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof en)) {
            return false;
        }
        en enVar = (en) obj;
        return com.google.android.libraries.navigation.internal.ya.am.a(this.f34560c, enVar.f34560c) && com.google.android.libraries.navigation.internal.ya.am.a(this.f34558a, enVar.f34558a) && this.f34561d == enVar.f34561d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f34560c, this.f34558a, Integer.valueOf(this.f34561d)});
    }
}
