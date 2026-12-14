package com.mapbox.common.location;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.Value;

/* JADX INFO: loaded from: classes5.dex */
public interface LiveTrackingClient {
    void flush();

    @Nullable
    Value getActiveSettings();

    @NonNull
    String getName();

    @NonNull
    LiveTrackingState getState();

    void registerObserver(@NonNull LiveTrackingClientObserver liveTrackingClientObserver);

    void start(@Nullable Value value, @NonNull LocationClientStartStopCallback locationClientStartStopCallback);

    void stop(@NonNull LocationClientStartStopCallback locationClientStartStopCallback);

    void unregisterObserver(@NonNull LiveTrackingClientObserver liveTrackingClientObserver);
}
