package com.huawei.hms.scankit.p;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
abstract class Ka {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ka f44071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ka f44072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ka f44073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Ka f44074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Ka f44075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Ka f44076f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Ka f44077g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Ka f44078h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ Ka[] f44079i;

    static {
        Ca ca = new Ca("DATA_MASK_000", 0);
        f44071a = ca;
        final String str = "DATA_MASK_001";
        final int i7 = 1;
        Ka ka = new Ka(str, i7) { // from class: com.huawei.hms.scankit.p.Da
            {
                Ca ca2 = null;
            }

            @Override // com.huawei.hms.scankit.p.Ka
            boolean a(int i8, int i9) {
                return (i8 & 1) == 0;
            }
        };
        f44072b = ka;
        final String str2 = "DATA_MASK_010";
        final int i8 = 2;
        Ka ka2 = new Ka(str2, i8) { // from class: com.huawei.hms.scankit.p.Ea
            {
                Ca ca2 = null;
            }

            @Override // com.huawei.hms.scankit.p.Ka
            boolean a(int i9, int i10) {
                return i10 % 3 == 0;
            }
        };
        f44073c = ka2;
        final String str3 = "DATA_MASK_011";
        final int i9 = 3;
        Ka ka3 = new Ka(str3, i9) { // from class: com.huawei.hms.scankit.p.Fa
            {
                Ca ca2 = null;
            }

            @Override // com.huawei.hms.scankit.p.Ka
            boolean a(int i10, int i11) {
                return (i10 + i11) % 3 == 0;
            }
        };
        f44074d = ka3;
        final String str4 = "DATA_MASK_100";
        final int i10 = 4;
        Ka ka4 = new Ka(str4, i10) { // from class: com.huawei.hms.scankit.p.Ga
            {
                Ca ca2 = null;
            }

            @Override // com.huawei.hms.scankit.p.Ka
            boolean a(int i11, int i12) {
                return (((i11 / 2) + (i12 / 3)) & 1) == 0;
            }
        };
        f44075e = ka4;
        final String str5 = "DATA_MASK_101";
        final int i11 = 5;
        Ka ka5 = new Ka(str5, i11) { // from class: com.huawei.hms.scankit.p.Ha
            {
                Ca ca2 = null;
            }

            @Override // com.huawei.hms.scankit.p.Ka
            boolean a(int i12, int i13) {
                return (i12 * i13) % 6 == 0;
            }
        };
        f44076f = ka5;
        final String str6 = "DATA_MASK_110";
        final int i12 = 6;
        Ka ka6 = new Ka(str6, i12) { // from class: com.huawei.hms.scankit.p.Ia
            {
                Ca ca2 = null;
            }

            @Override // com.huawei.hms.scankit.p.Ka
            boolean a(int i13, int i14) {
                return (i13 * i14) % 6 < 3;
            }
        };
        f44077g = ka6;
        final String str7 = "DATA_MASK_111";
        final int i13 = 7;
        Ka ka7 = new Ka(str7, i13) { // from class: com.huawei.hms.scankit.p.Ja
            {
                Ca ca2 = null;
            }

            @Override // com.huawei.hms.scankit.p.Ka
            boolean a(int i14, int i15) {
                return (((i14 + i15) + ((i14 * i15) % 3)) & 1) == 0;
            }
        };
        f44078h = ka7;
        f44079i = new Ka[]{ca, ka, ka2, ka3, ka4, ka5, ka6, ka7};
    }

    private Ka(String str, int i7) {
        super(str, i7);
    }

    public static Ka valueOf(String str) {
        return (Ka) Enum.valueOf(Ka.class, str);
    }

    public static Ka[] values() {
        return (Ka[]) f44079i.clone();
    }

    final void a(C0654y c0654y, int i7) {
        for (int i8 = 0; i8 < i7; i8++) {
            for (int i9 = 0; i9 < i7; i9++) {
                if (a(i8, i9)) {
                    c0654y.a(i9, i8);
                }
            }
        }
    }

    abstract boolean a(int i7, int i8);

    /* synthetic */ Ka(String str, int i7, Ca ca) {
        this(str, i7);
    }
}
