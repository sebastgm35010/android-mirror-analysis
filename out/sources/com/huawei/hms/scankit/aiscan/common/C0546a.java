package com.huawei.hms.scankit.aiscan.common;

/* JADX INFO: renamed from: com.huawei.hms.scankit.aiscan.common.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C0546a extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final boolean f43686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final StackTraceElement[] f43687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C0546a f43688c;

    static {
        f43686a = System.getProperty("surefire.test.class.path") != null;
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[0];
        f43687b = stackTraceElementArr;
        C0546a c0546a = new C0546a();
        f43688c = c0546a;
        c0546a.setStackTrace(stackTraceElementArr);
    }

    private C0546a() {
    }

    public static C0546a a() {
        return f43686a ? new C0546a() : f43688c;
    }

    private C0546a(String str) {
        super(str);
    }

    public static C0546a a(String str) {
        return new C0546a(str);
    }
}
