package com.google.android.libraries.navigation.internal.jw;

/* JADX INFO: loaded from: classes4.dex */
final class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f27065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f27066b;

    public a(int i7, long j7) {
        this.f27065a = i7;
        this.f27066b = j7;
    }

    @Override // com.google.android.libraries.navigation.internal.jw.e
    public final int a() {
        return this.f27065a;
    }

    @Override // com.google.android.libraries.navigation.internal.jw.e
    public final long b() {
        return this.f27066b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f27065a == eVar.a() && this.f27066b == eVar.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j7 = this.f27066b;
        return ((int) (j7 ^ (j7 >>> 32))) ^ ((this.f27065a ^ 1000003) * 1000003);
    }
}
