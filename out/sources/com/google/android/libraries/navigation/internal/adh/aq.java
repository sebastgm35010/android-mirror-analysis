package com.google.android.libraries.navigation.internal.adh;

/* JADX INFO: loaded from: classes4.dex */
final class aq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f15067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15068b;

    public aq(Object obj, int i7) {
        this.f15067a = obj;
        this.f15068b = i7;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof aq)) {
            return false;
        }
        aq aqVar = (aq) obj;
        return this.f15067a == aqVar.f15067a && this.f15068b == aqVar.f15068b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f15067a) * 65535) + this.f15068b;
    }
}
