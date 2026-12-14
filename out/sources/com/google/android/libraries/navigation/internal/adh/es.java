package com.google.android.libraries.navigation.internal.adh;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'c' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class es {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final es f15283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final es f15284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final es f15285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final es f15286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final es f15287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final es f15288f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final es f15289g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final es f15290h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final es f15291i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final es f15292j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final es f15293k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final es f15294l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final es f15295m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final es f15296n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final es f15297o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final es f15298p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final es f15299q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final es f15300r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final /* synthetic */ es[] f15301u;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final et f15302s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f15303t;

    static {
        es esVar = new es("DOUBLE", 0, et.DOUBLE, 1);
        f15283a = esVar;
        es esVar2 = new es("FLOAT", 1, et.FLOAT, 5);
        f15284b = esVar2;
        et etVar = et.LONG;
        es esVar3 = new es("INT64", 2, etVar, 0);
        f15285c = esVar3;
        es esVar4 = new es("UINT64", 3, etVar, 0);
        f15286d = esVar4;
        et etVar2 = et.INT;
        es esVar5 = new es("INT32", 4, etVar2, 0);
        f15287e = esVar5;
        es esVar6 = new es("FIXED64", 5, etVar, 1);
        f15288f = esVar6;
        es esVar7 = new es("FIXED32", 6, etVar2, 5);
        f15289g = esVar7;
        es esVar8 = new es("BOOL", 7, et.BOOLEAN, 0);
        f15290h = esVar8;
        es esVar9 = new es("STRING", 8, et.STRING, 2);
        f15291i = esVar9;
        et etVar3 = et.MESSAGE;
        es esVar10 = new es("GROUP", 9, etVar3, 3);
        f15292j = esVar10;
        es esVar11 = new es("MESSAGE", 10, etVar3, 2);
        f15293k = esVar11;
        es esVar12 = new es("BYTES", 11, et.BYTE_STRING, 2);
        f15294l = esVar12;
        es esVar13 = new es("UINT32", 12, etVar2, 0);
        f15295m = esVar13;
        es esVar14 = new es("ENUM", 13, et.ENUM, 0);
        f15296n = esVar14;
        es esVar15 = new es("SFIXED32", 14, etVar2, 5);
        f15297o = esVar15;
        es esVar16 = new es("SFIXED64", 15, etVar, 1);
        f15298p = esVar16;
        es esVar17 = new es("SINT32", 16, etVar2, 0);
        f15299q = esVar17;
        es esVar18 = new es("SINT64", 17, etVar, 0);
        f15300r = esVar18;
        f15301u = new es[]{esVar, esVar2, esVar3, esVar4, esVar5, esVar6, esVar7, esVar8, esVar9, esVar10, esVar11, esVar12, esVar13, esVar14, esVar15, esVar16, esVar17, esVar18};
    }

    private es(String str, int i7, et etVar, int i8) {
        super(str, i7);
        this.f15302s = etVar;
        this.f15303t = i8;
    }

    public static es[] values() {
        return (es[]) f15301u.clone();
    }
}
