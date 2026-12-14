package com.google.android.libraries.navigation.internal.pf;

/* JADX INFO: loaded from: classes4.dex */
final class p extends dj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f31823a;

    public p(int i7) {
        this.f31823a = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.dj
    public final int a() {
        return this.f31823a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof dj) && this.f31823a == ((dj) obj).a();
    }

    public final int hashCode() {
        return this.f31823a ^ 1000003;
    }

    public final String toString() {
        return "LoggedLabel{idInsideLabelSnapshot=" + this.f31823a + "}";
    }
}
