package com.mapbox.maps.extension.observable.model;

import com.google.gson.annotations.SerializedName;
import com.umeng.analytics.pro.bc;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/mapbox/maps/extension/observable/model/TileID;", "", "zoom", "", "x", "y", "(JJJ)V", "getX", "()J", "getY", "getZoom", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class TileID {

    @SerializedName("x")
    private final long x;

    @SerializedName("y")
    private final long y;

    @SerializedName(bc.aJ)
    private final long zoom;

    public TileID(long j7, long j8, long j9) {
        this.zoom = j7;
        this.x = j8;
        this.y = j9;
    }

    public static /* synthetic */ TileID copy$default(TileID tileID, long j7, long j8, long j9, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            j7 = tileID.zoom;
        }
        long j10 = j7;
        if ((i7 & 2) != 0) {
            j8 = tileID.x;
        }
        long j11 = j8;
        if ((i7 & 4) != 0) {
            j9 = tileID.y;
        }
        return tileID.copy(j10, j11, j9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getZoom() {
        return this.zoom;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getY() {
        return this.y;
    }

    @NotNull
    public final TileID copy(long zoom, long x6, long y6) {
        return new TileID(zoom, x6, y6);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TileID)) {
            return false;
        }
        TileID tileID = (TileID) other;
        return this.zoom == tileID.zoom && this.x == tileID.x && this.y == tileID.y;
    }

    public final long getX() {
        return this.x;
    }

    public final long getY() {
        return this.y;
    }

    public final long getZoom() {
        return this.zoom;
    }

    public int hashCode() {
        return (((Long.hashCode(this.zoom) * 31) + Long.hashCode(this.x)) * 31) + Long.hashCode(this.y);
    }

    @NotNull
    public String toString() {
        return "TileID(zoom=" + this.zoom + ", x=" + this.x + ", y=" + this.y + ')';
    }
}
