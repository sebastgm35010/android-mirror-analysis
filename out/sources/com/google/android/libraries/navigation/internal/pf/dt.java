package com.google.android.libraries.navigation.internal.pf;

/* JADX INFO: loaded from: classes4.dex */
enum dt {
    NOTHING_PLACED(false, false, false),
    ONLY_PRIMARY_PLACED(true, false, false),
    PRIMARY_AND_SECONDARY_PLACED(true, true, false),
    PRIMARY_AND_TERTIARY_PLACED(true, false, true),
    PRIMARY_SECONDARY_AND_TERTIARY_PLACED(true, true, true);


    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f31728f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final boolean f31729g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f31730h;

    dt(boolean z6, boolean z7, boolean z8) {
        this.f31728f = z6;
        this.f31729g = z7;
        this.f31730h = z8;
    }
}
