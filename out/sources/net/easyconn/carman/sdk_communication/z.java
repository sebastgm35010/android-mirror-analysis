package net.easyconn.carman.sdk_communication;

import android.content.Context;
import android.util.SparseArray;
import androidx.work.WorkRequest;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public abstract class z {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int f57141n = 100;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int f57142o = 1000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f57143a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Context f57147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected InetAddress f57148f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected InetAddress f57149g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected v0 f57150h;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public q f57155m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final LinkedBlockingQueue f57144b = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final Collection f57145c = Collections.synchronizedCollection(new ArrayList());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SparseArray f57146d = new SparseArray();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private p0 f57151i = new p0();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Collection f57152j = Collections.synchronizedCollection(new ArrayList());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Collection f57153k = Collections.synchronizedCollection(new ArrayList());

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Collection f57154l = Collections.synchronizedCollection(new ArrayList());

    public z(Context context, String str, q qVar) {
        this.f57143a = str;
        this.f57147e = context;
        this.f57155m = qVar;
        w(new l4.d(qVar));
        w(new h4.o(this, qVar));
        this.f57151i.e(this);
    }

    public static boolean p(b bVar, b bVar2) {
        if (bVar == null || bVar.k()) {
            return true;
        }
        return bVar.l(bVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(b bVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f57150h.e();
        try {
            this.f57150h.join(WorkRequest.MIN_BACKOFF_MILLIS);
            Thread.sleep(1000L);
            v0 v0Var = new v0(this.f57147e, bVar, this.f57144b, this);
            this.f57150h = v0Var;
            v0Var.start();
            s();
            L.d(this.f57143a, "start new " + this.f57150h.getName() + " cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Exception e7) {
            L.e(this.f57143a, e7);
        }
    }

    public void A(u0 u0Var) {
        this.f57152j.remove(u0Var);
    }

    public void B(Class... clsArr) {
        synchronized (this.f57144b) {
            try {
                ArrayList<x0> arrayList = new ArrayList();
                for (x0 x0Var : this.f57144b) {
                    for (Class cls : clsArr) {
                        if (x0Var.getClass() == cls) {
                            arrayList.add(x0Var);
                        }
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

    public synchronized int C(final b bVar) {
        v0 v0Var = this.f57150h;
        if (v0Var != null && !v0Var.c()) {
            if (this.f57150h.d(bVar)) {
                net.easyconn.carman.j.i().f(new Runnable() { // from class: net.easyconn.carman.sdk_communication.y
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f57139b.q(bVar);
                    }
                });
                return 2;
            }
            L.e(this.f57143a, "close socket because not same client address");
            return -1;
        }
        v0 v0Var2 = new v0(this.f57147e, bVar, this.f57144b, this);
        this.f57150h = v0Var2;
        v0Var2.start();
        L.d(this.f57143a, "start new " + this.f57150h.getName() + ", id:" + this.f57150h.getId());
        return 1;
    }

    public void b(u0 u0Var) {
        if (this.f57154l.contains(u0Var)) {
            return;
        }
        this.f57154l.add(u0Var);
    }

    public void c(z0 z0Var) {
        if (this.f57145c.contains(z0Var)) {
            return;
        }
        synchronized (this.f57145c) {
            this.f57145c.add(z0Var);
        }
    }

    public void d(u0 u0Var) {
        if (this.f57152j.contains(u0Var)) {
            return;
        }
        this.f57152j.add(u0Var);
    }

    public boolean e(x0 x0Var) {
        BuildConfigBridge.getImpl().isMotoOrEasyRide();
        try {
            int size = this.f57144b.size();
            boolean z6 = true;
            if (n() && size < f57142o) {
                this.f57144b.put(x0Var);
                if (size > f57141n) {
                    L.e(this.f57143a, "Queue size big:" + size);
                    q qVar = this.f57155m;
                    if (qVar != null) {
                        qVar.i();
                    }
                }
                return true;
            }
            if (size >= f57142o) {
                L.e(this.f57143a, "Queue size too big!:" + size);
                v0 v0Var = this.f57150h;
                if (v0Var != null) {
                    v0Var.e();
                }
                q qVar2 = this.f57155m;
                if (qVar2 != null) {
                    qVar2.c();
                }
            } else {
                String str = this.f57143a;
                StringBuilder sb = new StringBuilder();
                sb.append("connection disconnected! ");
                sb.append(this.f57145c.isEmpty());
                sb.append(" or ");
                v0 v0Var2 = this.f57150h;
                if (v0Var2 != null && !v0Var2.c()) {
                    z6 = false;
                }
                sb.append(z6);
                sb.append(", cmd:");
                sb.append(x0Var);
                L.d(str, sb.toString());
            }
            return false;
        } catch (Exception e7) {
            L.e(this.f57143a, e7);
        }
    }

    public void f() {
    }

    public void g() {
    }

    public SparseArray h() {
        return this.f57146d;
    }

    public p0 i() {
        return this.f57151i;
    }

    public int j() {
        return 2;
    }

    public InetAddress k() {
        return this.f57149g;
    }

    public String l() {
        InetAddress inetAddress = this.f57149g;
        return (inetAddress == null || inetAddress.getHostAddress() == null) ? "" : this.f57149g.getHostAddress();
    }

    public long m() {
        v0 v0Var = this.f57150h;
        if (v0Var != null) {
            return v0Var.getId();
        }
        return -1L;
    }

    public boolean n() {
        v0 v0Var = this.f57150h;
        return (v0Var == null || v0Var.c()) ? false : true;
    }

    public boolean o(b bVar) {
        synchronized (this.f57145c) {
            try {
                if (this.f57145c.isEmpty()) {
                    return true;
                }
                return ((z0) this.f57145c.iterator().next()).b(bVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected void r() {
        L.d(this.f57143a, "onDisconnectBeforeSetFlag ,cnt:" + this.f57153k.size());
        synchronized (this.f57153k) {
            try {
                ArrayList arrayList = new ArrayList();
                for (u0 u0Var : this.f57153k) {
                    u0Var.run();
                    if (u0Var.a()) {
                        arrayList.add(u0Var);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    this.f57153k.remove((u0) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected void s() {
        L.d(this.f57143a, "onConnect ,cnt:" + this.f57154l.size());
        synchronized (this.f57154l) {
            try {
                ArrayList arrayList = new ArrayList();
                for (u0 u0Var : this.f57154l) {
                    try {
                        u0Var.run();
                    } catch (Throwable th) {
                        L.e(this.f57143a, th);
                    }
                    if (u0Var.a()) {
                        arrayList.add(u0Var);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    this.f57154l.remove((u0) it.next());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void t(long j7) {
    }

    protected void u(boolean z6) {
    }

    protected void v() {
        L.d(this.f57143a, "onDisconnect ,cnt:" + this.f57152j.size());
        synchronized (this.f57152j) {
            try {
                ArrayList arrayList = new ArrayList();
                for (u0 u0Var : this.f57152j) {
                    u0Var.run();
                    if (u0Var.a()) {
                        arrayList.add(u0Var);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    this.f57152j.remove((u0) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void w(t0 t0Var) {
        if (t0Var != null) {
            this.f57146d.append(t0Var.a(), t0Var);
        }
    }

    public synchronized void x() {
        try {
            L.d(this.f57143a, "release");
            v0 v0Var = this.f57150h;
            if (v0Var != null) {
                v0Var.e();
                this.f57150h = null;
            }
            synchronized (this.f57145c) {
                try {
                    Iterator it = this.f57145c.iterator();
                    while (it.hasNext()) {
                        ((z0) it.next()).c();
                    }
                    this.f57145c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f57149g = null;
            this.f57148f = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void y(u0 u0Var) {
        this.f57154l.remove(u0Var);
    }

    public void z(z0 z0Var) {
        synchronized (this.f57145c) {
            this.f57145c.remove(z0Var);
        }
    }
}
