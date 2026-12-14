package com.google.android.libraries.navigation.internal.ju;

/* JADX INFO: loaded from: classes4.dex */
final class d extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26965a;

    public d(int i7) {
        this.f26965a = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ju.q
    public final int a() {
        return this.f26965a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof q) && this.f26965a == ((q) obj).a();
    }

    public final int hashCode() {
        return this.f26965a ^ 1000003;
    }

    public final String toString() {
        return "{" + this.f26965a + "}";
    }
}
