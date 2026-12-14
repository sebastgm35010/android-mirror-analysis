package com.google.android.libraries.navigation.internal.rm;

import com.google.android.libraries.geo.mapcore.api.model.au;
import com.google.android.libraries.geo.mapcore.api.model.r;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.bs.cg;
import com.google.android.libraries.navigation.internal.wf.fc;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public cg f34189b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f34188a = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public fc f34194g = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList f34190c = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f34191d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.rg.b f34192e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CopyOnWriteArrayList f34193f = new CopyOnWriteArrayList();

    public static r a(z zVar) {
        return new r(zVar.b(), zVar.d());
    }

    public final List b() {
        if (!e()) {
            return er.o(new ArrayList());
        }
        au auVarD = this.f34192e.d(-1.0f);
        if (auVarD == null) {
            return er.q(a(this.f34192e.f34054b.f20983k.i()));
        }
        ArrayList arrayList = new ArrayList(auVarD.a() + 1);
        if (!this.f34191d.isEmpty()) {
            List list = this.f34191d;
            arrayList.add(a((z) list.get(list.size() - 1)));
        }
        for (int i7 = 0; i7 < auVarD.a(); i7++) {
            arrayList.add(a(auVarD.b(i7)));
        }
        return er.o(arrayList);
    }

    public final void c() {
        this.f34192e = null;
        this.f34188a = false;
    }

    public final void d() {
        this.f34191d.clear();
    }

    public final boolean e() {
        return this.f34192e != null;
    }
}
