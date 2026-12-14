package com.google.android.libraries.navigation.internal.aag;

import android.os.Handler;
import android.os.Message;
import android.view.GestureDetector;

/* JADX INFO: loaded from: classes4.dex */
final class e extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ f f7041a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, Handler handler) {
        super(handler.getLooper());
        this.f7041a = fVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i7 = message.what;
        if (i7 == 1) {
            f fVar = this.f7041a;
            fVar.f7051j.onShowPress(fVar.f7057p);
            return;
        }
        if (i7 == 2) {
            f fVar2 = this.f7041a;
            fVar2.f7050i.removeMessages(3);
            fVar2.f7054m = true;
            fVar2.f7051j.onLongPress(fVar2.f7057p);
            return;
        }
        if (i7 != 3) {
            throw new IllegalStateException("Unknown message ".concat(String.valueOf(message)));
        }
        f fVar3 = this.f7041a;
        GestureDetector.OnDoubleTapListener onDoubleTapListener = fVar3.f7052k;
        if (onDoubleTapListener == null || fVar3.f7053l) {
            return;
        }
        onDoubleTapListener.onSingleTapConfirmed(fVar3.f7057p);
    }
}
