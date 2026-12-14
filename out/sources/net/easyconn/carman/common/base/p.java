package net.easyconn.carman.common.base;

import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class p implements i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static p f54589f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageReader f54590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private VirtualDisplay f54591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HandlerThread f54592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler f54593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f54594e = new AtomicBoolean(false);

    private p() {
        L.d("MCUImageAvailableListener", "new instance: " + hashCode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void h() {
        l lVarE = s.i().e();
        if (lVarE == null) {
            L.e("MCUImageAvailableListener", "createVirtualDisplayReal: config is null");
            return;
        }
        int i7 = lVarE.f54334a;
        int i8 = lVarE.f54335b;
        int i9 = lVarE.f54338e;
        ImageReader imageReader = this.f54590a;
        if (imageReader != null) {
            int width = imageReader.getWidth();
            int height = this.f54590a.getHeight();
            if (width != i7 || height != i8) {
                L.d("MCUImageAvailableListener", "createVirtualDisplayReal: release old " + this.f54590a);
                this.f54590a.close();
                this.f54590a = null;
                if (this.f54591b != null) {
                    L.d("MCUImageAvailableListener", "createVirtualDisplayReal: release old " + this.f54591b);
                    this.f54591b.release();
                    this.f54591b = null;
                }
            }
        }
        if (this.f54590a == null) {
            L.d("MCUImageAvailableListener", String.format("createVirtualDisplayReal: createVirtualDisplay width:%s height:%s", Integer.valueOf(i7), Integer.valueOf(i8)));
            ImageReader imageReaderNewInstance = ImageReader.newInstance(i7, i8, 1, 2);
            this.f54590a = imageReaderNewInstance;
            imageReaderNewInstance.setOnImageAvailableListener(this, i());
        }
        if (this.f54591b == null) {
            Surface surface = this.f54590a.getSurface();
            DisplayManager displayManager = (DisplayManager) x.a().getSystemService("display");
            if (displayManager == null) {
                L.e("MCUImageAvailableListener", "displayManager is null");
                return;
            }
            this.f54591b = displayManager.createVirtualDisplay("ext-display-mcu", i7, i8, i9, surface, 2);
        }
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.base.o
            @Override // java.lang.Runnable
            public final void run() {
                this.f54555b.k();
            }
        });
        this.f54594e.set(true);
    }

    private Handler i() {
        if (this.f54593d == null) {
            HandlerThread handlerThread = new HandlerThread("MCUImageReaderHandler", 10);
            this.f54592c = handlerThread;
            handlerThread.start();
            this.f54593d = new Handler(this.f54592c.getLooper());
        }
        return this.f54593d;
    }

    public static synchronized p j() {
        try {
            if (f54589f == null) {
                f54589f = new p();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f54589f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k() {
        try {
            j jVar = o0.z().f54567l;
            if (jVar != null) {
                jVar.D(h1.VIRTUAL_MAP, 0);
            }
        } catch (Exception e7) {
            L.e("MCUImageAvailableListener", e7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() {
        try {
            j jVar = o0.z().f54567l;
            if (jVar != null) {
                jVar.D(h1.STANDARD, 0);
            }
        } catch (Exception e7) {
            L.e("MCUImageAvailableListener", e7);
        }
    }

    @Override // net.easyconn.carman.common.base.i
    public void a(Point point) {
    }

    @Override // net.easyconn.carman.common.base.i
    public int c() {
        return 0;
    }

    @Override // net.easyconn.carman.common.base.i
    public i.a d() {
        return null;
    }

    @Override // net.easyconn.carman.common.base.i
    public void e(Integer num) {
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public void onImageAvailable(ImageReader imageReader) {
        if (imageReader != this.f54590a) {
            L.i("MCUImageAvailableListener", "ImageListener::onImageAvailable reader != mPresentationImageReader");
            return;
        }
        if (imageReader == null) {
            L.e("MCUImageAvailableListener", "image reader is null!");
            return;
        }
        try {
            Image imageAcquireLatestImage = imageReader.acquireLatestImage();
            try {
                if (!this.f54594e.get()) {
                    if (imageAcquireLatestImage != null) {
                        try {
                            imageAcquireLatestImage.close();
                            return;
                        } catch (Throwable th) {
                            L.e("MCUImageAvailableListener", th);
                            return;
                        }
                    }
                    return;
                }
                if (imageAcquireLatestImage != null) {
                    s.i().v(imageAcquireLatestImage);
                    try {
                        imageAcquireLatestImage.close();
                        return;
                    } catch (Throwable th2) {
                        L.e("MCUImageAvailableListener", th2);
                        return;
                    }
                }
                L.i("MCUImageAvailableListener", "image == null!");
                if (imageAcquireLatestImage != null) {
                    try {
                        imageAcquireLatestImage.close();
                    } catch (Throwable th3) {
                        L.e("MCUImageAvailableListener", th3);
                    }
                }
            } catch (Throwable th4) {
                try {
                    L.e("MCUImageAvailableListener", th4);
                    if (imageAcquireLatestImage != null) {
                        try {
                            imageAcquireLatestImage.close();
                            imageAcquireLatestImage = null;
                        } catch (Throwable unused) {
                            L.e("MCUImageAvailableListener", th4);
                        }
                    }
                    if (imageAcquireLatestImage == null) {
                    }
                } catch (Throwable th5) {
                    if (imageAcquireLatestImage != null) {
                        try {
                            imageAcquireLatestImage.close();
                        } catch (Throwable th6) {
                            L.e("MCUImageAvailableListener", th6);
                        }
                    }
                    throw th5;
                }
            }
        } catch (Throwable th7) {
            L.e("MCUImageAvailableListener", th7);
        }
    }

    @Override // net.easyconn.carman.common.base.i
    public void release() {
        L.d("MCUImageAvailableListener", "release: " + hashCode());
        try {
            VirtualDisplay virtualDisplay = this.f54591b;
            if (virtualDisplay != null) {
                L.d("MCUImageAvailableListener", String.format("mPresentationVirtualDisplay(%s) release()", Integer.valueOf(virtualDisplay.getDisplay().getDisplayId())));
                this.f54591b.release();
                this.f54591b = null;
            }
        } catch (Throwable th) {
            L.e("MCUImageAvailableListener", th);
        }
        try {
            if (this.f54590a != null) {
                L.d("MCUImageAvailableListener", this.f54590a + " close()");
                this.f54590a.close();
                this.f54590a = null;
            }
        } catch (Throwable th2) {
            L.e("MCUImageAvailableListener", th2);
        }
        Handler handler = this.f54593d;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f54593d = null;
        }
        HandlerThread handlerThread = this.f54592c;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f54592c = null;
        }
        this.f54594e.set(false);
        net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.base.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f54380b.l();
            }
        });
    }

    @Override // net.easyconn.carman.common.base.i
    public void requestPermission() {
        net.easyconn.carman.j.s(new Runnable() { // from class: net.easyconn.carman.common.base.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f54545b.h();
            }
        });
    }
}
