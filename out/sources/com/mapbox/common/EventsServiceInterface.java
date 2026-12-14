package com.mapbox.common;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface EventsServiceInterface {
    void flush(@Nullable FlushOperationResultCallback flushOperationResultCallback);

    void registerObserver(@NonNull EventsServiceObserver eventsServiceObserver);

    void sendEvent(@NonNull Event event, @Nullable EventsServiceResponseCallback eventsServiceResponseCallback);

    void sendTurnstileEvent(@NonNull TurnstileEvent turnstileEvent, @Nullable EventsServiceResponseCallback eventsServiceResponseCallback);

    void unregisterObserver(@NonNull EventsServiceObserver eventsServiceObserver);
}
