package com.google.android.libraries.navigation.internal.afb;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public final class gn implements Serializable, gk {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final gk f19557a;

    protected gn(gk gkVar) {
        this.f19557a = gkVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gk
    public final int a(long j7, long j8) {
        return this.f19557a.a(j8, j7);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gk
    public final /* synthetic */ int b(Long l6, Long l7) {
        return gj.a(this, l6, l7);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gk
    public final gk c() {
        return this.f19557a;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return b((Long) obj, (Long) obj2);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gk
    public final /* synthetic */ gk d(gk gkVar) {
        return new gi(this, gkVar);
    }

    @Override // java.util.Comparator
    public final /* synthetic */ Comparator reversed() {
        return this.f19557a;
    }

    @Override // java.util.Comparator
    public final /* synthetic */ Comparator thenComparing(Comparator comparator) {
        return gj.d(this, comparator);
    }
}
