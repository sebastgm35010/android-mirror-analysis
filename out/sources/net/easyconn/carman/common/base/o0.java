package net.easyconn.carman.common.base;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Build;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.view.MotionEvent;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;
import net.easyconn.carman.utils.EcFps;
import net.easyconn.carman.utils.EncodeQuality;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.Protocol;
import net.easyconn.carman.utils.SPConstant;
import net.easyconn.carman.utils.ScreenUtils;
import net.easyconn.carman.utils.SpUtil;
import net.easyconn.carman.utils.SystemNotifyManager;

/* JADX INFO: loaded from: classes7.dex */
public class o0 {
    public static int D = 4;
    public static Point E = new Point();
    private static o0 F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f54556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f54557b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HandlerThread f54560e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ServerSocket f54561f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ServerSocket f54562g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ServerSocket f54563h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ServerSocket f54564i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    j f54567l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private m1 f54568m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f54570o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final net.easyconn.carman.sdk_communication.b0 f54572q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final net.easyconn.carman.sdk_communication.e0 f54573r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f54574s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f54575t;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f54579x;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private EncodeQuality f54558c = EncodeQuality.HIGH;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private EcFps f54559d = EcFps.MIDDLE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Hashtable f54565j = new Hashtable();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Hashtable f54566k = new Hashtable();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final AtomicBoolean f54569n = new AtomicBoolean();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final AtomicBoolean f54576u = new AtomicBoolean(false);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final HashMap f54577v = new HashMap();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final HashMap f54578w = new HashMap();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final List f54580y = new ArrayList();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final AtomicBoolean f54581z = new AtomicBoolean(false);
    protected final AtomicLong A = new AtomicLong(0);
    private j4.b.a B = null;
    private boolean C = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final net.easyconn.carman.sdk_communication.f0 f54571p = net.easyconn.carman.sdk_communication.h0.k(x.a()).o();

    class a extends net.easyconn.carman.sdk_communication.u0 {
        a() {
        }

