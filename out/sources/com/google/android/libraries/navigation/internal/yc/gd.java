package com.google.android.libraries.navigation.internal.yc;

import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
final class gd extends ey {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Comparator f39927a;

    public gd(ge geVar) {
        super(geVar);
        this.f39927a = geVar.comparator();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ey
    public final /* bridge */ /* synthetic */ ev a(int i7) {
        return new gc(this.f39927a);
    }
}
