package com.google.android.libraries.navigation.internal.aaf;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes4.dex */
final class az extends Handler {
    public az(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        ((com.google.android.libraries.navigation.internal.aae.n) message.obj).b();
    }
}
