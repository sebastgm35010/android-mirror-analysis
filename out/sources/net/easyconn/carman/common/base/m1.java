package net.easyconn.carman.common.base;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.sdk.IDataCallback;
import net.easyconn.carman.utils.DisplayMetricsUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.Protocol;

/* JADX INFO: loaded from: classes7.dex */
public class m1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f54382q = "ReverseControlEventInput";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private net.easyconn.carman.sdk_communication.f0 f54383a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o0 f54385c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f54387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f54388f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f54390h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f54391i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f54392j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f54393k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f54394l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Path f54396n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f54397o;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final net.easyconn.carman.sdk.f f54386d = net.easyconn.carman.sdk.f.j();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final SparseArray f54389g = new SparseArray();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private HashMap f54395m = new HashMap();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final a f54398p = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private net.easyconn.carman.sdk_communication.b0 f54384b = net.easyconn.carman.sdk_communication.h0.k(x.a()).m();

    public class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f54399b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private final AtomicBoolean f54400f0 = new AtomicBoolean(false);

        /* JADX INFO: renamed from: net.easyconn.carman.common.base.m1$a$a, reason: collision with other inner class name */
        class C0280a extends AccessibilityService.GestureResultCallback {
            C0280a() {
            }

            @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
            public void onCancelled(GestureDescription gestureDescription) {
                super.onCancelled(gestureDescription);
                L.i(m1.f54382q, "GestureResultCallback onCancelled");
                a.this.f54400f0.set(false);
            }

            @Override // android.accessibilityservice.AccessibilityService.GestureResultCallback
            public void onCompleted(GestureDescription gestureDescription) {
                super.onCompleted(gestureDescription);
                L.i(m1.f54382q, "GestureResultCallback onCompleted");
                a.this.f54400f0.set(false);
            }
        }

        public a() {
        }

        public boolean c() {
            return this.f54400f0.get();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f54399b <= 0) {
                L.w(m1.f54382q, "duration is negative");
                return;
            }
            if (m1.this.f54396n == null || m1.this.f54396n.isEmpty() || this.f54400f0.get() || m1.this.f54385c.f54567l == null) {
                return;
            }
            AccessibilityService accessibilityServiceI = m1.this.f54385c.f54567l.I();
            if (accessibilityServiceI == null) {
                L.i(m1.f54382q, "AccessibilityService is null");
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f54400f0.set(true);
            try {
                boolean zDispatchGesture = accessibilityServiceI.dispatchGesture(new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(m1.this.f54396n, 0L, this.f54399b)).build(), new C0280a(), null);
                L.i(m1.f54382q, " duration is:" + this.f54399b + ",  result:" + zDispatchGesture + ",cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                if (zDispatchGesture) {
                    return;
                }
                this.f54400f0.set(false);
            } catch (Throwable th) {
                L.e(m1.f54382q, th);
                net.easyconn.carman.k.a(th);
                this.f54400f0.set(false);
            }
        }
    }

    private class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f54403b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final ConcurrentLinkedQueue f54404f0 = new ConcurrentLinkedQueue();

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        final AtomicBoolean f54405g0 = new AtomicBoolean(false);

        b(int i7) {
            this.f54403b = i7;
        }

        void a(MotionEvent motionEvent) {
            this.f54404f0.add(motionEvent);
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            while (this.f54404f0.size() > 0) {
                try {
                    MotionEvent motionEvent = (MotionEvent) this.f54404f0.poll();
                    if (m1.this.f54385c.f54567l != null && motionEvent != null) {
                        L.v(m1.f54382q, "dispatchTouchEventFromCar() " + this.f54403b + ", event:" + motionEvent);
                        m1.this.f54385c.f54567l.p(motionEvent, this.f54403b);
                        motionEvent.recycle();
                    }
                } catch (Throwable th) {
                    this.f54405g0.set(false);
                    throw th;
                }
            }
            this.f54405g0.set(false);
        }
    }

    m1(o0 o0Var) {
        this.f54385c = o0Var;
    }

    private static int e(int i7) {
        if (i7 == 1) {
            return 1;
        }
        if (i7 == 2) {
            return 0;
        }
        if (i7 != 3) {
            return i7 != 4 ? 3 : 11;
        }
        return 2;
    }

    private static int f(int i7) {
        if (i7 == 1) {
            return 0;
        }
        if (i7 != 2) {
            return i7 != 3 ? 0 : 2;
        }
        return 1;
    }

    private static void g(MotionEvent.PointerCoords pointerCoords, float f7, float f8) {
        pointerCoords.x = f7;
        pointerCoords.y = f8;
        pointerCoords.pressure = 1.0f;
        pointerCoords.size = 1.0f;
    }

    private static void h(MotionEvent.PointerProperties pointerProperties, int i7) {
        pointerProperties.id = i7;
        pointerProperties.toolType = 1;
    }

    private int i(int i7, int i8) {
        return i7 + (i8 << 8);
    }

    private void k(MotionEvent motionEvent, int i7) {
        if (this.f54386d.z()) {
            IDataCallback iDataCallback = (IDataCallback) this.f54386d.f().get(this.f54386d.i());
            if (iDataCallback == null) {
                L.w(f54382q, "iDataCallback is null");
                return;
            }
            try {
                iDataCallback.sendTouchEvent(motionEvent);
                return;
            } catch (RemoteException e7) {
                e7.printStackTrace();
                return;
            }
        }
        if (this.f54385c.k() && !this.f54385c.T()) {
            this.f54385c.t0(motionEvent);
            return;
        }
        b bVar = (b) this.f54389g.get(i7);
        if (bVar == null) {
            bVar = new b(i7);
            this.f54389g.put(i7, bVar);
        }
        bVar.a(motionEvent);
        if (bVar.f54405g0.get()) {
            return;
        }
        bVar.f54405g0.set(true);
        net.easyconn.carman.j.p(bVar);
    }

    private boolean o(int i7) {
        int i8 = 0;
        for (z1.a aVar : this.f54395m.values()) {
            if (aVar != null && i7 != aVar.d() && (aVar.a(1) || aVar.a(2))) {
                i8++;
            }
        }
        boolean z6 = i8 > 0;
        L.d(f54382q, "isMultiTouchEvent: " + z6 + " ,otherTouchedPointCount=" + i8);
        return z6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(int i7) {
        this.f54385c.f54567l.m(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(int i7) {
        j jVar = this.f54385c.f54567l;
        if (jVar != null) {
            jVar.m(i7);
        }
    }

    static float r(int i7, int i8, int i9, int i10, int i11, int i12, int i13, PointF pointF, String str, StringBuilder sb) {
        float f7;
        Rect rect = new Rect();
        sb.append("from:");
        sb.append(str);
        sb.append(" in:(");
        sb.append(i8);
        sb.append(",");
        sb.append(i9);
        sb.append(") displaySize:(");
        sb.append(i12);
        sb.append(",");
        sb.append(i13);
        sb.append(") deviceSize:(");
        sb.append(i10);
        sb.append(",");
        sb.append(i11);
        sb.append(") rotation:");
        if (i7 == 1) {
            if (!"Split".equalsIgnoreCase(str)) {
                int iMax = Math.max(i12, i13);
                i13 = Math.min(i12, i13);
                i12 = iMax;
            }
            sb.append("land");
        } else {
            if (i7 != 2) {
                L.e(f54382q, "unknow rotation:" + i7);
                return 0.0f;
            }
            if (!"Split".equalsIgnoreCase(str)) {
                int iMin = Math.min(i12, i13);
                i13 = Math.max(i12, i13);
                i12 = iMin;
            }
            sb.append("port");
        }
        float f8 = i10;
        float f9 = i11;
        float f10 = i12;
        float f11 = i13;
        if (t(f8, f9, f10, f11, rect)) {
            sb.append(" left and right margins");
            sb.append(rect);
            f7 = f11 / f9;
            i8 -= rect.left;
        } else {
            f7 = f10 / f8;
            sb.append(" top and bottom margins");
            sb.append(rect);
            i9 -= rect.top;
        }
        pointF.x = i8 * f7;
        pointF.y = i9 * f7;
        sb.append(" scaleRate:");
        sb.append(f7);
        sb.append(" out:(");
        sb.append(pointF.x);
        sb.append(",");
        sb.append(pointF.y);
        sb.append(")");
        return f7;
    }

    public static boolean t(float f7, float f8, float f9, float f10, Rect rect) {
        float f11 = f9 / f10;
        if (f7 / f8 >= f11) {
            float f12 = f11 * f8;
            rect.set((int) ((f7 - f12) / 2.0f), 0, (int) ((f7 + f12) / 2.0f), (int) f8);
            return true;
        }
        float f13 = (f10 / f9) * f7;
        rect.set(0, (int) ((f8 - f13) / 2.0f), (int) f7, (int) ((f8 + f13) / 2.0f));
        return false;
    }

    void j(int i7, int i8, int i9, long j7, float f7, float f8, float f9, final int i10) {
        L.d(f54382q, "injectMotionEvent: ");
        int iE = e(i8);
        if (iE == 11) {
            if (i9 != 1044 || this.f54385c.f54567l == null) {
                return;
            }
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.base.k1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54330b.p(i10);
                }
            });
            return;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(j7, j7, iE, f7, f8, f9, 1.0f, 0, 1.0f, 1.0f, 34, 0);
        motionEventObtain.setSource(i7);
        b bVar = (b) this.f54389g.get(i10);
        if (bVar == null) {
            bVar = new b(i10);
            this.f54389g.put(i10, bVar);
        }
        bVar.a(motionEventObtain);
        if (bVar.f54405g0.get()) {
            return;
        }
        bVar.f54405g0.set(true);
        net.easyconn.carman.j.p(bVar);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0132  */
    /* JADX WARN: Code duplicated, block: B:57:0x0135  */
    /* JADX WARN: Code duplicated, block: B:59:0x013a  */
    /* JADX WARN: Code duplicated, block: B:61:0x013f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x014a  */
    /* JADX WARN: Code duplicated, block: B:67:0x015f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x0161  */
    /* JADX WARN: Code duplicated, block: B:70:0x0165  */
    /* JADX WARN: Code duplicated, block: B:71:0x016d  */
    /* JADX WARN: Code duplicated, block: B:73:0x017c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x017e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0182  */
    /* JADX WARN: Code duplicated, block: B:77:0x0186  */
    /* JADX WARN: Code duplicated, block: B:78:0x0188  */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x014a, please report this as an issue */
    void l(Protocol.ReqConfigCapture reqConfigCapture, Protocol.ReqScreenEvent reqScreenEvent, Point point, int i7) {
        int i8;
        int i9;
        int i10;
        int iMin;
        int iMax;
        Path path;
        Path path2;
        Path path3;
        String str = f54382q;
        L.d(str, "injectMotionEventAccessibility: ");
        PointF pointF = new PointF();
        int deviceWidth = reqConfigCapture.getDeviceWidth() & (-16);
        int deviceHeight = reqConfigCapture.getDeviceHeight() & (-16);
        if (this.f54385c.K()) {
            Point cacheVideoSize = reqConfigCapture.getCacheVideoSize();
            int i11 = cacheVideoSize.x;
            i9 = cacheVideoSize.y;
            i8 = i11;
        } else {
            i8 = deviceWidth;
            i9 = deviceHeight;
        }
        Point phoneDisplaySize = DisplayMetricsUtil.getPhoneDisplaySize(x.a());
        int i12 = phoneDisplaySize.x;
        int i13 = phoneDisplaySize.y;
        if (this.f54385c.f54567l == null) {
            L.d(str, "CurrentActivity is null!");
            return;
        }
        int iE = e(reqScreenEvent.eventType);
        if (iE != 11) {
            StringBuilder sb = new StringBuilder();
            i10 = iE;
            float fR = r(i7, reqScreenEvent.pointX, reqScreenEvent.pointY, i8, i9, i12, i13, pointF, "Accessibility", sb);
            sb.append(" action:");
            sb.append(i10);
            sb.append(",slot:");
            sb.append((int) reqScreenEvent.slot);
            L.v(str, sb.toString());
            if (fR == 0.0f) {
                return;
            }
        } else {
            i10 = iE;
            L.d(str, "receive key:" + ((int) reqScreenEvent.keyValue));
        }
        short s6 = reqScreenEvent.keyValue;
        if (i10 == 11) {
            AccessibilityService accessibilityServiceI = this.f54385c.f54567l.I();
            if (accessibilityServiceI == null) {
                L.i(str, "AccessibilityService is null");
                return;
            }
            if (s6 == 1044) {
                if (this.f54384b.c0()) {
                    this.f54385c.f54567l.c();
                }
                accessibilityServiceI.performGlobalAction(1);
                return;
            } else if (s6 == 1042) {
                accessibilityServiceI.performGlobalAction(2);
                return;
            } else {
                if (s6 == 1043) {
                    accessibilityServiceI.performGlobalAction(3);
                    return;
                }
                return;
            }
        }
        boolean z6 = false;
        if (reqConfigCapture.getSupportCodec() == 4) {
            reqScreenEvent.slot = (short) 0;
        }
        if (reqScreenEvent.slot > 1) {
            L.e(str, "Accessibility only one point support");
            return;
        }
        float f7 = pointF.x;
        float f8 = pointF.y;
        if (i7 == 1) {
            iMin = Math.max(i12, i13);
            iMax = Math.min(i12, i13);
        } else {
            iMin = Math.min(i12, i13);
            iMax = Math.max(i12, i13);
        }
        if (f7 >= 0.0f) {
            if (f7 > iMin) {
                f7 = iMin - 1;
            }
            if (f8 < 0.0f) {
                if (f8 > iMax) {
                    f8 = iMax - 1;
                }
                if (z6 && i10 == 2) {
                    i10 = 1;
                }
                if (this.f54398p.c()) {
                    L.i(str, "mGestureRunnable is running ,drop event " + reqScreenEvent);
                    return;
                }
                if (i10 == 0) {
                    path3 = this.f54396n;
                    if (path3 == null) {
                        this.f54396n = new Path();
                    } else {
                        path3.reset();
                    }
                    this.f54397o = SystemClock.uptimeMillis();
                    this.f54396n.moveTo(f7, f8);
                    return;
                }
                if (i10 != 2) {
                    path2 = this.f54396n;
                    if (path2 != null) {
                        path2.lineTo(f7, f8);
                    }
                }
                if (i10 == 1 || (path = this.f54396n) == null) {
                }
                path.lineTo(f7, f8);
                long jUptimeMillis = SystemClock.uptimeMillis() - this.f54397o;
                if (this.f54398p.c()) {
                    return;
                }
                this.f54398p.f54399b = jUptimeMillis;
                net.easyconn.carman.j.p(this.f54398p);
                return;
            }
            f8 = 1.0f;
            z6 = true;
            if (z6) {
                i10 = 1;
            }
            if (this.f54398p.c()) {
                L.i(str, "mGestureRunnable is running ,drop event " + reqScreenEvent);
                return;
            }
            if (i10 == 0) {
                path3 = this.f54396n;
                if (path3 == null) {
                    this.f54396n = new Path();
                } else {
                    path3.reset();
                }
                this.f54397o = SystemClock.uptimeMillis();
                this.f54396n.moveTo(f7, f8);
                return;
            }
            if (i10 != 2) {
                if (i10 == 1) {
                }
            } else {
                path2 = this.f54396n;
                if (path2 != null) {
                    path2.lineTo(f7, f8);
                }
            }
        }
        f7 = 1.0f;
        z6 = true;
        if (f8 < 0.0f) {
            if (f8 > iMax) {
                f8 = iMax - 1;
            }
            if (z6) {
                i10 = 1;
            }
            if (this.f54398p.c()) {
                L.i(str, "mGestureRunnable is running ,drop event " + reqScreenEvent);
                return;
            }
            if (i10 == 0) {
                path3 = this.f54396n;
                if (path3 == null) {
                    this.f54396n = new Path();
                } else {
                    path3.reset();
                }
                this.f54397o = SystemClock.uptimeMillis();
                this.f54396n.moveTo(f7, f8);
                return;
            }
            if (i10 != 2) {
                if (i10 == 1) {
                }
            } else {
                path2 = this.f54396n;
                if (path2 != null) {
                    path2.lineTo(f7, f8);
                }
            }
        }
        f8 = 1.0f;
        z6 = true;
        if (z6) {
            i10 = 1;
        }
        if (this.f54398p.c()) {
            L.i(str, "mGestureRunnable is running ,drop event " + reqScreenEvent);
            return;
        }
        if (i10 == 0) {
            path3 = this.f54396n;
            if (path3 == null) {
                this.f54396n = new Path();
            } else {
                path3.reset();
            }
            this.f54397o = SystemClock.uptimeMillis();
            this.f54396n.moveTo(f7, f8);
            return;
        }
        if (i10 != 2) {
            if (i10 == 1) {
            }
        } else {
            path2 = this.f54396n;
            if (path2 != null) {
                path2.lineTo(f7, f8);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0131  */
    /* JADX WARN: Code duplicated, block: B:50:0x0134  */
    /* JADX WARN: Code duplicated, block: B:52:0x0139  */
    /* JADX WARN: Code duplicated, block: B:53:0x013d A[DONT_INVERT, PHI: r6 r7
  0x013d: PHI (r6v9 boolean) = (r6v8 boolean), (r6v11 boolean) binds: [B:51:0x0137, B:49:0x0132] A[DONT_GENERATE, DONT_INLINE]
  0x013d: PHI (r7v4 float) = (r7v2 float), (r7v5 float) binds: [B:51:0x0137, B:49:0x0132] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x013f  */
    /* JADX WARN: Instruction removed from duplicated block: B:54:0x013f, please report this as an issue */
    void m(Protocol.ReqConfigCapture reqConfigCapture, Protocol.ReqScreenEvent reqScreenEvent, Point point, int i7) {
        int iMin;
        int iMax;
        int i8;
        if (this.f54384b == null) {
            this.f54384b = net.easyconn.carman.sdk_communication.h0.k(x.a()).m();
        }
        int deviceWidth = reqConfigCapture.getDeviceWidth() & (-16);
        int deviceHeight = reqConfigCapture.getDeviceHeight() & (-16);
        Point cacheVideoSize = reqConfigCapture.getCacheVideoSize();
        if (cacheVideoSize.y != deviceHeight || cacheVideoSize.x != deviceWidth) {
            Rect rect = new Rect();
            boolean zT = t(deviceWidth, deviceHeight, cacheVideoSize.x, cacheVideoSize.y, rect);
            L.d(f54382q, "resize video :" + rect + " ,isLeftRightBlank:" + zT);
            if (zT) {
                deviceWidth = rect.width();
            } else {
                deviceHeight = rect.height();
            }
        }
        int i9 = deviceWidth;
        int i10 = deviceHeight;
        PointF pointF = new PointF();
        int i11 = point.x;
        int i12 = point.y;
        if (i7 == 1) {
            iMin = Math.max(i11, i12);
            iMax = Math.min(i11, i12);
        } else {
            iMin = Math.min(i11, i12);
            iMax = Math.max(i11, i12);
        }
        int i13 = iMin;
        int i14 = iMax;
        int iE = e(reqScreenEvent.eventType);
        if (iE != 11) {
            StringBuilder sb = new StringBuilder();
            i8 = iE;
            float fR = r(i7, reqScreenEvent.pointX, reqScreenEvent.pointY, i9, i10, i11, i12, pointF, "mirror", sb);
            sb.append(" action:");
            sb.append(i8);
            sb.append(",slot:");
            sb.append((int) reqScreenEvent.slot);
            L.v(f54382q, sb.toString());
            if (fR == 0.0f) {
                return;
            }
        } else {
            i8 = iE;
            L.d(f54382q, "receive key:" + ((int) reqScreenEvent.keyValue));
        }
        boolean z6 = false;
        if (reqConfigCapture.getSupportCodec() == 4) {
            reqScreenEvent.slot = (short) 0;
        }
        if (reqScreenEvent.slot > 1) {
            L.e(f54382q, "RV only one point support");
            return;
        }
        float f7 = pointF.x;
        float f8 = pointF.y;
        if (i8 == 2 || i8 == 0 || i8 == 1) {
            if (i8 == 2) {
                if (f7 < 0.0f) {
                    f7 = 1.0f;
                } else if (f7 > i13) {
                    f7 = i13 - 1;
                } else {
                    if (f8 < 0.0f) {
                        f8 = 1.0f;
                    } else if (f8 > i14) {
                        f8 = i14 - 1;
                    } else if (z6) {
                        reqScreenEvent.eventType = (short) 1;
                        L.v(f54382q, "change event to up:" + f7 + "," + f8 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + pointF + " (" + i13 + "," + i14 + ")");
                    }
                    z6 = true;
                    if (z6) {
                        reqScreenEvent.eventType = (short) 1;
                        L.v(f54382q, "change event to up:" + f7 + "," + f8 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + pointF + " (" + i13 + "," + i14 + ")");
                    }
                }
                z6 = true;
                if (f8 < 0.0f) {
                    f8 = 1.0f;
                } else if (f8 > i14) {
                    f8 = i14 - 1;
                } else if (z6) {
                    reqScreenEvent.eventType = (short) 1;
                    L.v(f54382q, "change event to up:" + f7 + "," + f8 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + pointF + " (" + i13 + "," + i14 + ")");
                }
                z6 = true;
                if (z6) {
                    reqScreenEvent.eventType = (short) 1;
                    L.v(f54382q, "change event to up:" + f7 + "," + f8 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + pointF + " (" + i13 + "," + i14 + ")");
                }
            } else if (f7 < 0.0f || f7 > i13 || f8 < 0.0f || f8 > i14) {
                L.v(f54382q, "skip event :" + f7 + "," + f8 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + pointF + " (" + i13 + "," + i14 + ")");
                return;
            }
        }
        if (this.f54383a == null) {
            this.f54383a = net.easyconn.carman.sdk_communication.h0.k(x.a()).o();
        }
        g4.a aVar = new g4.a(x.a(), this.f54383a);
        aVar.a((short) f7, (short) f8, reqScreenEvent.eventType, reqScreenEvent.slot, reqScreenEvent.keyValue, ((WindowManager) x.a().getSystemService("window")).getDefaultDisplay());
        this.f54383a.e(aVar);
    }

    /* JADX WARN: Code duplicated, block: B:132:0x032b  */
    /* JADX WARN: Code duplicated, block: B:138:0x0336  */
    /* JADX WARN: Code duplicated, block: B:23:0x008b  */
    void n(Protocol.ReqConfigCapture reqConfigCapture, Protocol.ReqScreenEvent reqScreenEvent, Point point, int i7, boolean z6, final int i8) {
        int i9;
        int i10;
        int i11;
        int i12;
        short s6;
        int i13;
        int height;
        int width;
        View viewT;
        int deviceWidth = reqConfigCapture.getDeviceWidth() & (-16);
        int deviceHeight = reqConfigCapture.getDeviceHeight() & (-16);
        Point cacheVideoSize = reqConfigCapture.getCacheVideoSize();
        if (cacheVideoSize.y != deviceHeight || cacheVideoSize.x != deviceWidth) {
            Rect rect = new Rect();
            boolean zT = t(deviceWidth, deviceHeight, cacheVideoSize.x, cacheVideoSize.y, rect);
            L.d(f54382q, "resize video :" + rect + " ,isLeftRightBlank:" + zT);
            if (zT) {
                deviceWidth = rect.width();
            } else {
                deviceHeight = rect.height();
            }
        }
        int i14 = deviceHeight;
        int i15 = deviceWidth;
        PointF pointF = new PointF();
        int i16 = point.x;
        int i17 = point.y;
        if (z6) {
            Point pointE = this.f54385c.E(i8);
            if (pointE != null) {
                i16 = pointE.x;
                i9 = pointE.y;
                i10 = i9;
            } else {
                i10 = i17;
            }
        } else if (this.f54384b.g0() && i7 == 2) {
            i16 = point.y;
            i9 = point.x;
            i10 = i9;
        } else {
            i10 = i17;
        }
        int i18 = i16;
        if (i7 == 1) {
            i12 = i18;
            i11 = i10;
        } else {
            i11 = i18;
            i12 = i10;
        }
        k kVarF = k.f();
        if (kVarF.g() && kVarF.h(reqScreenEvent.pointX, reqScreenEvent.pointY)) {
            L.i(f54382q, "touch point in mix error, return");
            return;
        }
        if (reqScreenEvent.eventType == 4) {
            String str = f54382q;
            L.d(str, "receive key: IPT_KEY " + ((int) reqScreenEvent.keyValue));
            if (reqScreenEvent.keyValue == 1044) {
                net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.base.l1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f54363b.q(i8);
                    }
                });
            }
            L.d(str, "Protocol.EIPT.IPT_KEY, return");
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i19 = i11;
        int i20 = i12;
        float fR = r(i7, reqScreenEvent.pointX, reqScreenEvent.pointY, i15, i14, i18, i10, pointF, "Split", sb);
        sb.append(" screenEvent:");
        sb.append(reqScreenEvent);
        String str2 = f54382q;
        L.v(str2, sb.toString());
        if (fR == 0.0f) {
            L.e(str2, "scaleRate == 0, return");
            return;
        }
        float f7 = pointF.x;
        float f8 = pointF.y;
        if (this.f54384b.j0()) {
            j jVar = this.f54385c.f54567l;
            if (jVar == null || (viewT = jVar.t(i8)) == null) {
                height = 0;
                width = 0;
            } else {
                width = viewT.getWidth();
                height = viewT.getHeight();
            }
            if (width != i20) {
                int i21 = i20 - width;
                int i22 = i21 - this.f54391i;
                int i23 = this.f54390h;
                if (i21 == i23 || i22 == i23) {
                    f7 -= i23;
                    L.d(str2, "outx - CutOutHeight " + this.f54390h);
                } else {
                    int i24 = this.f54392j;
                    if (i21 == i24 || i22 == i24) {
                        f7 -= i24;
                        L.d(str2, "outx - StatusHeight " + this.f54392j);
                    } else {
                        L.e(str2, "viewWidth(" + width + ") != displayW(" + i20 + "),offset1:" + i21 + ",offset2:" + i22 + "CutOutHeight " + this.f54390h);
                    }
                }
            }
            if ((this.f54393k || z6) && height != i19) {
                int i25 = i19 - height;
                int i26 = i25 - this.f54391i;
                int i27 = this.f54390h;
                if (i25 == i27 || i26 == i27) {
                    f8 -= i27;
                    L.d(str2, "outY - CutOutHeight " + this.f54390h);
                } else {
                    int i28 = this.f54392j;
                    if (i25 == i28 || i26 == i28) {
                        f8 -= i28;
                        L.d(str2, "outY - StatusHeight " + this.f54392j);
                    } else {
                        L.e(str2, "viewWHeight(" + height + ") != displayH(" + i19 + "),offset1:" + i25 + ",offset2:" + i26);
                    }
                }
            }
        }
        if (reqConfigCapture.getSupportCodec() == 4) {
            s6 = 0;
            reqScreenEvent.slot = (short) 0;
        } else {
            s6 = 0;
        }
        if (reqScreenEvent.slot > 1) {
            if (reqConfigCapture.isSupportMiltPoint()) {
                L.e(str2, "only two point support");
            } else {
                L.e(str2, "only one point support");
            }
            L.d(str2, "reqScreenEvent.slot > 1, return");
            return;
        }
        short s7 = reqConfigCapture.isSupportMiltPoint() ? reqScreenEvent.slot : s6;
        int iF = f(reqScreenEvent.eventType);
        z1.a aVar = new z1.a();
        aVar.h(s7);
        aVar.i(f7, f8);
        aVar.g(iF);
        L.d(str2, "injectMotionEventSplit: newTouchEvent = " + aVar);
        z1.a aVar2 = (z1.a) this.f54395m.get(Integer.valueOf(s7));
        if (aVar2 != null) {
            aVar2.h(s7);
            aVar2.i(f7, f8);
        }
        int iB = aVar2 != null ? aVar2.b() : s6;
        if (1 == iB) {
            if (1 == iF) {
                L.w(str2, "return: A_DOWN->" + z1.a.c(iF));
                return;
            }
        } else if (2 == iB) {
            if (1 == iF) {
                L.w(str2, "return: A_MOVE->" + z1.a.c(iF));
                return;
            }
        } else if (iB == 0 && (iF == 0 || 2 == iF)) {
            L.w(str2, "return: A_UP->" + z1.a.c(iF));
            return;
        }
        if (aVar2 != null) {
            aVar2.g(iF);
        } else {
            this.f54395m.put(Integer.valueOf(s7), aVar);
        }
        boolean zO = o(s7);
        if (zO) {
            if (iF == 0) {
                i13 = i(6, s7);
            } else if (iF == 1) {
                i13 = i(5, s7);
            } else if (iF != 2) {
                i13 = 1;
            } else {
                i13 = 2;
            }
        } else if (iF == 0) {
            i13 = 1;
        } else if (iF == 1) {
            i13 = s6;
        } else if (iF != 2) {
            i13 = 1;
        } else {
            i13 = 2;
        }
        int i29 = this.f54394l;
        int i30 = i13 & 255;
        if (i29 == i30 && 2 != i29 && 1 != i29) {
            L.w(str2, "return: current" + i30 + ", mLastMotionEventAction=" + this.f54394l);
            return;
        }
        this.f54394l = i13;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (zO) {
            for (z1.a aVar3 : this.f54395m.values()) {
                if (aVar3.b() != 0 || s7 == aVar3.d()) {
                    MotionEvent.PointerProperties pointerProperties = new MotionEvent.PointerProperties();
                    MotionEvent.PointerCoords pointerCoords = new MotionEvent.PointerCoords();
                    h(pointerProperties, aVar3.d());
                    g(pointerCoords, aVar3.e(), aVar3.f());
                    arrayList.add(pointerProperties);
                    arrayList2.add(pointerCoords);
                }
            }
        } else {
            MotionEvent.PointerProperties pointerProperties2 = new MotionEvent.PointerProperties();
            MotionEvent.PointerCoords pointerCoords2 = new MotionEvent.PointerCoords();
            h(pointerProperties2, aVar.d());
            g(pointerCoords2, aVar.e(), aVar.f());
            arrayList.add(pointerProperties2);
            arrayList2.add(pointerCoords2);
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j7 = reqScreenEvent.timeSpan;
        long j8 = j7 - this.f54387e;
        if (i13 == 2) {
            long j9 = jUptimeMillis - this.f54388f;
            if (j9 < j8) {
                jUptimeMillis += j9 > 0 ? Math.min(j8 - j9, 50L) : Math.min(j8, 50L);
            }
            if (this.f54388f + j8 > jUptimeMillis) {
                L.e(f54382q, "drop by " + (this.f54388f + j8) + " > " + jUptimeMillis);
                this.f54387e = j7;
                return;
            }
        } else {
            long j10 = this.f54388f + j8;
            if (j10 > jUptimeMillis && i13 == 1) {
                jUptimeMillis = j10;
            }
        }
        this.f54387e = j7;
        this.f54388f = jUptimeMillis;
        int size = arrayList.size();
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[size];
        arrayList.toArray(pointerPropertiesArr);
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[arrayList2.size()];
        arrayList2.toArray(pointerCoordsArr);
        k(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, i13, size, pointerPropertiesArr, pointerCoordsArr, 0, 0, 1.0f, 1.0f, 34, 0, 4098, 0), i8);
    }

    public void s() {
        L.w(f54382q, "resetAllPoint: ");
        this.f54394l = 1;
        this.f54395m.clear();
    }

    void u(int i7, int i8, int i9, boolean z6) {
        this.f54390h = i7;
        this.f54392j = i8;
        this.f54391i = i9;
        this.f54393k = z6;
        L.d(f54382q, "setActivitySize() CutOutHeight:" + this.f54390h + ",NavigationBarHeight:" + this.f54391i + ",StatusHeight:" + this.f54392j + ",fullscreen:" + this.f54393k);
    }
}
