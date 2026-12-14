package com.google.android.libraries.navigation.internal.mk;

/* JADX INFO: loaded from: classes4.dex */
final class ai extends bu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final bt f28725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.br f28726b;

    public ai(bt btVar, com.google.android.libraries.navigation.internal.ya.br brVar) {
        if (btVar == null) {
            throw new NullPointerException("Null layout");
        }
        this.f28725a = btVar;
        this.f28726b = brVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.bu
    public final bt a() {
        return this.f28725a;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.bu
    public final com.google.android.libraries.navigation.internal.ya.br b() {
        return this.f28726b;
    }

    @Override // com.google.android.libraries.navigation.internal.mk.bu
    public final void c() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bu) {
            bu buVar = (bu) obj;
            if (this.f28725a.equals(buVar.a()) && this.f28726b.equals(buVar.b())) {
                buVar.c();
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f28725a.hashCode() ^ 1000003) * 1000003) ^ this.f28726b.hashCode()) * 1000003) ^ 1231;
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.br brVar = this.f28726b;
        return "LayoutItem{layout=" + this.f28725a.toString() + ", viewModelSupplier=" + brVar.toString() + ", enabled=true}";
    }
}
