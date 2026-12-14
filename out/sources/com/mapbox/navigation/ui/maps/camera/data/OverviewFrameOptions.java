package com.mapbox.navigation.ui.maps.camera.data;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u000f\u0018\u00002\u00020\u0001:\u0001\u001fB\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR\u001a\u0010\u0019\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\bR\u001a\u0010\u001c\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0006\"\u0004\b\u001e\u0010\b¨\u0006 "}, d2 = {"Lcom/mapbox/navigation/ui/maps/camera/data/OverviewFrameOptions;", "", "()V", "bearingUpdatesAllowed", "", "getBearingUpdatesAllowed", "()Z", "setBearingUpdatesAllowed", "(Z)V", "centerUpdatesAllowed", "getCenterUpdatesAllowed", "setCenterUpdatesAllowed", "geometrySimplification", "Lcom/mapbox/navigation/ui/maps/camera/data/OverviewFrameOptions$GeometrySimplification;", "getGeometrySimplification", "()Lcom/mapbox/navigation/ui/maps/camera/data/OverviewFrameOptions$GeometrySimplification;", "maxZoom", "", "getMaxZoom", "()D", "setMaxZoom", "(D)V", "paddingUpdatesAllowed", "getPaddingUpdatesAllowed", "setPaddingUpdatesAllowed", "pitchUpdatesAllowed", "getPitchUpdatesAllowed", "setPitchUpdatesAllowed", "zoomUpdatesAllowed", "getZoomUpdatesAllowed", "setZoomUpdatesAllowed", "GeometrySimplification", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class OverviewFrameOptions {
    private double maxZoom = 16.35d;

    @NotNull
    private final GeometrySimplification geometrySimplification = new GeometrySimplification();
    private boolean centerUpdatesAllowed = true;
    private boolean zoomUpdatesAllowed = true;
    private boolean bearingUpdatesAllowed = true;
    private boolean pitchUpdatesAllowed = true;
    private boolean paddingUpdatesAllowed = true;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/ui/maps/camera/data/OverviewFrameOptions$GeometrySimplification;", "", "()V", "enabled", "", "getEnabled", "()Z", "setEnabled", "(Z)V", "simplificationFactor", "", "getSimplificationFactor", "()I", "setSimplificationFactor", "(I)V", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class GeometrySimplification {
        private boolean enabled = true;
        private int simplificationFactor = 25;

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final int getSimplificationFactor() {
            return this.simplificationFactor;
        }

        public final void setEnabled(boolean z6) {
            this.enabled = z6;
        }

        public final void setSimplificationFactor(int i7) {
            this.simplificationFactor = i7;
        }
    }

    public final boolean getBearingUpdatesAllowed() {
        return this.bearingUpdatesAllowed;
    }

    public final boolean getCenterUpdatesAllowed() {
        return this.centerUpdatesAllowed;
    }

    @NotNull
    public final GeometrySimplification getGeometrySimplification() {
        return this.geometrySimplification;
    }

    public final double getMaxZoom() {
        return this.maxZoom;
    }

    public final boolean getPaddingUpdatesAllowed() {
        return this.paddingUpdatesAllowed;
    }

    public final boolean getPitchUpdatesAllowed() {
        return this.pitchUpdatesAllowed;
    }

    public final boolean getZoomUpdatesAllowed() {
        return this.zoomUpdatesAllowed;
    }

    public final void setBearingUpdatesAllowed(boolean z6) {
        this.bearingUpdatesAllowed = z6;
    }

    public final void setCenterUpdatesAllowed(boolean z6) {
        this.centerUpdatesAllowed = z6;
    }

    public final void setMaxZoom(double d7) {
        this.maxZoom = d7;
    }

    public final void setPaddingUpdatesAllowed(boolean z6) {
        this.paddingUpdatesAllowed = z6;
    }

    public final void setPitchUpdatesAllowed(boolean z6) {
        this.pitchUpdatesAllowed = z6;
    }

    public final void setZoomUpdatesAllowed(boolean z6) {
        this.zoomUpdatesAllowed = z6;
    }
}
