package net.easyconn.carman.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.List;
import net.easyconn.carman.bridge.BuildConfigBridge;

/* JADX INFO: loaded from: classes8.dex */
public class ChannelUtil {
    private static final List<String> CHANNEL_WULING = Arrays.asList("32802", "32803", "32804", "33803", "32807", "30311", "2807", "2812", "2814");
    public static final String FORD = "43501";
    public static final String FORD03 = "43503";
    public static final String FORD04 = "43504";
    public static final String FORD05 = "43505";
    public static final String FORD06 = "43506";
    public static final String HYTY126 = "99126";
    public static final String HYTY136 = "99136";
    public static final String JSBD28 = "29128";
    public static final String JSBD30 = "29130";
    public static final String JSBD31 = "29131";
    public static final String JSBD45 = "29145";
    public static final String JSBD49 = "29149";
    public static final String NJFORD01 = "47501";
    public static final String SHLK01 = "47601";
    public static final String XF06 = "16206";
    public static final String YXWL14 = "23714";

    @Nullable
    private static String mBuildChannel;

    @Nullable
    private static String mLinkChannel;

    public static boolean JSBD45Channel(String str) {
        return JSBD45.equals(str);
    }

    public static boolean JSBD49Channel(String str) {
        return JSBD49.equals(str);
    }

    public static void clearCacheLinkChannel() {
        mLinkChannel = null;
    }

    public static String getBuildChannel(Context context) {
        String buildChannelBySp = getBuildChannelBySp(context);
        if (buildChannelBySp.length() != 0 && !"Unknown".equalsIgnoreCase(buildChannelBySp)) {
            return buildChannelBySp;
        }
        String metaDataChannel = getMetaDataChannel(context);
        setBuildChannel(context, metaDataChannel);
        return metaDataChannel;
    }

    @NonNull
    private static String getBuildChannelBySp(@Nullable Context context) {
        return context != null ? context.getSharedPreferences(SpUtil.CHANEL_FILE, 0).getString("chanel", "") : "";
    }

    @Nullable
    public static String getCachedChannel() {
        String str = mBuildChannel;
        if (str != null && !str.isEmpty()) {
            return mBuildChannel;
        }
        String buildChannel = getBuildChannel(net.easyconn.carman.common.base.x.a());
        mBuildChannel = buildChannel;
        return buildChannel;
    }

    @NonNull
    public static String getCachedLinkChannel() {
        String str = mLinkChannel;
        if (str != null && !str.isEmpty()) {
            return mLinkChannel;
        }
        String linkChannel = getLinkChannel(net.easyconn.carman.common.base.x.a());
        mLinkChannel = linkChannel;
        if (linkChannel == null || linkChannel.isEmpty()) {
            mLinkChannel = getCachedChannel();
        }
        if (mLinkChannel == null) {
            mLinkChannel = "";
        }
        return mLinkChannel;
    }

    public static String getLinkChannel(@NonNull Context context) {
        String string = context.getSharedPreferences(SpUtil.CHANEL_FILE, 0).getString("LinkChannel", "");
        if (TextUtils.isEmpty(string)) {
            if (BuildConfigBridge.getImpl().isNeutral()) {
                return "neutral";
            }
            if (BuildConfigBridge.getImpl().isFord()) {
                return "ford";
            }
            if (!SpUtil.getBoolean(context, "HAS_CHANNEL", true)) {
                String buildChannelBySp = getBuildChannelBySp(context);
                if (tryParseInt(buildChannelBySp)) {
                    return buildChannelBySp;
                }
            }
        }
        return string;
    }

