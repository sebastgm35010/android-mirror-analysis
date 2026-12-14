package com.mapbox.navigation.ui.maps.route.line.model;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b \u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001f\u0010\u000b\u001a\u0002H\f\"\b\b\u0000\u0010\f*\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H&¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0005H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/model/ExpressionOffsetData;", "", "offset", "", "legIndex", "", "(DI)V", "getLegIndex", "()I", "getOffset", "()D", "copyWithNewOffset", ExifInterface.GPS_DIRECTION_TRUE, "newOffset", "(D)Lcom/mapbox/navigation/ui/maps/route/line/model/ExpressionOffsetData;", "equals", "", "other", "hashCode", "toString", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class ExpressionOffsetData {
    private final int legIndex;
    private final double offset;

    public ExpressionOffsetData(double d7, int i7) {
        this.offset = d7;
        this.legIndex = i7;
    }

    @NotNull
    public abstract <T extends ExpressionOffsetData> T copyWithNewOffset(double newOffset);

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(getClass(), other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maps.route.line.model.ExpressionOffsetData");
        }
        ExpressionOffsetData expressionOffsetData = (ExpressionOffsetData) other;
        return this.offset == expressionOffsetData.offset && this.legIndex == expressionOffsetData.legIndex;
    }

    public final int getLegIndex() {
        return this.legIndex;
    }

    public final double getOffset() {
        return this.offset;
    }

    public int hashCode() {
        return (Double.hashCode(this.offset) * 31) + this.legIndex;
    }

    @NotNull
    public String toString() {
        return "ExpressionOffsetData(offset=" + this.offset + ", legIndex=" + this.legIndex + ')';
    }
}
