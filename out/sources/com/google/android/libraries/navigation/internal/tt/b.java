package com.google.android.libraries.navigation.internal.tt;

import com.google.android.libraries.navigation.internal.ef.g;

/* JADX INFO: loaded from: classes4.dex */
public enum b {
    STRAIGHT(g.f23841v, 0.5f),
    STRAIGHT_TALL(g.f23842w, 0.5f),
    SLIGHT(g.f23839t, 0.25f),
    SLIGHT_TALL(g.f23840u, 0.25f),
    NORMAL(g.f23835p, 0.25f),
    NORMAL_SHORT(g.f23836q, 0.25f),
    SHARP(g.f23837r, 0.25f),
    SHARP_SHORT(g.f23838s, 0.375f),
    UTURN(g.f23844y, 0.25f),
    UTURN_SHORT(g.f23845z, 0.375f),
    STUB(g.f23843x, 0.5f),
    DOTS(g.f23834o, 0.5f);


    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f36877m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f36878n;

    b(int i7, float f7) {
        this.f36877m = i7;
        this.f36878n = f7;
    }
}
