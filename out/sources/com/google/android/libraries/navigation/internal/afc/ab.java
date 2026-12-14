package com.google.android.libraries.navigation.internal.afc;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ab implements Serializable, jp {
    private static final long serialVersionUID = -4940583368468432370L;

    protected ab() {
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Object apply(Object obj) {
        return com.google.android.libraries.navigation.internal.aew.c.a(this, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.aew.d
    public /* synthetic */ boolean containsKey(Object obj) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.aew.d
    public /* synthetic */ int size() {
        return -1;
    }
}
