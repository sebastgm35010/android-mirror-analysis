package com.mapbox.maps.viewannotation;

import android.view.View;
import com.mapbox.maps.ScreenCoordinate;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000e"}, d2 = {"Lcom/mapbox/maps/viewannotation/OnViewAnnotationUpdatedListener;", "", "onViewAnnotationPositionUpdated", "", "view", "Landroid/view/View;", "leftTopCoordinate", "Lcom/mapbox/maps/ScreenCoordinate;", "width", "", "height", "onViewAnnotationVisibilityUpdated", "visible", "", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface OnViewAnnotationUpdatedListener {
    void onViewAnnotationPositionUpdated(@NotNull View view, @NotNull ScreenCoordinate leftTopCoordinate, int width, int height);

    void onViewAnnotationVisibilityUpdated(@NotNull View view, boolean visible);
}
