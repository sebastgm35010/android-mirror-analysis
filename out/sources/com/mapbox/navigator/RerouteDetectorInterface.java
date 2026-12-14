package com.mapbox.navigator;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public interface RerouteDetectorInterface {
    void forceReroute();

    void forceReroute(@NonNull ForceRerouteCallback forceRerouteCallback);

    boolean isReroute();
}
