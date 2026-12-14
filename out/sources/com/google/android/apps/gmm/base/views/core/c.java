package com.google.android.apps.gmm.base.views.core;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
final class c extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final WeakReference f2312a;

    public c(WeakReference weakReference) {
        super(Looper.getMainLooper());
        this.f2312a = weakReference;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        GmmProgressBar gmmProgressBar = (GmmProgressBar) this.f2312a.get();
        if (gmmProgressBar == null) {
            return;
        }
        int i7 = message.what;
        if (i7 == 1) {
            SystemClock.elapsedRealtime();
            gmmProgressBar.setVisibility(0);
        } else {
            if (i7 != 2) {
                return;
            }
            gmmProgressBar.setVisibility(4);
            int length = gmmProgressBar.f2308a.length;
        }
    }
}
