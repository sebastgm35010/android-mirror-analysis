package com.google.android.libraries.navigation.internal.pl;

import com.google.android.libraries.geo.mapcore.api.model.ap;
import com.google.android.libraries.geo.mapcore.renderer.ag;
import com.google.android.libraries.geo.mapcore.renderer.ax;
import com.google.android.libraries.navigation.internal.ps.ar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f32006a = (float) Math.log(2.0d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f32007b = (float) Math.log(2.0d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ar f32008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Map f32009d = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f32010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f32011f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ax f32012g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected com.google.android.libraries.geo.mapcore.internal.vector.gl.v f32013h;

    public l(ax axVar) {
        this.f32012g = axVar;
    }

    public abstract void a();

    final synchronized void b(a aVar) {
        List list = (List) this.f32009d.get(this.f32008c);
        if (list != null) {
            list.add(aVar.f31955a);
            this.f32011f = true;
        }
    }

    final synchronized void c() {
        try {
            ar arVar = this.f32008c;
            if (arVar != null) {
                List list = (List) this.f32009d.get(arVar);
                if (list != null) {
                    list.clear();
                }
            } else {
                this.f32009d.clear();
            }
            this.f32011f = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void d() {
        if (this.f32010e) {
            i();
        }
    }

    protected abstract void e(ag agVar);

    public final void f() {
        this.f32011f = true;
    }

    final synchronized void g(ag agVar) {
        d();
        this.f32010e = true;
        e(agVar);
    }

    protected abstract void h(com.google.android.libraries.navigation.internal.oj.t tVar);

    public abstract void i();

    public final synchronized void j(com.google.android.libraries.navigation.internal.oj.t tVar, ap apVar) {
        try {
            if (this.f32010e) {
                if (l(tVar) && apVar != null && !this.f32009d.isEmpty() && k(tVar, apVar)) {
                    tVar.g();
                }
                h(tVar);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    protected abstract boolean k(com.google.android.libraries.navigation.internal.oj.t tVar, ap apVar);

    public boolean l(com.google.android.libraries.navigation.internal.oj.t tVar) {
        throw null;
    }
}
