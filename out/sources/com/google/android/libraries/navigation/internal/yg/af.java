package com.google.android.libraries.navigation.internal.yg;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes4.dex */
final class af {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ah f40319a = a(ah.f40323d);

    private static ah a(String[] strArr) {
        com.google.android.libraries.navigation.internal.yh.d dVar;
        try {
            dVar = com.google.android.libraries.navigation.internal.yh.e.f40389a;
        } catch (NoClassDefFoundError unused) {
            dVar = null;
        }
        if (dVar != null) {
            return dVar;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            try {
                return (ah) Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (Throwable th) {
                th = th;
                if (th instanceof InvocationTargetException) {
                    th = th.getCause();
                }
                sb.append('\n');
                sb.append(str);
                sb.append(": ");
                sb.append(th);
            }
        }
        throw new IllegalStateException(sb.insert(0, "No logging platforms found:").toString());
    }
}
