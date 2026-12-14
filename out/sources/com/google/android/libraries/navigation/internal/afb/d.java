package com.google.android.libraries.navigation.internal.afb;

import java.io.Serializable;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d implements Serializable, ax {
    private static final long serialVersionUID = -4940583368468432370L;

    protected d() {
    }

    public /* synthetic */ int a(long j7, int i7) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Function andThen(Function function) {
        av.a();
        return null;
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Object apply(Object obj) {
        return com.google.android.libraries.navigation.internal.aew.c.a(this, obj);
    }

    @Override // java.util.function.LongToIntFunction
    public final /* synthetic */ int applyAsInt(long j7) {
        return s(j7);
    }

    public /* synthetic */ int b(long j7) {
        throw new UnsupportedOperationException();
    }

    public /* synthetic */ Integer c(Object obj) {
        return aw.a(this, obj);
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Function compose(Function function) {
        av.a();
        return null;
    }

    public /* synthetic */ boolean containsKey(Object obj) {
        throw null;
    }

    public /* synthetic */ boolean d(long j7) {
        throw null;
    }

    public /* bridge */ /* synthetic */ Object get(Object obj) {
        return c(obj);
    }

    public /* synthetic */ int size() {
        return -1;
    }
}
