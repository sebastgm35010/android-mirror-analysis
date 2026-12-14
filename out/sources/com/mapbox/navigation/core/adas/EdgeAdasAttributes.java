package com.mapbox.navigation.core.adas;

import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigator.SpeedLimitInfo;
import com.mapbox.navigator.ValueOnEdge;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.mapbox.navigation.core.adas.AdasEdgeAttributes, reason: from toString */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B1\b\u0002\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0002\u0010\bJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/core/adas/AdasEdgeAttributes;", "", "speedLimit", "", "Lcom/mapbox/navigation/core/adas/AdasSpeedLimitInfo;", "slopes", "Lcom/mapbox/navigation/core/adas/AdasValueOnEdge;", "curvatures", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getCurvatures", "()Ljava/util/List;", "getSlopes", "getSpeedLimit", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class EdgeAdasAttributes {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final List<ValueOnEdge> curvatures;

    @NotNull
    private final List<ValueOnEdge> slopes;

    @NotNull
    private final List<SpeedLimitInfo> speedLimit;

    /* JADX INFO: renamed from: com.mapbox.navigation.core.adas.AdasEdgeAttributes$Companion, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/core/adas/AdasEdgeAttributes$Companion;", "", "()V", "createFromNativeObject", "Lcom/mapbox/navigation/core/adas/AdasEdgeAttributes;", "nativeObj", "Lcom/mapbox/navigator/EdgeAdasAttributes;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final /* synthetic */ EdgeAdasAttributes createFromNativeObject(com.mapbox.navigator.EdgeAdasAttributes nativeObj) {
            Intrinsics.j(nativeObj, "nativeObj");
            List<SpeedLimitInfo> speedLimit = nativeObj.getSpeedLimit();
            Intrinsics.i(speedLimit, "nativeObj.speedLimit");
            List<SpeedLimitInfo> list = speedLimit;
            ArrayList arrayList = new ArrayList(g.v(list, 10));
            for (SpeedLimitInfo it : list) {
                SpeedLimitInfo.Companion companion = SpeedLimitInfo.INSTANCE;
                Intrinsics.i(it, "it");
                arrayList.add(companion.createFromNativeObject(it));
            }
            List<ValueOnEdge> slopes = nativeObj.getSlopes();
            Intrinsics.i(slopes, "nativeObj.slopes");
            List<ValueOnEdge> list2 = slopes;
            ArrayList arrayList2 = new ArrayList(g.v(list2, 10));
            for (ValueOnEdge it2 : list2) {
                ValueOnEdge.Companion companion2 = ValueOnEdge.INSTANCE;
                Intrinsics.i(it2, "it");
                arrayList2.add(companion2.createFromNativeObject(it2));
            }
            List<ValueOnEdge> curvatures = nativeObj.getCurvatures();
            Intrinsics.i(curvatures, "nativeObj.curvatures");
            List<ValueOnEdge> list3 = curvatures;
            ArrayList arrayList3 = new ArrayList(g.v(list3, 10));
            for (ValueOnEdge it3 : list3) {
                ValueOnEdge.Companion companion3 = ValueOnEdge.INSTANCE;
                Intrinsics.i(it3, "it");
                arrayList3.add(companion3.createFromNativeObject(it3));
            }
            return new EdgeAdasAttributes(arrayList, arrayList2, arrayList3, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ EdgeAdasAttributes(List list, List list2, List list3, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, list3);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(EdgeAdasAttributes.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.adas.AdasEdgeAttributes");
        }
        EdgeAdasAttributes edgeAdasAttributes = (EdgeAdasAttributes) other;
        if (Intrinsics.e(this.speedLimit, edgeAdasAttributes.speedLimit) && Intrinsics.e(this.slopes, edgeAdasAttributes.slopes)) {
            return Intrinsics.e(this.curvatures, edgeAdasAttributes.curvatures);
        }
        return false;
    }

    @NotNull
    public final List<ValueOnEdge> getCurvatures() {
        return this.curvatures;
    }

    @NotNull
    public final List<ValueOnEdge> getSlopes() {
        return this.slopes;
    }

    @NotNull
    public final List<SpeedLimitInfo> getSpeedLimit() {
        return this.speedLimit;
    }

    public int hashCode() {
        return (((this.speedLimit.hashCode() * 31) + this.slopes.hashCode()) * 31) + this.curvatures.hashCode();
    }

    @NotNull
    public String toString() {
        return "EdgeAdasAttributes(speedLimit=" + this.speedLimit + ", slopes=" + this.slopes + ", curvatures=" + this.curvatures + ')';
    }

    private EdgeAdasAttributes(List<SpeedLimitInfo> list, List<ValueOnEdge> list2, List<ValueOnEdge> list3) {
        this.speedLimit = list;
        this.slopes = list2;
        this.curvatures = list3;
    }
}
