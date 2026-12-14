package com.mapbox.navigation.ui.maps.route.line.model;

import androidx.annotation.ColorInt;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\u001f\u0010\u000e\u001a\u0002H\u000f\"\b\b\u0000\u0010\u000f*\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0002\u0010\u0011J\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0007J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u0007H\u0016J\b\u0010\u0019\u001a\u00020\u0005H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/model/RouteLineExpressionData;", "Lcom/mapbox/navigation/ui/maps/route/line/model/ExpressionOffsetData;", "offset", "", "congestionValue", "", "segmentColor", "", "legIndex", "(DLjava/lang/String;II)V", "getCongestionValue", "()Ljava/lang/String;", "getSegmentColor", "()I", "copyWithNewOffset", ExifInterface.GPS_DIRECTION_TRUE, "newOffset", "(D)Lcom/mapbox/navigation/ui/maps/route/line/model/ExpressionOffsetData;", "copyWithNewSegmentColor", "newSegmentColor", "equals", "", "other", "", "hashCode", "toString", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteLineExpressionData extends ExpressionOffsetData {

    @NotNull
    private final String congestionValue;
    private final int segmentColor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RouteLineExpressionData(double d7, @NotNull String congestionValue, @ColorInt int i7, int i8) {
        super(d7, i8);
        Intrinsics.j(congestionValue, "congestionValue");
        this.congestionValue = congestionValue;
        this.segmentColor = i7;
    }

    @Override // com.mapbox.navigation.ui.maps.route.line.model.ExpressionOffsetData
    @NotNull
    public <T extends ExpressionOffsetData> T copyWithNewOffset(double newOffset) {
        return new RouteLineExpressionData(newOffset, this.congestionValue, this.segmentColor, getLegIndex());
    }

    @NotNull
    public final RouteLineExpressionData copyWithNewSegmentColor(int newSegmentColor) {
        return new RouteLineExpressionData(getOffset(), this.congestionValue, newSegmentColor, getLegIndex());
    }

    @Override // com.mapbox.navigation.ui.maps.route.line.model.ExpressionOffsetData
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RouteLineExpressionData.class, other == null ? null : other.getClass()) || !super.equals(other)) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maps.route.line.model.RouteLineExpressionData");
        }
        RouteLineExpressionData routeLineExpressionData = (RouteLineExpressionData) other;
        return Intrinsics.e(this.congestionValue, routeLineExpressionData.congestionValue) && this.segmentColor == routeLineExpressionData.segmentColor;
    }

    @NotNull
    public final String getCongestionValue() {
        return this.congestionValue;
    }

    public final int getSegmentColor() {
        return this.segmentColor;
    }

    @Override // com.mapbox.navigation.ui.maps.route.line.model.ExpressionOffsetData
    public int hashCode() {
        return (((super.hashCode() * 31) + this.congestionValue.hashCode()) * 31) + this.segmentColor;
    }

    @Override // com.mapbox.navigation.ui.maps.route.line.model.ExpressionOffsetData
    @NotNull
    public String toString() {
        return "RouteLineExpressionData(congestionValue=" + this.congestionValue + ", segmentColor=" + this.segmentColor + ", offset=" + getOffset() + ", legIndex=" + getLegIndex() + ')';
    }
}
