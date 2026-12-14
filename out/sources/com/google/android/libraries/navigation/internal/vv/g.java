package com.google.android.libraries.navigation.internal.vv;

import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.bk;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f38099d = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f38100e = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f38096a = h.LIFO;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bh f38097b = ax.g(Boolean.TRUE);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public bk f38098c = null;

    public final m a() {
        int i7 = this.f38099d;
        int i8 = this.f38100e;
        h hVar = this.f38096a;
        bk bkVar = this.f38098c;
        ar.q(bkVar);
        final m mVar = new m(i7, i8, hVar, bkVar, this.f38097b);
        mVar.f38113b.l(new Runnable() { // from class: com.google.android.libraries.navigation.internal.vv.e
            @Override // java.lang.Runnable
            public final void run() {
                mVar.d();
            }
        }, mVar.f38112a);
        return mVar;
    }

    public final void b(int i7) {
        ar.a(this.f38100e > 0);
        this.f38099d = i7;
    }

    public final void c() {
        ar.a(true);
        this.f38100e = 25;
    }
}
