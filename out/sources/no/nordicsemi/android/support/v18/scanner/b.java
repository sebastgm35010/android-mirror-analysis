package no.nordicsemi.android.support.v18.scanner;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f58908a;

    static class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f58910b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f58911c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f58912d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final List f58914f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final ScanSettings f58915g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final z5.l f58916h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final Handler f58917i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f58909a = new Object();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final List f58918j = new ArrayList();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final Set f58919k = new HashSet();

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final Map f58920l = new HashMap();

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final Runnable f58921m = new RunnableC0311a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f58913e = false;

        /* JADX INFO: renamed from: no.nordicsemi.android.support.v18.scanner.b$a$a, reason: collision with other inner class name */
        class RunnableC0311a implements Runnable {
            RunnableC0311a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void b(ScanResult scanResult) {
                a.this.f58916h.c(4, scanResult);
            }

            @Override // java.lang.Runnable
            public void run() {
                long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                synchronized (a.this.f58909a) {
                    try {
                        Iterator it = a.this.f58920l.values().iterator();
                        while (it.hasNext()) {
                            final ScanResult scanResult = (ScanResult) it.next();
                            if (scanResult.c() < jElapsedRealtimeNanos - a.this.f58915g.d()) {
                                it.remove();
                                a.this.f58917i.post(new Runnable() { // from class: no.nordicsemi.android.support.v18.scanner.a
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f58906b.b(scanResult);
                                    }
                                });
                            }
                        }
                        if (!a.this.f58920l.isEmpty()) {
                            a aVar = a.this;
                            aVar.f58917i.postDelayed(this, aVar.f58915g.e());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: no.nordicsemi.android.support.v18.scanner.b$a$b, reason: collision with other inner class name */
        class RunnableC0312b implements Runnable {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Handler f58923b;

            RunnableC0312b(Handler handler) {
                this.f58923b = handler;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (a.this.f58913e) {
                    return;
                }
                a.this.e();
                this.f58923b.postDelayed(this, a.this.f58915g.i());
            }
        }

        a(boolean z6, boolean z7, List list, ScanSettings scanSettings, z5.l lVar, Handler handler) {
            this.f58914f = Collections.unmodifiableList(list);
            this.f58915g = scanSettings;
            this.f58916h = lVar;
            this.f58917i = handler;
            boolean z8 = false;
            this.f58912d = (scanSettings.b() == 1 || scanSettings.l()) ? false : true;
            this.f58910b = (list.isEmpty() || (z7 && scanSettings.m())) ? false : true;
            long jI = scanSettings.i();
            if (jI > 0 && (!z6 || !scanSettings.k())) {
                z8 = true;
            }
            this.f58911c = z8;
            if (z8) {
                handler.postDelayed(new RunnableC0312b(handler), jI);
            }
        }

        private boolean i(ScanResult scanResult) {
            Iterator it = this.f58914f.iterator();
            while (it.hasNext()) {
                if (((ScanFilter) it.next()).k(scanResult)) {
                    return true;
                }
            }
            return false;
        }

        void d() {
            this.f58913e = true;
            this.f58917i.removeCallbacksAndMessages(null);
            synchronized (this.f58909a) {
                this.f58920l.clear();
                this.f58919k.clear();
                this.f58918j.clear();
            }
        }

        void e() {
            if (!this.f58911c || this.f58913e) {
                return;
            }
            synchronized (this.f58909a) {
                this.f58916h.a(new ArrayList(this.f58918j));
                this.f58918j.clear();
                this.f58919k.clear();
            }
        }

        void f(int i7) {
            this.f58916h.b(i7);
        }

        void g(int i7, ScanResult scanResult) {
            boolean zIsEmpty;
            ScanResult scanResult2;
            if (this.f58913e) {
                return;
            }
            if (this.f58914f.isEmpty() || i(scanResult)) {
                String address = scanResult.a().getAddress();
                if (!this.f58912d) {
                    if (!this.f58911c) {
                        this.f58916h.c(i7, scanResult);
                        return;
                    }
                    synchronized (this.f58909a) {
                        try {
                            if (!this.f58919k.contains(address)) {
                                this.f58918j.add(scanResult);
                                this.f58919k.add(address);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                }
                synchronized (this.f58920l) {
                    zIsEmpty = this.f58920l.isEmpty();
                    scanResult2 = (ScanResult) this.f58920l.put(address, scanResult);
                }
                if (scanResult2 == null && (this.f58915g.b() & 2) > 0) {
                    this.f58916h.c(2, scanResult);
                }
                if (!zIsEmpty || (this.f58915g.b() & 4) <= 0) {
                    return;
                }
                this.f58917i.removeCallbacks(this.f58921m);
                this.f58917i.postDelayed(this.f58921m, this.f58915g.e());
            }
        }

        void h(List list) {
            if (this.f58913e) {
                return;
            }
            if (this.f58910b) {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ScanResult scanResult = (ScanResult) it.next();
                    if (i(scanResult)) {
                        arrayList.add(scanResult);
                    }
                }
                list = arrayList;
            }
            this.f58916h.a(list);
        }
    }

    b() {
    }

    public static synchronized b a() {
        b bVar = f58908a;
        if (bVar != null) {
            return bVar;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            h hVar = new h();
            f58908a = hVar;
            return hVar;
        }
        g gVar = new g();
        f58908a = gVar;
        return gVar;
    }

    public final void b(List list, ScanSettings scanSettings, z5.l lVar) {
        if (lVar == null) {
            throw new IllegalArgumentException("callback is null");
        }
        Handler handler = new Handler(Looper.getMainLooper());
        if (list == null) {
            list = Collections.emptyList();
        }
        if (scanSettings == null) {
            scanSettings = new ScanSettings.b().a();
        }
        c(list, scanSettings, lVar, handler);
    }

    abstract void c(List list, ScanSettings scanSettings, z5.l lVar, Handler handler);

    public final void d(z5.l lVar) {
        if (lVar == null) {
            throw new IllegalArgumentException("callback is null");
        }
        e(lVar);
    }

    abstract void e(z5.l lVar);
}
