package net.easyconn.carman.utils;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes8.dex */
public class SystemStatusMsgManager {
    private static final String PATTERN_MESSAGES_QQ = "(\\([0-9]+条新消息\\)){1}.*$";
    private static final String PATTERN_MESSAGES_SYS = "^(\\[[0-9]+ 条\\]){1}.*$";
    private static final String PATTERN_MESSAGES_WX = "^(\\[[0-9]+条\\]){1}.*$";
    private static final String PATTERN_MONEY = "^[\\s\\S]*\\[微信红包\\](.*)$";
    private static final String QQ_PACKAGE_NAME = "com.tencent.mobileqq";
    private static final String SYSTEM_MSG_PACKAGE_NAME = "com.android.mms";
    private static final String TAG = "SystemStatusMsgManager";
    private static final String WX_PACKAGE_NAME = "com.tencent.mm";
    public static SystemStatusMsgManager instance;

    private m5.g createLocalMsg(StatusBarNotification statusBarNotification) {
        m5.g gVar = new m5.g();
        Bundle bundle = statusBarNotification.getNotification().extras;
        if (bundle == null) {
            L.w(TAG, "notification extras is null");
            return null;
        }
        String string = bundle.getString(NotificationCompat.EXTRA_TITLE);
        String string2 = bundle.getString(NotificationCompat.EXTRA_TEXT);
        if (TextUtils.isEmpty(string2)) {
            L.w(TAG, "notification content is null");
            return null;
        }
        String strReplaceAll = string2.replaceAll("\n", "");
        L.w(TAG, "getMessageBean @name:" + string + " @text:" + strReplaceAll);
        Matcher matcher = Pattern.compile(PATTERN_MONEY).matcher(strReplaceAll);
        Matcher matcher2 = Pattern.compile(PATTERN_MESSAGES_WX).matcher(strReplaceAll);
        Matcher matcher3 = Pattern.compile(PATTERN_MESSAGES_QQ).matcher(string);
        Matcher matcher4 = Pattern.compile(PATTERN_MESSAGES_SYS).matcher(strReplaceAll);
        gVar.f(string);
        gVar.d(strReplaceAll);
        gVar.e(statusBarNotification.getPackageName());
        if (isWX(statusBarNotification.getPackageName())) {
            if (matcher.matches()) {
                gVar.f53568d = m5.d.MSG_RECEIVE_TYPE_MONEY;
                gVar.f53565a = "[微信红包]" + matcher.group(1);
            } else if (strReplaceAll.endsWith("[语音]")) {
                gVar.f53568d = m5.d.MSG_RECEIVE_TYPE_VOICE;
                gVar.f53565a = "[语音消息]";
            } else {
                if (matcher2.matches() && strReplaceAll.startsWith(matcher2.group(1))) {
                    strReplaceAll = strReplaceAll.replace(matcher2.group(1), "");
                }
                String[] strArrSplit = strReplaceAll.split(":");
                if (strArrSplit != null && strArrSplit.length > 0) {
                    if (string.equals(strArrSplit[0])) {
                        strReplaceAll = strReplaceAll.replace(string + ":", "");
                    }
                    L.w(TAG, "getMessageBean wx split @name:" + string + " @text:" + strReplaceAll);
                }
                gVar.f53565a = strReplaceAll.trim();
                gVar.f53568d = m5.d.MSG_RECEIVE_TYPE_TEXT;
            }
        }
        if (isQQ(statusBarNotification.getPackageName()) && matcher3.find()) {
            String strGroup = matcher3.group(1);
            if (string.endsWith(strGroup)) {
                string = string.replace(strGroup, "");
                L.w(TAG, "getMessageBean qq replace name @name:" + string + " @text:" + strReplaceAll);
                gVar.f53566b = string;
            }
        }
        if (isSystemMSG(statusBarNotification.getPackageName()) && matcher4.matches() && strReplaceAll.startsWith(matcher4.group(1))) {
            String strReplace = strReplaceAll.replace(matcher4.group(1), "");
            gVar.f53565a = strReplace.trim();
            L.w(TAG, "getMessageBean sys replace text @name:" + string + " @text:" + strReplace);
        }
        return gVar;
    }

    public static SystemStatusMsgManager getInstance() {
        if (instance == null) {
            synchronized (SystemStatusMsgManager.class) {
                try {
                    if (instance == null) {
                        instance = new SystemStatusMsgManager();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return instance;
    }

    private boolean isQQ(String str) {
        return TextUtils.equals(str, "com.tencent.mobileqq");
    }

    private boolean isSystemMSG(String str) {
        return TextUtils.equals(str, SYSTEM_MSG_PACKAGE_NAME);
    }

    private boolean isWX(String str) {
        return TextUtils.equals(str, "com.tencent.mm");
    }

    public boolean applyPermission(Context context) {
        try {
            try {
                Intent intent = new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
                intent.addFlags(268435456);
                context.startActivity(intent);
                return true;
            } catch (Exception e7) {
                e7.printStackTrace();
                return false;
            }
        } catch (ActivityNotFoundException unused) {
            Intent intent2 = new Intent();
            intent2.addFlags(268435456);
            intent2.setComponent(new ComponentName("com.android.settings", "com.android.settings.Settings$NotificationAccessSettingsActivity"));
            intent2.putExtra(":settings:show_fragment", "NotificationAccessSettings");
            context.startActivity(intent2);
            return true;
        }
    }

    public int getBgImg(String str) {
        return 0;
    }

    public String getSubString(String str, int i7) {
        char c7;
        char[] charArray = str.toCharArray();
        if (charArray.length < i7) {
            return str;
        }
        int i8 = 0;
        for (int i9 = 0; i9 < charArray.length; i9++) {
            if (charArray[i9] > 256) {
                i8 += 2;
                c7 = 2;
            } else {
                i8++;
                c7 = 1;
            }
            if (i8 == i7) {
                return str.substring(0, i9 + 1);
            }
            if (i8 == i7 + 1 && c7 == 2) {
                return str.substring(0, i9);
            }
        }
        return "";
    }

    public boolean isNeededType(String str) {
        return isWX(str) || isQQ(str) || isSystemMSG(str);
    }

    public boolean notificationListenerEnable(Context context) {
        String packageName = context.getPackageName();
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        if (string != null) {
            return string.contains(packageName);
        }
        return false;
    }

    public void sendMsgToCar(StatusBarNotification statusBarNotification) {
        int i7;
        m5.g gVarCreateLocalMsg = createLocalMsg(statusBarNotification);
        if (gVarCreateLocalMsg != null) {
            if (isSystemMSG(gVarCreateLocalMsg.b())) {
                i7 = 128;
            } else if (isQQ(gVarCreateLocalMsg.b())) {
                i7 = 64;
            } else {
                i7 = isWX(gVarCreateLocalMsg.b()) ? 32 : 0;
            }
            String str = gVarCreateLocalMsg.f53566b + ": " + gVarCreateLocalMsg.f53565a;
            L.d(TAG, "packet.length() == " + str.length());
            if (str.length() > 40) {
                str = getSubString(str, 40) + "..";
            }
            L.d(TAG, "packet ===   " + str);
            new n3.b(i7, str);
        }
    }

    public void sendMsgToView(StatusBarNotification statusBarNotification) {
        EventBus.getDefault().post(new g2.a(1701, createLocalMsg(statusBarNotification)));
    }
}
