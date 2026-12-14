package com.mapbox.navigation.core.adas;

import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.mapbox.navigation.core.adas.AdasValueOnEdge, reason: from toString */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/core/adas/AdasValueOnEdge;", "", "shapeIndex", "", "percentAlong", "", EasyDriveProp.VALUE, "(FDD)V", "getPercentAlong", "()D", "getShapeIndex", "()F", "getValue", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class ValueOnEdge {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final double percentAlong;
    private final float shapeIndex;
    private final double value;

    /* JADX INFO: renamed from: com.mapbox.navigation.core.adas.AdasValueOnEdge$Companion, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/core/adas/AdasValueOnEdge$Companion;", "", "()V", "createFromNativeObject", "Lcom/mapbox/navigation/core/adas/AdasValueOnEdge;", "nativeObj", "Lcom/mapbox/navigator/ValueOnEdge;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final /* synthetic */ ValueOnEdge createFromNativeObject(com.mapbox.navigator.ValueOnEdge nativeObj) {
            Intrinsics.j(nativeObj, "nativeObj");
            return new ValueOnEdge(nativeObj.getShapeIndex(), nativeObj.getPercentAlong(), nativeObj.getValue(), null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ ValueOnEdge(float f7, double d7, double d8, DefaultConstructorMarker defaultConstructorMarker) {
        this(f7, d7, d8);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(ValueOnEdge.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.adas.AdasValueOnEdge");
        }
        ValueOnEdge valueOnEdge = (ValueOnEdge) other;
        return this.shapeIndex == valueOnEdge.shapeIndex && this.percentAlong == valueOnEdge.percentAlong && this.value == valueOnEdge.value;
    }

    public final double getPercentAlong() {
        return this.percentAlong;
    }

    public final float getShapeIndex() {
        return this.shapeIndex;
    }

    public final double getValue() {
        return this.value;
    }

    public int hashCode() {
        return (((Float.hashCode(this.shapeIndex) * 31) + Double.hashCode(this.percentAlong)) * 31) + Double.hashCode(this.value);
    }

    @NotNull
    public String toString() {
        return "ValueOnEdge(shapeIndex=" + this.shapeIndex + ", percentAlong=" + this.percentAlong + ", value=" + this.value + ')';
    }

    private ValueOnEdge(float f7, double d7, double d8) {
        this.shapeIndex = f7;
        this.percentAlong = d7;
        this.value = d8;
    }
}
