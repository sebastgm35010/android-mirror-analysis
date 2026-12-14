package com.google.android.libraries.navigation.internal.yn;

/* JADX INFO: loaded from: classes4.dex */
public enum u {
    S2_LINEAR_PROJECTION,
    S2_TAN_PROJECTION,
    S2_QUADRATIC_PROJECTION;


    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s[] f40526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u f40527e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final t[] f40528f;

    static {
        u uVar = S2_QUADRATIC_PROJECTION;
        a aVar = b.f40497d;
        f40526d = new s[]{new s() { // from class: com.google.android.libraries.navigation.internal.yn.m
            @Override // com.google.android.libraries.navigation.internal.yn.s
            public final double a(double d7, double d8, double d9) {
                return d8 / d7;
            }

            @Override // com.google.android.libraries.navigation.internal.yn.s
            public final double b(double d7, double d8, double d9) {
                return d9 / d7;
            }
        }, new s() { // from class: com.google.android.libraries.navigation.internal.yn.n
            @Override // com.google.android.libraries.navigation.internal.yn.s
            public final double a(double d7, double d8, double d9) {
                return (-d7) / d8;
            }

            @Override // com.google.android.libraries.navigation.internal.yn.s
            public final double b(double d7, double d8, double d9) {
                return d9 / d8;
            }
        }, new s() { // from class: com.google.android.libraries.navigation.internal.yn.o
            @Override // com.google.android.libraries.navigation.internal.yn.s
            public final double a(double d7, double d8, double d9) {
                return (-d7) / d9;
            }

            @Override // com.google.android.libraries.navigation.internal.yn.s
            public final double b(double d7, double d8, double d9) {
                return (-d8) / d9;
            }
        }, new s() { // from class: com.google.android.libraries.navigation.internal.yn.p
            @Override // com.google.android.libraries.navigation.internal.yn.s
            public final double a(double d7, double d8, double d9) {
                return d9 / d7;
            }

            @Override // com.google.android.libraries.navigation.internal.yn.s
            public final double b(double d7, double d8, double d9) {
                return d8 / d7;
            }
        }, new s() { // from class: com.google.android.libraries.navigation.internal.yn.q
            @Override // com.google.android.libraries.navigation.internal.yn.s
            public final double a(double d7, double d8, double d9) {
                return d9 / d8;
            }

            @Override // com.google.android.libraries.navigation.internal.yn.s
            public final double b(double d7, double d8, double d9) {
                return (-d7) / d8;
            }
        }, new s() { // from class: com.google.android.libraries.navigation.internal.yn.r
            @Override // com.google.android.libraries.navigation.internal.yn.s
            public final double a(double d7, double d8, double d9) {
                return (-d8) / d9;
            }

            @Override // com.google.android.libraries.navigation.internal.yn.s
            public final double b(double d7, double d8, double d9) {
                return (-d7) / d9;
            }
        }};
        f40528f = new t[]{new t() { // from class: com.google.android.libraries.navigation.internal.yn.g
            @Override // com.google.android.libraries.navigation.internal.yn.t
            public final double a(double d7, double d8) {
                return 1.0d;
            }

            @Override // com.google.android.libraries.navigation.internal.yn.t
            public final double b(double d7, double d8) {
                return d7;
            }

            @Override // com.google.android.libraries.navigation.internal.yn.t
            public final double c(double d7, double d8) {
                return d8;
            }
        }, new t() { // from class: com.google.android.libraries.navigation.internal.yn.h
            @Override // com.google.android.libraries.navigation.internal.yn.t
            public final double a(double d7, double d8) {
                return -d7;
            }

            @Override // com.google.android.libraries.navigation.internal.yn.t
            public final double b(double d7, double d8) {
                return 1.0d;
            }

            @Override // com.google.android.libraries.navigation.internal.yn.t
            public final double c(double d7, double d8) {
                return d8;
            }
        }, new t() { // from class: com.google.android.libraries.navigation.internal.yn.i
            @Override // com.google.android.libraries.navigation.internal.yn.t
            public final double a(double d7, double d8) {
                return -d7;
            }

            @Override // com.google.android.libraries.navigation.internal.yn.t
            public final double b(double d7, double d8) {
                return -d8;
            }

            @Override // com.google.android.libraries.navigation.internal.yn.t
            public final double c(double d7, double d8) {
                return 1.0d;
            }
        }, new t() { // from class: com.google.android.libraries.navigation.internal.yn.j
            @Override // com.google.android.libraries.navigation.internal.yn.t
            public final double a(double d7, double d8) {
                return -1.0d;
            }

            @Override // com.google.android.libraries.navigation.internal.yn.t
            public final double b(double d7, double d8) {
                return -d8;
            }

            @Override // com.google.android.libraries.navigation.internal.yn.t
            public final double c(double d7, double d8) {
                return -d7;
            }
        }, new t() { // from class: com.google.android.libraries.navigation.internal.yn.k
            @Override // com.google.android.libraries.navigation.internal.yn.t
            public final double a(double d7, double d8) {
                return d8;
            }

            @Override // com.google.android.libraries.navigation.internal.yn.t
            public final double b(double d7, double d8) {
                return -1.0d;
            }

            @Override // com.google.android.libraries.navigation.internal.yn.t
            public final double c(double d7, double d8) {
                return -d7;
            }
        }, new t() { // from class: com.google.android.libraries.navigation.internal.yn.l
            @Override // com.google.android.libraries.navigation.internal.yn.t
            public final double a(double d7, double d8) {
                return d8;
            }

            @Override // com.google.android.libraries.navigation.internal.yn.t
            public final double b(double d7, double d8) {
                return d7;
            }

            @Override // com.google.android.libraries.navigation.internal.yn.t
            public final double c(double d7, double d8) {
                return -1.0d;
            }
        }};
        f40527e = uVar;
    }

    public static double b(long j7) {
        return j7 * 4.656612873077393E-10d;
    }

    public static int e(double d7) {
        return Math.max(0, Math.min(1073741823, (int) Math.round((d7 * 1.073741824E9d) - 0.5d)));
    }

    public static f f(int i7, double d7, double d8) {
        t tVar = f40528f[Math.min(5, i7)];
        return new f(tVar.a(d7, d8), tVar.b(d7, d8), tVar.c(d7, d8));
    }

    public final double a(int i7, int i8) {
        return c(((double) (i7 & (-i8))) * 9.313225746154785E-10d);
    }

    public final double c(double d7) {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return (d7 + d7) - 1.0d;
        }
        if (iOrdinal == 1) {
            double dTan = Math.tan((d7 * 1.5707963267948966d) - 0.7853981633974483d);
            return dTan + (1.1102230246251565E-16d * dTan);
        }
        if (iOrdinal != 2) {
            throw null;
        }
        if (d7 >= 0.5d) {
            return (((4.0d * d7) * d7) - 1.0d) * 0.3333333333333333d;
        }
        double d8 = 1.0d - d7;
        return (1.0d - ((4.0d * d8) * d8)) * 0.3333333333333333d;
    }

    public final double d(double d7) {
        int iOrdinal = ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal != 2) {
            throw null;
        }
        double d8 = 3.0d * d7;
        return d7 >= 0.0d ? Math.sqrt(d8 + 1.0d) * 0.5d : 1.0d - (Math.sqrt(1.0d - d8) * 0.5d);
    }
}
