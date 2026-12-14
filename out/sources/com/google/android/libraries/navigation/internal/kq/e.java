package com.google.android.libraries.navigation.internal.kq;

import android.content.Context;
import com.google.android.libraries.navigation.internal.kz.ba;
import com.google.android.libraries.navigation.internal.ya.br;
import com.mapbox.search.result.SearchAddress;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile int f27752a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ls.l[] f27753b = new com.google.android.libraries.navigation.internal.ls.l[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f27754c = new String[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public static final com.google.android.libraries.navigation.internal.kv.k f27755d;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.kv.j f27756o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.kv.a f27757p;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final an f27758e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f27759f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final l f27760g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final String f27761h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f27762i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ar f27763j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final n f27764k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.ld.d f27765l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final a f27766m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f27767n;

    static {
        com.google.android.libraries.navigation.internal.kv.j jVar = new com.google.android.libraries.navigation.internal.kv.j();
        f27756o = jVar;
        b bVar = new b();
        f27757p = bVar;
        f27755d = new com.google.android.libraries.navigation.internal.kv.k("ClearcutLogger.API", bVar, jVar);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.google.android.libraries.navigation.internal.kq.a] */
    protected e(Context context, String str, ar arVar, l lVar, br brVar, n nVar) {
        if (!arVar.a(as.ACCOUNT_NAME)) {
            ba.b(true, "Upload account name cannot be used with a deidentified or pseudonymous logger.");
        }
        b(arVar);
        this.f27759f = context.getApplicationContext();
        this.f27762i = context.getPackageName();
        this.f27761h = str;
        this.f27763j = arVar;
        this.f27767n = com.google.android.libraries.navigation.internal.aee.c.f16081a;
        this.f27760g = lVar == null ? new com.google.android.libraries.navigation.internal.ks.h(context, brVar) : lVar;
        this.f27765l = com.google.android.libraries.navigation.internal.ld.d.f28261a;
        this.f27758e = new com.google.android.libraries.navigation.internal.ks.v(context);
        this.f27764k = nVar;
        this.f27766m = new Object() { // from class: com.google.android.libraries.navigation.internal.kq.a
        };
    }

    static final String a(Iterable iterable) {
        return new com.google.android.libraries.navigation.internal.ya.ah(SearchAddress.SEPARATOR).f(iterable);
    }

    static final void b(ar arVar) {
        if (!arVar.equals(ar.f27738c) && !arVar.equals(ar.f27736a) && !arVar.equals(ar.f27737b)) {
            throw new IllegalArgumentException("piiLevelSet must be one of ZWIEBACK_ONLY, NO_RESTRICTIONS, or DEIDENTIFIED");
        }
    }

    public static final int[] d(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        int[] iArr = new int[arrayList.size()];
        int size = arrayList.size();
        int i7 = 0;
        int i8 = 0;
        while (i7 < size) {
            iArr[i8] = ((Integer) arrayList.get(i7)).intValue();
            i7++;
            i8++;
        }
        return iArr;
    }

    public final boolean c() {
        return this.f27763j.equals(ar.f27737b);
    }
}
