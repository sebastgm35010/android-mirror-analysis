package com.google.android.libraries.navigation.internal.ml;

import android.view.View;
import com.google.android.libraries.navigation.internal.mk.bt;
import com.google.android.libraries.navigation.internal.mk.cr;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final cr f28931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final bt f28932d;

    public k(cr crVar, bt btVar) {
        ar.q(crVar);
        this.f28931c = crVar;
        this.f28932d = btVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ml.b
    protected final void a(View view) {
        this.f28931c.b(view);
    }

    @Override // com.google.android.libraries.navigation.internal.ml.b
    protected final View c() {
        return this.f28931c.c(this.f28932d, null).a();
    }
}
