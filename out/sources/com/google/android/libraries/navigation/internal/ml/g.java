package com.google.android.libraries.navigation.internal.ml;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.libraries.navigation.internal.mk.bt;
import com.google.android.libraries.navigation.internal.mk.bu;
import com.google.android.libraries.navigation.internal.mk.cp;
import com.google.android.libraries.navigation.internal.mk.cq;
import com.google.android.libraries.navigation.internal.mk.cr;
import com.google.android.libraries.navigation.internal.mr.m;
import com.google.android.libraries.navigation.internal.ya.ag;
import com.google.android.libraries.navigation.internal.ya.ah;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.az;
import com.google.android.libraries.navigation.internal.yc.dz;
import com.google.maps.android.BuildConfig;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final az f28918a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final cr f28920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28921d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public m f28923f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public m f28924g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f28919b = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f28922e = new Handler(Looper.getMainLooper());

    public g(cr crVar) {
        this.f28920c = crVar;
        this.f28918a = crVar.f28836e;
    }

    public static final void j(View view) {
        cq cqVarA = cp.a(view);
        if (cqVarA != null) {
            cqVarA.e();
        }
    }

    private static String k(bt btVar) {
        return btVar == null ? BuildConfig.TRAVIS : btVar.f().replace("com.google.android.apps", "");
    }

    public final int a() {
        return this.f28919b.size();
    }

    public final int b(int i7) {
        bu buVar = (bu) this.f28919b.get(i7);
        if (!buVar.a().g()) {
            return (-i7) - 1;
        }
        Integer num = (Integer) this.f28918a.get(buVar.a());
        if (num != null) {
            return num.intValue();
        }
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f28918a.entrySet()) {
            map.put(k((bt) entry.getKey()), (Integer) entry.getValue());
        }
        ag agVar = new ag(new ah(","), ContainerUtils.KEY_VALUE_DELIMITER);
        String strA = new ag(agVar.f39434a.b(), agVar.f39435b).a(map);
        if (strA.length() > 100) {
            strA = String.valueOf(strA.substring(0, 100)).concat("...");
        }
        throw new NullPointerException(String.format("Layout %s not in viewTypes. position=%d size=%d [%s]", k(buVar.a()), Integer.valueOf(i7), Integer.valueOf(((dz) this.f28918a).f39835c), strA));
    }

    public final View c(ViewGroup viewGroup, int i7) {
        return this.f28920c.d(d(i7), viewGroup, false).a();
    }

    public final bt d(int i7) {
        return i7 < 0 ? ((bu) this.f28919b.get((-i7) - 1)).a() : (bt) this.f28918a.d().get(Integer.valueOf(i7));
    }

    public final Object e(int i7) {
        return ((bu) this.f28919b.get(i7)).d();
    }

    public final void f(bu buVar) {
        ar.r(buVar, "Null layout provided");
        this.f28919b.add(buVar);
        bt btVarA = buVar.a();
        boolean z6 = true;
        if (this.f28921d != 0 && ((Integer) this.f28918a.get(btVarA)).intValue() >= this.f28921d) {
            z6 = false;
        }
        ar.b(z6, "Cannot add a new layout type once viewTypeCount is evaluated!");
        if (this.f28918a.containsKey(btVarA)) {
            return;
        }
        az azVar = this.f28918a;
        azVar.put(btVarA, Integer.valueOf(azVar.keySet().size()));
    }

    public final void g() {
        this.f28919b.clear();
    }

    public final void h(View view, int i7) {
        bu buVar = (bu) this.f28919b.get(i7);
        cq cqVarA = cp.a(view);
        if (cqVarA == null) {
            return;
        }
        if (buVar.a().g() || cqVarA.f28831a.f28824j != buVar.d()) {
            cqVarA.c(buVar.d());
        }
    }

    public final void i(int i7) {
        ((bu) this.f28919b.get(i7)).c();
    }
}
