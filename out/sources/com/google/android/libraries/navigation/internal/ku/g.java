package com.google.android.libraries.navigation.internal.ku;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"HandlerLeak"})
final class g extends com.google.android.libraries.navigation.internal.ll.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ h f27868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f27869b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
        this.f27868a = hVar;
        this.f27869b = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what != 1) {
            return;
        }
        int iE = this.f27868a.e(this.f27869b);
        int i7 = ai.f27855d;
        if (iE == 1 || iE == 2 || iE == 3 || iE == 9) {
            this.f27868a.b(this.f27869b, iE);
        }
    }
}
