package com.mapbox.navigation.ui.voice;

import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.ui.base.installer.ComponentInstaller;
import com.mapbox.navigation.ui.base.installer.Installation;
import com.mapbox.navigation.ui.voice.internal.ui.AudioGuidanceButtonComponent;
import com.mapbox.navigation.ui.voice.view.MapboxAudioGuidanceButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"audioGuidanceButton", "Lcom/mapbox/navigation/ui/base/installer/Installation;", "Lcom/mapbox/navigation/ui/base/installer/ComponentInstaller;", "button", "Lcom/mapbox/navigation/ui/voice/view/MapboxAudioGuidanceButton;", "libnavui-voice_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ComponentInstallerKt {
    @ExperimentalPreviewMapboxNavigationAPI
    @NotNull
    public static final Installation audioGuidanceButton(@NotNull ComponentInstaller componentInstaller, @NotNull MapboxAudioGuidanceButton button) {
        Intrinsics.j(componentInstaller, "<this>");
        Intrinsics.j(button, "button");
        return componentInstaller.component(new AudioGuidanceButtonComponent(button, null, 2, null));
    }
}
