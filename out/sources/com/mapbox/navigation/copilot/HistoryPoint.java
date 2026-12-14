package com.mapbox.navigation.copilot;

import androidx.annotation.Keep;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/mapbox/navigation/copilot/HistoryPoint;", "", EasyDriveProp.LAT, "", EasyDriveProp.LIT, "(DD)V", "getLatitude", "()D", "getLongitude", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libnavigation-copilot_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final /* data */ class HistoryPoint {
    private final double latitude;
    private final double longitude;

    public HistoryPoint(double d7, double d8) {
        this.latitude = d7;
        this.longitude = d8;
    }

    public static /* synthetic */ HistoryPoint copy$default(HistoryPoint historyPoint, double d7, double d8, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            d7 = historyPoint.latitude;
        }
        if ((i7 & 2) != 0) {
            d8 = historyPoint.longitude;
        }
        return historyPoint.copy(d7, d8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    @NotNull
    public final HistoryPoint copy(double latitude, double longitude) {
        return new HistoryPoint(latitude, longitude);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HistoryPoint)) {
            return false;
        }
        HistoryPoint historyPoint = (HistoryPoint) other;
        return Intrinsics.e(Double.valueOf(this.latitude), Double.valueOf(historyPoint.latitude)) && Intrinsics.e(Double.valueOf(this.longitude), Double.valueOf(historyPoint.longitude));
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public int hashCode() {
        return (Double.hashCode(this.latitude) * 31) + Double.hashCode(this.longitude);
    }

    @NotNull
    public String toString() {
        return "HistoryPoint(latitude=" + this.latitude + ", longitude=" + this.longitude + ')';
    }
}
