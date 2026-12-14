package m1;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.libraries.navigation.internal.zi.q;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import java.util.UUID;
import net.easyconn.carman.bluetooth.bean.IDevice;
import net.easyconn.carman.bridge.BleBridge;
import net.easyconn.carman.utils.GsonUtils;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public class a {
    private static a D;
    private Handler A;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Handler f53476f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Handler f53482l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Handler f53486p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Handler f53489s;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Handler f53493w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f53471a = new g(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f53472b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f53473c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f53474d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f53475e = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f53477g = 14400000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Runnable f53478h = new RunnableC0264a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f53479i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f53480j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f53481k = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f53483m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Runnable f53484n = new b();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f53485o = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f53487q = 183300;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Runnable f53488r = new c();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f53490t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Runnable f53491u = new d();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final List f53492v = new ArrayList();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f53494x = 600000;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Runnable f53495y = new e();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f53496z = false;
    private int B = 0;
    private Runnable C = new f();

    /* JADX INFO: renamed from: m1.a$a, reason: collision with other inner class name */
    class RunnableC0264a implements Runnable {
        RunnableC0264a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.M();
            a.this.f53476f.postDelayed(a.this.f53478h, a.this.f53477g);
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.M();
            a.p(a.this);
            L.d("BleDataController", "weatherSendTimes == " + a.this.f53483m);
            if (a.this.f53483m < 3) {
                a.this.f53482l.postDelayed(this, 2000L);
            } else {
                a.this.f53481k = true;
                a.this.f53482l.removeCallbacks(this);
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.J();
            a.this.f53486p.postDelayed(this, a.this.f53487q);
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.J();
            a.c(a.this);
            L.d("BleDataController", "syncTims == " + a.this.f53490t);
            if (a.this.f53490t < 3) {
                a.this.f53489s.postDelayed(this, 2000L);
            } else {
                a.this.f53479i = true;
                a.this.f53489s.removeCallbacks(this);
            }
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.H(false);
            a.this.f53493w.postDelayed(this, a.this.f53494x);
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.H(true);
            a.j(a.this);
            L.d("BleDataController", "sentAltTimes == " + a.this.B);
            if (a.this.B < 3) {
                a.this.A.postDelayed(this, 2000L);
            } else {
                a.this.f53480j = true;
                a.this.A.removeCallbacks(this);
            }
        }
    }

    public a() {
        o1.a.g(false);
    }

    public static a C() {
        if (D == null) {
            synchronized (a.class) {
                try {
                    if (D == null) {
                        D = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return D;
    }

    private boolean D() {
        UUID uuid;
        IDevice iDeviceE0 = k1.b.c0().e0();
        L.d("BleDataController", "needCompatible  device == " + iDeviceE0);
        return TextUtils.equals((iDeviceE0 == null || (uuid = iDeviceE0.f53953h0) == null) ? null : uuid.toString(), "0000ffd1-0000-1000-8000-00805f9b34fb");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(boolean z6) {
        BleBridge.getImpl().sendAltitude(z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J() {
        L.d("BleDataController", "sendSyncTime() ");
        new o1.c(System.currentTimeMillis() + ((long) TimeZone.getDefault().getRawOffset()));
    }

    private void K() {
        if (this.f53490t > 0) {
            return;
        }
        if (this.f53489s == null) {
            this.f53489s = new Handler(Looper.getMainLooper());
        }
        this.f53489s.post(this.f53491u);
    }

    private void L() {
        if (this.f53483m > 0) {
            return;
        }
        if (this.f53482l == null) {
            this.f53482l = new Handler(Looper.getMainLooper());
        }
        this.f53482l.post(this.f53484n);
    }

    private void N() {
        if (this.f53475e) {
            return;
        }
        if (this.f53476f == null) {
            this.f53476f = new Handler(Looper.getMainLooper());
        }
        this.f53475e = true;
        this.f53476f.postDelayed(this.f53478h, this.f53477g);
    }

    static /* synthetic */ int c(a aVar) {
        int i7 = aVar.f53490t;
        aVar.f53490t = i7 + 1;
        return i7;
    }

    static /* synthetic */ int j(a aVar) {
        int i7 = aVar.B;
        aVar.B = i7 + 1;
        return i7;
    }

    static /* synthetic */ int p(a aVar) {
        int i7 = aVar.f53483m;
        aVar.f53483m = i7 + 1;
        return i7;
    }

    private void v() {
        L.d("BleDataController", "closeNotify()");
        k1.b.c0().E0(false);
    }

    public void A(HashMap map) {
        Iterator it = this.f53474d.iterator();
        if (it.hasNext()) {
            q.a(it.next());
            throw null;
        }
    }

    public void B() {
        if (!D()) {
            M();
            return;
        }
        int i7 = this.f53473c;
        if (i7 <= 1) {
            int i8 = i7 + 1;
            this.f53473c = i8;
            if (i8 == 2) {
                v();
            }
        }
        if (this.f53481k) {
            return;
        }
        L();
        N();
    }

    public void E(String str) {
        List list = this.f53474d;
        if (list == null) {
            L.e("BleDataController", "listeners = null");
            return;
        }
        Iterator it = list.iterator();
        if (it.hasNext()) {
            q.a(it.next());
            throw null;
        }
    }

    public void F() {
        List list = this.f53474d;
        if (list == null) {
            L.e("BleDataController", "listeners = null");
            return;
        }
        Iterator it = list.iterator();
        if (it.hasNext()) {
            q.a(it.next());
            throw null;
        }
    }

    void G(List list) {
        new Gson();
        if (list != null) {
            this.f53492v.addAll(list);
        }
        if (this.f53492v.size() <= 0) {
            return;
        }
        List list2 = this.f53492v;
        q.a(list2.get(list2.size() - 1));
        throw null;
    }

    void I() {
        BleBridge.getImpl().sendLocation();
    }

    void M() {
        BleBridge.getImpl().sendWeatherLive();
    }

    public void O(boolean z6, String str) {
        List list = this.f53474d;
        if (list == null) {
            L.e("BleDataController", "listeners = null");
            return;
        }
        Iterator it = list.iterator();
        if (it.hasNext()) {
            q.a(it.next());
            throw null;
        }
    }

    public void w() {
        if (D()) {
            return;
        }
        H(false);
    }

    public void x(String str) {
        G(GsonUtils.parseArray(str, l1.a.class));
    }

    public void y() {
        I();
    }

    public void z() {
        if (!D()) {
            J();
        } else {
            if (this.f53479i) {
                return;
            }
            K();
        }
    }

    private static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f53503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f53504b;

        private g() {
            this.f53503a = false;
            this.f53504b = false;
        }

        /* synthetic */ g(RunnableC0264a runnableC0264a) {
            this();
        }
    }
}
