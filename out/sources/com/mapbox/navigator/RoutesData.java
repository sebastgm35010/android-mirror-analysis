package com.mapbox.navigator;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface RoutesData {
    @NonNull
    List<RouteAlternative> alternativeRoutes();

    @NonNull
    RouteInterface primaryRoute();
}
