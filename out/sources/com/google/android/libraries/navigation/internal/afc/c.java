package com.google.android.libraries.navigation.internal.afc;

import java.io.Serializable;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c implements Serializable, bk {
    private static final long serialVersionUID = -4940583368468432370L;

    protected c() {
    }

    @Override // com.google.android.libraries.navigation.internal.afc.bk
    public /* synthetic */ int a(Object obj, int i7) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Function andThen(Function function) {
        throw new NoSuchMethodError();
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Object apply(Object obj) {
        return com.google.android.libraries.navigation.internal.aew.c.a(this, obj);
    }

    @Override // java.util.function.ToIntFunction
    public final /* synthetic */ int applyAsInt(Object obj) {
        return o(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.bk
    public /* synthetic */ int b(Object obj) {
        throw new UnsupportedOperationException();
    }

    public /* synthetic */ Integer c(Object obj) {
        return bj.a(this, obj);
    }

    public /* synthetic */ boolean containsKey(Object obj) {
        throw null;
    }

    public /* bridge */ /* synthetic */ Object get(Object obj) {
        return c(obj);
    }

    public /* synthetic */ int size() {
        return -1;
    }
}
