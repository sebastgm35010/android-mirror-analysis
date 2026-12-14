package com.huawei.hms.scankit;

import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
class w implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ y f44680a;

    w(y yVar) {
        this.f44680a = yVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener = this.f44680a.f44653k;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }
}
