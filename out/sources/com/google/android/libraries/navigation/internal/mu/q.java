package com.google.android.libraries.navigation.internal.mu;

/* JADX INFO: loaded from: classes4.dex */
final class q extends ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharSequence f29092a;

    public q(CharSequence charSequence) {
        this.f29092a = charSequence;
    }

    @Override // com.google.android.libraries.navigation.internal.mu.ad
    public final CharSequence a() {
        return this.f29092a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ad) {
            return this.f29092a.equals(((ad) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f29092a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "ConstantCharSequenceViewPropertyValue{charSequence=" + this.f29092a.toString() + "}";
    }
}
