package com.google.android.libraries.navigation.internal.kw;

import android.os.Handler;

/* JADX INFO: loaded from: classes4.dex */
final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ai f28080a;

    public z(ai aiVar) {
        this.f28080a = aiVar;
    }

    public final void a(boolean z6) {
        Handler handler = this.f28080a.f27983p;
        handler.sendMessage(handler.obtainMessage(1, Boolean.valueOf(z6)));
    }
}
