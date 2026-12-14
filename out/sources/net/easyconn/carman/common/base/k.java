package net.easyconn.carman.common.base;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.display.VirtualDisplay;
import android.media.Image;
import android.media.ImageReader;
import java.nio.ByteBuffer;
import net.easyconn.carman.utils.DisplayMetricsUtil;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class k implements ImageReader.OnImageAvailableListener {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f54313p = "k";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static k f54314q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bitmap f54316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bitmap f54317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f54318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageReader f54319e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private VirtualDisplay f54320f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f54321g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f54322h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f54323i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f54324j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Bitmap f54325k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f54327m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f54328n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private o0 f54315a = o0.z();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f54326l = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Rect f54329o = new Rect();

    private k() {
    }

    private Bitmap b(int i7, int i8) {
        Bitmap bitmap = this.f54325k;
        if (bitmap != null && bitmap.getWidth() == i7 && this.f54325k.getHeight() == i8) {
            L.v(f54313p, "get bitmap from cache");
        } else {
            this.f54325k = Bitmap.createBitmap(i7, i8, Bitmap.Config.ARGB_8888);
        }
        return this.f54325k;
    }

    public static k f() {
        if (f54314q == null) {
            f54314q = new k();
        }
        return f54314q;
    }

    private void i() {
        if (this.f54316b == null) {
            L.w(f54313p, "mSpliteImage is null");
            return;
        }
        if (this.f54326l == 3) {
            Canvas canvas = new Canvas(this.f54316b);
            Bitmap bitmap = this.f54317c;
            if (bitmap != null && this.f54327m) {
                Rect rect = this.f54329o;
                int i7 = rect.left + 2;
                if (i7 < 0) {
                    L.e(f54313p, "mix image location error");
                } else if (this.f54328n) {
                    canvas.drawBitmap(bitmap, i7, rect.top, (Paint) null);
                } else {
                    canvas.drawBitmap(bitmap, i7, -(bitmap.getHeight() - this.f54324j), (Paint) null);
                }
            }
        }
        this.f54315a.b0(this.f54316b, this.f54318d, false, "mix" + this.f54326l);
    }

    private void j() {
        try {
            ImageReader imageReader = this.f54319e;
            if (imageReader != null) {
                imageReader.close();
                this.f54319e = null;
                L.i(f54313p, "releaseImageReader");
            }
        } catch (Throwable th) {
            L.e(f54313p, th);
        }
    }

    private void k() {
        VirtualDisplay virtualDisplay = this.f54320f;
        if (virtualDisplay != null) {
            virtualDisplay.release();
            this.f54320f = null;
            L.i(f54313p, "releaseVirtualDisplay");
            this.f54327m = false;
        }
    }

    public boolean g() {
        return this.f54327m;
    }

    public boolean h(int i7, int i8) {
        return this.f54329o.contains(i7, i8);
    }

    public void l(int i7, int i8) {
        this.f54323i = i7;
        this.f54324j = i8;
    }

    public synchronized void m(int i7) {
        String str = f54313p;
        L.d(str, "setDisplayWidth w=" + i7);
        this.f54321g = i7;
        Point phoneDisplaySize = DisplayMetricsUtil.getPhoneDisplaySize(x.a());
        this.f54322h = (this.f54321g * phoneDisplaySize.x) / phoneDisplaySize.y;
        L.i(str, "phone:(" + phoneDisplaySize.y + "," + phoneDisplaySize.x + ");mix mirror:(" + this.f54321g + "," + this.f54322h + ")");
        Rect rect = this.f54329o;
        int i8 = this.f54323i;
        rect.left = i8 - this.f54321g;
        rect.top = 0;
        rect.bottom = this.f54322h;
        rect.right = i8;
    }

    public void n(Bitmap bitmap) {
        this.f54317c = bitmap;
        i();
    }

    public void o(Bitmap bitmap, int i7) {
        this.f54316b = bitmap;
        this.f54318d = i7;
        i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v5 */
    @Override // android.media.ImageReader.OnImageAvailableListener
    public synchronized void onImageAvailable(ImageReader imageReader) {
        Exception e7;
        Image imageAcquireLatestImage;
        if (imageReader != this.f54319e) {
            L.i(f54313p, "ImageListener::onImageAvailable " + imageReader + " != " + this.f54319e);
            return;
        }
        try {
            if (imageReader == 0) {
                L.e(f54313p, "image reader is null!");
                return;
            }
            try {
                imageAcquireLatestImage = imageReader.acquireLatestImage();
                try {
                    if (imageAcquireLatestImage == null) {
                        L.i(f54313p, "image == null!");
                        if (imageAcquireLatestImage != null) {
                            imageAcquireLatestImage.close();
                        }
                        return;
                    }
                    int width = imageAcquireLatestImage.getWidth();
                    int height = imageAcquireLatestImage.getHeight();
                    Image.Plane[] planes = imageAcquireLatestImage.getPlanes();
                    ByteBuffer buffer = planes[0].getBuffer();
                    int pixelStride = planes[0].getPixelStride();
                    Bitmap bitmapB = b(width + ((planes[0].getRowStride() - (pixelStride * width)) / pixelStride), height);
                    if (bitmapB != null) {
                        bitmapB.copyPixelsFromBuffer(buffer);
                        n(bitmapB);
                    } else {
                        L.w(f54313p, "bitmap is null");
                    }
                    imageAcquireLatestImage.close();
                } catch (Exception e8) {
                    e7 = e8;
                    e7.printStackTrace();
                    if (imageAcquireLatestImage != null) {
                    }
                }
            } catch (Throwable th) {
                try {
                    L.e(f54313p, th);
                } catch (Exception e9) {
                    e7 = e9;
                    imageAcquireLatestImage = null;
                    e7.printStackTrace();
                    if (imageAcquireLatestImage != null) {
                        imageAcquireLatestImage.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    imageReader = 0;
                    if (imageReader != 0) {
                        imageReader.close();
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public synchronized void release() {
        this.f54326l = 0;
        j();
        k();
        L.i(f54313p, "release");
    }
}
