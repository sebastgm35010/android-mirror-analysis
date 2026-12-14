package com.google.android.libraries.navigation.internal.aer;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public final class aj {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicLong f18332b = new AtomicLong();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f18333a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f18334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f18335d;

    public aj(String str, String str2, long j7) {
        com.google.android.libraries.navigation.internal.ya.ar.r(str, "typeName");
        com.google.android.libraries.navigation.internal.ya.ar.b(!str.isEmpty(), "empty type");
        this.f18334c = str;
        this.f18335d = str2;
        this.f18333a = j7;
    }

    public static aj a(Class cls, String str) {
        com.google.android.libraries.navigation.internal.ya.ar.r(cls, "type");
        String simpleName = cls.getSimpleName();
        if (simpleName.isEmpty()) {
            simpleName = cls.getName().substring(cls.getPackage().getName().length() + 1);
        }
        return b(simpleName, str);
    }

    public static aj b(String str, String str2) {
        return new aj(str, str2, f18332b.incrementAndGet());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f18334c + "<" + this.f18333a + ">");
        if (this.f18335d != null) {
            sb.append(": (");
            sb.append(this.f18335d);
            sb.append(')');
        }
        return sb.toString();
    }
}
