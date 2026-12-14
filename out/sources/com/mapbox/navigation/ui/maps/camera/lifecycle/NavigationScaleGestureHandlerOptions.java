package com.mapbox.navigation.ui.maps.camera.lifecycle;

import android.content.Context;
import android.graphics.RectF;
import com.mapbox.navigation.ui.maps.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0006\u0010\u0014\u001a\u00020\u0015J\b\u0010\u0016\u001a\u00020\u0017H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/mapbox/navigation/ui/maps/camera/lifecycle/NavigationScaleGestureHandlerOptions;", "", "context", "Landroid/content/Context;", "followingInitialMoveThreshold", "", "followingMultiFingerMoveThreshold", "followingMultiFingerProtectedMoveArea", "Landroid/graphics/RectF;", "(Landroid/content/Context;FFLandroid/graphics/RectF;)V", "getFollowingInitialMoveThreshold", "()F", "getFollowingMultiFingerMoveThreshold", "getFollowingMultiFingerProtectedMoveArea", "()Landroid/graphics/RectF;", "equals", "", "other", "hashCode", "", "toBuilder", "Lcom/mapbox/navigation/ui/maps/camera/lifecycle/NavigationScaleGestureHandlerOptions$Builder;", "toString", "", "Builder", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NavigationScaleGestureHandlerOptions {

    @NotNull
    private final Context context;
    private final float followingInitialMoveThreshold;
    private final float followingMultiFingerMoveThreshold;

    @Nullable
    private final RectF followingMultiFingerProtectedMoveArea;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\b\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mapbox/navigation/ui/maps/camera/lifecycle/NavigationScaleGestureHandlerOptions$Builder;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "followingInitialMoveThreshold", "", "followingMultiFingerMoveThreshold", "followingMultiFingerProtectedMoveArea", "Landroid/graphics/RectF;", "build", "Lcom/mapbox/navigation/ui/maps/camera/lifecycle/NavigationScaleGestureHandlerOptions;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @NotNull
        private final Context context;
        private float followingInitialMoveThreshold;
        private float followingMultiFingerMoveThreshold;

        @Nullable
        private RectF followingMultiFingerProtectedMoveArea;

        public Builder(@NotNull Context context) {
            Intrinsics.j(context, "context");
            this.context = context;
            this.followingInitialMoveThreshold = context.getResources().getDimension(R.dimen.mapbox_navigationCamera_trackingInitialMoveThreshold);
            this.followingMultiFingerMoveThreshold = context.getResources().getDimension(R.dimen.mapbox_navigationCamera_trackingMultiFingerMoveThreshold);
        }

        @NotNull
        public final NavigationScaleGestureHandlerOptions build() {
            return new NavigationScaleGestureHandlerOptions(this.context, this.followingInitialMoveThreshold, this.followingMultiFingerMoveThreshold, this.followingMultiFingerProtectedMoveArea, null);
        }

        @NotNull
        public final Builder followingInitialMoveThreshold(float followingInitialMoveThreshold) {
            this.followingInitialMoveThreshold = followingInitialMoveThreshold;
            return this;
        }

        @NotNull
        public final Builder followingMultiFingerMoveThreshold(float followingMultiFingerMoveThreshold) {
            this.followingMultiFingerMoveThreshold = followingMultiFingerMoveThreshold;
            return this;
        }

        @NotNull
        public final Builder followingMultiFingerProtectedMoveArea(@Nullable RectF followingMultiFingerProtectedMoveArea) {
            this.followingMultiFingerProtectedMoveArea = followingMultiFingerProtectedMoveArea;
            return this;
        }
    }

    public /* synthetic */ NavigationScaleGestureHandlerOptions(Context context, float f7, float f8, RectF rectF, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, f7, f8, rectF);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(NavigationScaleGestureHandlerOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maps.camera.lifecycle.NavigationScaleGestureHandlerOptions");
        }
        NavigationScaleGestureHandlerOptions navigationScaleGestureHandlerOptions = (NavigationScaleGestureHandlerOptions) other;
        return Intrinsics.e(this.context, navigationScaleGestureHandlerOptions.context) && this.followingInitialMoveThreshold == navigationScaleGestureHandlerOptions.followingInitialMoveThreshold && this.followingMultiFingerMoveThreshold == navigationScaleGestureHandlerOptions.followingMultiFingerMoveThreshold && Intrinsics.e(this.followingMultiFingerProtectedMoveArea, navigationScaleGestureHandlerOptions.followingMultiFingerProtectedMoveArea);
    }

    public final float getFollowingInitialMoveThreshold() {
        return this.followingInitialMoveThreshold;
    }

    public final float getFollowingMultiFingerMoveThreshold() {
        return this.followingMultiFingerMoveThreshold;
    }

    @Nullable
    public final RectF getFollowingMultiFingerProtectedMoveArea() {
        return this.followingMultiFingerProtectedMoveArea;
    }

    public int hashCode() {
        int iHashCode = ((((this.context.hashCode() * 31) + Float.hashCode(this.followingInitialMoveThreshold)) * 31) + Float.hashCode(this.followingMultiFingerMoveThreshold)) * 31;
        RectF rectF = this.followingMultiFingerProtectedMoveArea;
        return iHashCode + (rectF != null ? rectF.hashCode() : 0);
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder(this.context).followingInitialMoveThreshold(this.followingInitialMoveThreshold).followingMultiFingerMoveThreshold(this.followingMultiFingerMoveThreshold).followingMultiFingerProtectedMoveArea(this.followingMultiFingerProtectedMoveArea);
    }

    @NotNull
    public String toString() {
        return "NavigationScaleGestureHandlerOptions(context=" + this.context + ", followingInitialMoveThreshold=" + this.followingInitialMoveThreshold + ", followingMultiFingerMoveThreshold=" + this.followingMultiFingerMoveThreshold + ", followingMultiFingerProtectedMoveArea=" + this.followingMultiFingerProtectedMoveArea + ')';
    }

    private NavigationScaleGestureHandlerOptions(Context context, float f7, float f8, RectF rectF) {
        this.context = context;
        this.followingInitialMoveThreshold = f7;
        this.followingMultiFingerMoveThreshold = f8;
        this.followingMultiFingerProtectedMoveArea = rectF;
    }
}
