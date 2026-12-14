package com.google.android.libraries.navigation.internal.yb;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes4.dex */
class al implements Serializable, b {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final bi f39574a;

    public al(bi biVar) {
        this.f39574a = biVar;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use ManualSerializationProxy");
    }

    @Override // com.google.android.libraries.navigation.internal.yb.b
    public final Object b(Object obj, Callable callable) throws ExecutionException {
        return this.f39574a.c(obj, new ak(callable));
    }

    Object writeReplace() {
        return new am(this.f39574a);
    }
}
