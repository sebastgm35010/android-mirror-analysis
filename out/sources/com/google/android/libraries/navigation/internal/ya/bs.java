package com.google.android.libraries.navigation.internal.ya;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
final class bs implements Serializable, br {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final br f39511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile transient boolean f39512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient Object f39513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final cc f39514d = new cc();

    public bs(br brVar) {
        ar.q(brVar);
        this.f39511a = brVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.br
    public final Object a() {
        if (!this.f39512b) {
            synchronized (this.f39514d) {
                try {
                    if (!this.f39512b) {
                        Object objA = this.f39511a.a();
                        this.f39513c = objA;
                        this.f39512b = true;
                        return objA;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f39513c;
    }

    public final String toString() {
        Object obj;
        if (this.f39512b) {
            obj = "<supplier that returned " + String.valueOf(this.f39513c) + ">";
        } else {
            obj = this.f39511a;
        }
        return com.google.android.libraries.navigation.internal.b.b.e(obj, "Suppliers.memoize(", ")");
    }
}
