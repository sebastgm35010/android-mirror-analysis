package com.mapbox.navigator;

import androidx.annotation.NonNull;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public interface RouteAlternativesControllerInterface {
    void addObserver(@NonNull RouteAlternativesObserver routeAlternativesObserver);

    void enableOnEmptyAlternativesRequest(boolean z6);

    void enableRequestAfterFork(boolean z6);

    void onEvDataUpdated(@NonNull HashMap<String, String> map);

    void refreshImmediately();

    void refreshImmediately(@NonNull RefreshAlternativesCallback refreshAlternativesCallback);

    void removeAllObservers();

    void removeObserver(@NonNull RouteAlternativesObserver routeAlternativesObserver);

    void setRouteAlternativesOptions(@NonNull RouteAlternativesOptions routeAlternativesOptions);
}
