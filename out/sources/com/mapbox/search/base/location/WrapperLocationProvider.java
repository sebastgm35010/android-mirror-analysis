package com.mapbox.search.base.location;

import com.mapbox.geojson.Point;
import com.mapbox.search.internal.bindgen.LocationProvider;
import com.mapbox.search.internal.bindgen.LonLatBBox;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B-\u0012\u000e\u0010\u0003\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0002\u0012\u0016\u0010\u0004\u001a\u0012\u0012\f\u0012\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\n\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010\u000b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007H\u0016R\u0016\u0010\u0003\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0004\u001a\u0012\u0012\f\u0012\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mapbox/search/base/location/WrapperLocationProvider;", "Lcom/mapbox/search/internal/bindgen/LocationProvider;", "Lcom/mapbox/search/base/core/CoreLocationProvider;", "locationProvider", "viewportProvider", "Lkotlin/Function0;", "Lcom/mapbox/search/internal/bindgen/LonLatBBox;", "Lcom/mapbox/search/base/core/CoreBoundingBox;", "(Lcom/mapbox/search/internal/bindgen/LocationProvider;Lkotlin/jvm/functions/Function0;)V", "getLocation", "Lcom/mapbox/geojson/Point;", "getViewport", "base-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class WrapperLocationProvider implements LocationProvider {

    @Nullable
    private final LocationProvider locationProvider;

    @Nullable
    private final Function0<LonLatBBox> viewportProvider;

    /* JADX WARN: Multi-variable type inference failed */
    public WrapperLocationProvider(@Nullable LocationProvider locationProvider, @Nullable Function0<? extends LonLatBBox> function0) {
        this.locationProvider = locationProvider;
        this.viewportProvider = function0;
    }

    @Override // com.mapbox.search.internal.bindgen.LocationProvider
    @Nullable
    public Point getLocation() {
        LocationProvider locationProvider = this.locationProvider;
        if (locationProvider == null) {
            return null;
        }
        return locationProvider.getLocation();
    }

    @Override // com.mapbox.search.internal.bindgen.LocationProvider
    @Nullable
    public LonLatBBox getViewport() {
        Function0<LonLatBBox> function0 = this.viewportProvider;
        if (function0 == null) {
            return null;
        }
        return (LonLatBBox) function0.invoke();
    }
}
