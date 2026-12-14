package com.mapbox.navigation.ui.maps.internal.ui;

import android.view.View;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.ui.base.lifecycle.UIComponent;
import com.mapbox.navigation.ui.maps.camera.NavigationCamera;
import com.mapbox.navigation.ui.maps.camera.state.NavigationCameraState;
import com.mapbox.navigation.ui.maps.camera.transition.NavigationCameraTransitionOptions;
import com.mapbox.navigation.ui.maps.camera.transition.TransitionEndListener;
import com.mapbox.navigation.ui.maps.internal.extensions.NavigationCameraExFlowable;
import com.mapbox.navigation.ui.utils.internal.Provider;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.i0;
import kotlinx.coroutines.flow.k0;
import kotlinx.coroutines.flow.v;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\u000bR\u001c\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/mapbox/navigation/ui/maps/internal/ui/MapboxCameraModeButtonComponentContract;", "Lcom/mapbox/navigation/ui/base/lifecycle/UIComponent;", "Lcom/mapbox/navigation/ui/maps/internal/ui/CameraModeButtonComponentContract;", "Landroid/view/View;", "view", "", "onClick", "(Landroid/view/View;)V", "Lcom/mapbox/navigation/core/MapboxNavigation;", "mapboxNavigation", "onAttached", "(Lcom/mapbox/navigation/core/MapboxNavigation;)V", "onDetached", "Lcom/mapbox/navigation/ui/utils/internal/Provider;", "Lcom/mapbox/navigation/ui/maps/camera/NavigationCamera;", "navigationCameraProvider", "Lcom/mapbox/navigation/ui/utils/internal/Provider;", "Lkotlinx/coroutines/flow/v;", "Lcom/mapbox/navigation/ui/maps/camera/state/NavigationCameraState;", "_buttonState", "Lkotlinx/coroutines/flow/v;", "Lkotlinx/coroutines/flow/i0;", "buttonState", "Lkotlinx/coroutines/flow/i0;", "getButtonState", "()Lkotlinx/coroutines/flow/i0;", "navigationCamera", "Lcom/mapbox/navigation/ui/maps/camera/NavigationCamera;", "<init>", "(Lcom/mapbox/navigation/ui/utils/internal/Provider;)V", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1})
public final class MapboxCameraModeButtonComponentContract extends UIComponent implements CameraModeButtonComponentContract {

    @NotNull
    private final v _buttonState;

    @NotNull
    private final i0 buttonState;

    @Nullable
    private NavigationCamera navigationCamera;

    @NotNull
    private final Provider<NavigationCamera> navigationCameraProvider;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NavigationCameraState.values().length];
            iArr[NavigationCameraState.OVERVIEW.ordinal()] = 1;
            iArr[NavigationCameraState.FOLLOWING.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MapboxCameraModeButtonComponentContract(@NotNull Provider<NavigationCamera> navigationCameraProvider) {
        Intrinsics.j(navigationCameraProvider, "navigationCameraProvider");
        this.navigationCameraProvider = navigationCameraProvider;
        v vVarA = k0.a(NavigationCameraState.OVERVIEW);
        this._buttonState = vVarA;
        this.buttonState = kotlinx.coroutines.flow.g.a(vVarA);
    }

    @Override // com.mapbox.navigation.ui.maps.internal.ui.CameraModeButtonComponentContract
    @NotNull
    public i0 getButtonState() {
        return this.buttonState;
    }

    @Override // com.mapbox.navigation.ui.base.lifecycle.UIComponent, com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onAttached(@NotNull MapboxNavigation mapboxNavigation) {
        kotlinx.coroutines.flow.e eVarFlowNavigationCameraState;
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        super.onAttached(mapboxNavigation);
        NavigationCamera navigationCamera = this.navigationCameraProvider.get();
        this.navigationCamera = navigationCamera;
        if (navigationCamera == null || (eVarFlowNavigationCameraState = NavigationCameraExFlowable.flowNavigationCameraState(navigationCamera)) == null) {
            return;
        }
        kotlinx.coroutines.l.d(getCoroutineScope(), EmptyCoroutineContext.f48964b, null, new MapboxCameraModeButtonComponentContract$onAttached$$inlined$observe$default$1(eVarFlowNavigationCameraState, null, this), 2, null);
    }

    @Override // com.mapbox.navigation.ui.maps.internal.ui.CameraModeButtonComponentContract
    public void onClick(@NotNull View view) {
        NavigationCamera navigationCamera;
        Intrinsics.j(view, "view");
        int i7 = WhenMappings.$EnumSwitchMapping$0[((NavigationCameraState) getButtonState().getValue()).ordinal()];
        if (i7 != 1) {
            if (i7 == 2 && (navigationCamera = this.navigationCamera) != null) {
                NavigationCamera.requestNavigationCameraToOverview$default(navigationCamera, (NavigationCameraTransitionOptions) null, (NavigationCameraTransitionOptions) null, (TransitionEndListener) null, 7, (Object) null);
                return;
            }
            return;
        }
        NavigationCamera navigationCamera2 = this.navigationCamera;
        if (navigationCamera2 == null) {
            return;
        }
        NavigationCamera.requestNavigationCameraToFollowing$default(navigationCamera2, (NavigationCameraTransitionOptions) null, (NavigationCameraTransitionOptions) null, (TransitionEndListener) null, 7, (Object) null);
    }

    @Override // com.mapbox.navigation.ui.base.lifecycle.UIComponent, com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onDetached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        super.onDetached(mapboxNavigation);
        this.navigationCamera = null;
    }
}
