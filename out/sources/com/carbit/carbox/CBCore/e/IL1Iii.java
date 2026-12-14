package com.carbit.carbox.CBCore.e;

import android.content.ComponentName;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class IL1Iii {

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static final List<String> f238O8oO888;

    /* JADX INFO: renamed from: 〇Ooo, reason: contains not printable characters */
    public static final List<String> f239Ooo;

    static {
        ArrayList arrayList = new ArrayList();
        f238O8oO888 = arrayList;
        f239Ooo = new ArrayList();
        arrayList.add("android");
        arrayList.add("com.google.android.webview");
        arrayList.add("com.google.android.webview.dev");
        arrayList.add("com.google.android.webview.beta");
        arrayList.add("com.google.android.webview.canary");
        arrayList.add("com.android.webview");
        arrayList.add("com.android.camera");
        arrayList.add("com.android.talkback");
        arrayList.add("com.android.packageinstaller");
        arrayList.add("com.google.android.inputmethod.latin");
        arrayList.add("com.huawei.webview");
        arrayList.add("com.miui.contentcatcher");
        arrayList.add("com.miui.catcherpatch");
        arrayList.add("com.coloros.safecenter");
        arrayList.add("com.samsung.android.svoiceime");
        arrayList.add("com.sec.android.inputmethod");
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static List<String> m166O8oO888() {
        return f239Ooo;
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static boolean m167O8oO888(ComponentName componentName) {
        return componentName != null && m168O8oO888(componentName.getPackageName());
    }

    /* JADX INFO: renamed from: O8〇oO8〇88, reason: contains not printable characters */
    public static boolean m168O8oO888(String str) {
        return f238O8oO888.contains(str);
    }
}
