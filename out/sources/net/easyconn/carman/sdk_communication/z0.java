package net.easyconn.carman.sdk_communication;

import android.content.Context;
import android.os.Process;
import android.util.SparseArray;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class z0 extends Thread {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f57156b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private AtomicBoolean f57157f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private b f57158g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private SparseArray f57159h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private Context f57160i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private j4.j0 f57161j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private l4.c f57162k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private l4.a f57163l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private l4.b f57164m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private z f57165n0;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f57166a;

        static {
            int[] iArr = new int[a1.values().length];
            f57166a = iArr;
            try {
                iArr[a1.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f57166a[a1.TimeOut.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    z0(Context context, b bVar, z zVar) {
        super(zVar.f57143a + "-C2P");
        this.f57157f0 = new AtomicBoolean(false);
        this.f57156b = zVar.f57143a + "-C2P";
        this.f57158g0 = bVar;
        this.f57165n0 = zVar;
        this.f57159h0 = zVar.h();
        this.f57160i0 = context;
        this.f57161j0 = new j4.j0(context);
        this.f57162k0 = new l4.c(context);
        this.f57163l0 = new l4.a(context);
        this.f57164m0 = new l4.b(this.f57160i0);
        setUncaughtExceptionHandler(net.easyconn.carman.j.f55522j);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x012e A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:51:0x0135 A[DONT_GENERATE, DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0137 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:53:0x013d A[DONT_GENERATE] */
    private boolean a(i iVar, InputStream inputStream, OutputStream outputStream) {
        int iD;
        String str;
        long jCurrentTimeMillis;
        Throwable thB;
        int iE = iVar.e();
        if (iE % 2 != 0) {
            L.panic(this.f57156b, null, "drop cmd 0x" + Integer.toHexString(iE));
            return false;
        }
        if (this.f57160i0 == null) {
            this.f57160i0 = net.easyconn.carman.common.base.x.a();
            L.e(this.f57156b, "mContext is null, reset mContext = " + net.easyconn.carman.common.base.x.a());
        }
        t0 t0Var = (t0) this.f57159h0.get(iE);
        if (t0Var == null) {
            try {
                this.f57161j0.sendCmd(outputStream);
                L.w(this.f57156b, "send unsupported cmd:0x" + Integer.toHexString(iE));
                return true;
            } catch (Exception e7) {
                L.panic(this.f57156b, e7, null);
                return false;
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        try {
            t0Var.f57078b.lock();
            t0Var.e(this.f57160i0, iVar, outputStream);
            try {
                iD = t0Var.d();
                thB = null;
            } catch (Throwable th) {
                L.panic(this.f57156b, th, null);
                thB = th;
                iD = -1;
            }
            if (iD != 0) {
                try {
                    if (t0Var.f()) {
                        try {
                            if (iD == -2147483644) {
                                this.f57163l0.sendCmd(outputStream);
                            } else if (iD == -2147483643) {
                                this.f57164m0.sendCmd(outputStream);
                            } else {
                                if (thB == null) {
                                    thB = t0Var.b();
                                }
                                this.f57162k0.a(iD, thB);
                                this.f57162k0.sendCmd(outputStream);
                            }
                        } catch (IOException e8) {
                            L.panic(this.f57156b, e8, null);
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        L.panic(this.f57156b, th, null);
                        t0Var.f57078b.unlock();
                        jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                        str = "receive <<<<<<<<<<<<<<<<<:" + t0Var + " rst 0x" + Integer.toHexString(iD) + " cost " + jCurrentTimeMillis;
                        if (jCurrentTimeMillis > 30) {
                            return false;
                        }
                    } finally {
                        t0Var.f57078b.unlock();
                        long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                        str = "receive <<<<<<<<<<<<<<<<<:" + t0Var + " rst 0x" + Integer.toHexString(iD) + " cost " + jCurrentTimeMillis3;
                        if (jCurrentTimeMillis3 > 30) {
                            L.e(this.f57156b, str);
                        } else if (iD == 1879048192) {
                            L.v(this.f57156b, str);
                        } else {
                            L.cd(this.f57156b, str);
                        }
                    }
                }
            }
            t0Var.f57078b.unlock();
            long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis2;
            String str2 = "receive <<<<<<<<<<<<<<<<<:" + t0Var + " rst 0x" + Integer.toHexString(iD) + " cost " + jCurrentTimeMillis4;
            if (jCurrentTimeMillis4 > 30) {
                L.e(this.f57156b, str2);
            } else if (iD == 1879048192) {
                L.v(this.f57156b, str2);
            } else {
                L.cd(this.f57156b, str2);
            }
            return true;
        } catch (Throwable th3) {
            th = th3;
            iD = -1;
            L.panic(this.f57156b, th, null);
            t0Var.f57078b.unlock();
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            str = "receive <<<<<<<<<<<<<<<<<:" + t0Var + " rst 0x" + Integer.toHexString(iD) + " cost " + jCurrentTimeMillis;
            if (jCurrentTimeMillis > 30) {
                return false;
            }
        }
    }

    public boolean b(b bVar) {
        boolean zP = z.p(this.f57158g0, bVar);
        if (!zP) {
            L.e(this.f57156b, this.f57158g0 + "!=" + bVar);
        }
        return zP;
    }

    public void c() {
        L.ps(this.f57156b, "quit and close socket:" + this.f57158g0 + " id: " + getId());
        this.f57165n0.u(false);
        this.f57157f0.set(true);
        b bVar = this.f57158g0;
        if (bVar != null) {
            bVar.b();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        z zVar;
        L.d(this.f57156b, String.format("[%s, %s] -> run() timeout:%s", Integer.valueOf(Process.myTid()), getName(), Integer.valueOf(this.f57158g0.h())));
        this.f57157f0.set(false);
        this.f57165n0.u(true);
        try {
            try {
                InputStream inputStreamE = this.f57158g0.e();
                OutputStream outputStreamG = this.f57158g0.g();
                i iVar = new i();
                iVar.l(inputStreamE);
                while (!this.f57157f0.get()) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        a1 a1VarH = iVar.h();
                        int i7 = a.f57166a[a1VarH.ordinal()];
                        if (i7 != 1) {
                            if (i7 != 2) {
                                L.panic(this.f57156b, null, "read error:" + a1VarH + ",cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                                this.f57165n0.z(this);
                                c();
                                this.f57165n0.t(getId());
                                z zVar2 = this.f57165n0;
                                if (zVar2 instanceof e0) {
                                    zVar2.g();
                                    return;
                                }
                                return;
                            }
                            L.panic(this.f57156b, null, "read :" + a1VarH + ",cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                            this.f57165n0.z(this);
                            c();
                            this.f57165n0.t(getId());
                            z zVar3 = this.f57165n0;
                            if (zVar3 instanceof e0) {
                                zVar3.g();
                                return;
                            }
                            return;
                        }
                        if (!a(iVar, inputStreamE, outputStreamG)) {
                            this.f57165n0.z(this);
                            c();
                            this.f57165n0.t(getId());
                            z zVar4 = this.f57165n0;
                            if (zVar4 instanceof e0) {
                                zVar4.g();
                                return;
                            }
                            return;
                        }
                    } catch (Throwable th) {
                        L.panic(this.f57156b, th, null);
                    }
                }
                this.f57165n0.z(this);
                c();
                this.f57165n0.t(getId());
                zVar = this.f57165n0;
                if (!(zVar instanceof e0)) {
                    return;
                }
            } catch (IOException e7) {
                L.panic(this.f57156b, e7, null);
                this.f57165n0.z(this);
                c();
                this.f57165n0.t(getId());
                zVar = this.f57165n0;
                if (!(zVar instanceof e0)) {
                    return;
                }
            }
            zVar.g();
        } catch (Throwable th2) {
            this.f57165n0.z(this);
            c();
            this.f57165n0.t(getId());
            z zVar5 = this.f57165n0;
            if (zVar5 instanceof e0) {
                zVar5.g();
            }
            throw th2;
        }
    }
}
