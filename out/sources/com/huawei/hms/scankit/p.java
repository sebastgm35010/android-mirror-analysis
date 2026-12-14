package com.huawei.hms.scankit;

import android.app.Activity;
import android.content.Context;
import android.view.OrientationEventListener;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;

/* JADX INFO: loaded from: classes5.dex */
class p extends OrientationEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ BinderC0661r f43953a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    p(BinderC0661r binderC0661r, Context context) {
        super(context);
        this.f43953a = binderC0661r;
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i7) {
        if (((Activity) this.f43953a.f44647e).isInMultiWindowMode()) {
            int rotation = ((Activity) this.f43953a.f44647e).getWindowManager().getDefaultDisplay().getRotation();
            boolean zA = com.huawei.hms.scankit.util.b.a();
            boolean zC = com.huawei.hms.scankit.util.b.c();
            if (com.huawei.hms.scankit.util.b.d(this.f43953a.f44647e) && !zA) {
                this.f43953a.a(90);
                return;
            }
            if (com.huawei.hms.scankit.util.b.b((Activity) this.f43953a.f44647e) && !zC) {
                this.f43953a.a(90);
                return;
            }
            if (rotation == 0) {
                this.f43953a.a(90);
                return;
            }
            if (rotation == 1) {
                this.f43953a.a(0);
            } else if (rotation == 2) {
                this.f43953a.a(SubsamplingScaleImageView.ORIENTATION_270);
            } else {
                if (rotation != 3) {
                    return;
                }
                this.f43953a.a(180);
            }
        }
    }
}
