package com.google.android.libraries.navigation.internal.p002do;

import com.google.android.libraries.navigation.internal.it.a;
import com.google.android.libraries.navigation.internal.kh.c;
import com.google.android.libraries.navigation.internal.kh.f;

/* JADX INFO: loaded from: classes4.dex */
public final class y extends c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f23123a;

    public y() {
        this.f23123a = false;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.c
    public final f c() {
        return new f("location-timeout").h("knownBackground", this.f23123a);
    }

    public y(boolean z6) {
        this.f23123a = z6;
    }
}
