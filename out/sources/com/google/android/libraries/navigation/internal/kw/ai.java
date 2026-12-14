package com.google.android.libraries.navigation.internal.kw;

import android.app.ActivityManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.collection.ArraySet;
import androidx.work.WorkRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class ai implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.kv.ac f27967a = new com.google.android.libraries.navigation.internal.kv.ac(4, "Sign-out occurred while this API call was in progress.");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.kv.ac f27968b = new com.google.android.libraries.navigation.internal.kv.ac(4, "The user must be signed in to make this API call.");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f27969c = new Object();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static ai f27970r;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f27975h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ku.h f27976i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kz.aj f27977j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Handler f27983p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile boolean f27984q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private com.google.android.libraries.navigation.internal.kz.bi f27985s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    private com.google.android.libraries.navigation.internal.kz.bk f27986t;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f27971d = 5000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f27972e = 120000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f27973f = WorkRequest.MIN_BACKOFF_MILLIS;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f27974g = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicInteger f27978k = new AtomicInteger(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicInteger f27979l = new AtomicInteger(0);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Map f27980m = new ConcurrentHashMap(5, 0.75f, 1);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public final v f27981n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Set f27982o = new ArraySet();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Set f27987u = new ArraySet();

    private ai(Context context, Looper looper, com.google.android.libraries.navigation.internal.ku.h hVar) {
        this.f27984q = true;
        this.f27975h = context;
        com.google.android.libraries.navigation.internal.ll.c cVar = new com.google.android.libraries.navigation.internal.ll.c(looper, this);
        this.f27983p = cVar;
        this.f27976i = hVar;
        this.f27977j = new com.google.android.libraries.navigation.internal.kz.aj(hVar);
        PackageManager packageManager = context.getPackageManager();
        if (com.google.android.libraries.navigation.internal.ld.e.f28263b == null) {
            com.google.android.libraries.navigation.internal.ld.e.f28263b = Boolean.valueOf(com.google.android.libraries.navigation.internal.ld.i.d() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (com.google.android.libraries.navigation.internal.ld.e.f28263b.booleanValue()) {
            this.f27984q = false;
        }
        cVar.sendMessage(cVar.obtainMessage(6));
    }

    public static com.google.android.libraries.navigation.internal.kv.ac a(i iVar, com.google.android.libraries.navigation.internal.ku.a aVar) {
        return new com.google.android.libraries.navigation.internal.kv.ac(17, "API: " + iVar.f28055a.f27919c + " is not available on this device. Connection failed with: " + String.valueOf(aVar), aVar.f27844d, aVar);
    }

    public static ai c(Context context) {
        ai aiVar;
        HandlerThread handlerThread;
        synchronized (f27969c) {
            if (f27970r == null) {
                synchronized (com.google.android.libraries.navigation.internal.kz.ad.f28102b) {
                    try {
                        handlerThread = com.google.android.libraries.navigation.internal.kz.ad.f28105e;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            com.google.android.libraries.navigation.internal.kz.ad.f28105e = handlerThread2;
                            handlerThread2.start();
                            handlerThread = com.google.android.libraries.navigation.internal.kz.ad.f28105e;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                f27970r = new ai(context.getApplicationContext(), handlerThread.getLooper(), com.google.android.libraries.navigation.internal.ku.h.f27870a);
            }
            aiVar = f27970r;
        }
        return aiVar;
    }

    @WorkerThread
    private final ae h(com.google.android.libraries.navigation.internal.kv.o oVar) {
        Map map = this.f27980m;
        i iVar = oVar.f27932g;
        ae aeVar = (ae) map.get(iVar);
        if (aeVar == null) {
            aeVar = new ae(this, oVar);
            this.f27980m.put(iVar, aeVar);
        }
        if (aeVar.o()) {
            this.f27987u.add(iVar);
        }
        aeVar.d();
        return aeVar;
    }

    @WorkerThread
    private final com.google.android.libraries.navigation.internal.kz.bk i() {
        if (this.f27986t == null) {
            this.f27986t = new com.google.android.libraries.navigation.internal.lb.e(this.f27975h, com.google.android.libraries.navigation.internal.kz.bl.f28166b);
        }
        return this.f27986t;
    }

    @WorkerThread
    private final void j() {
        com.google.android.libraries.navigation.internal.kz.bi biVar = this.f27985s;
        if (biVar != null) {
            if (biVar.f28164a > 0 || f()) {
                i().a(biVar);
            }
            this.f27985s = null;
        }
    }

    @Nullable
    final ae b(i iVar) {
        return (ae) this.f27980m.get(iVar);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0047  */
    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x005c  */
    public final void d(com.google.android.libraries.navigation.internal.lw.r rVar, int i7, com.google.android.libraries.navigation.internal.kv.o oVar) {
        long jCurrentTimeMillis;
        long jElapsedRealtime;
        if (i7 != 0) {
            i iVar = oVar.f27932g;
            as asVar = null;
            if (f()) {
                com.google.android.libraries.navigation.internal.kz.bg bgVar = com.google.android.libraries.navigation.internal.kz.bf.a().f28158a;
                boolean z6 = true;
                if (bgVar == null) {
                    if (z6) {
                        jCurrentTimeMillis = System.currentTimeMillis();
                    } else {
                        jCurrentTimeMillis = 0;
                    }
                    if (z6) {
                        jElapsedRealtime = SystemClock.elapsedRealtime();
                    } else {
                        jElapsedRealtime = 0;
                    }
                    asVar = new as(this, i7, iVar, jCurrentTimeMillis, jElapsedRealtime);
                } else if (bgVar.f28160b) {
                    boolean z7 = bgVar.f28161c;
                    ae aeVarB = b(iVar);
                    if (aeVarB != null) {
                        Object obj = aeVarB.f27945b;
                        if (obj instanceof com.google.android.libraries.navigation.internal.kz.k) {
                            com.google.android.libraries.navigation.internal.kz.k kVar = (com.google.android.libraries.navigation.internal.kz.k) obj;
                            if (!kVar.z() || kVar.m()) {
                                z6 = z7;
                            } else {
                                com.google.android.libraries.navigation.internal.kz.t tVarB = as.b(aeVarB, kVar, i7);
                                if (tVarB != null) {
                                    aeVarB.f27951h++;
                                    z6 = tVarB.f28228c;
                                }
                            }
                            if (z6) {
                                jCurrentTimeMillis = System.currentTimeMillis();
                            } else {
                                jCurrentTimeMillis = 0;
                            }
                            if (z6) {
                                jElapsedRealtime = SystemClock.elapsedRealtime();
                            } else {
                                jElapsedRealtime = 0;
                            }
                            asVar = new as(this, i7, iVar, jCurrentTimeMillis, jElapsedRealtime);
                        }
                    } else {
                        z6 = z7;
                        if (z6) {
                            jCurrentTimeMillis = System.currentTimeMillis();
                        } else {
                            jCurrentTimeMillis = 0;
                        }
                        if (z6) {
                            jElapsedRealtime = SystemClock.elapsedRealtime();
                        } else {
                            jElapsedRealtime = 0;
                        }
                        asVar = new as(this, i7, iVar, jCurrentTimeMillis, jElapsedRealtime);
                    }
                }
            }
            if (asVar != null) {
                com.google.android.libraries.navigation.internal.lw.u uVar = rVar.f28592a;
                final Handler handler = this.f27983p;
                Objects.requireNonNull(handler);
                uVar.e(new Executor() { // from class: com.google.android.libraries.navigation.internal.kw.y
                    @Override // java.util.concurrent.Executor
                    public final void execute(Runnable runnable) {
                        handler.post(runnable);
                    }
                }, asVar);
            }
        }
    }

    public final void e(com.google.android.libraries.navigation.internal.ku.a aVar, int i7) {
        if (g(aVar, i7)) {
            return;
        }
        Handler handler = this.f27983p;
        handler.sendMessage(handler.obtainMessage(5, i7, 0, aVar));
    }

    @WorkerThread
    final boolean f() {
        if (this.f27974g) {
            return false;
        }
        com.google.android.libraries.navigation.internal.kz.bg bgVar = com.google.android.libraries.navigation.internal.kz.bf.a().f28158a;
        if (bgVar != null && !bgVar.f28160b) {
            return false;
        }
        int iB = this.f27977j.b(203400000);
        return iB == -1 || iB == 0;
    }

    final boolean g(com.google.android.libraries.navigation.internal.ku.a aVar, int i7) {
        Context context = this.f27975h;
        if (com.google.android.libraries.navigation.internal.lf.b.a(context)) {
            return false;
        }
        com.google.android.libraries.navigation.internal.ku.h hVar = this.f27976i;
        PendingIntent pendingIntentC = aVar.b() ? aVar.f27844d : hVar.c(context, aVar.f27843c, null);
        if (pendingIntentC == null) {
            return false;
        }
        int i8 = aVar.f27843c;
        Intent intent = new Intent(context, (Class<?>) com.google.android.libraries.navigation.internal.kv.p.class);
        intent.putExtra("pending_intent", pendingIntentC);
        intent.putExtra("failing_client_id", i7);
        intent.putExtra("notify_manager", true);
        hVar.d(context, i8, PendingIntent.getActivity(context, 0, intent, com.google.android.libraries.navigation.internal.lk.a.f28332a | 134217728));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:122:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:123:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:124:0x02dc  */
    /* JADX WARN: Instruction removed from duplicated block: B:122:0x02a8, please report this as an issue */
    @Override // android.os.Handler.Callback
    @WorkerThread
    public final boolean handleMessage(Message message) {
        com.google.android.libraries.navigation.internal.ku.d[] dVarArrB;
        ae aeVar = null;
        switch (message.what) {
            case 1:
                this.f27973f = true == ((Boolean) message.obj).booleanValue() ? WorkRequest.MIN_BACKOFF_MILLIS : 300000L;
                this.f27983p.removeMessages(12);
                for (i iVar : this.f27980m.keySet()) {
                    Handler handler = this.f27983p;
                    handler.sendMessageDelayed(handler.obtainMessage(12, iVar), this.f27973f);
                }
                return true;
            case 2:
                throw null;
            case 3:
                for (ae aeVar2 : this.f27980m.values()) {
                    aeVar2.c();
                    aeVar2.d();
                }
                return true;
            case 4:
            case 8:
            case 13:
                av avVar = (av) message.obj;
                ae aeVarH = (ae) this.f27980m.get(avVar.f28007c.f27932g);
                if (aeVarH == null) {
                    aeVarH = h(avVar.f28007c);
                }
                if (!aeVarH.o() || this.f27979l.get() == avVar.f28006b) {
                    aeVarH.e(avVar.f28005a);
                } else {
                    avVar.f28005a.d(f27967a);
                    aeVarH.m();
                }
                return true;
            case 5:
                int i7 = message.arg1;
                com.google.android.libraries.navigation.internal.ku.a aVar = (com.google.android.libraries.navigation.internal.ku.a) message.obj;
                for (ae aeVar3 : this.f27980m.values()) {
                    if (aeVar3.f27948e == i7) {
                        aeVar = aeVar3;
                        if (aeVar != null) {
                            new Exception();
                        } else if (aVar.f27843c == 13) {
                            String str = aVar.f27845e;
                            aeVar.f(new com.google.android.libraries.navigation.internal.kv.ac(17, "Error resolution was canceled by the user, original error message: " + com.google.android.libraries.navigation.internal.ku.a.a(13) + ": " + str));
                        } else {
                            aeVar.f(a(aeVar.f27946c, aVar));
                        }
                        return true;
                    }
                }
                if (aeVar != null) {
                    new Exception();
                } else if (aVar.f27843c == 13) {
                    String str2 = aVar.f27845e;
                    aeVar.f(new com.google.android.libraries.navigation.internal.kv.ac(17, "Error resolution was canceled by the user, original error message: " + com.google.android.libraries.navigation.internal.ku.a.a(13) + ": " + str2));
                } else {
                    aeVar.f(a(aeVar.f27946c, aVar));
                }
                return true;
            case 6:
                if (this.f27975h.getApplicationContext() instanceof Application) {
                    Application application = (Application) this.f27975h.getApplicationContext();
                    k kVar = k.f28059a;
                    synchronized (kVar) {
                        try {
                            if (!kVar.f28063e) {
                                application.registerActivityLifecycleCallbacks(kVar);
                                application.registerComponentCallbacks(kVar);
                                kVar.f28063e = true;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    z zVar = new z(this);
                    synchronized (kVar) {
                        kVar.f28062d.add(zVar);
                        break;
                    }
                    if (!kVar.f28061c.get()) {
                        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                        ActivityManager.getMyMemoryState(runningAppProcessInfo);
                        if (!kVar.f28061c.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                            kVar.f28060b.set(true);
                        }
                    }
                    if (!kVar.f28060b.get()) {
                        this.f27973f = 300000L;
                    }
                }
                return true;
            case 7:
                h((com.google.android.libraries.navigation.internal.kv.o) message.obj);
                return true;
            case 9:
                if (this.f27980m.containsKey(message.obj)) {
                    ae aeVar4 = (ae) this.f27980m.get(message.obj);
                    com.google.android.libraries.navigation.internal.kz.ba.d(aeVar4.f27952i.f27983p);
                    if (aeVar4.f27949f) {
                        aeVar4.d();
                    }
                }
                return true;
            case 10:
                Iterator it = this.f27987u.iterator();
                while (it.hasNext()) {
                    ae aeVar5 = (ae) this.f27980m.remove((i) it.next());
                    if (aeVar5 != null) {
                        aeVar5.m();
                    }
                }
                this.f27987u.clear();
                return true;
            case 11:
                if (this.f27980m.containsKey(message.obj)) {
                    ae aeVar6 = (ae) this.f27980m.get(message.obj);
                    com.google.android.libraries.navigation.internal.kz.ba.d(aeVar6.f27952i.f27983p);
                    if (aeVar6.f27949f) {
                        aeVar6.n();
                        ai aiVar = aeVar6.f27952i;
                        aeVar6.f(aiVar.f27976i.e(aiVar.f27975h) == 18 ? new com.google.android.libraries.navigation.internal.kv.ac(21, "Connection timed out waiting for Google Play services update to complete.") : new com.google.android.libraries.navigation.internal.kv.ac(22, "API failed to connect while resuming due to an unknown error."));
                        aeVar6.f27945b.j("Timing out connection while resuming.");
                    }
                }
                return true;
            case 12:
                if (this.f27980m.containsKey(message.obj)) {
                    ((ae) this.f27980m.get(message.obj)).p(true);
                }
                return true;
            case 14:
                throw null;
            case 15:
                af afVar = (af) message.obj;
                if (this.f27980m.containsKey(afVar.f27957a)) {
                    ae aeVar7 = (ae) this.f27980m.get(afVar.f27957a);
                    if (aeVar7.f27950g.contains(afVar) && !aeVar7.f27949f) {
                        if (aeVar7.f27945b.l()) {
                            aeVar7.g();
                        } else {
                            aeVar7.d();
                        }
                    }
                }
                return true;
            case 16:
                af afVar2 = (af) message.obj;
                if (this.f27980m.containsKey(afVar2.f27957a)) {
                    ae aeVar8 = (ae) this.f27980m.get(afVar2.f27957a);
                    if (aeVar8.f27950g.remove(afVar2)) {
                        aeVar8.f27952i.f27983p.removeMessages(15, afVar2);
                        aeVar8.f27952i.f27983p.removeMessages(16, afVar2);
                        com.google.android.libraries.navigation.internal.ku.d dVar = afVar2.f27958b;
                        ArrayList arrayList = new ArrayList(aeVar8.f27944a.size());
                        for (g gVar : aeVar8.f27944a) {
                            if ((gVar instanceof a) && (dVarArrB = ((a) gVar).b(aeVar8)) != null) {
                                for (int i8 = 0; i8 <= 0; i8++) {
                                    if (com.google.android.libraries.navigation.internal.kz.az.a(dVarArrB[i8], dVar)) {
                                        if (i8 < 0) {
                                        }
                                        arrayList.add(gVar);
                                    }
                                    break;
                                }
                            }
                        }
                        int size = arrayList.size();
                        for (int i9 = 0; i9 < size; i9++) {
                            g gVar2 = (g) arrayList.get(i9);
                            aeVar8.f27944a.remove(gVar2);
                            gVar2.e(new com.google.android.libraries.navigation.internal.kv.ae(dVar));
                        }
                    }
                }
                return true;
            case 17:
                j();
                return true;
            case 18:
                at atVar = (at) message.obj;
                if (atVar.f28003c == 0) {
                    i().a(new com.google.android.libraries.navigation.internal.kz.bi(atVar.f28002b, Arrays.asList(atVar.f28001a)));
                } else {
                    com.google.android.libraries.navigation.internal.kz.bi biVar = this.f27985s;
                    if (biVar != null) {
                        List list = biVar.f28165b;
                        if (biVar.f28164a != atVar.f28002b || (list != null && list.size() >= atVar.f28004d)) {
                            this.f27983p.removeMessages(17);
                            j();
                        } else {
                            com.google.android.libraries.navigation.internal.kz.bi biVar2 = this.f27985s;
                            com.google.android.libraries.navigation.internal.kz.aw awVar = atVar.f28001a;
                            if (biVar2.f28165b == null) {
                                biVar2.f28165b = new ArrayList();
                            }
                            biVar2.f28165b.add(awVar);
                        }
                    }
                    if (this.f27985s == null) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(atVar.f28001a);
                        this.f27985s = new com.google.android.libraries.navigation.internal.kz.bi(atVar.f28002b, arrayList2);
                        Handler handler2 = this.f27983p;
                        handler2.sendMessageDelayed(handler2.obtainMessage(17), atVar.f28003c);
                    }
                }
                return true;
            case 19:
                this.f27974g = false;
                return true;
            default:
                return false;
        }
    }
}
