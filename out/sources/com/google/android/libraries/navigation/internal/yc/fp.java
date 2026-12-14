package com.google.android.libraries.navigation.internal.yc;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class fp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f39904a = new ArrayList();

    public final void a(ln lnVar) {
        com.google.android.libraries.navigation.internal.ya.ar.f(!lnVar.i(), "range must not be empty, but was %s", lnVar);
        this.f39904a.add(lnVar);
    }
}
