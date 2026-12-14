package com.huawei.hms.scankit.p;

import android.hardware.Camera;
import android.util.Log;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C0579f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Camera f44360a;

    public synchronized void a(Camera camera) {
        this.f44360a = camera;
    }

    public synchronized C0575e a() {
        return new C0575e(this.f44360a.getParameters().getMaxExposureCompensation(), this.f44360a.getParameters().getMinExposureCompensation(), this.f44360a.getParameters().getExposureCompensation(), this.f44360a.getParameters().getExposureCompensationStep());
    }

    public synchronized void a(int i7) {
        Camera camera = this.f44360a;
        if (camera == null) {
            return;
        }
        try {
            Camera.Parameters parameters = camera.getParameters();
            parameters.setExposureCompensation(i7);
            StringBuilder sb = new StringBuilder();
            sb.append("setExpuseModeA: ");
            sb.append(parameters.getAutoExposureLock());
            Log.i("WWYYEHG", sb.toString());
            this.f44360a.setParameters(parameters);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("setExpuseModeB: ");
            sb2.append(parameters.getAutoExposureLock());
            Log.i("WWYYEHG", sb2.toString());
        } catch (RuntimeException unused) {
            Log.w("CameraManager", "CameraExposureManager::setCompensation failed");
        }
    }
}
