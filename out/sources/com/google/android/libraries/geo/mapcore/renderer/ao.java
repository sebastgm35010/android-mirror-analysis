package com.google.android.libraries.geo.mapcore.renderer;

import androidx.annotation.Nullable;
import androidx.tracing.Trace;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class ao implements an {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedBlockingQueue f4542a = new LinkedBlockingQueue();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f4543b = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicInteger f4544c = new AtomicInteger(0);

    private final void f() {
        int size = this.f4542a.size();
        String[] strArr = com.google.android.libraries.navigation.internal.nk.e.f29327a;
        Trace.setCounter("EntityQueueBuffer", size);
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.an
    @Nullable
    public final dj a() {
        dj djVar = (dj) this.f4542a.poll();
        f();
        return djVar;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.an
    public final void b(ak akVar, @Nullable com.google.android.libraries.navigation.internal.nu.ar arVar) {
        this.f4542a.add(new di(akVar, arVar));
        this.f4543b.incrementAndGet();
        f();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.an
    public final void c() {
        while (true) {
            dj djVarA = a();
            if (djVarA == null) {
                return;
            } else {
                djVarA.b();
            }
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.an
    public final void d(ak akVar) {
        this.f4542a.add(new dk(akVar));
        this.f4544c.incrementAndGet();
        f();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.an
    public final boolean e() {
        return this.f4542a.isEmpty();
    }
}
