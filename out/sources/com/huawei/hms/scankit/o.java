package com.huawei.hms.scankit;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
class o implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ BinderC0661r f43952a;

    o(BinderC0661r binderC0661r) {
        this.f43952a = binderC0661r;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        this.f43952a.f44650h.a(motionEvent);
        return true;
    }
}
