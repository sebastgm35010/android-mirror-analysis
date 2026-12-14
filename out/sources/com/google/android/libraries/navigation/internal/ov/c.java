package com.google.android.libraries.navigation.internal.ov;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import android.view.GestureDetector;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"HandlerLeak"})
final class c extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ f f30209a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar, Handler handler) {
        super(handler.getLooper());
        this.f30209a = fVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i7 = message.what;
        if (i7 == 1) {
            this.f30209a.f30220k.i();
            return;
        }
        if (i7 == 2) {
            f fVar = this.f30209a;
            fVar.f30219j.removeMessages(3);
            fVar.f30223n = true;
            fVar.f30220k.a(fVar.f30226q);
            return;
        }
        if (i7 != 3) {
            throw new RuntimeException("Unknown message ".concat(String.valueOf(message)));
        }
        f fVar2 = this.f30209a;
        GestureDetector.OnDoubleTapListener onDoubleTapListener = fVar2.f30221l;
        if (onDoubleTapListener == null || fVar2.f30222m) {
            return;
        }
        onDoubleTapListener.onSingleTapConfirmed(fVar2.f30226q);
    }
}
