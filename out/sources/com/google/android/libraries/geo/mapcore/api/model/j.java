package com.google.android.libraries.geo.mapcore.api.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class j implements Serializable, Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f3754a = new j(0, 0);
    static final long serialVersionUID = 3249100930050580838L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f3756c;

    public j(long j7, long j8) {
        this.f3755b = j7;
        this.f3756c = j8;
    }

    static long c(String str) {
        return com.google.android.libraries.navigation.internal.za.p.c(str, 16);
    }

    public static j d(String str) {
        com.google.android.libraries.navigation.internal.ya.ar.q(str);
        int iIndexOf = str.indexOf(":");
        if (iIndexOf > 0) {
            com.google.android.libraries.navigation.internal.ya.ar.a(str.length() > 6 && iIndexOf > 2);
            com.google.android.libraries.navigation.internal.ya.ar.a(str.charAt(0) == '0' && str.charAt(1) == 'x');
            com.google.android.libraries.navigation.internal.ya.ar.a(str.charAt(iIndexOf + 1) == '0' && str.charAt(iIndexOf + 2) == 'x');
            return new j(c(str.substring(2, iIndexOf)), c(str.substring(iIndexOf + 3)));
        }
        int length = str.length();
        if (length != 0) {
            int i7 = str.charAt(0) != '-' ? 0 : 1;
            if (length - i7 <= 20) {
                while (i7 < length) {
                    char cCharAt = str.charAt(i7);
                    if (cCharAt >= '0' && cCharAt <= '9') {
                        i7++;
                    }
                }
                try {
                    return new j(0L, str.indexOf(45) == 0 ? Long.parseLong(str) : com.google.android.libraries.navigation.internal.za.p.b(str));
                } catch (NumberFormatException e7) {
                    throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.g(str, "malformed cdocid \"", "\""), e7);
                }
            }
        }
        throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.g(str, "malformed feature id \"", "\""));
    }

    public static j e(String str) {
        if (str == null) {
            return null;
        }
        try {
            return d(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static boolean g(long j7) {
        return j7 != 0;
    }

    public static boolean h(j jVar) {
        if (jVar == null) {
            return false;
        }
        return g(jVar.f3756c);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final int compareTo(j jVar) {
        com.google.android.libraries.navigation.internal.ya.ar.q(jVar);
        long j7 = this.f3755b;
        long j8 = jVar.f3755b;
        if (j7 < j8) {
            return -1;
        }
        if (j7 == j8) {
            return Long.compare(this.f3756c, jVar.f3756c);
        }
        return 1;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f3755b == jVar.f3755b && this.f3756c == jVar.f3756c;
    }

    public final String f() {
        return "0x" + Long.toHexString(this.f3755b) + ":0x" + Long.toHexString(this.f3756c);
    }

    public int hashCode() {
        long j7 = this.f3755b;
        long j8 = this.f3756c;
        return (int) (((j7 >>> 32) ^ (j7 ^ j8)) ^ (j8 >>> 32));
    }

    public final String toString() {
        return f();
    }
}
