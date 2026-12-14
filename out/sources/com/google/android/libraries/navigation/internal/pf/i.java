package com.google.android.libraries.navigation.internal.pf;

import com.google.android.libraries.navigation.internal.ace.hc;

/* JADX INFO: loaded from: classes4.dex */
final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public hc f31805b;

    public i(int i7, hc hcVar) {
        this.f31804a = i7;
        this.f31805b = hcVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f31804a == iVar.f31804a && this.f31805b == iVar.f31805b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f31804a * 37) + System.identityHashCode(this.f31805b);
    }
}
