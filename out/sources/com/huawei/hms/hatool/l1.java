package com.huawei.hms.hatool;

import android.content.Context;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes5.dex */
public abstract class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static j1 f43439a;

    public static synchronized j1 a() {
        try {
            if (f43439a == null) {
                f43439a = o1.c().b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f43439a;
    }

    public static boolean b() {
        return o1.c().a();
    }

    public static void c() {
        if (a() == null || !w0.b().a()) {
            return;
        }
        f43439a.a(-1);
    }

    public static void a(int i7, String str, LinkedHashMap<String, String> linkedHashMap) {
        if (a() == null || !w0.b().a()) {
            return;
        }
        if (i7 == 1 || i7 == 0) {
            f43439a.a(i7, str, linkedHashMap);
            return;
        }
        y.d("hmsSdk", "Data type no longer collects range.type: " + i7);
    }

    @Deprecated
    public static void a(Context context, String str, String str2) {
        if (a() != null) {
            f43439a.a(context, str, str2);
        }
    }
}
