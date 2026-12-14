package com.google.android.libraries.navigation.internal.ael;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements k, com.google.android.libraries.navigation.internal.aei.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f18179a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile k f18180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile Object f18181c = f18179a;

    private e(k kVar) {
        this.f18180b = kVar;
    }

    public static com.google.android.libraries.navigation.internal.aei.a b(k kVar) {
        if (kVar instanceof com.google.android.libraries.navigation.internal.aei.a) {
            return (com.google.android.libraries.navigation.internal.aei.a) kVar;
        }
        j.b(kVar);
        return new e(kVar);
    }

    public static com.google.android.libraries.navigation.internal.aei.a c(com.google.android.libraries.navigation.internal.aff.a aVar) {
        return b(n.a(aVar));
    }

    public static k d(k kVar) {
        j.b(kVar);
        return kVar instanceof e ? kVar : new e(kVar);
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final Object a() {
        Object objA = this.f18181c;
        Object obj = f18179a;
        if (objA == obj) {
            synchronized (this) {
                try {
                    objA = this.f18181c;
                    if (objA == obj) {
                        objA = this.f18180b.a();
                        Object obj2 = this.f18181c;
                        if (obj2 != obj && obj2 != objA) {
                            throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj2 + " & " + objA + ". This is likely due to a circular dependency.");
                        }
                        this.f18181c = objA;
                        this.f18180b = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return objA;
    }
}
