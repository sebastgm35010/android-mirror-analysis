package com.mapbox.navigation.ui.maps.internal.ui;

import android.location.Location;
import android.view.View;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.MapView;
import com.mapbox.maps.plugin.animation.CameraAnimationsPlugin;
import com.mapbox.maps.plugin.animation.CameraAnimationsUtils;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.internal.extensions.MapboxNavigationExtensions;
import com.mapbox.navigation.core.trip.session.LocationMatcherResult;
import com.mapbox.navigation.ui.base.lifecycle.UIComponent;
import com.mapbox.navigation.ui.maps.RecenterButtonConfig;
import com.mapbox.navigation.utils.internal.ConversionUtilsKt;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.i0;
import kotlinx.coroutines.flow.k0;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/mapbox/navigation/ui/maps/internal/ui/MapboxRecenterButtonComponentContract;", "Lcom/mapbox/navigation/ui/base/lifecycle/UIComponent;", "Lcom/mapbox/navigation/ui/maps/internal/ui/RecenterButtonComponentContract;", "Landroid/view/View;", "view", "", "onClick", "(Landroid/view/View;)V", "Lcom/mapbox/navigation/core/MapboxNavigation;", "mapboxNavigation", "onAttached", "(Lcom/mapbox/navigation/core/MapboxNavigation;)V", "Lcom/mapbox/maps/MapView;", "mapView", "Lcom/mapbox/maps/MapView;", "Lcom/mapbox/navigation/ui/maps/RecenterButtonConfig;", "config", "Lcom/mapbox/navigation/ui/maps/RecenterButtonConfig;", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroid/location/Location;", EasyDriveProp.LOC, "Ljava/util/concurrent/atomic/AtomicReference;", "Lkotlinx/coroutines/flow/i0;", "", "isVisible", "Lkotlinx/coroutines/flow/i0;", "()Lkotlinx/coroutines/flow/i0;", "<init>", "(Lcom/mapbox/maps/MapView;Lcom/mapbox/navigation/ui/maps/RecenterButtonConfig;)V", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1})
public final class MapboxRecenterButtonComponentContract extends UIComponent implements RecenterButtonComponentContract {

    @NotNull
    private final RecenterButtonConfig config;

    @NotNull
    private final i0 isVisible;

    @NotNull
    private final AtomicReference<Location> location;

    @NotNull
    private final MapView mapView;

    public MapboxRecenterButtonComponentContract(@NotNull MapView mapView, @NotNull RecenterButtonConfig config) {
        Intrinsics.j(mapView, "mapView");
        Intrinsics.j(config, "config");
        this.mapView = mapView;
        this.config = config;
        this.location = new AtomicReference<>(null);
        this.isVisible = k0.a(Boolean.TRUE);
    }

    @Override // com.mapbox.navigation.ui.maps.internal.ui.RecenterButtonComponentContract
    @NotNull
    /* JADX INFO: renamed from: isVisible, reason: from getter */
    public i0 getIsVisible() {
        return this.isVisible;
    }

    @Override // com.mapbox.navigation.ui.base.lifecycle.UIComponent, com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onAttached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        super.onAttached(mapboxNavigation);
        final kotlinx.coroutines.flow.e eVarFlowLocationMatcherResult = MapboxNavigationExtensions.flowLocationMatcherResult(mapboxNavigation);
        kotlinx.coroutines.flow.e eVar = new kotlinx.coroutines.flow.e() { // from class: com.mapbox.navigation.ui.maps.internal.ui.MapboxRecenterButtonComponentContract$onAttached$$inlined$map$1

            /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.internal.ui.MapboxRecenterButtonComponentContract$onAttached$$inlined$map$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/f;", EasyDriveProp.VALUE, "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1})
            public static final class AnonymousClass2 implements kotlinx.coroutines.flow.f {
                final /* synthetic */ kotlinx.coroutines.flow.f $this_unsafeFlow$inlined;

                /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.internal.ui.MapboxRecenterButtonComponentContract$onAttached$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                @DebugMetadata(c = "com.mapbox.navigation.ui.maps.internal.ui.MapboxRecenterButtonComponentContract$onAttached$$inlined$map$1$2", f = "RecenterButtonComponent.kt", i = {}, l = {137}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(kotlinx.coroutines.flow.f fVar) {
                    this.$this_unsafeFlow$inlined = fVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.f
                @Nullable
                public Object emit(Object obj, @NotNull Continuation continuation) throws Throwable {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i7 = anonymousClass1.label;
                        if ((i7 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i7 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object objC = kotlin.coroutines.intrinsics.a.c();
                    int i8 = anonymousClass1.label;
                    if (i8 == 0) {
                        ResultKt.b(obj2);
                        kotlinx.coroutines.flow.f fVar = this.$this_unsafeFlow$inlined;
                        Location enhancedLocation = ((LocationMatcherResult) obj).getEnhancedLocation();
                        anonymousClass1.label = 1;
                        if (fVar.emit(enhancedLocation, anonymousClass1) == objC) {
                            return objC;
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.b(obj2);
                    }
                    return Unit.f48771a;
                }
            }

            @Override // kotlinx.coroutines.flow.e
            @Nullable
            public Object collect(@NotNull kotlinx.coroutines.flow.f fVar, @NotNull Continuation continuation) {
                Object objCollect = eVarFlowLocationMatcherResult.collect(new AnonymousClass2(fVar), continuation);
                return objCollect == kotlin.coroutines.intrinsics.a.c() ? objCollect : Unit.f48771a;
            }
        };
        kotlinx.coroutines.l.d(getCoroutineScope(), EmptyCoroutineContext.f48964b, null, new MapboxRecenterButtonComponentContract$onAttached$$inlined$observe$default$1(eVar, null, this), 2, null);
    }

    @Override // com.mapbox.navigation.ui.maps.internal.ui.RecenterButtonComponentContract
    public void onClick(@NotNull View view) {
        Intrinsics.j(view, "view");
        Location location = this.location.get();
        if (location == null) {
            return;
        }
        CameraOptions cameraOptions = this.config.getCameraOptions().toBuilder().center(ConversionUtilsKt.toPoint(location)).build();
        CameraAnimationsPlugin camera = CameraAnimationsUtils.getCamera(this.mapView);
        Intrinsics.i(cameraOptions, "cameraOptions");
        camera.easeTo(cameraOptions, this.config.getAnimationOptions());
    }
}
