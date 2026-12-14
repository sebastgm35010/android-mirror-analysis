package com.google.android.libraries.navigation.internal.ej;

import com.google.android.libraries.navigation.internal.rl.h;
import com.google.android.libraries.navigation.internal.sn.s;
import com.google.android.libraries.navigation.internal.ti.k;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f23974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f23975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f23976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f23977d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f23978e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f23979f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f23980g;

    protected e(c cVar) {
        this.f23974a = cVar.f23961a;
        this.f23975b = cVar.f23962b;
        this.f23976c = cVar.f23963c;
        this.f23977d = cVar.f23964d;
        this.f23978e = cVar.f23966f;
        this.f23979f = cVar.f23967g;
        this.f23980g = cVar.f23968h;
    }

    protected final ak a() {
        ak akVarE = al.b(this).e("uiIsRestricted", this.f23974a);
        akVarE.g("prompt", this.f23975b);
        akVarE.g("cameraParameters", this.f23976c);
        akVarE.g("polylineOverride", this.f23977d);
        akVarE.g("searchQuery", null);
        akVarE.g("searchState", this.f23978e);
        akVarE.g("selectedSearchResult", this.f23979f);
        akVarE.g("visibleSearchResults", null);
        return akVarE.e("showUserRatingAlongRoute", false).e("shouldRefreshSearch", false).e("inMiniMode", this.f23980g);
    }
}
