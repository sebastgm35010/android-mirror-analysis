package com.google.android.libraries.navigation.internal.kw;

import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
public final class p extends com.google.android.libraries.navigation.internal.ll.c {
    public p() {
        super(Looper.getMainLooper());
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i7 = message.what;
        if (i7 != 1) {
            if (i7 != 2) {
                new Exception();
                return;
            } else {
                ((q) message.obj).g(com.google.android.libraries.navigation.internal.kv.ac.f27909c);
                return;
            }
        }
        Pair pair = (Pair) message.obj;
        com.google.android.libraries.navigation.internal.kv.z zVar = (com.google.android.libraries.navigation.internal.kv.z) pair.first;
        com.google.android.libraries.navigation.internal.kv.y yVar = (com.google.android.libraries.navigation.internal.kv.y) pair.second;
        try {
            zVar.a();
        } catch (RuntimeException e7) {
            q.h(yVar);
            throw e7;
        }
    }

    public p(Looper looper) {
        super(looper);
    }
}
