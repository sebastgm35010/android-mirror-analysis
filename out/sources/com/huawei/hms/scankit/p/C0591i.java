package com.huawei.hms.scankit.p;

import android.content.Context;
import android.graphics.Point;
import android.hardware.Camera;
import android.util.Log;
import android.view.TextureView;
import com.huawei.hms.mlkit.common.ha.HianalyticsLogProvider;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C0591i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C0567c f44395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f44396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f44397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Camera.PreviewCallback f44398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WeakReference<Context> f44399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private C0583g f44400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private C0579f f44401g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private C0607m f44402h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private C0599k f44403i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Camera f44404j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private C0571d f44405k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private C0615o f44406l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f44407m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private b f44408n = b.CAMERA_CLOSED;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f44409o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f44410p = -1;

    /* JADX INFO: renamed from: com.huawei.hms.scankit.p.i$a */
    public interface a {
        void a(Point point);
    }

    /* JADX INFO: renamed from: com.huawei.hms.scankit.p.i$b */
    public enum b {
        CAMERA_CLOSED(1),
        CAMERA_OPENED(2),
        CAMERA_INITIALED(3),
        PREVIEW_STARTED(4),
        PREVIEW_STOPPED(5);


        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f44417g;

        b(int i7) {
            this.f44417g = i7;
        }

        public int a() {
            return this.f44417g;
        }
    }

    /* JADX INFO: renamed from: com.huawei.hms.scankit.p.i$c */
    public interface c {
        void a();

        void b();

        void onClosed();
    }

    /* JADX INFO: renamed from: com.huawei.hms.scankit.p.i$d */
    public interface d {
        void a(byte[] bArr);
    }

    /* JADX INFO: renamed from: com.huawei.hms.scankit.p.i$e */
    private static class e implements Camera.PreviewCallback {
        private e() {
        }

        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(byte[] bArr, Camera camera) {
        }
    }

    public C0591i(Context context, C0567c c0567c) {
        if (context == null || c0567c == null) {
            throw new IllegalArgumentException("CameraManager constructor param invalid");
        }
        this.f44399e = new WeakReference<>(context);
        this.f44395a = c0567c;
        this.f44407m = c0567c.f();
        this.f44405k = new C0571d();
        this.f44401g = new C0579f();
        this.f44402h = new C0607m();
        this.f44403i = new C0599k();
        this.f44406l = new C0615o(context);
        s();
    }

    private void r() {
        if (HianalyticsLogProvider.getInstance().sdkForbiddenHiLog(this.f44399e.get())) {
            Log.w("CameraManager", "CameraManager::closeHaTimer failed");
            return;
        }
        HianalyticsLogProvider.getInstance().reportAndCancelTimer("MLKitCamera");
        if (this.f44409o) {
            this.f44406l.a();
            this.f44409o = false;
        }
    }

    private void s() {
        if (HianalyticsLogProvider.getInstance().sdkForbiddenHiLog(this.f44399e.get())) {
            Log.w("CameraManager", "CameraManager::initialHaTimer failed");
            return;
        }
        HianalyticsLogProvider.getInstance().initTimer("MLKitCamera");
        if (this.f44409o) {
            return;
        }
        this.f44406l.start();
        this.f44409o = true;
    }

    public synchronized void a(d dVar) {
        try {
            if (dVar == null) {
                throw new IllegalArgumentException("CameraManager::setFrameCallback param invalid");
            }
            this.f44398d = new C0619p(this.f44406l, dVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized C0575e b() {
        if (this.f44404j == null || this.f44408n.a() == b.CAMERA_CLOSED.a()) {
            return null;
        }
        try {
            return this.f44401g.a();
        } catch (Exception unused) {
            Log.e("CameraManager", "CameraManager::getCameraExposureData failed");
            return null;
        }
    }

    public synchronized void c(int i7) {
        if (this.f44404j != null && this.f44408n.a() != b.CAMERA_CLOSED.a()) {
            this.f44402h.a(i7);
        }
    }

    public synchronized int d() {
        return this.f44395a.d();
    }

    public synchronized Point e() {
        return this.f44405k.a();
    }

    public synchronized b f() {
        return this.f44408n;
    }

    public synchronized C0603l g() {
        if (this.f44404j != null && this.f44408n.a() != b.CAMERA_CLOSED.a()) {
            return this.f44402h.a();
        }
        return null;
    }

    public synchronized String h() {
        return this.f44407m;
    }

    public synchronized boolean i() {
        return this.f44404j != null && this.f44408n.a() >= b.CAMERA_OPENED.a();
    }

    public synchronized boolean j() {
        return this.f44402h.b();
    }

    public synchronized void k() {
        r();
        this.f44397c = null;
    }

    public synchronized void l() {
        try {
            try {
                if (this.f44408n.a() == b.PREVIEW_STARTED.a()) {
                    a();
                    q();
                    this.f44408n = b.PREVIEW_STOPPED;
                }
                if (h().equals("torch")) {
                    a("off");
                }
                if (this.f44408n.a() >= b.CAMERA_OPENED.a()) {
                    this.f44408n = b.CAMERA_CLOSED;
                    Camera camera = this.f44404j;
                    if (camera != null) {
                        camera.setPreviewCallback(null);
                        this.f44404j.stopPreview();
                        this.f44404j.release();
                        this.f44404j = null;
                    }
                    c cVar = this.f44396b;
                    if (cVar != null) {
                        cVar.onClosed();
                    }
                }
            } catch (RuntimeException unused) {
                Log.e("CameraManager", "CameraManager::onPause failed");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void m() {
        b bVar = this.f44408n;
        if (bVar == b.CAMERA_CLOSED || bVar == b.PREVIEW_STOPPED) {
            int iD = d(this.f44395a.b());
            Log.i("CameraManager", "onResume: " + iD);
            try {
                this.f44404j = Camera.open(iD);
            } catch (RuntimeException e7) {
                Log.e("CameraManager", "CameraManager::Camera open failed, " + e7.getMessage());
            }
            if (this.f44404j == null) {
                Log.e("CameraManager", "CameraManager::initCamera failed");
                c cVar = this.f44396b;
                if (cVar != null) {
                    cVar.b();
                }
            } else {
                c cVar2 = this.f44396b;
                if (cVar2 != null) {
                    cVar2.a();
                }
                this.f44408n = b.CAMERA_OPENED;
            }
        }
    }

    public synchronized void n() {
        Camera camera;
        if (this.f44408n.a() < b.CAMERA_OPENED.a()) {
            return;
        }
        if (this.f44395a.c() != 0 && (camera = this.f44404j) != null) {
            camera.setPreviewCallback(new e());
        }
    }

    public synchronized void o() {
        try {
            if (this.f44395a.c() == 1) {
                Log.d("CameraManager", "CameraManager::requestPreviewFrame PREVIEW_ONE_SHOT");
                if (this.f44408n == b.PREVIEW_STOPPED) {
                    return;
                }
                Camera camera = this.f44404j;
                if (camera != null) {
                    camera.setOneShotPreviewCallback(this.f44398d);
                }
            } else if (this.f44395a.c() == 0) {
                Log.d("CameraManager", "CameraManager::requestPreviewFrame PICTURE_MODE");
                if (this.f44408n == b.PREVIEW_STOPPED) {
                    p();
                }
            } else if (this.f44395a.c() == 2) {
                Log.d("CameraManager", "CameraManager::requestPreviewFrame PREVIEW_MULTI_SHOT");
                if (this.f44408n == b.PREVIEW_STOPPED) {
                    return;
                }
                Camera camera2 = this.f44404j;
                if (camera2 != null) {
                    camera2.setPreviewCallback(this.f44398d);
                }
            } else {
                Log.w("CameraManager", "CameraManager::requestPreviewFrame unknown mode");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void p() {
        try {
            if (this.f44408n.a() < b.CAMERA_INITIALED.a()) {
                Log.w("CameraManager", "CameraManager::startPreview camera is not initialed yet");
                return;
            }
            Camera camera = this.f44404j;
            if (camera != null) {
                camera.startPreview();
                this.f44408n = b.PREVIEW_STARTED;
            }
        } catch (RuntimeException unused) {
            Log.w("CameraManager", "stopPreview error");
        }
    }

    public synchronized void q() {
        try {
            if (this.f44408n.a() < b.PREVIEW_STARTED.a()) {
                Log.w("CameraManager", "CameraManager::startPreview camera is not startPreview yet");
                return;
            }
            Camera camera = this.f44404j;
            if (camera != null) {
                camera.setPreviewCallback(null);
                this.f44404j.stopPreview();
                this.f44408n = b.PREVIEW_STOPPED;
            }
        } catch (RuntimeException unused) {
            Log.w("CameraManager", "stopPreview error");
        }
    }

    private int d(int i7) {
        if (i7 != 0 && i7 != 1) {
            return 0;
        }
        int numberOfCameras = Camera.getNumberOfCameras();
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        for (int i8 = 0; i8 < numberOfCameras; i8++) {
            Camera.getCameraInfo(i8, cameraInfo);
            if (cameraInfo.facing == i7) {
                Log.i("CameraManager", "findCameraId: " + i8);
                return i8;
            }
        }
        return 0;
    }

    public synchronized void a(c cVar) {
        try {
            if (cVar != null) {
                this.f44396b = cVar;
            } else {
                throw new IllegalArgumentException("CameraManager::setCameraStatusListener param invalid");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized C0595j c() {
        if (this.f44404j != null && this.f44408n.a() != b.CAMERA_CLOSED.a()) {
            return this.f44403i.a();
        }
        return null;
    }

    public synchronized void b(int i7) {
        if (this.f44404j != null && this.f44408n.a() != b.CAMERA_CLOSED.a()) {
            this.f44401g.a(i7);
        }
    }

    public synchronized void a(TextureView textureView) throws IOException {
        try {
            if (textureView != null) {
                if (this.f44408n.a() != b.CAMERA_OPENED.a()) {
                    Log.w("CameraManager", "CameraManager::initCamera camera is not opened yet");
                    m();
                }
                this.f44401g.a(this.f44404j);
                this.f44402h.a(this.f44404j);
                this.f44403i.a(this.f44404j);
                Camera camera = this.f44404j;
                if (camera != null) {
                    camera.setPreviewTexture(textureView.getSurfaceTexture());
                }
                this.f44405k.a(this.f44404j, this.f44395a);
                Camera camera2 = this.f44404j;
                if (camera2 != null) {
                    camera2.setDisplayOrientation(this.f44395a.d());
                }
                a aVar = this.f44397c;
                if (aVar != null) {
                    aVar.a(this.f44405k.a());
                }
                this.f44408n = b.CAMERA_INITIALED;
            } else {
                throw new IllegalArgumentException("CameraManager::initCamera SurfaceHolder is null");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void a(String str) {
        try {
            if (this.f44404j == null || this.f44408n.a() == b.CAMERA_CLOSED.a()) {
                return;
            }
            if ("off".equals(str) || "torch".equals(str)) {
                Camera.Parameters parameters = this.f44404j.getParameters();
                parameters.setFlashMode(str);
                this.f44404j.setParameters(parameters);
                this.f44407m = str;
            }
        } catch (RuntimeException unused) {
            Log.w("CameraManager", "CameraManager::setTorchStatus error");
        }
    }

    public synchronized void a() {
        C0583g c0583g = this.f44400f;
        if (c0583g != null) {
            c0583g.a();
            throw null;
        }
    }

    public synchronized void a(List<C0595j.a> list) {
        if (this.f44404j != null && this.f44408n.a() != b.CAMERA_CLOSED.a()) {
            this.f44403i.a(list);
        }
    }

    public synchronized void a(int i7) {
        if (this.f44395a != null && this.f44404j != null && this.f44408n.a() >= b.CAMERA_OPENED.a()) {
            this.f44395a.a(i7);
            this.f44404j.setDisplayOrientation(i7);
        }
    }
}
