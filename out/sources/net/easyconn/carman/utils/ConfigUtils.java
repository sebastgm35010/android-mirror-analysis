package net.easyconn.carman.utils;

import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class ConfigUtils {

    @Nullable
    private static ConfigUtils sInstance;

    @Nullable
    private String buildFlavor = "";

    @Nullable
    private String gitHash = "";

    @Nullable
    private int version_code = -1;

    @Nullable
    private String appId = "";

    @Nullable
    private boolean has_channel = false;

    @Nullable
    private boolean is_change_pkgname = false;

    @Nullable
    private boolean is_gongce = false;

    @Nullable
    private boolean enable_speech = false;

    public static synchronized ConfigUtils getInstance() {
        try {
            if (sInstance == null) {
                synchronized (ConfigUtils.class) {
                    try {
                        if (sInstance == null) {
                            sInstance = new ConfigUtils();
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

    public boolean enable_speech() {
        return this.enable_speech;
    }

    @Nullable
    public String getAppId() {
        return this.appId;
    }

    @Nullable
    public String getBuildFlavor() {
        return this.buildFlavor;
    }

    @Nullable
    public String getGitHash() {
        return this.gitHash;
    }

    public int getVersion_code() {
        return this.version_code;
    }

    public boolean has_channel() {
        return this.has_channel;
    }

    public void init(@Nullable String str, @Nullable String str2, int i7, @Nullable String str3, boolean z6, boolean z7, boolean z8, boolean z9) {
        this.buildFlavor = str;
        this.gitHash = str2;
        this.version_code = i7;
        this.appId = str3;
        this.has_channel = z6;
        this.is_change_pkgname = z7;
        this.is_gongce = z8;
        this.enable_speech = z9;
    }

    public boolean isEasyRide() {
        return TextUtils.equals("_motoEasyride", getBuildFlavor());
    }

    public boolean isFull() {
        return TextUtils.equals("_Full", getBuildFlavor());
    }

    public boolean isMoto() {
        return TextUtils.equals("_moto", getBuildFlavor());
    }

    public boolean is_change_pkgname() {
        return this.is_change_pkgname;
    }

    public boolean is_gongce() {
        return this.is_gongce;
    }
}
