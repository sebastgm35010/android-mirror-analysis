package com.google.android.libraries.navigation.internal.uz;

import com.google.android.libraries.navigation.internal.bs.cg;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final cg f37818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f37819b;

    public a(cg cgVar, List list) {
        this.f37818a = cgVar;
        this.f37819b = list;
        ar.b(!list.isEmpty(), "A RouteSegment must contain at least one LatLng");
    }
}
