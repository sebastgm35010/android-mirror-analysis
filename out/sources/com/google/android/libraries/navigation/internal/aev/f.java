package com.google.android.libraries.navigation.internal.aev;

import com.google.android.libraries.navigation.internal.aer.aq;
import com.google.android.libraries.navigation.internal.aer.ar;
import com.google.android.libraries.navigation.internal.aer.as;
import com.google.android.libraries.navigation.internal.aer.au;
import com.google.android.libraries.navigation.internal.aer.av;
import com.google.android.libraries.navigation.internal.aer.az;
import com.google.android.libraries.navigation.internal.aer.ba;
import com.google.android.libraries.navigation.internal.aer.cl;
import com.google.android.libraries.navigation.internal.aer.r;
import com.google.android.libraries.navigation.internal.aer.z;
import com.google.android.libraries.navigation.internal.aeu.dq;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f extends az {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Logger f18877e = Logger.getLogger(f.class.getName());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ar f18879g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected boolean f18880h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected r f18882j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f18878f = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final ba f18881i = new dq();

    protected f(ar arVar) {
        this.f18879g = arVar;
        f18877e.logp(Level.FINE, "io.grpc.util.MultiChildLoadBalancer", "<init>", "Created");
    }

    @Override // com.google.android.libraries.navigation.internal.aer.az
    public final cl a(av avVar) {
        b bVar;
        e eVar;
        z zVar;
        cl clVar;
        try {
            this.f18880h = true;
            f18877e.logp(Level.FINE, "io.grpc.util.MultiChildLoadBalancer", "acceptResolvedAddressesInternal", "Received resolution result: {0}", avVar);
            HashMap map = new HashMap();
            Iterator it = avVar.f18352a.iterator();
            while (it.hasNext()) {
                e eVar2 = new e((z) it.next());
                d dVar = (d) this.f18878f.get(eVar2);
                if (dVar != null) {
                    map.put(eVar2, dVar);
                } else {
                    map.put(eVar2, new d(this, eVar2, this.f18881i, new aq(as.f18344a)));
                }
            }
            if (map.isEmpty()) {
                cl clVarB = cl.f18433f.b("NameResolver returned no usable address. ".concat(avVar.toString()));
                b(clVarB);
                bVar = new b(clVarB, null);
            } else {
                for (Map.Entry entry : map.entrySet()) {
                    Object key = entry.getKey();
                    if (!this.f18878f.containsKey(key)) {
                        this.f18878f.put(key, (d) entry.getValue());
                    }
                }
                for (Map.Entry entry2 : map.entrySet()) {
                    d dVar2 = (d) this.f18878f.get(entry2.getKey());
                    Object key2 = entry2.getKey();
                    if (key2 instanceof z) {
                        eVar = new e((z) key2);
                    } else {
                        com.google.android.libraries.navigation.internal.ya.ar.b(key2 instanceof e, "key is wrong type");
                        eVar = (e) key2;
                    }
                    Iterator it2 = avVar.f18352a.iterator();
                    do {
                        if (!it2.hasNext()) {
                            zVar = null;
                            break;
                        }
                        zVar = (z) it2.next();
                    } while (!eVar.equals(new e(zVar)));
                    com.google.android.libraries.navigation.internal.ya.ar.r(zVar, String.valueOf(key2).concat(" no longer present in load balancer children"));
                    au auVar = new au();
                    auVar.f18349a = avVar.f18352a;
                    auVar.f18350b = avVar.f18353b;
                    auVar.f18351c = avVar.f18354c;
                    auVar.f18349a = Collections.singletonList(zVar);
                    com.google.android.libraries.navigation.internal.aer.a aVar = new com.google.android.libraries.navigation.internal.aer.a(com.google.android.libraries.navigation.internal.aer.c.f18396a);
                    aVar.b(az.f18358d, Boolean.TRUE);
                    auVar.f18350b = aVar.a();
                    auVar.f18351c = null;
                    dVar2.f18871b.c(auVar.a());
                }
                cl clVar2 = cl.f18429b;
                Set setKeySet = map.keySet();
                ArrayList arrayList = new ArrayList();
                er erVarO = er.o(this.f18878f.keySet());
                int size = erVarO.size();
                for (int i7 = 0; i7 < size; i7++) {
                    Object obj = erVarO.get(i7);
                    if (!setKeySet.contains(obj)) {
                        arrayList.add((d) this.f18878f.remove(obj));
                    }
                }
                bVar = new b(clVar2, arrayList);
            }
            if (bVar.f18867a.c()) {
                g();
                Iterator it3 = bVar.f18868b.iterator();
                while (it3.hasNext()) {
                    ((d) it3.next()).a();
                }
                clVar = bVar.f18867a;
            } else {
                clVar = bVar.f18867a;
            }
            this.f18880h = false;
            return clVar;
        } catch (Throwable th) {
            this.f18880h = false;
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aer.az
    public final void b(cl clVar) {
        if (this.f18882j != r.READY) {
            this.f18879g.f(r.TRANSIENT_FAILURE, new aq(as.a(clVar)));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aer.az
    public final void e() {
        f18877e.logp(Level.FINE, "io.grpc.util.MultiChildLoadBalancer", "shutdown", "Shutdown");
        Iterator it = this.f18878f.values().iterator();
        while (it.hasNext()) {
            ((d) it.next()).a();
        }
        this.f18878f.clear();
    }

    public final Collection f() {
        return this.f18878f.values();
    }

    protected abstract void g();
}
