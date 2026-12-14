package net.easyconn.carman.sdk_communication;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import com.mapbox.api.directions.v5.models.StepManeuver;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.sdk.IPxcConnectServiceInterface;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.NotificationCreator;
import net.easyconn.carman.utils.NotifyType;
import net.easyconn.carman.utils.PendingIntentUtil;
import net.easyconn.carman.utils.SystemNotifyManager;

/* JADX INFO: loaded from: classes8.dex */
public class PXCKeepAliveService extends Service {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f56885b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final IPxcConnectServiceInterface.Stub f56886f0 = new a();

    class a extends IPxcConnectServiceInterface.Stub {
        a() {
        }

        @Override // net.easyconn.carman.sdk.IPxcConnectServiceInterface.Stub, net.easyconn.carman.sdk.IPxcConnectServiceInterface
        public boolean isForeground() {
            return PXCKeepAliveService.this.f56885b.get();
        }

        @Override // net.easyconn.carman.sdk.IPxcConnectServiceInterface.Stub, net.easyconn.carman.sdk.IPxcConnectServiceInterface
        public void onNotificationContent(String str) {
            L.d("PXCKeepAliveService", "onNotificationContent: " + str);
            NotificationCompat.Builder contentIntent = NotificationCreator.createEasyconnNotification(str).setContentIntent(PXCKeepAliveService.d());
            NotificationManager notificationManager = (NotificationManager) net.easyconn.carman.common.base.x.a().getSystemService(StepManeuver.NOTIFICATION);
            Notification notificationBuild = contentIntent.build();
            if (!PXCKeepAliveService.this.f56885b.get()) {
                PXCKeepAliveService.this.e(notificationBuild);
                PXCKeepAliveService.this.f56885b.set(true);
                L.d("PXCKeepAliveService", "onNotificationContent startForeground()");
            }
            if (notificationManager != null) {
                notificationManager.notify(NotificationCreator.NOTIFICATION_ID_EASYCONN, contentIntent.build());
            }
        }

        @Override // net.easyconn.carman.sdk.IPxcConnectServiceInterface.Stub, net.easyconn.carman.sdk.IPxcConnectServiceInterface
        public void onPXCConnect() {
            L.d("PXCKeepAliveService", "onPXCConnect");
            Notification notificationBuild = SystemNotifyManager.getInstance().addNotification(NotifyType.EC_RUNNING).build();
            NotificationManager notificationManager = (NotificationManager) net.easyconn.carman.common.base.x.a().getSystemService(StepManeuver.NOTIFICATION);
            if (!PXCKeepAliveService.this.f56885b.get()) {
                PXCKeepAliveService.this.e(notificationBuild);
                PXCKeepAliveService.this.f56885b.set(true);
                L.d("PXCKeepAliveService", "onPXCConnect startForeground()");
            }
            if (notificationManager != null) {
                notificationManager.notify(NotificationCreator.NOTIFICATION_ID_EASYCONN, notificationBuild);
            }
        }

        @Override // net.easyconn.carman.sdk.IPxcConnectServiceInterface.Stub, net.easyconn.carman.sdk.IPxcConnectServiceInterface
        public void onPXCDisconnect() {
            L.d("PXCKeepAliveService", "onPXCDisconnect");
            NotificationCompat.Builder builderRemoveNotification = SystemNotifyManager.getInstance().removeNotification(NotifyType.EC_RUNNING, NotifyType.TRUE_MIRROR_SERVICE_RUNNING);
            if (builderRemoveNotification == null) {
                PXCKeepAliveService.this.stopForeground(true);
                PXCKeepAliveService.this.f56885b.set(false);
                L.d("PXCKeepAliveService", "onPXCDisconnect removeNotification() stopForeground()");
            } else {
                Notification notificationBuild = builderRemoveNotification.build();
                NotificationManager notificationManager = (NotificationManager) net.easyconn.carman.common.base.x.a().getSystemService(StepManeuver.NOTIFICATION);
                if (notificationManager != null) {
                    notificationManager.notify(NotificationCreator.NOTIFICATION_ID_EASYCONN, notificationBuild);
                }
            }
        }

