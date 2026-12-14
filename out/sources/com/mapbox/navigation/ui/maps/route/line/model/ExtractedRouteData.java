package com.mapbox.navigation.ui.maps.route.line.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0080\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\nHÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\bHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/line/model/ExtractedRouteData;", "", "offset", "", "trafficCongestionIdentifier", "", "roadClass", "legIndex", "", "isLegOrigin", "", "(DLjava/lang/String;Ljava/lang/String;IZ)V", "()Z", "getLegIndex", "()I", "getOffset", "()D", "getRoadClass", "()Ljava/lang/String;", "getTrafficCongestionIdentifier", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class ExtractedRouteData {
    private final boolean isLegOrigin;
    private final int legIndex;
    private final double offset;

    @Nullable
    private final String roadClass;

    @NotNull
    private final String trafficCongestionIdentifier;

    public ExtractedRouteData(double d7, @NotNull String trafficCongestionIdentifier, @Nullable String str, int i7, boolean z6) {
        Intrinsics.j(trafficCongestionIdentifier, "trafficCongestionIdentifier");
        this.offset = d7;
        this.trafficCongestionIdentifier = trafficCongestionIdentifier;
        this.roadClass = str;
        this.legIndex = i7;
        this.isLegOrigin = z6;
    }

    public static /* synthetic */ ExtractedRouteData copy$default(ExtractedRouteData extractedRouteData, double d7, String str, String str2, int i7, boolean z6, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            d7 = extractedRouteData.offset;
        }
        double d8 = d7;
        if ((i8 & 2) != 0) {
            str = extractedRouteData.trafficCongestionIdentifier;
        }
        String str3 = str;
        if ((i8 & 4) != 0) {
            str2 = extractedRouteData.roadClass;
        }
        String str4 = str2;
        if ((i8 & 8) != 0) {
            i7 = extractedRouteData.legIndex;
        }
        int i9 = i7;
        if ((i8 & 16) != 0) {
            z6 = extractedRouteData.isLegOrigin;
        }
        return extractedRouteData.copy(d8, str3, str4, i9, z6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getOffset() {
        return this.offset;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTrafficCongestionIdentifier() {
        return this.trafficCongestionIdentifier;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRoadClass() {
        return this.roadClass;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getLegIndex() {
        return this.legIndex;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsLegOrigin() {
        return this.isLegOrigin;
    }

    @NotNull
    public final ExtractedRouteData copy(double offset, @NotNull String trafficCongestionIdentifier, @Nullable String roadClass, int legIndex, boolean isLegOrigin) {
        Intrinsics.j(trafficCongestionIdentifier, "trafficCongestionIdentifier");
        return new ExtractedRouteData(offset, trafficCongestionIdentifier, roadClass, legIndex, isLegOrigin);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtractedRouteData)) {
            return false;
        }
        ExtractedRouteData extractedRouteData = (ExtractedRouteData) other;
        return Intrinsics.e(Double.valueOf(this.offset), Double.valueOf(extractedRouteData.offset)) && Intrinsics.e(this.trafficCongestionIdentifier, extractedRouteData.trafficCongestionIdentifier) && Intrinsics.e(this.roadClass, extractedRouteData.roadClass) && this.legIndex == extractedRouteData.legIndex && this.isLegOrigin == extractedRouteData.isLegOrigin;
    }

    public final int getLegIndex() {
        return this.legIndex;
    }

    public final double getOffset() {
        return this.offset;
    }

    @Nullable
    public final String getRoadClass() {
        return this.roadClass;
    }

    @NotNull
    public final String getTrafficCongestionIdentifier() {
        return this.trafficCongestionIdentifier;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v8, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9 */
    public int hashCode() {
        int iHashCode = ((Double.hashCode(this.offset) * 31) + this.trafficCongestionIdentifier.hashCode()) * 31;
        String str = this.roadClass;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.legIndex)) * 31;
        boolean z6 = this.isLegOrigin;
        ?? r6 = z6;
        if (z6) {
            r6 = 1;
        }
        return iHashCode2 + r6;
    }

    public final boolean isLegOrigin() {
        return this.isLegOrigin;
    }

    @NotNull
    public String toString() {
        return "ExtractedRouteData(offset=" + this.offset + ", trafficCongestionIdentifier=" + this.trafficCongestionIdentifier + ", roadClass=" + ((Object) this.roadClass) + ", legIndex=" + this.legIndex + ", isLegOrigin=" + this.isLegOrigin + ')';
    }

    public /* synthetic */ ExtractedRouteData(double d7, String str, String str2, int i7, boolean z6, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(d7, str, (i8 & 4) != 0 ? null : str2, (i8 & 8) != 0 ? 0 : i7, (i8 & 16) != 0 ? false : z6);
    }
}
