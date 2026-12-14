package com.umeng.commonsdk.config;

import android.content.Context;
import android.util.Pair;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class FieldManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f46724a = "cfgfd";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f46725b = b.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f46726c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Object f46727d = new Object();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final FieldManager f46728a = new FieldManager();

        private a() {
        }
    }

    public static FieldManager a() {
        return a.f46728a;
    }

    public static boolean allow(String str) {
        synchronized (f46727d) {
            try {
                if (!f46726c) {
                    return false;
                }
                return b.a(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean b() {
        boolean z6;
        synchronized (f46727d) {
            z6 = f46726c;
        }
        return z6;
    }

    private FieldManager() {
    }

    public void a(Context context) {
        String str;
        String str2 = "1001@3749699455,2130669566,262139,1983";
        String[] strArr = {d.a.class.getName(), d.b.class.getName(), d.c.class.getName(), d.EnumC0192d.class.getName()};
        String strImprintProperty = UMEnvelopeBuild.imprintProperty(context, "cfgfd", "1001@3749699455,2130669566,262139,1983");
        synchronized (f46727d) {
            try {
                Pair<Long, String> pairA = a(strImprintProperty);
                if (((Long) pairA.first).longValue() > 1000 && (str = (String) pairA.second) != null && str.length() > 0) {
                    str2 = str;
                }
                String[] strArrSplit = str2.split(",");
                int length = strArrSplit.length;
                if (length > 0) {
                    ArrayList arrayList = new ArrayList();
                    g gVar = new g();
                    for (int i7 = 0; i7 < length; i7++) {
                        arrayList.add(gVar);
                        ((e) arrayList.get(i7)).a(strArrSplit[i7], f46725b, d.b(strArr[i7]));
                    }
                }
                f46726c = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(Context context, String str) {
        String str2;
        String str3 = "1001@3749699455,2130669566,262139,1983";
        String[] strArr = {d.a.class.getName(), d.b.class.getName(), d.c.class.getName(), d.EnumC0192d.class.getName()};
        synchronized (f46727d) {
            try {
                f46725b.a();
                if (str != null) {
                    Pair<Long, String> pairA = a(str);
                    if (((Long) pairA.first).longValue() > 1000 && (str2 = (String) pairA.second) != null && str2.length() > 0) {
                        str3 = str2;
                    }
                }
                String[] strArrSplit = str3.split(",");
                int length = strArrSplit.length;
                if (length > 0) {
                    ArrayList arrayList = new ArrayList();
                    g gVar = new g();
                    for (int i7 = 0; i7 < length; i7++) {
                        arrayList.add(gVar);
                        ((e) arrayList.get(i7)).a(strArrSplit[i7], f46725b, d.b(strArr[i7]));
                    }
                }
                f46726c = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static Pair<Long, String> a(String str) {
        Pair<Long, String> pair = new Pair<>(-1L, null);
        if (str != null && str.length() >= 2) {
            String[] strArrSplit = str.split("@");
            if (strArrSplit.length < 2) {
                return pair;
            }
            try {
                long j7 = Long.parseLong(strArrSplit[0]);
                return new Pair<>(Long.valueOf(j7), strArrSplit[1]);
            } catch (Throwable unused) {
            }
        }
        return pair;
    }
}
