package com.umeng.analytics.pro;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;

/* JADX INFO: loaded from: classes7.dex */
public class bp extends bw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f46142a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f46143b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f46144c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f46145d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f46146e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f46147f = 5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f46148g = 6;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f46149h = 7;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final cu f46150j = new cu("TApplicationException");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final ck f46151k = new ck(CrashHianalyticsData.MESSAGE, (byte) 11, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final ck f46152l = new ck("type", (byte) 8, 2);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f46153m = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f46154i;

    public bp() {
        this.f46154i = 0;
    }

    public int a() {
        return this.f46154i;
    }

    public void b(cp cpVar) throws bw {
        cpVar.a(f46150j);
        if (getMessage() != null) {
            cpVar.a(f46151k);
            cpVar.a(getMessage());
            cpVar.c();
        }
        cpVar.a(f46152l);
        cpVar.a(this.f46154i);
        cpVar.c();
        cpVar.d();
        cpVar.b();
    }

    public static bp a(cp cpVar) throws bw {
        cpVar.j();
        String strZ = null;
        int iW = 0;
        while (true) {
            ck ckVarL = cpVar.l();
            byte b7 = ckVarL.f46237b;
            if (b7 == 0) {
                cpVar.k();
                return new bp(iW, strZ);
            }
            short s6 = ckVarL.f46238c;
            if (s6 != 1) {
                if (s6 != 2) {
                    cs.a(cpVar, b7);
                } else if (b7 == 8) {
                    iW = cpVar.w();
                } else {
                    cs.a(cpVar, b7);
                }
            } else if (b7 == 11) {
                strZ = cpVar.z();
            } else {
                cs.a(cpVar, b7);
            }
            cpVar.m();
        }
    }

    public bp(int i7) {
        this.f46154i = i7;
    }

    public bp(int i7, String str) {
        super(str);
        this.f46154i = i7;
    }

    public bp(String str) {
        super(str);
        this.f46154i = 0;
    }
}
