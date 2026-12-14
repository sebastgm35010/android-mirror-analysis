package com.mapbox.maps.plugin.animation;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001b\u001cB9\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0015\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/mapbox/maps/plugin/animation/MapAnimationOptions;", "", "owner", "", "duration", "", "startDelay", "interpolator", "Landroid/animation/TimeInterpolator;", "animatorListener", "Landroid/animation/Animator$AnimatorListener;", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Landroid/animation/TimeInterpolator;Landroid/animation/Animator$AnimatorListener;)V", "getAnimatorListener", "()Landroid/animation/Animator$AnimatorListener;", "getDuration", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getInterpolator", "()Landroid/animation/TimeInterpolator;", "getOwner", "()Ljava/lang/String;", "getStartDelay", "equals", "", "other", "hashCode", "", "Builder", "Companion", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapAnimationOptions {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final Animator.AnimatorListener animatorListener;

    @Nullable
    private final Long duration;

    @Nullable
    private final TimeInterpolator interpolator;

    @Nullable
    private final String owner;

    @Nullable
    private final Long startDelay;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0006R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/mapbox/maps/plugin/animation/MapAnimationOptions$Builder;", "", "()V", "animatorListener", "Landroid/animation/Animator$AnimatorListener;", "duration", "", "Ljava/lang/Long;", "interpolator", "Landroid/animation/TimeInterpolator;", "owner", "", "startDelay", "build", "Lcom/mapbox/maps/plugin/animation/MapAnimationOptions;", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @Nullable
        private Animator.AnimatorListener animatorListener;

        @Nullable
        private Long duration;

        @Nullable
        private TimeInterpolator interpolator;

        @Nullable
        private String owner;

        @Nullable
        private Long startDelay;

        @NotNull
        public final Builder animatorListener(@NotNull Animator.AnimatorListener animatorListener) {
            Intrinsics.j(animatorListener, "animatorListener");
            this.animatorListener = animatorListener;
            return this;
        }

        @NotNull
        public final MapAnimationOptions build() {
            return new MapAnimationOptions(this.owner, this.duration, this.startDelay, this.interpolator, this.animatorListener, null);
        }

        @NotNull
        public final Builder duration(long duration) {
            this.duration = Long.valueOf(duration);
            return this;
        }

        @NotNull
        public final Builder interpolator(@NotNull TimeInterpolator interpolator) {
            Intrinsics.j(interpolator, "interpolator");
            this.interpolator = interpolator;
            return this;
        }

        @NotNull
        public final Builder owner(@NotNull String owner) {
            Intrinsics.j(owner, "owner");
            this.owner = owner;
            return this;
        }

        @NotNull
        public final Builder startDelay(long startDelay) {
            this.startDelay = Long.valueOf(startDelay);
            return this;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J%\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\n"}, d2 = {"Lcom/mapbox/maps/plugin/animation/MapAnimationOptions$Companion;", "", "()V", "mapAnimationOptions", "Lcom/mapbox/maps/plugin/animation/MapAnimationOptions;", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Lcom/mapbox/maps/plugin/animation/MapAnimationOptions$Builder;", "", "Lkotlin/ExtensionFunctionType;", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MapAnimationOptions mapAnimationOptions(@NotNull Function1<? super Builder, Unit> block) {
            Intrinsics.j(block, "block");
            Builder builder = new Builder();
            block.invoke(builder);
            return builder.build();
        }

        private Companion() {
        }
    }

    public /* synthetic */ MapAnimationOptions(String str, Long l6, Long l7, TimeInterpolator timeInterpolator, Animator.AnimatorListener animatorListener, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, l6, l7, timeInterpolator, animatorListener);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(MapAnimationOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.maps.plugin.animation.MapAnimationOptions");
        }
        MapAnimationOptions mapAnimationOptions = (MapAnimationOptions) other;
        return Intrinsics.e(this.owner, mapAnimationOptions.owner) && Intrinsics.e(this.duration, mapAnimationOptions.duration) && Intrinsics.e(this.startDelay, mapAnimationOptions.startDelay) && Intrinsics.e(this.interpolator, mapAnimationOptions.interpolator) && Intrinsics.e(this.animatorListener, mapAnimationOptions.animatorListener);
    }

    @Nullable
    public final Animator.AnimatorListener getAnimatorListener() {
        return this.animatorListener;
    }

    @Nullable
    public final Long getDuration() {
        return this.duration;
    }

    @Nullable
    public final TimeInterpolator getInterpolator() {
        return this.interpolator;
    }

    @Nullable
    public final String getOwner() {
        return this.owner;
    }

    @Nullable
    public final Long getStartDelay() {
        return this.startDelay;
    }

    public int hashCode() {
        String str = this.owner;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l6 = this.duration;
        int iHashCode2 = (iHashCode + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.startDelay;
        int iHashCode3 = (iHashCode2 + (l7 == null ? 0 : l7.hashCode())) * 31;
        TimeInterpolator timeInterpolator = this.interpolator;
        int iHashCode4 = (iHashCode3 + (timeInterpolator == null ? 0 : timeInterpolator.hashCode())) * 31;
        Animator.AnimatorListener animatorListener = this.animatorListener;
        return iHashCode4 + (animatorListener != null ? animatorListener.hashCode() : 0);
    }

    private MapAnimationOptions(String str, Long l6, Long l7, TimeInterpolator timeInterpolator, Animator.AnimatorListener animatorListener) {
        this.owner = str;
        this.duration = l6;
        this.startDelay = l7;
        this.interpolator = timeInterpolator;
        this.animatorListener = animatorListener;
    }
}
