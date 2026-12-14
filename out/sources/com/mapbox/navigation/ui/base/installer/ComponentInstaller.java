package com.mapbox.navigation.ui.base.installer;

import androidx.exifinterface.media.ExifInterface;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.ui.base.lifecycle.UIComponent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0004H\u0016J!\u0010\u0005\u001a\u00020\u00032\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0006\"\u00020\u0004H&¢\u0006\u0002\u0010\u0007J)\u0010\b\u001a\u0004\u0018\u0001H\t\"\u0004\b\u0000\u0010\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\f0\u000bH&¢\u0006\u0002\u0010\r\u0082\u0001\u0001\u000e¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/ui/base/installer/ComponentInstaller;", "", "component", "Lcom/mapbox/navigation/ui/base/installer/Installation;", "Lcom/mapbox/navigation/ui/base/lifecycle/UIComponent;", "components", "", "([Lcom/mapbox/navigation/ui/base/lifecycle/UIComponent;)Lcom/mapbox/navigation/ui/base/installer/Installation;", "findComponent", ExifInterface.GPS_DIRECTION_TRUE, "predicate", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lcom/mapbox/navigation/ui/base/installer/NavigationComponents;", "libnavui-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public interface ComponentInstaller {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class DefaultImpls {
        @NotNull
        public static Installation component(@NotNull ComponentInstaller componentInstaller, @NotNull UIComponent component) {
            Intrinsics.j(componentInstaller, "this");
            Intrinsics.j(component, "component");
            return componentInstaller.components(component);
        }
    }

    @NotNull
    Installation component(@NotNull UIComponent component);

    @NotNull
    Installation components(@NotNull UIComponent... components);

    @Nullable
    <T> T findComponent(@NotNull Function1<Object, Boolean> predicate);
}
