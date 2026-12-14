package com.google.android.libraries.navigation.internal.rp;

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
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f34667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f34668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f34669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f34670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g f34671e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f34672f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final g f34673g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final g f34674h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final g f34675i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final g f34676j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final g f34677k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final /* synthetic */ g[] f34678m;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final f f34679l;

    static {
        e eVarB = f.b();
        eVarB.e(8);
        l lVar = l.UNMUTED;
        eVarB.h(lVar);
        eVarB.f(1);
        eVarB.b(true);
        int i7 = d.f34666r;
        eVarB.i(i7);
        g gVar = new g("GUIDANCE", 0, eVarB.a());
        f34667a = gVar;
        e eVarB2 = f.b();
        eVarB2.e(8);
        l lVar2 = l.MINIMAL;
        eVarB2.h(lVar2);
        eVarB2.f(1);
        eVarB2.b(true);
        eVarB2.i(i7);
        g gVar2 = new g("LANE_ADVICE", 1, eVarB2.a());
        f34668b = gVar2;
        e eVarB3 = f.b();
        eVarB3.e(8);
        eVarB3.h(lVar);
        eVarB3.f(1);
        eVarB3.b(true);
        eVarB3.c(true);
        eVarB3.i(i7 + i7);
        g gVar3 = new g("PULL_GUIDANCE", 2, eVarB3.a());
        f34669c = gVar3;
        e eVarB4 = f.b();
        eVarB4.e(8);
        l lVar3 = l.MUTED;
        eVarB4.h(lVar3);
        eVarB4.f(1);
        eVarB4.b(true);
        eVarB4.c(true);
        eVarB4.i(i7 + i7);
        g gVar4 = new g("TEST_AUDIO", 3, eVarB4.a());
        f34670d = gVar4;
        e eVarB5 = f.b();
        eVarB5.e(8);
        eVarB5.h(lVar2);
        eVarB5.f(3);
        eVarB5.b(true);
        eVarB5.i(i7);
        g gVar5 = new g("CONNECTIVITY", 4, eVarB5.a());
        f34671e = gVar5;
        e eVarB6 = f.b();
        eVarB6.e(8);
        eVarB6.h(lVar2);
        eVarB6.f(1);
        eVarB6.b(true);
        eVarB6.i(i7);
        g gVar6 = new g("NAVIGATION_STATE_UPDATE", 5, eVarB6.a());
        f34672f = gVar6;
        e eVarB7 = f.b();
        eVarB7.e(8);
        eVarB7.h(lVar2);
        eVarB7.f(1);
        eVarB7.b(true);
        eVarB7.i(i7 + i7);
        g gVar7 = new g("TRAFFIC_REPORT", 6, eVarB7.a());
        f34673g = gVar7;
        e eVarB8 = f.b();
        eVarB8.e(7);
        eVarB8.h(lVar3);
        eVarB8.f(2);
        eVarB8.d(true);
        eVarB8.c(true);
        eVarB8.i(i7 + i7);
        g gVar8 = new g("RESPONSE", 7, eVarB8.a());
        f34674h = gVar8;
        e eVarB9 = f.b();
        eVarB9.e(8);
        eVarB9.h(lVar);
        eVarB9.f(1);
        eVarB9.b(true);
        eVarB9.i(i7 * 4);
        g gVar9 = new g("TRANSIT_GUIDANCE", 8, eVarB9.a());
        f34675i = gVar9;
        e eVarB10 = f.b();
        eVarB10.e(7);
        eVarB10.h(lVar3);
        eVarB10.f(2);
        eVarB10.d(true);
        eVarB10.c(true);
        eVarB10.i(i7 + i7);
        eVarB10.g(true);
        g gVar10 = new g("RESPONSE_KEEP_PLAYING_ON_STOP_NAVIGATION", 9, eVarB10.a());
        f34676j = gVar10;
        e eVarB11 = f.b();
        eVarB11.e(8);
        eVarB11.h(lVar);
        eVarB11.f(4);
        eVarB11.b(true);
        eVarB11.i(i7);
        eVarB11.g(true);
        g gVar11 = new g("NON_GUIDANCE_AUDIO_SNIPPET", 10, eVarB11.a());
        f34677k = gVar11;
        f34678m = new g[]{gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, gVar8, gVar9, gVar10, gVar11};
    }

    private g(String str, int i7, f fVar) {
        super(str, i7);
        this.f34679l = fVar;
    }

    public static g[] values() {
        return (g[]) f34678m.clone();
    }

    public final boolean a() {
        return ((i) this.f34679l).f34690b;
    }

    public final boolean b() {
        return ((i) this.f34679l).f34694f;
    }

    public final int c() {
        return ((i) this.f34679l).f34695g;
    }
}
