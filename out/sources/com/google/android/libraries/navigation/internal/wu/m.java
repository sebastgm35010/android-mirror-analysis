package com.google.android.libraries.navigation.internal.wu;

import com.google.android.libraries.navigation.internal.yc.fs;
import com.google.android.libraries.navigation.internal.yc.mm;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class m implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f39098a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentMap f39099b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConcurrentMap f39100c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConcurrentMap f39101d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConcurrentMap f39102e = new ConcurrentHashMap();

    /* JADX WARN: Code duplicated, block: B:24:0x007b  */
    public static void a(com.google.android.libraries.navigation.internal.kq.j jVar, com.google.android.libraries.navigation.internal.ya.br brVar) {
        String str;
        int[] iArr;
        int[] iArr2;
        byte[][] bArr;
        byte[][] bArr2;
        byte[] bArr3;
        int[] iArr3;
        int[] iArr4;
        byte[][] bArr4;
        byte[][] bArr5;
        com.google.android.libraries.navigation.internal.ls.l lVar;
        byte[][] bArr6;
        int[] iArr5;
        byte[][] bArr7;
        int[] iArr6;
        ArrayList<com.google.android.libraries.navigation.internal.ls.l> arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        if (!jVar.f27775h.isEmpty()) {
            for (h hVar : (Set) brVar.a()) {
                arrayList.add(hVar.f39091a);
                hashSet.add(hVar.f39092b);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        int i7 = 0;
        if (arrayList.size() == 1) {
            lVar = (com.google.android.libraries.navigation.internal.ls.l) arrayList.get(0);
        } else {
            if (!arrayList.isEmpty()) {
                String str2 = ((com.google.android.libraries.navigation.internal.ls.l) arrayList.get(0)).f28500b;
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str = arrayList.isEmpty() ? "" : ((com.google.android.libraries.navigation.internal.ls.l) arrayList.get(0)).f28500b;
                    } else if (!com.google.android.libraries.navigation.internal.ls.ak.a(str2, ((com.google.android.libraries.navigation.internal.ls.l) it.next()).f28500b)) {
                    }
                }
            } else if (arrayList.isEmpty()) {
            }
            String str3 = str;
            byte[][] bArrA = com.google.android.libraries.navigation.internal.ls.l.a(arrayList, new com.google.android.libraries.navigation.internal.ls.k() { // from class: com.google.android.libraries.navigation.internal.ls.g
                @Override // com.google.android.libraries.navigation.internal.ls.k
                public final byte[][] a(l lVar2) {
                    return lVar2.f28502d;
                }
            });
            byte[][] bArrA2 = com.google.android.libraries.navigation.internal.ls.l.a(arrayList, new com.google.android.libraries.navigation.internal.ls.k() { // from class: com.google.android.libraries.navigation.internal.ls.h
                @Override // com.google.android.libraries.navigation.internal.ls.k
                public final byte[][] a(l lVar2) {
                    return lVar2.f28503e;
                }
            });
            byte[][] bArrA3 = com.google.android.libraries.navigation.internal.ls.l.a(arrayList, new com.google.android.libraries.navigation.internal.ls.k() { // from class: com.google.android.libraries.navigation.internal.ls.i
                @Override // com.google.android.libraries.navigation.internal.ls.k
                public final byte[][] a(l lVar2) {
                    return lVar2.f28504f;
                }
            });
            byte[][] bArrA4 = com.google.android.libraries.navigation.internal.ls.l.a(arrayList, new com.google.android.libraries.navigation.internal.ls.k() { // from class: com.google.android.libraries.navigation.internal.ls.j
                @Override // com.google.android.libraries.navigation.internal.ls.k
                public final byte[][] a(l lVar2) {
                    return lVar2.f28505g;
                }
            });
            boolean z6 = true;
            int length = 0;
            for (com.google.android.libraries.navigation.internal.ls.l lVar2 : arrayList) {
                if (lVar2 != null && (iArr6 = lVar2.f28506h) != null) {
                    length += iArr6.length;
                    z6 = false;
                }
            }
            if (z6) {
                iArr = null;
            } else {
                iArr = new int[length];
                int i8 = 0;
                for (com.google.android.libraries.navigation.internal.ls.l lVar3 : arrayList) {
                    if (lVar3 != null && (iArr2 = lVar3.f28506h) != null) {
                        int i9 = 0;
                        while (i9 < iArr2.length) {
                            iArr[i8] = iArr2[i9];
                            i9++;
                            i8++;
                        }
                    }
                }
            }
            int length2 = 0;
            boolean z7 = true;
            for (com.google.android.libraries.navigation.internal.ls.l lVar4 : arrayList) {
                if (lVar4 != null && lVar4.f28501c != null) {
                    length2++;
                    z7 = false;
                }
                if (lVar4 != null && (bArr7 = lVar4.f28507i) != null) {
                    length2 += bArr7.length;
                    z7 = false;
                }
            }
            if (z7) {
                bArr = null;
            } else {
                byte[][] bArr8 = new byte[length2][];
                int i10 = 0;
                for (com.google.android.libraries.navigation.internal.ls.l lVar5 : arrayList) {
                    if (lVar5 != null && (bArr3 = lVar5.f28501c) != null) {
                        bArr8[i10] = bArr3;
                        i10++;
                    }
                    if (lVar5 != null && (bArr2 = lVar5.f28507i) != null) {
                        int i11 = i7;
                        while (i11 < bArr2.length) {
                            bArr8[i10] = bArr2[i11];
                            i11++;
                            i10++;
                        }
                    }
                    i7 = 0;
                }
                bArr = bArr8;
            }
            boolean z8 = true;
            int length3 = 0;
            for (com.google.android.libraries.navigation.internal.ls.l lVar6 : arrayList) {
                if (lVar6 != null && (iArr5 = lVar6.f28508j) != null) {
                    length3 += iArr5.length;
                    z8 = false;
                }
            }
            if (z8) {
                iArr3 = null;
            } else {
                int[] iArr7 = new int[length3];
                int i12 = 0;
                for (Iterator it2 = arrayList.iterator(); it2.hasNext(); it2 = it2) {
                    com.google.android.libraries.navigation.internal.ls.l lVar7 = (com.google.android.libraries.navigation.internal.ls.l) it2.next();
                    if (lVar7 != null && (iArr4 = lVar7.f28508j) != null) {
                        int i13 = 0;
                        while (i13 < iArr4.length) {
                            iArr7[i12] = iArr4[i13];
                            i13++;
                            i12++;
                        }
                    }
                }
                iArr3 = iArr7;
            }
            boolean z9 = true;
            int length4 = 0;
            for (com.google.android.libraries.navigation.internal.ls.l lVar8 : arrayList) {
                if (lVar8 != null && (bArr6 = lVar8.f28509k) != null) {
                    length4 += bArr6.length;
                    z9 = false;
                }
            }
            if (z9) {
                bArr4 = null;
            } else {
                byte[][] bArr9 = new byte[length4][];
                int i14 = 0;
                for (Iterator it3 = arrayList.iterator(); it3.hasNext(); it3 = it3) {
                    com.google.android.libraries.navigation.internal.ls.l lVar9 = (com.google.android.libraries.navigation.internal.ls.l) it3.next();
                    if (lVar9 != null && (bArr5 = lVar9.f28509k) != null) {
                        for (byte[] bArr10 : bArr5) {
                            if (bArr10 != null) {
                                bArr9[i14] = bArr10;
                                i14++;
                            }
                        }
                    }
                }
                bArr4 = bArr9;
            }
            lVar = new com.google.android.libraries.navigation.internal.ls.l(str3, null, bArrA, bArrA2, bArrA3, bArrA4, iArr, bArr, iArr3, bArr4);
        }
        if (jVar.f27768a.c()) {
            throw new IllegalArgumentException("addExperimentTokens forbidden on deidentified logger");
        }
        if (jVar.f27774g == null) {
            jVar.f27774g = new HashSet();
        }
        jVar.f27774g.addAll(hashSet);
        if (jVar.f27768a.c()) {
            throw new IllegalArgumentException("addExperimentTokens forbidden on deidentified logger");
        }
        if (lVar == null) {
            return;
        }
        if (jVar.f27772e == null) {
            jVar.f27772e = new ArrayList();
        }
        jVar.f27772e.add(lVar);
    }

    public static final void b(h hVar, Object obj, ConcurrentMap concurrentMap) {
        Set set = (Set) concurrentMap.putIfAbsent(obj, new mm(hVar));
        if (set != null) {
            fs fsVar = new fs();
            fsVar.k(set);
            fsVar.c(hVar);
            concurrentMap.put(obj, fsVar.i());
        }
    }
}
