package com.mapbox.maps.plugin.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.MapboxCameraAnimationException;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.plugin.MapCameraPlugin;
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
import com.mapbox.maps.threading.AnimationThreadController;
import com.mapbox.maps.util.MathUtils;
import com.mapbox.navigation.core.routerefresh.RouteRefreshExtra;
import com.umeng.analytics.pro.f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 ¯\u00012\u00020\u00012\u00020\u0002:\u0004®\u0001¯\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010W\u001a\u00020X2\u000e\u0010Y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000fH\u0016J\u0010\u0010Z\u001a\u00020X2\u0006\u0010Y\u001a\u000209H\u0016J\u0016\u0010[\u001a\u00020X2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00170\u001fH\u0016J\u0016\u0010\\\u001a\u00020X2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020(0\u001fH\u0016J\u0016\u0010]\u001a\u00020X2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020B0\u001fH\u0016J\u0016\u0010^\u001a\u00020X2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00170\u001fH\u0016J\u0016\u0010_\u001a\u00020X2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00170\u001fH\u0016J\u0018\u0010`\u001a\u00020\u00172\u0006\u0010a\u001a\u00020\u00172\u0006\u0010b\u001a\u00020\u0017H\u0016J\u0016\u0010c\u001a\u00020X2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020f0eH\u0016J\b\u0010g\u001a\u00020XH\u0002J\b\u0010h\u001a\u00020XH\u0016J\b\u0010i\u001a\u00020XH\u0002J1\u0010j\u001a\u00020Q2\f\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00050l2\u0019\u0010m\u001a\u0015\u0012\u0004\u0012\u00020Q\u0012\u0004\u0012\u00020X\u0018\u00010n¢\u0006\u0002\boH\u0016J9\u0010p\u001a\u00020Q2\f\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00170l2\u0006\u0010q\u001a\u0002012\u0019\u0010m\u001a\u0015\u0012\u0004\u0012\u00020Q\u0012\u0004\u0012\u00020X\u0018\u00010n¢\u0006\u0002\boH\u0016J1\u0010r\u001a\u00020Q2\f\u0010k\u001a\b\u0012\u0004\u0012\u00020(0l2\u0019\u0010m\u001a\u0015\u0012\u0004\u0012\u00020Q\u0012\u0004\u0012\u00020X\u0018\u00010n¢\u0006\u0002\boH\u0016J1\u0010s\u001a\u00020Q2\f\u0010k\u001a\b\u0012\u0004\u0012\u00020B0l2\u0019\u0010m\u001a\u0015\u0012\u0004\u0012\u00020Q\u0012\u0004\u0012\u00020X\u0018\u00010n¢\u0006\u0002\boH\u0016J1\u0010t\u001a\u00020Q2\f\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00170l2\u0019\u0010m\u001a\u0015\u0012\u0004\u0012\u00020Q\u0012\u0004\u0012\u00020X\u0018\u00010n¢\u0006\u0002\boH\u0016J1\u0010u\u001a\u00020Q2\f\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00170l2\u0019\u0010m\u001a\u0015\u0012\u0004\u0012\u00020Q\u0012\u0004\u0012\u00020X\u0018\u00010n¢\u0006\u0002\boH\u0016J\u001a\u0010v\u001a\u00020w2\u0006\u0010x\u001a\u00020y2\b\u0010z\u001a\u0004\u0018\u00010{H\u0016J\u001a\u0010|\u001a\u00020w2\u0006\u0010x\u001a\u00020y2\b\u0010z\u001a\u0004\u0018\u00010{H\u0016J\u001a\u0010}\u001a\u00020w2\u0006\u0010~\u001a\u00020\u00052\b\u0010z\u001a\u0004\u0018\u00010{H\u0016J\u001e\u0010\u007f\u001a\u00020X2\u000b\u0010\u0080\u0001\u001a\u0006\u0012\u0002\b\u00030\u00122\u0007\u0010\u0081\u0001\u001a\u00020QH\u0002JH\u0010\u0082\u0001\u001a\u00020X2\u0007\u0010\u0083\u0001\u001a\u00020\u00172\u0007\u0010\u0084\u0001\u001a\u00020\u00172\u0006\u0010R\u001a\u00020\u00172\u0006\u0010J\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\r\u0010C\u001a\t\u0012\u0004\u0012\u00020\u00170\u0085\u0001H\u0016¢\u0006\u0003\u0010\u0086\u0001J\u0012\u0010\u0087\u0001\u001a\u00020X2\u0007\u0010\u0088\u0001\u001a\u00020=H\u0016J\u0017\u0010\u0089\u0001\u001a\u00020X2\u0006\u0010x\u001a\u00020yH\u0001¢\u0006\u0003\b\u008a\u0001J\u001b\u0010\u008b\u0001\u001a\u00020w2\u0006\u0010J\u001a\u00020\u00172\b\u0010z\u001a\u0004\u0018\u00010{H\u0016J$\u0010\u008c\u0001\u001a\u00020X2\u0013\u0010\u0010\u001a\u000b\u0012\u0006\b\u0001\u0012\u00020Q0\u0085\u0001\"\u00020QH\u0016¢\u0006\u0003\u0010\u008d\u0001J$\u0010\u008e\u0001\u001a\u00020X2\u0013\u0010\u0010\u001a\u000b\u0012\u0006\b\u0001\u0012\u00020Q0\u0085\u0001\"\u00020QH\u0016¢\u0006\u0003\u0010\u008d\u0001J%\u0010\u008f\u0001\u001a\u00020X2\u0014\u0010\u0090\u0001\u001a\u000b\u0012\u0006\b\u0001\u0012\u00020Q0\u0085\u0001\"\u00020QH\u0016¢\u0006\u0003\u0010\u008d\u0001J\u0016\u0010\u0091\u0001\u001a\u00020X2\u000b\u0010\u0080\u0001\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0002J\u0016\u0010\u0092\u0001\u001a\u00020X2\u000b\u0010\u0080\u0001\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0002J\u0019\u0010\u0093\u0001\u001a\u00020X2\u000e\u0010Y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000fH\u0016J\u0011\u0010\u0094\u0001\u001a\u00020X2\u0006\u0010Y\u001a\u000209H\u0016J\u0017\u0010\u0095\u0001\u001a\u00020X2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00170\u001fH\u0016J\u0017\u0010\u0096\u0001\u001a\u00020X2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020(0\u001fH\u0016J\u0017\u0010\u0097\u0001\u001a\u00020X2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020B0\u001fH\u0016J\u0017\u0010\u0098\u0001\u001a\u00020X2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00170\u001fH\u0016J\u0017\u0010\u0099\u0001\u001a\u00020X2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00170\u001fH\u0016J%\u0010\u009a\u0001\u001a\u00020w2\u0007\u0010\u009b\u0001\u001a\u00020\u00052\u0007\u0010\u009c\u0001\u001a\u00020\u00052\b\u0010z\u001a\u0004\u0018\u00010{H\u0016J%\u0010\u009d\u0001\u001a\u00020w2\u0006\u0010a\u001a\u00020\u00172\b\u0010~\u001a\u0004\u0018\u00010\u00052\b\u0010z\u001a\u0004\u0018\u00010{H\u0016J\u0011\u0010\u009e\u0001\u001a\u0002012\u0006\u0010x\u001a\u00020yH\u0002J.\u0010\u009f\u0001\u001a\u0002012\u0013\u0010 \u0001\u001a\u000e\u0012\t\b\u0001\u0012\u0005\u0018\u00010¡\u00010\u0085\u00012\b\u0010¢\u0001\u001a\u00030£\u0001H\u0002¢\u0006\u0003\u0010¤\u0001J,\u0010¥\u0001\u001a\u00020w2\u0011\u0010\u0010\u001a\r\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00120\u0085\u00012\b\u0010z\u001a\u0004\u0018\u00010{H\u0002¢\u0006\u0003\u0010¦\u0001J\u0007\u0010§\u0001\u001a\u00020XJ.\u0010¨\u0001\u001a\u00020X2\u0014\u0010\u0090\u0001\u001a\u000b\u0012\u0006\b\u0001\u0012\u00020Q0\u0085\u0001\"\u00020Q2\u0007\u0010©\u0001\u001a\u000201H\u0016¢\u0006\u0003\u0010ª\u0001J\u0016\u0010«\u0001\u001a\u0002012\u000b\u0010¬\u0001\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0002J\u0016\u0010\u00ad\u0001\u001a\u00020X2\u000b\u0010¬\u0001\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0002R/\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u00058V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R4\u0010\u0010\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00120\u0011j\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0012`\u00138\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0015\u0010\u0016R/\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0004\u001a\u0004\u0018\u00010\u00178B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u001f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010 \u001a\u00020!X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R/\u0010)\u001a\u0004\u0018\u00010(2\b\u0010\u0004\u001a\u0004\u0018\u00010(8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u001f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00100\u001a\u000201X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0010\u00106\u001a\u0004\u0018\u000107X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00108\u001a\b\u0012\u0004\u0012\u0002090\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020=X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020?X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020AX\u0082.¢\u0006\u0002\n\u0000R/\u0010C\u001a\u0004\u0018\u00010B2\b\u0010\u0004\u001a\u0004\u0018\u00010B8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bH\u0010\f\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001a\u0010I\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0\u001f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010J\u001a\u0004\u0018\u00010\u00172\b\u0010\u0004\u001a\u0004\u0018\u00010\u00178B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bM\u0010\f\u001a\u0004\bK\u0010\u001a\"\u0004\bL\u0010\u001cR\u001a\u0010N\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u001f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010O\u001a\b\u0012\u0004\u0012\u00020Q0PX\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010R\u001a\u0004\u0018\u00010\u00172\b\u0010\u0004\u001a\u0004\u0018\u00010\u00178B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bU\u0010\f\u001a\u0004\bS\u0010\u001a\"\u0004\bT\u0010\u001cR\u001a\u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u001f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006°\u0001"}, d2 = {"Lcom/mapbox/maps/plugin/animation/CameraAnimationsPluginImpl;", "Lcom/mapbox/maps/plugin/animation/CameraAnimationsPlugin;", "Lcom/mapbox/maps/plugin/MapCameraPlugin;", "()V", "<set-?>", "Lcom/mapbox/maps/ScreenCoordinate;", "anchor", "getAnchor", "()Lcom/mapbox/maps/ScreenCoordinate;", "setAnchor", "(Lcom/mapbox/maps/ScreenCoordinate;)V", "anchor$delegate", "Lkotlin/properties/ReadWriteProperty;", "anchorListeners", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/mapbox/maps/plugin/animation/CameraAnimatorNullableChangeListener;", "animators", "Ljava/util/HashSet;", "Lcom/mapbox/maps/plugin/animation/animator/CameraAnimator;", "Lkotlin/collections/HashSet;", "getAnimators$plugin_animation_publicRelease$annotations", "getAnimators$plugin_animation_publicRelease", "()Ljava/util/HashSet;", "", "bearing", "getBearing", "()Ljava/lang/Double;", "setBearing", "(Ljava/lang/Double;)V", "bearing$delegate", "bearingListeners", "Lcom/mapbox/maps/plugin/animation/CameraAnimatorChangeListener;", "cameraAnimationsFactory", "Lcom/mapbox/maps/plugin/animation/CameraAnimatorsFactory;", "getCameraAnimationsFactory", "()Lcom/mapbox/maps/plugin/animation/CameraAnimatorsFactory;", "setCameraAnimationsFactory", "(Lcom/mapbox/maps/plugin/animation/CameraAnimatorsFactory;)V", "cameraOptionsBuilder", "Lcom/mapbox/maps/CameraOptions$Builder;", "Lcom/mapbox/geojson/Point;", TtmlNode.CENTER, "getCenter", "()Lcom/mapbox/geojson/Point;", "setCenter", "(Lcom/mapbox/geojson/Point;)V", "center$delegate", "centerListeners", "debugMode", "", "getDebugMode", "()Z", "setDebugMode", "(Z)V", "highLevelAnimatorSet", "Lcom/mapbox/maps/plugin/animation/HighLevelAnimatorSet;", "lifecycleListeners", "Lcom/mapbox/maps/plugin/animation/CameraAnimationsLifecycleListener;", "mapCameraManagerDelegate", "Lcom/mapbox/maps/plugin/delegates/MapCameraManagerDelegate;", "mapDelegateProvider", "Lcom/mapbox/maps/plugin/delegates/MapDelegateProvider;", "mapProjectionDelegate", "Lcom/mapbox/maps/plugin/delegates/MapProjectionDelegate;", "mapTransformDelegate", "Lcom/mapbox/maps/plugin/delegates/MapTransformDelegate;", "Lcom/mapbox/maps/EdgeInsets;", "padding", "getPadding", "()Lcom/mapbox/maps/EdgeInsets;", "setPadding", "(Lcom/mapbox/maps/EdgeInsets;)V", "padding$delegate", "paddingListeners", "pitch", "getPitch", "setPitch", "pitch$delegate", "pitchListeners", "runningAnimatorsQueue", "Ljava/util/LinkedHashSet;", "Landroid/animation/ValueAnimator;", "zoom", "getZoom", "setZoom", "zoom$delegate", "zoomListeners", "addCameraAnchorChangeListener", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "addCameraAnimationsLifecycleListener", "addCameraBearingChangeListener", "addCameraCenterChangeListener", "addCameraPaddingChangeListener", "addCameraPitchChangeListener", "addCameraZoomChangeListener", "calculateScaleBy", "amount", "currentZoom", "cancelAllAnimators", "exceptOwnerList", "", "", "cancelAnimatorSet", "cleanup", "commitChanges", "createAnchorAnimator", "options", "Lcom/mapbox/maps/plugin/animation/CameraAnimatorOptions;", V6FeatureType.BLOCK, "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "createBearingAnimator", "useShortestPath", "createCenterAnimator", "createPaddingAnimator", "createPitchAnimator", "createZoomAnimator", "easeTo", "Lcom/mapbox/maps/plugin/animation/Cancelable;", "cameraOptions", "Lcom/mapbox/maps/CameraOptions;", "animationOptions", "Lcom/mapbox/maps/plugin/animation/MapAnimationOptions;", "flyTo", "moveBy", "screenCoordinate", "onAnimationUpdateInternal", "animator", "valueAnimator", "onCameraMove", f.C, "lon", "", "(DDDDD[Ljava/lang/Double;)V", "onDelegateProvider", "delegateProvider", "performMapJump", "performMapJump$plugin_animation_publicRelease", "pitchBy", "playAnimatorsSequentially", "([Landroid/animation/ValueAnimator;)V", "playAnimatorsTogether", "registerAnimators", "cameraAnimators", "registerInternalListener", "registerInternalUpdateListener", "removeCameraAnchorChangeListener", "removeCameraAnimationsLifecycleListener", "removeCameraBearingChangeListener", "removeCameraCenterChangeListener", "removeCameraPaddingChangeListener", "removeCameraPitchChangeListener", "removeCameraZoomChangeListener", "rotateBy", DirectionsCriteria.SOURCE_FIRST, "second", "scaleBy", "skipMapJump", "skipRedundantAnimator", "animationObjectValues", "", "type", "Lcom/mapbox/maps/plugin/animation/CameraAnimatorType;", "([Ljava/lang/Object;Lcom/mapbox/maps/plugin/animation/CameraAnimatorType;)Z", "startHighLevelAnimation", "([Lcom/mapbox/maps/plugin/animation/animator/CameraAnimator;Lcom/mapbox/maps/plugin/animation/MapAnimationOptions;)Lcom/mapbox/maps/plugin/animation/Cancelable;", "unregisterAllAnimators", "unregisterAnimators", "cancelAnimators", "([Landroid/animation/ValueAnimator;Z)V", "updateAnimatorValues", "cameraAnimator", "updateCameraValue", "AnimationFinishStatus", "Companion", "plugin-animation_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CameraAnimationsPluginImpl implements CameraAnimationsPlugin, MapCameraPlugin {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.f(new MutablePropertyReference1Impl(CameraAnimationsPluginImpl.class, TtmlNode.CENTER, "getCenter()Lcom/mapbox/geojson/Point;", 0)), Reflection.f(new MutablePropertyReference1Impl(CameraAnimationsPluginImpl.class, "zoom", "getZoom()Ljava/lang/Double;", 0)), Reflection.f(new MutablePropertyReference1Impl(CameraAnimationsPluginImpl.class, "padding", "getPadding()Lcom/mapbox/maps/EdgeInsets;", 0)), Reflection.f(new MutablePropertyReference1Impl(CameraAnimationsPluginImpl.class, "anchor", "getAnchor()Lcom/mapbox/maps/ScreenCoordinate;", 0)), Reflection.f(new MutablePropertyReference1Impl(CameraAnimationsPluginImpl.class, "bearing", "getBearing()Ljava/lang/Double;", 0)), Reflection.f(new MutablePropertyReference1Impl(CameraAnimationsPluginImpl.class, "pitch", "getPitch()Ljava/lang/Double;", 0))};

    @NotNull
    public static final String TAG = "Mbgl-CameraManager";

    /* JADX INFO: renamed from: anchor$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty anchor;

    /* JADX INFO: renamed from: bearing$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty bearing;
    public CameraAnimatorsFactory cameraAnimationsFactory;

    @NotNull
    private CameraOptions.Builder cameraOptionsBuilder;

    /* JADX INFO: renamed from: center$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty center;
    private boolean debugMode;

    @Nullable
    private HighLevelAnimatorSet highLevelAnimatorSet;
    private MapCameraManagerDelegate mapCameraManagerDelegate;
    private MapDelegateProvider mapDelegateProvider;
    private MapProjectionDelegate mapProjectionDelegate;
    private MapTransformDelegate mapTransformDelegate;

    /* JADX INFO: renamed from: padding$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty padding;

    /* JADX INFO: renamed from: pitch$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty pitch;

    /* JADX INFO: renamed from: zoom$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty zoom;

    @NotNull
    private final HashSet<CameraAnimator<?>> animators = new HashSet<>();

    @NotNull
    private final LinkedHashSet<ValueAnimator> runningAnimatorsQueue = new LinkedHashSet<>();

    @NotNull
    private final CopyOnWriteArraySet<CameraAnimatorChangeListener<Point>> centerListeners = new CopyOnWriteArraySet<>();

    @NotNull
    private final CopyOnWriteArraySet<CameraAnimatorChangeListener<Double>> zoomListeners = new CopyOnWriteArraySet<>();

    @NotNull
    private final CopyOnWriteArraySet<CameraAnimatorChangeListener<EdgeInsets>> paddingListeners = new CopyOnWriteArraySet<>();

    @NotNull
    private final CopyOnWriteArraySet<CameraAnimatorNullableChangeListener<ScreenCoordinate>> anchorListeners = new CopyOnWriteArraySet<>();

    @NotNull
    private final CopyOnWriteArraySet<CameraAnimatorChangeListener<Double>> bearingListeners = new CopyOnWriteArraySet<>();

    @NotNull
    private final CopyOnWriteArraySet<CameraAnimatorChangeListener<Double>> pitchListeners = new CopyOnWriteArraySet<>();

    @NotNull
    private final CopyOnWriteArraySet<CameraAnimationsLifecycleListener> lifecycleListeners = new CopyOnWriteArraySet<>();

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/mapbox/maps/plugin/animation/CameraAnimationsPluginImpl$AnimationFinishStatus;", "", "(Ljava/lang/String;I)V", RouteRefreshExtra.REFRESH_STATE_CANCELED, "ENDED", "plugin-animation_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    enum AnimationFinishStatus {
        CANCELED,
        ENDED
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CameraAnimatorType.values().length];
            iArr[CameraAnimatorType.CENTER.ordinal()] = 1;
            iArr[CameraAnimatorType.ZOOM.ordinal()] = 2;
            iArr[CameraAnimatorType.ANCHOR.ordinal()] = 3;
            iArr[CameraAnimatorType.PADDING.ordinal()] = 4;
            iArr[CameraAnimatorType.BEARING.ordinal()] = 5;
            iArr[CameraAnimatorType.PITCH.ordinal()] = 6;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public CameraAnimationsPluginImpl() {
        Delegates delegates = Delegates.f49167a;
        final Object obj = null;
        this.center = new ObservableProperty<Point>(obj) { // from class: com.mapbox.maps.plugin.animation.CameraAnimationsPluginImpl$special$$inlined$observable$1
            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(@NotNull KProperty<?> property, Point oldValue, Point newValue) {
                Intrinsics.j(property, "property");
                Point point = newValue;
                Point point2 = oldValue;
                if (point == null || Intrinsics.e(point2, point)) {
                    return;
                }
                Iterator it = this.centerListeners.iterator();
                while (it.hasNext()) {
                    ((CameraAnimatorChangeListener) it.next()).onChanged(point);
                }
            }
        };
        this.zoom = new ObservableProperty<Double>(obj) { // from class: com.mapbox.maps.plugin.animation.CameraAnimationsPluginImpl$special$$inlined$observable$2
            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(@NotNull KProperty<?> property, Double oldValue, Double newValue) {
                Intrinsics.j(property, "property");
                Double d7 = newValue;
                Double d8 = oldValue;
                if (d7 == null) {
                    return;
                }
                double dDoubleValue = d7.doubleValue();
                if (Intrinsics.b(d8, dDoubleValue)) {
                    return;
                }
                Iterator it = this.zoomListeners.iterator();
                while (it.hasNext()) {
                    ((CameraAnimatorChangeListener) it.next()).onChanged(Double.valueOf(dDoubleValue));
                }
            }
        };
        this.padding = new ObservableProperty<EdgeInsets>(obj) { // from class: com.mapbox.maps.plugin.animation.CameraAnimationsPluginImpl$special$$inlined$observable$3
            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(@NotNull KProperty<?> property, EdgeInsets oldValue, EdgeInsets newValue) {
                Intrinsics.j(property, "property");
                EdgeInsets edgeInsets = newValue;
                EdgeInsets edgeInsets2 = oldValue;
                if (edgeInsets == null || Intrinsics.e(edgeInsets2, edgeInsets)) {
                    return;
                }
                Iterator it = this.paddingListeners.iterator();
                while (it.hasNext()) {
                    ((CameraAnimatorChangeListener) it.next()).onChanged(edgeInsets);
                }
            }
        };
        this.anchor = new ObservableProperty<ScreenCoordinate>(obj) { // from class: com.mapbox.maps.plugin.animation.CameraAnimationsPluginImpl$special$$inlined$observable$4
            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(@NotNull KProperty<?> property, ScreenCoordinate oldValue, ScreenCoordinate newValue) {
                Intrinsics.j(property, "property");
                ScreenCoordinate screenCoordinate = newValue;
                if (Intrinsics.e(oldValue, screenCoordinate)) {
                    return;
                }
                Iterator it = this.anchorListeners.iterator();
                while (it.hasNext()) {
                    ((CameraAnimatorNullableChangeListener) it.next()).onChanged(screenCoordinate);
                }
            }
        };
        this.bearing = new ObservableProperty<Double>(obj) { // from class: com.mapbox.maps.plugin.animation.CameraAnimationsPluginImpl$special$$inlined$observable$5
            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(@NotNull KProperty<?> property, Double oldValue, Double newValue) {
                Intrinsics.j(property, "property");
                Double d7 = newValue;
                Double d8 = oldValue;
                if (d7 == null) {
                    return;
                }
                double dDoubleValue = d7.doubleValue();
                if (Intrinsics.b(d8, dDoubleValue)) {
                    return;
                }
                Iterator it = this.bearingListeners.iterator();
                while (it.hasNext()) {
                    ((CameraAnimatorChangeListener) it.next()).onChanged(Double.valueOf(dDoubleValue));
                }
            }
        };
        this.pitch = new ObservableProperty<Double>(obj) { // from class: com.mapbox.maps.plugin.animation.CameraAnimationsPluginImpl$special$$inlined$observable$6
            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(@NotNull KProperty<?> property, Double oldValue, Double newValue) {
                Intrinsics.j(property, "property");
                Double d7 = newValue;
                Double d8 = oldValue;
                if (d7 == null) {
                    return;
                }
                double dDoubleValue = d7.doubleValue();
                if (Intrinsics.b(d8, dDoubleValue)) {
                    return;
                }
                Iterator it = this.pitchListeners.iterator();
                while (it.hasNext()) {
                    ((CameraAnimatorChangeListener) it.next()).onChanged(Double.valueOf(dDoubleValue));
                }
            }
        };
        this.cameraOptionsBuilder = new CameraOptions.Builder();
    }

    private final void cancelAnimatorSet() {
        final HighLevelAnimatorSet highLevelAnimatorSet = this.highLevelAnimatorSet;
        if (highLevelAnimatorSet == null) {
            return;
        }
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new Function0<Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimationsPluginImpl$cancelAnimatorSet$1$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1862invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1862invoke() {
                highLevelAnimatorSet.getAnimatorSet().cancel();
                highLevelAnimatorSet.getAnimatorSet().removeAllListeners();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void commitChanges() {
        CameraOptions cameraOptionsBuild = this.cameraOptionsBuilder.anchor(getAnchor()).build();
        Intrinsics.i(cameraOptionsBuild, "cameraOptionsBuilder.anchor(anchor).build()");
        performMapJump$plugin_animation_publicRelease(cameraOptionsBuild);
        this.cameraOptionsBuilder = new CameraOptions.Builder();
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getAnimators$plugin_animation_publicRelease$annotations() {
    }

    private final Double getBearing() {
        return (Double) this.bearing.getValue(this, $$delegatedProperties[4]);
    }

    private final Point getCenter() {
        return (Point) this.center.getValue(this, $$delegatedProperties[0]);
    }

    private final EdgeInsets getPadding() {
        return (EdgeInsets) this.padding.getValue(this, $$delegatedProperties[2]);
    }

    private final Double getPitch() {
        return (Double) this.pitch.getValue(this, $$delegatedProperties[5]);
    }

    private final Double getZoom() {
        return (Double) this.zoom.getValue(this, $$delegatedProperties[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAnimationUpdateInternal(CameraAnimator<?> animator, ValueAnimator valueAnimator) {
        this.runningAnimatorsQueue.add(animator);
        updateCameraValue(animator);
        if (animator.getType() == CameraAnimatorType.ANCHOR) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.mapbox.maps.ScreenCoordinate");
            }
            setAnchor((ScreenCoordinate) animatedValue);
        }
        commitChanges();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void registerInternalListener(final CameraAnimator<?> animator) {
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new Function0<Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimationsPluginImpl.registerInternalListener.1

            /* JADX INFO: renamed from: com.mapbox.maps.plugin.animation.CameraAnimationsPluginImpl$registerInternalListener$1$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002¨\u0006\r"}, d2 = {"com/mapbox/maps/plugin/animation/CameraAnimationsPluginImpl$registerInternalListener$1$1", "Landroid/animation/Animator$AnimatorListener;", "finishAnimation", "", "animation", "Landroid/animation/Animator;", "finishStatus", "Lcom/mapbox/maps/plugin/animation/CameraAnimationsPluginImpl$AnimationFinishStatus;", "onAnimationCancel", "onAnimationEnd", "onAnimationRepeat", "onAnimationStart", "onAnimationStartInternal", "plugin-animation_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
            public static final class C01561 implements Animator.AnimatorListener {
                final /* synthetic */ CameraAnimationsPluginImpl this$0;

                /* JADX INFO: renamed from: com.mapbox.maps.plugin.animation.CameraAnimationsPluginImpl$registerInternalListener$1$1$WhenMappings */
                @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[AnimationFinishStatus.values().length];
                        iArr[AnimationFinishStatus.CANCELED.ordinal()] = 1;
                        iArr[AnimationFinishStatus.ENDED.ordinal()] = 2;
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                C01561(CameraAnimationsPluginImpl cameraAnimationsPluginImpl) {
                    this.this$0 = cameraAnimationsPluginImpl;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public final void finishAnimation(Animator animation, AnimationFinishStatus finishStatus) {
                    String str;
                    CameraAnimator cameraAnimator = null;
                    MapTransformDelegate mapTransformDelegate = null;
                    CameraAnimator cameraAnimator2 = animation instanceof CameraAnimator ? (CameraAnimator) animation : null;
                    if (cameraAnimator2 != null) {
                        CameraAnimationsPluginImpl cameraAnimationsPluginImpl = this.this$0;
                        if (cameraAnimationsPluginImpl.getDebugMode()) {
                            int i7 = WhenMappings.$EnumSwitchMapping$0[finishStatus.ordinal()];
                            if (i7 == 1) {
                                str = "was canceled.";
                            } else {
                                if (i7 != 2) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                str = "ended.";
                            }
                            StringBuilder sb = new StringBuilder();
                            sb.append("Animation ");
                            sb.append(cameraAnimator2.getType().name());
                            sb.append('(');
                            sb.append(cameraAnimator2.hashCode());
                            sb.append(')');
                            sb.append(cameraAnimator2.getSkipped() ? " skipped" : "");
                            sb.append(' ');
                            sb.append(str);
                            MapboxLogger.logI(CameraAnimationsPluginImpl.TAG, sb.toString());
                        }
                        if (cameraAnimator2.getIsInternal()) {
                            cameraAnimationsPluginImpl.unregisterAnimators(new ValueAnimator[]{cameraAnimator2}, false);
                            if (cameraAnimationsPluginImpl.getDebugMode()) {
                                MapboxLogger.logI(CameraAnimationsPluginImpl.TAG, "Internal Animator " + cameraAnimator2.getType().name() + '(' + cameraAnimator2.hashCode() + ") was unregistered (" + cameraAnimationsPluginImpl.getAnimators$plugin_animation_publicRelease().size() + ')');
                            }
                        }
                        if (cameraAnimator2.getSkipped()) {
                            return;
                        }
                        cameraAnimationsPluginImpl.runningAnimatorsQueue.remove(animation);
                        if (cameraAnimationsPluginImpl.runningAnimatorsQueue.isEmpty()) {
                            MapTransformDelegate mapTransformDelegate2 = cameraAnimationsPluginImpl.mapTransformDelegate;
                            if (mapTransformDelegate2 == null) {
                                Intrinsics.B("mapTransformDelegate");
                            } else {
                                mapTransformDelegate = mapTransformDelegate2;
                            }
                            mapTransformDelegate.setUserAnimationInProgress(false);
                        }
                        for (CameraAnimationsLifecycleListener cameraAnimationsLifecycleListener : cameraAnimationsPluginImpl.lifecycleListeners) {
                            int i8 = WhenMappings.$EnumSwitchMapping$0[finishStatus.ordinal()];
                            if (i8 == 1) {
                                cameraAnimationsLifecycleListener.onAnimatorCancelling(cameraAnimator2.getType(), cameraAnimator2, cameraAnimator2.getOwner());
                            } else if (i8 == 2) {
                                cameraAnimationsLifecycleListener.onAnimatorEnding(cameraAnimator2.getType(), cameraAnimator2, cameraAnimator2.getOwner());
                            }
                        }
                        if (cameraAnimationsPluginImpl.runningAnimatorsQueue.isEmpty()) {
                            cameraAnimationsPluginImpl.commitChanges();
                        }
                        cameraAnimator = cameraAnimator2;
                    }
                    if (cameraAnimator == null) {
                        throw new MapboxCameraAnimationException("Could not finish animation as it must be an instance of CameraAnimator and not null!");
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                public final void onAnimationStartInternal(Animator animation) {
                    Unit unit = null;
                    MapTransformDelegate mapTransformDelegate = null;
                    CameraAnimator cameraAnimator = animation instanceof CameraAnimator ? (CameraAnimator) animation : null;
                    if (cameraAnimator != null) {
                        CameraAnimationsPluginImpl cameraAnimationsPluginImpl = this.this$0;
                        if (cameraAnimator.getCanceled()) {
                            return;
                        }
                        if (!cameraAnimationsPluginImpl.updateAnimatorValues(cameraAnimator)) {
                            cameraAnimator.setSkipped$plugin_animation_publicRelease(true);
                            return;
                        }
                        Iterator it = cameraAnimationsPluginImpl.lifecycleListeners.iterator();
                        while (it.hasNext()) {
                            ((CameraAnimationsLifecycleListener) it.next()).onAnimatorStarting(cameraAnimator.getType(), cameraAnimator, cameraAnimator.getOwner());
                        }
                        MapTransformDelegate mapTransformDelegate2 = cameraAnimationsPluginImpl.mapTransformDelegate;
                        if (mapTransformDelegate2 == null) {
                            Intrinsics.B("mapTransformDelegate");
                        } else {
                            mapTransformDelegate = mapTransformDelegate2;
                        }
                        mapTransformDelegate.setUserAnimationInProgress(true);
                        for (final CameraAnimator existingAnimator : new HashSet(cameraAnimationsPluginImpl.getAnimators$plugin_animation_publicRelease())) {
                            if (existingAnimator.getType() == cameraAnimator.getType() && existingAnimator.isRunning() && !Intrinsics.e(existingAnimator, cameraAnimator)) {
                                for (CameraAnimationsLifecycleListener cameraAnimationsLifecycleListener : cameraAnimationsPluginImpl.lifecycleListeners) {
                                    CameraAnimatorType type = cameraAnimator.getType();
                                    Intrinsics.i(existingAnimator, "existingAnimator");
                                    cameraAnimationsLifecycleListener.onAnimatorInterrupting(type, existingAnimator, existingAnimator.getOwner(), cameraAnimator, cameraAnimator.getOwner());
                                }
                                AnimationThreadController.INSTANCE.postOnAnimatorThread(new Function0<Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimationsPluginImpl$registerInternalListener$1$1$onAnimationStartInternal$1$2$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m1870invoke();
                                        return Unit.f48771a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m1870invoke() {
                                        existingAnimator.cancel();
                                    }
                                });
                            }
                        }
                        if (!AnimationThreadController.INSTANCE.getUsingBackgroundThread() || cameraAnimator.getDuration() != 0) {
                            cameraAnimationsPluginImpl.registerInternalUpdateListener(cameraAnimator);
                        }
                        if (cameraAnimationsPluginImpl.getDebugMode()) {
                            MapboxLogger.logI(CameraAnimationsPluginImpl.TAG, "Animation " + cameraAnimator.getType().name() + '(' + cameraAnimator.hashCode() + ") started.");
                        }
                        unit = Unit.f48771a;
                    }
                    if (unit == null) {
                        throw new MapboxCameraAnimationException("Could not start animation as it must be an instance of CameraAnimator and not null!");
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(@NotNull final Animator animation) {
                    Intrinsics.j(animation, "animation");
                    AnimationThreadController.INSTANCE.postOnMainThread(new Function0<Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimationsPluginImpl$registerInternalListener$1$1$onAnimationCancel$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m1867invoke();
                            return Unit.f48771a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m1867invoke() {
                            this.this$0.finishAnimation(animation, CameraAnimationsPluginImpl.AnimationFinishStatus.CANCELED);
                        }
                    });
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(@NotNull final Animator animation) {
                    Intrinsics.j(animation, "animation");
                    AnimationThreadController.INSTANCE.postOnMainThread(new Function0<Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimationsPluginImpl$registerInternalListener$1$1$onAnimationEnd$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m1868invoke();
                            return Unit.f48771a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m1868invoke() {
                            this.this$0.finishAnimation(animation, CameraAnimationsPluginImpl.AnimationFinishStatus.ENDED);
                        }
                    });
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(@NotNull Animator animation) {
                    Intrinsics.j(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(@NotNull final Animator animation) {
                    Intrinsics.j(animation, "animation");
                    AnimationThreadController animationThreadController = AnimationThreadController.INSTANCE;
                    if (animationThreadController.getUsingBackgroundThread() && animation.getDuration() == 0) {
                        this.this$0.registerInternalUpdateListener((CameraAnimator) animation);
                    }
                    animationThreadController.postOnMainThread(new Function0<Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimationsPluginImpl$registerInternalListener$1$1$onAnimationStart$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m1869invoke();
                            return Unit.f48771a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m1869invoke() {
                            this.this$0.onAnimationStartInternal(animation);
                        }
                    });
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1866invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1866invoke() {
                animator.addInternalListener$plugin_animation_publicRelease(new C01561(this));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void registerInternalUpdateListener(final CameraAnimator<?> animator) {
        animator.addInternalUpdateListener$plugin_animation_publicRelease(new ValueAnimator.AnimatorUpdateListener() { // from class: com.mapbox.maps.plugin.animation.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                CameraAnimationsPluginImpl.m1860registerInternalUpdateListener$lambda24(this.f45074b, animator, valueAnimator);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: registerInternalUpdateListener$lambda-24, reason: not valid java name */
    public static final void m1860registerInternalUpdateListener$lambda24(final CameraAnimationsPluginImpl this$0, final CameraAnimator animator, final ValueAnimator valueAnimator) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(animator, "$animator");
        AnimationThreadController.INSTANCE.postOnMainThread(new Function0<Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimationsPluginImpl$registerInternalUpdateListener$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1871invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1871invoke() {
                CameraAnimationsPluginImpl cameraAnimationsPluginImpl = this.this$0;
                CameraAnimator<?> cameraAnimator = animator;
                ValueAnimator it = valueAnimator;
                Intrinsics.i(it, "it");
                cameraAnimationsPluginImpl.onAnimationUpdateInternal(cameraAnimator, it);
            }
        });
    }

    private final void setBearing(Double d7) {
        this.bearing.setValue(this, $$delegatedProperties[4], d7);
    }

    private final void setCenter(Point point) {
        this.center.setValue(this, $$delegatedProperties[0], point);
    }

    private final void setPadding(EdgeInsets edgeInsets) {
        this.padding.setValue(this, $$delegatedProperties[2], edgeInsets);
    }

    private final void setPitch(Double d7) {
        this.pitch.setValue(this, $$delegatedProperties[5], d7);
    }

    private final void setZoom(Double d7) {
        this.zoom.setValue(this, $$delegatedProperties[1], d7);
    }

    private final boolean skipMapJump(CameraOptions cameraOptions) {
        if (CameraOptionsUtilsKt.isEmpty(cameraOptions)) {
            return true;
        }
        if (cameraOptions.getAnchor() != null) {
            return false;
        }
        Double pitch = cameraOptions.getPitch();
        if (pitch != null && (pitch.doubleValue() >= 60.0d || !Intrinsics.a(pitch.doubleValue(), getPitch()))) {
            return false;
        }
        if (cameraOptions.getZoom() != null && !Intrinsics.c(cameraOptions.getZoom(), getZoom())) {
            return false;
        }
        if (cameraOptions.getBearing() != null && !Intrinsics.c(cameraOptions.getBearing(), getBearing())) {
            return false;
        }
        if (cameraOptions.getCenter() == null || Intrinsics.e(cameraOptions.getCenter(), getCenter())) {
            return cameraOptions.getPadding() == null || Intrinsics.e(cameraOptions.getPadding(), getPadding());
        }
        return false;
    }

    private final boolean skipRedundantAnimator(Object[] animationObjectValues, CameraAnimatorType type) {
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                for (Object obj : animationObjectValues) {
                    if (!Objects.equals(getCenter(), obj)) {
                    }
                    break;
                }
                return true;
            case 2:
                for (Object obj2 : animationObjectValues) {
                    if (!Objects.equals(getZoom(), obj2)) {
                    }
                    break;
                }
                return true;
            case 3:
                break;
            case 4:
                for (Object obj3 : animationObjectValues) {
                    if (!Objects.equals(getPadding(), obj3)) {
                    }
                    break;
                }
                return true;
            case 5:
                for (Object obj4 : animationObjectValues) {
                    if (!Objects.equals(getBearing(), obj4)) {
                    }
                    break;
                }
                return true;
            case 6:
                for (Object obj5 : animationObjectValues) {
                    if (!Objects.equals(getPitch(), obj5)) {
                    }
                    break;
                }
                return true;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return false;
    }

    private final Cancelable startHighLevelAnimation(CameraAnimator<?>[] animators, MapAnimationOptions animationOptions) {
        final Animator.AnimatorListener animatorListener;
        TimeInterpolator interpolator;
        Long startDelay;
        Long duration;
        int length = animators.length;
        int i7 = 0;
        while (true) {
            String owner = null;
            if (i7 >= length) {
                break;
            }
            CameraAnimator<?> cameraAnimator = animators[i7];
            cameraAnimator.setInternal$plugin_animation_publicRelease(true);
            if (animationOptions != null) {
                owner = animationOptions.getOwner();
            }
            cameraAnimator.setOwner$plugin_animation_publicRelease(owner);
            i7++;
        }
        cancelAnimatorSet();
        registerAnimators((ValueAnimator[]) Arrays.copyOf(animators, animators.length));
        final AnimatorSet animatorSet = new AnimatorSet();
        if (animationOptions != null && (duration = animationOptions.getDuration()) != null) {
            animatorSet.setDuration(duration.longValue());
        }
        if (animationOptions != null && (startDelay = animationOptions.getStartDelay()) != null) {
            animatorSet.setStartDelay(startDelay.longValue());
        }
        if (animationOptions != null && (interpolator = animationOptions.getInterpolator()) != null) {
            animatorSet.setInterpolator(interpolator);
        }
        if (animationOptions != null && (animatorListener = animationOptions.getAnimatorListener()) != null) {
            AnimationThreadController.INSTANCE.postOnAnimatorThread(new Function0<Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimationsPluginImpl$startHighLevelAnimation$animatorSet$1$4$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m1873invoke();
                    return Unit.f48771a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1873invoke() {
                    AnimatorSet animatorSet2 = animatorSet;
                    final CameraAnimationsPluginImpl cameraAnimationsPluginImpl = this;
                    animatorSet2.addListener(new AnimatorListenerAdapter() { // from class: com.mapbox.maps.plugin.animation.CameraAnimationsPluginImpl$startHighLevelAnimation$animatorSet$1$4$1.1
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(@NotNull Animator animation) {
                            Intrinsics.j(animation, "animation");
                            AnimationThreadController animationThreadController = AnimationThreadController.INSTANCE;
                            final CameraAnimationsPluginImpl cameraAnimationsPluginImpl2 = cameraAnimationsPluginImpl;
                            animationThreadController.postOnMainThread(new Function0<Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimationsPluginImpl$startHighLevelAnimation$animatorSet$1$4$1$1$onAnimationEnd$1
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m1874invoke();
                                    return Unit.f48771a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m1874invoke() {
                                    cameraAnimationsPluginImpl2.commitChanges();
                                }
                            });
                            HighLevelAnimatorSet highLevelAnimatorSet = cameraAnimationsPluginImpl.highLevelAnimatorSet;
                            if ((highLevelAnimatorSet == null ? null : highLevelAnimatorSet.getAnimatorSet()) == animation) {
                                cameraAnimationsPluginImpl.highLevelAnimatorSet = null;
                            }
                        }
                    });
                    animatorSet.addListener(animatorListener);
                }
            });
        }
        animatorSet.playTogether((Animator[]) Arrays.copyOf(animators, animators.length));
        final HighLevelAnimatorSet highLevelAnimatorSet = new HighLevelAnimatorSet(animationOptions != null ? animationOptions.getOwner() : null, animatorSet);
        this.highLevelAnimatorSet = highLevelAnimatorSet;
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new Function0<Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimationsPluginImpl$startHighLevelAnimation$2$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1872invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1872invoke() {
                highLevelAnimatorSet.getAnimatorSet().start();
            }
        });
        return highLevelAnimatorSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:70:0x0172  */
    /* JADX WARN: Code duplicated, block: B:72:0x017d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x017f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0181  */
    public final boolean updateAnimatorValues(CameraAnimator<?> cameraAnimator) {
        int length;
        Object[] objArr;
        int i7;
        Object[] objArrW;
        Object obj;
        double dDoubleValue;
        double dDoubleValue2;
        double dDoubleValue3;
        if (cameraAnimator.getTargets().length == 0) {
            MapboxLogger.logE(TAG, "Skipped animation " + cameraAnimator.getType().name() + " with no targets!");
            return false;
        }
        Object startValue = cameraAnimator.getStartValue();
        if (startValue == null) {
            MapCameraManagerDelegate mapCameraManagerDelegate = null;
            switch (WhenMappings.$EnumSwitchMapping$0[cameraAnimator.getType().ordinal()]) {
                case 1:
                    startValue = getCenter();
                    if (startValue == null) {
                        MapCameraManagerDelegate mapCameraManagerDelegate2 = this.mapCameraManagerDelegate;
                        if (mapCameraManagerDelegate2 == null) {
                            Intrinsics.B("mapCameraManagerDelegate");
                        } else {
                            mapCameraManagerDelegate = mapCameraManagerDelegate2;
                        }
                        startValue = mapCameraManagerDelegate.getCameraState().getCenter();
                        Intrinsics.i(startValue, "mapCameraManagerDelegate.cameraState.center");
                    }
                    break;
                case 2:
                    Double zoom = getZoom();
                    if (zoom == null) {
                        MapCameraManagerDelegate mapCameraManagerDelegate3 = this.mapCameraManagerDelegate;
                        if (mapCameraManagerDelegate3 == null) {
                            Intrinsics.B("mapCameraManagerDelegate");
                        } else {
                            mapCameraManagerDelegate = mapCameraManagerDelegate3;
                        }
                        dDoubleValue = mapCameraManagerDelegate.getCameraState().getZoom();
                    } else {
                        dDoubleValue = zoom.doubleValue();
                    }
                    startValue = Double.valueOf(dDoubleValue);
                    break;
                case 3:
                    startValue = getAnchor();
                    if (startValue == null) {
                        startValue = new ScreenCoordinate(0.0d, 0.0d);
                    }
                    break;
                case 4:
                    startValue = getPadding();
                    if (startValue == null) {
                        MapCameraManagerDelegate mapCameraManagerDelegate4 = this.mapCameraManagerDelegate;
                        if (mapCameraManagerDelegate4 == null) {
                            Intrinsics.B("mapCameraManagerDelegate");
                        } else {
                            mapCameraManagerDelegate = mapCameraManagerDelegate4;
                        }
                        startValue = mapCameraManagerDelegate.getCameraState().getPadding();
                        Intrinsics.i(startValue, "mapCameraManagerDelegate.cameraState.padding");
                    }
                    break;
                case 5:
                    Double bearing = getBearing();
                    if (bearing == null) {
                        MapCameraManagerDelegate mapCameraManagerDelegate5 = this.mapCameraManagerDelegate;
                        if (mapCameraManagerDelegate5 == null) {
                            Intrinsics.B("mapCameraManagerDelegate");
                        } else {
                            mapCameraManagerDelegate = mapCameraManagerDelegate5;
                        }
                        dDoubleValue2 = mapCameraManagerDelegate.getCameraState().getBearing();
                    } else {
                        dDoubleValue2 = bearing.doubleValue();
                    }
                    startValue = Double.valueOf(dDoubleValue2);
                    break;
                case 6:
                    Double pitch = getPitch();
                    if (pitch == null) {
                        MapCameraManagerDelegate mapCameraManagerDelegate6 = this.mapCameraManagerDelegate;
                        if (mapCameraManagerDelegate6 == null) {
                            Intrinsics.B("mapCameraManagerDelegate");
                        } else {
                            mapCameraManagerDelegate = mapCameraManagerDelegate6;
                        }
                        dDoubleValue3 = mapCameraManagerDelegate.getCameraState().getPitch();
                    } else {
                        dDoubleValue3 = pitch.doubleValue();
                    }
                    startValue = Double.valueOf(dDoubleValue3);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            if (getDebugMode()) {
                MapboxLogger.logI(TAG, "Animation " + cameraAnimator.getType().name() + '(' + cameraAnimator.hashCode() + "): automatically setting start value " + startValue + '.');
            }
        }
        if (cameraAnimator instanceof CameraBearingAnimator) {
            CameraBearingAnimator cameraBearingAnimator = (CameraBearingAnimator) cameraAnimator;
            if (cameraBearingAnimator.getUseShortestPath()) {
                MathUtils mathUtils = MathUtils.INSTANCE;
                int length2 = cameraBearingAnimator.getTargets().length + 1;
                double[] dArr = new double[length2];
                int i8 = 0;
                while (i8 < length2) {
                    dArr[i8] = i8 == 0 ? ((Double) startValue).doubleValue() : cameraBearingAnimator.getTargets()[i8 - 1].doubleValue();
                    i8++;
                }
                objArrW = ArraysKt___ArraysJvmKt.w(mathUtils.prepareOptimalBearingPath(dArr));
            } else {
                length = cameraAnimator.getTargets().length + 1;
                objArr = new Object[length];
                for (i7 = 0; i7 < length; i7++) {
                    if (i7 == 0) {
                        obj = startValue;
                    } else {
                        obj = cameraAnimator.getTargets()[i7 - 1];
                    }
                    objArr[i7] = obj;
                }
                objArrW = objArr;
            }
        } else {
            length = cameraAnimator.getTargets().length + 1;
            objArr = new Object[length];
            while (i7 < length) {
                if (i7 == 0) {
                    obj = startValue;
                } else {
                    obj = cameraAnimator.getTargets()[i7 - 1];
                }
                objArr[i7] = obj;
            }
            objArrW = objArr;
        }
        if (!skipRedundantAnimator(objArrW, cameraAnimator.getType())) {
            cameraAnimator.setObjectValues(Arrays.copyOf(objArrW, objArrW.length));
            return true;
        }
        if (getDebugMode()) {
            MapboxLogger.logI(TAG, "Animation " + cameraAnimator.getType().name() + '(' + cameraAnimator.hashCode() + ") was skipped.");
        }
        return false;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void updateCameraValue(CameraAnimator<?> cameraAnimator) {
        if (cameraAnimator instanceof CameraCenterAnimator) {
            CameraOptions.Builder builder = this.cameraOptionsBuilder;
            Object animatedValue = ((CameraCenterAnimator) cameraAnimator).getAnimatedValue();
            builder.center(animatedValue instanceof Point ? (Point) animatedValue : null);
            return;
        }
        if (cameraAnimator instanceof CameraZoomAnimator) {
            CameraOptions.Builder builder2 = this.cameraOptionsBuilder;
            Object animatedValue2 = ((CameraZoomAnimator) cameraAnimator).getAnimatedValue();
            builder2.zoom(animatedValue2 instanceof Double ? (Double) animatedValue2 : null);
            return;
        }
        if (cameraAnimator instanceof CameraAnchorAnimator) {
            CameraOptions.Builder builder3 = this.cameraOptionsBuilder;
            Object animatedValue3 = ((CameraAnchorAnimator) cameraAnimator).getAnimatedValue();
            builder3.anchor(animatedValue3 instanceof ScreenCoordinate ? (ScreenCoordinate) animatedValue3 : null);
            return;
        }
        if (cameraAnimator instanceof CameraPaddingAnimator) {
            CameraOptions.Builder builder4 = this.cameraOptionsBuilder;
            Object animatedValue4 = ((CameraPaddingAnimator) cameraAnimator).getAnimatedValue();
            builder4.padding(animatedValue4 instanceof EdgeInsets ? (EdgeInsets) animatedValue4 : null);
        } else if (cameraAnimator instanceof CameraBearingAnimator) {
            CameraOptions.Builder builder5 = this.cameraOptionsBuilder;
            Object animatedValue5 = ((CameraBearingAnimator) cameraAnimator).getAnimatedValue();
            builder5.bearing(animatedValue5 instanceof Double ? (Double) animatedValue5 : null);
        } else if (cameraAnimator instanceof CameraPitchAnimator) {
            CameraOptions.Builder builder6 = this.cameraOptionsBuilder;
            Object animatedValue6 = ((CameraPitchAnimator) cameraAnimator).getAnimatedValue();
            builder6.pitch(animatedValue6 instanceof Double ? (Double) animatedValue6 : null);
        }
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    public void addCameraAnchorChangeListener(@NotNull CameraAnimatorNullableChangeListener<ScreenCoordinate> listener) {
        Intrinsics.j(listener, "listener");
        this.anchorListeners.add(listener);
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    public void addCameraAnimationsLifecycleListener(@NotNull CameraAnimationsLifecycleListener listener) {
        Intrinsics.j(listener, "listener");
        this.lifecycleListeners.add(listener);
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    public void addCameraBearingChangeListener(@NotNull CameraAnimatorChangeListener<Double> listener) {
        Intrinsics.j(listener, "listener");
        this.bearingListeners.add(listener);
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    public void addCameraCenterChangeListener(@NotNull CameraAnimatorChangeListener<Point> listener) {
        Intrinsics.j(listener, "listener");
        this.centerListeners.add(listener);
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    public void addCameraPaddingChangeListener(@NotNull CameraAnimatorChangeListener<EdgeInsets> listener) {
        Intrinsics.j(listener, "listener");
        this.paddingListeners.add(listener);
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    public void addCameraPitchChangeListener(@NotNull CameraAnimatorChangeListener<Double> listener) {
        Intrinsics.j(listener, "listener");
        this.pitchListeners.add(listener);
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    public void addCameraZoomChangeListener(@NotNull CameraAnimatorChangeListener<Double> listener) {
        Intrinsics.j(listener, "listener");
        this.zoomListeners.add(listener);
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    public double calculateScaleBy(double amount, double currentZoom) {
        return CameraTransform.INSTANCE.calculateScaleBy(amount, currentZoom);
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    public void cancelAllAnimators(@NotNull List<String> exceptOwnerList) {
        Intrinsics.j(exceptOwnerList, "exceptOwnerList");
        for (final CameraAnimator cameraAnimator : new HashSet(this.animators)) {
            if (!CollectionsKt___CollectionsKt.Y(exceptOwnerList, cameraAnimator.getOwner())) {
                AnimationThreadController.INSTANCE.postOnAnimatorThread(new Function0<Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimationsPluginImpl$cancelAllAnimators$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m1861invoke();
                        return Unit.f48771a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m1861invoke() {
                        cameraAnimator.cancel();
                    }
                });
            }
        }
        List<String> list = exceptOwnerList;
        HighLevelAnimatorSet highLevelAnimatorSet = this.highLevelAnimatorSet;
        if (CollectionsKt___CollectionsKt.Y(list, highLevelAnimatorSet == null ? null : highLevelAnimatorSet.getOwner())) {
            return;
        }
        cancelAnimatorSet();
    }

    @Override // com.mapbox.maps.plugin.MapPlugin
    public void cleanup() {
        Object[] array = this.animators.toArray(new CameraAnimator[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        CameraAnimator[] cameraAnimatorArr = (CameraAnimator[]) array;
        CameraAnimationsPlugin.DefaultImpls.unregisterAnimators$default(this, (ValueAnimator[]) Arrays.copyOf(cameraAnimatorArr, cameraAnimatorArr.length), false, 2, null);
        cancelAnimatorSet();
        this.centerListeners.clear();
        this.zoomListeners.clear();
        this.bearingListeners.clear();
        this.pitchListeners.clear();
        this.anchorListeners.clear();
        this.paddingListeners.clear();
        this.lifecycleListeners.clear();
        this.animators.clear();
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    @NotNull
    public ValueAnimator createAnchorAnimator(@NotNull CameraAnimatorOptions<ScreenCoordinate> options, @Nullable Function1<? super ValueAnimator, Unit> block) {
        Intrinsics.j(options, "options");
        return new CameraAnchorAnimator(options, block);
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    @NotNull
    public ValueAnimator createBearingAnimator(@NotNull CameraAnimatorOptions<Double> options, boolean useShortestPath, @Nullable Function1<? super ValueAnimator, Unit> block) {
        Intrinsics.j(options, "options");
        return new CameraBearingAnimator(options, useShortestPath, block);
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    @NotNull
    public ValueAnimator createCenterAnimator(@NotNull CameraAnimatorOptions<Point> options, @Nullable Function1<? super ValueAnimator, Unit> block) {
        Intrinsics.j(options, "options");
        return new CameraCenterAnimator(options, block);
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    @NotNull
    public ValueAnimator createPaddingAnimator(@NotNull CameraAnimatorOptions<EdgeInsets> options, @Nullable Function1<? super ValueAnimator, Unit> block) {
        Intrinsics.j(options, "options");
        return new CameraPaddingAnimator(options, block);
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    @NotNull
    public ValueAnimator createPitchAnimator(@NotNull CameraAnimatorOptions<Double> options, @Nullable Function1<? super ValueAnimator, Unit> block) {
        Intrinsics.j(options, "options");
        return new CameraPitchAnimator(options, block);
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    @NotNull
    public ValueAnimator createZoomAnimator(@NotNull CameraAnimatorOptions<Double> options, @Nullable Function1<? super ValueAnimator, Unit> block) {
        Intrinsics.j(options, "options");
        return new CameraZoomAnimator(options, block);
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    @NotNull
    public Cancelable easeTo(@NotNull CameraOptions cameraOptions, @Nullable MapAnimationOptions animationOptions) {
        Intrinsics.j(cameraOptions, "cameraOptions");
        return startHighLevelAnimation(CameraAnimatorsFactory.getEaseTo$default(getCameraAnimationsFactory(), cameraOptions, null, 2, null), animationOptions);
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    @NotNull
    public Cancelable flyTo(@NotNull CameraOptions cameraOptions, @Nullable MapAnimationOptions animationOptions) {
        Intrinsics.j(cameraOptions, "cameraOptions");
        return startHighLevelAnimation(CameraAnimatorsFactory.getFlyTo$default(getCameraAnimationsFactory(), cameraOptions, null, 2, null), animationOptions);
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    @Nullable
    public ScreenCoordinate getAnchor() {
        return (ScreenCoordinate) this.anchor.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final HashSet<CameraAnimator<?>> getAnimators$plugin_animation_publicRelease() {
        return this.animators;
    }

    @NotNull
    public final CameraAnimatorsFactory getCameraAnimationsFactory() {
        CameraAnimatorsFactory cameraAnimatorsFactory = this.cameraAnimationsFactory;
        if (cameraAnimatorsFactory != null) {
            return cameraAnimatorsFactory;
        }
        Intrinsics.B("cameraAnimationsFactory");
        return null;
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    public boolean getDebugMode() {
        return this.debugMode;
    }

    @Override // com.mapbox.maps.plugin.MapPlugin
    public void initialize() {
        CameraAnimationsPlugin.DefaultImpls.initialize(this);
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    @NotNull
    public Cancelable moveBy(@NotNull ScreenCoordinate screenCoordinate, @Nullable MapAnimationOptions animationOptions) {
        Intrinsics.j(screenCoordinate, "screenCoordinate");
        return startHighLevelAnimation(CameraAnimatorsFactory.getMoveBy$default(getCameraAnimationsFactory(), screenCoordinate, null, 2, null), animationOptions);
    }

    @Override // com.mapbox.maps.plugin.MapCameraPlugin
    public void onCameraMove(double lat, double lon, double zoom, double pitch, double bearing, @NotNull Double[] padding) {
        Intrinsics.j(padding, "padding");
        setBearing(Double.valueOf(bearing));
        setCenter(Point.fromLngLat(lon, lat));
        setPadding(new EdgeInsets(padding[1].doubleValue(), padding[0].doubleValue(), padding[3].doubleValue(), padding[2].doubleValue()));
        setPitch(Double.valueOf(pitch));
        setZoom(Double.valueOf(zoom));
    }

    @Override // com.mapbox.maps.plugin.MapPlugin
    public void onDelegateProvider(@NotNull MapDelegateProvider delegateProvider) {
        Intrinsics.j(delegateProvider, "delegateProvider");
        this.mapDelegateProvider = delegateProvider;
        MapDelegateProvider mapDelegateProvider = null;
        if (delegateProvider == null) {
            Intrinsics.B("mapDelegateProvider");
            delegateProvider = null;
        }
        this.mapCameraManagerDelegate = delegateProvider.getMapCameraManagerDelegate();
        MapDelegateProvider mapDelegateProvider2 = this.mapDelegateProvider;
        if (mapDelegateProvider2 == null) {
            Intrinsics.B("mapDelegateProvider");
            mapDelegateProvider2 = null;
        }
        this.mapTransformDelegate = mapDelegateProvider2.getMapTransformDelegate();
        MapDelegateProvider mapDelegateProvider3 = this.mapDelegateProvider;
        if (mapDelegateProvider3 == null) {
            Intrinsics.B("mapDelegateProvider");
            mapDelegateProvider3 = null;
        }
        this.mapProjectionDelegate = mapDelegateProvider3.getMapProjectionDelegate();
        MapDelegateProvider mapDelegateProvider4 = this.mapDelegateProvider;
        if (mapDelegateProvider4 == null) {
            Intrinsics.B("mapDelegateProvider");
        } else {
            mapDelegateProvider = mapDelegateProvider4;
        }
        setCameraAnimationsFactory(new CameraAnimatorsFactory(mapDelegateProvider));
    }

    @VisibleForTesting(otherwise = 2)
    public final void performMapJump$plugin_animation_publicRelease(@NotNull CameraOptions cameraOptions) {
        Intrinsics.j(cameraOptions, "cameraOptions");
        if (skipMapJump(cameraOptions)) {
            if (getDebugMode()) {
                MapboxLogger.logI(TAG, "Setting " + cameraOptions + " to core was skipped due to optimization.");
                return;
            }
            return;
        }
        try {
            MapCameraManagerDelegate mapCameraManagerDelegate = this.mapCameraManagerDelegate;
            if (mapCameraManagerDelegate == null) {
                Intrinsics.B("mapCameraManagerDelegate");
                mapCameraManagerDelegate = null;
            }
            mapCameraManagerDelegate.setCamera(cameraOptions);
        } catch (Exception e7) {
            MapboxLogger.logE(TAG, "Exception while setting camera options : " + ((Object) e7.getMessage()) + " CameraOptions = " + cameraOptions);
        }
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    @NotNull
    public Cancelable pitchBy(double pitch, @Nullable MapAnimationOptions animationOptions) {
        return startHighLevelAnimation(CameraAnimatorsFactory.getPitchBy$default(getCameraAnimationsFactory(), pitch, null, 2, null), animationOptions);
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    public void playAnimatorsSequentially(@NotNull ValueAnimator... animators) {
        Intrinsics.j(animators, "animators");
        ArrayList arrayList = new ArrayList();
        int length = animators.length;
        int i7 = 0;
        while (i7 < length) {
            ValueAnimator valueAnimator = animators[i7];
            i7++;
            if (valueAnimator instanceof CameraAnimator) {
                CameraAnimator cameraAnimator = (CameraAnimator) valueAnimator;
                cameraAnimator.setInternal$plugin_animation_publicRelease(true);
                if (cameraAnimator.getOwner() == null) {
                    cameraAnimator.setOwner$plugin_animation_publicRelease(MapAnimationOwnerRegistry.INTERNAL);
                }
                arrayList.add(valueAnimator);
            } else {
                MapboxLogger.logE(TAG, "All animators must be CameraAnimator's to be played sequentially!");
            }
        }
        Object[] array = arrayList.toArray(new CameraAnimator[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        CameraAnimator[] cameraAnimatorArr = (CameraAnimator[]) array;
        registerAnimators((ValueAnimator[]) Arrays.copyOf(cameraAnimatorArr, cameraAnimatorArr.length));
        final AnimatorSet animatorSet = new AnimatorSet();
        Object[] array2 = arrayList.toArray(new CameraAnimator[0]);
        if (array2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        CameraAnimator[] cameraAnimatorArr2 = (CameraAnimator[]) array2;
        animatorSet.playSequentially((Animator[]) Arrays.copyOf(cameraAnimatorArr2, cameraAnimatorArr2.length));
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new Function0<Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimationsPluginImpl$playAnimatorsSequentially$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1863invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1863invoke() {
                animatorSet.start();
            }
        });
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    public void playAnimatorsTogether(@NotNull ValueAnimator... animators) {
        Intrinsics.j(animators, "animators");
        ArrayList arrayList = new ArrayList();
        int length = animators.length;
        int i7 = 0;
        while (i7 < length) {
            ValueAnimator valueAnimator = animators[i7];
            i7++;
            if (valueAnimator instanceof CameraAnimator) {
                CameraAnimator cameraAnimator = (CameraAnimator) valueAnimator;
                cameraAnimator.setInternal$plugin_animation_publicRelease(true);
                if (cameraAnimator.getOwner() == null) {
                    cameraAnimator.setOwner$plugin_animation_publicRelease(MapAnimationOwnerRegistry.INTERNAL);
                }
                arrayList.add(valueAnimator);
            } else {
                MapboxLogger.logE(TAG, "All animators must be CameraAnimator's to be played together!");
            }
        }
        Object[] array = arrayList.toArray(new CameraAnimator[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        CameraAnimator[] cameraAnimatorArr = (CameraAnimator[]) array;
        registerAnimators((ValueAnimator[]) Arrays.copyOf(cameraAnimatorArr, cameraAnimatorArr.length));
        final AnimatorSet animatorSet = new AnimatorSet();
        Object[] array2 = arrayList.toArray(new CameraAnimator[0]);
        if (array2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        CameraAnimator[] cameraAnimatorArr2 = (CameraAnimator[]) array2;
        animatorSet.playTogether((Animator[]) Arrays.copyOf(cameraAnimatorArr2, cameraAnimatorArr2.length));
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new Function0<Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimationsPluginImpl$playAnimatorsTogether$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1864invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1864invoke() {
                animatorSet.start();
            }
        });
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    public void registerAnimators(@NotNull final ValueAnimator... cameraAnimators) {
        Intrinsics.j(cameraAnimators, "cameraAnimators");
        AnimationThreadController.INSTANCE.postOnMainThread(new Function0<Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimationsPluginImpl.registerAnimators.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1865invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1865invoke() {
                ValueAnimator[] valueAnimatorArr = cameraAnimators;
                int length = valueAnimatorArr.length;
                int i7 = 0;
                while (i7 < length) {
                    ValueAnimator valueAnimator = valueAnimatorArr[i7];
                    i7++;
                    if (!(valueAnimator instanceof CameraAnimator)) {
                        MapboxLogger.logE(CameraAnimationsPluginImpl.TAG, "All animators must be CameraAnimator's to be registered!");
                        return;
                    }
                    this.registerInternalListener((CameraAnimator) valueAnimator);
                }
                HashSet<CameraAnimator<?>> animators$plugin_animation_publicRelease = this.getAnimators$plugin_animation_publicRelease();
                ValueAnimator[] valueAnimatorArr2 = cameraAnimators;
                ArrayList arrayList = new ArrayList(valueAnimatorArr2.length);
                for (ValueAnimator valueAnimator2 : valueAnimatorArr2) {
                    arrayList.add((CameraAnimator) valueAnimator2);
                }
                animators$plugin_animation_publicRelease.addAll(arrayList);
                if (this.getDebugMode()) {
                    MapboxLogger.logI(CameraAnimationsPluginImpl.TAG, "Registered " + cameraAnimators.length + " animators. Currently, " + this.getAnimators$plugin_animation_publicRelease().size() + " animators registered.");
                }
            }
        });
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    public void removeCameraAnchorChangeListener(@NotNull CameraAnimatorNullableChangeListener<ScreenCoordinate> listener) {
        Intrinsics.j(listener, "listener");
        this.anchorListeners.remove(listener);
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    public void removeCameraAnimationsLifecycleListener(@NotNull CameraAnimationsLifecycleListener listener) {
        Intrinsics.j(listener, "listener");
        this.lifecycleListeners.remove(listener);
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    public void removeCameraBearingChangeListener(@NotNull CameraAnimatorChangeListener<Double> listener) {
        Intrinsics.j(listener, "listener");
        this.bearingListeners.remove(listener);
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    public void removeCameraCenterChangeListener(@NotNull CameraAnimatorChangeListener<Point> listener) {
        Intrinsics.j(listener, "listener");
        this.centerListeners.remove(listener);
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    public void removeCameraPaddingChangeListener(@NotNull CameraAnimatorChangeListener<EdgeInsets> listener) {
        Intrinsics.j(listener, "listener");
        this.paddingListeners.remove(listener);
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    public void removeCameraPitchChangeListener(@NotNull CameraAnimatorChangeListener<Double> listener) {
        Intrinsics.j(listener, "listener");
        this.pitchListeners.remove(listener);
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    public void removeCameraZoomChangeListener(@NotNull CameraAnimatorChangeListener<Double> listener) {
        Intrinsics.j(listener, "listener");
        this.zoomListeners.remove(listener);
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    @NotNull
    public Cancelable rotateBy(@NotNull ScreenCoordinate first, @NotNull ScreenCoordinate second, @Nullable MapAnimationOptions animationOptions) {
        Intrinsics.j(first, "first");
        Intrinsics.j(second, "second");
        return startHighLevelAnimation(CameraAnimatorsFactory.getRotateBy$default(getCameraAnimationsFactory(), first, second, null, 4, null), animationOptions);
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    @NotNull
    public Cancelable scaleBy(double amount, @Nullable ScreenCoordinate screenCoordinate, @Nullable MapAnimationOptions animationOptions) {
        return startHighLevelAnimation(CameraAnimatorsFactory.getScaleBy$default(getCameraAnimationsFactory(), amount, screenCoordinate, null, 4, null), animationOptions);
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    public void setAnchor(@Nullable ScreenCoordinate screenCoordinate) {
        this.anchor.setValue(this, $$delegatedProperties[3], screenCoordinate);
    }

    public final void setCameraAnimationsFactory(@NotNull CameraAnimatorsFactory cameraAnimatorsFactory) {
        Intrinsics.j(cameraAnimatorsFactory, "<set-?>");
        this.cameraAnimationsFactory = cameraAnimatorsFactory;
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    public void setDebugMode(boolean z6) {
        this.debugMode = z6;
    }

    public final void unregisterAllAnimators() {
        Object[] array = this.animators.toArray(new CameraAnimator[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        CameraAnimator[] cameraAnimatorArr = (CameraAnimator[]) array;
        CameraAnimationsPlugin.DefaultImpls.unregisterAnimators$default(this, (ValueAnimator[]) Arrays.copyOf(cameraAnimatorArr, cameraAnimatorArr.length), false, 2, null);
    }

    @Override // com.mapbox.maps.plugin.animation.CameraAnimationsPlugin
    public void unregisterAnimators(@NotNull final ValueAnimator[] cameraAnimators, final boolean cancelAnimators) {
        Intrinsics.j(cameraAnimators, "cameraAnimators");
        AnimationThreadController.INSTANCE.postOnMainThread(new Function0<Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimationsPluginImpl.unregisterAnimators.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1875invoke();
                return Unit.f48771a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1875invoke() {
                ValueAnimator[] valueAnimatorArr = cameraAnimators;
                int length = valueAnimatorArr.length;
                int i7 = 0;
                while (i7 < length) {
                    final ValueAnimator valueAnimator = valueAnimatorArr[i7];
                    i7++;
                    if (!(valueAnimator instanceof CameraAnimator)) {
                        MapboxLogger.logE(CameraAnimationsPluginImpl.TAG, "All animators must be CameraAnimator's to be unregistered!");
                        return;
                    } else {
                        AnimationThreadController animationThreadController = AnimationThreadController.INSTANCE;
                        final boolean z6 = cancelAnimators;
                        animationThreadController.postOnAnimatorThread(new Function0<Unit>() { // from class: com.mapbox.maps.plugin.animation.CameraAnimationsPluginImpl.unregisterAnimators.1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m1876invoke();
                                return Unit.f48771a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m1876invoke() {
                                if (z6) {
                                    valueAnimator.cancel();
                                }
                                ((CameraAnimator) valueAnimator).removeInternalListener$plugin_animation_publicRelease();
                                ((CameraAnimator) valueAnimator).removeInternalUpdateListener$plugin_animation_publicRelease();
                            }
                        });
                    }
                }
                HashSet<CameraAnimator<?>> animators$plugin_animation_publicRelease = this.getAnimators$plugin_animation_publicRelease();
                ValueAnimator[] valueAnimatorArr2 = cameraAnimators;
                ArrayList arrayList = new ArrayList(valueAnimatorArr2.length);
                for (ValueAnimator valueAnimator2 : valueAnimatorArr2) {
                    arrayList.add((CameraAnimator) valueAnimator2);
                }
                animators$plugin_animation_publicRelease.removeAll(arrayList);
            }
        });
    }
}
