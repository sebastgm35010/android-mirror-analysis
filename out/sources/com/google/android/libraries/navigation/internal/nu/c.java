package com.google.android.libraries.navigation.internal.nu;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.p.c f29491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.an f29492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.an f29493c;

    public c(com.google.android.libraries.navigation.internal.p.c cVar, com.google.android.libraries.navigation.internal.ya.an anVar, com.google.android.libraries.navigation.internal.ya.an anVar2) {
        this.f29491a = cVar;
        this.f29492b = anVar;
        this.f29493c = anVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.aj
    public final com.google.android.libraries.navigation.internal.p.c a() {
        return this.f29491a;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.aj
    public final com.google.android.libraries.navigation.internal.ya.an b() {
        return this.f29492b;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.aj
    public final com.google.android.libraries.navigation.internal.ya.an c() {
        return this.f29493c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof aj) {
            aj ajVar = (aj) obj;
            if (this.f29491a.equals(ajVar.a()) && this.f29492b.equals(ajVar.b()) && this.f29493c.equals(ajVar.c())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f29491a.hashCode() ^ 1000003) * 1000003) ^ this.f29492b.hashCode()) * 1000003) ^ this.f29493c.hashCode();
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.an anVar = this.f29493c;
        com.google.android.libraries.navigation.internal.ya.an anVar2 = this.f29492b;
        return "LabelAttentionData{primaryBounds=" + this.f29491a.toString() + ", secondaryBounds=" + anVar2.toString() + ", tertiaryBounds=" + anVar.toString() + "}";
    }
}
