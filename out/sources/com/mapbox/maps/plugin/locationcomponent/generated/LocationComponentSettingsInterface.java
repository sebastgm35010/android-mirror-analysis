package com.mapbox.maps.plugin.locationcomponent.generated;

import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.maps.plugin.LocationPuck;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010&\u001a\u00020'H&J!\u0010(\u001a\u00020)2\u0017\u0010*\u001a\u0013\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020)0+¢\u0006\u0002\b,H&R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u0004\u0018\u00010\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u0004\u0018\u00010\tX¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u0018\u0010\u0011\u001a\u00020\u0012X¦\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0017\u001a\u00020\u0018X¦\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001d\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u0005\"\u0004\b\u001f\u0010\u0007R\u0018\u0010 \u001a\u00020!X¦\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006-"}, d2 = {"Lcom/mapbox/maps/plugin/locationcomponent/generated/LocationComponentSettingsInterface;", "", "enabled", "", "getEnabled", "()Z", "setEnabled", "(Z)V", "layerAbove", "", "getLayerAbove", "()Ljava/lang/String;", "setLayerAbove", "(Ljava/lang/String;)V", "layerBelow", "getLayerBelow", "setLayerBelow", "locationPuck", "Lcom/mapbox/maps/plugin/LocationPuck;", "getLocationPuck", "()Lcom/mapbox/maps/plugin/LocationPuck;", "setLocationPuck", "(Lcom/mapbox/maps/plugin/LocationPuck;)V", "pulsingColor", "", "getPulsingColor", "()I", "setPulsingColor", "(I)V", "pulsingEnabled", "getPulsingEnabled", "setPulsingEnabled", "pulsingMaxRadius", "", "getPulsingMaxRadius", "()F", "setPulsingMaxRadius", "(F)V", "getSettings", "Lcom/mapbox/maps/plugin/locationcomponent/generated/LocationComponentSettings;", "updateSettings", "", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface LocationComponentSettingsInterface {
    boolean getEnabled();

    @Nullable
    String getLayerAbove();

    @Nullable
    String getLayerBelow();

    @NotNull
    LocationPuck getLocationPuck();

    int getPulsingColor();

    boolean getPulsingEnabled();

    float getPulsingMaxRadius();

    @NotNull
    LocationComponentSettings getSettings();

    void setEnabled(boolean z6);

    void setLayerAbove(@Nullable String str);

    void setLayerBelow(@Nullable String str);

    void setLocationPuck(@NotNull LocationPuck locationPuck);

    void setPulsingColor(int i7);

    void setPulsingEnabled(boolean z6);

    void setPulsingMaxRadius(float f7);

    void updateSettings(@NotNull Function1<? super LocationComponentSettings, Unit> block);
}
