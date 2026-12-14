package net.easyconn.carman.sdk_communication;

import android.content.Context;
import h4.b1;
import h4.c1;
import h4.d1;
import h4.e1;
import h4.f1;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.b2;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.common.base.h1;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;
import net.easyconn.carman.utils.BluetoothUtil;
import net.easyconn.carman.utils.FileUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.MirrorUtils;
import net.easyconn.carman.utils.SPConstant;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes8.dex */
public class b0 extends z {
    private boolean A;
    private int B;
    private List C;
    private List D;
    private List E;
    private h1 F;
    private net.easyconn.carman.common.base.h G;
    private long H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private h4.m0 M;
    private final AtomicBoolean N;
    private long O;
    private Boolean P;
    private boolean Q;
    private final b R;
    private h4.g.a S;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ECP_C2P_CLIENT_INFO f56891p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f56892q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private h4.a0 f56893r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private h4.f f56894s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f56895t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f56896u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f56897v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f56898w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f56899x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f56900y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f56901z;

    class a extends j4.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CountDownLatch f56902b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(b0 b0Var, Context context, CountDownLatch countDownLatch) {
            super(context);
            this.f56902b = countDownLatch;
        }

        @Override // net.easyconn.carman.sdk_communication.x0
        public void onError(Throwable th) {
            this.f56902b.countDown();
            super.onError(th);
        }

        @Override // net.easyconn.carman.sdk_communication.x0
        public void onRemove() {
            this.f56902b.countDown();
            super.onRemove();
        }

        @Override // net.easyconn.carman.sdk_communication.x0
        public int onResponse() {
            this.f56902b.countDown();
            return super.onResponse();
        }

        @Override // net.easyconn.carman.sdk_communication.x0
        public void onResponseError() {
            this.f56902b.countDown();
            super.onResponseError();
        }

