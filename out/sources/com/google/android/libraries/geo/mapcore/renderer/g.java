package com.google.android.libraries.geo.mapcore.renderer;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends ed {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5083b;

    public g(int i7, int i8) {
        this.f5082a = i7;
        this.f5083b = i8;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ed
    public final int a() {
        return this.f5083b;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.ed
    public final int b() {
        return this.f5082a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ed) {
            ed edVar = (ed) obj;
            if (this.f5082a == edVar.b() && this.f5083b == edVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f5082a ^ 1000003) * 1000003) ^ this.f5083b;
    }

    public final String toString() {
        return "Size{width=" + this.f5082a + ", height=" + this.f5083b + "}";
    }
}
