package com.mapbox.navigation.base.internal.extensions;

import com.mapbox.api.directions.v5.models.MapboxShield;
import com.mapbox.navigator.Shield;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0002¨\u0006\u0003"}, d2 = {"toMapboxShield", "Lcom/mapbox/api/directions/v5/models/MapboxShield;", "Lcom/mapbox/navigator/Shield;", "libnavigation-base_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = "ShieldExtensions")
public final class ShieldExtensions {
    @Nullable
    public static final MapboxShield toMapboxShield(@Nullable Shield shield) {
        if (shield != null) {
            return MapboxShield.builder().name(shield.getName()).baseUrl(shield.getBaseUrl()).textColor(shield.getTextColor()).displayRef(shield.getDisplayRef()).build();
        }
        return null;
    }
}
