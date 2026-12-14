package f4;

import android.app.Presentation;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
public class a implements ImageReader.OnImageAvailableListener {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static a f47511h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private net.easyconn.carman.sdk.a f47512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InterfaceC0209a f47513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f47514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler f47515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageReader f47516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Surface f47517f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Presentation f47518g;

    /* JADX INFO: renamed from: f4.a$a, reason: collision with other inner class name */
    public interface InterfaceC0209a {
        void a(ByteBuffer byteBuffer, int i7, int i8, int i9, int i10);

        void b();

        boolean isNeutral();

        void log(String str, String str2);

        void logE(String str, String str2);
    }

    private a() {
    }

    private Handler f() {
        if (this.f47515d == null) {
            HandlerThread handlerThread = new HandlerThread("screenshot", 10);
            handlerThread.start();
            this.f47515d = new Handler(handlerThread.getLooper());
        }
        return this.f47515d;
    }

    public static a h() {
        if (f47511h == null) {
            synchronized (a.class) {
                try {
                    if (f47511h == null) {
                        f47511h = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f47511h;
    }

    private boolean l() {
        Presentation presentation = this.f47518g;
        return presentation != null && presentation.isShowing();
    }

    private void m(String str) {
        InterfaceC0209a interfaceC0209a = this.f47513b;
        if (interfaceC0209a != null) {
            interfaceC0209a.log("ECSDKService", str);
        }
    }

    private void n(String str) {
        InterfaceC0209a interfaceC0209a = this.f47513b;
        if (interfaceC0209a != null) {
            interfaceC0209a.logE("ECSDKService", str);
        }
    }

    public synchronized void b() {
        try {
            Presentation presentation = this.f47518g;
            if (presentation == null || !presentation.isShowing()) {
                m("mPresentation is null or not showing");
            } else {
                m("dismissPresentation");
                this.f47518g.dismiss();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public net.easyconn.carman.sdk.a g() {
        return this.f47512a;
    }

    public Surface i() {
        return this.f47517f;
    }

    public void j(InterfaceC0209a interfaceC0209a) {
        this.f47513b = interfaceC0209a;
    }

    public synchronized void k() {
        InterfaceC0209a interfaceC0209a = this.f47513b;
        if (interfaceC0209a == null || !interfaceC0209a.isNeutral()) {
            if (this.f47512a == null) {
                n("mCarInfo is null");
                return;
            }
            if (this.f47516e != null) {
                m("third app ImageReader is created:" + this.f47516e);
                return;
            }
            m("create third app ImageReader:" + this.f47512a);
            ImageReader imageReaderNewInstance = ImageReader.newInstance(this.f47512a.c(), this.f47512a.b(), 1, 2);
            this.f47516e = imageReaderNewInstance;
            imageReaderNewInstance.setOnImageAvailableListener(this, f());
            this.f47517f = this.f47516e.getSurface();
            InterfaceC0209a interfaceC0209a2 = this.f47513b;
            if (interfaceC0209a2 != null) {
                interfaceC0209a2.b();
            }
        }
    }

    public synchronized void o() {
        try {
            b();
            ImageReader imageReader = this.f47516e;
            if (imageReader != null) {
                imageReader.close();
                this.f47516e = null;
            }
        } catch (Exception e7) {
            n(e7.getMessage());
        }
        this.f47517f = null;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public synchronized void onImageAvailable(ImageReader imageReader) {
        try {
            Image imageAcquireNextImage = imageReader.acquireNextImage();
            try {
                if (!q()) {
                    m("skip current image");
                    if (imageAcquireNextImage != null) {
                        imageAcquireNextImage.close();
                    }
                    return;
                }
                int width = imageAcquireNextImage.getWidth();
                int height = imageAcquireNextImage.getHeight();
                Image.Plane[] planes = imageAcquireNextImage.getPlanes();
                ByteBuffer buffer = planes[0].getBuffer();
                int pixelStride = planes[0].getPixelStride();
                int rowStride = planes[0].getRowStride() - (pixelStride * width);
                InterfaceC0209a interfaceC0209a = this.f47513b;
                if (interfaceC0209a != null) {
                    interfaceC0209a.a(buffer, width, height, rowStride, pixelStride);
                } else {
                    n("listener is null");
                }
                imageAcquireNextImage.close();
            } catch (Throwable th) {
                if (imageAcquireNextImage != null) {
                    try {
                        imageAcquireNextImage.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    public void p(boolean z6) {
        this.f47514c = z6;
    }

    public boolean q() {
        InterfaceC0209a interfaceC0209a = this.f47513b;
        if (interfaceC0209a == null || !interfaceC0209a.isNeutral()) {
            return l();
        }
        return false;
    }

    public void release() {
        o();
        this.f47512a = null;
    }
}
