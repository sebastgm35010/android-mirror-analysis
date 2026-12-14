package com.google.android.libraries.navigation.internal.afb;

import java.io.Serializable;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f implements Serializable, bx {
    private static final long serialVersionUID = -4940583368468432370L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f19490a;

    protected f() {
    }

    public long a() {
        return this.f19490a;
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Function andThen(Function function) {
        bv.a();
        return null;
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Object apply(Object obj) {
        return com.google.android.libraries.navigation.internal.aew.c.a(this, obj);
    }

    @Override // java.util.function.LongUnaryOperator
    public final /* synthetic */ long applyAsLong(long j7) {
        return t(j7);
    }

    public /* synthetic */ long b(long j7, long j8) {
        throw new UnsupportedOperationException();
    }

    public /* synthetic */ long c(long j7) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Function compose(Function function) {
        bv.a();
        return null;
    }

    public /* synthetic */ boolean containsKey(Object obj) {
        throw null;
    }

    public /* synthetic */ Long d(Object obj) {
        return bw.a(this, obj);
    }

    public /* synthetic */ boolean e(long j7) {
        throw null;
    }

    public /* bridge */ /* synthetic */ Object get(Object obj) {
        return d(obj);
    }

    public /* synthetic */ int size() {
        return -1;
    }
}
