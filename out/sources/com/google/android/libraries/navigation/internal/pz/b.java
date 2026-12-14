package com.google.android.libraries.navigation.internal.pz;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ps.aq f33084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.qw.a f33086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f33087d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f33088e;

    public b(int i7, com.google.android.libraries.navigation.internal.qw.a aVar, com.google.android.libraries.navigation.internal.ps.aq aqVar, boolean z6, e eVar) {
        this.f33085b = i7;
        this.f33086c = aVar;
        if (aqVar == null) {
            throw new NullPointerException("Null legend");
        }
        this.f33084a = aqVar;
        this.f33087d = z6;
        this.f33088e = eVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pz.f
    public final com.google.android.libraries.navigation.internal.ps.aq a() {
        return this.f33084a;
    }

    @Override // com.google.android.libraries.navigation.internal.pz.f
    public final e b() {
        return this.f33088e;
    }

    @Override // com.google.android.libraries.navigation.internal.pz.f
    public final com.google.android.libraries.navigation.internal.qw.a c() {
        return this.f33086c;
    }

    @Override // com.google.android.libraries.navigation.internal.pz.f
    public final boolean d() {
        return this.f33087d;
    }

    @Override // com.google.android.libraries.navigation.internal.pz.f
    public final int e() {
        return this.f33085b;
    }

    public final boolean equals(Object obj) {
        e eVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f33085b == fVar.e() && this.f33086c.equals(fVar.c()) && this.f33084a.equals(fVar.a()) && this.f33087d == fVar.d() && ((eVar = this.f33088e) != null ? eVar.equals(fVar.b()) : fVar.b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((this.f33085b ^ 1000003) * 1000003) ^ this.f33086c.hashCode()) * 1000003) ^ this.f33084a.hashCode();
        e eVar = this.f33088e;
        return (((iHashCode * 1000003) ^ (true != this.f33087d ? 1237 : 1231)) * 1000003) ^ (eVar == null ? 0 : eVar.hashCode());
    }
}