        @Override // net.easyconn.carman.sdk_communication.u0
        public boolean a() {
            return false;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!o0.this.f54572q.g0() || BuildConfigBridge.getImpl().isVivo()) {
                return;
            }
            o0.this.f54570o = true;
        }
    }

    class b extends Thread {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        net.easyconn.carman.sdk_communication.a f54583b;

        b(net.easyconn.carman.sdk_communication.a aVar) {
            super("MediaServerCtrlThread");
            this.f54583b = aVar;
            setUncaughtExceptionHandler(net.easyconn.carman.j.f55522j);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            L.d("MediaProjectService", "ServerCtrlThread: run " + o0.this.f54576u.get());
            while (!o0.this.f54576u.get()) {
                net.easyconn.carman.sdk_communication.a aVar = this.f54583b;
                if (aVar == null || aVar.c()) {
                    L.d("MediaProjectService", "mServerSocket is null or closed");
                } else {
                    try {
                        net.easyconn.carman.sdk_communication.b bVarA = this.f54583b.a();
                        L.cd("MediaProjectService", "mServerCtrlSocket ******************************* accept ctrl:" + bVarA);
                        if (bVarA != null) {
                            g0 g0Var = null;
                            if (o0.this.f54578w.size() > 0) {
                                synchronized (o0.this.f54578w) {
                                    try {
                                        Iterator it = o0.this.f54578w.keySet().iterator();
                                        if (it.hasNext()) {
                                            Integer num = (Integer) it.next();
                                            num.intValue();
                                            g0Var = (g0) o0.this.f54578w.get(num);
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            }
                            if (g0Var != null) {
                                L.d("MediaProjectService", "ctrlExecuteThread:" + g0Var.getId());
                                for (int i7 = 0; g0Var.f54275o0.get() && i7 < 5; i7++) {
                                    try {
                                        Thread.sleep(100L);
                                        L.d("MediaProjectService", "wait ctrlExecuteThread release sleep 100ms waitReleaseCount:" + i7);
                                    } catch (InterruptedException e7) {
                                        e7.printStackTrace();
                                    }
                                }
                            }
                            bVarA.s(true);
                            bVarA.q(true);
                            if (g0Var == null || ((o0.this.f54572q.n() && o0.this.f54572q.o(bVarA)) || g0Var.r(bVarA))) {
                                g0 g0Var2 = new g0(bVarA);
                                if (g0Var2.y()) {
                                    g0Var2.start();
                                    L.d("MediaProjectService", "start new control thread:" + g0Var2.getId() + ",cnt:" + o0.this.f54578w.size());
                                } else {
                                    L.e("MediaProjectService", "invalid control connect");
                                    bVarA.b();
                                }
                            } else {
                                L.e("MediaProjectService", "skip connect");
                                bVarA.b();
                            }
                        } else {
                            continue;
                        }
                    } catch (Throwable th2) {
                        L.e("MediaProjectService", th2);
                    }
                }
            }
            L.d("MediaProjectService", "quit while loop!");
        }
    }

    class c extends Thread {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        net.easyconn.carman.sdk_communication.a f54585b;

        c(net.easyconn.carman.sdk_communication.a aVar) {
            super("ServerDataThread");
            this.f54585b = aVar;
            setUncaughtExceptionHandler(net.easyconn.carman.j.f55522j);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            net.easyconn.carman.sdk_communication.a aVar;
            L.d("MediaProjectService", "ServerDataThread: run： " + o0.this.f54576u.get());
            while (!o0.this.f54576u.get() && (aVar = this.f54585b) != null && !aVar.c()) {
                try {
                    net.easyconn.carman.sdk_communication.b bVarA = this.f54585b.a();
                    L.cd("MediaProjectService", "mDataExecuteThread ******************************* accept data:" + bVarA);
                    if (bVarA != null) {
                        bVarA.s(true);
                        bVarA.q(true);
                        l0 l0Var = null;
                        if (o0.this.f54577v.size() > 0) {
                            synchronized (o0.this.f54577v) {
                                try {
                                    Iterator it = o0.this.f54577v.keySet().iterator();
                                    if (it.hasNext()) {
                                        Integer num = (Integer) it.next();
                                        num.intValue();
                                        l0Var = (l0) o0.this.f54577v.get(num);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        boolean z6 = o0.this.f54572q.n() && o0.this.f54572q.o(bVarA);
                        boolean z7 = o0.this.f54573r.n() && o0.this.f54573r.o(bVarA);
                        L.d("MediaProjectService", "isPXCForCarConnecting: " + z6 + ", isPXCForMCULiteConnecting: " + z7);
                        if (l0Var == null || l0Var.o(bVarA) || z6 || z7) {
                            l0 wVar = z7 ? new w(bVarA) : new l0(bVarA);
                            if (wVar.v()) {
                                o0.this.g0(wVar.h().intValue());
                                wVar.setPriority(10);
                                wVar.start();
                                synchronized (o0.this.f54577v) {
                                    o0.this.f54577v.put(wVar.h(), wVar);
                                }
                                L.d("MediaProjectService", "start new data thread:" + wVar.getId() + ",cnt:" + o0.this.f54577v.size());
                            } else {
                                L.e("MediaProjectService", "invalid data connect");
                                bVarA.b();
                            }
                        } else {
                            L.e("MediaProjectService", "skip connect");
                            bVarA.b();
                        }
                    }
                } catch (Throwable th2) {
                    L.e("MediaProjectService", th2);
                    return;
                }
            }
        }
    }

    private o0() {
        net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(x.a()).m();
        this.f54572q = b0VarM;
        this.f54573r = net.easyconn.carman.sdk_communication.h0.k(x.a()).n();
        this.f54570o = false;
        b0VarM.b(new a());
        try {
            this.f54568m = new m1(this);
        } catch (Exception e7) {
            L.e("MediaProjectService", e7);
        }
        y();
    }

    public static boolean I() {
        return J(z().u());
    }

    public static boolean J(int i7) {
        l0 l0Var = (l0) z().f54577v.get(Integer.valueOf(i7));
        boolean z6 = (l0Var == null || l0Var.n()) ? false : true;
        L.d("MediaProjectService", "isDataReceiving: " + z6);
        return z6;
    }

    public static boolean O0(ECP_C2P_CLIENT_INFO ecp_c2p_client_info) {
        if (ecp_c2p_client_info == null || !SpUtil.getBoolean(x.a(), SPConstant.SP_ACCESSIBILITY_CONTROL, false)) {
            return false;
        }
        int iH = ecp_c2p_client_info.H();
        L.v("MediaProjectService", "transport type is:" + iH);
        if (ecp_c2p_client_info.Z()) {
            return true;
        }
        return iH == 0 && Build.VERSION.SDK_INT > 28;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V() {
        ServerSocket serverSocket = this.f54563h;
        if (serverSocket != null) {
            try {
                serverSocket.close();
            } catch (IOException e7) {
                L.e("MediaProjectService", e7);
            }
            this.f54563h = null;
        }
        ServerSocket serverSocket2 = this.f54564i;
        if (serverSocket2 != null) {
            try {
                serverSocket2.close();
            } catch (IOException e8) {
                L.e("MediaProjectService", e8);
            }
            this.f54564i = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W() {
        ServerSocket serverSocket = this.f54561f;
        if (serverSocket != null) {
            try {
                serverSocket.close();
            } catch (IOException e7) {
                L.e("MediaProjectService", e7);
            }
            this.f54561f = null;
        }
        ServerSocket serverSocket2 = this.f54562g;
        if (serverSocket2 != null) {
            try {
                serverSocket2.close();
            } catch (IOException e8) {
                L.e("MediaProjectService", e8);
            }
            this.f54562g = null;
        }
        M0();
    }

    private void d0(int i7, int i8, int i9, long j7, int i10, int i11, float f7, float f8, float f9, int i12) {
        L.d("MediaProjectService", "processTouchEventFormRV: ");
        if (this.f54568m != null) {
            PointF pointF = new PointF();
            int mirrorOrientation = OrientationManager.get().getMirrorOrientation();
            Point pointE = E(u());
            int i13 = pointE.x;
            int i14 = pointE.y;
            L.v("MediaProjectService", "rv use virtual display size " + pointE);
            StringBuilder sb = new StringBuilder();
            float fR = m1.r(mirrorOrientation, (int) f7, (int) f8, i10, i11, i13, i14, pointF, "rv", sb);
            sb.append(" action:");
            sb.append(i8);
            sb.append(",slot:");
            sb.append(i12);
            L.v("MediaProjectService", sb.toString());
            if (fR == 0.0f) {
                return;
            }
            this.f54568m.j(i7, i8, i9, j7, pointF.x, pointF.y, f9, u());
        }
    }

    private synchronized void e0(int i7, boolean z6) {
        g0 g0Var = (g0) this.f54578w.get(Integer.valueOf(i7));
        if (g0Var != null && !g0Var.q()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            g0Var.x(z6);
            try {
                g0Var.join(500L);
            } catch (InterruptedException e7) {
                e7.printStackTrace();
            }
            L.d("MediaProjectService", "quitCtrlThread " + (System.currentTimeMillis() - jCurrentTimeMillis));
        }
        m0(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void g0(int i7) {
        l0 l0Var = (l0) this.f54577v.get(Integer.valueOf(i7));
        if (l0Var == null || l0Var.n()) {
            L.ps("MediaProjectService", "quitDataThread mDataExecuteThread " + l0Var);
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            l0Var.u();
            try {
                l0Var.join(500L);
            } catch (InterruptedException e7) {
                e7.printStackTrace();
            }
            L.ps("MediaProjectService", "quitDataThread cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        }
        synchronized (this.f54577v) {
            this.f54577v.remove(Integer.valueOf(i7));
        }
    }

    private int p(int i7) {
        g0 g0Var = (g0) this.f54578w.get(Integer.valueOf(i7));
        if (g0Var != null) {
            return g0Var.e();
        }
        return 0;
    }

    private int q(int i7) {
        g0 g0Var = (g0) this.f54578w.get(Integer.valueOf(i7));
        if (g0Var != null) {
            return g0Var.g();
        }
        return 0;
    }

    public static synchronized o0 z() {
        try {
            if (F == null) {
                F = new o0();
            }
        } catch (Throwable th) {
            throw th;
        }
        return F;
    }

    public Protocol.ReqConfigCapture A() {
        return B(0);
    }

    void A0(boolean z6) {
        this.f54557b = z6;
        L.d("MediaProjectService", "setMovieMode:" + z6);
    }

    public Protocol.ReqConfigCapture B(int i7) {
        g0 g0Var = (g0) this.f54578w.get(Integer.valueOf(i7));
        if (g0Var != null) {
            return g0Var.h();
        }
        return null;
    }

    public void B0(boolean z6) {
        this.f54574s = z6;
    }

    public Protocol.ReqConfigCaptureExtend C() {
        g0 g0Var = (g0) this.f54578w.get(0);
        if (g0Var != null) {
            return g0Var.i();
        }
        return null;
    }

    public synchronized void C0(boolean z6) {
        Protocol.ReqConfigCapture reqConfigCaptureH;
        try {
            L.ps("MediaProjectService", "start setMirror:" + z6);
            if (this.f54572q.g0() && !z6) {
                L.e("MediaProjectService", "skip split mirror by fix true mirror");
                return;
            }
            if (net.easyconn.carman.sdk_communication.h0.k(x.a()).q() && this.f54573r.n() && O()) {
                s.i().m(z6);
                try {
                    this.f54570o = z6;
                    j jVar = this.f54567l;
                    if (jVar != null) {
                        jVar.h(z6);
                    }
                    q0(this.f54570o);
                    return;
                } catch (Throwable th) {
                    q0(this.f54570o);
                    throw th;
                }
            }
            ArrayList<Integer> arrayList = new ArrayList(this.f54578w.keySet());
            for (Integer num : arrayList) {
                int iIntValue = num.intValue();
                g0 g0Var = (g0) this.f54578w.get(num);
                if (g0Var != null && (reqConfigCaptureH = g0Var.h()) != null && reqConfigCaptureH.getDisplayId() == 0) {
                    g0 g0Var2 = (g0) this.f54578w.get(num);
                    L.d("MediaProjectService", "mTrueMirror: " + this.f54570o + " trueMirror: " + z6 + ",displayId:" + iIntValue);
                    if (g0Var2 == null || g0Var2.q()) {
                        L.d("MediaProjectService", "else trueMirror: " + z6);
                        this.f54570o = z6;
                    } else {
                        try {
                            int iA = g0Var2.A(z6, reqConfigCaptureH);
                            if (!z6) {
                                this.f54570o = z6;
                                j jVar2 = this.f54567l;
                                if (jVar2 != null) {
                                    jVar2.h(z6);
                                }
                            } else if (iA == 113) {
                                this.f54570o = z6;
                                j jVar3 = this.f54567l;
                                if (jVar3 != null) {
                                    jVar3.h(z6);
                                }
                            }
                            L.d("MediaProjectService", "setTrueMirror 0x" + Integer.toHexString(iA));
                            q0(this.f54570o);
                        } catch (Throwable th2) {
                            q0(this.f54570o);
                            throw th2;
                        }
                    }
                }
            }
            if (arrayList.isEmpty()) {
                L.e("MediaProjectService", "CtrlExecuteThread is null");
                this.f54570o = z6;
            }
            return;
            throw th;
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public Protocol.ViewAreaConfig D() {
        Protocol.ReqConfigCaptureExtend reqConfigCaptureExtendC;
        if (net.easyconn.carman.sdk_communication.h0.k(x.a()).q() || (reqConfigCaptureExtendC = C()) == null) {
            return null;
        }
        return reqConfigCaptureExtendC.getViewAreaConfig();
    }

    void D0(boolean z6) {
        this.f54569n.set(z6);
    }

    public Point E(int i7) {
        return (Point) this.f54565j.get(Integer.valueOf(i7));
    }

    void E0(boolean z6) {
        this.f54556a = z6;
    }

    public boolean F(Context context) {
        if (z().k()) {
            return true;
        }
        j jVar = this.f54567l;
        return jVar != null && jVar.f();
    }

    public void F0(int i7, Point point) {
        this.f54565j.put(Integer.valueOf(i7), point);
    }

    public boolean G() {
        return false;
    }

    public boolean G0() {
        return this.f54575t;
    }

    public boolean H() {
        return this.f54572q.c0();
    }

    public boolean H0(boolean z6) {
        return I0(z6, null);
    }

    public synchronized boolean I0(boolean z6, m5.f fVar) {
        L.cd("MediaProjectService", "startListener: " + z6 + ", soTimeout:" + fVar);
        try {
            this.f54576u.set(false);
            ServerSocket serverSocket = this.f54561f;
            InetAddress localHost = null;
            if (serverSocket == null || serverSocket.isClosed()) {
                this.f54561f = new ServerSocket(10921, 1000, z6 ? null : InetAddress.getLocalHost());
                new b(new net.easyconn.carman.sdk_communication.v(this.f54561f, fVar)).start();
            }
            ServerSocket serverSocket2 = this.f54562g;
            if (serverSocket2 == null || serverSocket2.isClosed()) {
                if (!z6) {
                    localHost = InetAddress.getLocalHost();
                }
                this.f54562g = new ServerSocket(10920, 1000, localHost);
                new c(new net.easyconn.carman.sdk_communication.v(this.f54562g, fVar)).start();
            }
        } catch (Throwable th) {
            L.e("MediaProjectService", th);
            return false;
        }
        return true;
    }

    public synchronized int J0(g0 g0Var, Protocol.ReqConfigCapture reqConfigCapture) {
        try {
            if (g0Var == null || reqConfigCapture == null) {
                L.e("MediaProjectService", "ctrlExecuteThread is " + g0Var + " reqConfigCapture is " + reqConfigCapture);
                return -1;
            }
            int displayId = reqConfigCapture.getDisplayId();
            L.d("MediaProjectService", "startMirror() displayId:" + displayId + ", productType:" + this.f54572q.P(displayId));
            if (this.f54572q.g0() && !BuildConfigBridge.getImpl().isVivo()) {
                this.f54570o = true;
            }
            return g0Var.A(this.f54570o, reqConfigCapture);
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean K() {
        ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM = net.easyconn.carman.sdk_communication.h0.k(x.a()).m().M();
        if (ecp_c2p_client_infoM != null) {
            return "carbit_sdk_test_uuid".equals(ecp_c2p_client_infoM.w());
        }
        return false;
    }

    public boolean K0() {
        L.cd("MediaProjectService", "startOldRVStartListen: ");
        try {
            this.f54576u.set(false);
            ServerSocket serverSocket = this.f54563h;
            if (serverSocket == null || serverSocket.isClosed()) {
                this.f54563h = new ServerSocket(Protocol.RV_CTRL_PORT, 1000, InetAddress.getLocalHost());
                new b(new net.easyconn.carman.sdk_communication.v(this.f54563h, null)).start();
            }
            ServerSocket serverSocket2 = this.f54564i;
            if (serverSocket2 != null && !serverSocket2.isClosed()) {
                return true;
            }
            this.f54564i = new ServerSocket(Protocol.RV_DATA_PORT, 1000, InetAddress.getLocalHost());
            new c(new net.easyconn.carman.sdk_communication.v(this.f54564i, null)).start();
            return true;
        } catch (Throwable th) {
            L.e("MediaProjectService", th);
            return false;
        }
    }

    public boolean L() {
        return this.f54572q.g0();
    }

    public void L0(int i7) {
        this.f54579x = i7;
        j jVar = this.f54567l;
        if (jVar != null) {
            jVar.G(i7);
        }
    }

    boolean M() {
        return this.f54557b;
    }

    public synchronized void M0() {
        ArrayList arrayList;
        try {
            L.ps("MediaProjectService", "stopAndCloseSocket");
            f0();
            i0();
            synchronized (this.f54578w) {
                arrayList = new ArrayList(this.f54578w.keySet());
            }
            L.d("MediaProjectService", "mCtrlExecuteThreads size = " + this.f54578w.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                e0(((Integer) it.next()).intValue(), true);
            }
            this.f54579x = 0;
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean N() {
        return this.f54572q.k0();
    }

    public void N0() {
        this.f54579x = 0;
        Iterator it = new ArrayList(this.f54578w.keySet()).iterator();
        while (it.hasNext()) {
            x(((Integer) it.next()).intValue()).n();
        }
    }

    public boolean O() {
        if (BuildConfigBridge.getImpl().isLHU()) {
            return true;
        }
        return this.f54581z.get();
    }

    public boolean P() {
        return this.f54574s;
    }

    public boolean Q() {
        if (H()) {
            return !T() && this.f54572q.a0() && this.f54572q.n();
        }
        if (BuildConfigBridge.getImpl().isLHU()) {
            return true;
        }
        return I() && !T() && this.f54572q.a0();
    }

    public boolean R() {
        return this.f54572q.p0();
    }

    boolean S() {
        j jVar = this.f54567l;
        return this.f54580y.contains(jVar != null ? jVar.getForegroundPackageName() : "");
    }

    public boolean T() {
        return this.f54570o;
    }

    public boolean U() {
        return this.f54556a;
    }

    void X(boolean z6) {
        this.f54581z.set(z6);
        j jVar = this.f54567l;
        if (jVar != null) {
            jVar.B(z6);
        }
        if (!z6) {
            this.B = null;
        }
        if (!BuildConfigBridge.getImpl().isPipeSdk()) {
            if (z6) {
                SystemNotifyManager.getInstance().onProjectionConnected();
            } else {
                SystemNotifyManager.getInstance().onProjectionDisconnected();
            }
        }
        this.f54568m.s();
    }

    void Y() {
        j jVar = this.f54567l;
        if (jVar != null) {
            jVar.b();
        }
    }

    void Z() {
        j jVar = this.f54567l;
        if (jVar != null) {
            jVar.j();
        }
    }

    void a0() {
        j jVar = this.f54567l;
        if (jVar != null) {
            jVar.r();
        }
        if (BuildConfigBridge.getImpl().isPipeSdk()) {
            return;
        }
        SystemNotifyManager.getInstance().onProjectionConnected();
    }

    public void b0(Bitmap bitmap, int i7, boolean z6, String str) {
        for (Integer num : new ArrayList(this.f54578w.keySet())) {
            int iIntValue = num.intValue();
            g0 g0Var = (g0) this.f54578w.get(num);
            if (g0Var != null) {
                int iG = g0Var.g();
                int iE = g0Var.e();
                if (bitmap != null && iG > 0 && iE > 0) {
                    Bitmap bitmapK = net.easyconn.carman.common.h.k(bitmap, iG, iE, i7);
                    try {
                        x(iIntValue).m(bitmapK, null, bitmapK.getWidth(), bitmapK.getHeight(), 0, bitmapK.getHeight(), net.easyconn.carman.w.n(iIntValue).h(), z6, iIntValue, str);
                        if (bitmapK != bitmap) {
                            net.easyconn.carman.common.h.o(bitmapK);
                        }
                    } catch (Throwable th) {
                        if (bitmapK != bitmap) {
                            net.easyconn.carman.common.h.o(bitmapK);
                        }
                        throw th;
                    }
                } else if (bitmap == null) {
                    L.e("MediaProjectService", "bitmap is null");
                } else {
                    L.e("MediaProjectService", "image size =" + iG + "*" + iE);
                }
            }
        }
    }

    void c0(Protocol.ReqConfigCapture reqConfigCapture, Protocol.ReqScreenEvent reqScreenEvent, Point point, int i7, int i8, int i9) {
        int i10 = i7;
        m1 m1Var = this.f54568m;
        if (m1Var == null || this.f54567l == null) {
            L.e("MediaProjectService", "mEventInput is " + this.f54568m + ",mCurrentActivity is " + this.f54567l);
            return;
        }
        boolean z6 = true;
        if (i8 == 0) {
            if (!net.easyconn.carman.sdk.f.j().z()) {
                if (!this.f54567l.g() && !this.f54567l.i()) {
                    z6 = false;
                }
                if (this.f54572q.g0()) {
                    i10 = 2;
                }
            }
            this.f54568m.n(reqConfigCapture, reqScreenEvent, point, i10, z6, i9);
            return;
        }
        if (i8 == 1) {
            m1Var.m(reqConfigCapture, reqScreenEvent, point, i7);
            return;
        }
        if (i8 == 3) {
            m1Var.l(reqConfigCapture, reqScreenEvent, point, i7);
            return;
        }
        L.e("MediaProjectService", "mEventInput is " + this.f54568m + ",controlType is " + i8);
    }

    public synchronized void f0() {
        ArrayList arrayList;
        synchronized (this.f54577v) {
            arrayList = new ArrayList(this.f54577v.keySet());
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            g0(((Integer) it.next()).intValue());
        }
    }

    public void h0() {
        if (this.f54573r.n()) {
            this.f54573r.x();
            L.d("MediaProjectService", "quitMCUPXCThread");
        }
    }

    public synchronized void i0() {
        L.d("MediaProjectService", "quitTempDataThread mDataTempThread " + ((Object) null));
    }

    public void j(int i7, g0 g0Var) {
        e0(i7, false);
        synchronized (this.f54578w) {
            this.f54578w.put(Integer.valueOf(i7), g0Var);
        }
        L.d("MediaProjectService", "add new control thread,displayId:" + i7 + ",cnt:" + this.f54578w.size());
    }

    public void j0() {
        ArrayList<Integer> arrayList;
        ArrayList<Integer> arrayList2;
        synchronized (this.f54578w) {
            arrayList = new ArrayList(this.f54578w.keySet());
        }
        for (Integer num : arrayList) {
            num.intValue();
            g0 g0Var = (g0) this.f54578w.get(num);
            if (g0Var != null) {
                g0Var.z();
            }
        }
        synchronized (this.f54577v) {
            arrayList2 = new ArrayList(this.f54577v.keySet());
        }
        L.d("MediaProjectService", "releaseImageReader: " + arrayList2);
        for (Integer num2 : arrayList2) {
            num2.intValue();
            l0 l0Var = (l0) this.f54577v.get(num2);
            if (l0Var instanceof w) {
                ((w) l0Var).N();
            } else {
                L.d("MediaProjectService", "thread: " + l0Var);
            }
        }
    }

    public boolean k() {
        if (BuildConfigBridge.getImpl().isVivo() && G()) {
            return true;
        }
        return this.f54572q.n() && this.f54572q.M() != null && !this.f54572q.k0() && this.f54572q.i0() && G();
    }

    public void k0() {
        L.d("MediaProjectService", "releaseOldRVListen");
        this.f54576u.set(true);
        net.easyconn.carman.j.i().f(new Runnable() { // from class: net.easyconn.carman.common.base.n0
            @Override // java.lang.Runnable
            public final void run() {
                this.f54546b.V();
            }
        });
    }

    public boolean l() {
        return z().k() || c0.q() != null;
    }

    public void l0() {
        L.d("MediaProjectService", "releaseSocket()");
        this.f54576u.set(true);
        net.easyconn.carman.j.i().f(new Runnable() { // from class: net.easyconn.carman.common.base.m0
            @Override // java.lang.Runnable
            public final void run() {
                this.f54381b.W();
            }
        });
        HandlerThread handlerThread = this.f54560e;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f54560e = null;
        }
    }

    public void m(String str) {
        synchronized (this.f54566k) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (Integer num : this.f54566k.keySet()) {
                num.intValue();
                p0 p0Var = (p0) this.f54566k.get(num);
                if (p0Var != null) {
                    p0Var.b();
                }
            }
            L.d("MediaProjectService", "clearEncodingData() from:" + str + ", cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }

    public void m0(int i7) {
        if (i7 <= 0) {
            L.d("MediaProjectService", "keep thread " + i7);
            return;
        }
        synchronized (this.f54578w) {
            this.f54578w.remove(Integer.valueOf(i7));
        }
        this.f54565j.remove(Integer.valueOf(i7));
        this.f54566k.remove(Integer.valueOf(i7));
        L.ps("MediaProjectService", "removeCtrlThread " + i7);
    }

    void n() {
        j jVar = this.f54567l;
        String foregroundPackageName = jVar != null ? jVar.getForegroundPackageName() : "";
        if (this.f54580y.contains(foregroundPackageName)) {
            return;
        }
        this.f54580y.add(foregroundPackageName);
    }

    public void n0(int i7) {
        synchronized (this.f54577v) {
            this.f54577v.remove(Integer.valueOf(i7));
        }
    }

    public void o(int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        int iQ;
        int iP;
        L.d("MediaProjectService", "dispatchTouchEventForRV: action:" + i11 + " x:" + i9 + " y:" + i10);
        try {
            int iU = u();
            if (i7 == 0 || i8 == 0) {
                iQ = q(iU);
                iP = p(iU);
            } else {
                iQ = i7;
                iP = i8;
            }
            if (iQ != 0 && iP != 0 && I()) {
                d0(4098, i11, i12, SystemClock.uptimeMillis(), iQ, iP, i9, i10, 1.0f, i13);
                return;
            }
            try {
                this.f54568m.j(4098, i11, i12, SystemClock.uptimeMillis(), i9, i10, 1.0f, iU);
            } catch (Exception e7) {
                e = e7;
                L.e("MediaProjectService", e);
            }
        } catch (Exception e8) {
            e = e8;
        }
    }

    public synchronized void o0() {
        this.f54570o = false;
    }

    public void p0() {
        q0(T());
    }

    public void q0(boolean z6) {
        j4.b bVar;
        if (this.f54567l != null) {
            Application applicationA = x.a();
            net.easyconn.carman.sdk_communication.b0 b0VarM = net.easyconn.carman.sdk_communication.h0.k(applicationA).m();
            if (!b0VarM.n() || this.f54567l.x()) {
                return;
            }
            if (this.f54567l.y()) {
                bVar = new j4.c(applicationA, F(applicationA), this.C, this.B);
                if (z6) {
                    bVar.a(1);
                } else if (this.B == null) {
                    bVar.a(2);
                } else {
                    bVar.a(3);
                }
            } else {
                bVar = new j4.b(applicationA, F(applicationA), this.C, this.B);
                if (z6 && !net.easyconn.carman.sdk.f.j().z() && this.f54579x == 0) {
                    bVar.a(1);
                } else if (b0VarM.g0() && this.f54579x == 0) {
                    if (BuildConfigBridge.getImpl().isVivo()) {
                        bVar.a(2);
                    } else {
                        bVar.a(1);
                    }
                } else if (this.f54567l.F() || this.B == null) {
                    bVar.a(2);
                } else {
                    if (z1.A().b()) {
                        bVar = new j4.b(applicationA, F(applicationA), this.C, this.B, z1.A().h());
                    }
                    bVar.a(3);
                }
            }
            b0VarM.e(bVar);
        }
    }

    public int r() {
        if (t() > 2) {
            return 2;
        }
        j jVar = this.f54567l;
        if (jVar == null) {
            return -1;
        }
        if (!jVar.i()) {
            ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM = this.f54572q.M();
            if (this.f54571p.n() && (ecp_c2p_client_infoM == null || ecp_c2p_client_infoM.H() == 0)) {
                if (this.f54571p.D() == 0) {
                    return 1;
                }
                if (!F(x.a())) {
                    if (!this.f54567l.y() || this.f54567l.d()) {
                        return -1;
                    }
                }
                return 3;
            }
            if (!O0(ecp_c2p_client_infoM) || !F(x.a())) {
                if (this.f54567l.y()) {
                    if (this.f54567l.d()) {
                        return -1;
                    }
                } else if (!net.easyconn.carman.sdk.f.j().z()) {
                    return -1;
                }
            }
            return 3;
        }
        return 0;
    }

    public void r0(boolean z6, boolean z7) {
        s0(z6, z7, -1);
    }

    public g0 s(int i7) {
        return (g0) this.f54578w.get(Integer.valueOf(i7));
    }

    public void s0(boolean z6, boolean z7, int i7) {
        Application applicationA = x.a();
        j4.b cVar = z7 ? new j4.c(applicationA, F(applicationA), this.C, null, i7) : new j4.b(applicationA, F(applicationA), this.C, null, i7);
        cVar.a(z6 ? 1 : 2);
        this.f54572q.e(cVar);
        L.d("MediaProjectService", "sendCurrentStateToCarBySelf trueMirror = " + z6 + ", foregroundState = " + z7 + ", forceOrientation =" + i7);
    }

    public int t() {
        return this.f54579x;
    }

    public void t0(MotionEvent motionEvent) {
    }

    public int u() {
        int i7;
        synchronized (this.f54578w) {
            try {
                i7 = Integer.MAX_VALUE;
                for (Integer num : this.f54578w.keySet()) {
                    int iIntValue = num.intValue();
                    if (((g0) this.f54578w.get(num)) != null && iIntValue == 0 && iIntValue < i7) {
                        i7 = iIntValue;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i7 == Integer.MAX_VALUE) {
            return 0;
        }
        return i7;
    }

    public void u0(Activity activity) {
        if (activity != null) {
            this.f54568m.u(ScreenUtils.getCutoutHeight(activity), ScreenUtils.getStatusHeight(activity), ScreenUtils.getNavigationBarHeight(activity), ScreenUtils.isFullScreen(activity));
        }
    }

    public EcFps v() {
        return this.f54559d;
    }

    void v0(EcFps ecFps) {
        this.f54559d = ecFps;
    }

    public EncodeQuality w() {
        return this.f54558c;
    }

    public void w0(boolean z6) {
        this.C = z6;
        L.cd("MediaProjectService", "setEnableAOAHid:" + z6);
    }

    public p0 x(int i7) {
        if (!this.f54566k.containsKey(Integer.valueOf(i7))) {
            synchronized (this.f54566k) {
                this.f54566k.put(Integer.valueOf(i7), new p0(this, i7));
            }
        }
        return (p0) this.f54566k.get(Integer.valueOf(i7));
    }

    public void x0(Bitmap bitmap) {
        if (bitmap != null) {
            b0(bitmap, 0, true, "cover");
        }
    }

    public HandlerThread y() {
        HandlerThread handlerThread = this.f54560e;
        if (handlerThread == null || handlerThread.getLooper() == null) {
            HandlerThread handlerThread2 = new HandlerThread("ImageReaderHandler");
            this.f54560e = handlerThread2;
            handlerThread2.setUncaughtExceptionHandler(net.easyconn.carman.j.f55522j);
            this.f54560e.start();
            int i7 = 5;
            while (this.f54560e.getLooper() == null && i7 > 0) {
                try {
                    Thread.sleep(100L);
                    i7--;
                    L.d("MediaProjectService", "waiting for looper");
                } catch (InterruptedException e7) {
                    L.e("MediaProjectService", e7);
                }
            }
        }
        return this.f54560e;
    }

    public void y0(j jVar) {
        this.f54567l = jVar;
    }

    public void z0(Point point, Rect rect, Point point2, Rect rect2) {
        j4.b.a aVar = null;
        if (point == null || rect == null) {
            this.B = null;
        } else {
            if (point2 != null && rect2 != null) {
                aVar = new j4.b.a(point2.x, point2.y, rect2.width(), rect2.height());
            }
            this.B = new j4.b.a(point.x, point.y, rect.width(), rect.height(), aVar);
        }
        p0();
    }
}
