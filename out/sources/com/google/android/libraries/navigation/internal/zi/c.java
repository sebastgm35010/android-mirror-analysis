package com.google.android.libraries.navigation.internal.zi;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f42449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f42450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f42451c;

    public c(String str, int i7, int i8) {
        if (str == null) {
            throw new NullPointerException("Null host");
        }
        this.f42449a = str;
        this.f42450b = i7;
        this.f42451c = i8;
    }

    @Override // com.google.android.libraries.navigation.internal.zi.n
    public final int a() {
        return this.f42451c;
    }

    @Override // com.google.android.libraries.navigation.internal.zi.n
    public final int b() {
        return this.f42450b;
    }

    @Override // com.google.android.libraries.navigation.internal.zi.n
    public final String c() {
        return this.f42449a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.f42449a.equals(nVar.c()) && this.f42450b == nVar.b() && this.f42451c == nVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f42449a.hashCode() ^ 1000003) * 1000003) ^ this.f42450b) * 1000003) ^ this.f42451c;
    }

    public final String toString() {
        return "QuicHint{host=" + this.f42449a + ", port=" + this.f42450b + ", alternatePort=" + this.f42451c + "}";
    }
}
