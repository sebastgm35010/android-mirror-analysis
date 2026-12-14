package com.google.android.libraries.navigation.internal.afb;

import java.io.Serializable;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h implements Serializable, di {
    private static final long serialVersionUID = -4940583368468432370L;

    protected h() {
    }

    public /* synthetic */ Object a(long j7, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Object apply(Object obj) {
        return com.google.android.libraries.navigation.internal.aew.c.a(this, obj);
    }

    public /* synthetic */ Object b(long j7) {
        throw new UnsupportedOperationException();
    }

    public /* synthetic */ boolean c(long j7) {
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
        return dh.a(this, obj);
    }

    public /* synthetic */ int size() {
        return -1;
    }

    @Override // java.util.function.LongFunction
    public final /* synthetic */ Object apply(long j7) {
        return aN(j7);
    }
}
