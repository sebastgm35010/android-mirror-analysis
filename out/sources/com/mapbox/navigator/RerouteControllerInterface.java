package com.mapbox.navigator;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public interface RerouteControllerInterface {
    void cancel();

    void reroute(@NonNull String str, @NonNull RerouteCallback rerouteCallback);
}