        @Override // net.easyconn.carman.sdk.IPxcConnectServiceInterface.Stub, net.easyconn.carman.sdk.IPxcConnectServiceInterface
        public void onProjectionConnected() {
            NotificationCompat.Builder builderAddNotification = SystemNotifyManager.getInstance().addNotification(NotifyType.PROJECTION_RUNNING);
            NotificationManager notificationManager = (NotificationManager) net.easyconn.carman.common.base.x.a().getSystemService(StepManeuver.NOTIFICATION);
            L.d("PXCKeepAliveService", "onProjectionConnected()");
            if (builderAddNotification != null) {
                Notification notificationBuild = builderAddNotification.build();
                if (!PXCKeepAliveService.this.f56885b.get()) {
                    PXCKeepAliveService.this.e(notificationBuild);
                    PXCKeepAliveService.this.f56885b.set(true);
                    L.d("PXCKeepAliveService", "onProjectionConnected startForeground()");
                }
                if (notificationManager != null) {
                    notificationManager.notify(NotificationCreator.NOTIFICATION_ID_EASYCONN, notificationBuild);
                }
                L.d("PXCKeepAliveService", "addNotification() startForeground() notificationBuild:" + notificationBuild);
            }
        }

        @Override // net.easyconn.carman.sdk.IPxcConnectServiceInterface.Stub, net.easyconn.carman.sdk.IPxcConnectServiceInterface
        public void onProjectionDisconnected() {
            NotificationCompat.Builder builderRemoveNotification = SystemNotifyManager.getInstance().removeNotification(NotifyType.PROJECTION_RUNNING);
            NotificationManager notificationManager = (NotificationManager) net.easyconn.carman.common.base.x.a().getSystemService(StepManeuver.NOTIFICATION);
            L.d("PXCKeepAliveService", "onProjectionDisconnected()");
            if (builderRemoveNotification == null) {
                PXCKeepAliveService.this.stopForeground(true);
                PXCKeepAliveService.this.f56885b.set(false);
                L.d("PXCKeepAliveService", "onProjectionDisconnected removeNotification() stopForeground()");
                return;
            }
            Notification notificationBuild = builderRemoveNotification.build();
            if (notificationManager != null) {
                notificationManager.notify(NotificationCreator.NOTIFICATION_ID_EASYCONN, notificationBuild);
            }
            L.d("PXCKeepAliveService", "addNotification() startForeground() notificationBuild:" + notificationBuild);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static PendingIntent d() {
        Intent intent = new Intent();
        intent.setComponent(SystemNotifyManager.getComponentName());
        intent.setFlags(270532608);
        return PendingIntentUtil.getActivity(net.easyconn.carman.common.base.x.a(), 0, intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(Notification notification) {
        try {
            startForeground(NotificationCreator.NOTIFICATION_ID_EASYCONN, notification);
            L.d("PXCKeepAliveService", "startForeground");
        } catch (Exception e7) {
            L.e("PXCKeepAliveService", "startForegroundService error: " + e7.getMessage());
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        L.d("PXCKeepAliveService", "onBind");
        return this.f56886f0;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        e(SystemNotifyManager.getInstance().addNotification(NotifyType.EC_RUNNING).build());
        this.f56885b.set(true);
        L.d("PXCKeepAliveService", "onCreate startForeground");
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        L.d("PXCKeepAliveService", "onDestroy");
        NotificationManager notificationManager = (NotificationManager) net.easyconn.carman.common.base.x.a().getSystemService(StepManeuver.NOTIFICATION);
        if (notificationManager != null) {
            notificationManager.cancel(NotificationCreator.NOTIFICATION_ID_EASYCONN);
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i7, int i8) {
        super.onStartCommand(intent, i7, i8);
        NotificationCompat.Builder contentIntent = NotificationCreator.createEasyconnNotification(NotifyType.EC_RUNNING.name()).setContentIntent(d());
        contentIntent.setVisibility(-1);
        e(contentIntent.build());
        L.d("PXCKeepAliveService", "onStartCommand");
        return 1;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void unbindService(ServiceConnection serviceConnection) {
        super.unbindService(serviceConnection);
        L.d("PXCKeepAliveService", "unbindService isFront:" + this.f56885b);
    }
}
