package com.mapbox.navigation.core.trip.service;

import com.mapbox.navigation.base.trip.model.TripNotificationState;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/mapbox/navigation/core/trip/service/TripService;", "", "hasServiceStarted", "", "startService", "", "stopService", "updateNotification", "tripNotificationState", "Lcom/mapbox/navigation/base/trip/model/TripNotificationState;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface TripService {
    boolean hasServiceStarted();

    void startService();

    void stopService();

    void updateNotification(@NotNull TripNotificationState tripNotificationState);
}
