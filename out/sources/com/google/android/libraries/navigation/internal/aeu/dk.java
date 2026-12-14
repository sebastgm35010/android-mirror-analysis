package com.google.android.libraries.navigation.internal.aeu;

import com.google.android.libraries.navigation.internal.yc.ht;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.lang.reflect.Array;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
final class dk extends com.google.android.libraries.navigation.internal.aer.az {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Logger f18756e = Logger.getLogger(dk.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aer.ar f18757f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public df f18759h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aer.co f18760i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.aer.r f18763l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.aer.r f18764m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f18765n;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f18758g = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f18761j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f18762k = true;

    public dk(com.google.android.libraries.navigation.internal.aer.ar arVar) {
        com.google.android.libraries.navigation.internal.aer.r rVar = com.google.android.libraries.navigation.internal.aer.r.IDLE;
        this.f18763l = rVar;
        this.f18764m = rVar;
        int i7 = dq.f18777a;
        this.f18765n = av.b("GRPC_PF_USE_HAPPY_EYEBALLS", false);
        this.f18757f = arVar;
    }

    private final void h() {
        com.google.android.libraries.navigation.internal.aer.co coVar = this.f18760i;
        if (coVar != null) {
            coVar.a();
            this.f18760i = null;
        }
    }

    private final void i() {
        if (this.f18765n) {
            com.google.android.libraries.navigation.internal.aer.co coVar = this.f18760i;
            if (coVar == null || !coVar.b()) {
                try {
                    com.google.android.libraries.navigation.internal.aer.cp cpVarC = this.f18757f.c();
                    this.f18760i = cpVarC.a(new dd(this), 250L, TimeUnit.MILLISECONDS, this.f18757f.d());
                } catch (NullPointerException unused) {
                }
            }
        }
    }

    private final void j(com.google.android.libraries.navigation.internal.aer.r rVar, com.google.android.libraries.navigation.internal.aer.ax axVar) {
        if (rVar == this.f18764m && (rVar == com.google.android.libraries.navigation.internal.aer.r.IDLE || rVar == com.google.android.libraries.navigation.internal.aer.r.CONNECTING)) {
            return;
        }
        this.f18764m = rVar;
        this.f18757f.f(rVar, axVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    private static final SocketAddress k(com.google.android.libraries.navigation.internal.aer.aw awVar) {
        boolean z6;
        List listA = awVar.a();
        if (listA != null) {
            z6 = listA.size() == 1;
        }
        com.google.android.libraries.navigation.internal.ya.ar.o(z6, "%s does not have exactly one group", listA);
        return (SocketAddress) ((com.google.android.libraries.navigation.internal.aer.z) listA.get(0)).f18472b.get(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.aer.az
    public final com.google.android.libraries.navigation.internal.aer.cl a(com.google.android.libraries.navigation.internal.aer.av avVar) {
        com.google.android.libraries.navigation.internal.aer.r rVar;
        Boolean bool;
        if (this.f18763l == com.google.android.libraries.navigation.internal.aer.r.SHUTDOWN) {
            return com.google.android.libraries.navigation.internal.aer.cl.f18431d.b("Already shut down");
        }
        List<com.google.android.libraries.navigation.internal.aer.z> list = avVar.f18352a;
        if (list.isEmpty()) {
            List list2 = avVar.f18352a;
            com.google.android.libraries.navigation.internal.aer.c cVar = avVar.f18353b;
            com.google.android.libraries.navigation.internal.aer.cl clVarB = com.google.android.libraries.navigation.internal.aer.cl.f18433f.b("NameResolver returned no usable address. addrs=" + String.valueOf(list2) + ", attrs=" + String.valueOf(cVar));
            b(clVarB);
            return clVarB;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((com.google.android.libraries.navigation.internal.aer.z) it.next()) == null) {
                List list3 = avVar.f18352a;
                com.google.android.libraries.navigation.internal.aer.c cVar2 = avVar.f18353b;
                com.google.android.libraries.navigation.internal.aer.cl clVarB2 = com.google.android.libraries.navigation.internal.aer.cl.f18433f.b("NameResolver returned address list with null endpoint. addrs=" + String.valueOf(list3) + ", attrs=" + String.valueOf(cVar2));
                b(clVarB2);
                return clVarB2;
            }
        }
        this.f18762k = true;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (com.google.android.libraries.navigation.internal.aer.z zVar : list) {
            ArrayList arrayList2 = new ArrayList();
            for (SocketAddress socketAddress : zVar.f18472b) {
                if (hashSet.add(socketAddress)) {
                    arrayList2.add(socketAddress);
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(new com.google.android.libraries.navigation.internal.aer.z(arrayList2, zVar.f18473c));
            }
        }
        Object obj = avVar.f18354c;
        if ((obj instanceof dg) && (bool = ((dg) obj).f18746a) != null && bool.booleanValue()) {
            Collections.shuffle(arrayList, new Random());
        }
        com.google.android.libraries.navigation.internal.yc.em emVar = new com.google.android.libraries.navigation.internal.yc.em();
        emVar.j(arrayList);
        com.google.android.libraries.navigation.internal.yc.er erVarG = emVar.g();
        df dfVar = this.f18759h;
        if (dfVar == null) {
            this.f18759h = new df(erVarG);
        } else if (this.f18763l == com.google.android.libraries.navigation.internal.aer.r.READY) {
            SocketAddress socketAddressC = dfVar.c();
            this.f18759h.e(erVarG);
            if (this.f18759h.h(socketAddressC)) {
                com.google.android.libraries.navigation.internal.aer.aw awVar = ((dj) this.f18758g.get(socketAddressC)).f18752a;
                df dfVar2 = this.f18759h;
                awVar.e(Collections.singletonList(new com.google.android.libraries.navigation.internal.aer.z(dfVar2.c(), dfVar2.b())));
                return com.google.android.libraries.navigation.internal.aer.cl.f18429b;
            }
            this.f18759h.d();
        } else {
            dfVar.e(erVarG);
        }
        HashSet<SocketAddress> hashSet2 = new HashSet(this.f18758g.keySet());
        HashSet hashSet3 = new HashSet();
        int i7 = ((lr) erVarG).f40144c;
        for (int i8 = 0; i8 < i7; i8++) {
            hashSet3.addAll(((com.google.android.libraries.navigation.internal.aer.z) erVarG.get(i8)).f18472b);
        }
        for (SocketAddress socketAddress2 : hashSet2) {
            if (!hashSet3.contains(socketAddress2)) {
                ((dj) this.f18758g.remove(socketAddress2)).f18752a.c();
            }
        }
        if (hashSet2.size() == 0 || (rVar = this.f18763l) == com.google.android.libraries.navigation.internal.aer.r.CONNECTING || rVar == com.google.android.libraries.navigation.internal.aer.r.READY) {
            com.google.android.libraries.navigation.internal.aer.r rVar2 = com.google.android.libraries.navigation.internal.aer.r.CONNECTING;
            this.f18763l = rVar2;
            j(rVar2, new dh(com.google.android.libraries.navigation.internal.aer.as.f18344a));
            h();
            d();
        } else {
            com.google.android.libraries.navigation.internal.aer.r rVar3 = com.google.android.libraries.navigation.internal.aer.r.IDLE;
            if (rVar == rVar3) {
                j(rVar3, new di(this, this));
            } else if (rVar == com.google.android.libraries.navigation.internal.aer.r.TRANSIENT_FAILURE) {
                h();
                d();
            }
        }
        return com.google.android.libraries.navigation.internal.aer.cl.f18429b;
    }

    @Override // com.google.android.libraries.navigation.internal.aer.az
    public final void b(com.google.android.libraries.navigation.internal.aer.cl clVar) {
        if (this.f18763l == com.google.android.libraries.navigation.internal.aer.r.SHUTDOWN) {
            return;
        }
        Iterator it = this.f18758g.values().iterator();
        while (it.hasNext()) {
            ((dj) it.next()).f18752a.c();
        }
        this.f18758g.clear();
        df dfVar = this.f18759h;
        if (dfVar != null) {
            dfVar.e(null);
        }
        com.google.android.libraries.navigation.internal.aer.r rVar = com.google.android.libraries.navigation.internal.aer.r.TRANSIENT_FAILURE;
        this.f18763l = rVar;
        j(rVar, new dh(com.google.android.libraries.navigation.internal.aer.as.a(clVar)));
    }

    @Override // com.google.android.libraries.navigation.internal.aer.az
    public final void d() {
        final com.google.android.libraries.navigation.internal.aer.aw awVarB;
        df dfVar = this.f18759h;
        if (dfVar == null || !dfVar.g() || this.f18763l == com.google.android.libraries.navigation.internal.aer.r.SHUTDOWN) {
            return;
        }
        SocketAddress socketAddressC = this.f18759h.c();
        if (this.f18758g.containsKey(socketAddressC)) {
            awVarB = ((dj) this.f18758g.get(socketAddressC)).f18752a;
        } else {
            com.google.android.libraries.navigation.internal.aer.c cVarB = this.f18759h.b();
            de deVar = new de(this);
            com.google.android.libraries.navigation.internal.aer.ar arVar = this.f18757f;
            com.google.android.libraries.navigation.internal.aer.am amVar = new com.google.android.libraries.navigation.internal.aer.am();
            amVar.b(ht.d(new com.google.android.libraries.navigation.internal.aer.z(socketAddressC, cVarB)));
            com.google.android.libraries.navigation.internal.aer.an anVar = com.google.android.libraries.navigation.internal.aer.az.f18356b;
            com.google.android.libraries.navigation.internal.ya.ar.r(anVar, "key");
            int length = 0;
            while (true) {
                Object[][] objArr = amVar.f18336a;
                if (length >= objArr.length) {
                    length = -1;
                    break;
                } else if (anVar.equals(objArr[length][0])) {
                    break;
                } else {
                    length++;
                }
            }
            if (length == -1) {
                Object[][] objArr2 = amVar.f18336a;
                int length2 = objArr2.length;
                Object[][] objArr3 = (Object[][]) Array.newInstance((Class<?>) Object.class, length2 + 1, 2);
                System.arraycopy(objArr2, 0, objArr3, 0, length2);
                amVar.f18336a = objArr3;
                length = objArr3.length - 1;
            }
            amVar.f18336a[length] = new Object[]{anVar, deVar};
            awVarB = arVar.b(amVar.a());
            dj djVar = new dj(awVarB, com.google.android.libraries.navigation.internal.aer.r.IDLE, deVar);
            deVar.f18741b = djVar;
            this.f18758g.put(socketAddressC, djVar);
            if (((cn) awVarB).f18646a.f18341b.a(com.google.android.libraries.navigation.internal.aer.az.f18357c) == null) {
                deVar.f18740a = com.google.android.libraries.navigation.internal.aer.s.a(com.google.android.libraries.navigation.internal.aer.r.READY);
            }
            awVarB.d(new com.google.android.libraries.navigation.internal.aer.ay() { // from class: com.google.android.libraries.navigation.internal.aeu.dc
                @Override // com.google.android.libraries.navigation.internal.aer.ay
                public final void a(com.google.android.libraries.navigation.internal.aer.s sVar) {
                    this.f18737a.f(awVarB, sVar);
                }
            });
        }
        int iOrdinal = ((dj) this.f18758g.get(socketAddressC)).f18753b.ordinal();
        if (iOrdinal == 0) {
            if (this.f18765n) {
                i();
                return;
            } else {
                awVarB.b();
                return;
            }
        }
        if (iOrdinal == 1) {
            f18756e.logp(Level.WARNING, "io.grpc.internal.PickFirstLeafLoadBalancer", "requestConnection", "Requesting a connection even though we have a READY subchannel");
            return;
        }
        if (iOrdinal == 2) {
            this.f18759h.f();
            d();
        } else {
            if (iOrdinal != 3) {
                return;
            }
            awVarB.b();
            ((dj) this.f18758g.get(socketAddressC)).b(com.google.android.libraries.navigation.internal.aer.r.CONNECTING);
            i();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aer.az
    public final void e() {
        f18756e.logp(Level.FINE, "io.grpc.internal.PickFirstLeafLoadBalancer", "shutdown", "Shutting down, currently have {} subchannels created", Integer.valueOf(this.f18758g.size()));
        com.google.android.libraries.navigation.internal.aer.r rVar = com.google.android.libraries.navigation.internal.aer.r.SHUTDOWN;
        this.f18763l = rVar;
        this.f18764m = rVar;
        h();
        Iterator it = this.f18758g.values().iterator();
        while (it.hasNext()) {
            ((dj) it.next()).f18752a.c();
        }
        this.f18758g.clear();
    }

    final void f(com.google.android.libraries.navigation.internal.aer.aw awVar, com.google.android.libraries.navigation.internal.aer.s sVar) {
        com.google.android.libraries.navigation.internal.aer.r rVar;
        dj djVar = (dj) this.f18758g.get(k(awVar));
        if (djVar == null || djVar.f18752a != awVar || (rVar = sVar.f18461a) == com.google.android.libraries.navigation.internal.aer.r.SHUTDOWN) {
            return;
        }
        com.google.android.libraries.navigation.internal.aer.r rVar2 = com.google.android.libraries.navigation.internal.aer.r.IDLE;
        if (rVar == rVar2) {
            this.f18757f.e();
        }
        djVar.b(rVar);
        com.google.android.libraries.navigation.internal.aer.r rVar3 = this.f18763l;
        com.google.android.libraries.navigation.internal.aer.r rVar4 = com.google.android.libraries.navigation.internal.aer.r.TRANSIENT_FAILURE;
        if (rVar3 == rVar4 || this.f18764m == rVar4) {
            if (rVar == com.google.android.libraries.navigation.internal.aer.r.CONNECTING) {
                return;
            }
            if (rVar == rVar2) {
                d();
                return;
            }
        }
        int iOrdinal = rVar.ordinal();
        if (iOrdinal == 0) {
            com.google.android.libraries.navigation.internal.aer.r rVar5 = com.google.android.libraries.navigation.internal.aer.r.CONNECTING;
            this.f18763l = rVar5;
            j(rVar5, new dh(com.google.android.libraries.navigation.internal.aer.as.f18344a));
            return;
        }
        if (iOrdinal == 1) {
            h();
            for (dj djVar2 : this.f18758g.values()) {
                if (!djVar2.f18752a.equals(djVar.f18752a)) {
                    djVar2.f18752a.c();
                }
            }
            this.f18758g.clear();
            com.google.android.libraries.navigation.internal.aer.r rVar6 = com.google.android.libraries.navigation.internal.aer.r.READY;
            djVar.b(rVar6);
            this.f18758g.put(k(djVar.f18752a), djVar);
            this.f18759h.h(k(awVar));
            this.f18763l = rVar6;
            g(djVar);
            return;
        }
        if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                throw new IllegalArgumentException("Unsupported state:".concat(String.valueOf(rVar)));
            }
            this.f18759h.d();
            this.f18763l = rVar2;
            j(rVar2, new di(this, this));
            return;
        }
        if (this.f18759h.g() && ((dj) this.f18758g.get(this.f18759h.c())).f18752a == awVar && this.f18759h.f()) {
            h();
            d();
        }
        df dfVar = this.f18759h;
        if (dfVar == null || dfVar.g() || this.f18758g.size() < this.f18759h.a()) {
            return;
        }
        Iterator it = this.f18758g.values().iterator();
        while (it.hasNext()) {
            if (!((dj) it.next()).f18755d) {
                return;
            }
        }
        com.google.android.libraries.navigation.internal.aer.r rVar7 = com.google.android.libraries.navigation.internal.aer.r.TRANSIENT_FAILURE;
        this.f18763l = rVar7;
        j(rVar7, new dh(com.google.android.libraries.navigation.internal.aer.as.a(sVar.f18462b)));
        int i7 = this.f18761j + 1;
        this.f18761j = i7;
        if (i7 >= this.f18759h.a() || this.f18762k) {
            this.f18762k = false;
            this.f18761j = 0;
            this.f18757f.e();
        }
    }

    public final void g(dj djVar) {
        com.google.android.libraries.navigation.internal.aer.r rVar = djVar.f18753b;
        com.google.android.libraries.navigation.internal.aer.r rVar2 = com.google.android.libraries.navigation.internal.aer.r.READY;
        if (rVar != rVar2) {
            return;
        }
        if (djVar.a() == rVar2) {
            j(rVar2, new com.google.android.libraries.navigation.internal.aer.aq(com.google.android.libraries.navigation.internal.aer.as.b(djVar.f18752a)));
            return;
        }
        com.google.android.libraries.navigation.internal.aer.r rVarA = djVar.a();
        com.google.android.libraries.navigation.internal.aer.r rVar3 = com.google.android.libraries.navigation.internal.aer.r.TRANSIENT_FAILURE;
        if (rVarA == rVar3) {
            j(rVar3, new dh(com.google.android.libraries.navigation.internal.aer.as.a(djVar.f18754c.f18740a.f18462b)));
        } else if (this.f18764m != rVar3) {
            j(djVar.a(), new dh(com.google.android.libraries.navigation.internal.aer.as.f18344a));
        }
    }
}
