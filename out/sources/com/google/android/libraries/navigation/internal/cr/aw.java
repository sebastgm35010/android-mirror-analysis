package com.google.android.libraries.navigation.internal.cr;

import java.util.Objects;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class aw {
    @JvmStatic
    public static final a a(com.google.android.libraries.geo.mapcore.api.model.ak polyline, com.google.android.libraries.navigation.internal.acv.al travelMode) {
        Intrinsics.j(polyline, "polyline");
        Intrinsics.j(travelMode, "travelMode");
        a aVar = new a();
        Objects.requireNonNull(polyline);
        aVar.f21608c = polyline;
        aVar.f21611f = (short) (aVar.f21611f | 8);
        Objects.requireNonNull(travelMode);
        aVar.f21606a = travelMode;
        aVar.f21611f = (short) (aVar.f21611f | 1);
        return aVar;
    }
}
