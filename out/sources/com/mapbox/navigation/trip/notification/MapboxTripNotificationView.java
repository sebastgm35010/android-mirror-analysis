package com.mapbox.navigation.trip.notification;

import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.widget.RemoteViews;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.navigation.utils.internal.ConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ \u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0001\u0010\u0017\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0018J\u0006\u0010\u0019\u001a\u00020\rJ\u000e\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0012J\u000e\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0012\u0010\u001f\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\u0006H\u0002J\u000e\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u0012J\u000e\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020%J\u0010\u0010&\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010(J\u000e\u0010)\u001a\u00020\r2\u0006\u0010*\u001a\u00020+J\u000e\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020%J\"\u0010.\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\u00062\u0006\u0010/\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u0012H\u0002R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\n\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u00060"}, d2 = {"Lcom/mapbox/navigation/trip/notification/MapboxTripNotificationView;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "<set-?>", "Landroid/widget/RemoteViews;", "collapsedView", "getCollapsedView", "()Landroid/widget/RemoteViews;", "expandedView", "getExpandedView", "buildRemoteViews", "", "pendingCloseIntent", "Landroid/app/PendingIntent;", "createRemoteView", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "", "layoutResource", "layoutId", "getImageDrawable", "Landroid/graphics/drawable/Drawable;", "image", "getImageDrawable$libtrip_notification_release", "resetView", "setEndNavigationButtonText", "textResource", "setFreeDriveMode", "isFreeDriveMode", "", "setImageViewResource", "remoteView", "setVisibility", "visibility", "updateArrivalTime", "time", "", "updateDistanceText", "currentDistanceText", "Landroid/text/SpannableString;", "updateImage", "bitmap", "Landroid/graphics/Bitmap;", "updateInstructionText", "primaryText", "updateViewVisibility", "viewId", "libtrip-notification_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxTripNotificationView {

    @Nullable
    private RemoteViews collapsedView;

    @NotNull
    private final Context context;

    @Nullable
    private RemoteViews expandedView;

    public MapboxTripNotificationView(@NotNull Context context) {
        Intrinsics.j(context, "context");
        this.context = context;
    }

    private final RemoteViews createRemoteView(int backgroundColor, int layoutResource, int layoutId) {
        RemoteViewsProvider remoteViewsProvider = RemoteViewsProvider.INSTANCE;
        String packageName = this.context.getPackageName();
        Intrinsics.i(packageName, "context.packageName");
        RemoteViews remoteViewsCreateRemoteViews = remoteViewsProvider.createRemoteViews(packageName, layoutResource);
        remoteViewsCreateRemoteViews.setInt(layoutId, ConstantsKt.SET_BACKGROUND_COLOR, backgroundColor);
        return remoteViewsCreateRemoteViews;
    }

    private final void setImageViewResource(RemoteViews remoteView) {
        if (remoteView == null) {
            return;
        }
        remoteView.setImageViewResource(R.id.maneuverImage, R.drawable.mapbox_ic_navigation);
    }

    private final void updateViewVisibility(RemoteViews remoteView, int viewId, int visibility) {
        if (remoteView == null) {
            return;
        }
        remoteView.setViewVisibility(viewId, visibility);
    }

    public final void buildRemoteViews(@Nullable PendingIntent pendingCloseIntent) {
        int color = ContextCompat.getColor(this.context, R.color.mapbox_notification_blue);
        this.collapsedView = createRemoteView(color, R.layout.mapbox_notification_navigation_collapsed, R.id.navigationCollapsedNotificationLayout);
        RemoteViews remoteViewsCreateRemoteView = createRemoteView(color, R.layout.mapbox_notification_navigation_expanded, R.id.navigationExpandedNotificationLayout);
        remoteViewsCreateRemoteView.setOnClickPendingIntent(R.id.endNavigationBtn, pendingCloseIntent);
        Unit unit = Unit.f48771a;
        this.expandedView = remoteViewsCreateRemoteView;
    }

    @Nullable
    public final RemoteViews getCollapsedView() {
        return this.collapsedView;
    }

    @Nullable
    public final RemoteViews getExpandedView() {
        return this.expandedView;
    }

    @Nullable
    public final Drawable getImageDrawable$libtrip_notification_release(@DrawableRes int image) {
        return ContextCompat.getDrawable(this.context, image);
    }

    public final void resetView() {
        RemoteViews remoteViews = this.collapsedView;
        if (remoteViews != null) {
            remoteViews.setTextViewText(R.id.notificationDistanceText, "");
            remoteViews.setTextViewText(R.id.notificationArrivalText, "");
            remoteViews.setTextViewText(R.id.notificationInstructionText, "");
            remoteViews.setViewVisibility(R.id.etaContent, 8);
            remoteViews.setViewVisibility(R.id.notificationInstructionText, 8);
            remoteViews.setViewVisibility(R.id.freeDriveText, 8);
        }
        RemoteViews remoteViews2 = this.expandedView;
        if (remoteViews2 == null) {
            return;
        }
        remoteViews2.setTextViewText(R.id.notificationDistanceText, "");
        remoteViews2.setTextViewText(R.id.notificationArrivalText, "");
        remoteViews2.setTextViewText(R.id.notificationInstructionText, "");
        remoteViews2.setTextViewText(R.id.endNavigationBtn, "");
        remoteViews2.setViewVisibility(R.id.etaContent, 8);
        remoteViews2.setViewVisibility(R.id.notificationInstructionText, 8);
        remoteViews2.setViewVisibility(R.id.freeDriveText, 8);
    }

    public final void setEndNavigationButtonText(int textResource) {
        RemoteViews remoteViews = this.expandedView;
        if (remoteViews == null) {
            return;
        }
        remoteViews.setTextViewText(R.id.endNavigationBtn, this.context.getString(textResource));
    }

    public final void setFreeDriveMode(boolean isFreeDriveMode) {
        if (isFreeDriveMode) {
            updateViewVisibility(this.collapsedView, R.id.etaContent, 8);
            updateViewVisibility(this.expandedView, R.id.etaContent, 8);
            updateViewVisibility(this.collapsedView, R.id.notificationInstructionText, 8);
            updateViewVisibility(this.expandedView, R.id.notificationInstructionText, 8);
            updateViewVisibility(this.collapsedView, R.id.freeDriveText, 0);
            updateViewVisibility(this.expandedView, R.id.freeDriveText, 0);
            setImageViewResource(this.collapsedView);
            setImageViewResource(this.expandedView);
            setEndNavigationButtonText(R.string.mapbox_stop_session);
            return;
        }
        if (isFreeDriveMode) {
            return;
        }
        updateViewVisibility(this.collapsedView, R.id.etaContent, 0);
        updateViewVisibility(this.expandedView, R.id.etaContent, 0);
        updateViewVisibility(this.collapsedView, R.id.notificationInstructionText, 0);
        updateViewVisibility(this.expandedView, R.id.notificationInstructionText, 0);
        updateViewVisibility(this.collapsedView, R.id.freeDriveText, 8);
        updateViewVisibility(this.expandedView, R.id.freeDriveText, 8);
        setEndNavigationButtonText(R.string.mapbox_end_navigation);
    }

    public final void setVisibility(int visibility) {
        updateViewVisibility(this.collapsedView, R.id.navigationIsStarting, visibility);
        updateViewVisibility(this.expandedView, R.id.navigationIsStarting, visibility);
    }

    public final void updateArrivalTime(@NotNull String time) {
        Intrinsics.j(time, "time");
        RemoteViews remoteViews = this.collapsedView;
        if (remoteViews != null) {
            remoteViews.setTextViewText(R.id.notificationArrivalText, time);
        }
        RemoteViews remoteViews2 = this.expandedView;
        if (remoteViews2 == null) {
            return;
        }
        remoteViews2.setTextViewText(R.id.notificationArrivalText, time);
    }

    public final void updateDistanceText(@Nullable SpannableString currentDistanceText) {
        RemoteViews remoteViews = this.collapsedView;
        if (remoteViews != null) {
            remoteViews.setTextViewText(R.id.notificationDistanceText, String.valueOf(currentDistanceText));
        }
        RemoteViews remoteViews2 = this.expandedView;
        if (remoteViews2 == null) {
            return;
        }
        remoteViews2.setTextViewText(R.id.notificationDistanceText, String.valueOf(currentDistanceText));
    }

    public final void updateImage(@NotNull Bitmap bitmap) {
        Intrinsics.j(bitmap, "bitmap");
        RemoteViews remoteViews = this.collapsedView;
        if (remoteViews != null) {
            remoteViews.setImageViewBitmap(R.id.maneuverImage, bitmap);
        }
        RemoteViews remoteViews2 = this.expandedView;
        if (remoteViews2 == null) {
            return;
        }
        remoteViews2.setImageViewBitmap(R.id.maneuverImage, bitmap);
    }

    public final void updateInstructionText(@NotNull String primaryText) {
        Intrinsics.j(primaryText, "primaryText");
        RemoteViews remoteViews = this.collapsedView;
        if (remoteViews != null) {
            remoteViews.setTextViewText(R.id.notificationInstructionText, primaryText);
        }
        RemoteViews remoteViews2 = this.expandedView;
        if (remoteViews2 == null) {
            return;
        }
        remoteViews2.setTextViewText(R.id.notificationInstructionText, primaryText);
    }
}
