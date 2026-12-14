package com.mapbox.navigation.trip.notification;

import android.widget.RemoteViews;
import androidx.annotation.LayoutRes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/trip/notification/RemoteViewsProvider;", "", "()V", "createRemoteViews", "Landroid/widget/RemoteViews;", "packageName", "", "layoutId", "", "libtrip-notification_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RemoteViewsProvider {

    @NotNull
    public static final RemoteViewsProvider INSTANCE = new RemoteViewsProvider();

    private RemoteViewsProvider() {
    }

    @NotNull
    public final RemoteViews createRemoteViews(@NotNull String packageName, @LayoutRes int layoutId) {
        Intrinsics.j(packageName, "packageName");
        return new RemoteViews(packageName, layoutId);
    }
}
