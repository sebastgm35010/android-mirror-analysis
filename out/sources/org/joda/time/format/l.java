package org.joda.time.format;

/* JADX INFO: loaded from: classes8.dex */
class l implements d, k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f59704b;

    private l(k kVar) {
        this.f59704b = kVar;
    }

    static d b(k kVar) {
        if (kVar instanceof f) {
            return ((f) kVar).b();
        }
        if (kVar instanceof d) {
            return (d) kVar;
        }
        if (kVar == null) {
            return null;
        }
        return new l(kVar);
    }

    @Override // org.joda.time.format.k
    public int a(e eVar, CharSequence charSequence, int i7) {
        return this.f59704b.a(eVar, charSequence, i7);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l) {
            return this.f59704b.equals(((l) obj).f59704b);
        }
        return false;
    }

    @Override // org.joda.time.format.d, org.joda.time.format.k
    public int f() {
        return this.f59704b.f();
    }

    @Override // org.joda.time.format.d
    public int g(e eVar, String str, int i7) {
        return this.f59704b.a(eVar, str, i7);
    }
}
