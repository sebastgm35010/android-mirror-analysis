package com.google.android.libraries.navigation.internal.np;

import com.google.android.libraries.navigation.internal.acg.an;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;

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
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f29429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f29430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f29431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f29432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f29433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h f29434f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final h f29435g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final h f29436h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final h f29437i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final h f29438j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final h f29439k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final h f29440l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final h f29441m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final /* synthetic */ h[] f29442n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final an f29443o;

    static {
        an anVar = an.UNKNOWN;
        h hVar = new h("TRAFFIC", 0, anVar);
        f29429a = hVar;
        h hVar2 = new h("BICYCLING", 1, an.GMM_VECTOR_BICYCLING_OVERLAY);
        f29430b = hVar2;
        h hVar3 = new h("TRANSIT", 2, an.GMM_TRANSIT);
        f29431c = hVar3;
        h hVar4 = new h("SATELLITE", 3, an.GMM_SATELLITE);
        f29432d = hVar4;
        h hVar5 = new h("TERRAIN", 4, an.GMM_TERRAIN);
        f29433e = hVar5;
        h hVar6 = new h("REALTIME", 5, an.GMM_REALTIME);
        f29434f = hVar6;
        h hVar7 = new h("STREETVIEW", 6, an.GMM_STREET_VIEW);
        f29435g = hVar7;
        h hVar8 = new h("THREE_DIMENSIONAL", 7, an.GMM_BUILDING_3D);
        f29436h = hVar8;
        h hVar9 = new h("COVID19", 8, an.GMM_COVID19);
        f29437i = hVar9;
        h hVar10 = new h("AIR_QUALITY", 9, an.GMM_AIR_QUALITY);
        f29438j = hVar10;
        h hVar11 = new h("AIR_QUALITY_HEATMAP", 10, an.GMM_AIR_QUALITY_HEATMAP);
        f29439k = hVar11;
        h hVar12 = new h("WILDFIRES", 11, an.GMM_CRISIS_WILDFIRES);
        f29440l = hVar12;
        h hVar13 = new h(GrsBaseInfo.CountryCodeSource.UNKNOWN, 12, anVar);
        f29441m = hVar13;
        f29442n = new h[]{hVar, hVar2, hVar3, hVar4, hVar5, hVar6, hVar7, hVar8, hVar9, hVar10, hVar11, hVar12, hVar13};
    }

    private h(String str, int i7, an anVar) {
        super(str, i7);
        this.f29443o = anVar;
    }

    public static h[] values() {
        return (h[]) f29442n.clone();
    }

    public final an a(boolean z6) {
        return (z6 && this == f29433e) ? an.GMM_TERRAIN_DARK : this.f29443o;
    }
}
