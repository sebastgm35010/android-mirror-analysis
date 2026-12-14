package com.google.android.libraries.navigation.internal.xi;

import android.net.Uri;
import com.google.android.libraries.navigation.internal.ya.bq;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.mapbox.maps.plugin.locationcomponent.ModelSourceWrapper;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f39266a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f39267b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f39268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.wz.f f39269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ze.t f39270e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f39271f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.xm.a f39272g;

    public p(Executor executor, com.google.android.libraries.navigation.internal.wz.f fVar, com.google.android.libraries.navigation.internal.xm.a aVar, Map map, com.google.android.libraries.navigation.internal.xo.a aVar2) {
        com.google.android.libraries.navigation.internal.ze.t tVar;
        com.google.android.libraries.navigation.internal.ya.ar.q(executor);
        this.f39268c = executor;
        com.google.android.libraries.navigation.internal.ya.ar.q(fVar);
        this.f39269d = fVar;
        com.google.android.libraries.navigation.internal.ya.ar.q(aVar);
        this.f39272g = aVar;
        this.f39271f = map;
        com.google.android.libraries.navigation.internal.ya.ar.a(!map.isEmpty());
        if (aVar2 != null) {
            final ag agVar = new ag(aVar2, com.google.android.libraries.navigation.internal.yo.aa.f40531a);
            tVar = new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.xi.n
                @Override // com.google.android.libraries.navigation.internal.ze.t
                public final bh a(Object obj) {
                    final ag agVar2 = agVar;
                    final Uri uri = (Uri) obj;
                    return com.google.android.libraries.navigation.internal.ze.j.h(agVar2.f39213a.a(), new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.xi.af
                        @Override // com.google.android.libraries.navigation.internal.ya.aa
                        public final Object a(Object obj2) {
                            com.google.android.libraries.navigation.internal.yo.l lVarA;
                            long j7;
                            long jI;
                            String strValueOf = String.valueOf(uri);
                            String strValueOf2 = String.valueOf((String) obj2);
                            Charset charset = com.google.android.libraries.navigation.internal.ya.t.f39545b;
                            boolean zEquals = StandardCharsets.UTF_8.equals(charset);
                            com.google.android.libraries.navigation.internal.yo.m mVar = agVar2.f39214b;
                            String strConcat = strValueOf.concat(strValueOf2);
                            if (zEquals) {
                                int length = strConcat.length();
                                int i7 = 0;
                                int iG = 0;
                                int i8 = 0;
                                while (true) {
                                    int i9 = i7 + 4;
                                    j7 = 0;
                                    if (i9 > length) {
                                        break;
                                    }
                                    char cCharAt = strConcat.charAt(i7);
                                    char cCharAt2 = strConcat.charAt(i7 + 1);
                                    char cCharAt3 = strConcat.charAt(i7 + 2);
                                    char cCharAt4 = strConcat.charAt(i7 + 3);
                                    if (cCharAt >= 128 || cCharAt2 >= 128 || cCharAt3 >= 128 || cCharAt4 >= 128) {
                                        break;
                                    }
                                    iG = com.google.android.libraries.navigation.internal.yo.aa.g(iG, com.google.android.libraries.navigation.internal.yo.aa.h((cCharAt4 << 24) | (cCharAt2 << '\b') | cCharAt | (cCharAt3 << 16)));
                                    i8 += 4;
                                    i7 = i9;
                                }
                                int i10 = 0;
                                while (i7 < length) {
                                    char cCharAt5 = strConcat.charAt(i7);
                                    if (cCharAt5 < 128) {
                                        jI = j7 | (((long) cCharAt5) << i10);
                                        i8++;
                                        i10 += 8;
                                    } else if (cCharAt5 < 2048) {
                                        jI = j7 | (com.google.android.libraries.navigation.internal.yo.aa.j(cCharAt5) << i10);
                                        i8 += 2;
                                        i10 += 16;
                                    } else if (cCharAt5 < 55296 || cCharAt5 > 57343) {
                                        jI = j7 | (com.google.android.libraries.navigation.internal.yo.aa.i(cCharAt5) << i10);
                                        i8 += 3;
                                        i10 += 24;
                                    } else {
                                        int iCodePointAt = Character.codePointAt(strConcat, i7);
                                        if (iCodePointAt == cCharAt5) {
                                            lVarA = ((com.google.android.libraries.navigation.internal.yo.b) mVar).a(strConcat.toString().getBytes(charset));
                                        } else {
                                            jI = j7 | (com.google.android.libraries.navigation.internal.yo.aa.k(iCodePointAt) << i10);
                                            i8 += 4;
                                            i10 += 32;
                                            i7++;
                                        }
                                    }
                                    if (i10 >= 32) {
                                        iG = com.google.android.libraries.navigation.internal.yo.aa.g(iG, com.google.android.libraries.navigation.internal.yo.aa.h((int) jI));
                                        jI >>>= 32;
                                        i10 -= 32;
                                    }
                                    j7 = jI;
                                    i7++;
                                }
                                lVarA = com.google.android.libraries.navigation.internal.yo.aa.l(com.google.android.libraries.navigation.internal.yo.aa.h((int) j7) ^ iG, i8);
                            } else {
                                lVarA = ((com.google.android.libraries.navigation.internal.yo.b) mVar).a(strConcat.toString().getBytes(charset));
                            }
                            return lVarA.toString();
                        }
                    }, com.google.android.libraries.navigation.internal.ze.ac.INSTANCE);
                }
            };
        } else {
            tVar = new com.google.android.libraries.navigation.internal.ze.t() { // from class: com.google.android.libraries.navigation.internal.xi.o
                @Override // com.google.android.libraries.navigation.internal.ze.t
                public final bh a(Object obj) {
                    return ax.g("");
                }
            };
        }
        this.f39270e = tVar;
    }

    public final synchronized k a(m mVar) {
        k kVar;
        try {
            Uri uri = ((b) mVar).f39244a;
            kVar = (k) this.f39266a.get(uri);
            boolean z6 = true;
            if (kVar == null) {
                Uri uri2 = ((b) mVar).f39244a;
                com.google.android.libraries.navigation.internal.ya.ar.f(uri2.isHierarchical(), "Uri must be hierarchical: %s", uri2);
                String strB = com.google.android.libraries.navigation.internal.ya.aq.b(uri2.getLastPathSegment());
                int iLastIndexOf = strB.lastIndexOf(46);
                com.google.android.libraries.navigation.internal.ya.ar.f((iLastIndexOf == -1 ? "" : strB.substring(iLastIndexOf + 1)).equals("pb"), "Uri extension must be .pb: %s", uri2);
                com.google.android.libraries.navigation.internal.ya.ar.b(true, "Proto schema cannot be null");
                com.google.android.libraries.navigation.internal.ya.ar.b(((b) mVar).f39246c != null, "Handler cannot be null");
                au auVar = (au) this.f39271f.get("singleproc");
                if (auVar == null) {
                    z6 = false;
                }
                com.google.android.libraries.navigation.internal.ya.ar.f(z6, "No XDataStoreVariantFactory registered for ID %s", "singleproc");
                String strB2 = com.google.android.libraries.navigation.internal.ya.aq.b(((b) mVar).f39244a.getLastPathSegment());
                int iLastIndexOf2 = strB2.lastIndexOf(46);
                String strSubstring = iLastIndexOf2 != -1 ? strB2.substring(0, iLastIndexOf2) : strB2;
                bh bhVarI = com.google.android.libraries.navigation.internal.ze.j.i(ax.g(((b) mVar).f39244a), this.f39270e, com.google.android.libraries.navigation.internal.ze.ac.INSTANCE);
                Executor executor = this.f39268c;
                com.google.android.libraries.navigation.internal.wz.f fVar = this.f39269d;
                d dVar = d.ALLOWED;
                at atVarA = auVar.a(mVar, strSubstring, executor, fVar, dVar);
                com.google.android.libraries.navigation.internal.xm.a aVar = this.f39272g;
                auVar.b(dVar);
                k kVar2 = new k(atVarA, aVar, bhVarI);
                er erVar = ((b) mVar).f39247d;
                if (!erVar.isEmpty()) {
                    kVar2.d(new j(erVar, this.f39268c));
                }
                this.f39266a.put(uri, kVar2);
                this.f39267b.put(uri, mVar);
                kVar = kVar2;
            } else {
                m mVar2 = (m) this.f39267b.get(uri);
                if (!mVar.equals(mVar2)) {
                    String strA = bq.a("ProtoDataStoreConfig<%s> doesn't match previous call [uri=%s] [%s]", ((b) mVar).f39245b.getClass().getSimpleName(), ((b) mVar).f39244a);
                    com.google.android.libraries.navigation.internal.ya.ar.f(((b) mVar).f39244a.equals(mVar2.a()), strA, ModelSourceWrapper.URL);
                    com.google.android.libraries.navigation.internal.ya.ar.f(((b) mVar).f39245b.equals(mVar2.e()), strA, "schema");
                    com.google.android.libraries.navigation.internal.ya.ar.f(((b) mVar).f39246c.equals(mVar2.c()), strA, "handler");
                    com.google.android.libraries.navigation.internal.ya.ar.f(ht.i(((b) mVar).f39247d, mVar2.d()), strA, "migrations");
                    com.google.android.libraries.navigation.internal.ya.ar.f(((b) mVar).f39248e.equals(mVar2.b()), strA, "variantConfig");
                    com.google.android.libraries.navigation.internal.ya.ar.f(((b) mVar).f39249f == mVar2.f(), strA, "useGeneratedExtensionRegistry");
                    mVar2.g();
                    com.google.android.libraries.navigation.internal.ya.ar.f(true, strA, "enableTracing");
                    throw new IllegalArgumentException(bq.a(strA, "unknown"));
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return kVar;
    }
}
