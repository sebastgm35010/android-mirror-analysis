package com.google.android.libraries.navigation.internal.ps;

import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.jy;
import java.util.EnumMap;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'h' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class aq {
    private static final ez E;
    private static final /* synthetic */ aq[] F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aq f32416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final aq f32417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final aq f32418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final aq f32419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final aq f32420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final aq f32421f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final aq f32422g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final aq f32423h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final aq f32424i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final aq f32425j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final aq f32426k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final aq f32427l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final aq f32428m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final aq f32429n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final aq f32430o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final aq f32431p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final aq f32432q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final aq f32433r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final aq f32434s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final aq f32435t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final aq f32436u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final aq f32437v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final aq f32438w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final aq f32439x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final aq f32440y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final aq f32441z;
    public final int A;
    public final com.google.android.libraries.navigation.internal.acg.bo B;
    public final boolean C;
    public final boolean D;

    static {
        aq aqVar = new aq("ROADMAP", 0, -987675, com.google.android.libraries.navigation.internal.acg.bo.ROADMAP, true, false);
        f32416a = aqVar;
        aq aqVar2 = new aq("ROADMAP_DARK", 1, -15592942, com.google.android.libraries.navigation.internal.acg.bo.ROADMAP_DARK, false, true);
        f32417b = aqVar2;
        aq aqVar3 = new aq("BASEMAP_EDITING_SATELLITE", 2, -15525081, com.google.android.libraries.navigation.internal.acg.bo.BASEMAP_EDITING_SATELLITE, false, false);
        f32418c = aqVar3;
        aq aqVar4 = new aq("NAVIGATION", 3, -1973791, com.google.android.libraries.navigation.internal.acg.bo.NAVIGATION, true, false);
        f32419d = aqVar4;
        aq aqVar5 = new aq("NAVIGATION_AMBIENT", 4, -4341306, com.google.android.libraries.navigation.internal.acg.bo.NAVIGATION_AMBIENT, false, false);
        f32420e = aqVar5;
        aq aqVar6 = new aq("NAVIGATION_AMBIENT_DARK", 5, -14803167, com.google.android.libraries.navigation.internal.acg.bo.NAVIGATION_AMBIENT_DARK, false, true);
        f32421f = aqVar6;
        aq aqVar7 = new aq("NAVIGATION_EMBEDDED_AUTO", 6, -4341306, com.google.android.libraries.navigation.internal.acg.bo.NAVIGATION_EMBEDDED_AUTO, false, false);
        f32422g = aqVar7;
        aq aqVar8 = new aq("NAVIGATION_HIGH_DETAIL", 7, aqVar4.A, com.google.android.libraries.navigation.internal.acg.bo.NAVIGATION_HIGH_DETAIL, false, false);
        f32423h = aqVar8;
        aq aqVar9 = new aq("NAVIGATION_EMBEDDED_AUTO_LOW_LIGHT", 8, -14803167, com.google.android.libraries.navigation.internal.acg.bo.NAVIGATION_EMBEDDED_AUTO_LOW_LIGHT, false, true);
        f32424i = aqVar9;
        aq aqVar10 = new aq("NAVIGATION_LOW_LIGHT", 9, -15525081, com.google.android.libraries.navigation.internal.acg.bo.NAVIGATION_LOW_LIGHT, true, true);
        f32425j = aqVar10;
        aq aqVar11 = new aq("NAVIGATION_HIGH_DETAIL_LOW_LIGHT", 10, aqVar10.A, com.google.android.libraries.navigation.internal.acg.bo.NAVIGATION_HIGH_DETAIL_LOW_LIGHT, false, true);
        f32426k = aqVar11;
        aq aqVar12 = new aq("NAVIGATION_SATELLITE", 11, aqVar10.A, com.google.android.libraries.navigation.internal.acg.bo.NAVIGATION_SATELLITE, false, false);
        f32427l = aqVar12;
        aq aqVar13 = new aq("NAVIGATION_EMBEDDED_AUTO_SATELLITE", 12, aqVar10.A, com.google.android.libraries.navigation.internal.acg.bo.NAVIGATION_EMBEDDED_AUTO_SATELLITE, false, false);
        f32428m = aqVar13;
        aq aqVar14 = new aq("ROADMAP_AMBIACTIVE", 13, aqVar.A, com.google.android.libraries.navigation.internal.acg.bo.ROADMAP_AMBIACTIVE, false, false);
        f32429n = aqVar14;
        aq aqVar15 = new aq("ROADMAP_AMBIACTIVE_LOW_BIT", 14, 0, com.google.android.libraries.navigation.internal.acg.bo.ROADMAP_AMBIACTIVE_LOW_BIT, false, false);
        f32430o = aqVar15;
        aq aqVar16 = new aq("ROADMAP_SATELLITE", 15, aqVar10.A, com.google.android.libraries.navigation.internal.acg.bo.ROADMAP_SATELLITE, false, false);
        f32431p = aqVar16;
        aq aqVar17 = new aq("ROUTE_OVERVIEW", 16, aqVar.A, com.google.android.libraries.navigation.internal.acg.bo.ROUTE_OVERVIEW, false, false);
        f32432q = aqVar17;
        aq aqVar18 = new aq("ROUTE_OVERVIEW_DARK", 17, aqVar2.A, com.google.android.libraries.navigation.internal.acg.bo.ROUTE_OVERVIEW_DARK, false, true);
        f32433r = aqVar18;
        aq aqVar19 = new aq("SAFETY", 18, aqVar.A, com.google.android.libraries.navigation.internal.acg.bo.SAFETY, false, false);
        f32434s = aqVar19;
        aq aqVar20 = new aq("SAFETY_DARK", 19, aqVar2.A, com.google.android.libraries.navigation.internal.acg.bo.SAFETY_DARK, false, true);
        f32435t = aqVar20;
        aq aqVar21 = new aq("TERRAIN_VECTOR_CLIENT", 20, aqVar.A, com.google.android.libraries.navigation.internal.acg.bo.TERRAIN_VECTOR_CLIENT, false, false);
        f32436u = aqVar21;
        aq aqVar22 = new aq("TERRAIN_VECTOR_CLIENT_DARK", 21, aqVar.A, com.google.android.libraries.navigation.internal.acg.bo.TERRAIN_VECTOR_CLIENT_DARK, false, true);
        f32437v = aqVar22;
        aq aqVar23 = new aq("TRANSIT_FOCUSED", 22, aqVar.A, com.google.android.libraries.navigation.internal.acg.bo.TRANSIT_FOCUSED, false, false);
        f32438w = aqVar23;
        aq aqVar24 = new aq("TRANSIT_FOCUSED_DARK", 23, aqVar2.A, com.google.android.libraries.navigation.internal.acg.bo.TRANSIT_FOCUSED_DARK, false, true);
        f32439x = aqVar24;
        aq aqVar25 = new aq("AIR_QUALITY_HEATMAP", 24, aqVar.A, com.google.android.libraries.navigation.internal.acg.bo.AIR_QUALITY_HEATMAP, false, false);
        f32440y = aqVar25;
        aq aqVar26 = new aq("AIR_QUALITY_HEATMAP_DARK", 25, aqVar2.A, com.google.android.libraries.navigation.internal.acg.bo.AIR_QUALITY_HEATMAP_DARK, false, true);
        f32441z = aqVar26;
        F = new aq[]{aqVar, aqVar2, aqVar3, aqVar4, aqVar5, aqVar6, aqVar7, aqVar8, aqVar9, aqVar10, aqVar11, aqVar12, aqVar13, aqVar14, aqVar15, aqVar16, aqVar17, aqVar18, aqVar19, aqVar20, aqVar21, aqVar22, aqVar23, aqVar24, aqVar25, aqVar26};
        EnumMap enumMap = new EnumMap(com.google.android.libraries.navigation.internal.acg.bo.class);
        for (aq aqVar27 : values()) {
            enumMap.put(aqVar27.B, aqVar27);
        }
        E = jy.b(enumMap);
        int length = values().length;
    }

    private aq(String str, int i7, int i8, com.google.android.libraries.navigation.internal.acg.bo boVar, boolean z6, boolean z7) {
        super(str, i7);
        this.A = i8;
        this.B = boVar;
        this.C = z6;
        this.D = z7;
    }

    public static aq a(com.google.android.libraries.navigation.internal.acg.bo boVar) {
        aq aqVar = (aq) E.get(boVar);
        if (aqVar != null) {
            return aqVar;
        }
        throw new UnsupportedOperationException("Can not convert VersatileMapStyle: ".concat(String.valueOf(boVar)));
    }

    public static aq[] values() {
        return (aq[]) F.clone();
    }
}
