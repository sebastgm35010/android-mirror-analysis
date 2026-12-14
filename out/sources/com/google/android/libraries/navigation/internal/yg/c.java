package com.google.android.libraries.navigation.internal.yg;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f40346a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f40347e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f40348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f40349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f40350d;

    static {
        long jCharAt = 0;
        for (int i7 = 0; i7 < 7; i7++) {
            jCharAt |= (((long) i7) + 1) << ((int) (((long) (" #(+,-0".charAt(i7) - ' ')) * 3));
        }
        f40347e = jCharAt;
        f40346a = new c(0, -1, -1);
    }

    public c(int i7, int i8, int i9) {
        this.f40348b = i7;
        this.f40349c = i8;
        this.f40350d = i9;
    }

    public static int a(char c7) {
        return ((int) ((f40347e >>> ((c7 - ' ') * 3)) & 7)) - 1;
    }

    public static int b(String str, int i7, int i8) throws com.google.android.libraries.navigation.internal.yl.e {
        if (i7 == i8) {
            throw com.google.android.libraries.navigation.internal.yl.e.a("missing precision", str, i7 - 1);
        }
        int i9 = 0;
        for (int i10 = i7; i10 < i8; i10++) {
            char cCharAt = (char) (str.charAt(i10) - '0');
            if (cCharAt >= '\n') {
                throw com.google.android.libraries.navigation.internal.yl.e.a("invalid precision character", str, i10);
            }
            i9 = (i9 * 10) + cCharAt;
            if (i9 > 999999) {
                throw com.google.android.libraries.navigation.internal.yl.e.b("precision too large", str, i7, i8);
            }
        }
        if (i9 != 0) {
            return i9;
        }
        if (i8 == i7 + 1) {
            return 0;
        }
        throw com.google.android.libraries.navigation.internal.yl.e.b("invalid precision", str, i7, i8);
    }

    public final boolean c() {
        return this == f40346a;
    }

    public final boolean d() {
        return (this.f40348b & 128) != 0;
    }

    public final boolean e(int i7, boolean z6) {
        int i8;
        if (c()) {
            return true;
        }
        int i9 = this.f40348b;
        if (((~i7) & i9) != 0) {
            return false;
        }
        if (z6 || this.f40350d == -1) {
            return ((i9 & 9) == 9 || (i8 = i9 & 96) == 96 || (i8 != 0 && this.f40349c == -1)) ? false : true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (cVar.f40348b == this.f40348b && cVar.f40349c == this.f40349c && cVar.f40350d == this.f40350d) {
                return true;
            }
        }
        return false;
    }

    public final void f(StringBuilder sb) {
        if (c()) {
            return;
        }
        int i7 = this.f40348b;
        int i8 = 0;
        while (true) {
            int i9 = i7 & (-129);
            int i10 = 1 << i8;
            if (i10 > i9) {
                break;
            }
            if ((i9 & i10) != 0) {
                sb.append(" #(+,-0".charAt(i8));
            }
            i8++;
        }
        int i11 = this.f40349c;
        if (i11 != -1) {
            sb.append(i11);
        }
        if (this.f40350d != -1) {
            sb.append('.');
            sb.append(this.f40350d);
        }
    }

    public final int hashCode() {
        return (((this.f40348b * 31) + this.f40349c) * 31) + this.f40350d;
    }
}
