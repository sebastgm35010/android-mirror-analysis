package com.mapbox.navigation.core.trip.service;

import android.app.Application;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.CallSuper;
import androidx.core.app.ServiceCompat;
import com.mapbox.navigation.core.internal.dump.MapboxDumpHandler;
import com.mapbox.navigation.core.telemetry.MapboxNavigationTelemetry;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J-\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0015¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\bH\u0016J\"\u0010\u0016\u001a\u00020\u00172\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/mapbox/navigation/core/trip/service/NavigationNotificationService;", "Landroid/app/Service;", "()V", "mapboxDumpHandler", "Lcom/mapbox/navigation/core/internal/dump/MapboxDumpHandler;", "notificationDataObserver", "Lcom/mapbox/navigation/core/trip/service/NotificationDataObserver;", "dump", "", "fd", "Ljava/io/FileDescriptor;", "writer", "Ljava/io/PrintWriter;", "args", "", "", "(Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onDestroy", "onStartCommand", "", "flags", "startId", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NavigationNotificationService extends Service {

    @NotNull
    private final NotificationDataObserver notificationDataObserver = new NotificationDataObserver() { // from class: com.mapbox.navigation.core.trip.service.a
        @Override // com.mapbox.navigation.core.trip.service.NotificationDataObserver
        public final void onNotificationUpdated(MapboxNotificationData mapboxNotificationData) {
            NavigationNotificationService.m2048notificationDataObserver$lambda0(this.f45241a, mapboxNotificationData);
        }
    };

    @NotNull
    private final MapboxDumpHandler mapboxDumpHandler = new MapboxDumpHandler();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: notificationDataObserver$lambda-0, reason: not valid java name */
    public static final void m2048notificationDataObserver$lambda0(NavigationNotificationService this$0, MapboxNotificationData notificationResponse) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(notificationResponse, "notificationResponse");
        notificationResponse.getNotification().flags = 64;
        this$0.startForeground(notificationResponse.getNotificationId(), notificationResponse.getNotification());
    }

    @Override // android.app.Service
    @CallSuper
    protected void dump(@NotNull FileDescriptor fd, @NotNull PrintWriter writer, @Nullable String[] args) {
        Intrinsics.j(fd, "fd");
        Intrinsics.j(writer, "writer");
        this.mapboxDumpHandler.handle(fd, writer, args);
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(@Nullable Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ServiceCompat.stopForeground(this, 1);
        MapboxTripService.INSTANCE.unregisterOneTimeNotificationDataObserver$libnavigation_core_release(this.notificationDataObserver);
    }

    @Override // android.app.Service
    public int onStartCommand(@Nullable Intent intent, int flags, int startId) {
        MapboxNavigationTelemetry mapboxNavigationTelemetry = MapboxNavigationTelemetry.INSTANCE;
        Application application = getApplication();
        Intrinsics.i(application, "application");
        mapboxNavigationTelemetry.setApplicationInstance(application);
        MapboxTripService.INSTANCE.registerOneTimeNotificationDataObserver$libnavigation_core_release(this.notificationDataObserver);
        return 1;
    }
}
