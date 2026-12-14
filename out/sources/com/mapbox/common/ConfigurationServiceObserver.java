package com.mapbox.common;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public interface ConfigurationServiceObserver {
    void didEncounterError(@NonNull ConfigurationServiceError configurationServiceError);

    void didStartUpdate();

    void didUpdate(@NonNull ConfigurationOptions configurationOptions);
}
