package com.mapbox.maps.plugin.animation.animator;

import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.geojson.Point;
import com.mapbox.maps.plugin.animation.CameraAnimatorOptions;
import com.mapbox.maps.plugin.animation.CameraAnimatorType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B2\b\u0016\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u001b\b\u0002\u0010\u0005\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\t¢\u0006\u0002\u0010\nB@\b\u0016\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\f\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u001b\b\u0002\u0010\u0005\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\t¢\u0006\u0002\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/mapbox/maps/plugin/animation/animator/CameraCenterAnimator;", "Lcom/mapbox/maps/plugin/animation/animator/CameraAnimator;", "Lcom/mapbox/geojson/Point;", "options", "Lcom/mapbox/maps/plugin/animation/CameraAnimatorOptions;", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Landroid/animation/ValueAnimator;", "", "Lkotlin/ExtensionFunctionType;", "(Lcom/mapbox/maps/plugin/animation/CameraAnimatorOptions;Lkotlin/jvm/functions/Function1;)V", "evaluator", "Landroid/animation/TypeEvaluator;", "(Landroid/animation/TypeEvaluator;Lcom/mapbox/maps/plugin/animation/CameraAnimatorOptions;Lkotlin/jvm/functions/Function1;)V", "type", "Lcom/mapbox/maps/plugin/animation/CameraAnimatorType;", "getType", "()Lcom/mapbox/maps/plugin/animation/CameraAnimatorType;", "plugin-animation_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CameraCenterAnimator extends CameraAnimator<Point> {

    @NotNull
    private final CameraAnimatorType type;

    public /* synthetic */ CameraCenterAnimator(CameraAnimatorOptions cameraAnimatorOptions, Function1 function1, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(cameraAnimatorOptions, (i7 & 2) != 0 ? null : function1);
    }

    @Override // com.mapbox.maps.plugin.animation.animator.CameraAnimator
    @NotNull
    public CameraAnimatorType getType() {
        return this.type;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraCenterAnimator(@NotNull CameraAnimatorOptions<Point> options, @Nullable Function1<? super ValueAnimator, Unit> function1) {
        super(Evaluators.INSTANCE.getPOINT(), options);
        Intrinsics.j(options, "options");
        this.type = CameraAnimatorType.CENTER;
        if (function1 == null) {
            return;
        }
        function1.invoke(this);
    }

    public /* synthetic */ CameraCenterAnimator(TypeEvaluator typeEvaluator, CameraAnimatorOptions cameraAnimatorOptions, Function1 function1, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeEvaluator, cameraAnimatorOptions, (i7 & 4) != 0 ? null : function1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraCenterAnimator(@NotNull TypeEvaluator<Point> evaluator, @NotNull CameraAnimatorOptions<Point> options, @Nullable Function1<? super ValueAnimator, Unit> function1) {
        super(evaluator, options);
        Intrinsics.j(evaluator, "evaluator");
        Intrinsics.j(options, "options");
        this.type = CameraAnimatorType.CENTER;
        if (function1 == null) {
            return;
        }
        function1.invoke(this);
    }
}
