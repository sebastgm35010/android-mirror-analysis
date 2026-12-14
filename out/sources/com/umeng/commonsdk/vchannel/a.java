package com.umeng.commonsdk.vchannel;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f47201a = "https://pslog.umeng.com";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f47202b = "https://pslog.umeng.com/";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f47203c = "explog";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f47204d = "analytics";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f47205e = "ekv";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f47206f = "id";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f47207g = "ts";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f47208h = "ds";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f47209i = "pn";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static String f47210j = "";

    static {
        String str = "SUB" + System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(String.format("%0" + (32 - str.length()) + "d", 0));
        f47210j = sb.toString();
    }
}
