package com.google.android.libraries.navigation.internal.ve;

import com.google.android.libraries.navigation.internal.nh.m;
import com.google.android.libraries.navigation.internal.nh.t;

/* JADX INFO: loaded from: classes4.dex */
final class b implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ d f37950a;

    public b(d dVar) {
        this.f37950a = dVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nh.t
    public final void a(m mVar) {
        Boolean bool = (Boolean) mVar.c();
        if (bool == null) {
            return;
        }
        this.f37950a.f37952a.setVisibilityMode(bool.booleanValue() ? com.google.android.libraries.geo.mapcore.internal.ui.a.ALWAYS_ON : com.google.android.libraries.geo.mapcore.internal.ui.a.OFF_IF_NORTH_UP_TOP_DOWN);
    }
}
