package com.google.android.libraries.navigation.internal.oh;

import com.google.android.libraries.navigation.internal.ace.hc;
import com.google.android.libraries.navigation.internal.za.k;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hc f29901a;

    public b(hc hcVar) {
        this.f29901a = hcVar;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Long.compare(this.f29901a.f12208f, ((b) obj).f29901a.f12208f);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof b) && ((b) obj).f29901a.f12208f == this.f29901a.f12208f;
    }

    public final int hashCode() {
        return k.a(this.f29901a.f12208f);
    }
}
