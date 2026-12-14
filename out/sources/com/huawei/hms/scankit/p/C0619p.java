package com.huawei.hms.scankit.p;

import android.hardware.Camera;
import android.os.Handler;
import android.os.Message;
import net.easyconn.carman.wws.R;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C0619p implements Camera.PreviewCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C0591i.d f44526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C0615o f44527b;

    public C0619p(C0615o c0615o, C0591i.d dVar) {
        this.f44526a = dVar;
        this.f44527b = c0615o;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        Handler handlerB = this.f44527b.b();
        if (handlerB == null) {
            this.f44526a.a(bArr);
            return;
        }
        Message.obtain(handlerB, R.interpolator.btn_radio_to_on_mtrl_animation_interpolator_0, "MLKitCamera").sendToTarget();
        this.f44526a.a(bArr);
        Message.obtain(handlerB, R.interpolator.fast_out_slow_in).sendToTarget();
    }
}
