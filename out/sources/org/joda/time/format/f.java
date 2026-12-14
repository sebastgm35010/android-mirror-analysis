package org.joda.time.format;

/* JADX INFO: loaded from: classes8.dex */
class f implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f59669b;

    private f(d dVar) {
        this.f59669b = dVar;
    }

    static k c(d dVar) {
        if (dVar instanceof l) {
            return (k) dVar;
        }
        if (dVar == null) {
            return null;
        }
        return new f(dVar);
    }

    @Override // org.joda.time.format.k
    public int a(e eVar, CharSequence charSequence, int i7) {
        return this.f59669b.g(eVar, charSequence.toString(), i7);
    }

    d b() {
        return this.f59669b;
    }

    @Override // org.joda.time.format.k
    public int f() {
        return this.f59669b.f();
    }
}
