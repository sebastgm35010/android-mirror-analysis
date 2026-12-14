package com.mapbox.navigation.ui.shield.internal.model;

import com.mapbox.api.directions.v5.models.MapboxShield;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0004\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"MAXIMUM_DISPLAY_REF_LENGTH", "", "MINIMUM_DISPLAY_REF_LENGTH", "getRefLen", "Lcom/mapbox/api/directions/v5/models/MapboxShield;", "libnavui-shield_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class MapboxShieldExKt {
    private static final int MAXIMUM_DISPLAY_REF_LENGTH = 6;
    private static final int MINIMUM_DISPLAY_REF_LENGTH = 2;

    public static final int getRefLen(@NotNull MapboxShield mapboxShield) {
        Intrinsics.j(mapboxShield, "<this>");
        if (mapboxShield.displayRef().length() <= 1) {
            return 2;
        }
        if (mapboxShield.displayRef().length() > 6) {
            return 6;
        }
        return mapboxShield.displayRef().length();
    }
}
