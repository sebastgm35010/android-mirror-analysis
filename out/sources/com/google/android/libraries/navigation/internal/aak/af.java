package com.google.android.libraries.navigation.internal.aak;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.carbit.map.sdk.utils.MapExtensionsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class af {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.oy.b f7256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final ae f7257b;

    public af(@NonNull com.google.android.libraries.navigation.internal.oy.b bVar) {
        ae aeVar = ae.f7255a;
        com.google.android.libraries.navigation.internal.aad.s.k(bVar, "phoenixIndoorMapController");
        this.f7256a = bVar;
        this.f7257b = aeVar;
    }

    public final void a(@NonNull Object obj) {
        com.google.android.libraries.navigation.internal.aad.s.k(obj, "levelId");
        com.google.android.libraries.navigation.internal.aad.s.b(true, "levelId type: %s", obj.getClass().getName());
        this.f7256a.h((com.google.android.libraries.geo.mapcore.api.model.i) obj);
    }

    public final int b(@NonNull ac acVar) {
        com.google.android.libraries.navigation.internal.aad.s.k(acVar, MapExtensionsKt.BUILDING_LAYER);
        int iA = this.f7256a.a((com.google.android.libraries.geo.mapcore.api.model.i) acVar.c());
        return iA == -1 ? acVar.a() : iA;
    }

    @Nullable
    public final ac c() {
        com.google.android.libraries.navigation.internal.pb.a aVarB = this.f7256a.b();
        if (aVarB == null) {
            return null;
        }
        return new ac(aVarB);
    }
}
