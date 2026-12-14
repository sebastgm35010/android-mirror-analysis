package com.google.android.libraries.navigation.internal.yp;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements com.google.android.libraries.navigation.internal.aff.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f40583a;

    public a(Object obj) {
        this.f40583a = obj;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final Object a() {
        return this.f40583a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        Object obj2 = this.f40583a;
        if (obj2 == null) {
            return aVar.f40583a == null;
        }
        return obj2.equals(aVar.f40583a);
    }

    public final int hashCode() {
        Object obj = this.f40583a;
        if (obj == null) {
            return 37;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "Providers.of(" + String.valueOf(this.f40583a) + ")";
    }
}
