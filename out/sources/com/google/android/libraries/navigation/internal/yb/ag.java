package com.google.android.libraries.navigation.internal.yb;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
final class ag extends am implements Serializable, m {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    transient m f39568a;

    public ag(bi biVar) {
        super(biVar);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f39568a = d().c(this.f39584k);
    }

    private Object readResolve() {
        return this.f39568a;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.aa
    public final Object a(Object obj) {
        return ((aj) this.f39568a).c(obj);
    }
}
