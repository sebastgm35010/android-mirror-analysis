package com.google.android.libraries.navigation.internal.pz;

import com.google.android.libraries.navigation.internal.yc.jy;
import java.util.EnumMap;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'a' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f33098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f33099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f33100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f33101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f33102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f33103f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e f33104g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e f33105h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final e f33106i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final e f33107j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final e f33108k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final e f33109l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final e f33110m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final e f33111n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final e f33112o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final e f33113p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final e f33114q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final e f33115r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final e f33116s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final e f33117t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final e f33118u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final e f33119v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ e[] f33120w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final f f33121x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final f f33122y;

    static {
        com.google.android.libraries.navigation.internal.qw.a aVar = com.google.android.libraries.navigation.internal.qw.a.f33899b;
        com.google.android.libraries.navigation.internal.ps.aq aqVar = com.google.android.libraries.navigation.internal.ps.aq.f32416a;
        e eVar = new e("NO_MAP", 0, 1, aVar, aqVar, aqVar);
        f33098a = eVar;
        com.google.android.libraries.navigation.internal.qw.a aVar2 = com.google.android.libraries.navigation.internal.qw.a.f33898a;
        com.google.android.libraries.navigation.internal.ps.aq aqVar2 = com.google.android.libraries.navigation.internal.ps.aq.f32417b;
        e eVar2 = new e("ROADMAP", 1, 2, aVar2, aqVar, aqVar2);
        f33099b = eVar2;
        com.google.android.libraries.navigation.internal.ps.aq aqVar3 = com.google.android.libraries.navigation.internal.ps.aq.f32419d;
        e eVar3 = new e("NAVIGATION", 2, 2, aVar2, aqVar3, aqVar3);
        f33100c = eVar3;
        com.google.android.libraries.navigation.internal.ps.aq aqVar4 = com.google.android.libraries.navigation.internal.ps.aq.f32427l;
        e eVar4 = new e("NAVIGATION_SATELLITE", 3, 2, aVar2, aqVar4, aqVar4);
        f33101d = eVar4;
        com.google.android.libraries.navigation.internal.ps.aq aqVar5 = com.google.android.libraries.navigation.internal.ps.aq.f32422g;
        e eVar5 = new e("NAVIGATION_EMBEDDED_AUTO", 4, 2, aVar2, aqVar5, aqVar5);
        f33102e = eVar5;
        com.google.android.libraries.navigation.internal.ps.aq aqVar6 = com.google.android.libraries.navigation.internal.ps.aq.f32420e;
        e eVar6 = new e("NAVIGATION_AMBIENT", 5, 2, aVar2, aqVar6, aqVar6);
        f33103f = eVar6;
        com.google.android.libraries.navigation.internal.ps.aq aqVar7 = com.google.android.libraries.navigation.internal.ps.aq.f32423h;
        e eVar7 = new e("NAVIGATION_HIGH_DETAIL", 6, 2, aVar2, aqVar7, aqVar7);
        f33104g = eVar7;
        com.google.android.libraries.navigation.internal.ps.aq aqVar8 = com.google.android.libraries.navigation.internal.ps.aq.f32425j;
        e eVar8 = new e("NAVIGATION_LOW_LIGHT", 7, 2, aVar2, aqVar8, aqVar8);
        f33105h = eVar8;
        com.google.android.libraries.navigation.internal.ps.aq aqVar9 = com.google.android.libraries.navigation.internal.ps.aq.f32424i;
        e eVar9 = new e("NAVIGATION_EMBEDDED_AUTO_LOW_LIGHT", 8, 2, aVar2, aqVar9, aqVar9);
        f33106i = eVar9;
        com.google.android.libraries.navigation.internal.ps.aq aqVar10 = com.google.android.libraries.navigation.internal.ps.aq.f32421f;
        e eVar10 = new e("NAVIGATION_AMBIENT_DARK", 9, 2, aVar2, aqVar10, aqVar10);
        f33107j = eVar10;
        com.google.android.libraries.navigation.internal.ps.aq aqVar11 = com.google.android.libraries.navigation.internal.ps.aq.f32428m;
        e eVar11 = new e("NAVIGATION_EMBEDDED_AUTO_SATELLITE", 10, 2, aVar2, aqVar11, aqVar11);
        f33108k = eVar11;
        com.google.android.libraries.navigation.internal.ps.aq aqVar12 = com.google.android.libraries.navigation.internal.ps.aq.f32426k;
        e eVar12 = new e("NAVIGATION_HIGH_DETAIL_LOW_LIGHT", 11, 2, aVar2, aqVar12, aqVar12);
        f33109l = eVar12;
        e eVar13 = new e("NAVIGATION_WALKING_LOW_LIGHT", 12, 2, aVar2, aqVar2, aqVar2);
        f33110m = eVar13;
        com.google.android.libraries.navigation.internal.ps.aq aqVar13 = com.google.android.libraries.navigation.internal.ps.aq.f32431p;
        e eVar14 = new e("SATELLITE_HYBRID", 13, 4, aVar2, aqVar13, aqVar13);
        f33111n = eVar14;
        e eVar15 = new e("SATELLITE_NO_BASEMAP", 14, 3, com.google.android.libraries.navigation.internal.qw.a.a(6), aqVar13, aqVar13);
        f33112o = eVar15;
        e eVar16 = new e("TERRAIN_VECTOR_CLIENT_LEGEND", 15, 5, aVar2, com.google.android.libraries.navigation.internal.ps.aq.f32436u, com.google.android.libraries.navigation.internal.ps.aq.f32437v);
        f33113p = eVar16;
        e eVar17 = new e("TRANSIT_FOCUSED", 16, 2, aVar2, com.google.android.libraries.navigation.internal.ps.aq.f32438w, com.google.android.libraries.navigation.internal.ps.aq.f32439x);
        f33114q = eVar17;
        com.google.android.libraries.navigation.internal.ps.aq aqVar14 = com.google.android.libraries.navigation.internal.ps.aq.f32418c;
        e eVar18 = new e("SATELLITE_BASEMAP_EDITING", 17, 4, aVar2, aqVar14, aqVar14);
        f33115r = eVar18;
        e eVar19 = new e("ROUTE_OVERVIEW", 18, 2, aVar2, com.google.android.libraries.navigation.internal.ps.aq.f32432q, com.google.android.libraries.navigation.internal.ps.aq.f32433r);
        f33116s = eVar19;
        com.google.android.libraries.navigation.internal.ps.aq aqVar15 = com.google.android.libraries.navigation.internal.ps.aq.f32429n;
        e eVar20 = new e("ROADMAP_AMBIACTIVE", 19, 2, aVar2, aqVar15, aqVar15);
        f33117t = eVar20;
        com.google.android.libraries.navigation.internal.ps.aq aqVar16 = com.google.android.libraries.navigation.internal.ps.aq.f32430o;
        e eVar21 = new e("ROADMAP_AMBIACTIVE_LOW_BIT", 20, 2, aVar2, aqVar16, aqVar16);
        f33118u = eVar21;
        e eVar22 = new e("AIR_QUALITY_HEATMAP", 21, 2, aVar2, com.google.android.libraries.navigation.internal.ps.aq.f32440y, com.google.android.libraries.navigation.internal.ps.aq.f32441z);
        f33119v = eVar22;
        f33120w = new e[]{eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7, eVar8, eVar9, eVar10, eVar11, eVar12, eVar13, eVar14, eVar15, eVar16, eVar17, eVar18, eVar19, eVar20, eVar21, eVar22};
        EnumMap enumMap = new EnumMap(com.google.android.libraries.navigation.internal.ps.aq.class);
        for (e eVar23 : values()) {
            enumMap.put(((b) eVar23.a(true)).f33084a, eVar23);
            enumMap.put(((b) eVar23.a(false)).f33084a, eVar23);
        }
        enumMap.put(com.google.android.libraries.navigation.internal.ps.aq.f32416a, f33099b);
        enumMap.put(com.google.android.libraries.navigation.internal.ps.aq.f32431p, f33111n);
        jy.b(enumMap);
    }

    private e(String str, int i7, int i8, com.google.android.libraries.navigation.internal.qw.a aVar, com.google.android.libraries.navigation.internal.ps.aq aqVar, com.google.android.libraries.navigation.internal.ps.aq aqVar2) {
        super(str, i7);
        this.f33121x = new b(i8, aVar, aqVar, false, this);
        this.f33122y = new b(i8, aVar, aqVar2, true, this);
    }

    public static e[] values() {
        return (e[]) f33120w.clone();
    }

    public final f a(boolean z6) {
        return z6 ? this.f33122y : this.f33121x;
    }
}
