package net.easyconn.carman.common.base;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.media.Image;
import android.os.SystemClock;
import androidx.work.WorkRequest;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicLong;
import net.easyconn.carman.JAdbd;
import net.easyconn.carman.JNICodec;
import net.easyconn.carman.bridge.VMBridge;
import net.easyconn.carman.utils.ChannelUtil;
import net.easyconn.carman.utils.CodecTypeUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.Protocol;

/* JADX INFO: loaded from: classes7.dex */
public class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f54595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f54596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f54597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private o0 f54598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f54599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f54600f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f54603i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f54604j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f54605k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f54607m;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f54601g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f54602h = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Object f54606l = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final AtomicLong f54608n = new AtomicLong(0);

    p0(o0 o0Var, int i7) {
        this.f54598d = o0Var;
        this.f54607m = i7;
    }

    private void c(Bitmap bitmap, int i7, ByteArrayOutputStream byteArrayOutputStream) {
        int length;
        long jUptimeMillis = SystemClock.uptimeMillis();
        int i8 = 100;
        do {
            byteArrayOutputStream.reset();
            bitmap.compress(Bitmap.CompressFormat.JPEG, i8, byteArrayOutputStream);
            i8 -= 5;
            length = byteArrayOutputStream.toByteArray().length;
        } while (length > i7);
        L.d("ImageCacher", "bitmap compress end len: " + length + ", cost: " + (SystemClock.uptimeMillis() - jUptimeMillis));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    /* JADX WARN: Code duplicated, block: B:16:0x002e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0030  */
    /* JADX WARN: Code duplicated, block: B:18:0x004f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0057  */
    /* JADX WARN: Code duplicated, block: B:24:0x0070 A[Catch: all -> 0x0075, TryCatch #0 {all -> 0x0075, blocks: (B:22:0x005c, B:24:0x0070, B:30:0x007c, B:32:0x009a), top: B:48:0x005c }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0077  */
    /* JADX WARN: Code duplicated, block: B:29:0x007a  */
    /* JADX WARN: Code duplicated, block: B:32:0x009a A[Catch: all -> 0x0075, TRY_LEAVE, TryCatch #0 {all -> 0x0075, blocks: (B:22:0x005c, B:24:0x0070, B:30:0x007c, B:32:0x009a), top: B:48:0x005c }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:48:0x005c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:35:0x00ad, please report this as an issue */
    private void l(Bitmap bitmap, ByteBuffer byteBuffer, int i7, int i8, int i9, int i10, int i11) throws Throwable {
        int i12;
        int iCapacity;
        g gVar;
        Bitmap bitmapCreateBitmap;
        Protocol.ReqConfigCapture reqConfigCaptureA;
        short maxQuality;
        if (byteBuffer != null) {
            i12 = i7;
            if (byteBuffer.capacity() > i12) {
                iCapacity = byteBuffer.capacity();
            }
            gVar = this.f54597c;
            if (gVar != null || gVar.d() < iCapacity) {
                this.f54597c = new g(iCapacity);
            }
            if (bitmap != null) {
                if (byteBuffer != null) {
                    Bitmap bitmapG = net.easyconn.carman.common.h.g(x.a().getResources().getDisplayMetrics(), i8 + (i10 / i11), i9);
                    bitmapG.copyPixelsFromBuffer(byteBuffer.duplicate());
                    bitmapCreateBitmap = bitmapG;
                } else {
                    L.d("ImageCacher", "buffer is null!");
                }
                if (bitmapCreateBitmap != null) {
                    L.d("ImageCacher", "bitmap is null!");
                    return;
                }
                try {
                    this.f54597c.l();
                    this.f54597c.reset();
                    reqConfigCaptureA = o0.z().A();
                    if (reqConfigCaptureA != null) {
                        maxQuality = reqConfigCaptureA.getMaxQuality();
                    } else {
                        maxQuality = 0;
                    }
                    if (maxQuality <= 0) {
                        maxQuality = 25000;
                    }
                    L.d("ImageCacher", "maxQuality: " + ((int) maxQuality) + ", rowPadding: " + i10);
                    if (i10 > 0) {
                        bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, i8, i9, (Matrix) null, false);
                    }
                    try {
                        c(bitmapCreateBitmap, maxQuality, this.f54597c);
                        if (bitmapCreateBitmap != null) {
                            L.v("ImageCacher", "encode jpeg bitmap + " + bitmapCreateBitmap);
                            net.easyconn.carman.common.h.o(bitmapCreateBitmap);
                        } else {
                            L.e("ImageCacher", "encode jpeg bitmap error");
                        }
                        this.f54597c.m();
                    } catch (Throwable th) {
                        th = th;
                        if (bitmapCreateBitmap != null) {
                            L.v("ImageCacher", "encode jpeg bitmap + " + bitmapCreateBitmap);
                            net.easyconn.carman.common.h.o(bitmapCreateBitmap);
                        } else {
                            L.e("ImageCacher", "encode jpeg bitmap error");
                        }
                        this.f54597c.m();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bitmapCreateBitmap = null;
                }
            }
            bitmapCreateBitmap = bitmap;
            if (bitmapCreateBitmap != null) {
                L.d("ImageCacher", "bitmap is null!");
                return;
            }
            this.f54597c.l();
            this.f54597c.reset();
            reqConfigCaptureA = o0.z().A();
            if (reqConfigCaptureA != null) {
                maxQuality = reqConfigCaptureA.getMaxQuality();
            } else {
                maxQuality = 0;
            }
            if (maxQuality <= 0) {
                maxQuality = 25000;
            }
            L.d("ImageCacher", "maxQuality: " + ((int) maxQuality) + ", rowPadding: " + i10);
            if (i10 > 0) {
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, i8, i9, (Matrix) null, false);
            }
            c(bitmapCreateBitmap, maxQuality, this.f54597c);
            if (bitmapCreateBitmap != null) {
                L.v("ImageCacher", "encode jpeg bitmap + " + bitmapCreateBitmap);
                net.easyconn.carman.common.h.o(bitmapCreateBitmap);
            } else {
                L.e("ImageCacher", "encode jpeg bitmap error");
            }
            this.f54597c.m();
        }
        i12 = i7;
        iCapacity = i12;
        gVar = this.f54597c;
        if (gVar != null) {
            this.f54597c = new g(iCapacity);
        } else {
            this.f54597c = new g(iCapacity);
        }
        if (bitmap != null) {
            if (byteBuffer != null) {
                Bitmap bitmapG2 = net.easyconn.carman.common.h.g(x.a().getResources().getDisplayMetrics(), i8 + (i10 / i11), i9);
                bitmapG2.copyPixelsFromBuffer(byteBuffer.duplicate());
                bitmapCreateBitmap = bitmapG2;
            } else {
                L.d("ImageCacher", "buffer is null!");
            }
            if (bitmapCreateBitmap != null) {
                L.d("ImageCacher", "bitmap is null!");
                return;
            }
            this.f54597c.l();
            this.f54597c.reset();
            reqConfigCaptureA = o0.z().A();
            if (reqConfigCaptureA != null) {
                maxQuality = reqConfigCaptureA.getMaxQuality();
            } else {
                maxQuality = 0;
            }
            if (maxQuality <= 0) {
                maxQuality = 25000;
            }
            L.d("ImageCacher", "maxQuality: " + ((int) maxQuality) + ", rowPadding: " + i10);
            if (i10 > 0) {
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, i8, i9, (Matrix) null, false);
            }
            c(bitmapCreateBitmap, maxQuality, this.f54597c);
            if (bitmapCreateBitmap != null) {
                L.v("ImageCacher", "encode jpeg bitmap + " + bitmapCreateBitmap);
                net.easyconn.carman.common.h.o(bitmapCreateBitmap);
            } else {
                L.e("ImageCacher", "encode jpeg bitmap error");
            }
            this.f54597c.m();
        }
        bitmapCreateBitmap = bitmap;
        if (bitmapCreateBitmap != null) {
            L.d("ImageCacher", "bitmap is null!");
            return;
        }
        this.f54597c.l();
        this.f54597c.reset();
        reqConfigCaptureA = o0.z().A();
        if (reqConfigCaptureA != null) {
            maxQuality = reqConfigCaptureA.getMaxQuality();
        } else {
            maxQuality = 0;
        }
        if (maxQuality <= 0) {
            maxQuality = 25000;
        }
        L.d("ImageCacher", "maxQuality: " + ((int) maxQuality) + ", rowPadding: " + i10);
        if (i10 > 0) {
            bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, i8, i9, (Matrix) null, false);
        }
        c(bitmapCreateBitmap, maxQuality, this.f54597c);
        if (bitmapCreateBitmap != null) {
            L.v("ImageCacher", "encode jpeg bitmap + " + bitmapCreateBitmap);
            net.easyconn.carman.common.h.o(bitmapCreateBitmap);
        } else {
            L.e("ImageCacher", "encode jpeg bitmap error");
        }
        this.f54597c.m();
    }

    public synchronized byte[] a() {
        byte[] bArr = this.f54595a;
        if (bArr == null) {
            return null;
        }
        return new byte[bArr.length];
    }

    public synchronized void b() {
        synchronized (this.f54601g) {
            try {
                if (this.f54599e != null) {
                    this.f54599e = null;
                    L.d("ImageCacher", "clear() mImage1YUV");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f54602h) {
            try {
                if (this.f54600f != null) {
                    this.f54600f = null;
                    L.d("ImageCacher", "clear() mCoverImageYUV");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f54596b = null;
        this.f54595a = null;
        synchronized (this.f54606l) {
            this.f54606l.notify();
        }
    }

    void d(net.easyconn.carman.w wVar, j1 j1Var) {
        if (f2.b.e().d0() && ChannelUtil.isYQHQ02Channel()) {
            j1Var.f54304t = 0L;
        } else {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.f54608n.get() > 0) {
                    synchronized (this.f54606l) {
                        this.f54606l.wait(300L);
                    }
                }
                j1Var.f54304t = System.currentTimeMillis() - jCurrentTimeMillis;
            } catch (InterruptedException unused) {
            }
        }
        wVar.b(j1Var);
    }

    public synchronized int e(int i7, boolean z6) {
        int iConvertRGBFormatToYUV;
        try {
            int i8 = this.f54603i;
            int i9 = this.f54604j;
            int i10 = this.f54605k;
            int i11 = ((i8 * i9) * 3) / 2;
            int i12 = i10 * i9 * 4;
            if (z6) {
                byte[] bArr = this.f54596b;
                if (bArr != null && bArr.length == i12) {
                    byte[] bArr2 = this.f54600f;
                    if (bArr2 == null || bArr2.length != i11) {
                        synchronized (this.f54602h) {
                            this.f54600f = new byte[i11];
                        }
                    }
                    synchronized (this.f54602h) {
                        iConvertRGBFormatToYUV = JAdbd.convertRGBFormatToYUV(i8, i9, i10, this.f54596b, 1, this.f54600f, i7);
                    }
                    L.v("ImageCacher", "encode CoverImage");
                }
                return -1;
            }
            byte[] bArr3 = this.f54595a;
            if (bArr3 != null && bArr3.length == i12) {
                synchronized (this.f54601g) {
                    try {
                        byte[] bArr4 = this.f54599e;
                        if (bArr4 == null || bArr4.length != i11) {
                            this.f54599e = new byte[i11];
                            L.d("ImageCacher", "new2 mImage1YUV " + i11);
                        }
                        iConvertRGBFormatToYUV = JAdbd.convertRGBFormatToYUV(i8, i9, i10, this.f54595a, 1, this.f54599e, i7);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return -2;
            if (iConvertRGBFormatToYUV == 0) {
                synchronized (this.f54606l) {
                    this.f54606l.notify();
                }
                L.v("ImageCacher", " convertCurrentImageToYUV ");
            } else {
                b();
                L.e("ImageCacher", " convertFormat " + i7 + " fail:" + iConvertRGBFormatToYUV);
            }
            return iConvertRGBFormatToYUV;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    boolean f(net.easyconn.carman.w wVar, j1 j1Var, long j7) throws Throwable {
        j1 j1Var2 = j1Var;
        if (wVar == null) {
            L.d("ImageCacher", "encode is null");
            return false;
        }
        if (wVar.w()) {
            L.d("ImageCacher", "encode is released");
            return false;
        }
        if (this.f54598d.t() >= 3 && this.f54600f == null) {
            L.d("ImageCacher", "encode  cover image  not ready");
            return false;
        }
        Point pointF = wVar.f();
        if (pointF.x != this.f54603i || pointF.y != this.f54604j) {
            L.d("ImageCacher", "cached image not match current request! " + pointF + "!=(" + this.f54603i + "," + this.f54604j + ")");
            b();
            return false;
        }
        wVar.y("ImageCacher");
        try {
            try {
                if (wVar.w()) {
                    L.d("ImageCacher", "encode is released!!");
                    wVar.G();
                    return false;
                }
                long j8 = (((long) j1Var2.f54285a) * 1000000) / ((long) wVar.j());
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    if (wVar.x()) {
                        int iD = wVar.d(VMBridge.InstallAppInfo.APP_START_PAGE);
                        if (iD >= 0) {
                            Image imageM = wVar.m(iD);
                            if (imageM == null) {
                                L.e("ImageCacher", "image is null!!!");
                                wVar.A(iD, 0, 0, j8, 0);
                            } else if (imageM.getFormat() == 35) {
                                Image.Plane[] planes = imageM.getPlanes();
                                boolean z6 = this.f54598d.t() >= 3;
                                if (planes == null || planes.length != 3) {
                                    L.e("ImageCacher", "image planes length is not 3");
                                    wVar.A(iD, 0, 0, j8, 0);
                                } else {
                                    int width = imageM.getWidth();
                                    int height = imageM.getHeight();
                                    Rect cropRect = imageM.getCropRect();
                                    Image.Plane plane = planes[0];
                                    Image.Plane plane2 = planes[1];
                                    Image.Plane plane3 = planes[2];
                                    int pixelStride = plane2.getPixelStride();
                                    int i7 = pixelStride == 2 ? 4 : 3;
                                    if (2135033992 == wVar.h()) {
                                        wVar.D(i7);
                                        L.e("ImageCacher", "reset color index " + i7 + ",byteStride " + pixelStride);
                                        int iE = e(i7, z6);
                                        if (iE != 0) {
                                            L.e("ImageCacher", "convertCurrentImageToYUV " + iE);
                                            wVar.A(iD, 0, 0, j8, 0);
                                            wVar.G();
                                            return false;
                                        }
                                    }
                                    ByteBuffer buffer = plane.getBuffer();
                                    ByteBuffer buffer2 = plane2.getBuffer();
                                    ByteBuffer buffer3 = plane3.getBuffer();
                                    byte[] bArr = z6 ? this.f54600f : this.f54599e;
                                    if (bArr != null) {
                                        synchronized ((z6 ? this.f54602h : this.f54601g)) {
                                            try {
                                                byte b7 = bArr[0];
                                                bArr[0] = (byte) (b7 % 2 == 0 ? b7 + 1 : b7 - 1);
                                                int i8 = this.f54603i * this.f54604j;
                                                int i9 = i8 / 4;
                                                int i10 = i8 + i9;
                                                if (plane2.getPixelStride() == 2) {
                                                    int rowStride = plane.getRowStride() - width;
                                                    if (rowStride > 0) {
                                                        int i11 = width * height;
                                                        L.v("ImageCacher", String.format("width:%s, height:%s, cropRect:%s, Y:(pixelStride:%s, rowStride:%s, remaining:%s), UV:(pixelStride:%s, rowStride:%s, remaining:%s)", Integer.valueOf(width), Integer.valueOf(height), cropRect, Integer.valueOf(plane.getPixelStride()), Integer.valueOf(plane.getRowStride()), Integer.valueOf(buffer.remaining()), Integer.valueOf(plane2.getPixelStride()), Integer.valueOf(plane2.getRowStride()), Integer.valueOf(buffer2.remaining())));
                                                        int i12 = 0;
                                                        for (int i13 = 0; i13 < height; i13++) {
                                                            buffer.put(bArr, i12, width);
                                                            if (i13 < height - 1) {
                                                                buffer.position(buffer.position() + rowStride);
                                                            }
                                                            i12 += width;
                                                        }
                                                        int rowStride2 = plane2.getRowStride() - width;
                                                        int i14 = i11 + 1;
                                                        int i15 = height / 2;
                                                        for (int i16 = 0; i16 < i15; i16++) {
                                                            if (i16 == i15 - 1) {
                                                                int i17 = width - 1;
                                                                buffer2.put(bArr, i11, i17);
                                                                buffer3.put(bArr, i14, i17);
                                                            } else {
                                                                buffer2.put(bArr, i11, width);
                                                                buffer3.put(bArr, i14, width);
                                                                buffer2.position(buffer2.position() + rowStride2);
                                                                buffer3.position(buffer3.position() + rowStride2);
                                                            }
                                                            i11 += width;
                                                            i14 += width;
                                                        }
                                                    } else {
                                                        buffer.put(bArr, 0, this.f54603i * this.f54604j);
                                                        buffer2.put(bArr, i8, (i9 * 2) - 1);
                                                        buffer3.position(buffer3.limit() - 1);
                                                        buffer3.put(bArr[(i10 + i9) - 1]);
                                                    }
                                                } else {
                                                    buffer.put(bArr, 0, this.f54603i * this.f54604j);
                                                    buffer2.put(bArr, i8, i9);
                                                    buffer3.put(bArr, i10, i9);
                                                }
                                            } catch (Throwable th) {
                                                throw th;
                                            }
                                        }
                                        wVar.A(iD, 0, bArr.length, j8, 0);
                                        j1Var2 = j1Var;
                                        j1Var2.f54302r = iD;
                                        j1Var2.f54303s = System.currentTimeMillis() - jCurrentTimeMillis;
                                    } else {
                                        L.e("ImageCacher", "wait image!");
                                        wVar.A(iD, 0, 0, j8, 0);
                                    }
                                }
                            } else {
                                L.e("ImageCacher", "image format is not YUV_420_888");
                                wVar.A(iD, 0, 0, j8, 0);
                            }
                        } else {
                            L.e("ImageCacher", "dequeueInputBuffer:" + iD);
                        }
                    } else {
                        if ((this.f54598d.t() >= 3 ? this.f54600f : this.f54599e) == null) {
                            L.d("ImageCacher", "wait image!");
                            wVar.G();
                            return false;
                        }
                        int iD2 = wVar.d(VMBridge.InstallAppInfo.APP_START_PAGE);
                        if (iD2 >= 0) {
                            ByteBuffer byteBufferL = wVar.l(iD2);
                            if (byteBufferL != null) {
                                boolean z7 = this.f54598d.t() >= 3;
                                byte[] bArr2 = z7 ? this.f54600f : this.f54599e;
                                synchronized ((z7 ? this.f54602h : this.f54601g)) {
                                    try {
                                        if (bArr2 != null) {
                                            byte b8 = bArr2[0];
                                            bArr2[0] = (byte) (b8 % 2 == 0 ? b8 + 1 : b8 - 1);
                                            byteBufferL.put(bArr2, 0, bArr2.length);
                                            wVar.A(iD2, 0, bArr2.length, j8, 0);
                                            j1Var2.f54302r = iD2;
                                            j1Var2.f54303s = System.currentTimeMillis() - jCurrentTimeMillis;
                                        } else {
                                            L.e("ImageCacher", "buffer null, isCoverImage " + z7);
                                            wVar.A(iD2, 0, 0, j8, 0);
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                            } else {
                                L.e("ImageCacher", "inputBuffer is null!");
                                wVar.A(iD2, 0, 0, j8, 0);
                            }
                        } else {
                            L.e("ImageCacher", "dequeueInputBuffer:" + iD2);
                        }
                    }
                    j1Var2.f54295k = System.currentTimeMillis() - j7;
                    d(wVar, j1Var);
                    wVar.G();
                    return true;
                } catch (IllegalStateException e7) {
                    e = e7;
                    L.e("ImageCacher", e);
                    if (JNICodec.e()) {
                        this.f54598d.E0(true);
                        CodecTypeUtil.setHardCoded(x.a(), false);
                    }
                    g0 g0VarS = o0.z().s(this.f54607m);
                    if (g0VarS != null) {
                        g0VarS.o(o0.z().B(this.f54607m));
                    }
                    L.e("ImageCacher", "MediaCodec.CodecException switch to soft encoder! " + g0VarS);
                    wVar.G();
                    return false;
                } catch (Throwable th3) {
                    th = th3;
                    wVar.G();
                    throw th;
                }
            } catch (IllegalStateException e8) {
                e = e8;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public int g(byte[] bArr, int i7, j1 j1Var) {
        int iA = 0;
        try {
            if (this.f54598d.t() >= 3) {
                synchronized (this.f54602h) {
                    try {
                        byte[] bArr2 = this.f54600f;
                        if (bArr2 != null) {
                            byte b7 = bArr2[0];
                            bArr2[0] = (byte) (b7 % 2 == 0 ? b7 + 1 : b7 - 1);
                            iA = JNICodec.a(bArr2, bArr2.length, bArr, i7);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else {
                synchronized (this.f54601g) {
                    try {
                        byte[] bArr3 = this.f54599e;
                        if (bArr3 != null) {
                            byte b8 = bArr3[0];
                            bArr3[0] = (byte) (b8 % 2 == 0 ? b8 + 1 : b8 - 1);
                            iA = JNICodec.a(bArr3, bArr3.length, bArr, i7);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } catch (IllegalStateException unused) {
        }
        d(net.easyconn.carman.w.n(i7), j1Var);
        return iA;
    }

    public synchronized g h() {
        return this.f54597c;
    }

    void i() {
        this.f54608n.set(System.currentTimeMillis() + WorkRequest.MIN_BACKOFF_MILLIS);
        L.d("ImageCacher", "onFirstFrame()");
    }

    void j() {
        this.f54608n.set(System.currentTimeMillis() + 3000);
    }

    void k() {
        this.f54608n.set(System.currentTimeMillis() + 3000);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x016c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x012e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x012b A[Catch: all -> 0x001a, TRY_ENTER, TryCatch #3 {, blocks: (B:5:0x0011, B:10:0x001d, B:12:0x0031, B:14:0x0038, B:17:0x004b, B:19:0x004f, B:22:0x007e, B:24:0x0082, B:26:0x0086, B:29:0x008d, B:28:0x0089, B:32:0x0092, B:37:0x00a6, B:41:0x00b3, B:43:0x00ba, B:44:0x00bc, B:55:0x00e1, B:74:0x012b, B:75:0x012d, B:78:0x0134, B:82:0x015d, B:94:0x016f, B:85:0x0162, B:86:0x0164, B:90:0x0169, B:91:0x016b, B:99:0x019c, B:102:0x019f, B:58:0x00ea, B:59:0x00eb, B:60:0x00ed, B:104:0x01a1, B:34:0x009c, B:36:0x00a3, B:105:0x01a2, B:21:0x0052, B:45:0x00bd, B:47:0x00c1, B:53:0x00cb, B:54:0x00e0, B:52:0x00c7, B:61:0x00ee, B:63:0x00f2, B:71:0x0113, B:72:0x0128, B:68:0x00f9, B:70:0x00ff, B:92:0x016c, B:93:0x016e, B:76:0x012e, B:77:0x0133, B:88:0x0166, B:89:0x0168), top: B:116:0x000f, inners: #0, #1, #2, #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x015e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0162 A[Catch: all -> 0x001a, TryCatch #3 {, blocks: (B:5:0x0011, B:10:0x001d, B:12:0x0031, B:14:0x0038, B:17:0x004b, B:19:0x004f, B:22:0x007e, B:24:0x0082, B:26:0x0086, B:29:0x008d, B:28:0x0089, B:32:0x0092, B:37:0x00a6, B:41:0x00b3, B:43:0x00ba, B:44:0x00bc, B:55:0x00e1, B:74:0x012b, B:75:0x012d, B:78:0x0134, B:82:0x015d, B:94:0x016f, B:85:0x0162, B:86:0x0164, B:90:0x0169, B:91:0x016b, B:99:0x019c, B:102:0x019f, B:58:0x00ea, B:59:0x00eb, B:60:0x00ed, B:104:0x01a1, B:34:0x009c, B:36:0x00a3, B:105:0x01a2, B:21:0x0052, B:45:0x00bd, B:47:0x00c1, B:53:0x00cb, B:54:0x00e0, B:52:0x00c7, B:61:0x00ee, B:63:0x00f2, B:71:0x0113, B:72:0x0128, B:68:0x00f9, B:70:0x00ff, B:92:0x016c, B:93:0x016e, B:76:0x012e, B:77:0x0133, B:88:0x0166, B:89:0x0168), top: B:116:0x000f, inners: #0, #1, #2, #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0165  */
    public synchronized void m(Bitmap bitmap, ByteBuffer byteBuffer, int i7, int i8, int i9, int i10, int i11, boolean z6, int i12, String str) {
        int iConvertRGBFormatToYUV;
        if (i10 == 0) {
            L.e("ImageCacher", "pixelStride is zero!");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i13 = (i9 / i10) + i7;
        int i14 = i13 * i8 * 4;
        Protocol.ReqConfigCapture reqConfigCaptureB = this.f54598d.B(i12);
        if (reqConfigCaptureB != null && reqConfigCaptureB.getWantEncoder() == 1) {
            l(bitmap, byteBuffer, i14, i7, i8, i9, i10);
            return;
        }
        byte[] bArr = this.f54595a;
        if (bArr == null || bArr.length != i14) {
            this.f54595a = new byte[i14];
            this.f54603i = i7;
            this.f54604j = i8;
            this.f54605k = i13;
            L.d("ImageCacher", "set size:" + this.f54603i + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f54604j);
        }
        byte[] bArr2 = this.f54595a;
        if (z6) {
            byte[] bArr3 = this.f54596b;
            if (bArr3 == null || bArr3.length != i14) {
                this.f54596b = new byte[i14];
            }
            bArr2 = this.f54596b;
        }
        byte[] bArr4 = bArr2;
        if (bitmap != null) {
            bitmap.copyPixelsToBuffer(ByteBuffer.wrap(bArr4));
        } else {
            if (byteBuffer == null || byteBuffer.remaining() != bArr4.length) {
                L.e("ImageCacher", "????? " + byteBuffer + "  " + bArr4.length);
                return;
            }
            byteBuffer.get(bArr4);
        }
        int i15 = this.f54598d.U() ? 3 : i11;
        int i16 = ((i7 * i8) * 3) / 2;
        if (z6) {
            synchronized (this.f54602h) {
                try {
                    byte[] bArr5 = this.f54600f;
                    if (bArr5 == null || bArr5.length != i16) {
                        this.f54600f = new byte[i16];
                    }
                    iConvertRGBFormatToYUV = JAdbd.convertRGBFormatToYUV(i7, i8, i7 + (i9 / i10), bArr4, 1, this.f54600f, i15);
                } catch (Throwable th) {
                    throw th;
                }
            }
            L.v("ImageCacher", "encode CoverImage");
            if (iConvertRGBFormatToYUV == 0) {
                synchronized (this.f54606l) {
                    this.f54606l.notify();
                }
                L.v("ImageCacher", str + " encode :" + i12 + ",cost " + (System.currentTimeMillis() - jCurrentTimeMillis));
                return;
            }
            if (i15 != 4 || i15 == 3) {
                synchronized (this.f54602h) {
                    this.f54600f = null;
                }
                synchronized (this.f54601g) {
                    this.f54599e = null;
                }
            }
            L.e("ImageCacher", str + " encode :" + i12 + " convertFormat " + i15 + " fail:" + iConvertRGBFormatToYUV);
            return;
        }
        synchronized (this.f54601g) {
            try {
                byte[] bArr6 = this.f54599e;
                if (bArr6 == null || bArr6.length != i16) {
                    this.f54599e = new byte[i16];
                    L.d("ImageCacher", "new mImage1YUV " + i16);
                }
                iConvertRGBFormatToYUV = JAdbd.convertRGBFormatToYUV(i7, i8, i7 + (i9 / i10), bArr4, 1, this.f54599e, i15);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (iConvertRGBFormatToYUV == 0) {
            synchronized (this.f54606l) {
                this.f54606l.notify();
                L.v("ImageCacher", str + " encode :" + i12 + ",cost " + (System.currentTimeMillis() - jCurrentTimeMillis));
                return;
            }
        }
        if (i15 != 4) {
            synchronized (this.f54602h) {
                this.f54600f = null;
                synchronized (this.f54601g) {
                    this.f54599e = null;
                    L.e("ImageCacher", str + " encode :" + i12 + " convertFormat " + i15 + " fail:" + iConvertRGBFormatToYUV);
                }
            }
        } else {
            synchronized (this.f54602h) {
                this.f54600f = null;
                synchronized (this.f54601g) {
                    this.f54599e = null;
                    L.e("ImageCacher", str + " encode :" + i12 + " convertFormat " + i15 + " fail:" + iConvertRGBFormatToYUV);
                }
            }
        }
        return;
        throw th;
    }

    public void n() {
        L.d("ImageCacher", "skipCoverImage");
        synchronized (this.f54606l) {
            this.f54606l.notify();
        }
    }
}
