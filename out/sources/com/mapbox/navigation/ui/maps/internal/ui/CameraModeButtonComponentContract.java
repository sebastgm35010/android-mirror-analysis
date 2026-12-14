package com.mapbox.navigation.ui.maps.internal.ui;

import android.view.View;
import kotlin.Metadata;
import kotlinx.coroutines.flow.i0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/mapbox/navigation/ui/maps/internal/ui/CameraModeButtonComponentContract;", "", "Landroid/view/View;", "view", "", "onClick", "(Landroid/view/View;)V", "Lkotlinx/coroutines/flow/i0;", "Lcom/mapbox/navigation/ui/maps/camera/state/NavigationCameraState;", "getButtonState", "()Lkotlinx/coroutines/flow/i0;", "buttonState", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1})
public interface CameraModeButtonComponentContract {
    @NotNull
    i0 getButtonState();

    void onClick(@NotNull View view);
}
