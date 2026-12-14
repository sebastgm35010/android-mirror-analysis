package net.easyconn.carman.sdk_communication;

import android.content.Context;
import android.os.Process;
import com.google.android.exoplayer2.PlaybackException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
class v0 extends Thread {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f57097b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private AtomicBoolean f57098f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private net.easyconn.carman.sdk_communication.b f57099g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private Context f57100h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private z f57101i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final LinkedBlockingQueue f57102j0;

    class a extends x0 {
        a(Context context) {
            super(context);
        }

        @Override // net.easyconn.carman.sdk_communication.x0
        public int getCMD() {
            return 0;
        }

        @Override // net.easyconn.carman.sdk_communication.x0
        public int onResponse() {
            if (this.mCmdResp.e() != -2147483632) {
                L.e(x0.TAG, v0.this.getName() + " toast mSendUnSupport 0x" + Integer.toHexString(this.mCmdResp.e()));
            }
            return super.onResponse();
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f57104a;

        static {
            int[] iArr = new int[a1.values().length];
            f57104a = iArr;
            try {
                iArr[a1.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    v0(Context context, net.easyconn.carman.sdk_communication.b bVar, LinkedBlockingQueue linkedBlockingQueue, z zVar) {
        super(zVar.f57143a + "-P2C");
        this.f57098f0 = new AtomicBoolean(false);
        this.f57097b = zVar.f57143a + "-P2C";
        this.f57100h0 = context;
        this.f57102j0 = linkedBlockingQueue;
        this.f57101i0 = zVar;
        this.f57099g0 = bVar;
        bVar.r(a());
        setUncaughtExceptionHandler(net.easyconn.carman.j.f55522j);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0024  */
    private int a() {
        r4.b bVarD;
        int i7;
        int i8;
        z zVar = this.f57101i0;
        if (zVar instanceof b0) {
            ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM = ((b0) zVar).M();
            if (ecp_c2p_client_infoM != null) {
                i7 = ecp_c2p_client_infoM.D();
            } else {
                i7 = -1;
            }
        } else if (!(zVar instanceof e0) || (bVarD = ((e0) zVar).D()) == null) {
            i7 = -1;
        } else {
            i7 = bVarD.i();
        }
        L.d(this.f57097b, "socketTimeoutPeriodWifi = " + i7);
        if (i7 > 0) {
            i8 = i7 * 1000;
        } else {
            this.f57099g0.i();
            L.d(this.f57097b, "soTimeoutObj = " + ((Object) null));
            i8 = net.easyconn.carman.sdk_communication.b.m(this.f57099g0.c()) ? PlaybackException.ERROR_CODE_DRM_UNSPECIFIED : 9000;
        }
        L.d(this.f57097b, "timeout = " + i8);
        return i8;
    }

    private boolean b(x0 x0Var, InputStream inputStream) {
        Runnable responseRunnable;
        if (x0Var.getResponseProcessType() == x0.a.None) {
            return true;
        }
        a1 a1VarWaitResponse = x0Var.waitResponse(inputStream);
        if (b.f57104a[a1VarWaitResponse.ordinal()] != 1) {
            L.panic(this.f57097b, null, "read error:" + a1VarWaitResponse);
            return false;
        }
        int responseCmdType = x0Var.getResponseCmdType();
        if (responseCmdType == x0Var.getCMD() + 1) {
            if (x0Var.getResponseProcessType() == x0.a.SyncExecute) {
                x0Var.onResponse();
            } else if (x0Var.getResponseProcessType() == x0.a.AsyncExecute && (responseRunnable = x0Var.getResponseRunnable()) != null) {
                net.easyconn.carman.j.i().f(responseRunnable);
            }
        } else if (responseCmdType == -2147483632) {
            x0Var.unsupported();
        } else {
            if (responseCmdType != -2147483616) {
                L.panic(this.f57097b, null, x0Var + " receive error status " + a1VarWaitResponse + " reply CMD:0x" + Integer.toHexString(responseCmdType));
                return false;
            }
            x0Var.onResponseError();
        }
        return true;
    }

    public boolean c() {
        return this.f57098f0.get();
    }

    public boolean d(net.easyconn.carman.sdk_communication.b bVar) {
        boolean zP = z.p(this.f57099g0, bVar);
        if (!zP) {
            L.e(this.f57097b, this.f57099g0 + "!=" + bVar);
        }
        return zP;
    }

    public void e() {
        boolean z6 = this.f57098f0.get();
        this.f57098f0.set(true);
        this.f57099g0.b();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!z6 && this.f57102j0.isEmpty()) {
                this.f57102j0.put(new y0(this.f57100h0));
            }
            L.d(this.f57097b, "quit cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        x0 x0Var;
        L.d(this.f57097b, String.format("[%s, %s] -> run() timeout:%s", Integer.valueOf(Process.myTid()), getName(), Integer.valueOf(this.f57099g0.h())));
        try {
            try {
                l4.e eVar = new l4.e(this.f57100h0);
                OutputStream outputStreamG = this.f57099g0.g();
                InputStream inputStreamE = this.f57099g0.e();
                a aVar = new a(this.f57100h0);
                StringBuilder sb = new StringBuilder();
                loop0: while (true) {
                    int i7 = 0;
                    while (true) {
                        if (this.f57098f0.get()) {
                            break loop0;
                        }
                        sb.setLength(0);
                        try {
                            x0Var = (x0) this.f57102j0.poll(this.f57101i0.j(), TimeUnit.SECONDS);
                            if (x0Var != null) {
                                break;
                            }
                            if (this.f57101i0 instanceof e0) {
                                L.v(this.f57097b, "MCU Lite not send p2c heartbeat");
                            } else {
                                int i8 = i7 + 1;
                                if (i7 % 7 != 0) {
                                    eVar.sendCmd(outputStreamG);
                                    a1 a1VarWaitResponse = eVar.waitResponse(inputStreamE);
                                    L.v(this.f57097b, "send >>>>>>>>> heartBeat " + i8 + " resp <<<<<<<<< " + a1VarWaitResponse);
                                    if (a1VarWaitResponse == a1.TimeOut) {
                                        throw new SocketTimeoutException("receive :" + a1VarWaitResponse);
                                    }
                                    if (a1VarWaitResponse != a1.OK) {
                                        throw new SocketException("receive :" + a1VarWaitResponse);
                                    }
                                } else {
                                    aVar.sendCmd(outputStreamG);
                                    a1 a1VarWaitResponse2 = aVar.waitResponse(inputStreamE);
                                    L.v(this.f57097b, "send >>>>>>>>> unSupport resp <<<<<<<<< " + a1VarWaitResponse2);
                                    if (a1VarWaitResponse2 == a1.OK) {
                                        aVar.onResponse();
                                    }
                                }
                                i7 = i8;
                            }
                        } catch (Throwable th) {
                            th = th;
                            x0Var = null;
                        }
                    }
                    try {
                        if (x0Var.getCMD() != -1) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            int iSendCmd = x0Var.sendCmd(outputStreamG);
                            sb.append("process >>>>>>>>>>>>>>>>>:");
                            sb.append(x0Var);
                            if (x0Var.getResponseProcessType() != x0.a.None && !b(x0Var, inputStreamE)) {
                                sb.append(" waitResponse ERROR >>>");
                                L.e(this.f57097b, sb.toString());
                                break;
                            }
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            sb.append(" rst:");
                            sb.append(iSendCmd);
                            sb.append(" queue size:");
                            sb.append(this.f57102j0.size());
                            sb.append(" cost ");
                            sb.append(jCurrentTimeMillis2);
                            if (jCurrentTimeMillis2 > 60) {
                                L.e(this.f57097b, sb.toString());
                            } else {
                                L.v(this.f57097b, sb.toString());
                            }
                        } else {
                            L.e(this.f57097b, "ECP_INTERRUPT_CMD ");
                            break;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        L.panic(this.f57097b, th, null);
                        if (x0Var != null) {
                            x0Var.onError(th);
                        }
                    }
                }
                this.f57101i0.r();
                this.f57098f0.set(true);
                L.d(this.f57097b, "exit thread and close socket:" + this.f57099g0);
                net.easyconn.carman.sdk_communication.b bVar = this.f57099g0;
                if (bVar != null) {
                    bVar.b();
                }
                z zVar = this.f57101i0;
                if ((zVar instanceof b0) || (zVar instanceof e0)) {
                    zVar.f();
                }
                this.f57101i0.v();
                LinkedBlockingQueue linkedBlockingQueue = this.f57102j0;
                if (linkedBlockingQueue != null) {
                    synchronized (linkedBlockingQueue) {
                        while (!this.f57102j0.isEmpty()) {
                            try {
                                x0 x0Var2 = (x0) this.f57102j0.poll();
                                if (x0Var2 != null) {
                                    x0Var2.onRemove();
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                }
                z zVar2 = this.f57101i0;
                if (!(zVar2 instanceof b0) && !(zVar2 instanceof e0)) {
                    return;
                }
            } catch (IOException e7) {
                L.panic(this.f57097b, e7, null);
                this.f57101i0.r();
                this.f57098f0.set(true);
                L.d(this.f57097b, "exit thread and close socket:" + this.f57099g0);
                net.easyconn.carman.sdk_communication.b bVar2 = this.f57099g0;
                if (bVar2 != null) {
                    bVar2.b();
                }
                z zVar3 = this.f57101i0;
                if ((zVar3 instanceof b0) || (zVar3 instanceof e0)) {
                    zVar3.f();
                }
                this.f57101i0.v();
                LinkedBlockingQueue linkedBlockingQueue2 = this.f57102j0;
                if (linkedBlockingQueue2 != null) {
                    synchronized (linkedBlockingQueue2) {
                        while (!this.f57102j0.isEmpty()) {
                            try {
                                x0 x0Var3 = (x0) this.f57102j0.poll();
                                if (x0Var3 != null) {
                                    x0Var3.onRemove();
                                }
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                    }
                }
                z zVar4 = this.f57101i0;
                if (!(zVar4 instanceof b0) && !(zVar4 instanceof e0)) {
                    return;
                }
            }
            net.easyconn.carman.common.base.o0.z().M0();
        } catch (Throwable th5) {
            this.f57101i0.r();
            this.f57098f0.set(true);
            L.d(this.f57097b, "exit thread and close socket:" + this.f57099g0);
            net.easyconn.carman.sdk_communication.b bVar3 = this.f57099g0;
            if (bVar3 != null) {
                bVar3.b();
            }
            z zVar5 = this.f57101i0;
            if ((zVar5 instanceof b0) || (zVar5 instanceof e0)) {
                zVar5.f();
            }
            this.f57101i0.v();
            LinkedBlockingQueue linkedBlockingQueue3 = this.f57102j0;
            if (linkedBlockingQueue3 != null) {
                synchronized (linkedBlockingQueue3) {
                    while (!this.f57102j0.isEmpty()) {
                        try {
                            x0 x0Var4 = (x0) this.f57102j0.poll();
                            if (x0Var4 != null) {
                                x0Var4.onRemove();
                            }
                        } catch (Throwable th6) {
                            throw th6;
                        }
                    }
                }
            }
            z zVar6 = this.f57101i0;
            if ((zVar6 instanceof b0) || (zVar6 instanceof e0)) {
                net.easyconn.carman.common.base.o0.z().M0();
            }
            throw th5;
        }
    }
}
