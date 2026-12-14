package com.google.android.libraries.navigation.internal.aaf;

import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.FollowMyLocationOptions;

/* JADX INFO: loaded from: classes4.dex */
public class bv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ac f6376a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bq f6377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final fh f6378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final bs f6379e;

    public bv(af afVar, ac acVar, bq bqVar, fh fhVar) {
        this.f6376a = acVar;
        this.f6377c = bqVar;
        this.f6378d = fhVar;
        this.f6379e = new bs(bqVar, fhVar, afVar);
    }

    public void a(com.google.android.libraries.navigation.internal.aef.db dbVar, @Nullable FollowMyLocationOptions followMyLocationOptions) {
        if (!b()) {
            this.f6376a.s();
        }
        this.f6378d.e(true);
        this.f6377c.f(dbVar, followMyLocationOptions);
    }

    public final boolean b() {
        return this.f6377c.g();
    }
}
