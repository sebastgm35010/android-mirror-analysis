package net.easyconn.carman.common.base;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.media.Image;
import android.os.Handler;
import android.os.HandlerThread;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.api.directions.v5.models.Incident;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.L;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class s {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static s f54651p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f54652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bitmap f54653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bitmap f54654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private l f54655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f54656e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private i f54658g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private HandlerThread f54659h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Handler f54660i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte[] f54661j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ByteBuffer f54662k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f54663l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte[] f54664m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte[] f54665n;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ReentrantReadWriteLock f54657f = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f54666o = 0;

    private static void c(Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        int width = canvas.getWidth();
        Paint paint = new Paint(1);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTextSize(40.0f);
        String str = String.format(Locale.getDefault(), "Time:%s", new SimpleDateFormat("HH:mm:ss.SSS", Locale.getDefault()).format(new Date()));
        float f7 = width;
        float fMeasureText = (f7 - paint.measureText(str)) / 2.0f;
        int height = canvas.getHeight() / 2;
        canvas.save();
        canvas.translate(0.0f, BuildConfigBridge.getImpl().isSdk() ? height : 36.0f);
        paint.setColor(-12303292);
        canvas.drawRect(fMeasureText, 0.0f, f7 - fMeasureText, -paint.ascent(), paint);
        paint.setColor(-1);
        canvas.drawText(str, f7 / 2.0f, -paint.ascent(), paint);
        canvas.restore();
    }

    private void d(Bitmap bitmap, int i7, ByteArrayOutputStream byteArrayOutputStream) {
        bitmap.compress(Bitmap.CompressFormat.JPEG, i7, byteArrayOutputStream);
        while (byteArrayOutputStream.toByteArray().length > 25000) {
            byteArrayOutputStream.reset();
            i7 -= 5;
            if (i7 <= 0) {
                return;
            }
            bitmap.compress(Bitmap.CompressFormat.JPEG, i7, byteArrayOutputStream);
            L.d("MCUMediaDataCache", "bitmap compress again");
        }
    }

    private byte[] f(int i7, int i8, ByteBuffer byteBuffer, int i9) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Bitmap bitmap = this.f54654c;
        if (bitmap != null) {
            bitmap.compress(Bitmap.CompressFormat.JPEG, i9, byteArrayOutputStream);
        } else {
            Bitmap bitmap2 = this.f54653b;
            if (bitmap2 == null || bitmap2.getWidth() != i7 || this.f54653b.getHeight() != i8) {
                this.f54653b = Bitmap.createBitmap(i7, i8, Bitmap.Config.ARGB_8888);
            }
            this.f54653b.copyPixelsFromBuffer(byteBuffer);
            if (f2.b.e().d0()) {
                c(this.f54653b);
            }
            d(this.f54653b, i9, byteArrayOutputStream);
            this.f54666o = 0;
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static synchronized s i() {
        try {
            if (f54651p == null) {
                f54651p = new s();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f54651p;
    }

    private ByteBuffer j(int i7, int i8) {
        ByteBuffer byteBuffer = this.f54662k;
        if (byteBuffer == null || byteBuffer.capacity() != i7 * i8 * 4) {
            this.f54662k = ByteBuffer.allocate(i7 * i8 * 4);
        }
        return this.f54662k;
    }

    private byte[] k(int i7) {
        byte[] bArr = this.f54661j;
        if (bArr == null || bArr.length != i7 * 4) {
            this.f54661j = new byte[i7 * 4];
        }
        return this.f54661j;
    }

    private void r() {
        Handler handler = this.f54660i;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f54660i = null;
        }
        HandlerThread handlerThread = this.f54659h;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f54659h = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void p(byte[] bArr) {
        ReentrantReadWriteLock.WriteLock writeLock = this.f54657f.writeLock();
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferWrap.putInt(0, byteBufferWrap.getInt() ^ this.f54656e);
            byteBufferWrap.position(0);
            try {
                writeLock.lock();
                this.f54652a = byteBufferWrap.array();
            } finally {
                writeLock.unlock();
            }
        } catch (Exception e7) {
            L.e("MCUMediaDataCache", e7);
        }
    }

    public l e() {
        return this.f54655d;
    }

    public byte[] g() {
        return this.f54665n;
    }

    public byte[] h() {
        ReentrantReadWriteLock.ReadLock lock = this.f54657f.readLock();
        try {
            lock.lock();
            return this.f54652a;
        } finally {
            lock.unlock();
        }
    }

    public byte[] l() {
        return this.f54664m;
    }

    public synchronized void m(boolean z6) {
        try {
            o0.z().D0(z6);
            L.d("MCUMediaDataCache", "initImageReader() trueMirror:" + z6 + ", mImageListener:" + this.f54658g);
            s();
            if (z6) {
                this.f54658g = c0.p(0);
            } else {
                this.f54658g = p.j();
            }
            this.f54658g.requestPermission();
            L.e("MCUMediaDataCache", "initVirtualDisplay " + this.f54658g.c());
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean n() {
        l lVar = this.f54655d;
        return lVar != null && lVar.a();
    }

    public void q() {
        if (this.f54652a != null) {
            this.f54652a = null;
        }
        r();
        if (this.f54661j != null) {
            this.f54661j = null;
        }
        if (this.f54653b != null) {
            this.f54653b = null;
            L.d("MCUMediaDataCache", "release reset mCacheBitmap");
        }
    }

    public synchronized void s() {
        try {
            i iVar = this.f54658g;
            if (iVar != null) {
                iVar.release();
                this.f54658g = null;
            }
            this.f54654c = null;
        } catch (Throwable th) {
            L.e("MCUMediaDataCache", th);
        }
    }

    public void t(l lVar) {
        this.f54663l = 1;
        this.f54655d = lVar;
        r();
        this.f54666o = 0;
        HandlerThread handlerThread = new HandlerThread("MCUMediaDataCacheHandler", 10);
        this.f54659h = handlerThread;
        handlerThread.start();
        this.f54660i = new Handler(this.f54659h.getLooper());
    }

    public void u(JSONObject jSONObject) {
        if (jSONObject == null) {
            this.f54665n = null;
            return;
        }
        net.easyconn.carman.p.b bVarZ = net.easyconn.carman.p.z();
        bVarZ.k(jSONObject.optBoolean("status"));
        bVarZ.h(jSONObject.optString(EasyDriveProp.LAT));
        bVarZ.i(jSONObject.optString(EasyDriveProp.LIT));
        bVarZ.f(jSONObject.optString("altitude"));
        bVarZ.j(jSONObject.optString(DirectionsCriteria.ANNOTATION_SPEED));
        bVarZ.g(jSONObject.optString("course"));
        bVarZ.l(jSONObject.optString("time"));
        this.f54665n = bVarZ.a().toByteArray();
    }

    public void v(Image image) {
        if (this.f54655d == null) {
            L.e("MCUMediaDataCache", "setImageData: mDataConfig is null");
            return;
        }
        Image.Plane plane = image.getPlanes()[0];
        ByteBuffer buffer = plane.getBuffer();
        if (buffer == null) {
            return;
        }
        int width = image.getWidth();
        int height = image.getHeight();
        int pixelStride = plane.getPixelStride();
        int rowStride = plane.getRowStride() - (pixelStride * width);
        int i7 = rowStride / pixelStride;
        if (rowStride == 0) {
            final byte[] bArrF = f(width, height, buffer, this.f54655d.f54337d);
            Handler handler = this.f54660i;
            if (handler != null) {
                handler.post(new Runnable() { // from class: net.easyconn.carman.common.base.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54628b.o(bArrF);
                    }
                });
                return;
            }
            return;
        }
        byte[] bArrK = k(width);
        ByteBuffer byteBufferJ = j(width, height);
        byteBufferJ.position(0);
        for (int i8 = 0; i8 < height; i8++) {
            buffer.get(bArrK, 0, bArrK.length);
            buffer.position(buffer.position() + (i7 * 4));
            byteBufferJ.put(bArrK);
        }
        byteBufferJ.position(0);
        final byte[] bArrF2 = f(width, height, byteBufferJ, this.f54655d.f54337d);
        Handler handler2 = this.f54660i;
        if (handler2 != null) {
            handler2.post(new Runnable() { // from class: net.easyconn.carman.common.base.r
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54636b.p(bArrF2);
                }
            });
        }
    }

    public void x(JSONObject jSONObject) {
        if (jSONObject == null) {
            this.f54664m = null;
            return;
        }
        net.easyconn.carman.q.b bVarF = net.easyconn.carman.q.F();
        bVarF.f(jSONObject.optString("adCode"));
        bVarF.g(jSONObject.optString("city"));
        bVarF.h(jSONObject.optString("humidity"));
        bVarF.i(jSONObject.optString("province"));
        bVarF.j(jSONObject.optString("reportTime"));
        bVarF.k(jSONObject.optString("temperature"));
        bVarF.l(jSONObject.optString(Incident.INCIDENT_WEATHER));
        bVarF.m(jSONObject.optString("windDirection"));
        bVarF.n(jSONObject.optString("windPower"));
        this.f54664m = bVarF.a().toByteArray();
    }
}
