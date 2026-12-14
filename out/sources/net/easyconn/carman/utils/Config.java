package net.easyconn.carman.utils;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.List;
import net.easyconn.carman.bridge.BuildConfigBridge;

/* JADX INFO: loaded from: classes8.dex */
public class Config {
    private static final String TAG = "Config";

    @NonNull
    private static final String STANDARD_SDK_VERSION = f2.a.d();
    private static final Singleton<Config> SINGLETON = new Singleton<Config>() { // from class: net.easyconn.carman.utils.Config.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // net.easyconn.carman.utils.Singleton
        public Config create() {
            return new Config();
        }
    };

    @Nullable
    private static String sBuildFlavor = "";

    @Nullable
    private static String sBuildHash = "";
    private static final List<String> specialPackage = Arrays.asList("com.lxt.cfmoto", "com.lxt.cfmoto.dev", "com.cfmoto", "com.cfmoto.dev", "com.cfmoto.cfmotointernational", "com.cfmoto.zeeho");

    @NonNull
    public static Config get() {
        return SINGLETON.get();
    }

    @Nullable
    public static String getBuildFlavor() {
        return sBuildFlavor;
    }

    @Nullable
    public static String getBuildHash() {
        return sBuildHash;
    }

    @NonNull
    public static String getStandardSdkVersion() {
        return STANDARD_SDK_VERSION;
    }

    public static boolean isCfMOTO() {
        return specialPackage.contains(net.easyconn.carman.common.base.x.a().getPackageName());
    }

    public static boolean isFull() {
        return TextUtils.equals("_Full", getBuildFlavor()) || TextUtils.equals("_FullApk", getBuildFlavor());
    }

    public static boolean isMoto() {
        return "_moto".equals(getBuildFlavor());
    }

    public static boolean isMotoCustom() {
        return TextUtils.equals("_motoCustom", getBuildFlavor());
    }

    public static boolean isMotoEasyride() {
        return TextUtils.equals("_motoEasyride", getBuildFlavor());
    }

    public static boolean isMotoSeries() {
        return isMoto() || isMotoEasyride() || isMotoCustom();
    }

    public static boolean isOnlySupportMirror() {
        L.d(TAG, "isOnlySupportMirror: isOpen=true ,result=false");
        return false;
    }

    public static boolean isSdk() {
        return com.umeng.ccg.a.f46637u.equals(getBuildFlavor());
    }

    public static boolean isStandWws() {
        return "_Full".equals(getBuildFlavor());
    }

    public static boolean isStandard() {
        return isFull();
    }

    public static boolean isVM() {
        return "_vm".equals(getBuildFlavor());
    }

    public static boolean onlyStartupVmWhenShowIn() {
        isSdk();
        L.d(TAG, "onlyStartupVmWhenShowIn: true");
        return true;
    }

    public static void preInit(@NonNull Context context, @Nullable String str, @Nullable String str2) {
        sBuildFlavor = str;
        sBuildHash = str2;
        BuildConfigBridge.setEnvironmentType(f2.b.e().f());
        f2.c environment = BuildConfigBridge.getImpl().getEnvironment();
        L.init(context.getApplicationContext());
        L.setLogLevel(f2.b.e().k());
        LogUtil.enableLog(f2.b.e().B());
        L.e(TAG, String.format("environment:%s, buildFlavor:%s, buildHash:%s, logLevel:%s", environment.a(), sBuildFlavor, sBuildHash, f2.b.e().l()));
    }

    public static boolean supportCustomFloatNaviBar() {
        L.d(TAG, "supportCustomFloatNaviBar: true");
        return true;
    }

    public static boolean supportCustomNaviBar() {
        L.d(TAG, "supportCustomNaviBar: false");
        return false;
    }

    public static boolean supportCustomStartup() {
        if (isSdk()) {
            return false;
        }
        L.d(TAG, "supportCustomStartup: false");
        return false;
    }

    public static boolean supportUnInstallAppOnPhone() {
        boolean z6 = !isSdk();
        L.d(TAG, "supportUnInstallAppOnPhone: " + z6);
        return z6;
    }

    public static boolean supportVerifyADB() {
        L.d(TAG, "supportVerifyADB: false");
        return false;
    }

    public static boolean supportVirtualLauncher() {
        return true;
    }

    public static boolean supportVmMainIcon() {
        return true;
    }

    public static boolean supportVmSystemNaviBar() {
        L.d(TAG, "supportVmSystemNaviBar: false");
        return false;
    }

    public static boolean vmAppListOnlyFromWhiteList() {
        boolean zIsSdk = isSdk();
        L.d(TAG, "vmAppListOnlyFromWhiteList: " + zIsSdk);
        return zIsSdk;
    }

    public void destroy() {
    }

    @NonNull
    public f2.c getEnvironment() {
        return BuildConfigBridge.getImpl().getEnvironment();
    }

    public String getUMengAppKey() {
        return "59daeb36bbea835e2e00001a";
    }

    public boolean isOnline() {
        return BuildConfigBridge.getImpl().getEnvironment().a() == f2.d.ONLINE;
    }

    public boolean isPreOnline() {
        return BuildConfigBridge.getImpl().getEnvironment().a() == f2.d.PRE_ONLINE;
    }

    public boolean isSandbox() {
        return BuildConfigBridge.getImpl().getEnvironment().a() == f2.d.SANDBOX;
    }

    private Config() {
    }
}
