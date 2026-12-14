package com.umeng.analytics.pro;

import android.util.Log;

/* JADX INFO: loaded from: classes7.dex */
public class bb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f46018a = "OpenId";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f46019b = false;

    public static void a(boolean z6) {
        Log.d(f46018a, "setDebug:" + z6);
        f46019b = z6;
    }

    public static void b(String str, Object... objArr) {
        if (f46019b) {
            Log.i(f46018a, e(str, objArr));
        }
    }

    public static void c(String str, Object... objArr) {
        if (f46019b) {
            Log.w(f46018a, e(str, objArr));
        }
    }

    public static void d(String str, Object... objArr) {
        if (f46019b) {
            Log.e(f46018a, e(str, objArr));
        }
    }

    private static String e(String str, Object... objArr) {
        if (str == null && objArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Object[] objArr2 = new Object[1];
        if (str == null) {
            str = "-";
        }
        int i7 = 0;
        objArr2[0] = str;
        sb.append(String.format("[%s] ", objArr2));
        if (objArr != null) {
            int length = objArr.length;
            while (true) {
                int i8 = i7 + 1;
                if (i8 >= objArr.length) {
                    break;
                }
                sb.append(a(objArr[i7], objArr[i8]));
                if (i8 < length - 1) {
                    sb.append(",");
                }
                i7 += 2;
            }
            if (i7 == objArr.length - 1) {
                sb.append(objArr[i7]);
            }
        }
        return sb.toString();
    }

    public static void a(String str, Object... objArr) {
        if (f46019b) {
            Log.d(f46018a, e(str, objArr));
        }
    }

    private static String a(Object obj, Object obj2) {
        Object[] objArr = new Object[2];
        if (obj == null) {
            obj = "";
        }
        objArr[0] = obj;
        if (obj2 == null) {
            obj2 = "";
        }
        objArr[1] = obj2;
        return String.format("%s:%s", objArr);
    }
}
