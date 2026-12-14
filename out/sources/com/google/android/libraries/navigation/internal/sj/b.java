package com.google.android.libraries.navigation.internal.sj;

import com.google.android.libraries.navigation.internal.gk.d;
import com.google.android.libraries.navigation.internal.nh.m;
import com.google.android.libraries.navigation.internal.nh.p;
import com.google.android.libraries.navigation.internal.rc.f;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f35649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f35650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f35651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f35652d;

    public b(d dVar, f fVar, Executor executor) {
        this.f35651c = dVar;
        this.f35650b = fVar;
        a aVar = new a(this);
        this.f35652d = aVar;
        this.f35649a = new p(Boolean.FALSE);
        fVar.c(aVar, executor);
    }

    public final m a() {
        return this.f35649a.f29299a;
    }

    public final bh b() {
        return (this.f35651c.b().I() || this.f35651c.b().K()) ? ax.g(Boolean.valueOf(c(this.f35650b.b()))) : ax.g(Boolean.FALSE);
    }

    public final boolean c(com.google.android.libraries.navigation.internal.rc.m mVar) {
        if (mVar == com.google.android.libraries.navigation.internal.rc.m.GUIDING) {
            return true;
        }
        return mVar != com.google.android.libraries.navigation.internal.rc.m.OFF && this.f35651c.b().J();
    }
}
