package com.mapbox.maps;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public interface MapClient {
    void scheduleRepaint();

    void scheduleTask(@NonNull Task task);
}
