package com.huawei.hms.hmsscankit;

import android.app.Activity;
import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
class i implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ RemoteView.a f43547a;

    i(RemoteView.a aVar) {
        this.f43547a = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        RemoteView.a aVar = this.f43547a;
        Activity activity = aVar.f43521g;
        if (activity != null) {
            RemoteView.this.startPhotoCode(activity);
        }
    }
}
