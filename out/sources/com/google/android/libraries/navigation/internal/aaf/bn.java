package com.google.android.libraries.navigation.internal.aaf;

import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.FeatureLayerOptions;
import com.google.android.gms.maps.model.FeatureType;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class bn extends com.google.android.libraries.navigation.internal.lr.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map f6338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Set f6339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f6340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6341d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aad.z f6342e = com.google.android.libraries.navigation.internal.aad.z.f6127a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f6343f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f6344g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final dv f6345h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private com.google.android.libraries.navigation.internal.lr.x f6346i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ec f6347j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final hw f6348k;

    public bn(FeatureLayerOptions featureLayerOptions, dv dvVar, Map map, ec ecVar, hw hwVar) {
        String featureType = featureLayerOptions.getFeatureType();
        this.f6343f = featureType;
        String datasetId = featureLayerOptions.getDatasetId();
        this.f6344g = datasetId;
        this.f6345h = dvVar;
        this.f6338a = map;
        this.f6347j = ecVar;
        this.f6339b = new HashSet();
        this.f6348k = hwVar;
        this.f6341d = h();
        this.f6340c = featureType.equals(FeatureType.DATASET) ? datasetId : featureType;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.f
    public final String a() {
        return this.f6344g;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.f
    public final String b() {
        return this.f6343f;
    }

    @Override // com.google.android.libraries.navigation.internal.lr.f
    public final void c(com.google.android.libraries.navigation.internal.lr.r rVar) {
        try {
            this.f6342e.a();
            this.f6339b.add(rVar);
            this.f6347j.H(this.f6340c, this.f6339b);
            this.f6345h.f(this.f6343f, this.f6344g, "FeatureLayer");
            this.f6348k.c(com.google.android.libraries.navigation.internal.aav.b.FEATURE_LAYER_ADD_CLICK_LISTENER);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lr.f
    public final void d(com.google.android.libraries.navigation.internal.lr.r rVar) {
        try {
            this.f6342e.a();
            this.f6339b.remove(rVar);
            this.f6347j.H(this.f6340c, this.f6339b);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lr.f
    public final void e(@Nullable com.google.android.libraries.navigation.internal.lr.x xVar) {
        int i7;
        this.f6342e.a();
        this.f6346i = xVar;
        g();
        if (this.f6343f.equals(FeatureType.DATASET)) {
            i7 = 19;
        } else {
            String str = this.f6343f;
            com.google.android.libraries.navigation.internal.yc.ez ezVar = bm.f6337a;
            i7 = ezVar.containsKey(str) ? ((com.google.android.libraries.navigation.internal.abd.bp) ezVar.get(this.f6343f)).f10046u : 0;
        }
        hw hwVar = this.f6348k;
        com.google.android.libraries.navigation.internal.ys.ar arVar = (com.google.android.libraries.navigation.internal.ys.ar) com.google.android.libraries.navigation.internal.ys.as.f40674a.q();
        com.google.android.libraries.navigation.internal.ys.ah ahVar = (com.google.android.libraries.navigation.internal.ys.ah) com.google.android.libraries.navigation.internal.ys.ai.f40662a.q();
        if (!ahVar.f15117b.G()) {
            ahVar.x();
        }
        com.google.android.libraries.navigation.internal.ys.ai aiVar = (com.google.android.libraries.navigation.internal.ys.ai) ahVar.f15117b;
        aiVar.f40664b |= 1;
        aiVar.f40665c = i7;
        if (!arVar.f15117b.G()) {
            arVar.x();
        }
        com.google.android.libraries.navigation.internal.ys.as asVar = (com.google.android.libraries.navigation.internal.ys.as) arVar.f15117b;
        com.google.android.libraries.navigation.internal.ys.ai aiVar2 = (com.google.android.libraries.navigation.internal.ys.ai) ahVar.v();
        aiVar2.getClass();
        asVar.f40677c = aiVar2;
        asVar.f40676b = 2;
        hwVar.d();
    }

    @Override // com.google.android.libraries.navigation.internal.lr.f
    public final boolean f() {
        this.f6342e.a();
        return this.f6341d;
    }

    public final void g() {
        com.google.android.libraries.navigation.internal.lr.x xVar;
        if (this.f6341d) {
            xVar = this.f6346i;
        } else {
            this.f6345h.f(this.f6343f, this.f6344g, "FeatureLayer");
            xVar = null;
        }
        String str = this.f6343f;
        if (str.equals(FeatureType.DATASET)) {
            str = this.f6344g;
        }
        if (xVar != this.f6338a.get(str)) {
            if (xVar != null) {
                this.f6338a.put(str, xVar);
            } else {
                this.f6338a.remove(str);
            }
            com.google.android.libraries.navigation.internal.yc.ez.j(this.f6338a);
            this.f6347j.V(new bj());
        }
    }

    public final boolean h() {
        return this.f6345h.h(this.f6343f) || this.f6345h.g(this.f6344g);
    }
}
