package com.google.android.libraries.navigation.internal.yb;

import com.google.android.libraries.navigation.internal.ze.ch;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes4.dex */
final class aj extends al implements m {
    private static final long serialVersionUID = 1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj(h hVar, j jVar) {
        super(new bi(hVar, jVar));
        com.google.android.libraries.navigation.internal.ya.ar.q(jVar);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use LoadingSerializationProxy");
    }

    @Override // com.google.android.libraries.navigation.internal.ya.aa
    public final Object a(Object obj) {
        return c(obj);
    }

    public final Object c(Object obj) {
        try {
            bi biVar = this.f39574a;
            return biVar.c(obj, biVar.f39669s);
        } catch (ExecutionException e7) {
            throw new ch(e7.getCause());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.yb.al
    Object writeReplace() {
        return new ag(this.f39574a);
    }
}
