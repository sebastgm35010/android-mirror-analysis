package com.google.android.libraries.navigation.internal.kw;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.collection.ArrayMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class ae implements com.google.android.libraries.navigation.internal.kv.q, com.google.android.libraries.navigation.internal.kv.r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kv.i f27945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f27946c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f27948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f27949f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ai f27952i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final u f27953j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    private final bg f27955l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Queue f27944a = new LinkedList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Set f27954k = new HashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f27947d = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f27950g = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    private com.google.android.libraries.navigation.internal.ku.a f27956m = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f27951h = 0;

    /* JADX WARN: Multi-variable type inference failed */
    @WorkerThread
    public ae(ai aiVar, com.google.android.libraries.navigation.internal.kv.o oVar) {
        this.f27952i = aiVar;
        com.google.android.libraries.navigation.internal.kv.i iVarA = oVar.f27930e.f27917a.a(oVar.f27927b, aiVar.f27983p.getLooper(), oVar.c().a(), oVar.f27931f, this, this);
        com.google.android.libraries.navigation.internal.lf.a aVar = oVar.f27929d;
        if (aVar != null) {
            ((com.google.android.libraries.navigation.internal.kz.k) iVarA).f28192l = aVar;
        } else {
            String str = oVar.f27928c;
            if (str != null) {
                ((com.google.android.libraries.navigation.internal.kz.k) iVarA).f28191k = str;
            }
        }
        this.f27945b = iVarA;
        this.f27946c = oVar.f27932g;
        this.f27953j = new u();
        this.f27948e = oVar.f27934i;
        if (iVarA.n()) {
            this.f27955l = new bg(aiVar.f27975h, aiVar.f27983p, oVar.c().a());
        } else {
            this.f27955l = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    @WorkerThread
    private final com.google.android.libraries.navigation.internal.ku.d q(@Nullable com.google.android.libraries.navigation.internal.ku.d[] dVarArr) {
        if (dVarArr != null) {
            com.google.android.libraries.navigation.internal.ku.d[] dVarArrO = this.f27945b.o();
            if (dVarArrO == null) {
                dVarArrO = new com.google.android.libraries.navigation.internal.ku.d[0];
            }
            ArrayMap arrayMap = new ArrayMap(dVarArrO.length);
            for (com.google.android.libraries.navigation.internal.ku.d dVar : dVarArrO) {
                arrayMap.put(dVar.f27865a, Long.valueOf(dVar.a()));
            }
            for (int i7 = 0; i7 <= 0; i7++) {
                com.google.android.libraries.navigation.internal.ku.d dVar2 = dVarArr[i7];
                Long l6 = (Long) arrayMap.get(dVar2.f27865a);
                if (l6 == null || l6.longValue() < dVar2.a()) {
                    return dVar2;
                }
            }
        }
        return null;
    }

    private final com.google.android.libraries.navigation.internal.kv.ac r(com.google.android.libraries.navigation.internal.ku.a aVar) {
        return ai.a(this.f27946c, aVar);
    }

    @WorkerThread
    private final void s(com.google.android.libraries.navigation.internal.ku.a aVar) {
        Iterator it = this.f27954k.iterator();
        if (!it.hasNext()) {
            this.f27954k.clear();
            return;
        }
        if (com.google.android.libraries.navigation.internal.kz.az.a(aVar, com.google.android.libraries.navigation.internal.ku.a.f27841a)) {
            this.f27945b.q();
        }
        throw null;
    }

    @WorkerThread
    private final void t(@Nullable com.google.android.libraries.navigation.internal.kv.ac acVar, @Nullable Exception exc, boolean z6) {
        com.google.android.libraries.navigation.internal.kz.ba.d(this.f27952i.f27983p);
        if ((acVar == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f27944a.iterator();
        while (it.hasNext()) {
            g gVar = (g) it.next();
            if (!z6 || gVar.f28054c == 2) {
                if (acVar != null) {
                    gVar.d(acVar);
                } else {
                    gVar.e(exc);
                }
                it.remove();
            }
        }
    }

    private final void u() {
        this.f27952i.f27983p.removeMessages(12, this.f27946c);
        Handler handler = this.f27952i.f27983p;
        handler.sendMessageDelayed(handler.obtainMessage(12, this.f27946c), this.f27952i.f27973f);
    }

    @WorkerThread
    private final void v(g gVar) {
        gVar.g(this.f27953j, o());
        try {
            gVar.f(this);
        } catch (DeadObjectException unused) {
            a(1);
            this.f27945b.j("DeadObjectException thrown while running ApiCallRunner.");
        }
    }

    @WorkerThread
    private final boolean w(g gVar) {
        if (!(gVar instanceof a)) {
            v(gVar);
            return true;
        }
        a aVar = (a) gVar;
        com.google.android.libraries.navigation.internal.ku.d dVarQ = q(aVar.b(this));
        if (dVarQ == null) {
            v(gVar);
            return true;
        }
        this.f27945b.getClass();
        if (!this.f27952i.f27984q || !aVar.a(this)) {
            aVar.e(new com.google.android.libraries.navigation.internal.kv.ae(dVarQ));
            return true;
        }
        af afVar = new af(this.f27946c, dVarQ);
        int iIndexOf = this.f27950g.indexOf(afVar);
        if (iIndexOf >= 0) {
            af afVar2 = (af) this.f27950g.get(iIndexOf);
            this.f27952i.f27983p.removeMessages(15, afVar2);
            Handler handler = this.f27952i.f27983p;
            handler.sendMessageDelayed(Message.obtain(handler, 15, afVar2), 5000L);
            return false;
        }
        this.f27950g.add(afVar);
        Handler handler2 = this.f27952i.f27983p;
        handler2.sendMessageDelayed(Message.obtain(handler2, 15, afVar), 5000L);
        Handler handler3 = this.f27952i.f27983p;
        handler3.sendMessageDelayed(Message.obtain(handler3, 16, afVar), 120000L);
        com.google.android.libraries.navigation.internal.ku.a aVar2 = new com.google.android.libraries.navigation.internal.ku.a(2, null);
        x();
        this.f27952i.g(aVar2, this.f27948e);
        return false;
    }

    @WorkerThread
    private final boolean x() {
        synchronized (ai.f27969c) {
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.kw.r
    public final void a(int i7) {
        if (Looper.myLooper() == this.f27952i.f27983p.getLooper()) {
            k(i7);
            return;
        }
        ai aiVar = this.f27952i;
        aiVar.f27983p.post(new ab(this, i7));
    }

    @Override // com.google.android.libraries.navigation.internal.kw.r
    public final void b() {
        if (Looper.myLooper() == this.f27952i.f27983p.getLooper()) {
            h();
            return;
        }
        ai aiVar = this.f27952i;
        aiVar.f27983p.post(new aa(this));
    }

    @WorkerThread
    public final void c() {
        com.google.android.libraries.navigation.internal.kz.ba.d(this.f27952i.f27983p);
        this.f27956m = null;
    }

    /* JADX WARN: Type inference failed for: r2v7, types: [com.google.android.libraries.navigation.internal.kv.i, com.google.android.libraries.navigation.internal.lu.e] */
    @WorkerThread
    public final void d() {
        int iF;
        com.google.android.libraries.navigation.internal.kz.ba.d(this.f27952i.f27983p);
        if (this.f27945b.l() || this.f27945b.m()) {
            return;
        }
        try {
            ai aiVar = this.f27952i;
            com.google.android.libraries.navigation.internal.kz.aj ajVar = aiVar.f27977j;
            Context context = aiVar.f27975h;
            com.google.android.libraries.navigation.internal.kv.i iVar = this.f27945b;
            com.google.android.libraries.navigation.internal.kz.ba.j(context);
            com.google.android.libraries.navigation.internal.kz.ba.j(iVar);
            iVar.r();
            int iA = iVar.a();
            int iB = ajVar.b(iA);
            if (iB == -1) {
                synchronized (ajVar.f28127a) {
                    int i7 = 0;
                    int i8 = 0;
                    while (true) {
                        try {
                            if (i8 >= ajVar.f28127a.size()) {
                                i7 = -1;
                                break;
                            }
                            int iKeyAt = ajVar.f28127a.keyAt(i8);
                            if (iKeyAt > iA && ajVar.f28127a.get(iKeyAt) == 0) {
                                break;
                            } else {
                                i8++;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    iF = i7 == -1 ? ajVar.f28128b.f(context, iA) : i7;
                    ajVar.f28127a.put(iA, iF);
                }
                iB = iF;
            }
            if (iB != 0) {
                com.google.android.libraries.navigation.internal.ku.a aVar = new com.google.android.libraries.navigation.internal.ku.a(iB, null);
                this.f27945b.getClass();
                i(aVar);
                return;
            }
            ai aiVar2 = this.f27952i;
            com.google.android.libraries.navigation.internal.kv.i iVar2 = this.f27945b;
            ah ahVar = new ah(aiVar2, iVar2, this.f27946c);
            if (iVar2.n()) {
                bg bgVar = this.f27955l;
                com.google.android.libraries.navigation.internal.kz.ba.j(bgVar);
                com.google.android.libraries.navigation.internal.lu.e eVar = bgVar.f28037f;
                if (eVar != null) {
                    eVar.i();
                }
                bgVar.f28036e.f28218g = Integer.valueOf(System.identityHashCode(bgVar));
                com.google.android.libraries.navigation.internal.kv.a aVar2 = bgVar.f28034c;
                Context context2 = bgVar.f28032a;
                Handler handler = bgVar.f28033b;
                com.google.android.libraries.navigation.internal.kz.p pVar = bgVar.f28036e;
                bgVar.f28037f = aVar2.a(context2, handler.getLooper(), pVar, pVar.f28217f, bgVar, bgVar);
                bgVar.f28038g = ahVar;
                Set set = bgVar.f28035d;
                if (set == null || set.isEmpty()) {
                    bgVar.f28033b.post(new be(bgVar));
                } else {
                    bgVar.f28037f.e();
                }
            }
            try {
                this.f27945b.h(ahVar);
            } catch (SecurityException e7) {
                j(new com.google.android.libraries.navigation.internal.ku.a(10), e7);
            }
        } catch (IllegalStateException e8) {
            j(new com.google.android.libraries.navigation.internal.ku.a(10), e8);
        }
    }

    @WorkerThread
    public final void e(g gVar) {
        com.google.android.libraries.navigation.internal.kz.ba.d(this.f27952i.f27983p);
        if (this.f27945b.l()) {
            if (w(gVar)) {
                u();
                return;
            } else {
                this.f27944a.add(gVar);
                return;
            }
        }
        this.f27944a.add(gVar);
        com.google.android.libraries.navigation.internal.ku.a aVar = this.f27956m;
        if (aVar == null || !aVar.b()) {
            d();
        } else {
            i(this.f27956m);
        }
    }

    @WorkerThread
    public final void f(com.google.android.libraries.navigation.internal.kv.ac acVar) {
        com.google.android.libraries.navigation.internal.kz.ba.d(this.f27952i.f27983p);
        t(acVar, null, false);
    }

    @WorkerThread
    public final void g() {
        ArrayList arrayList = new ArrayList(this.f27944a);
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            g gVar = (g) arrayList.get(i7);
            if (!this.f27945b.l()) {
                return;
            }
            if (w(gVar)) {
                this.f27944a.remove(gVar);
            }
        }
    }

    @WorkerThread
    public final void h() {
        c();
        s(com.google.android.libraries.navigation.internal.ku.a.f27841a);
        n();
        Iterator it = this.f27947d.values().iterator();
        while (it.hasNext()) {
            ax axVar = (ax) it.next();
            if (q(axVar.f28012a.f28009b) != null) {
                it.remove();
            } else {
                try {
                    axVar.f28012a.b(this.f27945b, new com.google.android.libraries.navigation.internal.lw.r());
                } catch (DeadObjectException unused) {
                    a(3);
                    this.f27945b.j("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException | RuntimeException unused2) {
                    it.remove();
                }
            }
        }
        g();
        u();
    }

    @Override // com.google.android.libraries.navigation.internal.kw.au
    @WorkerThread
    public final void i(@NonNull com.google.android.libraries.navigation.internal.ku.a aVar) {
        j(aVar, null);
    }

    @WorkerThread
    public final void j(@NonNull com.google.android.libraries.navigation.internal.ku.a aVar, @Nullable Exception exc) {
        com.google.android.libraries.navigation.internal.lu.e eVar;
        com.google.android.libraries.navigation.internal.kz.ba.d(this.f27952i.f27983p);
        bg bgVar = this.f27955l;
        if (bgVar != null && (eVar = bgVar.f28037f) != null) {
            eVar.i();
        }
        c();
        this.f27952i.f27977j.a();
        s(aVar);
        if ((this.f27945b instanceof com.google.android.libraries.navigation.internal.lb.f) && aVar.f27843c != 24) {
            ai aiVar = this.f27952i;
            aiVar.f27974g = true;
            Handler handler = aiVar.f27983p;
            handler.sendMessageDelayed(handler.obtainMessage(19), 300000L);
        }
        if (aVar.f27843c == 4) {
            f(ai.f27968b);
            return;
        }
        if (this.f27944a.isEmpty()) {
            this.f27956m = aVar;
            return;
        }
        if (exc != null) {
            com.google.android.libraries.navigation.internal.kz.ba.d(this.f27952i.f27983p);
            t(null, exc, false);
            return;
        }
        if (!this.f27952i.f27984q) {
            f(r(aVar));
            return;
        }
        t(r(aVar), null, true);
        if (this.f27944a.isEmpty()) {
            return;
        }
        x();
        if (this.f27952i.g(aVar, this.f27948e)) {
            return;
        }
        if (aVar.f27843c == 18) {
            this.f27949f = true;
        }
        if (!this.f27949f) {
            f(r(aVar));
            return;
        }
        ai aiVar2 = this.f27952i;
        i iVar = this.f27946c;
        Handler handler2 = aiVar2.f27983p;
        handler2.sendMessageDelayed(Message.obtain(handler2, 9, iVar), 5000L);
    }

    @WorkerThread
    public final void k(int i7) {
        c();
        this.f27949f = true;
        String strF = this.f27945b.f();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i7 == 1) {
            sb.append(" due to service disconnection.");
        } else if (i7 == 3) {
            sb.append(" due to dead object exception.");
        }
        if (strF != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(strF);
        }
        this.f27953j.a(true, new com.google.android.libraries.navigation.internal.kv.ac(20, sb.toString()));
        ai aiVar = this.f27952i;
        i iVar = this.f27946c;
        Handler handler = aiVar.f27983p;
        handler.sendMessageDelayed(Message.obtain(handler, 9, iVar), 5000L);
        ai aiVar2 = this.f27952i;
        i iVar2 = this.f27946c;
        Handler handler2 = aiVar2.f27983p;
        handler2.sendMessageDelayed(Message.obtain(handler2, 11, iVar2), 120000L);
        this.f27952i.f27977j.a();
        Iterator it = this.f27947d.values().iterator();
        while (it.hasNext()) {
            Runnable runnable = ((ax) it.next()).f28014c;
        }
    }

    @WorkerThread
    public final void l(@NonNull com.google.android.libraries.navigation.internal.ku.a aVar) {
        com.google.android.libraries.navigation.internal.kz.ba.d(this.f27952i.f27983p);
        com.google.android.libraries.navigation.internal.kv.i iVar = this.f27945b;
        iVar.j("onSignInFailed for " + iVar.getClass().getName() + " with " + String.valueOf(aVar));
        i(aVar);
    }

    @WorkerThread
    public final void m() {
        com.google.android.libraries.navigation.internal.kz.ba.d(this.f27952i.f27983p);
        com.google.android.libraries.navigation.internal.kv.ac acVar = ai.f27967a;
        f(acVar);
        this.f27953j.a(false, acVar);
        for (ao aoVar : (ao[]) this.f27947d.keySet().toArray(new ao[0])) {
            e(new f(aoVar, new com.google.android.libraries.navigation.internal.lw.r()));
        }
        s(new com.google.android.libraries.navigation.internal.ku.a(4));
        if (this.f27945b.l()) {
            this.f27945b.p(new ad(this));
        }
    }

    @WorkerThread
    public final void n() {
        if (this.f27949f) {
            ai aiVar = this.f27952i;
            aiVar.f27983p.removeMessages(11, this.f27946c);
            ai aiVar2 = this.f27952i;
            aiVar2.f27983p.removeMessages(9, this.f27946c);
            this.f27949f = false;
        }
    }

    public final boolean o() {
        return this.f27945b.n();
    }

    @WorkerThread
    public final void p(boolean z6) {
        com.google.android.libraries.navigation.internal.kz.ba.d(this.f27952i.f27983p);
        if (this.f27945b.l() && this.f27947d.isEmpty()) {
            u uVar = this.f27953j;
            if (uVar.f28077a.isEmpty() && uVar.f28078b.isEmpty()) {
                this.f27945b.j("Timing out service connection.");
            } else {
                u();
            }
        }
    }
}
