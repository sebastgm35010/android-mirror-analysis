package net.easyconn.carman.common;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.common.base.o0;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.utils.FrameRecordUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.Protocol;

/* JADX INFO: loaded from: classes7.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static HashMap f55017a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Paint f55018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Bitmap f55019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final SimpleDateFormat f55020d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static long f55021e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final AtomicInteger f55022f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final AtomicInteger f55023g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final AtomicInteger f55024h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final AtomicInteger f55025i;

    static {
        Paint paint = new Paint();
        f55018b = paint;
        paint.setColor(Color.parseColor("#ff00ffff"));
        f55018b.setStrokeWidth(30.0f);
        f55020d = new SimpleDateFormat("mm:ss", Locale.ENGLISH);
        f55021e = 0L;
        f55022f = new AtomicInteger(0);
        f55023g = new AtomicInteger(0);
        f55024h = new AtomicInteger(0);
        f55025i = new AtomicInteger(0);
    }

    public static Bitmap a(int i7, int i8, int i9, int i10, ByteBuffer byteBuffer) {
        Bitmap bitmapG = g(x.a().getResources().getDisplayMetrics(), i7 + (i9 / i10), i8);
        bitmapG.eraseColor(Color.parseColor("#ffffff00"));
        bitmapG.copyPixelsFromBuffer(byteBuffer.duplicate());
        o(bitmapG);
        return b(bitmapG);
    }

    public static Bitmap b(Bitmap bitmap) {
        Protocol.ViewArea viewArea;
        int originY;
        Protocol.ViewAreaConfig viewAreaConfigD = o0.z().D();
        if (viewAreaConfigD != null) {
            Protocol.ViewArea safeArea = viewAreaConfigD.getSafeArea();
            float width = (bitmap.getWidth() * 1.0f) / bitmap.getHeight();
            List<Protocol.ViewArea> viewAreas = viewAreaConfigD.getViewAreas();
            if (viewAreas != null && viewAreas.size() > 0 && (viewArea = viewAreas.get(0)) != null) {
                int originX = viewArea.getOriginX();
                int originY2 = viewArea.getOriginY();
                int width2 = viewArea.getWidth();
                int height = viewArea.getHeight();
                float f7 = height * width;
                float f8 = width2;
                if (f7 > f8) {
                    height = (int) (f8 / width);
                    originY2 = (int) (((double) originY2) + ((((double) viewArea.getHeight()) * 1.0d) - ((double) height)));
                } else {
                    width2 = (int) f7;
                    originX = (int) (originX + (((viewArea.getWidth() * 1.0f) - width2) / 2.0f));
                }
                if (safeArea != null) {
                    width2 = safeArea.getWidth();
                    height = safeArea.getHeight();
                    float f9 = height * width;
                    float f10 = width2;
                    if (f9 > f10) {
                        height = (int) (f10 / width);
                        originX += safeArea.getOriginX();
                        originY = (int) (safeArea.getOriginY() + (((safeArea.getHeight() * 1.0f) - height) / 2.0f));
                    } else {
                        width2 = (int) f9;
                        originX += (int) (safeArea.getOriginX() + (((safeArea.getWidth() * 1.0f) - width2) / 2.0f));
                        originY = safeArea.getOriginY();
                    }
                    originY2 += originY;
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
                new Canvas(bitmapCreateBitmap).drawBitmap(Bitmap.createScaledBitmap(bitmap, width2, height, false), originX, originY2, (Paint) null);
                L.d("MediaBitmapCache", "width = " + width2 + ",height = " + height + ", left = " + originX + ", top = " + originY2);
                return bitmapCreateBitmap;
            }
        }
        return bitmap;
    }

    public static Bitmap c(Bitmap bitmap, float f7, int i7) {
        Protocol.ViewArea viewArea;
        Protocol.ViewAreaConfig viewAreaConfigD = o0.z().D();
        if (viewAreaConfigD != null) {
            Protocol.ViewArea safeArea = viewAreaConfigD.getSafeArea();
            List<Protocol.ViewArea> viewAreas = viewAreaConfigD.getViewAreas();
            if (viewAreas != null && viewAreas.size() > 0 && (viewArea = viewAreas.get(0)) != null) {
                int originX = viewArea.getOriginX();
                int originY = viewArea.getOriginY();
                int width = viewArea.getWidth() & (-16);
                int height = viewArea.getHeight() & (-16);
                float f8 = height * f7;
                float f9 = width;
                if (f8 > f9) {
                    int i8 = (int) (f9 / f7);
                    originY += height - i8;
                    height = i8;
                } else {
                    int i9 = (int) f8;
                    originX += (width - i9) / 2;
                    width = i9;
                }
                if (safeArea != null) {
                    int width2 = safeArea.getWidth();
                    if (width2 < width) {
                        width = width2;
                    }
                    int height2 = safeArea.getHeight();
                    if (height2 < height) {
                        height = height2;
                    }
                    float f10 = height;
                    float f11 = f7 * f10;
                    float f12 = width;
                    if (f11 > f12) {
                        width = (int) f11;
                        originX += (bitmap.getWidth() - width) / 2;
                        originY += (int) (safeArea.getOriginY() + (((1.0f * f10) - f10) / 2.0f));
                    } else {
                        int i10 = (int) f11;
                        originX += (int) (safeArea.getOriginX() + (((f12 * 1.0f) - i10) / 2.0f));
                        originY += safeArea.getOriginY();
                        width = i10;
                    }
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
                new Canvas(bitmapCreateBitmap).drawBitmap(Bitmap.createScaledBitmap(bitmap, width, height, false), originX, originY, (Paint) null);
                L.d("MediaBitmapCache", "width = " + width + ",height = " + height + ", left = " + originX + ", top = " + originY);
                return bitmapCreateBitmap;
            }
        }
        return bitmap;
    }

    public static Bitmap d(int i7, int i8, int i9, int i10, ByteBuffer byteBuffer) {
        Bitmap bitmapG = g(x.a().getResources().getDisplayMetrics(), i7 + (i9 / i10), i8);
        bitmapG.copyPixelsFromBuffer(byteBuffer.duplicate());
        Canvas canvas = new Canvas(bitmapG);
        canvas.getWidth();
        Paint paint = new Paint(1);
        paint.setTextAlign(Paint.Align.LEFT);
        paint.setTextSize(40.0f);
        int height = canvas.getHeight() / 2;
        canvas.save();
        canvas.translate(0.0f, BuildConfigBridge.getImpl().isSdk() ? height : 36.0f);
        String str = String.format("%s", h());
        paint.setColor(-2143009724);
        float fMeasureText = paint.measureText(str);
        float f7 = -paint.ascent();
        float f8 = f7 + 20.0f;
        canvas.drawRect(0.0f, 0.0f, fMeasureText + 10.0f, f8, paint);
        paint.setColor(-1);
        canvas.drawText(str, 10.0f, f7, paint);
        String str2 = String.format("%s", i());
        paint.setColor(-2143009724);
        float fMeasureText2 = paint.measureText(str2);
        float f9 = -paint.ascent();
        canvas.drawRect(0.0f, f8, fMeasureText2 + 10.0f, 20.0f + f9 + f8, paint);
        paint.setColor(-1);
        canvas.drawText(str2, 10.0f, f9 + f8, paint);
        canvas.restore();
        return bitmapG;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.InputStream] */
    public static Bitmap e(int i7, int i8, int i9, int i10, ByteBuffer byteBuffer) throws Throwable {
        InputStream inputStreamOpen;
        double d7;
        double d8;
        DisplayMetrics displayMetrics = x.a().getResources().getDisplayMetrics();
        Bitmap bitmap = f55019c;
        ?? r6 = 0;
        try {
            if (bitmap == null) {
                try {
                    inputStreamOpen = x.a().getResources().getAssets().open("carbit_print.png");
                    try {
                        new BitmapFactory.Options().inPreferredConfig = Bitmap.Config.ARGB_8888;
                        f55019c = BitmapFactory.decodeStream(inputStreamOpen);
                        if (inputStreamOpen != null) {
                            try {
                                inputStreamOpen.close();
                            } catch (IOException unused) {
                            }
                        }
                    } catch (IOException e7) {
                        e = e7;
                        L.e("MediaBitmapCache", e);
                        if (inputStreamOpen != null) {
                            try {
                                inputStreamOpen.close();
                            } catch (IOException unused2) {
                            }
                        }
                        return null;
                    }
                } catch (IOException e8) {
                    e = e8;
                    inputStreamOpen = null;
                } catch (Throwable th) {
                    th = th;
                    if (r6 != 0) {
                        try {
                            r6.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            }
            if (f55019c == null) {
                return null;
            }
            Bitmap bitmapG = g(displayMetrics, (i9 / i10) + i7, i8);
            bitmapG.copyPixelsFromBuffer(byteBuffer.duplicate());
            if (i7 > i8) {
                d7 = i8;
                d8 = 0.75d;
            } else {
                d7 = i7;
                d8 = 0.19999999999999996d;
            }
            int iMin = Math.min(100, (int) ((d7 * d8) / 2.0d));
            int i11 = iMin * 2;
            if (i7 > i11) {
                int width = f55019c.getWidth();
                int height = f55019c.getHeight();
                int i12 = i7 - i11;
                if (width > i12) {
                    height = (int) (((double) height) * ((((double) i7) - (((double) iMin) * 2.0d)) / ((double) f55019c.getWidth())));
                    width = i12;
                }
                int i13 = i8 - i11;
                if (height > i13) {
                    width = (int) (((double) width) * ((((double) i8) - (((double) iMin) * 2.0d)) / ((double) height)));
                    height = i13;
                }
                int i14 = (i8 - height) / 2;
                new Canvas(bitmapG).drawBitmap(f55019c, new Rect(0, 0, f55019c.getWidth(), f55019c.getHeight()), new Rect((i7 - width) / 2, i14, iMin + width, height + i14), new Paint(1));
            }
            return bitmapG;
        } catch (Throwable th2) {
            th = th2;
            r6 = bitmap;
        }
    }

    public static void f() {
        if (!f55017a.isEmpty()) {
            for (Map.Entry entry : f55017a.entrySet()) {
                if (((Long) entry.getValue()).longValue() > 0) {
                    L.e("MediaBitmapCache", "bitmap leak!" + entry.getKey());
                }
            }
            f55017a.clear();
        }
        Bitmap bitmap = f55019c;
        if (bitmap != null) {
            bitmap.recycle();
            f55019c = null;
        }
    }

    public static synchronized Bitmap g(DisplayMetrics displayMetrics, int i7, int i8) {
        Bitmap bitmap;
        Bitmap bitmapCreateBitmap;
        try {
            Iterator it = f55017a.entrySet().iterator();
            while (true) {
                bitmap = null;
                if (!it.hasNext()) {
                    bitmapCreateBitmap = null;
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (((Long) entry.getValue()).longValue() <= 0 && i7 == ((Bitmap) entry.getKey()).getWidth() && i8 == ((Bitmap) entry.getKey()).getHeight()) {
                    bitmapCreateBitmap = (Bitmap) entry.getKey();
                    entry.setValue(Long.valueOf(System.currentTimeMillis()));
                    break;
                }
            }
            if (bitmapCreateBitmap == null) {
                L.d("MediaBitmapCache", "w :" + i7 + " x h:" + i8 + " not match bitmap cache:" + f55017a.size());
                bitmapCreateBitmap = displayMetrics != null ? Bitmap.createBitmap(displayMetrics, i7, i8, Bitmap.Config.ARGB_8888) : Bitmap.createBitmap(i7, i8, Bitmap.Config.ARGB_8888);
                f55017a.put(bitmapCreateBitmap, Long.valueOf(System.currentTimeMillis()));
            } else if (f55017a.size() > 5) {
                long j7 = Long.MAX_VALUE;
                for (Map.Entry entry2 : f55017a.entrySet()) {
                    long jLongValue = ((Long) entry2.getValue()).longValue();
                    if (jLongValue <= 0) {
                        long j8 = jLongValue * (-1);
                        if (j8 < j7) {
                            bitmap = (Bitmap) entry2.getKey();
                            j7 = j8;
                        }
                    }
                }
                if (bitmap != null) {
                    f55017a.remove(bitmap);
                    bitmap.recycle();
                    L.d("MediaBitmapCache", "recycle :" + bitmap + ",useTime:" + j7);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return bitmapCreateBitmap;
    }

    private static String h() {
        return String.format(Locale.getDefault(), "fps:%2d len:%8d", Integer.valueOf(f55025i.get()), Integer.valueOf(f55024h.get()));
    }

    private static String i() {
        return String.format(Locale.getDefault(), "time:%s", n());
    }

    public static int j() {
        return f55025i.get();
    }

    public static Bitmap k(Bitmap bitmap, int i7, int i8, int i9) {
        if (bitmap.getWidth() == i7 && bitmap.getHeight() == i8) {
            return bitmap;
        }
        Bitmap bitmapG = g(null, i7, i8);
        float width = bitmap.getWidth() - i9;
        float height = bitmap.getHeight();
        Canvas canvas = new Canvas(bitmapG);
        float f7 = i7;
        float f8 = f7 / width;
        float f9 = i8;
        float f10 = f9 / height;
        Matrix matrix = new Matrix();
        if (f8 < f10) {
            matrix.postTranslate(0.0f, (f9 - (height * f8)) / 2.0f);
            matrix.preScale(f8, f8);
        } else {
            matrix.postTranslate((f7 - (width * f10)) / 2.0f, 0.0f);
            matrix.preScale(f10, f10);
        }
        Paint paint = new Paint();
        canvas.drawRect(new Rect(0, 0, i7, i8), paint);
        paint.setFilterBitmap(true);
        canvas.drawBitmap(bitmap, matrix, paint);
        return bitmapG;
    }

    public static Bitmap l(int i7, int i8, int i9, int i10, ByteBuffer byteBuffer, int i11) {
        Bitmap bitmapG = g(x.a().getResources().getDisplayMetrics(), i7 + (i9 / i10), i8);
        bitmapG.copyPixelsFromBuffer(byteBuffer.duplicate());
        o(bitmapG);
        return m(bitmapG, i11);
    }

    public static Bitmap m(Bitmap bitmap, int i7) {
        float height = bitmap.getHeight() - i7;
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) ((bitmap.getWidth() * height) / bitmap.getHeight()), (int) height, false);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmapCreateScaledBitmap, (bitmapCreateBitmap.getWidth() - bitmapCreateScaledBitmap.getWidth()) / 2.0f, 0.0f, (Paint) null);
        return bitmapCreateBitmap;
    }

    private static String n() {
        return new SimpleDateFormat("HH:mm:ss.SSS").format(new Date());
    }

    public static synchronized void o(Bitmap bitmap) {
        try {
            if (f55017a.containsKey(bitmap)) {
                Long l6 = (Long) f55017a.get(bitmap);
                if (l6 != null && l6.longValue() > 0) {
                    f55017a.put(bitmap, Long.valueOf(l6.longValue() * (-1)));
                }
            } else {
                L.e("MediaBitmapCache", "not find:" + bitmap);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void p(int i7) {
        AtomicInteger atomicInteger = f55023g;
        int andIncrement = atomicInteger.getAndIncrement();
        AtomicInteger atomicInteger2 = f55022f;
        int iAddAndGet = atomicInteger2.addAndGet(i7);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f55021e >= 1000) {
            f55021e = jCurrentTimeMillis;
            atomicInteger.set(0);
            atomicInteger2.set(0);
            f55025i.set(andIncrement);
            f55024h.set(iAddAndGet);
            if (!f2.b.e().t() || andIncrement <= 0) {
                return;
            }
            FrameRecordUtil.writeFrame(f55020d.format(Long.valueOf(jCurrentTimeMillis)) + "," + andIncrement);
        }
    }

    public static void q() {
    }
}
