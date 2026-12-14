package com.google.android.libraries.navigation.internal.afa;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dr implements Serializable, dt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ dt f19193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ dt f19194b;

    public /* synthetic */ dr(dt dtVar, dt dtVar2) {
        this.f19193a = dtVar;
        this.f19194b = dtVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.dt
    public final int a(int i7, int i8) {
        int iA = this.f19193a.a(i7, i8);
        return iA == 0 ? this.f19194b.a(i7, i8) : iA;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.dt
    public final /* synthetic */ int b(Integer num, Integer num2) {
        return ds.a(this, num, num2);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.dt
    public final /* synthetic */ dt c() {
        return dy.a(this);
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return b((Integer) obj, (Integer) obj2);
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
