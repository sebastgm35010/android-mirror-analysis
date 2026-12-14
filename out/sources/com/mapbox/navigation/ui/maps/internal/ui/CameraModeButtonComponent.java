package com.mapbox.navigation.ui.maps.internal.ui;

import android.view.View;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.ui.base.lifecycle.UIComponent;
import com.mapbox.navigation.ui.maps.view.MapboxCameraModeButton;
import com.mapbox.navigation.ui.utils.internal.Provider;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.i0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/ui/maps/internal/ui/CameraModeButtonComponent;", "Lcom/mapbox/navigation/ui/base/lifecycle/UIComponent;", "cameraModeButton", "Lcom/mapbox/navigation/ui/maps/view/MapboxCameraModeButton;", "contractProvider", "Lcom/mapbox/navigation/ui/utils/internal/Provider;", "Lcom/mapbox/navigation/ui/maps/internal/ui/CameraModeButtonComponentContract;", "(Lcom/mapbox/navigation/ui/maps/view/MapboxCameraModeButton;Lcom/mapbox/navigation/ui/utils/internal/Provider;)V", "onAttached", "", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "onDetached", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CameraModeButtonComponent extends UIComponent {

    @NotNull
    private final MapboxCameraModeButton cameraModeButton;

    @NotNull
    private final Provider<CameraModeButtonComponentContract> contractProvider;

    public CameraModeButtonComponent(@NotNull MapboxCameraModeButton cameraModeButton, @NotNull Provider<CameraModeButtonComponentContract> contractProvider) {
        Intrinsics.j(cameraModeButton, "cameraModeButton");
        Intrinsics.j(contractProvider, "contractProvider");
        this.cameraModeButton = cameraModeButton;
        this.contractProvider = contractProvider;
    }

    @Override // com.mapbox.navigation.ui.base.lifecycle.UIComponent, com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onAttached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        super.onAttached(mapboxNavigation);
        final CameraModeButtonComponentContract cameraModeButtonComponentContract = this.contractProvider.get();
        i0 buttonState = cameraModeButtonComponentContract.getButtonState();
        kotlinx.coroutines.l.d(getCoroutineScope(), EmptyCoroutineContext.f48964b, null, new CameraModeButtonComponent$onAttached$$inlined$observe$default$1(buttonState, null, this), 2, null);
        this.cameraModeButton.setOnClickListener(new View.OnClickListener() { // from class: com.mapbox.navigation.ui.maps.internal.ui.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                cameraModeButtonComponentContract.onClick(view);
            }
        });
    }

    @Override // com.mapbox.navigation.ui.base.lifecycle.UIComponent, com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onDetached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        super.onDetached(mapboxNavigation);
        this.cameraModeButton.setOnClickListener(null);
    }
}
