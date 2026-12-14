package com.google.android.libraries.navigation.internal.qd;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class cd {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f33482f = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.qd.cd");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.acg.an f33483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.qe.g f33484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.qe.d f33485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.qe.d f33486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33487e = cc.f33476a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f33488g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ze.bl f33489h;

    public cd(com.google.android.libraries.navigation.internal.acg.an anVar, com.google.android.libraries.navigation.internal.qe.g gVar, com.google.android.libraries.navigation.internal.qe.d dVar, com.google.android.libraries.navigation.internal.qe.d dVar2, com.google.android.libraries.navigation.internal.ze.bl blVar) {
        this.f33483a = anVar;
        this.f33484b = gVar;
        this.f33486d = dVar2;
        this.f33485c = dVar;
        this.f33488g = anVar == com.google.android.libraries.navigation.internal.acg.an.GMM_SATELLITE ? 1000L : 3000L;
        this.f33489h = blVar;
    }

    public final synchronized void a(boolean z6) {
        int i7;
        int i8;
        try {
            if (z6) {
                int i9 = this.f33487e;
                if (i9 != cc.f33476a && i9 != cc.f33477b) {
                    if (i9 != cc.f33478c && i9 != (i8 = cc.f33480e) && i9 == cc.f33479d) {
                        this.f33487e = i8;
                        return;
                    }
                }
                this.f33487e = cc.f33478c;
                this.f33489h.execute(new cb(this));
                return;
            }
            int i10 = this.f33487e;
            if (i10 == cc.f33476a) {
                this.f33487e = cc.f33477b;
                com.google.android.libraries.navigation.internal.io.n.a(this.f33489h.schedule(new cb(this), this.f33488g, TimeUnit.MILLISECONDS), this.f33489h);
            } else if (i10 != cc.f33477b && i10 != cc.f33478c && i10 != (i7 = cc.f33480e) && i10 == cc.f33479d) {
                this.f33487e = i7;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
