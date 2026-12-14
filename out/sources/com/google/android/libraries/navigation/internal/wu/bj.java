package com.google.android.libraries.navigation.internal.wu;

import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.gf;
import com.google.android.libraries.navigation.internal.yc.lc;
import com.google.android.libraries.navigation.internal.yc.lw;
import com.google.android.libraries.navigation.internal.yc.nj;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class bj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bm f39035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.wt.k f39036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ez f39037c;

    /* JADX WARN: Code duplicated, block: B:150:0x0315  */
    public bj(bm bmVar, com.google.android.libraries.navigation.internal.wt.k kVar) {
        String str;
        com.google.android.libraries.navigation.internal.wt.g gVar;
        ez ezVarC;
        ez ezVarC2;
        long jCharAt;
        long jLongValue;
        int i7 = 1;
        com.google.android.libraries.navigation.internal.ya.ar.k((bmVar != null) ^ (kVar != null));
        this.f39035a = bmVar;
        this.f39036b = kVar;
        String str2 = "__phenotype_configuration_version";
        int i8 = 5;
        if (bmVar != null) {
            ev evVarH = ez.h(bmVar.f39050g.size() + 3);
            for (bp bpVar : bmVar.f39050g) {
                int i9 = bpVar.f39061c;
                int i10 = i9 != 0 ? i9 != 2 ? i9 != 3 ? i9 != 4 ? i9 != i8 ? i9 != 6 ? 0 : bo.f39055e : bo.f39054d : bo.f39053c : bo.f39052b : bo.f39051a : bo.f39056f;
                int i11 = i10 - 1;
                if (i10 == 0) {
                    throw null;
                }
                if (i11 == 0) {
                    evVarH.e(bpVar.f39063e, Long.valueOf(i9 == 2 ? ((Long) bpVar.f39062d).longValue() : 0L));
                } else if (i11 == 1) {
                    evVarH.e(bpVar.f39063e, Boolean.valueOf(i9 == 3 ? ((Boolean) bpVar.f39062d).booleanValue() : false));
                } else if (i11 == 2) {
                    evVarH.e(bpVar.f39063e, Double.valueOf(i9 == 4 ? ((Double) bpVar.f39062d).doubleValue() : 0.0d));
                } else if (i11 == 3) {
                    evVarH.e(bpVar.f39063e, i9 == 5 ? (String) bpVar.f39062d : "");
                } else if (i11 == 4) {
                    evVarH.e(bpVar.f39063e, (i9 == 6 ? (com.google.android.libraries.navigation.internal.adh.x) bpVar.f39062d : com.google.android.libraries.navigation.internal.adh.x.f15339b).B());
                }
                i8 = 5;
            }
            evVarH.e("__phenotype_server_token", bmVar.f39048e);
            evVarH.e("__phenotype_snapshot_token", bmVar.f39046c);
            evVarH.e("__phenotype_configuration_version", Long.valueOf(bmVar.f39049f));
            ezVarC = evVarH.c();
        } else {
            com.google.android.libraries.navigation.internal.ya.ar.q(kVar);
            if (kVar.f38929c.f38908f.size() > 0) {
                gVar = kVar.f38928b;
                Collection<com.google.android.libraries.navigation.internal.wq.e> collectionValues = Collections.unmodifiableMap(kVar.f38929c.f38908f).values();
                if (collectionValues == null) {
                    ezVarC2 = lw.f40155b;
                } else {
                    ev evVar = new ev();
                    for (com.google.android.libraries.navigation.internal.wq.e eVar : collectionValues) {
                        int iA = com.google.android.libraries.navigation.internal.wq.d.a(eVar.f38894c);
                        int i12 = iA - 1;
                        if (iA == 0) {
                            throw null;
                        }
                        if (i12 != 0) {
                            if (i12 == i7) {
                                evVar.e(eVar.f38896e, Boolean.valueOf(eVar.f38894c == 2 ? ((Boolean) eVar.f38895d).booleanValue() : false));
                            } else if (i12 == 2) {
                                evVar.e(eVar.f38896e, Double.valueOf(eVar.f38894c == 3 ? ((Double) eVar.f38895d).doubleValue() : 0.0d));
                            } else if (i12 == 3) {
                                evVar.e(eVar.f38896e, eVar.f38894c == 4 ? (String) eVar.f38895d : "");
                            } else {
                                if (i12 != 4) {
                                    throw new IllegalStateException("Could not serialize Flag for override: ".concat(String.valueOf(eVar.f38896e)));
                                }
                                evVar.e(eVar.f38896e, eVar.f38894c == 5 ? (com.google.android.libraries.navigation.internal.adh.x) eVar.f38895d : com.google.android.libraries.navigation.internal.adh.x.f15339b);
                            }
                            i7 = 1;
                        } else {
                            i7 = 1;
                            evVar.e(eVar.f38896e, Long.valueOf(eVar.f38894c == 1 ? ((Long) eVar.f38895d).longValue() : 0L));
                        }
                    }
                    ezVarC2 = evVar.c();
                }
                if (ezVarC2.isEmpty()) {
                    str = "__phenotype_configuration_version";
                } else {
                    HashMap map = new HashMap(ezVarC2);
                    gf gfVar = new gf(lc.f40119a);
                    nj njVarListIterator = gVar.f38918b.listIterator();
                    while (njVarListIterator.hasNext()) {
                        com.google.android.libraries.navigation.internal.wt.f fVar = (com.google.android.libraries.navigation.internal.wt.f) njVarListIterator.next();
                        Object objRemove = map.remove(fVar.b());
                        if (objRemove == null) {
                            gfVar.n(fVar);
                        } else if ((objRemove instanceof String) || (objRemove instanceof byte[])) {
                            String str3 = str2;
                            gfVar.n(new com.google.android.libraries.navigation.internal.wt.f(fVar.f38912a, fVar.f38913b, fVar.f38914c, fVar.f38915d, objRemove));
                            str2 = str3;
                            map = map;
                        } else {
                            if (!(objRemove instanceof Boolean)) {
                                if (objRemove instanceof Long) {
                                    jLongValue = ((Long) objRemove).longValue();
                                } else {
                                    if (!(objRemove instanceof Double)) {
                                        throw new IllegalStateException("Cannot serialize override for existing flag " + fVar.b() + ": " + objRemove.toString());
                                    }
                                    jLongValue = Double.doubleToRawLongBits(((Double) objRemove).doubleValue());
                                }
                                gfVar.n(new com.google.android.libraries.navigation.internal.wt.f(fVar.f38912a, fVar.f38913b, fVar.f38914c, jLongValue, fVar.f38916e));
                            } else if (((Boolean) objRemove).booleanValue()) {
                                gfVar.n(new com.google.android.libraries.navigation.internal.wt.f(fVar.f38912a, fVar.f38913b, 1, fVar.f38915d, fVar.f38916e));
                            } else {
                                gfVar.n(new com.google.android.libraries.navigation.internal.wt.f(fVar.f38912a, fVar.f38913b, 0, fVar.f38915d, fVar.f38916e));
                            }
                            str2 = str2;
                        }
                    }
                    Map map2 = map;
                    str = str2;
                    for (String str4 : map2.keySet()) {
                        Map map3 = map2;
                        Object obj = map3.get(str4);
                        int length = str4.length();
                        if (length > 19 || length == 0) {
                            jCharAt = 0;
                            break;
                        }
                        jCharAt = str4.charAt(0) - '0';
                        if (jCharAt < 1 || jCharAt > 9) {
                            jCharAt = 0;
                            break;
                        }
                        int i13 = 1;
                        while (true) {
                            if (i13 >= length) {
                                if (jCharAt < 0 || jCharAt > 2305843009213693951L) {
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                int iCharAt = str4.charAt(i13) - '0';
                                if (!((iCharAt < 0) | (iCharAt > 9))) {
                                    jCharAt = (jCharAt * 10) + ((long) iCharAt);
                                    i13++;
                                    length = length;
                                }
                            }
                            jCharAt = 0;
                            break;
                        }
                        String str5 = jCharAt == 0 ? str4 : null;
                        if (obj instanceof String) {
                            gfVar.n(new com.google.android.libraries.navigation.internal.wt.f(jCharAt, str5, 4, 0L, obj));
                        } else if (obj instanceof byte[]) {
                            gfVar.n(new com.google.android.libraries.navigation.internal.wt.f(jCharAt, str5, 5, 0L, obj));
                        } else if (obj instanceof Boolean) {
                            if (((Boolean) obj).booleanValue()) {
                                gfVar.n(new com.google.android.libraries.navigation.internal.wt.f(jCharAt, str5, 1, 0L, null));
                            } else {
                                gfVar.n(new com.google.android.libraries.navigation.internal.wt.f(jCharAt, str5, 0, 0L, null));
                            }
                        } else if (obj instanceof Long) {
                            gfVar.n(new com.google.android.libraries.navigation.internal.wt.f(jCharAt, str5, 2, ((Long) obj).longValue(), null));
                        } else {
                            if (!(obj instanceof Double)) {
                                throw new IllegalStateException("Cannot serialize override " + str4 + ": " + String.valueOf(obj));
                            }
                            gfVar.n(new com.google.android.libraries.navigation.internal.wt.f(jCharAt, str5, 3, Double.doubleToRawLongBits(((Double) obj).doubleValue()), null));
                        }
                        map2 = map3;
                    }
                    gVar = new com.google.android.libraries.navigation.internal.wt.g(gfVar.i());
                }
            } else {
                str = "__phenotype_configuration_version";
                gVar = kVar.f38928b;
            }
            ev evVarH2 = ez.h(gVar.f38918b.size() + 3);
            nj njVarListIterator2 = gVar.f38918b.listIterator();
            while (njVarListIterator2.hasNext()) {
                com.google.android.libraries.navigation.internal.wt.f fVar2 = (com.google.android.libraries.navigation.internal.wt.f) njVarListIterator2.next();
                evVarH2.e(fVar2.b(), fVar2.a());
            }
            evVarH2.e("__phenotype_server_token", kVar.f38929c.f38906d);
            evVarH2.e("__phenotype_snapshot_token", kVar.a());
            evVarH2.e(str, Long.valueOf(kVar.f38929c.f38907e));
            ezVarC = evVarH2.c();
        }
        this.f39037c = ezVarC;
    }

    final String a() {
        bm bmVar = this.f39035a;
        if (bmVar != null) {
            return bmVar.f39046c;
        }
        com.google.android.libraries.navigation.internal.wt.k kVar = this.f39036b;
        com.google.android.libraries.navigation.internal.ya.ar.q(kVar);
        return kVar.a();
    }
}
