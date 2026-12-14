package net.easyconn.carman.utils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.mapbox.api.directions.v5.models.StepManeuver;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import net.easyconn.carman.bridge.BuildConfigBridge;
import net.easyconn.carman.sdk.IPxcConnectServiceInterface;
import net.easyconn.carman.sdk_communication.PXCKeepAliveService;

/* JADX INFO: loaded from: classes8.dex */
public class SystemNotifyManager {

    @SuppressLint({"StaticFieldLeak"})
    private static SystemNotifyManager sInstance;
    private IPxcConnectServiceInterface.Stub stub;
    private boolean serviceBind = false;
    private final ServiceConnection connection = new ServiceConnection() { // from class: net.easyconn.carman.utils.SystemNotifyManager.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            L.d("SystemNotifyManager", "onServiceConnected()");
            SystemNotifyManager.this.serviceBind = true;
            if (iBinder instanceof IPxcConnectServiceInterface.Stub) {
                SystemNotifyManager.this.stub = (IPxcConnectServiceInterface.Stub) iBinder;
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            SystemNotifyManager.this.stub = null;
            SystemNotifyManager.this.serviceBind = false;
            L.d("SystemNotifyManager", "onServiceDisconnected()");
        }
    };

    @NonNull
    private final Set<NotifyType> mNotificationTypes = new HashSet();

    private SystemNotifyManager() {
    }

    @SuppressLint({"QueryPermissionsNeeded"})
    public static ComponentName getComponentName() {
        Activity activityO = net.easyconn.carman.b.n().o();
        L.d("SystemNotifyManager", "getComponentName() topActivity:" + activityO);
        if (activityO != null) {
            return activityO.getComponentName();
        }
        Application applicationA = net.easyconn.carman.common.base.x.a();
        Intent intent = new Intent("net.easyconn.carman.action.home");
        intent.setPackage(applicationA.getPackageName());
        ComponentName componentNameResolveActivity = intent.resolveActivity(applicationA.getPackageManager());
        L.d("SystemNotifyManager", "componentName" + componentNameResolveActivity);
        return componentNameResolveActivity;
    }

