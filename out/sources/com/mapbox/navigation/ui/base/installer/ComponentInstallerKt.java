package com.mapbox.navigation.ui.base.installer;

import androidx.annotation.UiThread;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwner;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.internal.extensions.MapboxLifecycleExtensionsKt;
import com.mapbox.navigation.core.lifecycle.MapboxNavigationApp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0006\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002H\u0087\b¢\u0006\u0002\u0010\u0003\u001a-\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\n¢\u0006\u0002\b\u000bH\u0007\u001a-\u0010\u0004\u001a\u00020\u0005*\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\n¢\u0006\u0002\b\u000bH\u0007¨\u0006\r"}, d2 = {"findComponent", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/mapbox/navigation/ui/base/installer/ComponentInstaller;", "(Lcom/mapbox/navigation/ui/base/installer/ComponentInstaller;)Ljava/lang/Object;", "installComponents", "", "Lcom/mapbox/navigation/core/MapboxNavigation;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "config", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationApp;", "libnavui-base_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ComponentInstallerKt {
    @ExperimentalPreviewMapboxNavigationAPI
    public static final /* synthetic */ <T> T findComponent(ComponentInstaller componentInstaller) {
        Intrinsics.j(componentInstaller, "<this>");
        Intrinsics.o();
        T t6 = (T) componentInstaller.findComponent(new Function1<Object, Boolean>() { // from class: com.mapbox.navigation.ui.base.installer.ComponentInstallerKt.findComponent.1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull Object it) {
                Intrinsics.j(it, "it");
                Intrinsics.p(3, ExifInterface.GPS_DIRECTION_TRUE);
                return Boolean.valueOf(it instanceof Object);
            }
        });
        Intrinsics.p(2, ExifInterface.GPS_DIRECTION_TRUE);
        return t6;
    }

    @UiThread
    @ExperimentalPreviewMapboxNavigationAPI
    public static final void installComponents(@NotNull MapboxNavigationApp mapboxNavigationApp, @NotNull LifecycleOwner lifecycleOwner, @NotNull Function1<? super ComponentInstaller, Unit> config) {
        Intrinsics.j(mapboxNavigationApp, "<this>");
        Intrinsics.j(lifecycleOwner, "lifecycleOwner");
        Intrinsics.j(config, "config");
        NavigationComponents navigationComponents = new NavigationComponents(null, 1, null);
        config.invoke(navigationComponents);
        MapboxLifecycleExtensionsKt.attachCreated(lifecycleOwner, navigationComponents);
    }

    @UiThread
    @ExperimentalPreviewMapboxNavigationAPI
    public static final void installComponents(@NotNull MapboxNavigation mapboxNavigation, @NotNull LifecycleOwner lifecycleOwner, @NotNull Function1<? super ComponentInstaller, Unit> config) {
        Intrinsics.j(mapboxNavigation, "<this>");
        Intrinsics.j(lifecycleOwner, "lifecycleOwner");
        Intrinsics.j(config, "config");
        NavigationComponents navigationComponents = new NavigationComponents(null, 1, null);
        config.invoke(navigationComponents);
        MapboxLifecycleExtensionsKt.attachCreated(lifecycleOwner, mapboxNavigation, navigationComponents);
    }
}
