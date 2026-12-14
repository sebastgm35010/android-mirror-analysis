package com.carbit.carboxcore.core.system.notification;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Binder;
import android.widget.RemoteViews;
import androidx.core.app.l;
import com.carbit.carbox.CBCore.b0.I11L;
import com.carbit.carbox.CBCore.b0.I11li1;
import com.carbit.carbox.CBCore.b0.iIlLiL;
import com.carbit.carbox.CBCore.f.I1I;
import com.carbit.carbox.CBCore.f.ILil;
import com.carbit.carbox.CBCore.x.LlLLL;
import com.carbit.carbox.CBCore.y.IL;
import com.carbit.carboxcore.R;
import com.mapbox.api.directions.v5.models.StepManeuver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class IL1Iii extends IBNotificationManagerService.Stub implements ILil {

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static final IL1Iii f1023O8 = new IL1Iii();

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final Map<String, com.carbit.carbox.CBCore.j.IL1Iii> f1024O8oO888 = new HashMap();

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final NotificationManager f1025Ooo = (NotificationManager) com.carbit.carboxcore.IL1Iii.m79800oOOo().getSystemService(StepManeuver.NOTIFICATION);

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public static String m945O8(String str, int i7) {
        if (str == null || str.contains("@carbox-group-")) {
            return str;
        }
        return str + "@carbox-group-" + i7;
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static IL1Iii m946Ooo() {
        return f1023O8;
    }

    @Override // com.carbit.carbox.CBCore.f.ILil
    /* JADX INFO: renamed from: O8〇oO8〇88 */
    public void mo220O8oO888() {
    }

    @Override // com.carbit.carboxcore.core.system.notification.IBNotificationManagerService.Stub, com.carbit.carboxcore.core.system.notification.IBNotificationManagerService
    public void cancelNotificationWithTag(int i7, String str, int i8) {
        I1I i1iM216O8oO888 = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m216O8oO888(Binder.getCallingPid());
        if (i1iM216O8oO888 == null) {
            return;
        }
        int iM940O8oO888 = m940O8oO888(i8, i7, i1iM216O8oO888.m209Ooo());
        this.f1025Ooo.cancel(iM940O8oO888);
        com.carbit.carbox.CBCore.j.IL1Iii iL1IiiM955o0o0 = m955o0o0(i1iM216O8oO888.m209Ooo(), i8);
        synchronized (iL1IiiM955o0o0.f445O8) {
            iL1IiiM955o0o0.f445O8.remove(Integer.valueOf(iM940O8oO888));
        }
    }

    @Override // com.carbit.carboxcore.core.system.notification.IBNotificationManagerService.Stub, com.carbit.carboxcore.core.system.notification.IBNotificationManagerService
    @TargetApi(26)
    public void createNotificationChannel(NotificationChannel notificationChannel, int i7) {
        I1I i1iM216O8oO888 = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m216O8oO888(Binder.getCallingPid());
        if (i1iM216O8oO888 == null) {
            LlLLL.m697Ooo("BNotificationManagerService", "createNotificationChannel: processByPid==null");
            return;
        }
        m950O8oO888(notificationChannel, i7);
        LlLLL.m693O8oO888("BNotificationManagerService", "createNotificationChannel: mRealNotificationManager.createNotificationChannel: " + notificationChannel);
        this.f1025Ooo.createNotificationChannel(notificationChannel);
        m949O8oO888(notificationChannel);
        com.carbit.carbox.CBCore.j.IL1Iii iL1IiiM955o0o0 = m955o0o0(i1iM216O8oO888.m209Ooo(), i7);
        synchronized (iL1IiiM955o0o0.f444O8oO888) {
            iL1IiiM955o0o0.f444O8oO888.put(notificationChannel.getId(), notificationChannel);
            LlLLL.m693O8oO888("BNotificationManagerService", "createNotificationChannel: mNotificationChannels.put " + notificationChannel);
        }
    }

    @Override // com.carbit.carboxcore.core.system.notification.IBNotificationManagerService.Stub, com.carbit.carboxcore.core.system.notification.IBNotificationManagerService
    @TargetApi(26)
    public void createNotificationChannelGroup(NotificationChannelGroup notificationChannelGroup, int i7) {
        I1I i1iM216O8oO888 = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m216O8oO888(Binder.getCallingPid());
        if (i1iM216O8oO888 == null) {
            return;
        }
        m952O8oO888(notificationChannelGroup, i7);
        this.f1025Ooo.createNotificationChannelGroup(notificationChannelGroup);
        m951O8oO888(notificationChannelGroup);
        com.carbit.carbox.CBCore.j.IL1Iii iL1IiiM955o0o0 = m955o0o0(i1iM216O8oO888.m209Ooo(), i7);
        synchronized (iL1IiiM955o0o0.f446Ooo) {
            iL1IiiM955o0o0.f446Ooo.put(notificationChannelGroup.getId(), notificationChannelGroup);
        }
    }

    @Override // com.carbit.carboxcore.core.system.notification.IBNotificationManagerService.Stub, com.carbit.carboxcore.core.system.notification.IBNotificationManagerService
    @TargetApi(26)
    public void deleteNotificationChannel(String str, int i7) {
        I1I i1iM216O8oO888 = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m216O8oO888(Binder.getCallingPid());
        if (i1iM216O8oO888 == null) {
            return;
        }
        com.carbit.carbox.CBCore.j.IL1Iii iL1IiiM955o0o0 = m955o0o0(i1iM216O8oO888.m209Ooo(), i7);
        synchronized (iL1IiiM955o0o0.f444O8oO888) {
            try {
                NotificationChannel notificationChannelA = androidx.core.app.i.a(iL1IiiM955o0o0.f444O8oO888.remove(str));
                if (notificationChannelA != null) {
                    this.f1025Ooo.deleteNotificationChannel(m947Ooo(notificationChannelA.getId(), i7));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.notification.IBNotificationManagerService.Stub, com.carbit.carboxcore.core.system.notification.IBNotificationManagerService
    @TargetApi(26)
    public void deleteNotificationChannelGroup(String str, int i7) {
        I1I i1iM216O8oO888 = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m216O8oO888(Binder.getCallingPid());
        if (i1iM216O8oO888 == null) {
            return;
        }
        com.carbit.carbox.CBCore.j.IL1Iii iL1IiiM955o0o0 = m955o0o0(i1iM216O8oO888.m209Ooo(), i7);
        synchronized (iL1IiiM955o0o0.f446Ooo) {
            try {
                NotificationChannelGroup notificationChannelGroupA = l.a(iL1IiiM955o0o0.f446Ooo.remove(str));
                if (notificationChannelGroupA != null) {
                    this.f1025Ooo.deleteNotificationChannelGroup(m945O8(notificationChannelGroupA.getId(), i7));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.carbit.carboxcore.core.system.notification.IBNotificationManagerService.Stub, com.carbit.carboxcore.core.system.notification.IBNotificationManagerService
    public void enqueueNotificationWithTag(int i7, String str, Notification notification, int i8) {
        I1I i1iM216O8oO888 = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m216O8oO888(Binder.getCallingPid());
        if (i1iM216O8oO888 == null) {
            return;
        }
        m944O8oO888(notification, "enqueueNotificationWithTag Start");
        int iM940O8oO888 = m940O8oO888(i8, i7, i1iM216O8oO888.m209Ooo());
        m943O8oO888(notification, i8);
        com.carbit.carbox.CBCore.j.IL1Iii iL1IiiM955o0o0 = m955o0o0(i1iM216O8oO888.m209Ooo(), i8);
        synchronized (iL1IiiM955o0o0.f445O8) {
            iL1IiiM955o0o0.f445O8.add(Integer.valueOf(iM940O8oO888));
        }
        LlLLL.m693O8oO888("BNotificationManagerService", "enqueueNotificationWithTag: notificationId=" + iM940O8oO888 + " ," + notification);
        m944O8oO888(notification, "enqueueNotificationWithTag End");
        this.f1025Ooo.notify(iM940O8oO888, notification);
    }

    @Override // com.carbit.carboxcore.core.system.notification.IBNotificationManagerService.Stub, com.carbit.carboxcore.core.system.notification.IBNotificationManagerService
    @TargetApi(26)
    public NotificationChannel getNotificationChannel(String str, int i7) {
        NotificationChannel notificationChannelA;
        I1I i1iM216O8oO888 = com.carbit.carbox.CBCore.f.IL1Iii.m213Ooo().m216O8oO888(Binder.getCallingPid());
        if (i1iM216O8oO888 == null) {
            LlLLL.m697Ooo("BNotificationManagerService", "getNotificationChannel: processByPid==null");
            return null;
        }
        com.carbit.carbox.CBCore.j.IL1Iii iL1IiiM955o0o0 = m955o0o0(i1iM216O8oO888.m209Ooo(), i7);
        synchronized (iL1IiiM955o0o0.f444O8oO888) {
            notificationChannelA = androidx.core.app.i.a(iL1IiiM955o0o0.f444O8oO888.get(str));
            LlLLL.m693O8oO888("BNotificationManagerService", "getNotificationChannel: channelId=" + str + " ,channel=" + notificationChannelA + " ,mNotificationChannels.size=" + iL1IiiM955o0o0.f444O8oO888.size());
        }
        return notificationChannelA;
    }

    @Override // com.carbit.carboxcore.core.system.notification.IBNotificationManagerService.Stub, com.carbit.carboxcore.core.system.notification.IBNotificationManagerService
    public NotificationChannelGroup getNotificationChannelGroup(String str, String str2, int i7) {
        NotificationChannelGroup notificationChannelGroupA;
        com.carbit.carbox.CBCore.j.IL1Iii iL1IiiM955o0o0 = m955o0o0(str2, i7);
        synchronized (iL1IiiM955o0o0.f446Ooo) {
            notificationChannelGroupA = l.a(iL1IiiM955o0o0.f446Ooo.get(str));
        }
        return notificationChannelGroupA;
    }

    @Override // com.carbit.carboxcore.core.system.notification.IBNotificationManagerService.Stub, com.carbit.carboxcore.core.system.notification.IBNotificationManagerService
    public List<NotificationChannelGroup> getNotificationChannelGroups(String str, int i7) {
        ArrayList arrayList;
        com.carbit.carbox.CBCore.j.IL1Iii iL1IiiM955o0o0 = m955o0o0(str, i7);
        synchronized (iL1IiiM955o0o0.f446Ooo) {
            arrayList = new ArrayList(iL1IiiM955o0o0.f446Ooo.values());
        }
        return arrayList;
    }

    @Override // com.carbit.carboxcore.core.system.notification.IBNotificationManagerService.Stub, com.carbit.carboxcore.core.system.notification.IBNotificationManagerService
    public List<NotificationChannel> getNotificationChannels(String str, int i7) {
        ArrayList arrayList;
        com.carbit.carbox.CBCore.j.IL1Iii iL1IiiM955o0o0 = m955o0o0(str, i7);
        synchronized (iL1IiiM955o0o0.f444O8oO888) {
            arrayList = new ArrayList(iL1IiiM955o0o0.f444O8oO888.values());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public final com.carbit.carbox.CBCore.j.IL1Iii m955o0o0(String str, int i7) {
        com.carbit.carbox.CBCore.j.IL1Iii iL1Iii;
        String str2 = str + "-" + i7;
        synchronized (this.f1024O8oO888) {
            try {
                iL1Iii = this.f1024O8oO888.get(str2);
                if (iL1Iii == null) {
                    iL1Iii = new com.carbit.carbox.CBCore.j.IL1Iii();
                    this.f1024O8oO888.put(str2, iL1Iii);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return iL1Iii;
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public final void m956oO(String str, int i7) {
        String str2 = str + "-" + i7;
        synchronized (this.f1024O8oO888) {
            this.f1024O8oO888.remove(str2);
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static String m947Ooo(String str, int i7) {
        if (str == null || str.contains("@carbox-")) {
            return str;
        }
        return str + "@carbox-" + i7;
    }

    @SuppressLint({"NewApi"})
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m953O8oO888(String str, int i7) {
        com.carbit.carbox.CBCore.j.IL1Iii iL1IiiM955o0o0 = m955o0o0(str, i7);
        if (IL.m763o0O0O()) {
            Iterator<NotificationChannelGroup> it = iL1IiiM955o0o0.f446Ooo.values().iterator();
            while (it.hasNext()) {
                this.f1025Ooo.deleteNotificationChannelGroup(m945O8(l.a(it.next()).getId(), i7));
            }
            Iterator<NotificationChannel> it2 = iL1IiiM955o0o0.f444O8oO888.values().iterator();
            while (it2.hasNext()) {
                this.f1025Ooo.deleteNotificationChannel(m947Ooo(androidx.core.app.i.a(it2.next()).getId(), i7));
            }
        }
        Iterator<Integer> it3 = iL1IiiM955o0o0.f445O8.iterator();
        while (it3.hasNext()) {
            this.f1025Ooo.cancel(it3.next().intValue());
        }
        m956oO(str, i7);
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static String m942O8oO888(ApplicationInfo applicationInfo) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(applicationInfo);
        stringBuffer.append("\n");
        stringBuffer.append("          uid=");
        stringBuffer.append(applicationInfo.uid);
        stringBuffer.append("\n");
        stringBuffer.append("          sourceDir=");
        stringBuffer.append(applicationInfo.sourceDir);
        stringBuffer.append("\n");
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public final String m954Ooo(String str) {
        return (str == null || !str.contains("@carbox-group-")) ? str : str.split("@carbox-group-")[0];
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static int m940O8oO888(int i7, int i8, String str) {
        return (str + i7 + i8).hashCode();
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final String m948O8oO888(String str) {
        return (str == null || !str.contains("@carbox-")) ? str : str.split("@carbox-")[0];
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002c  */
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static Icon m941O8oO888(Icon icon) {
        Icon iconCreateWithBitmap;
        Resources resourcesM820Ooo;
        if (icon == null || icon.getType() != 2) {
            iconCreateWithBitmap = icon;
        } else {
            int resId = icon.getResId();
            if (((resId >>> 24) & 255) == 128 || (resourcesM820Ooo = com.carbit.carboxcore.IL1Iii.m801O8().m820Ooo(com.carbit.carboxcore.IL1Iii.m79800oOOo())) == null) {
                iconCreateWithBitmap = icon;
            } else {
                iconCreateWithBitmap = Icon.createWithBitmap(BitmapFactory.decodeResource(resourcesM820Ooo, resId));
            }
        }
        LlLLL.m693O8oO888("BNotificationManagerService", "handleIcon: old=" + icon + " ,new=" + iconCreateWithBitmap);
        return iconCreateWithBitmap;
    }

    @TargetApi(26)
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m943O8oO888(Notification notification, int i7) {
        Icon iconM941O8oO888;
        Icon iconM941O8oO889;
        try {
            I11L.f40Ooo.m130Ooo(notification, m947Ooo(I11L.f40Ooo.m125O8oO888(notification), i7));
            I11L.f39O8.m130Ooo(notification, m945O8(I11L.f39O8.m125O8oO888(notification), i7));
            Icon iconM125O8oO888 = I11L.f41o0o0.m125O8oO888(notification);
            if (iconM125O8oO888 != null && (iconM941O8oO889 = m941O8oO888(iconM125O8oO888)) != iconM125O8oO888) {
                I11L.f41o0o0.m130Ooo(notification, iconM941O8oO889);
            }
            Icon iconM125O8oO889 = I11L.f42oO.m125O8oO888(notification);
            if (iconM125O8oO889 != null && (iconM941O8oO888 = m941O8oO888(iconM125O8oO889)) != iconM125O8oO889) {
                I11L.f42oO.m130Ooo(notification, iconM941O8oO888);
            }
            Notification.Action[] actionArr = notification.actions;
            if (actionArr != null) {
                for (Notification.Action action : actionArr) {
                    Icon icon = action.getIcon();
                    Objects.toString(icon);
                    I11L.IL1Iii.f44Ooo.m130Ooo(action, m941O8oO888(icon));
                }
            }
            notification.icon = com.carbit.carboxcore.IL1Iii.m79800oOOo().getApplicationInfo().icon;
            if (notification.contentView != null) {
                RemoteViews remoteViews = new RemoteViews(com.carbit.carboxcore.IL1Iii.Oo(), R.layout.host_notification);
                PackageManager packageManagerM802O8O00oo = com.carbit.carboxcore.IL1Iii.m802O8O00oo();
                remoteViews.setTextViewText(R.id.title, com.carbit.carboxcore.IL1Iii.m79800oOOo().getApplicationInfo().loadLabel(packageManagerM802O8O00oo).toString());
                Drawable drawableLoadIcon = com.carbit.carboxcore.IL1Iii.m79800oOOo().getApplicationInfo().loadIcon(packageManagerM802O8O00oo);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawableLoadIcon.getIntrinsicWidth(), drawableLoadIcon.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableLoadIcon.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                drawableLoadIcon.draw(canvas);
                remoteViews.setBitmap(R.id.icon, "setImageBitmap", bitmapCreateBitmap);
                notification.contentView = remoteViews;
                notification.bigContentView = remoteViews;
                notification.tickerView = null;
                notification.headsUpContentView = null;
            }
            if (notification.extras != null) {
                String strM125O8oO888 = I11L.Oo0.m125O8oO888(notification);
                if (notification.extras.containsKey(strM125O8oO888)) {
                    notification.extras.putParcelable(strM125O8oO888, com.carbit.carboxcore.IL1Iii.m79800oOOo().getApplicationInfo());
                }
            }
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    @TargetApi(26)
    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final void m950O8oO888(NotificationChannel notificationChannel, int i7) {
        iIlLiL.f110Ooo.m130Ooo(notificationChannel, m947Ooo(iIlLiL.f110Ooo.m125O8oO888(notificationChannel), i7));
        notificationChannel.setGroup(m945O8(notificationChannel.getGroup(), i7));
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final void m952O8oO888(NotificationChannelGroup notificationChannelGroup, int i7) {
        I11li1.f46O8.m130Ooo(notificationChannelGroup, m945O8(I11li1.f46O8.m125O8oO888(notificationChannelGroup), i7));
        List<NotificationChannel> listM125O8oO888 = I11li1.f47Ooo.m125O8oO888(notificationChannelGroup);
        if (listM125O8oO888 != null) {
            Iterator<NotificationChannel> it = listM125O8oO888.iterator();
            while (it.hasNext()) {
                createNotificationChannel(androidx.core.app.i.a(it.next()), i7);
            }
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static void m944O8oO888(Notification notification, String str) {
        LlLLL.Oo0("BNotificationManagerService", "printNotification: from===========>" + str);
        Objects.toString(notification.tickerView);
        Objects.toString(notification.contentView);
        Objects.toString(notification.bigContentView);
        Objects.toString(notification.headsUpContentView);
        Integer.toHexString(notification.icon);
        if (notification.contentIntent != null) {
            Objects.toString(notification.contentIntent);
        }
        Notification.Action[] actionArr = notification.actions;
        if (actionArr != null && actionArr.length > 0) {
            for (Notification.Action action : actionArr) {
                Objects.toString(action.title);
                Objects.toString(action.getIcon());
                Objects.toString(action.getExtras());
                Objects.toString(action.actionIntent);
            }
        }
        RemoteViews remoteViews = notification.contentView;
        if (remoteViews != null) {
            LlLLL.m693O8oO888("BNotificationManagerService", "printNotification: contentView.mApplication=" + m942O8oO888(com.carbit.carbox.CBCore.w0.IL1Iii.f839o0o0.m125O8oO888(remoteViews)));
            LlLLL.m693O8oO888("BNotificationManagerService", "printNotification: contentView.mLayoutId=0x" + Integer.toHexString(com.carbit.carbox.CBCore.w0.IL1Iii.f837O8.m125O8oO888(notification.contentView).intValue()));
            for (Object obj : com.carbit.carbox.CBCore.w0.IL1Iii.f838Ooo.m125O8oO888(notification.contentView)) {
                if (com.carbit.carbox.CBCore.w0.IL1Iii.ILil.f845O8oO888.m104O8oO888().isInstance(obj) && com.carbit.carbox.CBCore.w0.IL1Iii.ILil.f846O8.m124O8oO888()) {
                    RemoteViews.RemoteResponse remoteResponseM125O8oO888 = com.carbit.carbox.CBCore.w0.IL1Iii.ILil.f846O8.m125O8oO888(obj);
                    ArrayList<String> arrayListM125O8oO888 = com.carbit.carbox.CBCore.w0.IL1Iii.C0041IL1Iii.f843Ooo.m125O8oO888(remoteResponseM125O8oO888);
                    if (arrayListM125O8oO888 != null && !arrayListM125O8oO888.isEmpty()) {
                        Iterator<String> it = arrayListM125O8oO888.iterator();
                        while (it.hasNext()) {
                            LlLLL.m693O8oO888("BNotificationManagerService", "printNotification: contentView.mActions.elementName" + it.next());
                        }
                    }
                    Intent intentM125O8oO888 = com.carbit.carbox.CBCore.w0.IL1Iii.C0041IL1Iii.f842O8.m125O8oO888(remoteResponseM125O8oO888);
                    if (intentM125O8oO888 != null) {
                        LlLLL.m693O8oO888("BNotificationManagerService", "printNotification: contentView.mActions.fillIntent=" + intentM125O8oO888);
                    }
                    PendingIntent pendingIntentM125O8oO888 = com.carbit.carbox.CBCore.w0.IL1Iii.C0041IL1Iii.f844o0o0.m125O8oO888(remoteResponseM125O8oO888);
                    if (pendingIntentM125O8oO888 != null) {
                        LlLLL.m693O8oO888("BNotificationManagerService", "printNotification: contentView.mActions.pendingIntent=" + pendingIntentM125O8oO888);
                    }
                }
            }
        }
        if (notification.extras != null) {
            LlLLL.m693O8oO888("BNotificationManagerService", "printNotification: notification.extras=" + notification.extras);
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final void m949O8oO888(NotificationChannel notificationChannel) {
        iIlLiL.f110Ooo.m130Ooo(notificationChannel, m948O8oO888(iIlLiL.f110Ooo.m125O8oO888(notificationChannel)));
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public final void m951O8oO888(NotificationChannelGroup notificationChannelGroup) {
        I11li1.f46O8.m130Ooo(notificationChannelGroup, m954Ooo(I11li1.f46O8.m125O8oO888(notificationChannelGroup)));
        List<NotificationChannel> listM125O8oO888 = I11li1.f47Ooo.m125O8oO888(notificationChannelGroup);
        if (listM125O8oO888 != null) {
            Iterator<NotificationChannel> it = listM125O8oO888.iterator();
            while (it.hasNext()) {
                m949O8oO888(androidx.core.app.i.a(it.next()));
            }
        }
    }
}
