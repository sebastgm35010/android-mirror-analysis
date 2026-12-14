package com.google.android.libraries.navigation.internal.afa;

import java.io.Serializable;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c implements Serializable, as {
    private static final long serialVersionUID = -4940583368468432370L;

    protected c() {
    }

    public /* synthetic */ Object a(int i7, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Object apply(Object obj) {
        return com.google.android.libraries.navigation.internal.aew.c.a(this, obj);
    }

    public /* synthetic */ Object b(int i7) {
        throw new UnsupportedOperationException();
    }

    public /* synthetic */ boolean c(int i7) {
        throw null;
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Function compose(Function function) {
        throw new NoSuchMethodError();
    }

    public /* synthetic */ boolean containsKey(Object obj) {
        throw null;
    }

    public /* synthetic */ Object get(Object obj) {
        return ar.a(this, obj);
    }

    public /* synthetic */ int size() {
        return -1;
    }

    @Override // java.util.function.IntFunction
    public final /* synthetic */ Object apply(int i7) {
        return p(i7);
    }
}
