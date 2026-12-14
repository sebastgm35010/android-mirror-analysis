package net.easyconn.carman.sdk_communication;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.SparseArray;
import java.util.concurrent.atomic.AtomicInteger;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f57008a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private z f57011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HandlerThread f57012e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AtomicInteger f57009b = new AtomicInteger(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray f57010c = new SparseArray();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Runnable f57013f = new b();

    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public synchronized void handleMessage(Message message) {
            h4.o oVar;
            c cVar;
            try {
                if (message.what == 1 && (oVar = (h4.o) message.obj) != null) {
                    int iB = new j(oVar.f57079c.c()).b();
                    synchronized (p0.this.f57010c) {
                        cVar = (c) p0.this.f57010c.get(iB);
                    }
                    if (cVar != null) {
                        cVar.f57018c.a(oVar);
                        synchronized (p0.this.f57010c) {
                            p0.this.f57010c.remove(iB);
                        }
                    } else {
                        L.e("PxcCustomProtocolHandle", "not find:" + iB);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (p0.this.f57010c) {
                int i7 = 0;
                while (i7 < p0.this.f57010c.size()) {
                    try {
                        int iKeyAt = p0.this.f57010c.keyAt(i7);
                        c cVar = (c) p0.this.f57010c.get(iKeyAt);
                        if (cVar.f57017b != -1) {
                            if (cVar.f57017b < 1000) {
                                L.d("PxcCustomProtocolHandle", "time out for:" + cVar.f57016a);
                                p0.this.f57010c.remove(iKeyAt);
                                p pVarE = cVar.e();
                                if (pVarE != null) {
                                    pVarE.onTimeOut();
                                }
                                i7--;
                            } else {
                                c.c(cVar, 1000L);
                            }
                        }
                        i7++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (p0.this.f57010c.size() > 0) {
                    if (p0.this.f57008a == null) {
                        p0.this.f();
                    }
                    p0.this.f57008a.removeCallbacks(p0.this.f57013f);
                    p0.this.f57008a.postDelayed(p0.this.f57013f, 1000L);
                }
            }
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f57016a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f57017b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private p f57018c;

        public c(int i7, long j7, p pVar) {
            this.f57016a = i7;
            this.f57018c = pVar;
            this.f57017b = j7;
        }

        static /* synthetic */ long c(c cVar, long j7) {
            long j8 = cVar.f57017b - j7;
            cVar.f57017b = j8;
            return j8;
        }

        public p e() {
            return this.f57018c;
        }

        public int f() {
            return this.f57016a;
        }
    }

    public p0() {
        HandlerThread handlerThread = new HandlerThread("customProtocol");
        this.f57012e = handlerThread;
        handlerThread.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        this.f57008a = new a(this.f57012e.getLooper());
    }

    public void e(z zVar) {
        this.f57011d = zVar;
    }

    public void g(h4.o oVar) {
        if (new j(oVar.f57079c.c()).b() == 0) {
            oVar.f57083g.U(oVar.h());
            return;
        }
        if (this.f57008a == null) {
            f();
        }
        Handler handler = this.f57008a;
        handler.sendMessage(handler.obtainMessage(1, oVar.h()));
    }

    public boolean h(j4.o oVar, long j7, p pVar) throws Exception {
        if (oVar.b() % 2 != 0) {
            throw new Exception("发送的命令应该是偶数，请确认是否发送了正确的协议指令。");
        }
        oVar.d(this.f57009b.getAndIncrement());
        oVar.c(pVar);
        if (pVar != null) {
            c cVar = new c(oVar.a(), j7, pVar);
            synchronized (this.f57010c) {
                try {
                    this.f57010c.append(cVar.f(), cVar);
                    if (this.f57008a == null) {
                        f();
                    }
                    this.f57008a.removeCallbacks(this.f57013f);
                    this.f57008a.postDelayed(this.f57013f, 1000L);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f57011d.e(oVar);
    }
}
