package com.mapbox.maps;

/* JADX INFO: loaded from: classes3.dex */
public enum MapDebugOptions {
    TILE_BORDERS,
    PARSE_STATUS,
    TIMESTAMPS,
    COLLISION,
    OVERDRAW,
    STENCIL_CLIP,
    DEPTH_BUFFER,
    RENDER_CACHE,
    MODEL_BOUNDS,
    TERRAIN_WIREFRAME;

    private int getValue() {
        return ordinal();
    }
}
