package com.google.android.libraries.navigation.internal.ny;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f29688a;

    public a(long j7) {
        this.f29688a = j7;
    }

    @Override // com.google.android.libraries.navigation.internal.ny.f
    public final long a() {
        return this.f29688a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof f) && this.f29688a == ((f) obj).a();
    }

    public final int hashCode() {
        long j7 = this.f29688a;
        return ((int) (j7 ^ (j7 >>> 32))) ^ 1000003;
    }

    public final String toString() {
        return "CalloutId{id=" + this.f29688a + "}";
    }
}
