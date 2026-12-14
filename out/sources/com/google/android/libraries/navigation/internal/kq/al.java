package com.google.android.libraries.navigation.internal.kq;

import androidx.annotation.VisibleForTesting;
import androidx.collection.LongSparseArray;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cy;
import com.google.android.libraries.navigation.internal.kz.ba;
import com.google.android.libraries.navigation.internal.ya.br;
import com.mapbox.search.result.SearchAddress;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Future;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes4.dex */
public final class al {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ReentrantReadWriteLock f27709d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile int f27710e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Future f27711f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f27712g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f27713h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ad f27714i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashSet f27715j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ld.d f27716k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f27717m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final k f27718n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private volatile ah f27719o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f27705a = new aa(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Charset f27708l = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @VisibleForTesting
    static final ad f27706b = new ad();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ad f27707c = new ad();

    @VisibleForTesting
    public al(k kVar, String str, com.google.android.libraries.navigation.internal.ld.d dVar) {
        this.f27709d = new ReentrantReadWriteLock();
        this.f27713h = new TreeMap();
        this.f27714i = f27706b;
        this.f27715j = new LinkedHashSet();
        this.f27719o = null;
        this.f27718n = kVar;
        ba.j("GMM_REALTIME_COUNTERS");
        this.f27717m = "GMM_REALTIME_COUNTERS";
        ba.a(true);
        ba.j(dVar);
        this.f27716k = dVar;
        this.f27712g = dVar.a();
    }

    public static long a(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes(f27708l));
            return ByteBuffer.wrap(messageDigest.digest()).getLong();
        } catch (NoSuchAlgorithmException e7) {
            throw new IllegalStateException(e7);
        }
    }

    public final w b(String str, br brVar) {
        this.f27709d.writeLock().lock();
        try {
            w wVar = (w) brVar.a();
            this.f27713h.put(str, wVar);
            return wVar;
        } finally {
            this.f27709d.writeLock().unlock();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.libraries.navigation.internal.kq.t] */
    public final ac c(String str) {
        ReentrantReadWriteLock reentrantReadWriteLock;
        ?? r6 = new Object() { // from class: com.google.android.libraries.navigation.internal.kq.t
            public final w a(final String str2) {
                final al alVar = this.f27789a;
                return (ac) alVar.b(str2, new br() { // from class: com.google.android.libraries.navigation.internal.kq.r
                    @Override // com.google.android.libraries.navigation.internal.ya.br
                    public final Object a() {
                        return new ac(alVar, str2);
                    }
                });
            }
        };
        this.f27709d.writeLock().lock();
        try {
            w wVarA = (w) this.f27713h.get(str);
            if (wVarA == null) {
                wVarA = r6.a(str);
                reentrantReadWriteLock = this.f27709d;
            } else {
                reentrantReadWriteLock = this.f27709d;
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            return (ac) wVarA;
        } finally {
            this.f27709d.writeLock().unlock();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.libraries.navigation.internal.kq.s] */
    public final ak d(String str, x xVar) {
        y yVarA;
        ?? r6 = new Object() { // from class: com.google.android.libraries.navigation.internal.kq.s
            public final y a(final String str2, final x xVar2) {
                final al alVar = this.f27788a;
                return (ak) alVar.b(str2, new br() { // from class: com.google.android.libraries.navigation.internal.kq.u
                    @Override // com.google.android.libraries.navigation.internal.ya.br
                    public final Object a() {
                        return new ak(alVar, str2, xVar2);
                    }
                });
            }
        };
        this.f27709d.writeLock().lock();
        try {
            w wVar = (w) this.f27713h.get(str);
            if (wVar == null) {
                yVarA = r6.a(str, xVar);
            } else {
                try {
                    y yVar = (y) wVar;
                    if (!xVar.equals(yVar.f27801f)) {
                        throw new IllegalArgumentException("alias mismatch: " + str);
                    }
                    yVarA = yVar;
                } catch (ClassCastException e7) {
                    throw new IllegalArgumentException("another type of counter exists with name: " + str, e7);
                }
            }
            this.f27709d.writeLock().unlock();
            return (ak) yVarA;
        } catch (Throwable th) {
            this.f27709d.writeLock().unlock();
            throw th;
        }
    }

    public final void e() {
        this.f27709d.writeLock().lock();
        try {
            al alVar = new al(this);
            this.f27709d.writeLock().unlock();
            int size = alVar.f27715j.size();
            j[] jVarArr = new j[size];
            Iterator it = alVar.f27715j.iterator();
            int i7 = 0;
            while (it.hasNext()) {
                ad adVar = (ad) it.next();
                k kVar = alVar.f27718n;
                ba.j(adVar);
                af afVar = new af(alVar, adVar);
                ArrayList arrayList = new ArrayList(afVar.f27700b.f27713h.size());
                for (w wVar : afVar.f27700b.f27713h.values()) {
                    if (wVar.f27798c.containsKey(afVar.f27699a)) {
                        arrayList.add(wVar);
                    }
                }
                com.google.android.libraries.navigation.internal.aee.l lVar = (com.google.android.libraries.navigation.internal.aee.l) com.google.android.libraries.navigation.internal.aee.m.f16118a.q();
                long j7 = afVar.f27700b.f27712g;
                if (!lVar.f15117b.G()) {
                    lVar.x();
                }
                com.google.android.libraries.navigation.internal.aee.m mVar = (com.google.android.libraries.navigation.internal.aee.m) lVar.f15117b;
                mVar.f16120b |= 1;
                mVar.f16121c = j7;
                ba.f(!f27707c.equals(afVar.f27699a));
                if (!f27706b.equals(afVar.f27699a)) {
                    cy cyVar = afVar.f27699a.f27698a;
                    ba.j(cyVar);
                    com.google.android.libraries.navigation.internal.adh.x xVarK = cyVar.k();
                    if (!lVar.f15117b.G()) {
                        lVar.x();
                    }
                    com.google.android.libraries.navigation.internal.aee.m mVar2 = (com.google.android.libraries.navigation.internal.aee.m) lVar.f15117b;
                    mVar2.f16120b |= 4;
                    mVar2.f16123e = xVarK;
                }
                int size2 = arrayList.size();
                int i8 = 0;
                while (i8 < size2) {
                    w wVar2 = (w) arrayList.get(i8);
                    LongSparseArray longSparseArray = (LongSparseArray) wVar2.f27798c.get(afVar.f27699a);
                    ba.j(longSparseArray);
                    com.google.android.libraries.navigation.internal.aee.j jVar = (com.google.android.libraries.navigation.internal.aee.j) com.google.android.libraries.navigation.internal.aee.k.f16113a.q();
                    long jA = a(wVar2.f27796a);
                    if (!jVar.f15117b.G()) {
                        jVar.x();
                    }
                    com.google.android.libraries.navigation.internal.aee.k kVar2 = (com.google.android.libraries.navigation.internal.aee.k) jVar.f15117b;
                    Iterator it2 = it;
                    kVar2.f16115b = 1;
                    kVar2.f16116c = Long.valueOf(jA);
                    ArrayList arrayList2 = new ArrayList(longSparseArray.size());
                    af afVar2 = afVar;
                    int i9 = 0;
                    while (i9 < longSparseArray.size()) {
                        com.google.android.libraries.navigation.internal.aee.h hVar = (com.google.android.libraries.navigation.internal.aee.h) com.google.android.libraries.navigation.internal.aee.i.f16108a.q();
                        ArrayList arrayList3 = arrayList;
                        int i10 = size2;
                        long j8 = ((long[]) longSparseArray.valueAt(i9))[0];
                        if (!hVar.f15117b.G()) {
                            hVar.x();
                        }
                        com.google.android.libraries.navigation.internal.aee.i iVar = (com.google.android.libraries.navigation.internal.aee.i) hVar.f15117b;
                        al alVar2 = alVar;
                        iVar.f16110b |= 2;
                        iVar.f16112d = j8;
                        long jKeyAt = longSparseArray.keyAt(i9);
                        if (wVar2 instanceof ac) {
                            ba.f(jKeyAt == 0);
                        } else {
                            if (!hVar.f15117b.G()) {
                                hVar.x();
                            }
                            com.google.android.libraries.navigation.internal.aee.i iVar2 = (com.google.android.libraries.navigation.internal.aee.i) hVar.f15117b;
                            iVar2.f16110b |= 1;
                            iVar2.f16111c = jKeyAt;
                        }
                        arrayList2.add((com.google.android.libraries.navigation.internal.aee.i) hVar.v());
                        i9++;
                        alVar = alVar2;
                        arrayList = arrayList3;
                        size2 = i10;
                    }
                    al alVar3 = alVar;
                    ArrayList arrayList4 = arrayList;
                    int i11 = size2;
                    Collections.sort(arrayList2, new Comparator() { // from class: com.google.android.libraries.navigation.internal.kq.ae
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            return Long.compare(((com.google.android.libraries.navigation.internal.aee.i) obj).f16111c, ((com.google.android.libraries.navigation.internal.aee.i) obj2).f16111c);
                        }
                    });
                    if (!jVar.f15117b.G()) {
                        jVar.x();
                    }
                    com.google.android.libraries.navigation.internal.aee.k kVar3 = (com.google.android.libraries.navigation.internal.aee.k) jVar.f15117b;
                    bz bzVar = kVar3.f16117d;
                    if (!bzVar.c()) {
                        kVar3.f16117d = bi.y(bzVar);
                    }
                    com.google.android.libraries.navigation.internal.adh.b.n(arrayList2, kVar3.f16117d);
                    com.google.android.libraries.navigation.internal.aee.k kVar4 = (com.google.android.libraries.navigation.internal.aee.k) jVar.v();
                    if (!lVar.f15117b.G()) {
                        lVar.x();
                    }
                    com.google.android.libraries.navigation.internal.aee.m mVar3 = (com.google.android.libraries.navigation.internal.aee.m) lVar.f15117b;
                    kVar4.getClass();
                    bz bzVar2 = mVar3.f16122d;
                    if (!bzVar2.c()) {
                        mVar3.f16122d = bi.y(bzVar2);
                    }
                    mVar3.f16122d.add(kVar4);
                    i8++;
                    afVar = afVar2;
                    alVar = alVar3;
                    it = it2;
                    arrayList = arrayList4;
                    size2 = i11;
                }
                jVarArr[i7] = kVar.e((com.google.android.libraries.navigation.internal.aee.m) lVar.v());
                i7++;
                alVar = alVar;
            }
            al alVar4 = alVar;
            com.google.android.libraries.navigation.internal.kv.t tVarB = null;
            for (int i12 = 0; i12 < size; i12++) {
                j jVar2 = jVarArr[i12];
                jVar2.f27775h = alVar4.f27717m;
                tVarB = jVar2.b();
            }
            if (tVarB != null) {
                return;
            }
            com.google.android.libraries.navigation.internal.kv.u.a(com.google.android.libraries.navigation.internal.kv.ac.f27907a);
        } catch (Throwable th) {
            this.f27709d.writeLock().unlock();
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        this.f27709d.readLock().lock();
        try {
            sb.append("{");
            new com.google.android.libraries.navigation.internal.ya.ah(SearchAddress.SEPARATOR).g(sb, this.f27715j);
            sb.append("}\n");
            new com.google.android.libraries.navigation.internal.ya.ah("\n").g(sb, this.f27713h.values());
            return sb.toString();
        } finally {
            this.f27709d.readLock().unlock();
        }
    }

    private al(al alVar) {
        w zVar;
        this(alVar.f27718n, alVar.f27717m, alVar.f27716k);
        ReentrantReadWriteLock.WriteLock writeLock = alVar.f27709d.writeLock();
        writeLock.lock();
        try {
            this.f27714i = alVar.f27714i;
            this.f27712g = alVar.f27712g;
            for (Map.Entry entry : alVar.f27713h.entrySet()) {
                Map map = this.f27713h;
                String str = (String) entry.getKey();
                w wVar = (w) entry.getValue();
                if (wVar instanceof ac) {
                    zVar = new ac(this, (ac) wVar);
                } else if (wVar instanceof ak) {
                    zVar = new ak(this, (ak) wVar);
                } else if (wVar instanceof ag) {
                    zVar = new ag(this, (ag) wVar);
                } else if (wVar instanceof ai) {
                    zVar = new ai(this, (ai) wVar);
                } else if (wVar instanceof z) {
                    zVar = new z(this, (z) wVar);
                } else {
                    throw new IllegalArgumentException("Unknown counter type: ".concat(String.valueOf(wVar)));
                }
                map.put(str, zVar);
            }
            this.f27715j.addAll(alVar.f27715j);
            alVar.f27715j.clear();
            alVar.f27712g = this.f27716k.a();
            writeLock.unlock();
        } catch (Throwable th) {
            writeLock.unlock();
            throw th;
        }
    }
}
