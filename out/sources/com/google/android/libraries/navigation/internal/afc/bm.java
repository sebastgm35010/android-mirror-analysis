package com.google.android.libraries.navigation.internal.afc;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class bm extends c implements Serializable, Cloneable {
    private static final long serialVersionUID = -7046029254386353129L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Object f19665a;

    protected bm(Object obj) {
        this.f19665a = obj;
    }

    public final Object clone() {
        return this;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.c, com.google.android.libraries.navigation.internal.aew.d
    public final boolean containsKey(Object obj) {
        return Objects.equals(this.f19665a, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.bk
    public final int o(Object obj) {
        Objects.equals(this.f19665a, obj);
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.c, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return 1;
    }
}
