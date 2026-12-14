package com.mapbox.navigator;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public interface EventsMetadataInterface {
    @NonNull
    EventsMetadata provideEventsMetadata();

    void screenshot(@NonNull ScreenshotCallback screenshotCallback);
}
