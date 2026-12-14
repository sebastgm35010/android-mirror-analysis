package com.mapbox.navigation.ui.maps.route.arrow.model;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.appcompat.content.res.AppCompatResources;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001,Bk\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0002\u0010\u0013J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010&\u001a\u00020\u0003H\u0016J\u000e\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*J\b\u0010+\u001a\u00020\u000bH\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0012\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\u0010\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u0006-"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/arrow/model/RouteArrowOptions;", "", "arrowColor", "", "arrowCasingColor", "arrowHeadIconDrawable", "arrowHeadIconCasingDrawable", "arrowHeadIcon", "Landroid/graphics/drawable/Drawable;", "arrowHeadIconCasing", "aboveLayerId", "", "tolerance", "", "arrowShaftScaleExpression", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "arrowShaftCasingScaleExpression", "arrowHeadScaleExpression", "arrowHeadCasingScaleExpression", "(IIIILandroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Ljava/lang/String;DLcom/mapbox/maps/extension/style/expressions/generated/Expression;Lcom/mapbox/maps/extension/style/expressions/generated/Expression;Lcom/mapbox/maps/extension/style/expressions/generated/Expression;Lcom/mapbox/maps/extension/style/expressions/generated/Expression;)V", "getAboveLayerId", "()Ljava/lang/String;", "getArrowCasingColor", "()I", "getArrowColor", "getArrowHeadCasingScaleExpression", "()Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "getArrowHeadIcon", "()Landroid/graphics/drawable/Drawable;", "getArrowHeadIconCasing", "getArrowHeadScaleExpression", "getArrowShaftCasingScaleExpression", "getArrowShaftScaleExpression", "getTolerance", "()D", "equals", "", "other", "hashCode", "toBuilder", "Lcom/mapbox/navigation/ui/maps/route/arrow/model/RouteArrowOptions$Builder;", "context", "Landroid/content/Context;", "toString", "Builder", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteArrowOptions {

    @NotNull
    private final String aboveLayerId;
    private final int arrowCasingColor;
    private final int arrowColor;

    @NotNull
    private final Expression arrowHeadCasingScaleExpression;

    @NotNull
    private final Drawable arrowHeadIcon;

    @NotNull
    private final Drawable arrowHeadIconCasing;
    private final int arrowHeadIconCasingDrawable;
    private final int arrowHeadIconDrawable;

    @NotNull
    private final Expression arrowHeadScaleExpression;

    @NotNull
    private final Expression arrowShaftCasingScaleExpression;

    @NotNull
    private final Expression arrowShaftScaleExpression;
    private final double tolerance;

    public /* synthetic */ RouteArrowOptions(int i7, int i8, int i9, int i10, Drawable drawable, Drawable drawable2, String str, double d7, Expression expression, Expression expression2, Expression expression3, Expression expression4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i7, i8, i9, i10, drawable, drawable2, str, d7, expression, expression2, expression3, expression4);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(RouteArrowOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maps.route.arrow.model.RouteArrowOptions");
        }
        RouteArrowOptions routeArrowOptions = (RouteArrowOptions) other;
        return this.arrowColor == routeArrowOptions.arrowColor && this.arrowCasingColor == routeArrowOptions.arrowCasingColor && this.arrowHeadIconDrawable == routeArrowOptions.arrowHeadIconDrawable && this.arrowHeadIconCasingDrawable == routeArrowOptions.arrowHeadIconCasingDrawable && Intrinsics.e(this.arrowHeadIcon, routeArrowOptions.arrowHeadIcon) && Intrinsics.e(this.arrowHeadIconCasing, routeArrowOptions.arrowHeadIconCasing) && Intrinsics.e(this.aboveLayerId, routeArrowOptions.aboveLayerId) && this.tolerance == routeArrowOptions.tolerance && Intrinsics.e(this.arrowShaftScaleExpression, routeArrowOptions.arrowShaftScaleExpression) && Intrinsics.e(this.arrowShaftCasingScaleExpression, routeArrowOptions.arrowShaftCasingScaleExpression) && Intrinsics.e(this.arrowHeadScaleExpression, routeArrowOptions.arrowHeadScaleExpression) && Intrinsics.e(this.arrowHeadCasingScaleExpression, routeArrowOptions.arrowHeadCasingScaleExpression);
    }

    @NotNull
    public final String getAboveLayerId() {
        return this.aboveLayerId;
    }

    public final int getArrowCasingColor() {
        return this.arrowCasingColor;
    }

    public final int getArrowColor() {
        return this.arrowColor;
    }

    @NotNull
    public final Expression getArrowHeadCasingScaleExpression() {
        return this.arrowHeadCasingScaleExpression;
    }

    @NotNull
    public final Drawable getArrowHeadIcon() {
        return this.arrowHeadIcon;
    }

    @NotNull
    public final Drawable getArrowHeadIconCasing() {
        return this.arrowHeadIconCasing;
    }

    @NotNull
    public final Expression getArrowHeadScaleExpression() {
        return this.arrowHeadScaleExpression;
    }

    @NotNull
    public final Expression getArrowShaftCasingScaleExpression() {
        return this.arrowShaftCasingScaleExpression;
    }

    @NotNull
    public final Expression getArrowShaftScaleExpression() {
        return this.arrowShaftScaleExpression;
    }

    public final double getTolerance() {
        return this.tolerance;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.arrowColor * 31) + this.arrowCasingColor) * 31) + this.arrowHeadIconDrawable) * 31) + this.arrowHeadIconCasingDrawable) * 31) + this.arrowHeadIcon.hashCode()) * 31) + this.arrowHeadIconCasing.hashCode()) * 31) + this.aboveLayerId.hashCode()) * 31) + Double.hashCode(this.tolerance)) * 31) + this.arrowShaftScaleExpression.hashCode()) * 31) + this.arrowShaftCasingScaleExpression.hashCode()) * 31) + this.arrowHeadScaleExpression.hashCode()) * 31) + this.arrowHeadCasingScaleExpression.hashCode();
    }

    @NotNull
    public final Builder toBuilder(@NotNull Context context) {
        Intrinsics.j(context, "context");
        return new Builder(context, this.arrowColor, this.arrowCasingColor, this.arrowHeadIconDrawable, this.arrowHeadIconCasingDrawable, this.aboveLayerId, this.tolerance, this.arrowShaftScaleExpression, this.arrowShaftCasingScaleExpression, this.arrowHeadScaleExpression, this.arrowHeadCasingScaleExpression);
    }

    @NotNull
    public String toString() {
        return "RouteArrowOptions(arrowColor=" + this.arrowColor + ", arrowCasingColor=" + this.arrowCasingColor + ", arrowHeadIconDrawable=" + this.arrowHeadIconDrawable + ", arrowHeadIconCasingDrawable=" + this.arrowHeadIconCasingDrawable + ", arrowHeadIcon=" + this.arrowHeadIcon + ", arrowHeadIconCasing=" + this.arrowHeadIconCasing + ", aboveLayerId='" + this.aboveLayerId + "', tolerance=" + this.tolerance + ", arrowShaftScaleExpression=" + this.arrowShaftScaleExpression + ", arrowShaftCasingScaleExpression=" + this.arrowShaftCasingScaleExpression + ", arrowHeadScaleExpression=" + this.arrowHeadScaleExpression + ", arrowHeadCasingScaleExpression=" + this.arrowHeadCasingScaleExpression + ')';
    }

    private RouteArrowOptions(@ColorInt int i7, @ColorInt int i8, int i9, int i10, Drawable drawable, Drawable drawable2, String str, double d7, Expression expression, Expression expression2, Expression expression3, Expression expression4) {
        this.arrowColor = i7;
        this.arrowCasingColor = i8;
        this.arrowHeadIconDrawable = i9;
        this.arrowHeadIconCasingDrawable = i10;
        this.arrowHeadIcon = drawable;
        this.arrowHeadIconCasing = drawable2;
        this.aboveLayerId = str;
        this.tolerance = d7;
        this.arrowShaftScaleExpression = expression;
        this.arrowShaftCasingScaleExpression = expression2;
        this.arrowHeadScaleExpression = expression3;
        this.arrowHeadCasingScaleExpression = expression4;
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004Bi\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0013J\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u000bJ\u0010\u0010\u0018\u001a\u00020\u00002\b\b\u0001\u0010\u0019\u001a\u00020\u0006J\u0010\u0010\u001a\u001a\u00020\u00002\b\b\u0001\u0010\u0019\u001a\u00020\u0006J\u0010\u0010\u001b\u001a\u00020\u00002\b\b\u0001\u0010\u001c\u001a\u00020\u0006J\u0010\u0010\u001d\u001a\u00020\u00002\b\b\u0001\u0010\u001c\u001a\u00020\u0006J\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u000fJ\u000e\u0010 \u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u000fJ\u000e\u0010!\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u000fJ\u000e\u0010\"\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u000fJ\u000e\u0010#\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\rR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/mapbox/navigation/ui/maps/route/arrow/model/RouteArrowOptions$Builder;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "arrowColor", "", "arrowCasingColor", "arrowHeadIconDrawable", "arrowHeadIconCasingDrawable", "aboveLayerId", "", "tolerance", "", "arrowShaftScaleExpression", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "arrowShaftCasingScaleExpression", "arrowHeadScaleExpression", "arrowHeadCasingScaleExpression", "(Landroid/content/Context;IIIILjava/lang/String;DLcom/mapbox/maps/extension/style/expressions/generated/Expression;Lcom/mapbox/maps/extension/style/expressions/generated/Expression;Lcom/mapbox/maps/extension/style/expressions/generated/Expression;Lcom/mapbox/maps/extension/style/expressions/generated/Expression;)V", "build", "Lcom/mapbox/navigation/ui/maps/route/arrow/model/RouteArrowOptions;", "withAboveLayerId", "layerId", "withArrowCasingColor", "color", "withArrowColor", "withArrowHeadIconCasingDrawable", "drawable", "withArrowHeadIconDrawable", "withArrowShaftCasingScalingExpression", "expression", "withArrowShaftScalingExpression", "withArrowheadCasingScalingExpression", "withArrowheadScalingExpression", "withTolerance", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @Nullable
        private String aboveLayerId;
        private int arrowCasingColor;
        private int arrowColor;

        @Nullable
        private Expression arrowHeadCasingScaleExpression;
        private int arrowHeadIconCasingDrawable;
        private int arrowHeadIconDrawable;

        @Nullable
        private Expression arrowHeadScaleExpression;

        @Nullable
        private Expression arrowShaftCasingScaleExpression;

        @Nullable
        private Expression arrowShaftScaleExpression;

        @NotNull
        private final Context context;
        private double tolerance;

        public Builder(@NotNull Context context, int i7, int i8, int i9, int i10, @Nullable String str, double d7, @Nullable Expression expression, @Nullable Expression expression2, @Nullable Expression expression3, @Nullable Expression expression4) {
            Intrinsics.j(context, "context");
            this.context = context;
            this.arrowColor = i7;
            this.arrowCasingColor = i8;
            this.arrowHeadIconDrawable = i9;
            this.arrowHeadIconCasingDrawable = i10;
            this.aboveLayerId = str;
            this.tolerance = d7;
            this.arrowShaftScaleExpression = expression;
            this.arrowShaftCasingScaleExpression = expression2;
            this.arrowHeadScaleExpression = expression3;
            this.arrowHeadCasingScaleExpression = expression4;
        }

        @NotNull
        public final RouteArrowOptions build() {
            Drawable drawable = AppCompatResources.getDrawable(this.context, this.arrowHeadIconDrawable);
            Drawable drawable2 = AppCompatResources.getDrawable(this.context, this.arrowHeadIconCasingDrawable);
            String str = this.aboveLayerId;
            if (str == null) {
                str = RouteLayerConstants.TOP_LEVEL_ROUTE_LINE_LAYER_ID;
            }
            String str2 = str;
            Expression expressionInterpolate = this.arrowShaftScaleExpression;
            if (expressionInterpolate == null) {
                expressionInterpolate = Expression.INSTANCE.interpolate(new Function1<Expression.InterpolatorBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.arrow.model.RouteArrowOptions$Builder$build$arrowShaftScalingExpression$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.InterpolatorBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.InterpolatorBuilder interpolate) {
                        Intrinsics.j(interpolate, "$this$interpolate");
                        interpolate.linear();
                        interpolate.zoom();
                        interpolate.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.arrow.model.RouteArrowOptions$Builder$build$arrowShaftScalingExpression$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Expression.ExpressionBuilder) obj);
                                return Unit.f48771a;
                            }

                            public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                                Intrinsics.j(stop, "$this$stop");
                                stop.literal(10.0d);
                                stop.literal(2.6d);
                            }
                        });
                        interpolate.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.arrow.model.RouteArrowOptions$Builder$build$arrowShaftScalingExpression$1.2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Expression.ExpressionBuilder) obj);
                                return Unit.f48771a;
                            }

                            public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                                Intrinsics.j(stop, "$this$stop");
                                stop.literal(22.0d);
                                stop.literal(13.0d);
                            }
                        });
                    }
                });
            }
            Expression expression = expressionInterpolate;
            Expression expressionInterpolate2 = this.arrowShaftCasingScaleExpression;
            if (expressionInterpolate2 == null) {
                expressionInterpolate2 = Expression.INSTANCE.interpolate(new Function1<Expression.InterpolatorBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.arrow.model.RouteArrowOptions$Builder$build$arrowShaftCasingScaleExpression$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.InterpolatorBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.InterpolatorBuilder interpolate) {
                        Intrinsics.j(interpolate, "$this$interpolate");
                        interpolate.linear();
                        interpolate.zoom();
                        interpolate.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.arrow.model.RouteArrowOptions$Builder$build$arrowShaftCasingScaleExpression$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Expression.ExpressionBuilder) obj);
                                return Unit.f48771a;
                            }

                            public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                                Intrinsics.j(stop, "$this$stop");
                                stop.literal(10.0d);
                                stop.literal(3.4d);
                            }
                        });
                        interpolate.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.arrow.model.RouteArrowOptions$Builder$build$arrowShaftCasingScaleExpression$1.2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Expression.ExpressionBuilder) obj);
                                return Unit.f48771a;
                            }

                            public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                                Intrinsics.j(stop, "$this$stop");
                                stop.literal(22.0d);
                                stop.literal(17.0d);
                            }
                        });
                    }
                });
            }
            Expression expression2 = expressionInterpolate2;
            Expression expressionInterpolate3 = this.arrowHeadScaleExpression;
            if (expressionInterpolate3 == null) {
                expressionInterpolate3 = Expression.INSTANCE.interpolate(new Function1<Expression.InterpolatorBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.arrow.model.RouteArrowOptions$Builder$build$arrowHeadScalingExpression$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.InterpolatorBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.InterpolatorBuilder interpolate) {
                        Intrinsics.j(interpolate, "$this$interpolate");
                        interpolate.linear();
                        interpolate.zoom();
                        interpolate.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.arrow.model.RouteArrowOptions$Builder$build$arrowHeadScalingExpression$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Expression.ExpressionBuilder) obj);
                                return Unit.f48771a;
                            }

                            public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                                Intrinsics.j(stop, "$this$stop");
                                stop.literal(10.0d);
                                stop.literal(0.2d);
                            }
                        });
                        interpolate.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.arrow.model.RouteArrowOptions$Builder$build$arrowHeadScalingExpression$1.2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Expression.ExpressionBuilder) obj);
                                return Unit.f48771a;
                            }

                            public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                                Intrinsics.j(stop, "$this$stop");
                                stop.literal(22.0d);
                                stop.literal(0.8d);
                            }
                        });
                    }
                });
            }
            Expression expression3 = expressionInterpolate3;
            Expression expressionInterpolate4 = this.arrowHeadCasingScaleExpression;
            if (expressionInterpolate4 == null) {
                expressionInterpolate4 = Expression.INSTANCE.interpolate(new Function1<Expression.InterpolatorBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.arrow.model.RouteArrowOptions$Builder$build$arrowHeadCasingScalingExpression$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Expression.InterpolatorBuilder) obj);
                        return Unit.f48771a;
                    }

                    public final void invoke(@NotNull Expression.InterpolatorBuilder interpolate) {
                        Intrinsics.j(interpolate, "$this$interpolate");
                        interpolate.linear();
                        interpolate.zoom();
                        interpolate.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.arrow.model.RouteArrowOptions$Builder$build$arrowHeadCasingScalingExpression$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Expression.ExpressionBuilder) obj);
                                return Unit.f48771a;
                            }

                            public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                                Intrinsics.j(stop, "$this$stop");
                                stop.literal(10.0d);
                                stop.literal(0.2d);
                            }
                        });
                        interpolate.stop(new Function1<Expression.ExpressionBuilder, Unit>() { // from class: com.mapbox.navigation.ui.maps.route.arrow.model.RouteArrowOptions$Builder$build$arrowHeadCasingScalingExpression$1.2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((Expression.ExpressionBuilder) obj);
                                return Unit.f48771a;
                            }

                            public final void invoke(@NotNull Expression.ExpressionBuilder stop) {
                                Intrinsics.j(stop, "$this$stop");
                                stop.literal(22.0d);
                                stop.literal(0.8d);
                            }
                        });
                    }
                });
            }
            int i7 = this.arrowColor;
            int i8 = this.arrowCasingColor;
            int i9 = this.arrowHeadIconDrawable;
            int i10 = this.arrowHeadIconCasingDrawable;
            Intrinsics.g(drawable);
            Intrinsics.g(drawable2);
            return new RouteArrowOptions(i7, i8, i9, i10, drawable, drawable2, str2, this.tolerance, expression, expression2, expression3, expressionInterpolate4, null);
        }

        @NotNull
        public final Builder withAboveLayerId(@NotNull String layerId) {
            Intrinsics.j(layerId, "layerId");
            this.aboveLayerId = layerId;
            return this;
        }

        @NotNull
        public final Builder withArrowCasingColor(@ColorInt int color) {
            this.arrowCasingColor = color;
            return this;
        }

        @NotNull
        public final Builder withArrowColor(@ColorInt int color) {
            this.arrowColor = color;
            return this;
        }

        @NotNull
        public final Builder withArrowHeadIconCasingDrawable(@DrawableRes int drawable) {
            this.arrowHeadIconCasingDrawable = drawable;
            return this;
        }

        @NotNull
        public final Builder withArrowHeadIconDrawable(@DrawableRes int drawable) {
            this.arrowHeadIconDrawable = drawable;
            return this;
        }

        @NotNull
        public final Builder withArrowShaftCasingScalingExpression(@NotNull Expression expression) {
            Intrinsics.j(expression, "expression");
            this.arrowShaftCasingScaleExpression = expression;
            return this;
        }

        @NotNull
        public final Builder withArrowShaftScalingExpression(@NotNull Expression expression) {
            Intrinsics.j(expression, "expression");
            this.arrowShaftScaleExpression = expression;
            return this;
        }

        @NotNull
        public final Builder withArrowheadCasingScalingExpression(@NotNull Expression expression) {
            Intrinsics.j(expression, "expression");
            this.arrowHeadCasingScaleExpression = expression;
            return this;
        }

        @NotNull
        public final Builder withArrowheadScalingExpression(@NotNull Expression expression) {
            Intrinsics.j(expression, "expression");
            this.arrowHeadScaleExpression = expression;
            return this;
        }

        @NotNull
        public final Builder withTolerance(double tolerance) {
            this.tolerance = tolerance;
            return this;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public Builder(@NotNull Context context) {
            Intrinsics.j(context, "context");
            RouteLayerConstants routeLayerConstants = RouteLayerConstants.INSTANCE;
            this(context, routeLayerConstants.getMANEUVER_ARROW_COLOR$libnavui_maps_release(), routeLayerConstants.getMANEUVER_ARROW_CASING_COLOR$libnavui_maps_release(), routeLayerConstants.getMANEUVER_ARROWHEAD_ICON_DRAWABLE$libnavui_maps_release(), routeLayerConstants.getMANEUVER_ARROWHEAD_ICON_CASING_DRAWABLE$libnavui_maps_release(), null, 0.375d, null, null, null, null);
        }
    }
}
