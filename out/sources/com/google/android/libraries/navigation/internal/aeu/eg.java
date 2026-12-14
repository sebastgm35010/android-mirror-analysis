package com.google.android.libraries.navigation.internal.aeu;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class eg extends com.google.android.libraries.navigation.internal.aer.bx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f18815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f18816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f18817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final h f18818d;

    public eg(boolean z6, int i7, int i8, h hVar) {
        this.f18815a = z6;
        this.f18816b = i7;
        this.f18817c = i8;
        com.google.android.libraries.navigation.internal.ya.ar.r(hVar, "autoLoadBalancerFactory");
        this.f18818d = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0047  */
    @Override // com.google.android.libraries.navigation.internal.aer.bx
    public final com.google.android.libraries.navigation.internal.aer.bs a(Map map) {
        com.google.android.libraries.navigation.internal.aer.bs bsVar;
        List listUnmodifiableList;
        String strE;
        com.google.android.libraries.navigation.internal.aer.bs bsVarB;
        Object obj;
        dy dyVar;
        cz czVar;
        Map mapI;
        try {
            h hVar = this.f18818d;
            cx cxVar = null;
            if (map != null) {
                try {
                    ArrayList arrayList = new ArrayList();
                    if (map.containsKey("loadBalancingConfig")) {
                        arrayList.addAll(br.g(map, "loadBalancingConfig"));
                    }
                    if (arrayList.isEmpty() && (strE = br.e(map, "loadBalancingPolicy")) != null) {
                        arrayList.add(Collections.singletonMap(strE.toLowerCase(Locale.ROOT), Collections.emptyMap()));
                    }
                    List<Map> listUnmodifiableList2 = Collections.unmodifiableList(arrayList);
                    if (listUnmodifiableList2 == null) {
                        listUnmodifiableList = null;
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        for (Map map2 : listUnmodifiableList2) {
                            if (map2.size() != 1) {
                                throw new RuntimeException("There are " + map2.size() + " fields in a LoadBalancingConfig object. Exactly one is expected. Config=" + String.valueOf(map2));
                            }
                            String str = (String) ((Map.Entry) map2.entrySet().iterator().next()).getKey();
                            arrayList2.add(new eh(str, br.i(map2, str)));
                        }
                        listUnmodifiableList = Collections.unmodifiableList(arrayList2);
                    }
                } catch (RuntimeException e7) {
                    bsVar = new com.google.android.libraries.navigation.internal.aer.bs(com.google.android.libraries.navigation.internal.aer.cl.f18430c.b("can't parse load balancer configuration").a(e7));
                }
            } else {
                listUnmodifiableList = null;
            }
            if (listUnmodifiableList == null || listUnmodifiableList.isEmpty()) {
                bsVarB = null;
            } else {
                com.google.android.libraries.navigation.internal.aer.bc bcVar = hVar.f18838a;
                ArrayList arrayList3 = new ArrayList();
                Iterator it = listUnmodifiableList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        bsVar = new com.google.android.libraries.navigation.internal.aer.bs(com.google.android.libraries.navigation.internal.aer.cl.f18430c.b(com.google.android.libraries.navigation.internal.b.b.n(arrayList3, "None of ", " specified by Service Config are available.")));
                        bsVarB = bsVar;
                        break;
                    }
                    eh ehVar = (eh) it.next();
                    String str2 = ehVar.f18819a;
                    com.google.android.libraries.navigation.internal.aer.ba baVarA = bcVar.a(str2);
                    if (baVarA != null) {
                        if (!arrayList3.isEmpty()) {
                            Logger.getLogger(ej.class.getName()).logp(Level.FINEST, "io.grpc.internal.ServiceConfigUtil", "selectLbPolicyFromList", "{0} specified by Service Config are not available", arrayList3);
                        }
                        bsVarB = baVarA.b(ehVar.f18820b);
                        if (bsVarB.f18388a != null) {
                            break;
                        }
                        bsVarB = new com.google.android.libraries.navigation.internal.aer.bs(new ei(baVarA, bsVarB.f18389b));
                        break;
                    }
                    arrayList3.add(str2);
                }
            }
            if (bsVarB == null) {
                obj = null;
            } else {
                com.google.android.libraries.navigation.internal.aer.cl clVar = bsVarB.f18388a;
                if (clVar != null) {
                    return new com.google.android.libraries.navigation.internal.aer.bs(clVar);
                }
                obj = bsVarB.f18389b;
            }
            boolean z6 = this.f18815a;
            int i7 = this.f18816b;
            int i8 = this.f18817c;
            if (!z6 || map == null || (mapI = br.i(map, "retryThrottling")) == null) {
                dyVar = null;
            } else {
                float fFloatValue = br.b(mapI, "maxTokens").floatValue();
                float fFloatValue2 = br.b(mapI, "tokenRatio").floatValue();
                com.google.android.libraries.navigation.internal.ya.ar.l(fFloatValue > 0.0f, "maxToken should be greater than zero");
                com.google.android.libraries.navigation.internal.ya.ar.l(fFloatValue2 > 0.0f, "tokenRatio should be greater than zero");
                dyVar = new dy(fFloatValue, fFloatValue2);
            }
            HashMap map3 = new HashMap();
            HashMap map4 = new HashMap();
            Map mapI2 = map == null ? null : br.i(map, "healthCheckConfig");
            List<Map> listG = br.g(map, "methodConfig");
            if (listG == null) {
                czVar = new cz(null, map3, map4, dyVar, obj, mapI2);
            } else {
                for (Map map5 : listG) {
                    cx cxVar2 = new cx(map5, z6, i7, i8);
                    List<Map> listG2 = br.g(map5, "name");
                    if (listG2 == null || listG2.isEmpty()) {
                        z6 = z6;
                    } else {
                        for (Map map6 : listG2) {
                            String strE2 = br.e(map6, "service");
                            boolean z7 = z6;
                            String strE3 = br.e(map6, "method");
                            if (com.google.android.libraries.navigation.internal.ya.aq.c(strE2)) {
                                com.google.android.libraries.navigation.internal.ya.ar.f(com.google.android.libraries.navigation.internal.ya.aq.c(strE3), "missing service name for method %s", strE3);
                                com.google.android.libraries.navigation.internal.ya.ar.f(cxVar == null, "Duplicate default method config in service config %s", map);
                                cxVar = cxVar2;
                            } else if (com.google.android.libraries.navigation.internal.ya.aq.c(strE3)) {
                                com.google.android.libraries.navigation.internal.ya.ar.f(!map4.containsKey(strE2), "Duplicate service %s", strE2);
                                map4.put(strE2, cxVar2);
                            } else {
                                com.google.android.libraries.navigation.internal.ya.ar.r(strE2, "fullServiceName");
                                com.google.android.libraries.navigation.internal.ya.ar.r(strE3, "methodName");
                                String str3 = strE2 + "/" + strE3;
                                com.google.android.libraries.navigation.internal.ya.ar.f(!map3.containsKey(str3), "Duplicate method name %s", str3);
                                map3.put(str3, cxVar2);
                            }
                            z6 = z7;
                        }
                    }
                }
                czVar = new cz(cxVar, map3, map4, dyVar, obj, mapI2);
            }
            return new com.google.android.libraries.navigation.internal.aer.bs(czVar);
        } catch (RuntimeException e8) {
            return new com.google.android.libraries.navigation.internal.aer.bs(com.google.android.libraries.navigation.internal.aer.cl.f18430c.b("failed to parse service config").a(e8));
        }
    }
}
