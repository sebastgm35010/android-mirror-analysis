package com.google.android.libraries.geo.mapcore.internal.ui;

import com.google.android.libraries.navigation.internal.oj.t;
import com.google.android.libraries.navigation.internal.ow.gn;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ CompassButtonView f4315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t f4316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final gn f4317c;

    public h(CompassButtonView compassButtonView, t tVar, gn gnVar) {
        this.f4315a = compassButtonView;
        this.f4316b = tVar;
        this.f4317c = gnVar;
    }

    final /* synthetic */ void a(com.google.android.libraries.navigation.internal.ol.d dVar) {
        this.f4315a.a(dVar.f30064m, dVar.f30063l);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4317c.d(this);
        final com.google.android.libraries.navigation.internal.ol.d dVarU = this.f4316b.u();
        this.f4315a.post(new Runnable() { // from class: com.google.android.libraries.geo.mapcore.internal.ui.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f4313a.a(dVarU);
            }
        });
    }
}
