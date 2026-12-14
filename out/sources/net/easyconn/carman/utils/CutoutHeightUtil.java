package net.easyconn.carman.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import android.util.TypedValue;
import androidx.constraintlayout.core.motion.utils.TypedValues;

/* JADX INFO: loaded from: classes8.dex */
class CutoutHeightUtil {
    CutoutHeightUtil() {
    }

    private static String decode(String str) {
        return Base64Encoder.decode(str);
    }

    static int getCutoutHeight(Context context) {
        String upperCase = Build.MANUFACTURER.toUpperCase();
        if (upperCase.equals(decode("7n5WrZ5O"))) {
            return getNotchSizeAtHW(context);
        }
        if (upperCase.equals(decode("H5WwHwLL"))) {
            return getNotchSizeAtOP(context);
        }
        if (upperCase.equals(decode("rJn/HwLL"))) {
            return getNotchSizeAtVI(context);
        }
        if (upperCase.equals(decode("tBnWHZvO"))) {
            return getNotchSizeAtMI(context);
        }
        if (upperCase.equals(decode("2Z02255eGwLL"))) {
            return getNotchSizeAtSX(context);
        }
        return 0;
    }

    private static int getNotchSizeAtHW(Context context) {
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass(decode("W/xCF=ovWzPn6k+oT=9kT/nBFu5m6ME87yPeTU9i6n2cu=55JYnK"));
            Object objInvoke = clsLoadClass.getMethod("getNotchSize", new Class[0]).invoke(clsLoadClass, new Object[0]);
            if (objInvoke != null) {
                return ((int[]) objInvoke)[1];
            }
        } catch (Exception e7) {
            L.e("CutoutHeightUtil", e7.getMessage());
        }
        return 0;
    }

    @SuppressLint({"PrivateApi"})
    private static int getNotchSizeAtMI(Context context) {
        String string;
        try {
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                Object objInvoke = cls.getMethod("getInt", String.class, Integer.TYPE).invoke(cls, decode("0=V8TMnv6k+8TU9i6RLL"), 0);
                string = objInvoke != null ? objInvoke.toString() : null;
            } catch (Exception e7) {
                L.e("CutoutHeightUtil", e7.getMessage());
            }
            if ("1".equalsIgnoreCase(string)) {
                int identifier = context.getResources().getIdentifier("notch_height", "dimen", "android");
                if (identifier > 0) {
                    return context.getResources().getDimensionPixelSize(identifier);
                }
                return 89;
            }
        } catch (Exception e8) {
            L.e("CutoutHeightUtil", e8.getMessage());
        }
        return 0;
    }

    private static int getNotchSizeAtOP(Context context) {
        return context.getPackageManager().hasSystemFeature(decode("W/xCF=xE0YV84=5oJy5k4k+dWUOn4Mp86Y5m4zO1TMxk0Yoc0/mL")) ? 80 : 0;
    }

    private static int getNotchSizeAtSX(Context context) {
        try {
            Resources resources = context.getResources();
            int identifier = resources.getIdentifier("config_mainBuiltInDisplayCutout", TypedValues.Custom.S_STRING, "android");
            String string = identifier > 0 ? resources.getString(identifier) : null;
            return (string == null || TextUtils.isEmpty(string)) ? 0 : 112;
        } catch (Exception e7) {
            L.e("CutoutHeightUtil", e7.getMessage());
            return 0;
        }
    }

    @SuppressLint({"PrivateApi"})
    private static int getNotchSizeAtVI(Context context) {
        Class<?> clsLoadClass;
        ClassLoader classLoader = context.getClassLoader();
        try {
            clsLoadClass = classLoader.loadClass("com.util.FtFeature");
        } catch (Exception e7) {
            L.e("CutoutHeightUtil", e7.getMessage());
            try {
                clsLoadClass = classLoader.loadClass("android.util.FtFeature");
            } catch (Exception e8) {
                L.e("CutoutHeightUtil", e8.getMessage());
                return 0;
            }
        }
        try {
            try {
                Object objInvoke = clsLoadClass.getMethod("isFeatureSupport", Integer.TYPE).invoke(clsLoadClass, 32);
                if (objInvoke == null || !((Boolean) objInvoke).booleanValue()) {
                    return 0;
                }
                return (int) TypedValue.applyDimension(1, 24.0f, context.getResources().getDisplayMetrics());
            } catch (Exception e9) {
                L.e("CutoutHeightUtil", e9.getMessage());
                return 0;
            }
        } catch (NoSuchMethodException e10) {
            L.e("CutoutHeightUtil", e10.getMessage());
            return 0;
        }
    }
}
