package com.mapbox.navigation.base.trip.notification;

import android.app.Notification;
import com.mapbox.navigation.base.trip.model.TripNotificationState;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0007H&J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\f"}, d2 = {"Lcom/mapbox/navigation/base/trip/notification/TripNotification;", "", "getNotification", "Landroid/app/Notification;", "getNotificationId", "", "onTripSessionStarted", "", "onTripSessionStopped", "updateNotification", "state", "Lcom/mapbox/navigation/base/trip/model/TripNotificationState;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface TripNotification {
    @NotNull
    Notification getNotification();

    int getNotificationId();

    void onTripSessionStarted();

    void onTripSessionStopped();

    void updateNotification(@NotNull TripNotificationState state);
}
