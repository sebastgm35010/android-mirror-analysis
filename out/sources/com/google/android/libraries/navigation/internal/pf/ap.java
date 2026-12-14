package com.google.android.libraries.navigation.internal.pf;

import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class ap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.yc.er f31358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.yc.er f31359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.yc.er f31360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.yc.er f31361d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.renderer.eq f31362e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.yc.er f31363f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.bg f31364g = new com.google.android.libraries.geo.mapcore.api.model.bg();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f31365h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f31366i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f31367j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f31368k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ao f31369l;

    public ap() {
        int i7 = com.google.android.libraries.navigation.internal.yc.er.f39868d;
        com.google.android.libraries.navigation.internal.yc.er erVar = lr.f40142a;
        this.f31358a = erVar;
        this.f31363f = erVar;
        this.f31359b = erVar;
        this.f31360c = erVar;
        this.f31361d = erVar;
        this.f31362e = null;
        this.f31367j = 0.0f;
        this.f31368k = 0.0f;
    }

    public final void a() {
        ar.i(this.f31358a);
        ar.i(this.f31361d);
        com.google.android.libraries.geo.mapcore.renderer.eq eqVar = this.f31362e;
        if (eqVar != null) {
            eqVar.c();
        }
    }

    public final boolean b() {
        if (this.f31363f.isEmpty()) {
            return false;
        }
        return this.f31363f.size() == this.f31358a.size();
    }

    public ap(ar arVar, List list, List list2, List list3, List list4, List list5) {
        this.f31358a = com.google.android.libraries.navigation.internal.yc.er.o(list);
        this.f31363f = com.google.android.libraries.navigation.internal.yc.er.o(list5);
        this.f31359b = com.google.android.libraries.navigation.internal.yc.er.o(list2);
        this.f31360c = com.google.android.libraries.navigation.internal.yc.er.o(list3);
        this.f31361d = com.google.android.libraries.navigation.internal.yc.er.o(list4);
        com.google.android.libraries.navigation.internal.pk.a aVar = arVar.f31380f;
        this.f31362e = aVar == null ? null : aVar.j();
        this.f31367j = arVar.c();
        this.f31368k = arVar.a();
    }
}