        @Override // net.easyconn.carman.sdk_communication.x0
        public String toString() {
            return super.toString() + "ECP_P2C_ACQUIRE_BT_A2DP";
        }
    }

    private static class b extends b2 {
        public b() {
            super("setShotFocusLoss");
        }

        @Override // java.lang.Runnable
        public void run() {
            h0.k(net.easyconn.carman.common.base.x.a()).m().Q = false;
        }
    }

    public b0(Context context, q qVar, o oVar) {
        super(context, "PXCForCar", qVar);
        this.f56892q = -1L;
        this.f56899x = true;
        this.f56900y = false;
        this.f56901z = false;
        this.A = false;
        this.B = 19;
        this.K = false;
        this.L = true;
        this.N = new AtomicBoolean(false);
        this.O = 0L;
        this.P = null;
        this.Q = false;
        this.R = new b();
        w(new ECP_C2P_CLIENT_INFO(qVar));
        w(new h4.t0(qVar));
        w(new h4.p(qVar));
        w(new h4.q(qVar));
        w(new h4.s(qVar));
        w(new h4.t(qVar));
        w(new h4.x0(qVar));
        w(new h4.b(qVar));
        w(new c1(qVar));
        w(new b1(qVar));
        w(new h4.h(qVar));
        w(new h4.j(qVar, oVar));
        w(new h4.o0(qVar, oVar));
        w(new h4.r(qVar, oVar));
        w(new h4.m(qVar, oVar));
        w(new h4.y0(qVar));
        w(new h4.z0(qVar));
        w(new h4.a(qVar));
        w(new h4.k0(qVar));
        w(new h4.j0(qVar));
        w(new h4.l0(qVar));
        w(new h4.a1(qVar));
        h4.a0 a0Var = new h4.a0(qVar);
        this.f56893r = a0Var;
        w(a0Var);
        w(new h4.e(qVar));
        w(new h4.k(qVar));
        w(new h4.i(qVar));
        h4.f fVar = new h4.f(qVar);
        this.f56894s = fVar;
        w(fVar);
        w(new h4.c(qVar));
        w(new h4.d(qVar));
        w(new h4.w0(qVar));
        w(new h4.c0(qVar));
        w(new h4.d0(qVar));
        w(new h4.i0(qVar));
        w(new h4.x(qVar));
        w(new h4.y(qVar));
        w(new h4.z(qVar));
        w(new h4.v(qVar));
        w(new h4.u0(qVar));
        w(new h4.u(qVar));
        w(new h4.q0(qVar));
        w(new h4.n0(qVar));
        h4.m0 m0Var = new h4.m0(qVar);
        this.M = m0Var;
        w(m0Var);
        w(new h4.g0(qVar));
        w(new e1(qVar));
        w(new h4.p0(qVar));
        w(new h4.h0(qVar));
        w(new h4.g(qVar));
        w(new h4.s0(qVar));
        w(new f1(qVar));
        w(new d1(qVar));
        w(new h4.n(qVar));
        w(new h4.f0(qVar));
        w(new h4.r0(qVar));
        w(new h4.b0(qVar));
        w(new h4.w(qVar));
        w(new h4.e0(qVar));
        w(new h4.l(qVar));
        w(new h4.v0(qVar));
    }

    private net.easyconn.carman.common.base.h E() {
        ECP_C2P_CLIENT_INFO ecp_c2p_client_info = this.f56891p;
        return ecp_c2p_client_info != null ? ecp_c2p_client_info.h() : net.easyconn.carman.common.base.h.STANDARD;
    }

    private h1 F() {
        if (this.G == net.easyconn.carman.common.base.h.NI) {
            Context context = this.f57147e;
            h1 h1Var = h1.VIRTUAL_MAP;
            SpUtil.put(context, "KEY_DEFAULT_PROJECTION_SCREEN_TYPE_62", Integer.valueOf(h1Var.f()));
            return h1Var;
        }
        if (g0()) {
            return h1.TRUE_MIRROR;
        }
        Context context2 = this.f57147e;
        h1 h1Var2 = h1.SPLIT_SCREEN;
        SpUtil.put(context2, "KEY_DEFAULT_PROJECTION_SCREEN_TYPE_62", Integer.valueOf(h1Var2.f()));
        return h1Var2;
    }

    public static int N() {
        if (BuildConfigBridge.getImpl().isFord()) {
            return 3;
        }
        if (BuildConfigBridge.getImpl().isSdk()) {
            return BuildConfigBridge.getImpl().getSdkSupportConnect(-1);
        }
        return -1;
    }

    private boolean N0() {
        ECP_C2P_CLIENT_INFO ecp_c2p_client_info = this.f56891p;
        int iS = ecp_c2p_client_info != null ? ecp_c2p_client_info.s() & 1 : 0;
        if (iS == 0) {
            return BluetoothUtil.isBlueToothA2DPConnected();
        }
        if (iS != 1) {
            return false;
        }
        return BluetoothUtil.isBlueToothHeadsetConnected() || BluetoothUtil.isBlueToothA2DPConnected();
    }

    public static int O() {
        if (BuildConfigBridge.getImpl().isFord()) {
            return 128;
        }
        if (BuildConfigBridge.getImpl().isSdk()) {
            return BuildConfigBridge.getImpl().getSdkSupportFunction(0);
        }
        return 0;
    }

    public static int U() {
        return SpUtil.getSupportConnect(N());
    }

    public static int V() {
        return SpUtil.getInt(net.easyconn.carman.common.base.x.a(), "transportType", 0);
    }

    public static boolean W0() {
        int supportFunction = SpUtil.getSupportFunction(O());
        return supportFunction != 0 && (supportFunction & 128) == 128;
    }

    public static boolean X(String str) {
        return "66660008".equalsIgnoreCase(str);
    }

    public static boolean Y(String str) {
        return "66660056".equalsIgnoreCase(str);
    }

    public static boolean Z0(int i7) {
        if (i7 == -1 || i7 == 0) {
            return true;
        }
        return (i7 & 1) == 1 || ((i7 & 2) == 2);
    }

    public static boolean b1(int i7) {
        return i7 == -1 || i7 == 0 || (i7 & 4) == 4 || (i7 & 512) == 512;
    }

    public static boolean c1(int i7) {
        return i7 == -1 || i7 == 0 || (i7 & 8) == 8;
    }

    public static boolean d1() {
        boolean zC1 = c1(U()) | W0();
        L.d("PXCForCar", "supportWifiDirectFunc: " + zC1);
        return zC1;
    }

    public static boolean f0() {
        return SpUtil.getInt(net.easyconn.carman.common.base.x.a(), "sp_flavor", 4) == 2;
    }

    public static boolean r0() {
        int supportFunction = SpUtil.getSupportFunction(O());
        boolean z6 = (supportFunction & 256) == 256;
        L.d("PXCForCar", "isSupportBTCallByHU: supportFunction=" + supportFunction + " ,result=" + z6);
        return z6;
    }

    public static boolean x0() {
        ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM = h0.k(net.easyconn.carman.common.base.x.a()).m().M();
        if (ecp_c2p_client_infoM != null) {
            return ecp_c2p_client_infoM.Z();
        }
        return false;
    }

    protected void A0() {
        this.f56895t = false;
        this.f56896u = false;
        this.f56897v = false;
        this.f56898w = false;
        this.f56900y = false;
        this.f56901z = false;
        this.A = false;
        this.B = 19;
        this.C = null;
        this.P = null;
        this.S = null;
        this.K = false;
    }

    public void B0() {
        L.d("PXCForCar", "reset cmds");
        this.C = null;
        this.E = null;
        this.D = null;
    }

    public void C0(String str, boolean z6) {
        if (!N0()) {
            L.e("PXCForCar", "skip send " + str);
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        a aVar = new a(this, this.f57147e, countDownLatch);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (e(aVar)) {
            synchronized (countDownLatch) {
                try {
                    countDownLatch.await(1000L, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e7) {
                    e7.printStackTrace();
                }
            }
            L.e("PXCForCar", "send ECP_P2C_ACQUIRE_BT_A2DP when " + str + ",Orig:" + z6 + ",cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
            this.H = System.currentTimeMillis();
            this.I = z6;
        }
        net.easyconn.carman.common.m.a().c(str + ",Orig:" + z6);
    }

    public void D0(boolean z6) {
        this.f56899x = z6;
    }

    public void E0(boolean z6) {
        this.J = z6;
    }

    public synchronized void F0(ECP_C2P_CLIENT_INFO ecp_c2p_client_info) {
        try {
            if (ecp_c2p_client_info == null) {
                L.e("PXCForCar", "client must not null!");
                return;
            }
            f();
            J();
            this.f56892q = Thread.currentThread().getId();
            this.f56891p = ecp_c2p_client_info;
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean G() {
        ECP_C2P_CLIENT_INFO ecp_c2p_client_info = this.f56891p;
        return ecp_c2p_client_info != null && "5414".equals(ecp_c2p_client_info.t());
    }

    public void G0(boolean z6) {
        this.A = z6;
    }

    public boolean H() {
        ECP_C2P_CLIENT_INFO ecp_c2p_client_info = this.f56891p;
        return ecp_c2p_client_info != null && "5417".equals(ecp_c2p_client_info.t());
    }

    public void H0(boolean z6) {
        this.K = z6;
    }

    public boolean I() {
        ECP_C2P_CLIENT_INFO ecp_c2p_client_info = this.f56891p;
        return ecp_c2p_client_info != null && "5418".equals(ecp_c2p_client_info.t());
    }

    public void I0(boolean z6) {
        this.L = z6;
    }

    public void J() {
        this.f56895t = false;
        this.f56896u = false;
        this.f56897v = false;
        this.f56898w = false;
        this.f56899x = true;
        L.e("PXCForCar", "disablePhoneAudioDownload2Car");
    }

    public void J0(int i7) {
        this.B = i7;
    }

    public boolean K() {
        return this.f56899x;
    }

    public void K0(boolean z6) {
        this.f56900y = z6;
    }

    public h1 L() {
        return this.F;
    }

    public void L0(boolean z6) {
        this.f56901z = z6;
    }

    public ECP_C2P_CLIENT_INFO M() {
        return this.f56891p;
    }

    public void M0(h4.g.a aVar) {
        this.S = aVar;
    }

    public boolean O0() {
        ECP_C2P_CLIENT_INFO ecp_c2p_client_info = this.f56891p;
        if (ecp_c2p_client_info != null) {
            return ecp_c2p_client_info.a0();
        }
        return false;
    }

    public int P(int i7) {
        ECP_C2P_CLIENT_INFO ecp_c2p_client_info = this.f56891p;
        if (ecp_c2p_client_info != null) {
            return ecp_c2p_client_info.v(i7);
        }
        return 0;
    }

    public boolean P0() {
        ECP_C2P_CLIENT_INFO ecp_c2p_client_info;
        if (f2.b.e().c() || (ecp_c2p_client_info = this.f56891p) == null) {
            return false;
        }
        return ecp_c2p_client_info.c0();
    }

    public h4.f.a Q() {
        h4.f fVar = this.f56894s;
        return fVar != null ? fVar.h() : h4.f.a.Undefine;
    }

    public boolean Q0() {
        ECP_C2P_CLIENT_INFO ecp_c2p_client_info;
        if (f2.b.e().c() || (ecp_c2p_client_info = this.f56891p) == null) {
            return false;
        }
        return ecp_c2p_client_info.d0();
    }

    public int R() {
        return this.B;
    }

    public boolean R0() {
        ECP_C2P_CLIENT_INFO ecp_c2p_client_info = this.f56891p;
        if (ecp_c2p_client_info != null) {
            return ecp_c2p_client_info.e0();
        }
        return false;
    }

    public boolean S() {
        return this.f56898w;
    }

    public boolean S0() {
        ECP_C2P_CLIENT_INFO ecp_c2p_client_info = this.f56891p;
        if (ecp_c2p_client_info != null) {
            return ecp_c2p_client_info.O();
        }
        return false;
    }

    public int T() {
        ECP_C2P_CLIENT_INFO ecp_c2p_client_info = this.f56891p;
        if (ecp_c2p_client_info != null) {
            return ecp_c2p_client_info.E();
        }
        return -1;
    }

    public boolean T0() {
        ECP_C2P_CLIENT_INFO ecp_c2p_client_info = this.f56891p;
        if (ecp_c2p_client_info != null) {
            return ecp_c2p_client_info.f0();
        }
        return false;
    }

    public boolean U0() {
        ECP_C2P_CLIENT_INFO ecp_c2p_client_info = this.f56891p;
        if (ecp_c2p_client_info != null) {
            return ecp_c2p_client_info.P();
        }
        return false;
    }

    public boolean V0() {
        ECP_C2P_CLIENT_INFO ecp_c2p_client_info = this.f56891p;
        return ecp_c2p_client_info != null ? ecp_c2p_client_info.R() : !BuildConfigBridge.getImpl().isNeutral();
    }

    public void W() {
        int iN = N();
        ECP_C2P_CLIENT_INFO ecp_c2p_client_info = this.f56891p;
        if (ecp_c2p_client_info != null) {
            iN = ecp_c2p_client_info.F();
        }
        SpUtil.putSupportConnect(iN);
        net.easyconn.carman.common.base.h hVarE = E();
        this.G = hVarE;
        SpUtil.put(this.f57147e, "KEY_RECORD_CONNECT_TYPE", Integer.valueOf(hVarE.f()));
        this.F = F();
        L.d("PXCForCar", "inferProjectionScreenType() supportConnect: " + iN + " mCarConnectType: " + this.G + ", mProjectionScreenType: " + this.F);
    }

    public boolean X0() {
        ECP_C2P_CLIENT_INFO ecp_c2p_client_info = this.f56891p;
        if (ecp_c2p_client_info != null) {
            return ecp_c2p_client_info.V();
        }
        L.d("PXCForCar", "supportScreenMirroring() clineInfo null");
        return true;
    }

    public boolean Y0() {
        if (BuildConfigBridge.getImpl().isFord()) {
            return false;
        }
        if (BuildConfigBridge.getImpl().isSdk() && !BuildConfigBridge.getImpl().getSdkSupportThirdApp()) {
            return false;
        }
        ECP_C2P_CLIENT_INFO ecp_c2p_client_info = this.f56891p;
        if (ecp_c2p_client_info == null) {
            return !BuildConfigBridge.getImpl().isNeutral();
        }
        if (ecp_c2p_client_info.V() || this.f56891p.X()) {
            return this.f56891p.X() || k0();
        }
        return false;
    }

    public boolean Z() {
        return this.N.get();
    }

    public boolean a0() {
        return L() == h1.SPLIT_SCREEN;
    }

    public boolean a1() {
        ECP_C2P_CLIENT_INFO ecp_c2p_client_info = this.f56891p;
        if (ecp_c2p_client_info != null) {
            return ecp_c2p_client_info.Y();
        }
        return false;
    }

    public boolean b0() {
        String strZ;
        ECP_C2P_CLIENT_INFO ecp_c2p_client_info = this.f56891p;
        if (ecp_c2p_client_info == null || (strZ = ecp_c2p_client_info.z()) == null) {
            return false;
        }
        return this.f56891p.n(strZ, "1.0.1");
    }

    public boolean c0() {
        return this.G == net.easyconn.carman.common.base.h.DA;
    }

    public boolean d0() {
        ECP_C2P_CLIENT_INFO ecp_c2p_client_info = this.f56891p;
        return ecp_c2p_client_info != null && ecp_c2p_client_info.y() == 2;
    }

    public boolean e0() {
        return this.G == net.easyconn.carman.common.base.h.FWNCC;
    }

    public void e1(String str) {
        L.d("PXCForCar", "switchEc2Background :" + str + " isDataReceiving: " + net.easyconn.carman.common.base.o0.I());
        e(new j4.g0(this.f57147e));
    }

    @Override // net.easyconn.carman.sdk_communication.z
    public void f() {
        if (this.f56892q > 0) {
            synchronized (this.f57145c) {
                try {
                    for (z0 z0Var : this.f57145c) {
                        if (z0Var.getId() == this.f56892q) {
                            if (!z0Var.isAlive()) {
                                break;
                            }
                            L.e("PXCForCar", "disconnect C2P connection!");
                            z0Var.c();
                            break;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void f1(String str) {
        L.d("PXCForCar", "switchEc2Front :" + str);
        if (!G() && !H() && !I()) {
            e(new j4.h0(this.f57147e));
            return;
        }
        if (this.f56891p == null) {
            L.e("PXCForCar", "skip switchEc2Front :" + str + " CLIENT_INFO is null");
            return;
        }
        L.w("PXCForCar", "skip switchEc2Front :" + str + " channel: " + this.f56891p.t());
    }

    public boolean g0() {
        boolean zDenyProjectionPermission;
        if (BuildConfigBridge.getImpl().isPipeSdk() && !BuildConfigBridge.getImpl().supportTrueMirrorMode()) {
            return false;
        }
        if (BuildConfigBridge.getImpl().isSdk() && BuildConfigBridge.getImpl().supportTrueMirrorMode()) {
            return true;
        }
        ECP_C2P_CLIENT_INFO ecp_c2p_client_info = this.f56891p;
        if (ecp_c2p_client_info != null && ecp_c2p_client_info.P() && BuildConfigBridge.getImpl().isPxcFloatMirror()) {
            zDenyProjectionPermission = MirrorUtils.denyProjectionPermission();
        } else {
            ECP_C2P_CLIENT_INFO ecp_c2p_client_info2 = this.f56891p;
            if (ecp_c2p_client_info2 == null || ecp_c2p_client_info2.y() != 2) {
                return false;
            }
            zDenyProjectionPermission = MirrorUtils.denyProjectionPermission();
        }
        return !zDenyProjectionPermission;
    }

    public void g1(String str) {
        L.d("PXCForCar", "switchEc2MainPage :" + str);
        e(j4.i0.a(this.f57147e));
    }

    public boolean h0() {
        if (n()) {
            return this.L;
        }
        return true;
    }

    public boolean i0() {
        ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM = M();
        if (ecp_c2p_client_infoM == null) {
            return false;
        }
        String strT = ecp_c2p_client_infoM.t();
        return SpUtil.getBoolean(net.easyconn.carman.common.base.x.a(), strT + FileUtils.FILE_EXTENSION_SEPARATOR + SPConstant.SP_IS_SHOW_JOVI_CARD, false);
    }

    public boolean j0() {
        return L() == h1.TRUE_MIRROR;
    }

    public boolean k0() {
        return this.G == net.easyconn.carman.common.base.h.NI;
    }

    public boolean l0() {
        if (!n()) {
            return false;
        }
        boolean z6 = this.f56897v;
        if (!z6 || !this.f56899x) {
            return z6;
        }
        boolean zIsBlueToothA2DPConnected = BluetoothUtil.isBlueToothA2DPConnected();
        if (!zIsBlueToothA2DPConnected) {
            this.O = System.currentTimeMillis();
        } else if (System.currentTimeMillis() - this.O < 1000) {
            return true;
        }
        return !zIsBlueToothA2DPConnected;
    }

    public boolean m0() {
        if (!n()) {
            return false;
        }
        boolean z6 = this.f56898w;
        if (!z6 || !this.f56899x) {
            return z6;
        }
        boolean zIsBlueToothA2DPConnected = BluetoothUtil.isBlueToothA2DPConnected();
        if (!zIsBlueToothA2DPConnected) {
            this.O = System.currentTimeMillis();
        } else if (System.currentTimeMillis() - this.O < 1000) {
            return true;
        }
        return !zIsBlueToothA2DPConnected;
    }

    public boolean n0() {
        return this.f56895t && n();
    }

    public boolean o0() {
        return this.f56896u && n();
    }

    public boolean p0() {
        return this.G == net.easyconn.carman.common.base.h.STANDARD;
    }

    public boolean q0() {
        ECP_C2P_CLIENT_INFO ecp_c2p_client_info;
        return n() && (ecp_c2p_client_info = this.f56891p) != null && ecp_c2p_client_info.L();
    }

    @Override // net.easyconn.carman.sdk_communication.z
    protected synchronized void s() {
        this.f57155m.P(true);
        super.s();
    }

    public boolean s0() {
        ECP_C2P_CLIENT_INFO ecp_c2p_client_info = this.f56891p;
        if (ecp_c2p_client_info != null) {
            return ecp_c2p_client_info.M();
        }
        return false;
    }

    @Override // net.easyconn.carman.sdk_communication.z
    public void t(long j7) {
        if (this.f56892q == j7) {
            this.f56891p = null;
            this.f56892q = -1L;
            this.f57155m.F0();
            L.d("PXCForCar", "clear client info!");
        }
    }

    public boolean t0() {
        ECP_C2P_CLIENT_INFO ecp_c2p_client_info = this.f56891p;
        if (ecp_c2p_client_info != null) {
            return ecp_c2p_client_info.N();
        }
        return false;
    }

    public String toString() {
        return "PXCForCar";
    }

    @Override // net.easyconn.carman.sdk_communication.z
    protected void u(boolean z6) {
        this.N.set(z6);
    }

    public boolean u0() {
        return f2.b.e().y() || (SpUtil.getSupportFunction(0) & 8388608) == 8388608;
    }

    @Override // net.easyconn.carman.sdk_communication.z
    protected synchronized void v() {
        this.f57155m.P(false);
        h0.k(this.f57147e).o().K(false);
        J();
        this.f56893r.i();
        A0();
        super.v();
    }

    public boolean v0() {
        ECP_C2P_CLIENT_INFO ecp_c2p_client_info = this.f56891p;
        if (ecp_c2p_client_info != null) {
            return ecp_c2p_client_info.S();
        }
        return false;
    }

    public boolean w0() {
        return L() == h1.VIRTUAL_MAP;
    }

    @Override // net.easyconn.carman.sdk_communication.z
    public void x() {
        A0();
        super.x();
    }

    public boolean y0(int i7, String str) {
        return false;
    }

    public void z0(j4.i iVar) {
        synchronized (this.f57144b) {
            try {
                ArrayList<x0> arrayList = new ArrayList();
                for (x0 x0Var : this.f57144b) {
                    if ((x0Var instanceof j4.i) && iVar.a() == ((j4.i) x0Var).a()) {
                        arrayList.add(x0Var);
                    }
                }
                for (x0 x0Var2 : arrayList) {
                    this.f57144b.remove(x0Var2);
                    x0Var2.onRemove();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
