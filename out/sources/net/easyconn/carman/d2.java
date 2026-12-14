package net.easyconn.carman;

import android.graphics.Bitmap;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OverImage;

/* JADX INFO: loaded from: classes7.dex */
public class d2 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f55188b = false;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private Bitmap f55189f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private long f55190g0;

    @Override // java.lang.Runnable
    public void run() {
        if (Config.isMoto()) {
            return;
        }
        if (f4.a.h().q()) {
            L.v("StartSafeDriveOverlayRunnable", "third app show, skip send safe drive bitmap");
            return;
        }
        if (this.f55188b) {
            return;
        }
        this.f55188b = true;
        try {
            if (net.easyconn.carman.common.base.o0.I() || net.easyconn.carman.sdk_communication.m.a().b()) {
                Bitmap bitmap = this.f55189f0;
                if (bitmap == null || bitmap.isRecycled()) {
                    this.f55189f0 = OverImage.createSafeDriveImg(net.easyconn.carman.common.base.x.a());
                }
                L.d("StartSafeDriveOverlayRunnable", "send SafeDrive bitmap");
                net.easyconn.carman.sdk_communication.m.a().e(Integer.MAX_VALUE);
                net.easyconn.carman.sdk_communication.m.a().c(Integer.MAX_VALUE, this.f55189f0);
                net.easyconn.carman.common.h.o(this.f55189f0);
            }
            this.f55188b = false;
            if (System.currentTimeMillis() - this.f55190g0 > 2000) {
                this.f55190g0 = System.currentTimeMillis();
            }
        } catch (Throwable th) {
            this.f55188b = false;
            throw th;
        }
    }
}
