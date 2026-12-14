package com.mapbox.navigation.trip.notification.internal;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.format.DateFormat;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import c1.f;
import c1.i;
import c1.n;
import c1.o;
import c1.v;
import com.blankj.utilcode.util.k;
import com.mapbox.api.directions.v5.models.BannerInstructions;
import com.mapbox.api.directions.v5.models.BannerText;
import com.mapbox.api.directions.v5.models.StepManeuver;
import com.mapbox.navigation.base.formatter.DistanceFormatter;
import com.mapbox.navigation.base.internal.maneuver.ManeuverTurnIcon;
import com.mapbox.navigation.base.internal.maneuver.TurnIconHelper;
import com.mapbox.navigation.base.internal.time.TimeFormatter;
import com.mapbox.navigation.base.internal.trip.notification.NotificationTurnIconResources;
import com.mapbox.navigation.base.internal.trip.notification.TripNotificationInterceptorOwner;
import com.mapbox.navigation.base.options.NavigationOptions;
import com.mapbox.navigation.base.trip.model.TripNotificationState;
import com.mapbox.navigation.base.trip.notification.NotificationAction;
import com.mapbox.navigation.base.trip.notification.TripNotification;
import com.mapbox.navigation.base.trip.notification.TripNotificationInterceptor;
import com.mapbox.navigation.core.routerefresh.RouteRefreshExtra;
import com.mapbox.navigation.trip.notification.MapboxTripNotificationView;
import com.mapbox.navigation.trip.notification.R;
import com.mapbox.navigation.utils.internal.ConstantsKt;
import com.mapbox.navigation.utils.internal.ThreadControllerKt;
import java.util.Arrays;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import l.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 e2\u00020\u0001:\u0004efghB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u00106\u001a\u000207H\u0002J\b\u00108\u001a\u000207H\u0002J\u0012\u00109\u001a\u0004\u0018\u00010.2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0012\u0010:\u001a\u0004\u0018\u00010.2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0012\u0010;\u001a\u0004\u0018\u00010.2\u0006\u0010\t\u001a\u00020\nH\u0002J#\u0010<\u001a\u0004\u0018\u00010\u00112\b\u0010=\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010>\u001a\u00020?H\u0002¢\u0006\u0002\u0010@J\u001a\u0010A\u001a\u0004\u0018\u00010\u00142\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020EH\u0002J\b\u0010F\u001a\u00020$H\u0016J\b\u0010G\u001a\u00020HH\u0002J\b\u0010I\u001a\u00020\"H\u0016J\u0017\u0010J\u001a\u00020E2\b\u0010K\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0002\u0010LJ\u0010\u0010M\u001a\u00020E2\u0006\u0010N\u001a\u00020\u0011H\u0002J\u0010\u0010O\u001a\u00020E2\u0006\u0010P\u001a\u00020QH\u0002J\b\u0010R\u001a\u000207H\u0002J\b\u0010S\u001a\u000207H\u0002J\b\u0010T\u001a\u000207H\u0016J\b\u0010U\u001a\u000207H\u0016J\b\u0010V\u001a\u000207H\u0002J\u0010\u0010W\u001a\u0002072\u0006\u0010X\u001a\u00020EH\u0002J\b\u0010Y\u001a\u000207H\u0002J\u0010\u0010Z\u001a\u0002072\u0006\u0010X\u001a\u00020EH\u0002J\u0017\u0010[\u001a\u0002072\b\u0010K\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0002\u0010\\J\u0012\u0010]\u001a\u0002072\b\u0010^\u001a\u0004\u0018\u00010QH\u0002J\u001c\u0010_\u001a\u0002072\b\u0010^\u001a\u0004\u0018\u00010Q2\b\u0010`\u001a\u0004\u0018\u00010\u0011H\u0002J\u0010\u0010a\u001a\u0002072\u0006\u00101\u001a\u00020bH\u0016J\u0010\u0010c\u001a\u0002072\u0006\u00101\u001a\u00020bH\u0002J\u0017\u0010d\u001a\u0002072\b\u0010=\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0002\u0010\\R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0016\u001a\u0004\u0018\u00010\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R*\u0010\u0019\u001a\u0004\u0018\u00010\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00118\u0006@BX\u0087\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0018R\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010%\u001a\u00060&R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010'\u001a\u00060(R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006i"}, d2 = {"Lcom/mapbox/navigation/trip/notification/internal/MapboxTripNotification;", "Lcom/mapbox/navigation/base/trip/notification/TripNotification;", "navigationOptions", "Lcom/mapbox/navigation/base/options/NavigationOptions;", "interceptorOwner", "Lcom/mapbox/navigation/base/internal/trip/notification/TripNotificationInterceptorOwner;", "distanceFormatter", "Lcom/mapbox/navigation/base/formatter/DistanceFormatter;", "(Lcom/mapbox/navigation/base/options/NavigationOptions;Lcom/mapbox/navigation/base/internal/trip/notification/TripNotificationInterceptorOwner;Lcom/mapbox/navigation/base/formatter/DistanceFormatter;)V", "applicationContext", "Landroid/content/Context;", "currentDistanceText", "", "Ljava/lang/Double;", "currentFormattedDistance", "Landroid/text/SpannableString;", "currentFormattedTime", "", "currentInstructionText", "currentManeuverImage", "Landroid/graphics/Bitmap;", "<set-?>", "currentManeuverModifier", "getCurrentManeuverModifier", "()Ljava/lang/String;", "currentManeuverType", "getCurrentManeuverType$annotations", "()V", "getCurrentManeuverType", "currentRoundaboutAngle", "", "Ljava/lang/Float;", "etaFormat", "flags", "", StepManeuver.NOTIFICATION, "Landroid/app/Notification;", "notificationDismissedReceiver", "Lcom/mapbox/navigation/trip/notification/internal/MapboxTripNotification$NotificationDismissedReceiver;", "notificationEndReceiver", "Lcom/mapbox/navigation/trip/notification/internal/MapboxTripNotification$NotificationEndReceiver;", "notificationManager", "Landroid/app/NotificationManager;", "notificationView", "Lcom/mapbox/navigation/trip/notification/MapboxTripNotificationView;", "pendingCloseIntent", "Landroid/app/PendingIntent;", "pendingDismissalIntent", "pendingOpenIntent", "state", "Lcom/mapbox/navigation/trip/notification/internal/MapboxTripNotification$State;", "timeFormatType", "turnIconHelper", "Lcom/mapbox/navigation/base/internal/maneuver/TurnIconHelper;", "cleanUp", "", "createNotificationChannel", "createPendingCloseIntent", "createPendingDismissalIntent", "createPendingOpenIntent", "generateArrivalTime", "durationRemaining", "time", "Ljava/util/Calendar;", "(Ljava/lang/Double;Ljava/util/Calendar;)Ljava/lang/String;", "getManeuverBitmap", "drawable", "Landroid/graphics/drawable/Drawable;", "shouldFlipIcon", "", "getNotification", "getNotificationBuilder", "Landroidx/core/app/NotificationCompat$Builder;", "getNotificationId", "isDistanceTextChanged", "distanceRemaining", "(Ljava/lang/Double;)Z", "isInstructionTextChanged", "primaryText", "isManeuverStateChanged", "bannerInstruction", "Lcom/mapbox/api/directions/v5/models/BannerInstructions;", "onEndNavigationBtnClick", "onNotificationDismissed", "onTripSessionStarted", "onTripSessionStopped", "registerReceivers", "setFreeDriveMode", "isFreeDriveMode", "unregisterReceivers", "updateCurrentManeuverToDefault", "updateDistanceText", "(Ljava/lang/Double;)V", "updateInstructionText", "bannerInstructions", "updateManeuverImage", "drivingSide", "updateNotification", "Lcom/mapbox/navigation/base/trip/model/TripNotificationState;", "updateNotificationViews", "updateViewsWithArrival", "Companion", "NotificationDismissedReceiver", "NotificationEndReceiver", "State", "libtrip-notification_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxTripNotification implements TripNotification {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static f notificationActionButtonChannel = i.b(1, null, null, 6, null);

    @NotNull
    private final Context applicationContext;

    @Nullable
    private Double currentDistanceText;

    @Nullable
    private SpannableString currentFormattedDistance;

    @Nullable
    private String currentFormattedTime;

    @Nullable
    private String currentInstructionText;

    @Nullable
    private Bitmap currentManeuverImage;

    @Nullable
    private String currentManeuverModifier;

    @Nullable
    private String currentManeuverType;

    @Nullable
    private Float currentRoundaboutAngle;

    @NotNull
    private final DistanceFormatter distanceFormatter;

    @NotNull
    private final String etaFormat;
    private final int flags;

    @NotNull
    private final TripNotificationInterceptorOwner interceptorOwner;
    private Notification notification;

    @NotNull
    private final NotificationDismissedReceiver notificationDismissedReceiver;

    @NotNull
    private final NotificationEndReceiver notificationEndReceiver;
    private NotificationManager notificationManager;

    @NotNull
    private MapboxTripNotificationView notificationView;

    @Nullable
    private PendingIntent pendingCloseIntent;

    @Nullable
    private PendingIntent pendingDismissalIntent;

    @Nullable
    private PendingIntent pendingOpenIntent;

    @NotNull
    private State state;
    private final int timeFormatType;

    @NotNull
    private final TurnIconHelper turnIconHelper;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/mapbox/navigation/trip/notification/internal/MapboxTripNotification$Companion;", "", "Lc1/f;", "Lcom/mapbox/navigation/base/trip/notification/NotificationAction;", "notificationActionButtonChannel", "Lc1/f;", "getNotificationActionButtonChannel", "()Lc1/f;", "setNotificationActionButtonChannel", "(Lc1/f;)V", "<init>", "()V", "libtrip-notification_release"}, k = 1, mv = {1, 5, 1})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final f getNotificationActionButtonChannel() {
            return MapboxTripNotification.notificationActionButtonChannel;
        }

        public final void setNotificationActionButtonChannel(@NotNull f fVar) {
            Intrinsics.j(fVar, "<set-?>");
            MapboxTripNotification.notificationActionButtonChannel = fVar;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/trip/notification/internal/MapboxTripNotification$NotificationDismissedReceiver;", "Landroid/content/BroadcastReceiver;", "(Lcom/mapbox/navigation/trip/notification/internal/MapboxTripNotification;)V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "libtrip-notification_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private final class NotificationDismissedReceiver extends BroadcastReceiver {
        final /* synthetic */ MapboxTripNotification this$0;

        public NotificationDismissedReceiver(MapboxTripNotification this$0) {
            Intrinsics.j(this$0, "this$0");
            this.this$0 = this$0;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@Nullable Context context, @Nullable Intent intent) throws Exception {
            this.this$0.onNotificationDismissed();
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/trip/notification/internal/MapboxTripNotification$NotificationEndReceiver;", "Landroid/content/BroadcastReceiver;", "(Lcom/mapbox/navigation/trip/notification/internal/MapboxTripNotification;)V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "libtrip-notification_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private final class NotificationEndReceiver extends BroadcastReceiver {
        final /* synthetic */ MapboxTripNotification this$0;

        public NotificationEndReceiver(MapboxTripNotification this$0) {
            Intrinsics.j(this$0, "this$0");
            this.this$0 = this$0;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@Nullable Context context, @Nullable Intent intent) throws Exception {
            this.this$0.onEndNavigationBtnClick();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/mapbox/navigation/trip/notification/internal/MapboxTripNotification$State;", "", "(Ljava/lang/String;I)V", "NOT_STARTED", RouteRefreshExtra.REFRESH_STATE_STARTED, "DISMISSED", "libtrip-notification_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private enum State {
        NOT_STARTED,
        STARTED,
        DISMISSED
    }

    public MapboxTripNotification(@NotNull NavigationOptions navigationOptions, @NotNull TripNotificationInterceptorOwner interceptorOwner, @NotNull DistanceFormatter distanceFormatter) {
        Unit unit;
        Intrinsics.j(navigationOptions, "navigationOptions");
        Intrinsics.j(interceptorOwner, "interceptorOwner");
        Intrinsics.j(distanceFormatter, "distanceFormatter");
        this.interceptorOwner = interceptorOwner;
        this.distanceFormatter = distanceFormatter;
        Context applicationContext = navigationOptions.getApplicationContext();
        this.applicationContext = applicationContext;
        this.timeFormatType = navigationOptions.getTimeFormatType();
        String string = applicationContext.getString(R.string.mapbox_eta_format);
        Intrinsics.i(string, "applicationContext.getSt…string.mapbox_eta_format)");
        this.etaFormat = string;
        this.notificationEndReceiver = new NotificationEndReceiver(this);
        this.notificationDismissedReceiver = new NotificationDismissedReceiver(this);
        this.state = State.NOT_STARTED;
        this.turnIconHelper = new TurnIconHelper(NotificationTurnIconResources.INSTANCE.defaultIconSet());
        this.flags = 201326592;
        Object systemService = applicationContext.getSystemService(StepManeuver.NOTIFICATION);
        if (systemService == null) {
            unit = null;
        } else {
            this.notificationManager = (NotificationManager) systemService;
            unit = Unit.f48771a;
        }
        if (unit == null) {
            throw new IllegalStateException("Unable to create a NotificationManager");
        }
        this.pendingOpenIntent = createPendingOpenIntent(applicationContext);
        this.pendingCloseIntent = createPendingCloseIntent(applicationContext);
        this.pendingDismissalIntent = createPendingDismissalIntent(applicationContext);
        MapboxTripNotificationView mapboxTripNotificationView = new MapboxTripNotificationView(applicationContext);
        this.notificationView = mapboxTripNotificationView;
        mapboxTripNotificationView.buildRemoteViews(this.pendingCloseIntent);
        createNotificationChannel();
    }

    private final void cleanUp() throws Exception {
        if (this.state == State.STARTED) {
            this.currentManeuverType = null;
            this.currentManeuverModifier = null;
            this.currentInstructionText = null;
            this.currentDistanceText = null;
            this.notificationView.resetView();
            unregisterReceivers();
            try {
                v.a.a(notificationActionButtonChannel, null, 1, null);
            } catch (Exception e7) {
                ThreadControllerKt.ifChannelException(e7, new Function0<Unit>() { // from class: com.mapbox.navigation.trip.notification.internal.MapboxTripNotification.cleanUp.1
                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m2076invoke() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m2076invoke();
                        return Unit.f48771a;
                    }
                });
            }
        }
    }

    private final void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= 26) {
            d.a();
            NotificationChannel notificationChannelA = k.a(ConstantsKt.NAVIGATION_NOTIFICATION_CHANNEL, ConstantsKt.NOTIFICATION_CHANNEL, 2);
            NotificationManager notificationManager = this.notificationManager;
            if (notificationManager == null) {
                Intrinsics.B("notificationManager");
                notificationManager = null;
            }
            notificationManager.createNotificationChannel(notificationChannelA);
        }
    }

    private final PendingIntent createPendingCloseIntent(Context applicationContext) {
        Intent intent = new Intent(ConstantsKt.END_NAVIGATION_ACTION);
        intent.setPackage(applicationContext.getPackageName());
        return PendingIntent.getBroadcast(applicationContext, 0, intent, this.flags);
    }

    private final PendingIntent createPendingDismissalIntent(Context applicationContext) {
        Intent intent = new Intent(ConstantsKt.DISMISS_NOTIFICATION_ACTION);
        intent.setPackage(applicationContext.getPackageName());
        return PendingIntent.getBroadcast(applicationContext, 0, intent, this.flags);
    }

    private final PendingIntent createPendingOpenIntent(Context applicationContext) {
        Intent launchIntentForPackage = applicationContext.getPackageManager().getLaunchIntentForPackage(applicationContext.getPackageName());
        if (launchIntentForPackage == null) {
            return null;
        }
        launchIntentForPackage.setPackage(null);
        return PendingIntent.getActivity(applicationContext, 0, launchIntentForPackage, this.flags);
    }

    private final String generateArrivalTime(Double durationRemaining, Calendar time) {
        if (durationRemaining == null) {
            return null;
        }
        String time2 = TimeFormatter.formatTime(time, durationRemaining.doubleValue(), this.timeFormatType, DateFormat.is24HourFormat(this.applicationContext));
        StringCompanionObject stringCompanionObject = StringCompanionObject.f49125a;
        String str = String.format(this.etaFormat, Arrays.copyOf(new Object[]{time2}, 1));
        Intrinsics.i(str, "java.lang.String.format(format, *args)");
        return str;
    }

    static /* synthetic */ String generateArrivalTime$default(MapboxTripNotification mapboxTripNotification, Double d7, Calendar calendar, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            calendar = Calendar.getInstance();
            Intrinsics.i(calendar, "getInstance()");
        }
        return mapboxTripNotification.generateArrivalTime(d7, calendar);
    }

    @StepManeuver.StepManeuverType
    public static /* synthetic */ void getCurrentManeuverType$annotations() {
    }

    private final Bitmap getManeuverBitmap(Drawable drawable, boolean shouldFlipIcon) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.i(bitmapCreateBitmap, "createBitmap(\n          …onfig.ARGB_8888\n        )");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        canvas.restoreToCount(canvas.getSaveCount());
        if (!shouldFlipIcon) {
            return bitmapCreateBitmap;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Matrix matrix = new Matrix();
        matrix.preScale(-1.0f, 1.0f);
        Unit unit = Unit.f48771a;
        return Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, intrinsicWidth, intrinsicHeight, matrix, false);
    }

    private final NotificationCompat.Builder getNotificationBuilder() {
        NotificationCompat.Builder builderIntercept;
        NotificationCompat.Builder ongoing = NotificationBuilderProvider.INSTANCE.create(this.applicationContext, ConstantsKt.NAVIGATION_NOTIFICATION_CHANNEL).setCategory("service").setPriority(2).setSmallIcon(R.drawable.mapbox_ic_navigation).setCustomContentView(this.notificationView.getCollapsedView()).setCustomBigContentView(this.notificationView.getExpandedView()).setOngoing(true);
        Intrinsics.i(ongoing, "NotificationBuilderProvi…        .setOngoing(true)");
        if (Build.VERSION.SDK_INT >= 31) {
            ongoing.setColor(ContextCompat.getColor(this.applicationContext, R.color.mapbox_notification_blue)).setColorized(true);
        }
        PendingIntent pendingIntent = this.pendingOpenIntent;
        if (pendingIntent != null) {
            ongoing.setContentIntent(pendingIntent);
        }
        PendingIntent pendingIntent2 = this.pendingDismissalIntent;
        if (pendingIntent2 != null) {
            ongoing.setDeleteIntent(pendingIntent2);
        }
        TripNotificationInterceptor interceptor = this.interceptorOwner.getInterceptor();
        return (interceptor == null || (builderIntercept = interceptor.intercept(ongoing)) == null) ? ongoing : builderIntercept;
    }

    private final boolean isDistanceTextChanged(Double distanceRemaining) {
        return !Intrinsics.c(this.currentDistanceText, distanceRemaining);
    }

    private final boolean isInstructionTextChanged(String primaryText) {
        String str = this.currentInstructionText;
        return str == null || str.length() == 0 || !Intrinsics.e(this.currentInstructionText, primaryText);
    }

    private final boolean isManeuverStateChanged(BannerInstructions bannerInstruction) {
        String str = this.currentManeuverType;
        String str2 = this.currentManeuverModifier;
        Float f7 = this.currentRoundaboutAngle;
        this.currentManeuverType = bannerInstruction.primary().type();
        this.currentManeuverModifier = bannerInstruction.primary().modifier();
        Double dDegrees = bannerInstruction.primary().degrees();
        this.currentRoundaboutAngle = dDegrees == null ? null : Float.valueOf((float) dDegrees.doubleValue());
        return (TextUtils.equals(this.currentManeuverType, str) && TextUtils.equals(this.currentManeuverModifier, str2) && Intrinsics.d(this.currentRoundaboutAngle, f7)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onEndNavigationBtnClick() throws Exception {
        try {
            notificationActionButtonChannel.m(NotificationAction.END_NAVIGATION);
        } catch (Exception e7) {
            if (!(e7 instanceof n) && !(e7 instanceof o)) {
                throw e7;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onNotificationDismissed() throws Exception {
        cleanUp();
        this.state = State.DISMISSED;
    }

    private final void registerReceivers() {
        if (Build.VERSION.SDK_INT >= 34) {
            this.applicationContext.registerReceiver(this.notificationEndReceiver, new IntentFilter(ConstantsKt.END_NAVIGATION_ACTION), 4);
            this.applicationContext.registerReceiver(this.notificationDismissedReceiver, new IntentFilter(ConstantsKt.DISMISS_NOTIFICATION_ACTION), 4);
        } else {
            this.applicationContext.registerReceiver(this.notificationEndReceiver, new IntentFilter(ConstantsKt.END_NAVIGATION_ACTION));
            this.applicationContext.registerReceiver(this.notificationDismissedReceiver, new IntentFilter(ConstantsKt.DISMISS_NOTIFICATION_ACTION));
        }
    }

    private final void setFreeDriveMode(boolean isFreeDriveMode) {
        this.notificationView.setFreeDriveMode(isFreeDriveMode);
        updateCurrentManeuverToDefault(isFreeDriveMode);
    }

    private final void unregisterReceivers() {
        this.applicationContext.unregisterReceiver(this.notificationEndReceiver);
        this.applicationContext.unregisterReceiver(this.notificationDismissedReceiver);
        NotificationManager notificationManager = this.notificationManager;
        if (notificationManager == null) {
            Intrinsics.B("notificationManager");
            notificationManager = null;
        }
        notificationManager.cancel(ConstantsKt.NOTIFICATION_ID);
    }

    private final void updateCurrentManeuverToDefault(boolean isFreeDriveMode) {
        if (isFreeDriveMode) {
            this.currentManeuverType = null;
            this.currentManeuverModifier = null;
            this.currentRoundaboutAngle = null;
        }
    }

    private final void updateDistanceText(Double distanceRemaining) {
        if (isDistanceTextChanged(distanceRemaining) && distanceRemaining != null) {
            this.currentDistanceText = distanceRemaining;
            this.currentFormattedDistance = this.distanceFormatter.formatDistance(distanceRemaining.doubleValue());
        }
        SpannableString spannableString = this.currentFormattedDistance;
        if (spannableString == null) {
            return;
        }
        this.notificationView.updateDistanceText(spannableString);
    }

    private final void updateInstructionText(BannerInstructions bannerInstructions) {
        BannerText bannerTextPrimary;
        String strText;
        if (bannerInstructions != null && (bannerTextPrimary = bannerInstructions.primary()) != null && (strText = bannerTextPrimary.text()) != null) {
            if (!isInstructionTextChanged(strText)) {
                strText = null;
            }
            if (strText != null) {
                this.currentInstructionText = strText;
            }
        }
        String str = this.currentInstructionText;
        if (str == null) {
            return;
        }
        this.notificationView.updateInstructionText(str);
    }

    private final void updateManeuverImage(BannerInstructions bannerInstructions, String drivingSide) {
        Integer icon;
        Bitmap maneuverBitmap;
        if (bannerInstructions != null && isManeuverStateChanged(bannerInstructions)) {
            TurnIconHelper turnIconHelper = this.turnIconHelper;
            String str = this.currentManeuverType;
            Float f7 = this.currentRoundaboutAngle;
            String str2 = this.currentManeuverModifier;
            if (drivingSide == null) {
                drivingSide = "right";
            }
            ManeuverTurnIcon maneuverTurnIconRetrieveTurnIcon = turnIconHelper.retrieveTurnIcon(str, f7, str2, drivingSide);
            if (maneuverTurnIconRetrieveTurnIcon != null && (icon = maneuverTurnIconRetrieveTurnIcon.getIcon()) != null) {
                Drawable imageDrawable$libtrip_notification_release = this.notificationView.getImageDrawable$libtrip_notification_release(icon.intValue());
                if (imageDrawable$libtrip_notification_release != null && (maneuverBitmap = getManeuverBitmap(imageDrawable$libtrip_notification_release, maneuverTurnIconRetrieveTurnIcon.getShouldFlipIcon())) != null) {
                    this.currentManeuverImage = maneuverBitmap;
                }
            }
        }
        Bitmap bitmap = this.currentManeuverImage;
        if (bitmap == null) {
            return;
        }
        this.notificationView.updateImage(bitmap);
    }

    private final void updateNotificationViews(TripNotificationState state) {
        this.notificationView.setVisibility(8);
        if (state instanceof TripNotificationState.TripNotificationFreeState) {
            setFreeDriveMode(true);
            return;
        }
        if (state instanceof TripNotificationState.TripNotificationData) {
            TripNotificationState.TripNotificationData tripNotificationData = (TripNotificationState.TripNotificationData) state;
            updateDistanceText(tripNotificationData.getDistanceRemaining());
            updateViewsWithArrival(tripNotificationData.getDurationRemaining());
            updateInstructionText(tripNotificationData.getBannerInstructions());
            updateManeuverImage(tripNotificationData.getBannerInstructions(), tripNotificationData.getDrivingSide());
            setFreeDriveMode(false);
        }
    }

    private final void updateViewsWithArrival(Double durationRemaining) {
        String strGenerateArrivalTime$default = generateArrivalTime$default(this, durationRemaining, null, 2, null);
        if (strGenerateArrivalTime$default != null) {
            this.currentFormattedTime = strGenerateArrivalTime$default;
        }
        String str = this.currentFormattedTime;
        if (str == null) {
            return;
        }
        this.notificationView.updateArrivalTime(str);
    }

    @Nullable
    public final String getCurrentManeuverModifier() {
        return this.currentManeuverModifier;
    }

    @Nullable
    public final String getCurrentManeuverType() {
        return this.currentManeuverType;
    }

    @Override // com.mapbox.navigation.base.trip.notification.TripNotification
    @NotNull
    public Notification getNotification() {
        if (this.notification == null) {
            Notification notificationBuild = getNotificationBuilder().build();
            Intrinsics.i(notificationBuild, "getNotificationBuilder().build()");
            this.notification = notificationBuild;
        }
        Notification notification = this.notification;
        if (notification != null) {
            return notification;
        }
        Intrinsics.B(StepManeuver.NOTIFICATION);
        return null;
    }

    @Override // com.mapbox.navigation.base.trip.notification.TripNotification
    public int getNotificationId() {
        return ConstantsKt.NOTIFICATION_ID;
    }

    @Override // com.mapbox.navigation.base.trip.notification.TripNotification
    public void onTripSessionStarted() {
        registerReceivers();
        notificationActionButtonChannel = i.b(1, null, null, 6, null);
        this.notificationView.setVisibility(0);
        this.notificationView.setEndNavigationButtonText(R.string.mapbox_stop_session);
        this.state = State.STARTED;
    }

    @Override // com.mapbox.navigation.base.trip.notification.TripNotification
    public void onTripSessionStopped() throws Exception {
        cleanUp();
        this.state = State.NOT_STARTED;
    }

    @Override // com.mapbox.navigation.base.trip.notification.TripNotification
    public void updateNotification(@NotNull TripNotificationState state) {
        Intrinsics.j(state, "state");
        if (this.state == State.STARTED) {
            this.notificationView.buildRemoteViews(this.pendingCloseIntent);
            updateNotificationViews(state);
            Notification notificationBuild = getNotificationBuilder().build();
            Intrinsics.i(notificationBuild, "getNotificationBuilder().build()");
            this.notification = notificationBuild;
            NotificationManager notificationManager = this.notificationManager;
            Notification notification = null;
            if (notificationManager == null) {
                Intrinsics.B("notificationManager");
                notificationManager = null;
            }
            Notification notification2 = this.notification;
            if (notification2 == null) {
                Intrinsics.B(StepManeuver.NOTIFICATION);
            } else {
                notification = notification2;
            }
            notificationManager.notify(ConstantsKt.NOTIFICATION_ID, notification);
        }
    }
}
