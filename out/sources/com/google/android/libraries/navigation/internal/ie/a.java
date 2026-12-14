package com.google.android.libraries.navigation.internal.ie;

import com.google.android.libraries.navigation.internal.adh.bq;
import com.google.android.libraries.navigation.internal.aef.em;
import com.google.android.libraries.navigation.internal.aef.en;
import com.google.android.libraries.navigation.internal.afa.bz;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f26207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ih.d f26208b = com.google.android.libraries.navigation.internal.ih.d.f26332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f26209c = 0;

    public a(e eVar) {
        this.f26207a = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:151:0x01c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x01c5 A[Catch: all -> 0x0011, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x000d, B:11:0x0014, B:13:0x001c, B:15:0x0027, B:17:0x002c, B:19:0x0039, B:21:0x003f, B:23:0x0055, B:24:0x0057, B:25:0x0062, B:27:0x0068, B:28:0x0079, B:30:0x007f, B:31:0x0093, B:33:0x0099, B:34:0x00a8, B:36:0x00b2, B:38:0x00c8, B:40:0x00d0, B:85:0x01c7, B:42:0x00e3, B:44:0x00ef, B:56:0x012a, B:58:0x0134, B:84:0x01c5, B:60:0x0145, B:62:0x0149, B:63:0x0169, B:65:0x016f, B:67:0x0175, B:69:0x0181, B:70:0x0186, B:73:0x018d, B:74:0x0193, B:76:0x0199, B:78:0x019f, B:79:0x01a9, B:81:0x01af, B:82:0x01b9, B:47:0x00fe, B:49:0x0108, B:53:0x0119, B:50:0x0113, B:52:0x0117, B:86:0x01da, B:90:0x01eb, B:91:0x01f9, B:92:0x0207, B:94:0x020d, B:96:0x0229, B:98:0x0232, B:99:0x023a, B:101:0x0240, B:104:0x0256, B:105:0x0265, B:107:0x0269, B:108:0x027a, B:110:0x0282, B:121:0x02bb, B:111:0x028f, B:114:0x0296, B:116:0x029a, B:117:0x02a0, B:119:0x02a8, B:120:0x02b2, B:122:0x02c0, B:125:0x02c7, B:130:0x02da, B:127:0x02d3, B:129:0x02d7, B:131:0x02de, B:18:0x0037, B:132:0x02e0), top: B:137:0x0003 }] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.libraries.navigation.internal.gk.d, com.google.android.libraries.navigation.internal.ie.e] */
    /* JADX WARN: Type inference failed for: r0v13, types: [com.google.android.libraries.navigation.internal.gk.d, com.google.android.libraries.navigation.internal.ie.e] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.google.android.libraries.navigation.internal.gk.d, com.google.android.libraries.navigation.internal.ie.e] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    final synchronized com.google.android.libraries.navigation.internal.ih.d a() {
        com.google.android.libraries.navigation.internal.ih.c cVar;
        Iterator it;
        Iterator it2;
        com.google.android.libraries.navigation.internal.ih.c cVar2;
        if (!com.google.android.libraries.navigation.internal.gk.b.c(this.f26207a).f16550k) {
            return com.google.android.libraries.navigation.internal.ih.d.f26332b;
        }
        if (this.f26208b.b()) {
            ?? r6 = this.f26207a;
            em emVar = em.EXPERIMENT_ATTRIBUTION_MAP;
            en enVarI = r6.I(emVar);
            com.google.android.libraries.navigation.internal.ya.an anVarI = (enVarI == null || (enVarI.f16801b & 2) == 0) ? com.google.android.libraries.navigation.internal.ya.a.f39427a : com.google.android.libraries.navigation.internal.ya.an.i(Long.valueOf(enVarI.f16805f));
            if (anVarI.g()) {
                this.f26209c = ((Long) anVarI.c()).longValue();
                com.google.android.libraries.navigation.internal.abd.q qVar = this.f26207a.I(emVar).P;
                if (qVar == null) {
                    qVar = com.google.android.libraries.navigation.internal.abd.q.f10387a;
                }
                com.google.android.libraries.navigation.internal.ih.c cVar3 = new com.google.android.libraries.navigation.internal.ih.c();
                Iterator it3 = qVar.f10389b.iterator();
                while (it3.hasNext()) {
                    com.google.android.libraries.navigation.internal.abd.d dVar = (com.google.android.libraries.navigation.internal.abd.d) it3.next();
                    com.google.android.libraries.navigation.internal.ih.c cVar4 = new com.google.android.libraries.navigation.internal.ih.c();
                    Iterator it4 = dVar.f10154c.iterator();
                    while (it4.hasNext()) {
                        com.google.android.libraries.navigation.internal.abd.s sVar = (com.google.android.libraries.navigation.internal.abd.s) it4.next();
                        bq bqVar = sVar.f10393b;
                        com.google.android.libraries.navigation.internal.za.d dVar2 = new com.google.android.libraries.navigation.internal.za.d(10);
                        Iterator<E> it5 = bqVar.iterator();
                        int iIntValue = 0;
                        while (it5.hasNext()) {
                            iIntValue += ((Integer) it5.next()).intValue();
                            dVar2.b(iIntValue);
                        }
                        com.google.android.libraries.navigation.internal.za.e eVarA = dVar2.a();
                        if (!eVarA.e()) {
                            com.google.android.libraries.navigation.internal.ih.b bVar = new com.google.android.libraries.navigation.internal.ih.b(eVarA);
                            ArrayDeque arrayDeque = new ArrayDeque();
                            arrayDeque.push(cVar4);
                            int size = sVar.f10394c.size();
                            int i7 = 0;
                            while (i7 < size) {
                                int iD = sVar.f10394c.d(i7);
                                if (iD == 0) {
                                    arrayDeque.pop();
                                    it = it3;
                                    it2 = it4;
                                } else {
                                    com.google.android.libraries.navigation.internal.ih.c cVar5 = (com.google.android.libraries.navigation.internal.ih.c) arrayDeque.peek();
                                    int i8 = size - 1;
                                    if (i7 != i8) {
                                        it = it3;
                                        it2 = it4;
                                        if (sVar.f10394c.d(i7 + 1) != 0) {
                                            com.google.android.libraries.navigation.internal.ih.d dVar3 = (com.google.android.libraries.navigation.internal.ih.d) cVar5.f26331a.p(iD);
                                            if (dVar3 != null) {
                                                if (!(dVar3 instanceof com.google.android.libraries.navigation.internal.ih.c)) {
                                                    it3 = it;
                                                    it4 = it2;
                                                    break;
                                                }
                                                cVar2 = (com.google.android.libraries.navigation.internal.ih.c) dVar3;
                                            } else {
                                                cVar2 = new com.google.android.libraries.navigation.internal.ih.c();
                                                cVar5.f26331a.a(iD, cVar2);
                                            }
                                            arrayDeque.push(cVar2);
                                        }
                                    } else {
                                        it = it3;
                                        it2 = it4;
                                    }
                                    com.google.android.libraries.navigation.internal.ih.d dVar4 = (com.google.android.libraries.navigation.internal.ih.d) cVar5.f26331a.p(iD);
                                    if (dVar4 == null) {
                                        cVar5.f26331a.a(iD, bVar);
                                    } else {
                                        if (dVar4 instanceof com.google.android.libraries.navigation.internal.ih.b) {
                                            com.google.android.libraries.navigation.internal.za.e eVar = ((com.google.android.libraries.navigation.internal.ih.b) dVar4).f26330a;
                                            bz bzVar = cVar5.f26331a;
                                            com.google.android.libraries.navigation.internal.za.d dVarC = com.google.android.libraries.navigation.internal.za.e.c(eVar.b() + eVarA.b());
                                            int i9 = 0;
                                            int i10 = 0;
                                            while (i9 < eVar.b() && i10 < eVarA.b()) {
                                                int iA = eVar.a(i9);
                                                com.google.android.libraries.navigation.internal.abd.q qVar2 = qVar;
                                                int iA2 = eVarA.a(i10);
                                                if (iA == iA2) {
                                                    dVarC.b(iA);
                                                    i9++;
                                                } else {
                                                    if (iA < iA2) {
                                                        dVarC.b(iA);
                                                        i9++;
                                                    } else {
                                                        dVarC.b(iA2);
                                                    }
                                                    qVar = qVar2;
                                                }
                                                i10++;
                                                qVar = qVar2;
                                            }
                                            qVar = qVar;
                                            while (i9 < eVar.b()) {
                                                dVarC.b(eVar.a(i9));
                                                i9++;
                                            }
                                            while (i10 < eVarA.b()) {
                                                dVarC.b(eVarA.a(i10));
                                                i10++;
                                            }
                                            bzVar.a(iD, new com.google.android.libraries.navigation.internal.ih.b(dVarC.a()));
                                        }
                                        if (i7 < i8) {
                                            i7++;
                                        }
                                        i7++;
                                        it3 = it;
                                        it4 = it2;
                                        bVar = bVar;
                                        sVar = sVar;
                                        arrayDeque = arrayDeque;
                                        size = size;
                                        qVar = qVar;
                                    }
                                    qVar = qVar;
                                    if (i7 < i8) {
                                        i7++;
                                    }
                                    i7++;
                                    it3 = it;
                                    it4 = it2;
                                    bVar = bVar;
                                    sVar = sVar;
                                    arrayDeque = arrayDeque;
                                    size = size;
                                    qVar = qVar;
                                }
                                sVar = sVar;
                                bVar = bVar;
                                arrayDeque = arrayDeque;
                                size = size;
                                i7++;
                                it3 = it;
                                it4 = it2;
                                bVar = bVar;
                                sVar = sVar;
                                arrayDeque = arrayDeque;
                                size = size;
                                qVar = qVar;
                            }
                        }
                    }
                    com.google.android.libraries.navigation.internal.abd.q qVar3 = qVar;
                    Iterator it6 = it3;
                    com.google.android.libraries.navigation.internal.ya.ar.m(cVar3.f26331a.a(dVar.f10153b, cVar4) == null, "Multiple entries for: %s", dVar.f10153b);
                    it3 = it6;
                    qVar = qVar3;
                }
                for (Map.Entry entry : Collections.unmodifiableMap(qVar.f10390c).entrySet()) {
                    int iIntValue2 = ((Integer) entry.getKey()).intValue();
                    com.google.android.libraries.navigation.internal.abd.ad adVar = (com.google.android.libraries.navigation.internal.abd.ad) entry.getValue();
                    if ((adVar.f9935b & 1) == 0) {
                        bq bqVar2 = adVar.f9936c;
                        if (bqVar2.size() >= 2) {
                            int size2 = bqVar2.size() - 1;
                            com.google.android.libraries.navigation.internal.ih.c cVar6 = cVar3;
                            for (int i11 = 0; i11 < bqVar2.size(); i11++) {
                                int iIntValue3 = ((Integer) bqVar2.get(i11)).intValue();
                                com.google.android.libraries.navigation.internal.ih.d dVar5 = (com.google.android.libraries.navigation.internal.ih.d) cVar6.f26331a.p(iIntValue3);
                                if (i11 == size2) {
                                    if (dVar5 != null) {
                                        if (!(dVar5 instanceof com.google.android.libraries.navigation.internal.ih.b)) {
                                            break;
                                        }
                                        bz bzVar2 = cVar6.f26331a;
                                        com.google.android.libraries.navigation.internal.ih.b bVar2 = (com.google.android.libraries.navigation.internal.ih.b) dVar5;
                                        com.google.android.libraries.navigation.internal.za.d dVarC2 = com.google.android.libraries.navigation.internal.za.e.c(bVar2.f26330a.b() + 1);
                                        int i12 = 0;
                                        while (true) {
                                            com.google.android.libraries.navigation.internal.za.e eVar2 = bVar2.f26330a;
                                            if (i12 == eVar2.b()) {
                                                dVarC2.b(iIntValue2);
                                                bVar2 = new com.google.android.libraries.navigation.internal.ih.b(dVarC2.a());
                                                break;
                                            }
                                            int iA3 = eVar2.a(i12);
                                            if (iA3 == iIntValue2) {
                                                break;
                                            }
                                            i12++;
                                            if (iA3 > iIntValue2) {
                                                dVarC2.b(iIntValue2);
                                                dVarC2.b(iA3);
                                                while (true) {
                                                    com.google.android.libraries.navigation.internal.za.e eVar3 = bVar2.f26330a;
                                                    if (i12 >= eVar3.b()) {
                                                        break;
                                                    }
                                                    dVarC2.b(eVar3.a(i12));
                                                    i12++;
                                                }
                                                bVar2 = new com.google.android.libraries.navigation.internal.ih.b(dVarC2.a());
                                                break;
                                            }
                                            dVarC2.b(iA3);
                                        }
                                        bzVar2.a(iIntValue3, bVar2);
                                        break;
                                    }
                                    cVar6.f26331a.a(iIntValue3, new com.google.android.libraries.navigation.internal.ih.b(com.google.android.libraries.navigation.internal.za.e.d(iIntValue2)));
                                    break;
                                }
                                if (dVar5 != null) {
                                    if (!(dVar5 instanceof com.google.android.libraries.navigation.internal.ih.c)) {
                                        break;
                                    }
                                    cVar = (com.google.android.libraries.navigation.internal.ih.c) dVar5;
                                } else {
                                    cVar = new com.google.android.libraries.navigation.internal.ih.c();
                                    cVar6.f26331a.a(iIntValue3, cVar);
                                }
                                cVar6 = cVar;
                            }
                        }
                    }
                }
                this.f26208b = cVar3;
            }
        }
        return this.f26208b;
    }

    final synchronized void b(long j7) {
        if (this.f26209c != j7) {
            this.f26209c = j7;
            this.f26208b = com.google.android.libraries.navigation.internal.ih.d.f26332b;
        }
    }
}
