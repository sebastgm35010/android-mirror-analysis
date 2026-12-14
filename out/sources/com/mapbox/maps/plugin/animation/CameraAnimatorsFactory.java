package com.mapbox.maps.plugin.animation;

import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.view.animation.Interpolator;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.MercatorCoordinate;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.Size;
import com.mapbox.maps.plugin.animation.animator.CameraAnchorAnimator;
import com.mapbox.maps.plugin.animation.animator.CameraAnimator;
import com.mapbox.maps.plugin.animation.animator.CameraBearingAnimator;
import com.mapbox.maps.plugin.animation.animator.CameraCenterAnimator;
import com.mapbox.maps.plugin.animation.animator.CameraPaddingAnimator;
import com.mapbox.maps.plugin.animation.animator.CameraPitchAnimator;
import com.mapbox.maps.plugin.animation.animator.CameraZoomAnimator;
import com.mapbox.maps.plugin.delegates.MapCameraManagerDelegate;
import com.mapbox.maps.plugin.delegates.MapDelegateProvider;
import com.mapbox.maps.plugin.delegates.MapProjectionDelegate;
import com.mapbox.maps.plugin.delegates.MapTransformDelegate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0002\u0018\u0000 &2\u00020\u0001:\u0001&B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J+\u0010\u000b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f2\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0002\u0010\u0012J+\u0010\u0013\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f2\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0002\u0010\u0012J+\u0010\u0014\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f2\u0006\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0002\u0010\u0017J+\u0010\u0018\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f2\u0006\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0002\u0010\u001bJ3\u0010\u001c\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f2\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u00162\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0002\u0010\u001fJ7\u0010 \u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\f2\u0006\u0010!\u001a\u00020\u001a2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0002\u0010#J\f\u0010$\u001a\u00020%*\u00020%H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/mapbox/maps/plugin/animation/CameraAnimatorsFactory;", "", "mapDelegateProvider", "Lcom/mapbox/maps/plugin/delegates/MapDelegateProvider;", "(Lcom/mapbox/maps/plugin/delegates/MapDelegateProvider;)V", "mapCameraManagerDelegate", "Lcom/mapbox/maps/plugin/delegates/MapCameraManagerDelegate;", "mapProjectionDelegate", "Lcom/mapbox/maps/plugin/delegates/MapProjectionDelegate;", "mapTransformDelegate", "Lcom/mapbox/maps/plugin/delegates/MapTransformDelegate;", "getEaseTo", "", "Lcom/mapbox/maps/plugin/animation/animator/CameraAnimator;", "cameraOptions", "Lcom/mapbox/maps/CameraOptions;", "owner", "", "(Lcom/mapbox/maps/CameraOptions;Ljava/lang/String;)[Lcom/mapbox/maps/plugin/animation/animator/CameraAnimator;", "getFlyTo", "getMoveBy", "offset", "Lcom/mapbox/maps/ScreenCoordinate;", "(Lcom/mapbox/maps/ScreenCoordinate;Ljava/lang/String;)[Lcom/mapbox/maps/plugin/animation/animator/CameraAnimator;", "getPitchBy", "pitch", "", "(DLjava/lang/String;)[Lcom/mapbox/maps/plugin/animation/animator/CameraAnimator;", "getRotateBy", DirectionsCriteria.SOURCE_FIRST, "second", "(Lcom/mapbox/maps/ScreenCoordinate;Lcom/mapbox/maps/ScreenCoordinate;Ljava/lang/String;)[Lcom/mapbox/maps/plugin/animation/animator/CameraAnimator;", "getScaleBy", "amount", "anchor", "(DLcom/mapbox/maps/ScreenCoordinate;Ljava/lang/String;)[Lcom/mapbox/maps/plugin/animation/animator/CameraAnimator;", "getSafeFraction", "", "Companion", "plugin-animation_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CameraAnimatorsFactory {

    @JvmField
    @NotNull
    public static final Interpolator CUBIC_BEZIER_INTERPOLATOR;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final long DEFAULT_ANIMATION_DURATION_MS = 300;

    @NotNull
    private static final FastOutSlowInInterpolator DEFAULT_INTERPOLATOR;

    @NotNull
    private static final HashMap<CameraAnimatorType, Function1<ValueAnimator, Unit>> defaultAnimationParameters;

    @NotNull
    private final MapCameraManagerDelegate mapCameraManagerDelegate;

    @NotNull
    private final MapProjectionDelegate mapProjectionDelegate;

    @NotNull
    private final MapTransformDelegate mapTransformDelegate;

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J!\u0010\u0011\u001a\u00020\u000e2\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH\u0007J)\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000b2\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fH\u0007R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000RL\u0010\t\u001a@\u0012\u0004\u0012\u00020\u000b\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000f0\nj\u001f\u0012\u0004\u0012\u00020\u000b\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000f`\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/mapbox/maps/plugin/animation/CameraAnimatorsFactory$Companion;", "", "()V", "CUBIC_BEZIER_INTERPOLATOR", "Landroid/view/animation/Interpolator;", "DEFAULT_ANIMATION_DURATION_MS", "", "DEFAULT_INTERPOLATOR", "Landroidx/interpolator/view/animation/FastOutSlowInInterpolator;", "defaultAnimationParameters", "Ljava/util/HashMap;", "Lcom/mapbox/maps/plugin/animation/CameraAnimatorType;", "Lkotlin/Function1;", "Landroid/animation/ValueAnimator;", "", "Lkotlin/ExtensionFunctionType;", "Lkotlin/collections/HashMap;", "setDefaultAnimatorOptions", V6FeatureType.BLOCK, "type", "plugin-animation_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void setDefaultAnimatorOptions(@NotNull CameraAnimatorType type, @NotNull Function1<? super ValueAnimator, Unit> block) {
            Intrinsics.j(type, "type");
            Intrinsics.j(block, "block");
            CameraAnimatorsFactory.defaultAnimationParameters.put(type, block);
        }

        private Companion() {
        }

        @JvmStatic
        public final void setDefaultAnimatorOptions(@NotNull Function1<? super ValueAnimator, Unit> block) {
            Intrinsics.j(block, "block");
            CameraAnimatorsFactory.defaultAnimationParameters.put(CameraAnimatorType.CENTER, block);
            CameraAnimatorsFactory.defaultAnimationParameters.put(CameraAnimatorType.ZOOM, block);
            CameraAnimatorsFactory.defaultAnimationParameters.put(CameraAnimatorType.BEARING, block);
            CameraAnimatorsFactory.defaultAnimationParameters.put(CameraAnimatorType.PITCH, block);
            CameraAnimatorsFactory.defaultAnimationParameters.put(CameraAnimatorType.ANCHOR, block);
            CameraAnimatorsFactory.defaultAnimationParameters.put(CameraAnimatorType.PADDING, block);
        }
    }

    static {
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.0f, 0.0f, 0.25f, 1.0f);
        Intrinsics.i(interpolatorCreate, "create(\n      0.0f,\n    …  0.25f,\n      1.0f\n    )");
        CUBIC_BEZIER_INTERPOLATOR = interpolatorCreate;
        DEFAULT_INTERPOLATOR = new FastOutSlowInInterpolator();
        HashMap<CameraAnimatorType, Function1<ValueAnimator, Unit>> map = new HashMap<>();
        map.put(CameraAnimatorType.ANCHOR, new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimatorsFactory$Companion$defaultAnimationParameters$1$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ValueAnimator) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull ValueAnimator put) {
                Intrinsics.j(put, "$this$put");
                put.setDuration(300L);
                put.setInterpolator(CameraAnimatorsFactory.DEFAULT_INTERPOLATOR);
            }
        });
        map.put(CameraAnimatorType.BEARING, new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimatorsFactory$Companion$defaultAnimationParameters$1$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ValueAnimator) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull ValueAnimator put) {
                Intrinsics.j(put, "$this$put");
                put.setDuration(300L);
                put.setInterpolator(CameraAnimatorsFactory.DEFAULT_INTERPOLATOR);
            }
        });
        map.put(CameraAnimatorType.PADDING, new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimatorsFactory$Companion$defaultAnimationParameters$1$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ValueAnimator) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull ValueAnimator put) {
                Intrinsics.j(put, "$this$put");
                put.setDuration(300L);
                put.setInterpolator(CameraAnimatorsFactory.DEFAULT_INTERPOLATOR);
            }
        });
        map.put(CameraAnimatorType.PITCH, new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimatorsFactory$Companion$defaultAnimationParameters$1$4
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ValueAnimator) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull ValueAnimator put) {
                Intrinsics.j(put, "$this$put");
                put.setDuration(300L);
                put.setInterpolator(CameraAnimatorsFactory.DEFAULT_INTERPOLATOR);
            }
        });
        map.put(CameraAnimatorType.CENTER, new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimatorsFactory$Companion$defaultAnimationParameters$1$5
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ValueAnimator) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull ValueAnimator put) {
                Intrinsics.j(put, "$this$put");
                put.setDuration(300L);
                put.setInterpolator(CameraAnimatorsFactory.DEFAULT_INTERPOLATOR);
            }
        });
        map.put(CameraAnimatorType.ZOOM, new Function1<ValueAnimator, Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimatorsFactory$Companion$defaultAnimationParameters$1$6
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((ValueAnimator) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull ValueAnimator put) {
                Intrinsics.j(put, "$this$put");
                put.setDuration(300L);
                put.setInterpolator(CameraAnimatorsFactory.DEFAULT_INTERPOLATOR);
            }
        });
        defaultAnimationParameters = map;
    }

    public CameraAnimatorsFactory(@NotNull MapDelegateProvider mapDelegateProvider) {
        Intrinsics.j(mapDelegateProvider, "mapDelegateProvider");
        this.mapTransformDelegate = mapDelegateProvider.getMapTransformDelegate();
        this.mapProjectionDelegate = mapDelegateProvider.getMapProjectionDelegate();
        this.mapCameraManagerDelegate = mapDelegateProvider.getMapCameraManagerDelegate();
    }

    public static /* synthetic */ CameraAnimator[] getEaseTo$default(CameraAnimatorsFactory cameraAnimatorsFactory, CameraOptions cameraOptions, String str, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str = null;
        }
        return cameraAnimatorsFactory.getEaseTo(cameraOptions, str);
    }

    public static /* synthetic */ CameraAnimator[] getFlyTo$default(CameraAnimatorsFactory cameraAnimatorsFactory, CameraOptions cameraOptions, String str, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str = null;
        }
        return cameraAnimatorsFactory.getFlyTo(cameraOptions, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getFlyTo$lambda-31, reason: not valid java name */
    public static final Point m1878getFlyTo$lambda31(CameraAnimatorsFactory this$0, double d7, MercatorCoordinate startPoint, MercatorCoordinate endPoint, double d8, boolean z6, double d9, double d10, double d11, double d12, double d13, float f7, Point point, Point point2) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(startPoint, "$startPoint");
        Intrinsics.j(endPoint, "$endPoint");
        float safeFraction = this$0.getSafeFraction(f7);
        double flyTo$u = safeFraction == 1.0f ? 1.0d : getFlyTo$u(z6, d9, d10, d11, d12, d13, ((double) safeFraction) * d7);
        return this$0.mapProjectionDelegate.unproject(new MercatorCoordinate(startPoint.getX() + ((endPoint.getX() - startPoint.getX()) * flyTo$u), startPoint.getY() + (flyTo$u * (endPoint.getY() - startPoint.getY()))), d8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getFlyTo$lambda-36, reason: not valid java name */
    public static final Double m1879getFlyTo$lambda36(CameraAnimatorsFactory this$0, double d7, double d8, boolean z6, double d9, double d10, double d11, double d12, float f7, Double d13, Double d14) {
        Intrinsics.j(this$0, "this$0");
        return Double.valueOf(d8 + CameraTransform.INSTANCE.scaleZoom(((double) 1) / getFlyTo$w(z6, d9, d10, d11, d12, ((double) this$0.getSafeFraction(f7)) * d7)));
    }

    private static final double getFlyTo$r(double d7, double d8, double d9, double d10, int i7) {
        double d11 = ((d7 * d7) - (d8 * d8)) + (((double) (i7 == 0 ? 1 : -1)) * d9 * d9 * d10 * d10);
        double d12 = 2;
        if (i7 == 0) {
            d7 = d8;
        }
        double d13 = d11 / (((d12 * d7) * d9) * d10);
        return Math.log(Math.sqrt((d13 * d13) + ((double) 1)) - d13);
    }

    private static final double getFlyTo$u(boolean z6, double d7, double d8, double d9, double d10, double d11, double d12) {
        if (z6) {
            return 0.0d;
        }
        return ((d7 * ((Math.cosh(d8) * Math.tanh((d9 * d12) + d8)) - Math.sinh(d8))) / d10) / d11;
    }

    private static final double getFlyTo$w(boolean z6, double d7, double d8, double d9, double d10, double d11) {
        if (z6) {
            return Math.exp(((double) (d7 < d8 ? -1 : 1)) * d9 * d11);
        }
        return Math.cosh(d10) / Math.cosh(d10 + (d9 * d11));
    }

    public static /* synthetic */ CameraAnimator[] getMoveBy$default(CameraAnimatorsFactory cameraAnimatorsFactory, ScreenCoordinate screenCoordinate, String str, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str = null;
        }
        return cameraAnimatorsFactory.getMoveBy(screenCoordinate, str);
    }

    public static /* synthetic */ CameraAnimator[] getPitchBy$default(CameraAnimatorsFactory cameraAnimatorsFactory, double d7, String str, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str = null;
        }
        return cameraAnimatorsFactory.getPitchBy(d7, str);
    }

    public static /* synthetic */ CameraAnimator[] getRotateBy$default(CameraAnimatorsFactory cameraAnimatorsFactory, ScreenCoordinate screenCoordinate, ScreenCoordinate screenCoordinate2, String str, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            str = null;
        }
        return cameraAnimatorsFactory.getRotateBy(screenCoordinate, screenCoordinate2, str);
    }

    private final float getSafeFraction(float f7) {
        if (Float.isNaN(f7)) {
            return 0.0f;
        }
        return f7;
    }

    public static /* synthetic */ CameraAnimator[] getScaleBy$default(CameraAnimatorsFactory cameraAnimatorsFactory, double d7, ScreenCoordinate screenCoordinate, String str, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            screenCoordinate = null;
        }
        if ((i7 & 4) != 0) {
            str = null;
        }
        return cameraAnimatorsFactory.getScaleBy(d7, screenCoordinate, str);
    }

    @JvmStatic
    public static final void setDefaultAnimatorOptions(@NotNull CameraAnimatorType cameraAnimatorType, @NotNull Function1<? super ValueAnimator, Unit> function1) {
        INSTANCE.setDefaultAnimatorOptions(cameraAnimatorType, function1);
    }

    @JvmOverloads
    @NotNull
    public final CameraAnimator<?>[] getEaseTo(@NotNull CameraOptions cameraOptions) {
        Intrinsics.j(cameraOptions, "cameraOptions");
        return getEaseTo$default(this, cameraOptions, null, 2, null);
    }

    @JvmOverloads
    @NotNull
    public final CameraAnimator<?>[] getFlyTo(@NotNull CameraOptions cameraOptions) {
        Intrinsics.j(cameraOptions, "cameraOptions");
        return getFlyTo$default(this, cameraOptions, null, 2, null);
    }

    @JvmOverloads
    @NotNull
    public final CameraAnimator<?>[] getMoveBy(@NotNull ScreenCoordinate offset) {
        Intrinsics.j(offset, "offset");
        return getMoveBy$default(this, offset, null, 2, null);
    }

    @JvmOverloads
    @NotNull
    public final CameraAnimator<?>[] getPitchBy(double d7) {
        return getPitchBy$default(this, d7, null, 2, null);
    }

    @JvmOverloads
    @NotNull
    public final CameraAnimator<?>[] getRotateBy(@NotNull ScreenCoordinate first, @NotNull ScreenCoordinate second) {
        Intrinsics.j(first, "first");
        Intrinsics.j(second, "second");
        return getRotateBy$default(this, first, second, null, 4, null);
    }

    @JvmOverloads
    @NotNull
    public final CameraAnimator<?>[] getScaleBy(double d7) {
        return getScaleBy$default(this, d7, null, null, 6, null);
    }

    @JvmStatic
    public static final void setDefaultAnimatorOptions(@NotNull Function1<? super ValueAnimator, Unit> function1) {
        INSTANCE.setDefaultAnimatorOptions(function1);
    }

    @JvmOverloads
    @NotNull
    public final CameraAnimator<?>[] getEaseTo(@NotNull CameraOptions cameraOptions, @Nullable String owner) {
        Intrinsics.j(cameraOptions, "cameraOptions");
        ArrayList arrayList = new ArrayList();
        final CameraState cameraState = this.mapCameraManagerDelegate.getCameraState();
        Point center = cameraOptions.getCenter();
        if (center != null) {
            CameraCenterAnimator cameraCenterAnimator = new CameraCenterAnimator(CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new Point[]{center}, new Function1<CameraAnimatorOptions.Builder<Point>, Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimatorsFactory$getEaseTo$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((CameraAnimatorOptions.Builder<Point>) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull CameraAnimatorOptions.Builder<Point> cameraAnimatorOptions) {
                    Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                    Point center2 = cameraState.getCenter();
                    Intrinsics.i(center2, "currentCameraState.center");
                    cameraAnimatorOptions.startValue(center2);
                }
            }), defaultAnimationParameters.get(CameraAnimatorType.CENTER));
            if (owner != null) {
                cameraCenterAnimator.setOwner$plugin_animation_publicRelease(owner);
            }
            Unit unit = Unit.f48771a;
            arrayList.add(cameraCenterAnimator);
        }
        final ScreenCoordinate anchor = cameraOptions.getAnchor();
        if (anchor != null) {
            CameraAnchorAnimator cameraAnchorAnimator = new CameraAnchorAnimator(CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new ScreenCoordinate[]{anchor}, new Function1<CameraAnimatorOptions.Builder<ScreenCoordinate>, Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimatorsFactory$getEaseTo$2$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((CameraAnimatorOptions.Builder<ScreenCoordinate>) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull CameraAnimatorOptions.Builder<ScreenCoordinate> cameraAnimatorOptions) {
                    Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                    ScreenCoordinate it = anchor;
                    Intrinsics.i(it, "it");
                    cameraAnimatorOptions.startValue(it);
                }
            }), defaultAnimationParameters.get(CameraAnimatorType.ANCHOR));
            if (owner != null) {
                cameraAnchorAnimator.setOwner$plugin_animation_publicRelease(owner);
            }
            Unit unit2 = Unit.f48771a;
            arrayList.add(cameraAnchorAnimator);
        }
        Double bearing = cameraOptions.getBearing();
        if (bearing != null) {
            CameraBearingAnimator cameraBearingAnimator = new CameraBearingAnimator(CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new Double[]{bearing}, new Function1<CameraAnimatorOptions.Builder<Double>, Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimatorsFactory$getEaseTo$3$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((CameraAnimatorOptions.Builder<Double>) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull CameraAnimatorOptions.Builder<Double> cameraAnimatorOptions) {
                    Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                    cameraAnimatorOptions.startValue(Double.valueOf(cameraState.getBearing()));
                }
            }), true, defaultAnimationParameters.get(CameraAnimatorType.BEARING));
            if (owner != null) {
                cameraBearingAnimator.setOwner$plugin_animation_publicRelease(owner);
            }
            Unit unit3 = Unit.f48771a;
            arrayList.add(cameraBearingAnimator);
        }
        EdgeInsets padding = cameraOptions.getPadding();
        if (padding != null) {
            CameraPaddingAnimator cameraPaddingAnimator = new CameraPaddingAnimator(CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new EdgeInsets[]{padding}, new Function1<CameraAnimatorOptions.Builder<EdgeInsets>, Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimatorsFactory$getEaseTo$4$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((CameraAnimatorOptions.Builder<EdgeInsets>) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull CameraAnimatorOptions.Builder<EdgeInsets> cameraAnimatorOptions) {
                    Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                    EdgeInsets padding2 = cameraState.getPadding();
                    Intrinsics.i(padding2, "currentCameraState.padding");
                    cameraAnimatorOptions.startValue(padding2);
                }
            }), defaultAnimationParameters.get(CameraAnimatorType.PADDING));
            if (owner != null) {
                cameraPaddingAnimator.setOwner$plugin_animation_publicRelease(owner);
            }
            Unit unit4 = Unit.f48771a;
            arrayList.add(cameraPaddingAnimator);
        }
        Double pitch = cameraOptions.getPitch();
        if (pitch != null) {
            CameraPitchAnimator cameraPitchAnimator = new CameraPitchAnimator(CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new Double[]{pitch}, new Function1<CameraAnimatorOptions.Builder<Double>, Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimatorsFactory$getEaseTo$5$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((CameraAnimatorOptions.Builder<Double>) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull CameraAnimatorOptions.Builder<Double> cameraAnimatorOptions) {
                    Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                    cameraAnimatorOptions.startValue(Double.valueOf(cameraState.getPitch()));
                }
            }), defaultAnimationParameters.get(CameraAnimatorType.PITCH));
            if (owner != null) {
                cameraPitchAnimator.setOwner$plugin_animation_publicRelease(owner);
            }
            Unit unit5 = Unit.f48771a;
            arrayList.add(cameraPitchAnimator);
        }
        Double zoom = cameraOptions.getZoom();
        if (zoom != null) {
            CameraZoomAnimator cameraZoomAnimator = new CameraZoomAnimator(CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new Double[]{zoom}, new Function1<CameraAnimatorOptions.Builder<Double>, Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimatorsFactory$getEaseTo$6$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((CameraAnimatorOptions.Builder<Double>) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull CameraAnimatorOptions.Builder<Double> cameraAnimatorOptions) {
                    Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                    cameraAnimatorOptions.startValue(Double.valueOf(cameraState.getZoom()));
                }
            }), defaultAnimationParameters.get(CameraAnimatorType.ZOOM));
            if (owner != null) {
                cameraZoomAnimator.setOwner$plugin_animation_publicRelease(owner);
            }
            Unit unit6 = Unit.f48771a;
            arrayList.add(cameraZoomAnimator);
        }
        ArrayList arrayList2 = new ArrayList(g.v(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((CameraAnimator) ((ValueAnimator) it.next()));
        }
        Object[] array = arrayList2.toArray(new CameraAnimator[0]);
        if (array != null) {
            return (CameraAnimator[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    @JvmOverloads
    @NotNull
    public final CameraAnimator<?>[] getFlyTo(@NotNull CameraOptions cameraOptions, @Nullable String owner) {
        double dMax;
        Intrinsics.j(cameraOptions, "cameraOptions");
        final CameraState cameraState = this.mapCameraManagerDelegate.getCameraState();
        EdgeInsets padding = cameraOptions.getPadding();
        if (padding == null) {
            padding = cameraState.getPadding();
        }
        EdgeInsets edgeInsets = padding;
        Intrinsics.i(edgeInsets, "cameraOptions.padding ?:…urrentCameraState.padding");
        CameraTransform cameraTransform = CameraTransform.INSTANCE;
        Point center = cameraOptions.getCenter();
        if (center == null) {
            center = cameraState.getCenter();
        }
        Intrinsics.i(center, "cameraOptions.center ?: currentCameraState.center");
        Point pointWrapCoordinate = cameraTransform.wrapCoordinate(center);
        Double zoom = cameraOptions.getZoom();
        if (zoom == null) {
            zoom = Double.valueOf(cameraState.getZoom());
        }
        double dDoubleValue = zoom.doubleValue();
        Double bearing = cameraOptions.getBearing();
        if (bearing == null) {
            bearing = Double.valueOf(cameraState.getBearing());
        }
        double dDoubleValue2 = bearing.doubleValue();
        Double pitch = cameraOptions.getPitch();
        if (pitch == null) {
            pitch = Double.valueOf(cameraState.getPitch());
        }
        double dDoubleValue3 = pitch.doubleValue();
        final double bearing2 = cameraState.getBearing();
        final double dPow = Math.pow(2.0d, cameraState.getZoom());
        final double dScaleZoom = cameraTransform.scaleZoom(dPow);
        double dL = kotlin.ranges.d.l(dDoubleValue, this.mapCameraManagerDelegate.getBounds().getMinZoom(), this.mapCameraManagerDelegate.getBounds().getMaxZoom());
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Point center2 = cameraState.getCenter();
        Intrinsics.i(center2, "currentCameraState.center");
        Point pointWrapCoordinate2 = cameraTransform.wrapCoordinate(center2);
        objectRef.f49119b = pointWrapCoordinate2;
        Point pointUnwrapForShortestPath = cameraTransform.unwrapForShortestPath(pointWrapCoordinate2, pointWrapCoordinate);
        objectRef.f49119b = pointUnwrapForShortestPath;
        final MercatorCoordinate mercatorCoordinateProject = this.mapProjectionDelegate.project(pointUnwrapForShortestPath, dPow);
        final MercatorCoordinate mercatorCoordinateProject2 = this.mapProjectionDelegate.project(pointWrapCoordinate, dPow);
        Size size = this.mapTransformDelegate.getSize();
        float pixelRatio = this.mapTransformDelegate.getMapOptions().getPixelRatio();
        if (size.getWidth() == edgeInsets.getLeft() + edgeInsets.getRight() || size.getHeight() == edgeInsets.getBottom() + edgeInsets.getTop()) {
            double d7 = pixelRatio;
            dMax = Math.max(((double) size.getWidth()) / d7, ((double) size.getHeight()) / d7);
        } else {
            double d8 = pixelRatio;
            dMax = Math.max(((((double) size.getWidth()) - edgeInsets.getLeft()) - edgeInsets.getRight()) / d8, ((((double) size.getHeight()) - edgeInsets.getTop()) - edgeInsets.getBottom()) / d8);
        }
        final double d9 = dMax;
        final double dZoomScale = d9 / cameraTransform.zoomScale(dL - dScaleZoom);
        final double dHypot = Math.hypot(cameraTransform.offset(mercatorCoordinateProject2, mercatorCoordinateProject).getX(), cameraTransform.offset(mercatorCoordinateProject2, mercatorCoordinateProject).getY());
        final double d10 = 2.0164d;
        double flyTo$r = dHypot == 0.0d ? Double.POSITIVE_INFINITY : getFlyTo$r(dZoomScale, d9, 2.0164d, dHypot, 0);
        double flyTo$r2 = dHypot != 0.0d ? getFlyTo$r(dZoomScale, d9, 2.0164d, dHypot, 1) : Double.POSITIVE_INFINITY;
        boolean z6 = Math.abs(dHypot) < 1.0E-6d || Double.isInfinite(flyTo$r) || Double.isInfinite(flyTo$r2);
        final double d11 = 1.42d;
        double dAbs = z6 ? Math.abs(Math.log(dZoomScale / d9)) / 1.42d : (flyTo$r2 - flyTo$r) / 1.42d;
        CameraAnimator[] cameraAnimatorArr = new CameraAnimator[3];
        final double d12 = dAbs;
        final boolean z7 = z6;
        final double d13 = flyTo$r;
        TypeEvaluator typeEvaluator = new TypeEvaluator() { // from class: com.mapbox.maps.plugin.animation.c
            @Override // android.animation.TypeEvaluator
            public final Object evaluate(float f7, Object obj, Object obj2) {
                return CameraAnimatorsFactory.m1878getFlyTo$lambda31(this.f45076a, d12, mercatorCoordinateProject, mercatorCoordinateProject2, dPow, z7, d9, d13, d11, d10, dHypot, f7, (Point) obj, (Point) obj2);
            }
        };
        CameraAnimatorOptions.Companion companion = CameraAnimatorOptions.INSTANCE;
        CameraAnimatorOptions cameraAnimatorOptions = companion.cameraAnimatorOptions(new Point[]{pointWrapCoordinate}, new Function1<CameraAnimatorOptions.Builder<Point>, Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimatorsFactory$getFlyTo$animators$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((CameraAnimatorOptions.Builder<Point>) obj);
                return Unit.f48771a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void invoke(@NotNull CameraAnimatorOptions.Builder<Point> cameraAnimatorOptions2) {
                Intrinsics.j(cameraAnimatorOptions2, "$this$cameraAnimatorOptions");
                cameraAnimatorOptions2.startValue(objectRef.f49119b);
            }
        });
        HashMap<CameraAnimatorType, Function1<ValueAnimator, Unit>> map = defaultAnimationParameters;
        CameraCenterAnimator cameraCenterAnimator = new CameraCenterAnimator(typeEvaluator, cameraAnimatorOptions, map.get(CameraAnimatorType.CENTER));
        if (owner != null) {
            cameraCenterAnimator.setOwner$plugin_animation_publicRelease(owner);
            Unit unit = Unit.f48771a;
        }
        Unit unit2 = Unit.f48771a;
        cameraAnimatorArr[0] = cameraCenterAnimator;
        CameraBearingAnimator cameraBearingAnimator = new CameraBearingAnimator(companion.cameraAnimatorOptions(new Double[]{Double.valueOf(dDoubleValue2)}, new Function1<CameraAnimatorOptions.Builder<Double>, Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimatorsFactory$getFlyTo$animators$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((CameraAnimatorOptions.Builder<Double>) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull CameraAnimatorOptions.Builder<Double> cameraAnimatorOptions2) {
                Intrinsics.j(cameraAnimatorOptions2, "$this$cameraAnimatorOptions");
                cameraAnimatorOptions2.startValue(Double.valueOf(bearing2));
            }
        }), true, map.get(CameraAnimatorType.BEARING));
        if (owner != null) {
            cameraBearingAnimator.setOwner$plugin_animation_publicRelease(owner);
        }
        cameraAnimatorArr[1] = cameraBearingAnimator;
        final double d14 = dAbs;
        final boolean z8 = z6;
        final double d15 = flyTo$r;
        CameraZoomAnimator cameraZoomAnimator = new CameraZoomAnimator(new TypeEvaluator() { // from class: com.mapbox.maps.plugin.animation.d
            @Override // android.animation.TypeEvaluator
            public final Object evaluate(float f7, Object obj, Object obj2) {
                return CameraAnimatorsFactory.m1879getFlyTo$lambda36(this.f45087a, d14, dScaleZoom, z8, dZoomScale, d9, d11, d15, f7, (Double) obj, (Double) obj2);
            }
        }, companion.cameraAnimatorOptions(new Double[]{Double.valueOf(dL)}, new Function1<CameraAnimatorOptions.Builder<Double>, Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimatorsFactory$getFlyTo$animators$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((CameraAnimatorOptions.Builder<Double>) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull CameraAnimatorOptions.Builder<Double> cameraAnimatorOptions2) {
                Intrinsics.j(cameraAnimatorOptions2, "$this$cameraAnimatorOptions");
                cameraAnimatorOptions2.startValue(Double.valueOf(dScaleZoom));
            }
        }), map.get(CameraAnimatorType.ZOOM));
        if (owner != null) {
            cameraZoomAnimator.setOwner$plugin_animation_publicRelease(owner);
        }
        cameraAnimatorArr[2] = cameraZoomAnimator;
        List listQ = f.q(cameraAnimatorArr);
        CameraPitchAnimator cameraPitchAnimator = new CameraPitchAnimator(companion.cameraAnimatorOptions(new Double[]{Double.valueOf(dDoubleValue3)}, new Function1<CameraAnimatorOptions.Builder<Double>, Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimatorsFactory.getFlyTo.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((CameraAnimatorOptions.Builder<Double>) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull CameraAnimatorOptions.Builder<Double> cameraAnimatorOptions2) {
                Intrinsics.j(cameraAnimatorOptions2, "$this$cameraAnimatorOptions");
                cameraAnimatorOptions2.startValue(Double.valueOf(cameraState.getPitch()));
            }
        }), map.get(CameraAnimatorType.PITCH));
        if (owner != null) {
            cameraPitchAnimator.setOwner$plugin_animation_publicRelease(owner);
        }
        listQ.add(cameraPitchAnimator);
        CameraPaddingAnimator cameraPaddingAnimator = new CameraPaddingAnimator(companion.cameraAnimatorOptions(new EdgeInsets[]{edgeInsets}, new Function1<CameraAnimatorOptions.Builder<EdgeInsets>, Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimatorsFactory.getFlyTo.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((CameraAnimatorOptions.Builder<EdgeInsets>) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull CameraAnimatorOptions.Builder<EdgeInsets> cameraAnimatorOptions2) {
                Intrinsics.j(cameraAnimatorOptions2, "$this$cameraAnimatorOptions");
                EdgeInsets padding2 = cameraState.getPadding();
                Intrinsics.i(padding2, "currentCameraState.padding");
                cameraAnimatorOptions2.startValue(padding2);
            }
        }), map.get(CameraAnimatorType.PADDING));
        if (owner != null) {
            cameraPaddingAnimator.setOwner$plugin_animation_publicRelease(owner);
        }
        listQ.add(cameraPaddingAnimator);
        Object[] array = listQ.toArray(new CameraAnimator[0]);
        if (array != null) {
            return (CameraAnimator[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    @JvmOverloads
    @NotNull
    public final CameraAnimator<?>[] getMoveBy(@NotNull ScreenCoordinate offset, @Nullable String owner) {
        Intrinsics.j(offset, "offset");
        final CameraState cameraState = this.mapCameraManagerDelegate.getCameraState();
        CameraAnimator<?>[] cameraAnimatorArr = new CameraAnimator[1];
        CameraCenterAnimator cameraCenterAnimator = new CameraCenterAnimator(CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new Point[]{CameraTransform.INSTANCE.calculateLatLngMoveBy(offset, cameraState, this.mapTransformDelegate, this.mapCameraManagerDelegate)}, new Function1<CameraAnimatorOptions.Builder<Point>, Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimatorsFactory$getMoveBy$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((CameraAnimatorOptions.Builder<Point>) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull CameraAnimatorOptions.Builder<Point> cameraAnimatorOptions) {
                Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                Point center = cameraState.getCenter();
                Intrinsics.i(center, "cameraState.center");
                cameraAnimatorOptions.startValue(center);
            }
        }), defaultAnimationParameters.get(CameraAnimatorType.CENTER));
        if (owner != null) {
            cameraCenterAnimator.setOwner$plugin_animation_publicRelease(owner);
        }
        Unit unit = Unit.f48771a;
        cameraAnimatorArr[0] = cameraCenterAnimator;
        return cameraAnimatorArr;
    }

    @JvmOverloads
    @NotNull
    public final CameraAnimator<?>[] getPitchBy(double pitch, @Nullable String owner) {
        final double pitch2 = this.mapCameraManagerDelegate.getCameraState().getPitch();
        CameraAnimator<?>[] cameraAnimatorArr = new CameraAnimator[1];
        CameraPitchAnimator cameraPitchAnimator = new CameraPitchAnimator(CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new Double[]{Double.valueOf(pitch + pitch2)}, new Function1<CameraAnimatorOptions.Builder<Double>, Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimatorsFactory$getPitchBy$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((CameraAnimatorOptions.Builder<Double>) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull CameraAnimatorOptions.Builder<Double> cameraAnimatorOptions) {
                Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                cameraAnimatorOptions.startValue(Double.valueOf(pitch2));
            }
        }), defaultAnimationParameters.get(CameraAnimatorType.PITCH));
        if (owner != null) {
            cameraPitchAnimator.setOwner$plugin_animation_publicRelease(owner);
        }
        Unit unit = Unit.f48771a;
        cameraAnimatorArr[0] = cameraPitchAnimator;
        return cameraAnimatorArr;
    }

    @JvmOverloads
    @NotNull
    public final CameraAnimator<?>[] getRotateBy(@NotNull ScreenCoordinate first, @NotNull ScreenCoordinate second, @Nullable String owner) {
        Intrinsics.j(first, "first");
        Intrinsics.j(second, "second");
        CameraState cameraState = this.mapCameraManagerDelegate.getCameraState();
        Size size = this.mapTransformDelegate.getMapOptions().getSize();
        final double bearing = cameraState.getBearing();
        if (size == null) {
            return new CameraAnimator[0];
        }
        CameraTransform cameraTransform = CameraTransform.INSTANCE;
        EdgeInsets padding = cameraState.getPadding();
        Intrinsics.i(padding, "cameraOptions.padding");
        ScreenCoordinate mapCenter = cameraTransform.getMapCenter(padding, size);
        double d7 = -cameraTransform.deg2rad(bearing);
        ScreenCoordinate screenCoordinateOffset = cameraTransform.offset(first, mapCenter);
        if (Math.hypot(screenCoordinateOffset.getX(), screenCoordinateOffset.getY()) < 200.0d) {
            double dAtan2 = Math.atan2(screenCoordinateOffset.getY(), screenCoordinateOffset.getX());
            double d8 = -200;
            mapCenter = new ScreenCoordinate(first.getX() + (Math.cos(dAtan2) * d8), (Math.sin(dAtan2) * d8) + first.getY());
        }
        CameraAnimator<?>[] cameraAnimatorArr = new CameraAnimator[1];
        CameraBearingAnimator cameraBearingAnimator = new CameraBearingAnimator(CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new Double[]{Double.valueOf(-cameraTransform.rad2deg(d7 + cameraTransform.angleBetween(cameraTransform.offset(first, mapCenter), cameraTransform.offset(second, mapCenter))))}, new Function1<CameraAnimatorOptions.Builder<Double>, Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimatorsFactory$getRotateBy$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((CameraAnimatorOptions.Builder<Double>) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull CameraAnimatorOptions.Builder<Double> cameraAnimatorOptions) {
                Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                cameraAnimatorOptions.startValue(Double.valueOf(bearing));
            }
        }), true, defaultAnimationParameters.get(CameraAnimatorType.BEARING));
        if (owner != null) {
            cameraBearingAnimator.setOwner$plugin_animation_publicRelease(owner);
        }
        Unit unit = Unit.f48771a;
        cameraAnimatorArr[0] = cameraBearingAnimator;
        return cameraAnimatorArr;
    }

    @JvmOverloads
    @NotNull
    public final CameraAnimator<?>[] getScaleBy(double d7, @Nullable ScreenCoordinate screenCoordinate) {
        return getScaleBy$default(this, d7, screenCoordinate, null, 4, null);
    }

    @JvmOverloads
    @NotNull
    public final CameraAnimator<?>[] getScaleBy(double amount, @Nullable final ScreenCoordinate anchor, @Nullable String owner) {
        ArrayList arrayList = new ArrayList();
        if (anchor != null) {
            CameraAnchorAnimator cameraAnchorAnimator = new CameraAnchorAnimator(CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new ScreenCoordinate[]{anchor}, new Function1<CameraAnimatorOptions.Builder<ScreenCoordinate>, Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimatorsFactory$getScaleBy$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((CameraAnimatorOptions.Builder<ScreenCoordinate>) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull CameraAnimatorOptions.Builder<ScreenCoordinate> cameraAnimatorOptions) {
                    Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                    cameraAnimatorOptions.startValue(anchor);
                }
            }), defaultAnimationParameters.get(CameraAnimatorType.ANCHOR));
            if (owner != null) {
                cameraAnchorAnimator.setOwner$plugin_animation_publicRelease(owner);
            }
            Unit unit = Unit.f48771a;
            arrayList.add(cameraAnchorAnimator);
        }
        final double zoom = this.mapCameraManagerDelegate.getCameraState().getZoom();
        CameraZoomAnimator cameraZoomAnimator = new CameraZoomAnimator(CameraAnimatorOptions.INSTANCE.cameraAnimatorOptions(new Double[]{Double.valueOf(CameraTransform.INSTANCE.calculateScaleBy(amount, zoom))}, new Function1<CameraAnimatorOptions.Builder<Double>, Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimatorsFactory.getScaleBy.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((CameraAnimatorOptions.Builder<Double>) obj);
                return Unit.f48771a;
            }

            public final void invoke(@NotNull CameraAnimatorOptions.Builder<Double> cameraAnimatorOptions) {
                Intrinsics.j(cameraAnimatorOptions, "$this$cameraAnimatorOptions");
                cameraAnimatorOptions.startValue(Double.valueOf(zoom));
            }
        }), defaultAnimationParameters.get(CameraAnimatorType.ZOOM));
        if (owner != null) {
            cameraZoomAnimator.setOwner$plugin_animation_publicRelease(owner);
        }
        Unit unit2 = Unit.f48771a;
        arrayList.add(cameraZoomAnimator);
        ArrayList arrayList2 = new ArrayList(g.v(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((CameraAnimator) ((ValueAnimator) it.next()));
        }
        Object[] array = arrayList2.toArray(new CameraAnimator[0]);
        if (array != null) {
            return (CameraAnimator[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }
}
