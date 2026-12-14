package com.google.android.libraries.navigation.internal.afb;

import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
final class gl implements gk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Comparator f19556a;

    public gl(Comparator comparator) {
        this.f19556a = comparator;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gk
    public final int a(long j7, long j8) {
        return this.f19556a.compare(Long.valueOf(j7), Long.valueOf(j8));
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final int compare(Long l6, Long l7) {
        return this.f19556a.compare(l6, l7);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gk
    public final /* synthetic */ gk c() {
        return gp.a(this);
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
