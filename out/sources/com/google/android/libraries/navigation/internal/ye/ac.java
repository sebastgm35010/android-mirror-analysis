package com.google.android.libraries.navigation.internal.ye;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f40244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f40245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f40246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f40247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Class f40248e;

    protected ac(String str, Class cls, boolean z6) {
        this(str, cls, z6, true);
    }

    public void a(Iterator it, ab abVar) {
        while (it.hasNext()) {
            b(it.next(), abVar);
        }
    }

    public void b(Object obj, ab abVar) {
        abVar.a(this.f40244a, obj);
    }

    public final Object c(Object obj) {
        return this.f40248e.cast(obj);
    }

    public final String toString() {
        Class cls = this.f40248e;
        return getClass().getName() + "/" + this.f40244a + "[" + cls.getName() + "]";
    }

    public ac(String str, Class cls, boolean z6, boolean z7) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("identifier must not be empty");
        }
        if (!com.google.android.libraries.navigation.internal.ym.b.b(str.charAt(0))) {
            throw new IllegalArgumentException("identifier must start with an ASCII letter: ".concat(str));
        }
        for (int i7 = 1; i7 < str.length(); i7++) {
            char cCharAt = str.charAt(i7);
            if (!com.google.android.libraries.navigation.internal.ym.b.b(cCharAt) && ((cCharAt < '0' || cCharAt > '9') && cCharAt != '_')) {
                throw new IllegalArgumentException("identifier must contain only ASCII letters, digits or underscore: ".concat(str));
            }
        }
        this.f40244a = str;
        this.f40248e = cls;
        this.f40245b = z6;
        this.f40246c = z7;
        int iIdentityHashCode = System.identityHashCode(this);
        long j7 = 0;
        for (int i8 = 0; i8 < 5; i8++) {
            j7 |= 1 << (iIdentityHashCode & 63);
            iIdentityHashCode >>>= 6;
        }
        this.f40247d = j7;
    }
}