    public static synchronized SystemNotifyManager getInstance() {
        try {
            if (sInstance == null) {
                synchronized (SystemNotifyManager.class) {
                    try {
                        if (sInstance == null) {
                            sInstance = new SystemNotifyManager();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return sInstance;
    }

    @NonNull
    private String getNotificationContent() {
        StringBuilder sb = new StringBuilder();
        Iterator<NotifyType> it = this.mNotificationTypes.iterator();
        while (it.hasNext()) {
            sb.append(net.easyconn.carman.common.base.x.a().getString(it.next().stringRes()));
            sb.append("，");
        }
        if (sb.length() <= 0) {
            return "";
        }
        sb.delete(sb.length() - 1, sb.length());
        return sb.toString();
    }

    public static int getNotificationId() {
        return NotificationCreator.NOTIFICATION_ID_EASYCONN;
    }

    private static PendingIntent getNotificationPendingIntent() {
        Intent intent = new Intent();
        intent.setComponent(getComponentName());
        intent.setFlags(270532608);
        return PendingIntentUtil.getActivity(net.easyconn.carman.common.base.x.a(), 0, intent);
    }

    public static boolean isAndroid14() {
        return Build.VERSION.SDK_INT >= 34;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$0(Context context) {
        context.bindService(new Intent(context, (Class<?>) PXCKeepAliveService.class), this.connection, 1);
    }

    public synchronized NotificationCompat.Builder addNotification(NotifyType... notifyTypeArr) {
        L.d("SystemNotifyManager", "addNotification() type: " + Arrays.toString(notifyTypeArr));
        return createNotification(notifyTypeArr);
    }

    public NotificationCompat.Builder clearNotification() {
        L.d("SystemNotifyManager", "clearNotification() ");
        synchronized (this.mNotificationTypes) {
            this.mNotificationTypes.clear();
        }
        return null;
    }

    public NotificationCompat.Builder createLocationNotification(String str) {
        return NotificationCreator.createLocationNotification(str).setContentIntent(getNotificationPendingIntent());
    }

    @Nullable
    public NotificationCompat.Builder createNotification(NotifyType... notifyTypeArr) {
        if (notifyTypeArr != null && notifyTypeArr.length > 0) {
            synchronized (this.mNotificationTypes) {
                this.mNotificationTypes.addAll(Arrays.asList(notifyTypeArr));
            }
        }
        L.d("SystemNotifyManager", "createNotification() mNotificationTypes: " + this.mNotificationTypes);
        String notificationContent = getNotificationContent();
        if (notificationContent.length() > 0) {
            return createNotification(notificationContent);
        }
        return null;
    }

    public void destroy() {
        if (this.serviceBind) {
            try {
                net.easyconn.carman.common.base.x.a().unbindService(this.connection);
                this.serviceBind = false;
                L.d("SystemNotifyManager", "destroy() unbindService");
            } catch (Exception unused) {
                L.d("SystemNotifyManager", "destroy() unbindService error");
            }
        }
    }

    public void init() {
        L.d("SystemNotifyManager", "init() isForeground = " + net.easyconn.carman.b.n().q());
        final Application applicationA = net.easyconn.carman.common.base.x.a();
        try {
            BuildConfigBridge.getImpl().runOnConnectDevicePermissionGrant(new Runnable() { // from class: net.easyconn.carman.utils.g1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f57736b.lambda$init$0(applicationA);
                }
            });
        } catch (Exception e7) {
            L.d("SystemNotifyManager", "init() error = " + e7);
        }
    }

    public void notifyNotification(Notification notification) {
        NotificationManager notificationManager = (NotificationManager) net.easyconn.carman.common.base.x.a().getSystemService(StepManeuver.NOTIFICATION);
        if (notificationManager != null) {
            notificationManager.notify(NotificationCreator.NOTIFICATION_ID_EASYCONN, notification);
        }
    }

    public void onEcConnected() {
        L.d("SystemNotifyManager", "onEcConnected()");
        try {
            if (!this.serviceBind) {
                init();
            }
            IPxcConnectServiceInterface.Stub stub = this.stub;
            if (stub != null) {
                stub.onPXCConnect();
            }
        } catch (Exception unused) {
            L.d("SystemNotifyManager", "onEcConnected() stub is null");
        }
    }

    public void onEcDisconnected() {
        L.d("SystemNotifyManager", "onEcDisconnected()");
        try {
            IPxcConnectServiceInterface.Stub stub = this.stub;
            if (stub != null) {
                stub.onPXCDisconnect();
            }
        } catch (Exception unused) {
            L.d("SystemNotifyManager", "onEcDisconnected() stub is null");
        }
    }

    public void onProjectionConnected() {
        IPxcConnectServiceInterface.Stub stub;
        try {
            L.d("SystemNotifyManager", "onProjectionConnected()");
            if (!this.serviceBind || (stub = this.stub) == null) {
                return;
            }
            stub.onProjectionConnected();
        } catch (Exception e7) {
            L.d("SystemNotifyManager", "onProjectionConnected() e = " + e7);
        }
    }

    public void onProjectionDisconnected() {
        IPxcConnectServiceInterface.Stub stub;
        try {
            L.d("SystemNotifyManager", "onProjectionDisconnected()");
            if (!this.serviceBind || (stub = this.stub) == null) {
                return;
            }
            stub.onProjectionDisconnected();
        } catch (Exception e7) {
            L.d("SystemNotifyManager", "onProjectionDisconnected() e = " + e7);
        }
    }

    public NotificationCompat.Builder removeNotification(NotifyType... notifyTypeArr) {
        L.d("SystemNotifyManager", "removeNotification() type: " + Arrays.toString(notifyTypeArr));
        if (notifyTypeArr != null && notifyTypeArr.length > 0) {
            synchronized (this.mNotificationTypes) {
                try {
                    for (NotifyType notifyType : notifyTypeArr) {
                        this.mNotificationTypes.remove(notifyType);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return createNotification(new NotifyType[0]);
    }

    public void setNotificationContent(String str) {
        try {
            IPxcConnectServiceInterface.Stub stub = this.stub;
            if (stub != null) {
                stub.onNotificationContent(str);
            }
        } catch (Exception e7) {
            L.d("SystemNotifyManager", "e = " + e7);
        }
    }

    private NotificationCompat.Builder createNotification(String str) {
        return NotificationCreator.createEasyconnNotification(str).setContentIntent(getNotificationPendingIntent());
    }
}
