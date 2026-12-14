package com.google.android.libraries.navigation.internal.ya;

/* JADX INFO: loaded from: classes4.dex */
final class bu implements br {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final br f39515a = new br() { // from class: com.google.android.libraries.navigation.internal.ya.bt
        @Override // com.google.android.libraries.navigation.internal.ya.br
        public final Object a() {
            throw new IllegalStateException();
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cc f39516b = new cc();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile br f39517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f39518d;

    public bu(br brVar) {
        ar.q(brVar);
        this.f39517c = brVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.br
    public final Object a() {
        br brVar = this.f39517c;
        br brVar2 = f39515a;
        if (brVar != brVar2) {
            synchronized (this.f39516b) {
                try {
                    if (this.f39517c != brVar2) {
                        Object objA = this.f39517c.a();
                        this.f39518d = objA;
                        this.f39517c = brVar2;
                        return objA;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f39518d;
    }

    public final String toString() {
        Object obj = this.f39517c;
        if (obj == f39515a) {
            obj = "<supplier that returned " + String.valueOf(this.f39518d) + ">";
        }
        return com.google.android.libraries.navigation.internal.b.b.e(obj, "Suppliers.memoize(", ")");
    }
}
