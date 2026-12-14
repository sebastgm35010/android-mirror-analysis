package com.google.android.libraries.navigation.internal.io;

import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f26643a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Charset f26644b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f26645c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static j[] f26646d = new j[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final StringBuilder f26647e = new StringBuilder();

    public static synchronized void a(String str, String str2) {
        b(str, str2);
    }

    public static synchronized void b(String str, String str2) {
        try {
            if (str2 == null) {
                if (f26645c.remove(str) == null) {
                }
                Map map = f26645c;
                f26646d = (j[]) map.values().toArray(new j[map.size()]);
                c();
            }
            Map map2 = f26645c;
            j jVar = (j) map2.get(str);
            if (jVar == null || !jVar.f26642b.equals(str2)) {
                map2.put(str, new j(str, str2));
                Map map3 = f26645c;
                f26646d = (j[]) map3.values().toArray(new j[map3.size()]);
                c();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private static synchronized void c() {
        f26647e.setLength(0);
        for (j jVar : f26646d) {
            StringBuilder sb = f26647e;
            sb.append("{");
            sb.append(jVar.f26641a);
            sb.append(": ");
            sb.append(jVar.f26642b);
            sb.append("} ");
        }
    }
}
