package com.google.android.libraries.navigation.internal.wi;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f38681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f38682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f38683c;

    public a(boolean z6, boolean z7, long j7) {
        this.f38681a = z6;
        this.f38682b = z7;
        this.f38683c = j7;
    }

    @Override // com.google.android.libraries.navigation.internal.wi.b
    public final long a() {
        return this.f38683c;
    }

    @Override // com.google.android.libraries.navigation.internal.wi.b
    public final boolean b() {
        return this.f38682b;
    }

    @Override // com.google.android.libraries.navigation.internal.wi.b
    public final boolean c() {
        return this.f38681a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f38681a == bVar.c() && this.f38682b == bVar.b() && this.f38683c == bVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i7 = true != this.f38681a ? 1237 : 1231;
        int i8 = true != this.f38682b ? 1237 : 1231;
        long j7 = this.f38683c;
        return ((((i7 ^ 1000003) * 1000003) ^ i8) * 1000003) ^ ((int) (j7 ^ (j7 >>> 32)));
    }

    public final String toString() {
        return "ProjectProperties{isHappyMeal=" + this.f38681a + ", canSkipToS=" + this.f38682b + ", getProjectNumber=" + this.f38683c + "}";
    }
}
