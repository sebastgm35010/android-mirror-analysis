package com.mapbox.navigation.ui.maps.route.line.model;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u001f\u0010\n\u001a\u0002H\u000b\"\b\b\u0000\u0010\u000b*\u00020\u00012\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0002\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0007H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/model/ExtractedRouteRestrictionData;", "Lcom/mapbox/navigation/ui/maps/route/line/model/ExpressionOffsetData;", "offset", "", "isInRestrictedSection", "", "legIndex", "", "(DZI)V", "()Z", "copyWithNewOffset", ExifInterface.GPS_DIRECTION_TRUE, "newOffset", "(D)Lcom/mapbox/navigation/ui/maps/route/line/model/ExpressionOffsetData;", "equals", "other", "", "hashCode", "toString", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ExtractedRouteRestrictionData extends ExpressionOffsetData {
    private final boolean isInRestrictedSection;

    public /* synthetic */ ExtractedRouteRestrictionData(double d7, boolean z6, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(d7, (i8 & 2) != 0 ? false : z6, (i8 & 4) != 0 ? 0 : i7);
    }

    @Override // com.mapbox.navigation.ui.maps.route.line.model.ExpressionOffsetData
    @NotNull
    public <T extends ExpressionOffsetData> T copyWithNewOffset(double newOffset) {
        return new ExtractedRouteRestrictionData(newOffset, this.isInRestrictedSection, getLegIndex());
    }

    @Override // com.mapbox.navigation.ui.maps.route.line.model.ExpressionOffsetData
    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(ExtractedRouteRestrictionData.class, other == null ? null : other.getClass()) || !super.equals(other)) {
            return false;
        }
        if (other != null) {
            return this.isInRestrictedSection == ((ExtractedRouteRestrictionData) other).isInRestrictedSection;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maps.route.line.model.ExtractedRouteRestrictionData");
    }

    @Override // com.mapbox.navigation.ui.maps.route.line.model.ExpressionOffsetData
    public int hashCode() {
        return (super.hashCode() * 31) + Boolean.hashCode(this.isInRestrictedSection);
    }

    /* JADX INFO: renamed from: isInRestrictedSection, reason: from getter */
    public final boolean getIsInRestrictedSection() {
        return this.isInRestrictedSection;
    }

    @Override // com.mapbox.navigation.ui.maps.route.line.model.ExpressionOffsetData
    @NotNull
    public String toString() {
        return "ExtractedRouteRestrictionData(isInRestrictedSection=" + this.isInRestrictedSection + ", offset=" + getOffset() + ", legIndex=" + getLegIndex() + ')';
    }

    public ExtractedRouteRestrictionData(double d7, boolean z6, int i7) {
        super(d7, i7);
        this.isInRestrictedSection = z6;
    }
}
