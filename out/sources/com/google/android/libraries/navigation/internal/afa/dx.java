package com.google.android.libraries.navigation.internal.afa;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public final class dx implements Serializable, dt {
    private static final long serialVersionUID = 1;

    protected dx() {
    }

    private Object readResolve() {
        return dy.f19198b;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.dt
    public final int a(int i7, int i8) {
        return -Integer.compare(i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.dt
    public final /* synthetic */ int b(Integer num, Integer num2) {
        return ds.a(this, num, num2);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.dt
    public final dt c() {
        return dy.f19197a;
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
    public final /* synthetic */ Comparator reversed() {
        return dy.f19197a;
    }

    @Override // java.util.Comparator
    public final /* synthetic */ Comparator thenComparing(Comparator comparator) {
        return ds.d(this, comparator);
    }
}
