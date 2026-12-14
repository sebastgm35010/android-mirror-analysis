package com.google.android.libraries.navigation.internal.pa;

import androidx.tracing.Trace;
import com.google.android.libraries.geo.mapcore.renderer.eu;
import com.google.android.libraries.navigation.internal.ow.gn;
import com.google.android.libraries.navigation.internal.pz.an;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f30999a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f31002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final gn f31003e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f31001c = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f31004f = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f31000b = new ArrayList();

    public q(float f7, gn gnVar) {
        this.f30999a = f7;
        this.f31003e = gnVar;
    }

    public final void a(an anVar) {
        if (this.f30999a < 0.0f) {
            this.f31004f.add(anVar);
            this.f31003e.d(this);
            this.f31003e.b();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("IndoorTileRunnable.run");
        try {
            Iterator it = this.f31001c.iterator();
            while (it.hasNext()) {
                ((eu) it.next()).a(true != this.f31002d ? 0.0f : 1.0f);
            }
            int i7 = true != this.f31002d ? 1 : 3;
            for (an anVar : this.f31000b) {
                anVar.f4537u = true;
                anVar.f4538v = 519;
                anVar.f4539w = i7;
                anVar.f4540x = 3;
            }
            Iterator it2 = this.f31004f.iterator();
            while (it2.hasNext()) {
                ((an) it2.next()).w(1, 1);
            }
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
