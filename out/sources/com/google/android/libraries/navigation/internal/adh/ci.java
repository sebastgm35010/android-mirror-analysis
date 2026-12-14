package com.google.android.libraries.navigation.internal.adh;

/* JADX INFO: loaded from: classes4.dex */
public class ci {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected volatile cy f15169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile x f15170b;

    public final x a() {
        if (this.f15170b != null) {
            return this.f15170b;
        }
        synchronized (this) {
            try {
                if (this.f15170b != null) {
                    return this.f15170b;
                }
                if (this.f15169a == null) {
                    this.f15170b = x.f15339b;
                } else {
                    this.f15170b = this.f15169a.k();
                }
                return this.f15170b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final cy b(cy cyVar) {
        if (this.f15169a == null) {
            synchronized (this) {
                if (this.f15169a == null) {
                    try {
                        this.f15169a = cyVar;
                        this.f15170b = x.f15339b;
                    } catch (cc unused) {
                        this.f15169a = cyVar;
                        this.f15170b = x.f15339b;
                    }
                }
            }
        }
        return this.f15169a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ci)) {
            return false;
        }
        ci ciVar = (ci) obj;
        cy cyVar = this.f15169a;
        cy cyVar2 = ciVar.f15169a;
        if (cyVar == null && cyVar2 == null) {
            return a().equals(ciVar.a());
        }
        if (cyVar == null || cyVar2 == null) {
            return cyVar != null ? cyVar.equals(ciVar.b(cyVar.ah())) : b(cyVar2.ah()).equals(cyVar2);
        }
        return cyVar.equals(cyVar2);
    }

    public int hashCode() {
        return 1;
    }
}
