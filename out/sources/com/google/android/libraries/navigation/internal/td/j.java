package com.google.android.libraries.navigation.internal.td;

/* JADX INFO: loaded from: classes4.dex */
final class j extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f36482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f36483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f36484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f36485d;

    public j(int i7, int i8, int i9, int i10) {
        this.f36482a = i7;
        this.f36483b = i8;
        this.f36484c = i9;
        this.f36485d = i10;
    }

    @Override // com.google.android.libraries.navigation.internal.td.t
    public final int a() {
        return this.f36484c;
    }

    @Override // com.google.android.libraries.navigation.internal.td.t
    public final int b() {
        return this.f36485d;
    }

    @Override // com.google.android.libraries.navigation.internal.td.t
    public final int c() {
        return this.f36483b;
    }

    @Override // com.google.android.libraries.navigation.internal.td.t
    public final int d() {
        return this.f36482a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (this.f36482a == tVar.d() && this.f36483b == tVar.c() && this.f36484c == tVar.a() && this.f36485d == tVar.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f36482a ^ 1000003) * 1000003) ^ this.f36483b) * 1000003) ^ this.f36484c) * 1000003) ^ this.f36485d;
    }

    public final String toString() {
        return "TurnCardViewPadding{top=" + this.f36482a + ", start=" + this.f36483b + ", bottom=" + this.f36484c + ", end=" + this.f36485d + "}";
    }
}
