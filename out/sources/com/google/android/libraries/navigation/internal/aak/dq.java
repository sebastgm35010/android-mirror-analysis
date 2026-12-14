package com.google.android.libraries.navigation.internal.aak;

import android.graphics.Bitmap;
import android.view.View;
import com.google.android.libraries.navigation.internal.aaf.Cif;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class dq extends com.google.android.libraries.navigation.internal.aaf.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.no.i f7520c;

    public dq(View view, View view2, View view3, Executor executor, Cif cif, com.google.android.libraries.navigation.internal.no.i iVar) {
        super(view, view2, executor, cif);
        this.f7520c = iVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.a
    protected final void d(Bitmap bitmap, com.google.android.libraries.navigation.internal.lq.ch chVar) {
        this.f7520c.b().c().d(new dp(this, bitmap, chVar));
    }
}
