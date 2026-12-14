package com.google.android.libraries.navigation.internal.pf;

/* JADX INFO: loaded from: classes4.dex */
enum bg {
    NONE(com.google.android.libraries.navigation.internal.acn.b.f13220a),
    ON_SECONDARY(com.google.android.libraries.navigation.internal.acn.b.f13222c),
    ON_PRIMARY(com.google.android.libraries.navigation.internal.acn.b.f13221b);


    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f31496d;

    bg(int i7) {
        this.f31496d = i7;
    }

    final boolean a() {
        return this == ON_SECONDARY;
    }
}
