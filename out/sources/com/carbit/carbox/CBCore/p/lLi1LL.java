package com.carbit.carbox.CBCore.p;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.os.RemoteException;
import com.carbit.carboxcore.core.system.notification.IBNotificationManagerService;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.carbit.carbox.CBCore.p.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class lLi1LL extends ILL<IBNotificationManagerService> {

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static final lLi1LL f651Ooo = new lLi1LL();

    public static lLi1LL Oo0() {
        return f651Ooo;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m577O8oO888(int i7, String str) {
        try {
            m396O8oO888().cancelNotificationWithTag(i7, str, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: 〇O8, reason: contains not printable characters */
    public NotificationChannel m582O8(String str) {
        try {
            return m396O8oO888().getNotificationChannel(str, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public void m583Ooo(String str) {
        try {
            m396O8oO888().deleteNotificationChannelGroup(str, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: 〇o0〇o0, reason: contains not printable characters */
    public List<NotificationChannelGroup> m584o0o0(String str) {
        try {
            return m396O8oO888().getNotificationChannelGroups(str, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: 〇oO, reason: contains not printable characters */
    public List<NotificationChannel> m585oO(String str) {
        try {
            return m396O8oO888().getNotificationChannels(str, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m579O8oO888(NotificationChannel notificationChannel) {
        try {
            m396O8oO888().createNotificationChannel(notificationChannel, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    @Override // com.carbit.carbox.CBCore.p.ILL
    /* JADX INFO: renamed from: 〇O8 */
    public String mo360O8() {
        return "notification_manager";
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m580O8oO888(NotificationChannelGroup notificationChannelGroup) {
        try {
            m396O8oO888().createNotificationChannelGroup(notificationChannelGroup, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m581O8oO888(String str) {
        try {
            m396O8oO888().deleteNotificationChannel(str, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public void m578O8oO888(int i7, String str, Notification notification) {
        try {
            m396O8oO888().enqueueNotificationWithTag(i7, str, notification, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public NotificationChannelGroup m576O8oO888(String str, String str2) {
        try {
            return m396O8oO888().getNotificationChannelGroup(str, str2, com.carbit.carbox.CBCore.a.IL1Iii.Oo());
        } catch (RemoteException e7) {
            e7.printStackTrace();
            return null;
        }
    }
}
