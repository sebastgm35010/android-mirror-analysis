package net.easyconn.carman.common.base;

import android.app.Dialog;
import android.content.Context;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d extends Dialog {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BaseProjectableActivity f54229b;

    public d(Context context, int i7) {
        super(context, i7);
        if (context instanceof BaseProjectableActivity) {
            this.f54229b = (BaseProjectableActivity) context;
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f54229b != null && motionEvent.getDeviceId() != 0) {
            if (this.f54229b.w()) {
                this.f54229b.B();
            } else {
                this.f54229b.z();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.app.Dialog
    public void show() {
        BaseProjectableActivity baseProjectableActivity = this.f54229b;
        if (baseProjectableActivity != null) {
            baseProjectableActivity.f54132f0 = this;
        }
        super.show();
    }
}
