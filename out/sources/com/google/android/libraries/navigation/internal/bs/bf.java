package com.google.android.libraries.navigation.internal.bs;

import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bf {
    public static com.google.android.libraries.geo.mapcore.api.model.z a(bg bgVar, bn step) {
        Intrinsics.j(step, "step");
        List listP = ((ad) bgVar).f20884a.p();
        Intrinsics.i(listP, "getVertices(...)");
        return (com.google.android.libraries.geo.mapcore.api.model.z) CollectionsKt___CollectionsKt.j0(listP, bgVar.a(step));
    }
}
