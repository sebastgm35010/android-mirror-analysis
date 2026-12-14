package com.google.android.libraries.navigation.internal.fw;

import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f24588d = TimeUnit.SECONDS.toMillis(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.apps.gmm.offline.routing.a f24589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f24590b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final bl f24592e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f24593f = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f24591c = false;

    public o(com.google.android.apps.gmm.offline.routing.a aVar, bl blVar, com.google.android.libraries.navigation.internal.mb.b bVar) {
        this.f24589a = aVar;
        this.f24592e = blVar;
        this.f24590b = bVar;
    }

    public final synchronized void a() {
        if (this.f24591c) {
            return;
        }
        long jC = (this.f24593f + f24588d) - this.f24590b.c();
        if (jC < 0) {
            jC = 0;
        }
        this.f24591c = true;
        this.f24592e.e(new n(this), jC, TimeUnit.MILLISECONDS);
    }

    public final synchronized void b() {
        this.f24589a.e(new br() { // from class: com.google.android.libraries.navigation.internal.fw.m
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                o oVar = this.f24586a;
                oVar.f24589a.c(TimeUnit.MILLISECONDS.toSeconds(oVar.f24590b.g().toEpochMilli()));
                return null;
            }
        });
    }

    final synchronized void c() {
        this.f24591c = false;
        this.f24593f = this.f24590b.c();
        this.f24589a.e(new br() { // from class: com.google.android.libraries.navigation.internal.fw.l
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                o oVar = this.f24585a;
                oVar.f24589a.d(TimeUnit.MILLISECONDS.toSeconds(oVar.f24590b.g().toEpochMilli()));
                return null;
            }
        });
    }
}
