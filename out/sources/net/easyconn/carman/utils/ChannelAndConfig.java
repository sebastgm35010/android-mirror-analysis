package net.easyconn.carman.utils;

import android.content.Context;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import net.easyconn.carman.common.stats.StatsUtils;

/* JADX INFO: loaded from: classes8.dex */
public class ChannelAndConfig {
    public static final String TAG = "ChannelAndConfig";

    public static String getSystemProp(String str) throws Throwable {
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
                try {
                    String line = bufferedReader2.readLine();
                    bufferedReader2.close();
                    try {
                        bufferedReader2.close();
                    } catch (IOException e7) {
                        L.e(TAG, "Exception while closing InputStream" + e7 + "");
                    }
                    return line;
                } catch (IOException e8) {
                    e = e8;
                    bufferedReader = bufferedReader2;
                    String string = e.toString();
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e9) {
                            L.e(TAG, "Exception while closing InputStream" + e9 + "");
                        }
                    }
                    return string;
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e10) {
                            L.e(TAG, "Exception while closing InputStream" + e10 + "");
                        }
                    }
                    throw th;
                }
            } catch (IOException e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0087  */
    public static void initChannel(Context context, String str) {
        String channel = SpUtil.getChannel(context);
        SpUtil.setBuildFlavor(context, ConfigUtils.getInstance().getBuildFlavor());
        SpUtil.put(context, "HAS_CHANNEL", Boolean.valueOf(ConfigUtils.getInstance().has_channel()));
        if (ConfigUtils.getInstance().has_channel()) {
            if (TextUtils.isEmpty(channel)) {
                str = ConfigUtils.getInstance().getBuildFlavor().substring(1);
                SpUtil.setChannel(context, str);
            } else {
                str = channel;
            }
        } else if (TextUtils.isEmpty(channel)) {
            if (TextUtils.isEmpty(str)) {
                str = ConfigUtils.getInstance().getBuildFlavor().substring(1);
                SpUtil.setChannel(context, str);
            } else if (tryParseInt(str)) {
                SpUtil.setChannel(context, str);
            } else {
                str = ConfigUtils.getInstance().getBuildFlavor().substring(1);
                SpUtil.setChannel(context, str);
            }
        } else if (TextUtils.isEmpty(str) || !tryParseInt(str)) {
            str = channel;
        } else {
            SpUtil.setChannel(context, str);
        }
        setChannel(context, str);
    }

    public static boolean isSystemPropertyBigEnoughOfHuawei(String str) throws Throwable {
        String systemProp = getSystemProp("ro.product.manufacturer");
        if (systemProp == null || systemProp.equals("") || !systemProp.toUpperCase().equals("HUAWEI")) {
            return true;
        }
        String systemProp2 = getSystemProp(str);
        if (!systemProp2.contains("_")) {
            return false;
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(systemProp2.split("_")[1].split("\\.")[0]);
            sb.append(FileUtils.FILE_EXTENSION_SEPARATOR);
            sb.append(systemProp2.split("_")[1].split("\\.")[1]);
            return Float.parseFloat(sb.toString()) >= 3.1f;
        } catch (Exception e7) {
            L.i(TAG, "prop: Exception?" + e7 + "");
            return false;
        }
    }

    public static void setChannel(Context context, String str) {
        L.e(TAG, "sChannel setChannel === " + str);
        ChannelUtil.setLinkChannel(context, str);
        StatsUtils.setChannel(str);
        SpUtil.put(context, "CHANNEL", str);
    }

    public static boolean tryParseInt(String str) {
        try {
            return !TextUtils.isEmpty(str) && Integer.parseInt(str) > 0;
        } catch (NumberFormatException unused) {
            return false;
        }
    }
}
