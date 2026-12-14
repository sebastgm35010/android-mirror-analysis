package com.google.android.libraries.navigation.internal.vv;

import android.os.SystemClock;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.by;

/* JADX INFO: loaded from: classes4.dex */
final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f38105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f38106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final by f38107c = new by();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ m f38108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f38109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f38110f;

    public k(m mVar, String str, f fVar, long j7) {
        this.f38108d = mVar;
        this.f38109e = fVar;
        this.f38105a = j7;
        this.f38106b = str;
    }

    public final void a() {
        SystemClock.elapsedRealtime();
        this.f38108d.c();
    }

    @Override // java.lang.Runnable
    public final void run() {
        bh bhVarF;
        this.f38110f = SystemClock.elapsedRealtime();
        by byVar = this.f38107c;
        if (byVar.isDone()) {
            bhVarF = ax.e();
        } else {
            try {
                bhVarF = this.f38108d.f38112a.submit(this.f38109e.f38095a);
            } catch (Exception e7) {
                bhVarF = ax.f(e7);
            }
        }
        byVar.aC(bhVarF);
        this.f38107c.l(new Runnable() { // from class: com.google.android.libraries.navigation.internal.vv.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f38104a.a();
            }
        }, this.f38108d.f38112a);
    }
}
