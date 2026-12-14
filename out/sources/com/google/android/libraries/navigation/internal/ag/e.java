package com.google.android.libraries.navigation.internal.ag;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import com.google.android.libraries.navigation.internal.mk.cn;

/* JADX INFO: loaded from: classes4.dex */
final class e extends Handler {
    public e(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Object obj = message.obj;
        if (obj instanceof View) {
            View view = (View) obj;
            view.cancelPendingInputEvents();
            cn.a(view).onClick(view);
        }
    }
}
