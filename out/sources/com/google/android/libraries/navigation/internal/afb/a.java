package com.google.android.libraries.navigation.internal.afb;

import java.io.Serializable;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements Serializable, al {
    private static final long serialVersionUID = -4940583368468432370L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f19288a;

    protected a() {
    }

    @Override // com.google.android.libraries.navigation.internal.afb.al
    public double a() {
        return this.f19288a;
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Function andThen(Function function) {
        aj.a();
        return null;
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Object apply(Object obj) {
        return com.google.android.libraries.navigation.internal.aew.c.a(this, obj);
    }

    @Override // java.util.function.LongToDoubleFunction
    public final /* synthetic */ double applyAsDouble(long j7) {
        return t(j7);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.al
    public /* synthetic */ double b(long j7, double d7) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.al
    public /* synthetic */ double c(long j7) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Function compose(Function function) {
        aj.a();
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.aew.d
    public /* synthetic */ boolean containsKey(Object obj) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.al
    public /* synthetic */ Double d(Object obj) {
        return ak.a(this, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.al
    public /* synthetic */ boolean e(long j7) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.aew.d
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        return d(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.aew.d
    public /* synthetic */ int size() {
        return -1;
    }
}
