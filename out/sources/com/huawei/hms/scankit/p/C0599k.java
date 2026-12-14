package com.huawei.hms.scankit.p;

import android.graphics.Rect;
import android.hardware.Camera;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C0599k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Camera f44472a;

    public synchronized void a(Camera camera) {
        this.f44472a = camera;
    }

    public synchronized C0595j a() {
        int maxNumMeteringAreas;
        RuntimeException e7;
        Rect rect;
        try {
            maxNumMeteringAreas = this.f44472a.getParameters().getMaxNumMeteringAreas();
            try {
                rect = this.f44472a.getParameters().getMeteringAreas().get(0).rect;
            } catch (RuntimeException e8) {
                e7 = e8;
                Log.w("CameraManager", "CameraMeteringManager::getCameraMeteringData failed: " + e7.getMessage());
                rect = null;
            }
        } catch (RuntimeException e9) {
            maxNumMeteringAreas = 0;
            e7 = e9;
        }
        return new C0595j(maxNumMeteringAreas, rect);
    }

    public synchronized void a(List<C0595j.a> list) {
        try {
            Camera camera = this.f44472a;
            if (camera == null) {
                return;
            }
            Camera.Parameters parameters = camera.getParameters();
            ArrayList arrayList = new ArrayList();
            for (int i7 = 0; i7 < list.size(); i7++) {
                arrayList.add(new Camera.Area(list.get(i7).f44464a, list.get(i7).f44465b));
            }
            parameters.setMeteringAreas(arrayList);
            try {
                this.f44472a.setParameters(parameters);
            } catch (RuntimeException e7) {
                Log.w("CameraManager", "CameraMeteringManager::setCameraMeteringArea failed: " + e7.getMessage());
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
