package com.google.android.libraries.navigation.internal.yg;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'd' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f40330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f40331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f40332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f40333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f40334e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f40335f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f40336g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f40337h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f40338i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f40339j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b[] f40340k;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final /* synthetic */ b[] f40341p;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final char f40342l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final d f40343m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f40344n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f40345o;

    static {
        b bVar = new b("STRING", 0, 's', d.GENERAL, "-#", true);
        f40330a = bVar;
        b bVar2 = new b("BOOLEAN", 1, 'b', d.BOOLEAN, "-", true);
        f40331b = bVar2;
        b bVar3 = new b("CHAR", 2, 'c', d.CHARACTER, "-", true);
        f40332c = bVar3;
        d dVar = d.INTEGRAL;
        b bVar4 = new b("DECIMAL", 3, 'd', dVar, "-0+ ,(", false);
        f40333d = bVar4;
        b bVar5 = new b("OCTAL", 4, 'o', dVar, "-#0(", false);
        f40334e = bVar5;
        b bVar6 = new b("HEX", 5, 'x', dVar, "-#0(", true);
        f40335f = bVar6;
        d dVar2 = d.FLOAT;
        b bVar7 = new b("FLOAT", 6, 'f', dVar2, "-#0+ ,(", false);
        f40336g = bVar7;
        b bVar8 = new b("EXPONENT", 7, 'e', dVar2, "-#0+ (", true);
        f40337h = bVar8;
        b bVar9 = new b("GENERAL", 8, 'g', dVar2, "-0+ ,(", true);
        f40338i = bVar9;
        b bVar10 = new b("EXPONENT_HEX", 9, 'a', dVar2, "-#0+ ", true);
        f40339j = bVar10;
        f40341p = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, bVar9, bVar10};
        f40340k = new b[26];
        for (b bVar11 : values()) {
            f40340k[a(bVar11.f40342l)] = bVar11;
        }
    }

    private b(String str, int i7, char c7, d dVar, String str2, boolean z6) {
        super(str, i7);
        this.f40342l = c7;
        this.f40343m = dVar;
        int i8 = true != z6 ? 0 : 128;
        for (int i9 = 0; i9 < str2.length(); i9++) {
            int iA = c.a(str2.charAt(i9));
            if (iA < 0) {
                throw new IllegalArgumentException("invalid flags: ".concat(str2));
            }
            i8 |= 1 << iA;
        }
        this.f40344n = i8;
        this.f40345o = "%" + c7;
    }

    public static int a(char c7) {
        return (c7 | ' ') - 97;
    }

    public static b[] values() {
        return (b[]) f40341p.clone();
    }
}
