package com.google.android.libraries.navigation.internal.ls;

import android.content.Context;
import android.os.RemoteException;
import android.util.Pair;
import com.google.android.libraries.navigation.internal.kw.bd;
import com.google.android.libraries.navigation.internal.kw.bj;

/* JADX INFO: loaded from: classes4.dex */
public final class aj extends com.google.android.libraries.navigation.internal.kv.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f28490a = 0;

    static {
        Pair.create(new al(), com.google.android.libraries.navigation.internal.lw.x.a(null));
    }

    public aj(Context context) {
        super(context, x.f28534a, com.google.android.libraries.navigation.internal.kv.g.f27916a, com.google.android.libraries.navigation.internal.kv.n.f27923a);
    }

    public final com.google.android.libraries.navigation.internal.lw.o a(final String str, final int i7, final String[] strArr) {
        bj bjVar = new bj();
        bjVar.f28040a = new bd() { // from class: com.google.android.libraries.navigation.internal.ls.ae
            @Override // com.google.android.libraries.navigation.internal.kw.bd
            public final void a(Object obj, Object obj2) throws RemoteException {
                ((com.google.android.libraries.navigation.internal.lt.h) ((com.google.android.libraries.navigation.internal.lt.i) obj).u()).i(new ai((com.google.android.libraries.navigation.internal.lw.r) obj2), str, i7, strArr);
            }
        };
        return e(bjVar.a());
    }
}
