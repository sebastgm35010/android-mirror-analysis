package com.huawei.hms.scankit;

import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
class q implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ BinderC0661r f44642a;

    q(BinderC0661r binderC0661r) {
        this.f44642a = binderC0661r;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f44642a.f44657o.dismiss();
    }
}
