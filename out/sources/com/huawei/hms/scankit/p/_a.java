package com.huawei.hms.scankit.p;

import java.util.Stack;

/* JADX INFO: loaded from: classes5.dex */
public class _a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f44290a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f44291b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f44292c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f44293d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static float f44294e = -1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f44295f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f44296g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f44297h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f44298i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static boolean f44299j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static boolean f44300k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static boolean f44301l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static boolean f44302m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static boolean f44303n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static boolean f44304o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f44305p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static boolean f44306q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static boolean[] f44307r = new boolean[8];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static Stack<Integer> f44308s = new Stack<>();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static boolean f44309t = true;

    public static void a() {
        f44293d = false;
        f44294e = -1.0f;
        f44295f = 0;
        f44301l = false;
        f44302m = false;
        f44303n = false;
        f44305p = false;
        f44298i = false;
        f44299j = false;
        f44300k = false;
        f44304o = false;
        f44307r = new boolean[8];
        f44308s = new Stack<>();
        f44309t = true;
    }

    public static void a(int i7) {
        if (i7 % 2 == 1) {
            f44301l = true;
        }
        if (i7 % 3 == 2) {
            f44302m = true;
        }
        if (i7 % 5 == 4) {
            f44303n = true;
        }
    }

    public static void a(com.huawei.hms.scankit.E e7) {
        a();
        boolean z6 = e7.f43595e;
        f44292c = z6;
        f44309t = e7.f43597g;
        if (!z6) {
            a(e7.f43596f);
        } else {
            a(1);
        }
    }
}
