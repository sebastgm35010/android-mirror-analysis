package com.google.android.libraries.navigation.internal.wf;

import android.location.Location;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.FollowMyLocationOptions;
import com.google.maps.api.android.lib6.common.apiexception.ApiIllegalStateException;

/* JADX INFO: loaded from: classes4.dex */
public final class aj implements com.google.android.libraries.navigation.internal.aaf.bq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ai f38260a;

    public aj(ai aiVar) {
        this.f38260a = aiVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.bq
    public final void a() {
        if (this.f38260a.d()) {
            this.f38260a.a();
            this.f38260a.f38258a.m();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.bq
    public final void b() {
        this.f38260a.f38258a.l();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.bq
    public final void c(Location location) {
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.bq
    public final void d(float f7) {
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.bq
    public final void e() {
        if (this.f38260a.d()) {
            this.f38260a.b(false);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.bq
    public final void f(com.google.android.libraries.navigation.internal.aef.db dbVar, @Nullable FollowMyLocationOptions followMyLocationOptions) {
        if (this.f38260a.d()) {
            ai aiVar = this.f38260a;
            com.google.android.libraries.navigation.internal.aad.z.f6127a.a();
            if (!aiVar.f38258a.f36562u) {
                throw new ApiIllegalStateException("Navigator must be initialized to follow location. Please call NavigationApi.getNavigator.");
            }
            aiVar.f38259b.a(com.google.android.libraries.navigation.internal.ys.p.Cf);
            aiVar.f38258a.j(dbVar, followMyLocationOptions == null ? null : followMyLocationOptions.getZoomLevel(), null);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.bq
    public final boolean g() {
        return this.f38260a.c();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.bq
    public final boolean h() {
        return this.f38260a.d();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.bq
    public final void i() {
        this.f38260a.a();
    }
}
