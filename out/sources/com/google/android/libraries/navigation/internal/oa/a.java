package com.google.android.libraries.navigation.internal.oa;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f29709a;

    public a(long j7) {
        this.f29709a = j7;
    }

    @Override // com.google.android.libraries.navigation.internal.oa.c
    public final long a() {
        return this.f29709a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof c) && this.f29709a == ((c) obj).a();
    }

    public final int hashCode() {
        long j7 = this.f29709a;
        return ((int) (j7 ^ (j7 >>> 32))) ^ 1000003;
    }

    public final String toString() {
        return "CvoRegistrationId{id=" + this.f29709a + "}";
    }
}
