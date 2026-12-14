package com.google.android.libraries.navigation.internal.ag;

import android.os.Message;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes4.dex */
final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ f f20198a;

    public a(f fVar) {
        this.f20198a = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.f20198a.f20210d.removeCallbacksAndMessages(null);
        Message messageObtain = Message.obtain();
        messageObtain.obj = view;
        this.f20198a.f20210d.sendMessageDelayed(messageObtain, ViewConfiguration.getPressedStateDuration());
    }
}
