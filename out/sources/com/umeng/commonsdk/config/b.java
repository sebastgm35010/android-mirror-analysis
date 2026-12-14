package com.umeng.commonsdk.config;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<String, Boolean> f46729a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Object f46730b = new Object();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final b f46731a = new b();

        private a() {
        }
    }

    public static b b() {
        return a.f46731a;
    }

    public void a() {
        synchronized (f46730b) {
            f46729a.clear();
        }
    }

    private b() {
    }

    public static boolean a(String str) {
        if (!d.a(str)) {
            return false;
        }
        synchronized (f46730b) {
            try {
                if (!f46729a.containsKey(str)) {
                    return true;
                }
                return f46729a.get(str).booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.umeng.commonsdk.config.f
    public void a(String str, Boolean bool) {
        if (d.a(str)) {
            synchronized (f46730b) {
                try {
                    Map<String, Boolean> map = f46729a;
                    if (map != null) {
                        map.put(str, bool);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
