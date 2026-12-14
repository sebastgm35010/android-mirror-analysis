package com.google.android.libraries.navigation.internal.ps;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends ce {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cd f32766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.an f32767b;

    public q(cd cdVar, com.google.android.libraries.navigation.internal.ya.an anVar) {
        if (cdVar == null) {
            throw new NullPointerException("Null code");
        }
        this.f32766a = cdVar;
        this.f32767b = anVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.ce
    public final cd a() {
        return this.f32766a;
    }

    @Override // com.google.android.libraries.navigation.internal.ps.ce
    public final com.google.android.libraries.navigation.internal.ya.an b() {
        return this.f32767b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ce) {
            ce ceVar = (ce) obj;
            if (this.f32766a.equals(ceVar.a()) && this.f32767b.equals(ceVar.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f32766a.hashCode() ^ 1000003) * 1000003) ^ this.f32767b.hashCode();
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.an anVar = this.f32767b;
        return "UnpackResult{code=" + this.f32766a.toString() + ", tile=" + anVar.toString() + "}";
    }
}
