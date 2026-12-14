package com.huawei.hms.scankit.p;

import android.hardware.Camera;
import android.util.Log;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C0607m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Camera f44492a;

    public synchronized void a(Camera camera) {
        this.f44492a = camera;
    }

    public synchronized boolean b() {
        Camera camera = this.f44492a;
        if (camera == null) {
            return false;
        }
        return camera.getParameters().isZoomSupported();
    }

    public synchronized C0603l a() {
        return new C0603l(this.f44492a.getParameters().getMaxZoom(), this.f44492a.getParameters().getZoom(), this.f44492a.getParameters().getZoomRatios());
    }

    public synchronized void a(int i7) {
        Camera camera = this.f44492a;
        if (camera == null) {
            return;
        }
        Camera.Parameters parameters = camera.getParameters();
        parameters.setZoom(i7);
        try {
            this.f44492a.setParameters(parameters);
        } catch (RuntimeException e7) {
            Log.e("CameraManager", "CameraZoomManager::setCameraZoomIndex failed: " + e7.getMessage());
        }
    }
}
