package com.mapbox.navigation.core.trip.service;

import android.app.Notification;
import com.mapbox.api.directions.v5.models.StepManeuver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/mapbox/navigation/core/trip/service/MapboxNotificationData;", "", "notificationId", "", StepManeuver.NOTIFICATION, "Landroid/app/Notification;", "(ILandroid/app/Notification;)V", "getNotification", "()Landroid/app/Notification;", "getNotificationId", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class MapboxNotificationData {

    @NotNull
    private final Notification notification;
    private final int notificationId;

    public MapboxNotificationData(int i7, @NotNull Notification notification) {
        Intrinsics.j(notification, "notification");
        this.notificationId = i7;
        this.notification = notification;
    }

    public static /* synthetic */ MapboxNotificationData copy$default(MapboxNotificationData mapboxNotificationData, int i7, Notification notification, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i7 = mapboxNotificationData.notificationId;
        }
        if ((i8 & 2) != 0) {
            notification = mapboxNotificationData.notification;
        }
        return mapboxNotificationData.copy(i7, notification);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getNotificationId() {
        return this.notificationId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Notification getNotification() {
        return this.notification;
    }

    @NotNull
    public final MapboxNotificationData copy(int notificationId, @NotNull Notification notification) {
        Intrinsics.j(notification, "notification");
        return new MapboxNotificationData(notificationId, notification);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapboxNotificationData)) {
            return false;
        }
        MapboxNotificationData mapboxNotificationData = (MapboxNotificationData) other;
        return this.notificationId == mapboxNotificationData.notificationId && Intrinsics.e(this.notification, mapboxNotificationData.notification);
    }

    @NotNull
    public final Notification getNotification() {
        return this.notification;
    }

    public final int getNotificationId() {
        return this.notificationId;
    }

    public int hashCode() {
        return (Integer.hashCode(this.notificationId) * 31) + this.notification.hashCode();
    }

    @NotNull
    public String toString() {
        return "MapboxNotificationData(notificationId=" + this.notificationId + ", notification=" + this.notification + ')';
    }
}
