package com.google.android.libraries.navigation.internal.afa;

import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
final class du implements dt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Comparator f19195a;

    public du(Comparator comparator) {
        this.f19195a = comparator;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.dt
    public final int a(int i7, int i8) {
        return this.f19195a.compare(Integer.valueOf(i7), Integer.valueOf(i8));
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final int compare(Integer num, Integer num2) {
        return this.f19195a.compare(num, num2);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.dt
    public final /* synthetic */ dt c() {
        return dy.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.dt
    public final /* synthetic */ dt d(dt dtVar) {
        return new dr(this, dtVar);
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ Comparator reversed() {
        return c();
    }

    @Override // java.util.Comparator
    public final /* synthetic */ Comparator thenComparing(Comparator comparator) {
        return ds.d(this, comparator);
    }
}
