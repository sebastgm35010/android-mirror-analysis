package com.google.android.libraries.navigation.internal.el;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.android.libraries.navigation.internal.hi.o;
import com.google.android.libraries.navigation.internal.hi.y;
import com.google.android.libraries.navigation.internal.nh.m;
import com.google.android.libraries.navigation.internal.nh.t;
import com.google.android.libraries.navigation.internal.ye.an;
import com.google.android.libraries.navigation.internal.ye.j;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class c implements com.google.android.libraries.navigation.internal.em.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hi.d f23985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.e f23986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f23987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f23988e;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final j f23984n = j.e("com.google.android.libraries.navigation.internal.el.c");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f23983a = y.L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f23989f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f23990g = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private volatile boolean f23997o = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f23991h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile com.google.android.libraries.navigation.internal.em.a f23992i = com.google.android.libraries.navigation.internal.em.a.AUTO;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f23994k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final t f23995l = new a(this);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b f23996m = new b(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g f23993j = new g(null);

    public c(com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.ir.e eVar, Executor executor, h hVar) {
        this.f23985b = dVar;
        this.f23986c = eVar;
        this.f23988e = executor;
        this.f23987d = hVar;
    }

    @Override // com.google.android.libraries.navigation.internal.em.b
    public final m a() {
        return this.f23993j.a();
    }

    public final void b() {
        this.f23993j.f24006a.c(Boolean.valueOf(c()));
    }

    @Override // com.google.android.libraries.navigation.internal.em.b
    public final boolean c() {
        if (this.f23994k == 0) {
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) j.f40274b.h(an.MEDIUM)).F(415)).p("Invalid call, onCreate needs to be called before using this method!");
            return false;
        }
        if (this.f23991h) {
            if (this.f23994k == 0) {
                ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) j.f40274b.h(an.MEDIUM)).F(TypedValues.CycleType.TYPE_PATH_ROTATE)).p("Invalid call, onCreate needs to be called before using this method!");
            } else {
                int iOrdinal = this.f23992i.ordinal();
                if (iOrdinal != 1 && (iOrdinal == 2 || this.f23990g || this.f23989f)) {
                    return true;
                }
            }
        }
        return false;
    }
}
