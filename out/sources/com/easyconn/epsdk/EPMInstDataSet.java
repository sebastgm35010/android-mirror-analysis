package com.easyconn.epsdk;

/* JADX INFO: loaded from: classes3.dex */
public class EPMInstDataSet {
    static {
        System.loadLibrary("EPSDK");
    }

    public static double getDouble(EPMInstDataEnum ePMInstDataEnum) {
        return native_getDouble(ePMInstDataEnum.ordinal());
    }

    public static int getInt(EPMInstDataEnum ePMInstDataEnum) {
        return native_getInt(ePMInstDataEnum.ordinal());
    }

    public static long getLong(EPMInstDataEnum ePMInstDataEnum) {
        return native_getLong(ePMInstDataEnum.ordinal());
    }

    public static String getString(EPMInstDataEnum ePMInstDataEnum) {
        return native_getString(ePMInstDataEnum.ordinal());
    }

    private static native double native_getDouble(int i7);

    private static native int native_getInt(int i7);

    private static native long native_getLong(int i7);

    private static native String native_getString(int i7);
}
