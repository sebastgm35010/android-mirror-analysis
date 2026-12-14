package net.easyconn.carman.common.base;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.media.Image;
import android.media.ImageReader;
import android.media.projection.MediaProjection;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.Surface;
import androidx.core.view.ViewCompat;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.carmanlib.R;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SPConstant;
import net.easyconn.carman.utils.ScreenBrightnessUtils;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
class s1 implements MediaProjectionKeeper.c, x0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private r1 f54667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a1 f54668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageReader f54669c;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private byte[] f54677k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ByteBuffer f54678l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Bitmap f54679m;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f54670d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f54671e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f54672f = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f54674h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f54675i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ImageReader.OnImageAvailableListener f54676j = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b2 f54673g = b2.a(SpUtil.getInt(x.a(), SPConstant.SP_SPLIT_MIRROR_POSITION, b2.END.f()));

    class a implements ImageReader.OnImageAvailableListener {
        a() {
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        public void onImageAvailable(ImageReader imageReader) {
            if (imageReader != s1.this.f54669c) {
                L.e("SplitMirrorImageManager", "ImageListener::onImageAvailable " + imageReader + " != " + s1.this.f54669c);
                return;
            }
            if (imageReader == null) {
                L.e("SplitMirrorImageManager", "image reader is null!");
                return;
            }
            if (s1.this.v()) {
                x0.i().g();
                x0.i().q();
                x0.i().s();
                try {
                    Image imageAcquireLatestImage = imageReader.acquireLatestImage();
                    try {
                        if (imageAcquireLatestImage == null) {
                            L.e("SplitMirrorImageManager", "image == null!");
                            if (imageAcquireLatestImage != null) {
                                imageAcquireLatestImage.close();
                                return;
                            }
                            return;
                        }
                        int width = imageAcquireLatestImage.getWidth();
                        int height = imageAcquireLatestImage.getHeight();
                        if (s1.this.f54674h) {
                            s1.this.m(width, height);
                            imageAcquireLatestImage.close();
                            return;
                        }
                        if (!s1.this.f54675i && Build.VERSION.SDK_INT >= 35) {
                            imageAcquireLatestImage.close();
                            return;
                        }
                        Image.Plane plane = imageAcquireLatestImage.getPlanes()[0];
                        ByteBuffer buffer = plane.getBuffer();
                        int pixelStride = plane.getPixelStride();
                        int rowStride = plane.getRowStride() - (pixelStride * width);
                        int i7 = rowStride / pixelStride;
                        Bitmap bitmapP = s1.this.p(width, height);
                        if (rowStride == 0) {
                            bitmapP.copyPixelsFromBuffer(buffer);
                        } else {
                            byte[] bArrS = s1.this.s(width);
                            ByteBuffer byteBufferQ = s1.this.q(width, height);
                            byteBufferQ.position(0);
                            for (int i8 = 0; i8 < height; i8++) {
                                buffer.get(bArrS, 0, bArrS.length);
                                buffer.position(buffer.position() + (i7 * 4));
                                byteBufferQ.put(bArrS);
                            }
                            byteBufferQ.position(0);
                            bitmapP.copyPixelsFromBuffer(byteBufferQ);
                        }
                        s1.this.f54668b.g(bitmapP);
                        imageAcquireLatestImage.close();
                    } catch (Throwable th) {
                        if (imageAcquireLatestImage != null) {
                            try {
                                imageAcquireLatestImage.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (Exception e7) {
                    L.e("SplitMirrorImageManager", e7);
                }
            }
        }
    }

    s1(r1 r1Var, a1 a1Var) {
        this.f54667a = r1Var;
        this.f54668b = a1Var;
        MediaProjectionKeeper.e().b(this);
        x0.i().p(this);
    }

    private void D() {
        String string = x.a().getString(R.string.easyconn_mirror_fail_for_single_app);
        if (this.f54672f == 1) {
            Rect rectB = this.f54667a.b();
            l(string, rectB.width(), rectB.height());
        } else {
            Rect rectA = this.f54667a.a();
            l(string, rectA.width(), rectA.height());
        }
    }

    private void l(String str, int i7, int i8) {
        Bitmap bitmapP = p(i7, i8);
        Canvas canvas = new Canvas(bitmapP);
        canvas.drawColor(ViewCompat.MEASURED_STATE_MASK);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextAlign(Paint.Align.LEFT);
        textPaint.setColor(-1);
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(TypedValue.applyDimension(2, 12.0f, this.f54667a.c()));
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        int iApplyDimension = (int) TypedValue.applyDimension(2, 12.0f, this.f54667a.c());
        StaticLayout staticLayout = new StaticLayout(str, textPaint, (i7 - iApplyDimension) - iApplyDimension, alignment, 1.0f, 0.0f, false);
        canvas.translate(iApplyDimension, ((i8 - staticLayout.getHeight()) / 2.0f) - 20.0f);
        staticLayout.draw(canvas);
        L.d("SplitMirrorImageManager", "callbackCapturedContentInvisibleBitmap with = " + i7 + ", height = " + i8);
        this.f54668b.g(bitmapP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(int i7, int i8) {
        Bitmap bitmapP = p(i7, i8);
        Canvas canvas = new Canvas(bitmapP);
        canvas.drawColor(ViewCompat.MEASURED_STATE_MASK);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextAlign(Paint.Align.LEFT);
        textPaint.setColor(-1);
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(TypedValue.applyDimension(2, 12.0f, this.f54667a.c()));
        StaticLayout staticLayout = new StaticLayout(x.a().getString(R.string.locked_tips_1) + "\n" + x.a().getString(R.string.locked_tips_2), textPaint, i7, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        canvas.translate(0.0f, (((float) (i8 - staticLayout.getHeight())) / 2.0f) - 20.0f);
        staticLayout.draw(canvas);
        this.f54668b.g(bitmapP);
    }

    private static String o(int i7) {
        return i7 == 2 ? "LANDSCAPE" : "PORTRAIT";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap p(int i7, int i8) {
        Bitmap bitmap = this.f54679m;
        if (bitmap == null || bitmap.isRecycled() || this.f54679m.getWidth() != i7 || this.f54679m.getHeight() != i8) {
            Bitmap bitmap2 = this.f54679m;
            if (bitmap2 != null) {
                bitmap2.recycle();
                this.f54679m = null;
            }
            this.f54679m = Bitmap.createBitmap(i7, i8, Bitmap.Config.ARGB_8888);
        }
        return this.f54679m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ByteBuffer q(int i7, int i8) {
        ByteBuffer byteBuffer = this.f54678l;
        if (byteBuffer == null || byteBuffer.capacity() != i7 * i8 * 4) {
            ByteBuffer byteBuffer2 = this.f54678l;
            if (byteBuffer2 != null) {
                byteBuffer2.clear();
                this.f54678l = null;
            }
            this.f54678l = ByteBuffer.allocate(i7 * i8 * 4);
        }
        return this.f54678l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] s(int i7) {
        byte[] bArr = this.f54677k;
        if (bArr == null || bArr.length != i7 * 4) {
            this.f54677k = new byte[i7 * 4];
        }
        return this.f54677k;
    }

    private Surface u(int i7, int i8) {
        L.d("SplitMirrorImageManager", "mImageReader = " + this.f54669c + ", width = " + i7 + ", height = " + i8);
        if (this.f54669c == null) {
            this.f54669c = ImageReader.newInstance(i7, i8, 1, 2);
        } else {
            L.d("SplitMirrorImageManager", "mImageReader width = " + this.f54669c.getWidth() + ", height = " + this.f54669c.getHeight());
        }
        this.f54669c.setOnImageAvailableListener(this.f54676j, new Handler(Looper.getMainLooper()));
        return this.f54669c.getSurface();
    }

    public void A(MediaProjection mediaProjection) {
        L.d("SplitMirrorImageManager", "setMediaProjection() mediaProjection:" + mediaProjection);
        if (mediaProjection == null) {
            E(false, true);
        }
    }

    void B(int i7) {
        L.d("SplitMirrorImageManager", "setOrientation() orientation:" + o(i7) + ", isStopMirror:" + this.f54670d);
        if (this.f54672f != i7) {
            this.f54672f = i7;
            if (this.f54670d) {
                return;
            } else {
                z(false);
            }
        }
        if (!x0.i().j() && Build.VERSION.SDK_INT >= 35) {
            D();
        } else if (x0.i().k()) {
            a();
        }
    }

    void C(b2 b2Var) {
        this.f54673g = b2Var;
        SpUtil.put(x.a(), SPConstant.SP_SPLIT_MIRROR_POSITION, Integer.valueOf(b2Var.f()));
    }

    void E(boolean z6, boolean z7) {
        L.ps("SplitMirrorImageManager", "stopMirror() useAnim:" + z6 + ", releaseVirtualDisplay:" + z7);
        ImageReader imageReader = this.f54669c;
        if (imageReader != null) {
            imageReader.close();
            this.f54669c = null;
        }
        this.f54671e.set(false);
        if (this.f54670d) {
            return;
        }
        this.f54670d = true;
        this.f54668b.j(this.f54672f == 1, this.f54673g, z6);
    }

    void F() {
        L.d("SplitMirrorImageManager", "whenScreenOff()");
        this.f54674h = true;
        if (this.f54672f == 1) {
            Rect rectB = this.f54667a.b();
            m(rectB.width(), rectB.height());
        } else {
            Rect rectA = this.f54667a.a();
            m(rectA.width(), rectA.height());
        }
    }

    void G() {
        L.d("SplitMirrorImageManager", "whenScreenUserPresent()");
        this.f54674h = false;
        if (!x0.i().j() && Build.VERSION.SDK_INT >= 35) {
            D();
        } else if (x0.i().k()) {
            x0.i().g();
        }
    }

    @Override // net.easyconn.carman.common.base.x0.c
    public void a() {
        L.d("SplitMirrorImageManager", "onImageLoss isScreenOffOrLocked = " + ScreenBrightnessUtils.isScreenOffOrLocked() + ", isCapturedContentVisible = " + x0.i().j());
    }

    @Override // net.easyconn.carman.common.base.MediaProjectionKeeper.c
    public void b() {
        L.d("SplitMirrorImageManager", "onCapturedStop");
    }

    @Override // net.easyconn.carman.common.base.MediaProjectionKeeper.c
    public void f(boolean z6) {
        L.d("SplitMirrorImageManager", "onCapturedContentVisibilityChanged isVisible:" + z6);
        x0.i().r(z6, "SplitMirrorImageManager");
        this.f54675i = z6;
        if (z6) {
            return;
        }
        D();
    }

    boolean n() {
        return MediaProjectionKeeper.e().f() != null;
    }

    int r() {
        return this.f54672f;
    }

    b2 t() {
        return this.f54673g;
    }

    boolean v() {
        return this.f54671e.get();
    }

    public void w(r1 r1Var) {
        this.f54667a = r1Var;
    }

    void x() {
        L.d("SplitMirrorImageManager", "release()");
        E(false, true);
        MediaProjectionKeeper.e().n(this);
        x0.i().t(this);
    }

    void y() {
        this.f54677k = null;
        Bitmap bitmap = this.f54679m;
        if (bitmap != null) {
            bitmap.recycle();
            this.f54679m = null;
        }
        ByteBuffer byteBuffer = this.f54678l;
        if (byteBuffer != null) {
            byteBuffer.clear();
            this.f54678l = null;
        }
    }

    void z(boolean z6) {
        ImageReader imageReader = this.f54669c;
        if (imageReader != null) {
            imageReader.setOnImageAvailableListener(null, null);
            this.f54669c.close();
            this.f54669c = null;
        }
        int i7 = this.f54672f;
        if (i7 == 1 || i7 == 2) {
            this.f54670d = false;
            if (i7 == 1) {
                Rect rectB = this.f54667a.b();
                int iWidth = rectB.width();
                int iHeight = rectB.height();
                if (MediaProjectionKeeper.e().c(iWidth, iHeight, this.f54667a.c().densityDpi, u(iWidth, iHeight), 1) == null) {
                    L.e("SplitMirrorImageManager", "mVirtualDisplay == null 1");
                    return;
                } else {
                    this.f54671e.set(true);
                    this.f54668b.m(rectB, true, this.f54673g, z6);
                    return;
                }
            }
            Rect rectA = this.f54667a.a();
            int iWidth2 = rectA.width();
            int iHeight2 = rectA.height();
            if (MediaProjectionKeeper.e().c(iWidth2, iHeight2, this.f54667a.c().densityDpi, u(iWidth2, iHeight2), 1) == null) {
                L.e("SplitMirrorImageManager", "mVirtualDisplay == null 2");
            } else {
                this.f54671e.set(true);
                this.f54668b.m(rectA, false, this.f54673g, z6);
            }
        }
    }
}
