package com.mapbox.common;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public interface LogWriterBackend {
    void writeLog(@NonNull LoggingLevel loggingLevel, @NonNull String str);
}
