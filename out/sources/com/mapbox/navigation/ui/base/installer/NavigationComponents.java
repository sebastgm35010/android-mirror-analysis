package com.mapbox.navigation.ui.base.installer;

import androidx.annotation.UiThread;
import androidx.exifinterface.media.ExifInterface;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.internal.extensions.MapboxNavigationObserverChain;
import com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver;
import com.mapbox.navigation.ui.base.installer.NavigationComponents;
import com.mapbox.navigation.ui.base.lifecycle.UIComponent;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J!\u0010\u0006\u001a\u00020\u00072\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b\"\u00020\tH\u0016¢\u0006\u0002\u0010\nJ)\u0010\u000b\u001a\u0004\u0018\u0001H\f\"\u0004\b\u0000\u0010\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0016¢\u0006\u0002\u0010\u0011J\u0011\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0097\u0001J\u0011\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0097\u0001R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/mapbox/navigation/ui/base/installer/NavigationComponents;", "Lcom/mapbox/navigation/ui/base/installer/ComponentInstaller;", "Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;", "componentsChain", "Lcom/mapbox/navigation/core/internal/extensions/MapboxNavigationObserverChain;", "(Lcom/mapbox/navigation/core/internal/extensions/MapboxNavigationObserverChain;)V", "components", "Lcom/mapbox/navigation/ui/base/installer/Installation;", "", "Lcom/mapbox/navigation/ui/base/lifecycle/UIComponent;", "([Lcom/mapbox/navigation/ui/base/lifecycle/UIComponent;)Lcom/mapbox/navigation/ui/base/installer/Installation;", "findComponent", ExifInterface.GPS_DIRECTION_TRUE, "predicate", "Lkotlin/Function1;", "", "", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "onAttached", "", "mapboxNavigation", "Lcom/mapbox/navigation/core/MapboxNavigation;", "onDetached", "libnavui-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class NavigationComponents implements ComponentInstaller, MapboxNavigationObserver {

    @NotNull
    private final MapboxNavigationObserverChain componentsChain;

    /* JADX WARN: Multi-variable type inference failed */
    public NavigationComponents() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: components$lambda-0, reason: not valid java name */
    public static final void m2077components$lambda0(NavigationComponents this$0, UIComponent[] components) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(components, "$components");
        this$0.componentsChain.removeAndDetach((MapboxNavigationObserver[]) Arrays.copyOf(components, components.length));
    }

    @Override // com.mapbox.navigation.ui.base.installer.ComponentInstaller
    @NotNull
    public Installation component(@NotNull UIComponent uIComponent) {
        return ComponentInstaller.DefaultImpls.component(this, uIComponent);
    }

    @Override // com.mapbox.navigation.ui.base.installer.ComponentInstaller
    @NotNull
    public Installation components(@NotNull final UIComponent... components) {
        Intrinsics.j(components, "components");
        this.componentsChain.addAll((MapboxNavigationObserver[]) Arrays.copyOf(components, components.length));
        return new Installation() { // from class: u.a
            @Override // com.mapbox.navigation.ui.base.installer.Installation
            public final void uninstall() {
                NavigationComponents.m2077components$lambda0(this.f60308a, components);
            }
        };
    }

    @Override // com.mapbox.navigation.ui.base.installer.ComponentInstaller
    @Nullable
    public <T> T findComponent(@NotNull Function1<Object, Boolean> predicate) {
        Intrinsics.j(predicate, "predicate");
        for (T t6 : this.componentsChain.toList()) {
            if (((Boolean) predicate.invoke(t6)).booleanValue()) {
                return t6;
            }
        }
        return null;
    }

    @Override // com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    @UiThread
    public void onAttached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        this.componentsChain.onAttached(mapboxNavigation);
    }

    @Override // com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    @UiThread
    public void onDetached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        this.componentsChain.onDetached(mapboxNavigation);
    }

    public NavigationComponents(@NotNull MapboxNavigationObserverChain componentsChain) {
        Intrinsics.j(componentsChain, "componentsChain");
        this.componentsChain = componentsChain;
    }

    public /* synthetic */ NavigationComponents(MapboxNavigationObserverChain mapboxNavigationObserverChain, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? new MapboxNavigationObserverChain() : mapboxNavigationObserverChain);
    }
}
