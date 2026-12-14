package com.mapbox.navigation.trip.notification.internal;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/trip/notification/internal/NotificationBuilderProvider;", "", "()V", "create", "Landroidx/core/app/NotificationCompat$Builder;", "context", "Landroid/content/Context;", "channelId", "", "libtrip-notification_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NotificationBuilderProvider {

    @NotNull
    public static final NotificationBuilderProvider INSTANCE = new NotificationBuilderProvider();

    private NotificationBuilderProvider() {
    }

    @NotNull
    public final NotificationCompat.Builder create(@NotNull Context context, @NotNull String channelId) {
        Intrinsics.j(context, "context");
        Intrinsics.j(channelId, "channelId");
        return new NotificationCompat.Builder(context, channelId);
    }
}
