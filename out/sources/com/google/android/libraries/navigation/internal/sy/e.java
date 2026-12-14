package com.google.android.libraries.navigation.internal.sy;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.adh.x f36267b;

    public e(String str, com.google.android.libraries.navigation.internal.adh.x xVar) {
        if (str == null) {
            throw new NullPointerException("Null text");
        }
        this.f36266a = str;
        this.f36267b = xVar;
    }

    @Override // com.google.android.libraries.navigation.internal.sy.r
    public final com.google.android.libraries.navigation.internal.adh.x a() {
        return this.f36267b;
    }

    @Override // com.google.android.libraries.navigation.internal.sy.r
    public final String b() {
        return this.f36266a;
    }

    public final boolean equals(Object obj) {
        com.google.android.libraries.navigation.internal.adh.x xVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (this.f36266a.equals(rVar.b()) && ((xVar = this.f36267b) != null ? xVar.equals(rVar.a()) : rVar.a() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f36266a.hashCode() ^ 1000003;
        com.google.android.libraries.navigation.internal.adh.x xVar = this.f36267b;
        return (iHashCode * 1000003) ^ (xVar == null ? 0 : xVar.hashCode());
    }
}
