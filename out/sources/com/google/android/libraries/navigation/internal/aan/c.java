package com.google.android.libraries.navigation.internal.aan;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.libraries.navigation.internal.aad.p;
import com.google.android.libraries.navigation.internal.aad.r;
import com.google.android.libraries.navigation.internal.aad.s;
import com.google.android.libraries.navigation.internal.aad.z;
import com.google.android.libraries.navigation.internal.aaf.bi;
import com.google.android.libraries.navigation.internal.aaf.hi;
import com.google.android.libraries.navigation.internal.aaq.g;
import com.google.android.libraries.navigation.internal.aaq.q;
import com.google.android.libraries.navigation.internal.aaq.w;
import com.google.android.libraries.navigation.internal.aar.i;
import com.google.android.libraries.navigation.internal.aar.k;
import com.google.android.libraries.navigation.internal.aar.l;
import com.google.android.libraries.navigation.internal.aar.m;
import com.google.android.libraries.navigation.internal.aau.h;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import net.easyconn.carman.common.httpapi.HttpUrlConnectionApi;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements GLSurfaceView.Renderer, k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f7915a = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final m f7916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final z f7917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f7918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public w f7919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final h f7920f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final double f7921g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.aaq.b f7922h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final b f7923i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private q f7924j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private StreetViewPanoramaCamera f7925k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    private i f7926l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NonNull
    private com.google.android.libraries.navigation.internal.aar.c f7927m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NonNull
    private com.google.android.libraries.navigation.internal.aar.c f7928n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private com.google.android.libraries.navigation.internal.aar.a f7929o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private double f7930p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final HashSet f7931q;

    public c(@NonNull m mVar, @NonNull h hVar, double d7) {
        z zVar = z.f6127a;
        com.google.android.libraries.navigation.internal.aaq.b bVar = com.google.android.libraries.navigation.internal.aaq.b.f8036a;
        b bVar2 = b.f7914a;
        s.k(mVar, "tileProvider");
        this.f7916b = mVar;
        s.b(true, "tileMemoryCacheSize[%s] < %s", 17, 2);
        s.k(hVar, "frameRequestor");
        this.f7920f = hVar;
        s.h(d7, "displayDensityRatio");
        this.f7921g = d7;
        s.b(d7 > 0.0d, "displayDensityRatio[%s] < 0", Double.valueOf(d7));
        s.k(zVar, "uiThreadChecker");
        this.f7917c = zVar;
        this.f7922h = bVar;
        this.f7923i = bVar2;
        synchronized (this) {
            this.f7918d = false;
            this.f7919e = null;
            this.f7924j = null;
            this.f7925k = hi.f6900a;
            this.f7926l = null;
            com.google.android.libraries.navigation.internal.aar.c cVar = com.google.android.libraries.navigation.internal.aar.c.f8195a;
            this.f7927m = cVar;
            this.f7928n = cVar;
            this.f7929o = null;
            this.f7930p = 0.0d;
            this.f7931q = new HashSet();
        }
    }

    @Nullable
    private final synchronized q d() {
        return this.f7924j;
    }

    @Override // com.google.android.libraries.navigation.internal.aar.k
    public final void a(@NonNull com.google.android.libraries.navigation.internal.aar.c cVar, @Nullable com.google.android.libraries.navigation.internal.aar.c cVar2, @Nullable com.google.android.libraries.navigation.internal.aar.a aVar, double d7) {
        this.f7917c.b();
        s.k(cVar, "fromPano");
        s.a(!cVar.i(), "Cannot blend from the null target");
        s.a(cVar2 == null || !cVar2.i(), "Cannot blend into the null target");
        s.b(d7 >= 0.0d && d7 <= 1.0d, "Invalid blendRatio %s", Double.valueOf(d7));
        p.f(f7915a, 2);
        this.f7927m = cVar;
        if (cVar2 == null) {
            cVar2 = com.google.android.libraries.navigation.internal.aar.c.f8195a;
        }
        this.f7928n = cVar2;
        this.f7929o = aVar;
        if (aVar == null) {
            d7 = 0.0d;
        }
        this.f7930p = d7;
    }

    public final synchronized void b(@Nullable q qVar) {
        this.f7924j = qVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aar.k
    public final void c(@NonNull com.google.android.libraries.navigation.internal.aar.c cVar) {
        this.f7917c.b();
        s.k(cVar, "panorama");
        if (p.f(f7915a, 2)) {
            String str = cVar.f8196b;
        }
        this.f7927m = cVar;
        this.f7928n = com.google.android.libraries.navigation.internal.aar.c.f8195a;
        this.f7929o = null;
        this.f7930p = 0.0d;
    }

    /* JADX WARN: Code duplicated, block: B:139:0x02c9 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:3:0x0002, B:5:0x000c, B:9:0x0015, B:11:0x0019, B:13:0x001f, B:15:0x002c, B:16:0x0045, B:47:0x00cc, B:48:0x00e5, B:53:0x00ff, B:55:0x010a, B:56:0x010e, B:58:0x0114, B:59:0x011a, B:61:0x0120, B:62:0x0124, B:64:0x012d, B:66:0x013d, B:70:0x0146, B:36:0x0085, B:38:0x008c, B:40:0x009a, B:41:0x009c, B:43:0x00bd, B:45:0x00c4, B:44:0x00c1, B:46:0x00c7, B:72:0x0148, B:73:0x0149, B:79:0x018a, B:81:0x01a6, B:82:0x01aa, B:84:0x01bf, B:137:0x02bb, B:139:0x02c9, B:141:0x02d9, B:142:0x0302, B:156:0x0333, B:155:0x032c, B:159:0x0344, B:86:0x01c8, B:87:0x01e1, B:89:0x01e7, B:91:0x01f5, B:93:0x01fb, B:95:0x0200, B:96:0x0204, B:98:0x020a, B:99:0x021c, B:101:0x0222, B:104:0x022b, B:106:0x0235, B:116:0x0249, B:119:0x0258, B:122:0x0263, B:124:0x026c, B:128:0x028a, B:130:0x0292, B:132:0x0299, B:17:0x0046, B:19:0x004b, B:20:0x004e, B:24:0x0054, B:26:0x005c, B:27:0x005f, B:29:0x0061, B:31:0x0065, B:32:0x006d, B:34:0x006f, B:35:0x0084, B:49:0x00e6, B:50:0x00fa, B:143:0x0303, B:145:0x0307, B:149:0x030b, B:151:0x031e, B:153:0x0329), top: B:172:0x0002, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x02d9 A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:3:0x0002, B:5:0x000c, B:9:0x0015, B:11:0x0019, B:13:0x001f, B:15:0x002c, B:16:0x0045, B:47:0x00cc, B:48:0x00e5, B:53:0x00ff, B:55:0x010a, B:56:0x010e, B:58:0x0114, B:59:0x011a, B:61:0x0120, B:62:0x0124, B:64:0x012d, B:66:0x013d, B:70:0x0146, B:36:0x0085, B:38:0x008c, B:40:0x009a, B:41:0x009c, B:43:0x00bd, B:45:0x00c4, B:44:0x00c1, B:46:0x00c7, B:72:0x0148, B:73:0x0149, B:79:0x018a, B:81:0x01a6, B:82:0x01aa, B:84:0x01bf, B:137:0x02bb, B:139:0x02c9, B:141:0x02d9, B:142:0x0302, B:156:0x0333, B:155:0x032c, B:159:0x0344, B:86:0x01c8, B:87:0x01e1, B:89:0x01e7, B:91:0x01f5, B:93:0x01fb, B:95:0x0200, B:96:0x0204, B:98:0x020a, B:99:0x021c, B:101:0x0222, B:104:0x022b, B:106:0x0235, B:116:0x0249, B:119:0x0258, B:122:0x0263, B:124:0x026c, B:128:0x028a, B:130:0x0292, B:132:0x0299, B:17:0x0046, B:19:0x004b, B:20:0x004e, B:24:0x0054, B:26:0x005c, B:27:0x005f, B:29:0x0061, B:31:0x0065, B:32:0x006d, B:34:0x006f, B:35:0x0084, B:49:0x00e6, B:50:0x00fa, B:143:0x0303, B:145:0x0307, B:149:0x030b, B:151:0x031e, B:153:0x0329), top: B:172:0x0002, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0307 A[Catch: all -> 0x0309, DONT_GENERATE, TryCatch #3 {all -> 0x0309, blocks: (B:143:0x0303, B:145:0x0307, B:149:0x030b, B:151:0x031e, B:153:0x0329), top: B:175:0x0303, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x030b A[Catch: all -> 0x0309, TryCatch #3 {all -> 0x0309, blocks: (B:143:0x0303, B:145:0x0307, B:149:0x030b, B:151:0x031e, B:153:0x0329), top: B:175:0x0303, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x031e A[Catch: all -> 0x0309, TryCatch #3 {all -> 0x0309, blocks: (B:143:0x0303, B:145:0x0307, B:149:0x030b, B:151:0x031e, B:153:0x0329), top: B:175:0x0303, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0328  */
    /* JADX WARN: Code duplicated, block: B:155:0x032c A[Catch: all -> 0x0012, TRY_ENTER, TryCatch #1 {all -> 0x0012, blocks: (B:3:0x0002, B:5:0x000c, B:9:0x0015, B:11:0x0019, B:13:0x001f, B:15:0x002c, B:16:0x0045, B:47:0x00cc, B:48:0x00e5, B:53:0x00ff, B:55:0x010a, B:56:0x010e, B:58:0x0114, B:59:0x011a, B:61:0x0120, B:62:0x0124, B:64:0x012d, B:66:0x013d, B:70:0x0146, B:36:0x0085, B:38:0x008c, B:40:0x009a, B:41:0x009c, B:43:0x00bd, B:45:0x00c4, B:44:0x00c1, B:46:0x00c7, B:72:0x0148, B:73:0x0149, B:79:0x018a, B:81:0x01a6, B:82:0x01aa, B:84:0x01bf, B:137:0x02bb, B:139:0x02c9, B:141:0x02d9, B:142:0x0302, B:156:0x0333, B:155:0x032c, B:159:0x0344, B:86:0x01c8, B:87:0x01e1, B:89:0x01e7, B:91:0x01f5, B:93:0x01fb, B:95:0x0200, B:96:0x0204, B:98:0x020a, B:99:0x021c, B:101:0x0222, B:104:0x022b, B:106:0x0235, B:116:0x0249, B:119:0x0258, B:122:0x0263, B:124:0x026c, B:128:0x028a, B:130:0x0292, B:132:0x0299, B:17:0x0046, B:19:0x004b, B:20:0x004e, B:24:0x0054, B:26:0x005c, B:27:0x005f, B:29:0x0061, B:31:0x0065, B:32:0x006d, B:34:0x006f, B:35:0x0084, B:49:0x00e6, B:50:0x00fa, B:143:0x0303, B:145:0x0307, B:149:0x030b, B:151:0x031e, B:153:0x0329), top: B:172:0x0002, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x0345 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:175:0x0303 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl10) {
        boolean z6;
        boolean z7;
        boolean z8;
        com.google.android.libraries.navigation.internal.aao.i iVar;
        c cVar;
        boolean z9;
        Double d7;
        com.google.android.libraries.navigation.internal.aar.c cVar2;
        com.google.android.libraries.navigation.internal.aar.c cVar3;
        com.google.android.libraries.navigation.internal.aar.a aVar;
        StreetViewPanoramaCamera streetViewPanoramaCamera;
        try {
            this.f7917c.b();
            if (this.f7919e == null) {
                p.f(f7915a, 5);
                return;
            }
            if (this.f7926l == null) {
                p.f(f7915a, 5);
                return;
            }
            p.f(f7915a, 2);
            q qVarD = d();
            if (qVarD != null) {
                i iVar2 = this.f7926l;
                ((e) qVarD).f7944k.b();
                s.k(iVar2, "rendererRaycaster");
                com.google.android.libraries.navigation.internal.aat.m mVar = ((e) qVarD).f7940g;
                String str = com.google.android.libraries.navigation.internal.aat.m.f8322a;
                p.f(str, 2);
                synchronized (mVar) {
                    try {
                        if (mVar.f8327f) {
                            p.f(str, 5);
                        } else if (mVar.f8325d.isEmpty()) {
                            p.f(str, 2);
                        } else {
                            l lVar = mVar.f8326e;
                            if (lVar == null) {
                                p.f(str, 2);
                                mVar.f8325d.clear();
                            } else {
                                ArrayList arrayList = new ArrayList(mVar.f8325d.size());
                                arrayList.addAll(mVar.f8325d);
                                mVar.f8325d.clear();
                                int size = arrayList.size();
                                for (int i7 = 0; i7 < size; i7++) {
                                    com.google.android.libraries.navigation.internal.aad.q qVar = (com.google.android.libraries.navigation.internal.aad.q) arrayList.get(i7);
                                    if (p.f(com.google.android.libraries.navigation.internal.aat.m.f8322a, 3)) {
                                        Object obj = qVar.f6118a;
                                    }
                                    com.google.android.libraries.navigation.internal.aar.d dVar = (com.google.android.libraries.navigation.internal.aar.d) qVar.f6118a;
                                    Bitmap bitmap = (Bitmap) qVar.f6119b;
                                    String str2 = w.f8173a;
                                    p.f(str2, 3);
                                    s.k(dVar, "key");
                                    com.google.android.libraries.navigation.internal.aaq.p pVar = (com.google.android.libraries.navigation.internal.aaq.p) ((w) lVar).f8180e.get(dVar.f8216a);
                                    if (pVar != null) {
                                        pVar.c(dVar, bitmap);
                                    } else {
                                        p.f(str2, 5);
                                    }
                                }
                                mVar.f8323b.b();
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                com.google.android.libraries.navigation.internal.aao.i iVar3 = ((e) qVarD).f7942i;
                c cVar4 = ((e) qVarD).f7939f;
                iVar3.f7985c.b();
                p.f(com.google.android.libraries.navigation.internal.aao.i.f7983a, 2);
                s.k(cVar4, "renderer");
                synchronized (iVar3) {
                    d7 = iVar3.f7997o;
                    cVar2 = iVar3.f7998p;
                    cVar3 = iVar3.f7999q;
                    aVar = iVar3.f8000r;
                    iVar3.f7997o = null;
                    iVar3.f7998p = null;
                    iVar3.f7999q = null;
                    iVar3.f8000r = null;
                    streetViewPanoramaCamera = iVar3.f8004v;
                    iVar3.f8004v = null;
                }
                if (d7 != null) {
                    if (aVar != null) {
                        cVar4.a(cVar2, cVar3, aVar, d7.doubleValue());
                    } else if (cVar3 == null) {
                        cVar4.c(cVar2);
                    } else if (cVar3.i()) {
                        cVar4.c(com.google.android.libraries.navigation.internal.aar.c.f8195a);
                    } else if (cVar2.i()) {
                        cVar4.c(cVar3);
                    } else {
                        cVar4.a(cVar2, cVar3, null, 0.0d);
                    }
                }
                if (streetViewPanoramaCamera != null) {
                    cVar4.f7917c.b();
                    p.f(f7915a, 3);
                    cVar4.f7925k = streetViewPanoramaCamera;
                    i iVar4 = cVar4.f7926l;
                    if (iVar4 != null) {
                        cVar4.f7926l = iVar4.b(streetViewPanoramaCamera);
                    }
                }
            }
            i iVar5 = this.f7926l;
            GLES20.glViewport(0, 0, iVar5.f8243h, iVar5.f8244i);
            GLES20.glClear(16384);
            GLES20.glEnable(HttpUrlConnectionApi.NOT_CONFIG_PROJECT);
            GLES20.glBlendFunc(770, 771);
            w wVar = this.f7919e;
            com.google.android.libraries.navigation.internal.aar.c cVar5 = this.f7927m;
            com.google.android.libraries.navigation.internal.aar.c cVar6 = this.f7928n;
            com.google.android.libraries.navigation.internal.aar.a aVar2 = this.f7929o;
            double d8 = this.f7930p;
            i iVar6 = this.f7926l;
            s.k(cVar5, "currentPano");
            s.k(cVar6, "transitioningToPano");
            s.b(d8 >= 0.0d && d8 <= 1.0d, "Invalid blendRatio %s", Double.valueOf(d8));
            s.k(iVar6, "rendererRaycaster");
            String str3 = w.f8173a;
            if (p.f(str3, 2)) {
                String str4 = cVar5.f8196b;
                String str5 = cVar6.f8196b;
            }
            wVar.f8178c.j(String.format("%s.onDrawFrame()::start", str3));
            if (wVar.f8179d != 0) {
                String str6 = cVar5.f8196b;
                String str7 = cVar6.f8196b;
                List list = (List) w.f8174b.get();
                list.clear();
                for (String str8 : wVar.f8180e.keySet()) {
                    if (!r.a(str8, str6) && !r.a(str8, str7)) {
                        list.add(str8);
                    }
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((com.google.android.libraries.navigation.internal.aaq.p) wVar.f8180e.remove((String) it.next())).a();
                }
                if (cVar5.i() && cVar6.i()) {
                    z6 = true;
                    z8 = true;
                } else {
                    com.google.android.libraries.navigation.internal.aaq.p pVarA = wVar.a(cVar5);
                    com.google.android.libraries.navigation.internal.aaq.p pVarA2 = wVar.a(cVar6);
                    boolean z10 = pVarA2 != null && pVarA2.g();
                    boolean z11 = aVar2 != null && z10;
                    double dMin = (aVar2 == null || z10) ? d8 : Math.min(d8, aVar2.a());
                    boolean z12 = z11;
                    z6 = true;
                    boolean zC = wVar.c(pVarA, z11 ? com.google.android.libraries.navigation.internal.aau.k.a(1.0d - d8) : 1.0d, dMin, aVar2 != null ? aVar2.d() : null, iVar6, cVar6.i());
                    boolean zC2 = wVar.c(pVarA2, true != z12 ? 0.0d : d8, com.google.android.libraries.navigation.internal.aau.k.a(1.0d - dMin), z12 ? aVar2.c() : null, iVar6, true);
                    z7 = false;
                    wVar.f8178c.j(String.format("%s.onDrawFrame()::end", w.f8173a));
                    z8 = zC && zC2;
                }
                this.f7931q.clear();
                this.f7931q.add(com.google.android.libraries.navigation.internal.aar.c.f8195a);
                if (z8) {
                    this.f7931q.add(this.f7927m);
                    this.f7931q.add(this.f7928n);
                }
                if (qVarD != null) {
                    i iVar7 = this.f7926l;
                    ((e) qVarD).f7944k.b();
                    s.k(iVar7, "rendererRaycaster");
                    iVar = ((e) qVarD).f7942i;
                    cVar = ((e) qVarD).f7939f;
                    iVar.f7985c.b();
                    p.f(com.google.android.libraries.navigation.internal.aao.i.f7983a, 2);
                    s.k(cVar, "renderer");
                    synchronized (iVar) {
                        try {
                            if (iVar.f8001s == null) {
                                cVar.f7917c.b();
                                if (cVar.f7931q.contains(iVar.f8001s.b())) {
                                    iVar.f8001s.c();
                                    iVar.f8001s = null;
                                    z9 = z6;
                                } else {
                                    z9 = z7;
                                }
                                if (z9) {
                                    iVar.f7984b.postDelayed(iVar, 16L);
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    ((e) qVarD).f7945l.b(iVar7);
                    ((e) qVarD).f7946m.c(iVar7);
                }
            }
            p.f(str3, 6);
            z6 = true;
            z8 = false;
            z7 = false;
            this.f7931q.clear();
            this.f7931q.add(com.google.android.libraries.navigation.internal.aar.c.f8195a);
            if (z8) {
                this.f7931q.add(this.f7927m);
                this.f7931q.add(this.f7928n);
            }
            if (qVarD != null) {
                i iVar8 = this.f7926l;
                ((e) qVarD).f7944k.b();
                s.k(iVar8, "rendererRaycaster");
                iVar = ((e) qVarD).f7942i;
                cVar = ((e) qVarD).f7939f;
                iVar.f7985c.b();
                p.f(com.google.android.libraries.navigation.internal.aao.i.f7983a, 2);
                s.k(cVar, "renderer");
                synchronized (iVar) {
                    if (iVar.f8001s == null) {
                        cVar.f7917c.b();
                        if (cVar.f7931q.contains(iVar.f8001s.b())) {
                            iVar.f8001s.c();
                            iVar.f8001s = null;
                            z9 = z6;
                        } else {
                            z9 = z7;
                        }
                        if (z9) {
                            iVar.f7984b.postDelayed(iVar, 16L);
                        }
                    }
                    ((e) qVarD).f7945l.b(iVar8);
                    ((e) qVarD).f7946m.c(iVar8);
                }
            }
        } catch (Throwable th3) {
            bi.a(th3);
            if (th3 instanceof RuntimeException) {
                throw ((RuntimeException) th3);
            }
            if (!(th3 instanceof Error)) {
                throw new RuntimeException(th3);
            }
            throw ((Error) th3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0095  */
    /* JADX WARN: Code duplicated, block: B:24:0x0099  */
    /* JADX WARN: Code duplicated, block: B:26:0x009c  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a2  */
    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i7, int i8) {
        try {
            this.f7917c.b();
            p.f(f7915a, 4);
            StreetViewPanoramaCamera streetViewPanoramaCamera = this.f7925k;
            this.f7926l = new i(streetViewPanoramaCamera.tilt, streetViewPanoramaCamera.bearing, streetViewPanoramaCamera.zoom, i7, i8);
            w wVar = this.f7919e;
            if (wVar != null) {
                String str = w.f8173a;
                p.f(str, 4);
                wVar.f8178c.j(String.format("%s.onSurfaceChanged()::start", str));
                try {
                    wVar.f8179d = 0;
                    wVar.b();
                    int iA = g.a(str, wVar.f8178c);
                    wVar.f8179d = iA;
                    if (iA == 0) {
                        wVar.f8178c.j(String.format("%s.onSurfaceChanged()::failed", str));
                        throw new IllegalStateException("Failed to register GridMesh shader program!");
                    }
                    wVar.f8178c.j(String.format("%s.onSurfaceChanged()::end", w.f8173a));
                } catch (RuntimeException unused) {
                    p.f(w.f8173a, 6);
                }
                bi.a(th);
                if (!(th instanceof RuntimeException)) {
                    throw ((RuntimeException) th);
                }
                if (th instanceof Error) {
                    throw new RuntimeException(th);
                }
                throw ((Error) th);
            }
            p.c("onSurfaceChanged() called before onSurfaceCreated() or after onDestroy()");
            q qVarD = d();
            if (qVarD != null) {
                qVarD.s(this.f7926l);
            }
            this.f7920f.b();
        } catch (Throwable th) {
            bi.a(th);
            if (!(th instanceof RuntimeException)) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        try {
            this.f7917c.b();
            if (this.f7918d) {
                p.f(f7915a, 5);
                return;
            }
            if (this.f7919e != null) {
                p.f(f7915a, 4);
            } else {
                p.f(f7915a, 4);
                w wVar = new w(this.f7916b, this.f7920f, this.f7921g);
                this.f7919e = wVar;
                this.f7916b.b(wVar);
            }
            q qVarD = d();
            if (qVarD != null) {
                qVarD.t();
            }
            this.f7920f.b();
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }
}
