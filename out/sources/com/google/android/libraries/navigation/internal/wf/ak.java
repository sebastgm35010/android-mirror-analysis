package com.google.android.libraries.navigation.internal.wf;

import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.FollowMyLocationOptions;
import com.google.maps.api.android.lib6.common.apiexception.ApiIllegalStateException;

/* JADX INFO: loaded from: classes4.dex */
public final class ak extends com.google.android.libraries.navigation.internal.aaf.bv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.aef.db f38261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public FollowMyLocationOptions f38262b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final dl f38263f;

    public ak(com.google.android.libraries.navigation.internal.aaf.af afVar, com.google.android.libraries.navigation.internal.aaf.ac acVar, com.google.android.libraries.navigation.internal.aaf.bq bqVar, com.google.android.libraries.navigation.internal.aaf.fh fhVar, dl dlVar) {
        super(afVar, acVar, bqVar, fhVar);
        this.f38263f = dlVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.bv
    public final void a(com.google.android.libraries.navigation.internal.aef.db dbVar, @Nullable FollowMyLocationOptions followMyLocationOptions) {
        if (!this.f6378d.j()) {
            throw new ApiIllegalStateException("Custom location source is not allowed during follow mode. Please call setLocationSource(null) to unset it.");
        }
        if (!this.f6377c.h()) {
            throw new ApiIllegalStateException("Navigator must be initialized to follow location. Please call NavigationApi.getNavigator.");
        }
        if (this.f38263f.f38379e) {
            this.f6377c.f(dbVar, followMyLocationOptions);
            return;
        }
        this.f38261a = dbVar;
        this.f38262b = followMyLocationOptions;
        this.f38263f.a(true);
    }
}
