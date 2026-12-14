package com.huawei.hms.common.util;

import android.annotation.SuppressLint;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.google.maps.android.BuildConfig;
import java.io.IOException;
import java.util.Arrays;
import java.util.IllegalFormatException;
import java.util.Locale;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
public class Logger {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f43090a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f43091b = "Logger";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f43092c = "|";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f43093d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f43094e = 20;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f43095f = "dynamic-api_";

    static class a extends Throwable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f43096b = 7129050843360571879L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f43097a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Throwable f43098c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Throwable f43099d;

        private a(Throwable th) {
            this.f43099d = th;
        }

        @Override // java.lang.Throwable
        public final Throwable getCause() {
            Throwable th = this.f43098c;
            if (th == this) {
                return null;
            }
            return th;
        }

        @Override // java.lang.Throwable
        public final String getMessage() {
            return this.f43097a;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            Throwable th = this.f43099d;
            if (th == null) {
                return "";
            }
            String name = th.getClass().getName();
            if (this.f43097a == null) {
                return name;
            }
            String str = name + ": ";
            if (this.f43097a.startsWith(str)) {
                return this.f43097a;
            }
            return str + this.f43097a;
        }

        /* synthetic */ a(Throwable th, byte b7) {
            this(th);
        }

        private void a(String str) {
            this.f43097a = str;
        }

        private void a(Throwable th) {
            this.f43098c = th;
        }
    }

    private static int a(int i7, String str, String str2) {
        return Log.println(i7, a(str), a(str2, 7));
    }

    public static String anonymizeMessage(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        char[] charArray = str.toCharArray();
        for (int i7 = 0; i7 < charArray.length; i7++) {
            if (i7 % 2 == 1) {
                charArray[i7] = '*';
            }
        }
        return new String(charArray);
    }

    @SuppressLint({"LogTagMismatch"})
    public static void d(String str, Object obj) {
        println(3, str, obj);
    }

    public static void e(String str, Object obj) {
        println(6, str, obj);
    }

    public static String format(String str, Object... objArr) {
        return str == null ? "" : String.format(Locale.ROOT, str, objArr);
    }

    @SuppressLint({"LogTagMismatch"})
    public static void i(String str, Object obj) {
        println(4, str, obj);
    }

    public static boolean isLoggable(int i7) {
        return Log.isLoggable(f43095f, i7);
    }

    public static void println(int i7, String str, Object obj) {
        if (i7 >= 3 && isLoggable(i7)) {
            a(i7, str, obj == null ? BuildConfig.TRAVIS : obj.toString());
        }
    }

    public static void v(String str, Object obj) {
        println(2, str, obj);
    }

    public static void w(String str, Object obj) {
        println(5, str, obj);
    }

    private static String a(int i7) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace.length <= i7) {
            return "";
        }
        StackTraceElement stackTraceElement = stackTrace[i7];
        return Process.myPid() + "-" + Process.myTid() + f43092c + stackTraceElement.getFileName() + f43092c + stackTraceElement.getClassName() + f43092c + stackTraceElement.getMethodName() + f43092c + stackTraceElement.getLineNumber();
    }

    @SuppressLint({"LogTagMismatch"})
    public static void d(String str, String str2, Object... objArr) {
        println(3, str, str2, objArr);
    }

    public static void e(String str, String str2, Throwable th) {
        Log.e(a(str), a(str2, 5), a(th));
    }

    @SuppressLint({"LogTagMismatch"})
    public static void i(String str, String str2, Object... objArr) {
        println(4, str, str2, objArr);
    }

    public static void println(int i7, String str, String str2, Object... objArr) {
        if (i7 < 3) {
            return;
        }
        if (str2 == null) {
            Log.w(f43091b, "format is null, not log");
            return;
        }
        try {
            if (isLoggable(i7)) {
                a(i7, str, format(str2, objArr));
            }
        } catch (IllegalFormatException e7) {
            w(f43091b, "log format error".concat(str2), e7);
        }
    }

    public static void v(String str, String str2, Object... objArr) {
        println(2, str, str2, objArr);
    }

    public static void w(String str, String str2, Throwable th) {
        Log.w(a(str), a(str2, 5), a(th));
    }

    private static String a(String str) {
        return f43095f.concat(String.valueOf(str));
    }

    public static void e(String str, String str2, Object... objArr) {
        println(6, str, str2, objArr);
    }

    public static void w(String str, String str2, Object... objArr) {
        println(5, str, str2, objArr);
    }

    private static String a(String str, int i7) {
        if (TextUtils.isEmpty(str)) {
            return a(i7);
        }
        return a(i7) + f43092c + str;
    }

    private static Throwable a(Throwable th) {
        if (isLoggable(3)) {
            return th;
        }
        if (th == null) {
            return null;
        }
        int i7 = ((th instanceof IOException) || (th instanceof JSONException)) ? 8 : 20;
        byte b7 = 0;
        a aVar = new a(th, b7);
        StackTraceElement[] stackTrace = aVar.getStackTrace();
        if (stackTrace.length > i7) {
            aVar.setStackTrace((StackTraceElement[]) Arrays.copyOf(stackTrace, i7));
        } else {
            aVar.setStackTrace(stackTrace);
        }
        aVar.f43097a = anonymizeMessage(th.getMessage());
        Throwable cause = th.getCause();
        a aVar2 = aVar;
        while (cause != null) {
            a aVar3 = new a(cause, b7);
            aVar3.f43097a = anonymizeMessage(cause.getMessage());
            aVar2.f43098c = aVar3;
            cause = cause.getCause();
            aVar2 = aVar3;
        }
        return aVar;
    }
}
