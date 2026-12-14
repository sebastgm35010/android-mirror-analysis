package net.easyconn.carman.common.base;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.io.IOException;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.WeakReferenceHandler;

/* JADX INFO: loaded from: classes7.dex */
class w extends l0 {
    private HandlerThread C0;
    private Handler D0;
    private int E0;
    private final q4.a F0;
    private long G0;
    private long H0;

    private class a extends WeakReferenceHandler {
        a(w wVar, Looper looper) {
            super(wVar, looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            L.v("MCUMediaProjectServerDataExecuteThread", "rv data count: " + w.this.E0);
            if (w.this.E0 < 15) {
                w.I(w.this);
                sendEmptyMessageDelayed(0, 1000L);
            } else {
                L.e("MCUMediaProjectServerDataExecuteThread", "mcu rv data write timeout");
                w.this.u();
                o0.z().h0();
            }
        }
    }

    w(net.easyconn.carman.sdk_communication.b bVar) {
        super(bVar);
        this.E0 = 0;
        M();
        HandlerThread handlerThread = new HandlerThread("MCU-RV-Data", 10);
        this.C0 = handlerThread;
        handlerThread.start();
        this.D0 = new a(this, this.C0.getLooper());
        q4.a aVar = new q4.a();
        this.F0 = aVar;
        aVar.e(this.f54349k0);
    }

    static /* synthetic */ int I(w wVar) {
        int i7 = wVar.E0;
        wVar.E0 = i7 + 1;
        return i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J() {
        this.f54352n0.X(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K() {
        this.f54352n0.X(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L() {
        while (!n()) {
            try {
                this.E0 = 0;
                int i7 = this.f54350l0.read();
                this.f54356r0.set(i7);
                L.v("MCUMediaProjectServerDataExecuteThread", "receive ackFrames is: " + this.f54356r0.get());
                Thread.sleep(50L);
                synchronized (this.f54357s0) {
                    try {
                        this.f54357s0.notifyAll();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i7 < 0) {
                    L.d("MCUMediaProjectServerDataExecuteThread", "quit when reached the end of the stream");
                    u();
                }
            } catch (Throwable th2) {
                L.e("MCUMediaProjectServerDataExecuteThread", th2);
                return;
            }
        }
    }

    private void M() {
        Handler handler = this.D0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.D0 = null;
        }
        HandlerThread handlerThread = this.C0;
        if (handlerThread != null) {
            handlerThread.quit();
            this.C0 = null;
        }
    }

    private boolean O(StringBuilder sb) throws IOException {
        s sVarI = s.i();
        byte[] bArrG = sVarI.g();
        byte[] bArrL = sVarI.l();
        byte[] bArrH = sVarI.h();
        if (bArrG != null) {
            sb.append(String.format("type(%s), length(%s),", (byte) 2, Integer.valueOf(bArrG.length)));
            this.F0.c((byte) 2);
            this.F0.b(bArrG);
            this.F0.f();
            sVarI.u(null);
            return true;
        }
        if (bArrL != null) {
            sb.append(String.format("type(%s), length(%s),", (byte) 1, Integer.valueOf(bArrL.length)));
            this.F0.c((byte) 1);
            this.F0.b(bArrL);
            this.F0.f();
            sVarI.x(null);
            return true;
        }
        if (bArrH == null) {
            return false;
        }
        sb.append(String.format("type(%s), length(%s),", (byte) 0, Integer.valueOf(bArrH.length)));
        this.F0.c((byte) 0);
        this.F0.b(bArrH);
        this.F0.f();
        return true;
    }

    public synchronized void N() {
        s.i().s();
    }

    @Override // net.easyconn.carman.common.base.l0
    public Integer h() {
        return 0;
    }

    @Override // net.easyconn.carman.common.base.l0, java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            l lVarE = s.i().e();
            if (lVarE == null) {
                L.e("MCUMediaProjectServerDataExecuteThread", "MCUDataConfig is null");
                u();
                return;
            }
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.base.t
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54684b.K();
                }
            });
            this.D0.sendEmptyMessageDelayed(0, 1000L);
            Thread thread = new Thread(new Runnable() { // from class: net.easyconn.carman.common.base.u
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54689b.L();
                }
            });
            thread.setName("MCU-RV-Data-Receive");
            thread.start();
            int i7 = 0;
            while (!n()) {
                if (this.f54356r0.get() <= 0) {
                    synchronized (this.f54357s0) {
                        L.d("MCUMediaProjectServerDataExecuteThread", "mMutex wait() begin");
                        this.f54357s0.wait();
                        L.d("MCUMediaProjectServerDataExecuteThread", "mMutex wait() end");
                    }
                }
                if (!n() && this.f54356r0.get() > 0) {
                    StringBuilder sb = new StringBuilder("sendRVData():");
                    if (O(sb)) {
                        this.f54356r0.decrementAndGet();
                        sb.append(String.format(" count(%s), frame_cnt(%s)", Integer.valueOf(i7), Integer.valueOf(this.f54356r0.get())));
                        L.v("MCUMediaProjectServerDataExecuteThread", sb.toString());
                        Thread.sleep(1000 / lVarE.f54336c);
                        i7++;
                        if (net.easyconn.carman.sdk_communication.e0.F() && SystemClock.uptimeMillis() - this.G0 >= 60000) {
                            this.f54352n0.Y();
                            this.G0 = SystemClock.uptimeMillis();
                        } else if (net.easyconn.carman.sdk_communication.e0.G() && SystemClock.uptimeMillis() - this.H0 >= 14400000) {
                            this.f54352n0.Z();
                            this.H0 = SystemClock.uptimeMillis();
                        }
                    } else {
                        Thread.sleep(1000 / lVarE.f54336c);
                        L.d("MCUMediaProjectServerDataExecuteThread", "skip sendRVData() because data is null");
                    }
                }
            }
            thread.join();
        } catch (Throwable th) {
            try {
                L.e("MCUMediaProjectServerDataExecuteThread", th);
            } finally {
                u();
            }
        }
    }

    @Override // net.easyconn.carman.common.base.l0
    protected void u() {
        if (!n()) {
            net.easyconn.carman.j.p(new Runnable() { // from class: net.easyconn.carman.common.base.v
                @Override // java.lang.Runnable
                public final void run() {
                    this.f54720b.J();
                }
            });
        }
        super.u();
        N();
        o0.z().i0();
        s.i().q();
        M();
    }

    @Override // net.easyconn.carman.common.base.l0
    public boolean v() {
        return true;
    }
}
