package com.mapbox.maps.extension.style.sources;

import com.mapbox.geojson.Feature;
import com.mapbox.maps.CanonicalTileID;
import com.mapbox.maps.CoordinateBounds;
import com.mapbox.maps.CustomGeometrySourceOptions;
import com.mapbox.maps.StyleManagerInterface;
import com.mapbox.maps.extension.style.StyleContract;
import com.mapbox.maps.extension.style.StyleInterface;
import com.mapbox.maps.extension.style.utils.ExpectedUtilsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000fH\u0016J\u000e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015J\u001c\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/mapbox/maps/extension/style/sources/CustomGeometrySource;", "Lcom/mapbox/maps/extension/style/StyleContract$StyleSourceExtension;", "id", "", "options", "Lcom/mapbox/maps/CustomGeometrySourceOptions;", "(Ljava/lang/String;Lcom/mapbox/maps/CustomGeometrySourceOptions;)V", "delegate", "Lcom/mapbox/maps/StyleManagerInterface;", "getId", "()Ljava/lang/String;", "getOptions", "()Lcom/mapbox/maps/CustomGeometrySourceOptions;", "bindTo", "", "Lcom/mapbox/maps/extension/style/StyleInterface;", "invalidRegion", "coordinateBounds", "Lcom/mapbox/maps/CoordinateBounds;", "invalidTile", "tileID", "Lcom/mapbox/maps/CanonicalTileID;", "setTileData", "featureCollection", "", "Lcom/mapbox/geojson/Feature;", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CustomGeometrySource implements StyleContract.StyleSourceExtension {

    @Nullable
    private StyleManagerInterface delegate;

    @NotNull
    private final String id;

    @NotNull
    private final CustomGeometrySourceOptions options;

    public CustomGeometrySource(@NotNull String id, @NotNull CustomGeometrySourceOptions options) {
        Intrinsics.j(id, "id");
        Intrinsics.j(options, "options");
        this.id = id;
        this.options = options;
    }

    @Override // com.mapbox.maps.extension.style.StyleContract.StyleSourceExtension
    public void bindTo(@NotNull StyleInterface delegate) {
        Intrinsics.j(delegate, "delegate");
        this.delegate = delegate;
        ExpectedUtilsKt.check(delegate.addStyleCustomGeometrySource(this.id, this.options));
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final CustomGeometrySourceOptions getOptions() {
        return this.options;
    }

    public final void invalidRegion(@NotNull CoordinateBounds coordinateBounds) {
        Intrinsics.j(coordinateBounds, "coordinateBounds");
        StyleManagerInterface styleManagerInterface = this.delegate;
        ExpectedUtilsKt.check(styleManagerInterface == null ? null : styleManagerInterface.invalidateStyleCustomGeometrySourceRegion(this.id, coordinateBounds));
    }

    public final void invalidTile(@NotNull CanonicalTileID tileID) {
        Intrinsics.j(tileID, "tileID");
        StyleManagerInterface styleManagerInterface = this.delegate;
        ExpectedUtilsKt.check(styleManagerInterface == null ? null : styleManagerInterface.invalidateStyleCustomGeometrySourceTile(this.id, tileID));
    }

    public final void setTileData(@NotNull CanonicalTileID tileID, @NotNull List<Feature> featureCollection) {
        Intrinsics.j(tileID, "tileID");
        Intrinsics.j(featureCollection, "featureCollection");
        StyleManagerInterface styleManagerInterface = this.delegate;
        ExpectedUtilsKt.check(styleManagerInterface == null ? null : styleManagerInterface.setStyleCustomGeometrySourceTileData(this.id, tileID, featureCollection));
    }
}
