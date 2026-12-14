package com.google.android.libraries.navigation.internal.afb;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gi implements Serializable, gk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gk f19554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gk f19555b;

    public /* synthetic */ gi(gk gkVar, gk gkVar2) {
        this.f19554a = gkVar;
        this.f19555b = gkVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gk
    public final int a(long j7, long j8) {
        int iA = this.f19554a.a(j7, j8);
        return iA == 0 ? this.f19555b.a(j7, j8) : iA;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gk
    public final /* synthetic */ int b(Long l6, Long l7) {
        return gj.a(this, l6, l7);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gk
    public final /* synthetic */ gk c() {
        return gp.a(this);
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
    public final /* bridge */ /* synthetic */ Comparator reversed() {
        return c();
    }

    @Override // java.util.Comparator
    public final /* synthetic */ Comparator thenComparing(Comparator comparator) {
        return gj.d(this, comparator);
    }
}
