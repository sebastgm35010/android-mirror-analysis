package com.mapbox.maps;

/* JADX INFO: loaded from: classes3.dex */
class NativeMapProvider {
    NativeMapProvider() {
    }

    static MapInterface getNativeMap(MapView mapView) {
        return MapProvider.INSTANCE.getNativeMapCore(mapView);
    }
}