    private static synchronized String getMetaDataChannel(@Nullable Context context) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        String string = null;
        if (context == null) {
            return null;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (bundle = (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)).metaData) != null && bundle.containsKey("UMENG_CHANNEL")) {
                string = applicationInfo.metaData.getString("UMENG_CHANNEL");
            }
        } catch (PackageManager.NameNotFoundException e7) {
            e7.printStackTrace();
            net.easyconn.carman.k.a(e7);
        }
        return string;
    }

    public static boolean initLinkChannel(Context context, String str) {
        L.v("ChannelUtil", "initLinkChannel() linkChannel: " + str);
        if (str == null || str.length() <= 0) {
            return false;
        }
        try {
            if (Integer.parseInt(str) < 0) {
                return false;
            }
            setLinkChannel(context, str);
            clearCacheLinkChannel();
            return true;
        } catch (Exception unused) {
            L.e("ChannelUtil", "convert linkChannel error linkChannel: " + str);
            return false;
        }
    }

    public static boolean isAHJH01Channel() {
        return "4826".equals(getLinkChannel(net.easyconn.carman.common.base.x.a()));
    }

    public static boolean isAHJH03Channel() {
        return "43001".equals(getLinkChannel(net.easyconn.carman.common.base.x.a()));
    }

    public static boolean isAPFU02Channel(@NonNull Context context) {
        return isAPFU02Channel(getLinkChannel(context));
    }

    public static boolean isAPFUChannel(@NonNull Context context) {
        return "31701".equalsIgnoreCase(getLinkChannel(context));
    }

    public static boolean isCAFTP2PChannel(Context context) {
        String linkChannel = getLinkChannel(context);
        return HYTY126.equals(linkChannel) || HYTY136.equals(linkChannel) || FORD05.equals(linkChannel) || FORD06.equals(linkChannel);
    }

    public static boolean isForceMusicToBluetooth(@NonNull Context context) {
        return "33802".equalsIgnoreCase(getLinkChannel(context)) || "1918".equalsIgnoreCase(getLinkChannel(context));
    }

    public static boolean isForceTTSToBluetooth(@NonNull Context context) {
        return "4711".equalsIgnoreCase(getLinkChannel(context));
    }

    public static boolean isFordChannel(String str) {
        return FORD.equals(str) || FORD03.equals(str) || NJFORD01.equals(str) || FORD04.equals(str) || FORD05.equals(str) || FORD06.equals(str);
    }

    public static boolean isGWM05Channel() {
        return "38601".equals(getLinkChannel(net.easyconn.carman.common.base.x.a()));
    }

    public static boolean isHYTY126Channel(String str) {
        return HYTY126.equals(str) || HYTY136.equals(str);
    }

    public static boolean isJSBD28Channel() {
        return JSBD28.equals(getLinkChannel(net.easyconn.carman.common.base.x.a()));
    }

    public static boolean isJSBD30Channel() {
        return JSBD30.equals(getLinkChannel(net.easyconn.carman.common.base.x.a()));
    }

    public static boolean isJieDaChannel(@NonNull Context context) {
        return isJieDaChannel(getLinkChannel(context));
    }

    public static boolean isLinked(Context context) {
        String linkChannel = getLinkChannel(context);
        try {
            Integer.parseInt(linkChannel);
            return true;
        } catch (Exception unused) {
            L.e("ChannelUtil", "not linked before channel = " + linkChannel);
            return false;
        }
    }

    public static boolean isQQMusicEnable(Context context) {
        return SpUtil.getBoolean(context, "KEY_MUSIC_IS_ENABLE_BY_EC", false) ? SpUtil.getBoolean(context, "KEY_QQ_MUSIC_IS_ENABLE_BY_EC", true) : !isAPFUChannel(context);
    }

    public static boolean isSHLK01Channel(String str) {
        return SHLK01.equals(str);
    }

    public static boolean isWLChannel(@NonNull Context context) {
        return isWLChannel(getLinkChannel(context));
    }

    public static boolean isXG28Channel() {
        return "4728".equals(getLinkChannel(net.easyconn.carman.common.base.x.a()));
    }

    public static boolean isYF08Channel() {
        return "5607".equals(getLinkChannel(net.easyconn.carman.common.base.x.a()));
    }

    public static boolean isYQHQ02Channel() {
        return "43201".equals(getLinkChannel(net.easyconn.carman.common.base.x.a()));
    }

    private static void setBuildChannel(@Nullable Context context, String str) {
        if (context != null) {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(SpUtil.CHANEL_FILE, 0).edit();
            editorEdit.putString("chanel", str);
            editorEdit.apply();
        }
    }

    public static void setLinkChannel(@NonNull Context context, String str) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(SpUtil.CHANEL_FILE, 0).edit();
        editorEdit.putString("LinkChannel", str);
        editorEdit.apply();
    }

    private static boolean tryParseInt(String str) {
        try {
            return !TextUtils.isEmpty(str) && Integer.parseInt(str) > 0;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean isAHJH01Channel(@NonNull Context context) {
        return "4826".equals(getLinkChannel(context));
    }

    public static boolean isAHJH03Channel(@NonNull Context context) {
        return "43001".equals(getLinkChannel(context));
    }

    public static boolean isAPFU02Channel(String str) {
        return "31702".equals(str);
    }

    public static boolean isJSBD28Channel(@NonNull Context context) {
        return JSBD28.equals(getLinkChannel(context));
    }

    public static boolean isJSBD30Channel(@NonNull Context context) {
        return JSBD30.equals(getLinkChannel(context));
    }

    public static boolean isJieDaChannel(String str) {
        return "32809".equals(str);
    }

    public static boolean isWLChannel(String str) {
        return CHANNEL_WULING.contains(str);
    }

    public static boolean isFordChannel(Context context) {
        return isFordChannel(getLinkChannel(context));
    }
}
