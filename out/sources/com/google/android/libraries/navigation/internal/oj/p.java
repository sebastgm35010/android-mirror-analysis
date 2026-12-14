package com.google.android.libraries.navigation.internal.oj;

import com.caverock.androidsvg.SVGParser;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.ez;
import com.mapbox.api.geocoding.v6.models.V6Worldview;
import com.mapbox.maps.plugin.scalebar.LocaleUnitResolver;
import com.umeng.analytics.pro.bc;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class p {
    private static final com.google.android.libraries.geo.mapcore.api.model.r A;
    private static final com.google.android.libraries.geo.mapcore.api.model.r B;
    private static final com.google.android.libraries.geo.mapcore.api.model.r C;
    private static final com.google.android.libraries.geo.mapcore.api.model.r D;
    private static final com.google.android.libraries.geo.mapcore.api.model.r E;
    private static final com.google.android.libraries.geo.mapcore.api.model.r F;
    private static final com.google.android.libraries.geo.mapcore.api.model.r G;
    private static final com.google.android.libraries.geo.mapcore.api.model.r H;
    private static final com.google.android.libraries.geo.mapcore.api.model.r I;
    private static final com.google.android.libraries.geo.mapcore.api.model.r J;
    private static final com.google.android.libraries.geo.mapcore.api.model.r K;
    private static final com.google.android.libraries.geo.mapcore.api.model.r L;
    private static final com.google.android.libraries.geo.mapcore.api.model.r M;
    private static final com.google.android.libraries.geo.mapcore.api.model.r N;
    private static final com.google.android.libraries.geo.mapcore.api.model.r O;
    private static final com.google.android.libraries.geo.mapcore.api.model.r P;
    private static final com.google.android.libraries.geo.mapcore.api.model.r Q;
    private static final com.google.android.libraries.geo.mapcore.api.model.r R;
    private static final com.google.android.libraries.geo.mapcore.api.model.r S;
    private static final com.google.android.libraries.geo.mapcore.api.model.r T;
    private static final com.google.android.libraries.geo.mapcore.api.model.r U;
    private static final com.google.android.libraries.geo.mapcore.api.model.r V;
    private static final com.google.android.libraries.geo.mapcore.api.model.r W;
    private static final ez X;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final com.google.android.libraries.geo.mapcore.api.model.r f29973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final com.google.android.libraries.geo.mapcore.api.model.r f29974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final com.google.android.libraries.geo.mapcore.api.model.r f29975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final com.google.android.libraries.geo.mapcore.api.model.r f29976d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final com.google.android.libraries.geo.mapcore.api.model.r f29977e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final com.google.android.libraries.geo.mapcore.api.model.r f29978f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final com.google.android.libraries.geo.mapcore.api.model.r f29979g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final com.google.android.libraries.geo.mapcore.api.model.r f29980h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final com.google.android.libraries.geo.mapcore.api.model.r f29981i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final com.google.android.libraries.geo.mapcore.api.model.r f29982j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final com.google.android.libraries.geo.mapcore.api.model.r f29983k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final com.google.android.libraries.geo.mapcore.api.model.r f29984l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final com.google.android.libraries.geo.mapcore.api.model.r f29985m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final com.google.android.libraries.geo.mapcore.api.model.r f29986n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final com.google.android.libraries.geo.mapcore.api.model.r f29987o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final com.google.android.libraries.geo.mapcore.api.model.r f29988p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final com.google.android.libraries.geo.mapcore.api.model.r f29989q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final com.google.android.libraries.geo.mapcore.api.model.r f29990r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final com.google.android.libraries.geo.mapcore.api.model.r f29991s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final com.google.android.libraries.geo.mapcore.api.model.r f29992t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final com.google.android.libraries.geo.mapcore.api.model.r f29993u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final com.google.android.libraries.geo.mapcore.api.model.r f29994v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final com.google.android.libraries.geo.mapcore.api.model.r f29995w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final com.google.android.libraries.geo.mapcore.api.model.r f29996x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final com.google.android.libraries.geo.mapcore.api.model.r f29997y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final com.google.android.libraries.geo.mapcore.api.model.r f29998z;

    static {
        com.google.android.libraries.geo.mapcore.api.model.r rVar = new com.google.android.libraries.geo.mapcore.api.model.r(39.937795d, 116.387224d);
        f29981i = rVar;
        com.google.android.libraries.geo.mapcore.api.model.r rVar2 = new com.google.android.libraries.geo.mapcore.api.model.r(46.94802d, 7.448206d);
        f29982j = rVar2;
        com.google.android.libraries.geo.mapcore.api.model.r rVar3 = new com.google.android.libraries.geo.mapcore.api.model.r(51.589256d, 4.774396d);
        f29983k = rVar3;
        com.google.android.libraries.geo.mapcore.api.model.r rVar4 = new com.google.android.libraries.geo.mapcore.api.model.r(50.854509d, 4.376678d);
        f29984l = rVar4;
        com.google.android.libraries.geo.mapcore.api.model.r rVar5 = new com.google.android.libraries.geo.mapcore.api.model.r(42.733883d, 25.48583d);
        f29985m = rVar5;
        com.google.android.libraries.geo.mapcore.api.model.r rVar6 = new com.google.android.libraries.geo.mapcore.api.model.r(-26.037042d, 137.197266d);
        f29986n = rVar6;
        com.google.android.libraries.geo.mapcore.api.model.r rVar7 = new com.google.android.libraries.geo.mapcore.api.model.r(55.679423d, 12.577114d);
        f29987o = rVar7;
        f29988p = new com.google.android.libraries.geo.mapcore.api.model.r(26.820553d, 30.802498d);
        com.google.android.libraries.geo.mapcore.api.model.r rVar8 = new com.google.android.libraries.geo.mapcore.api.model.r(39.074208d, 21.824312d);
        f29989q = rVar8;
        com.google.android.libraries.geo.mapcore.api.model.r rVar9 = new com.google.android.libraries.geo.mapcore.api.model.r(52.372026d, 9.735672d);
        f29973a = rVar9;
        com.google.android.libraries.geo.mapcore.api.model.r rVar10 = new com.google.android.libraries.geo.mapcore.api.model.r(60.169653d, 24.93948d);
        f29990r = rVar10;
        com.google.android.libraries.geo.mapcore.api.model.r rVar11 = new com.google.android.libraries.geo.mapcore.api.model.r(22.325862d, 114.165532d);
        f29991s = rVar11;
        com.google.android.libraries.geo.mapcore.api.model.r rVar12 = new com.google.android.libraries.geo.mapcore.api.model.r(47.162494d, 19.503304d);
        f29992t = rVar12;
        com.google.android.libraries.geo.mapcore.api.model.r rVar13 = new com.google.android.libraries.geo.mapcore.api.model.r(20.593684d, 78.96288d);
        f29993u = rVar13;
        com.google.android.libraries.geo.mapcore.api.model.r rVar14 = new com.google.android.libraries.geo.mapcore.api.model.r(-0.789275d, 113.921327d);
        f29994v = rVar14;
        com.google.android.libraries.geo.mapcore.api.model.r rVar15 = new com.google.android.libraries.geo.mapcore.api.model.r(31.046051d, 34.851612d);
        f29995w = rVar15;
        com.google.android.libraries.geo.mapcore.api.model.r rVar16 = new com.google.android.libraries.geo.mapcore.api.model.r(41.034435d, 28.977556d);
        f29996x = rVar16;
        com.google.android.libraries.geo.mapcore.api.model.r rVar17 = new com.google.android.libraries.geo.mapcore.api.model.r(-26.202886d, 28.039753d);
        f29997y = rVar17;
        com.google.android.libraries.geo.mapcore.api.model.r rVar18 = new com.google.android.libraries.geo.mapcore.api.model.r(55.879635d, 24.603189d);
        f29998z = rVar18;
        com.google.android.libraries.geo.mapcore.api.model.r rVar19 = new com.google.android.libraries.geo.mapcore.api.model.r(38.707163d, -9.135517d);
        A = rVar19;
        com.google.android.libraries.geo.mapcore.api.model.r rVar20 = new com.google.android.libraries.geo.mapcore.api.model.r(55.169438d, 23.881275d);
        B = rVar20;
        com.google.android.libraries.geo.mapcore.api.model.r rVar21 = new com.google.android.libraries.geo.mapcore.api.model.r(51.500208d, -0.126729d);
        f29974b = rVar21;
        C = new com.google.android.libraries.geo.mapcore.api.model.r(40.420006d, -3.709924d);
        com.google.android.libraries.geo.mapcore.api.model.r rVar22 = new com.google.android.libraries.geo.mapcore.api.model.r(19.42705d, -99.127571d);
        D = rVar22;
        com.google.android.libraries.geo.mapcore.api.model.r rVar23 = new com.google.android.libraries.geo.mapcore.api.model.r(55.750449d, 37.621136d);
        E = rVar23;
        com.google.android.libraries.geo.mapcore.api.model.r rVar24 = new com.google.android.libraries.geo.mapcore.api.model.r(59.910761d, 10.749092d);
        F = rVar24;
        com.google.android.libraries.geo.mapcore.api.model.r rVar25 = new com.google.android.libraries.geo.mapcore.api.model.r(48.859972d, 2.34026d);
        G = rVar25;
        com.google.android.libraries.geo.mapcore.api.model.r rVar26 = new com.google.android.libraries.geo.mapcore.api.model.r(12.879721d, 121.774017d);
        H = rVar26;
        com.google.android.libraries.geo.mapcore.api.model.r rVar27 = new com.google.android.libraries.geo.mapcore.api.model.r(50.087811d, 14.42046d);
        I = rVar27;
        com.google.android.libraries.geo.mapcore.api.model.r rVar28 = new com.google.android.libraries.geo.mapcore.api.model.r(45.943161d, 24.96676d);
        J = rVar28;
        com.google.android.libraries.geo.mapcore.api.model.r rVar29 = new com.google.android.libraries.geo.mapcore.api.model.r(41.889998d, 12.500162d);
        f29975c = rVar29;
        com.google.android.libraries.geo.mapcore.api.model.r rVar30 = new com.google.android.libraries.geo.mapcore.api.model.r(-22.863878d, -43.244097d);
        K = rVar30;
        com.google.android.libraries.geo.mapcore.api.model.r rVar31 = new com.google.android.libraries.geo.mapcore.api.model.r(37.560908d, 126.987705d);
        f29976d = rVar31;
        com.google.android.libraries.geo.mapcore.api.model.r rVar32 = new com.google.android.libraries.geo.mapcore.api.model.r(44.016521d, 21.005859d);
        L = rVar32;
        com.google.android.libraries.geo.mapcore.api.model.r rVar33 = new com.google.android.libraries.geo.mapcore.api.model.r(48.669026d, 19.699024d);
        M = rVar33;
        com.google.android.libraries.geo.mapcore.api.model.r rVar34 = new com.google.android.libraries.geo.mapcore.api.model.r(46.151241d, 14.995463d);
        N = rVar34;
        O = new com.google.android.libraries.geo.mapcore.api.model.r(40.463667d, -3.74922d);
        com.google.android.libraries.geo.mapcore.api.model.r rVar35 = new com.google.android.libraries.geo.mapcore.api.model.r(59.33065d, 18.06736d);
        P = rVar35;
        com.google.android.libraries.geo.mapcore.api.model.r rVar36 = new com.google.android.libraries.geo.mapcore.api.model.r(25.022112d, 121.478019d);
        f29977e = rVar36;
        com.google.android.libraries.geo.mapcore.api.model.r rVar37 = new com.google.android.libraries.geo.mapcore.api.model.r(15.870032d, 100.992541d);
        Q = rVar37;
        com.google.android.libraries.geo.mapcore.api.model.r rVar38 = new com.google.android.libraries.geo.mapcore.api.model.r(35.670267d, 139.769955d);
        R = rVar38;
        com.google.android.libraries.geo.mapcore.api.model.r rVar39 = new com.google.android.libraries.geo.mapcore.api.model.r(36.149777d, -95.993398d);
        f29978f = rVar39;
        com.google.android.libraries.geo.mapcore.api.model.r rVar40 = new com.google.android.libraries.geo.mapcore.api.model.r(48.379433d, 31.16558d);
        S = rVar40;
        com.google.android.libraries.geo.mapcore.api.model.r rVar41 = new com.google.android.libraries.geo.mapcore.api.model.r(47.141076d, 9.521482d);
        T = rVar41;
        com.google.android.libraries.geo.mapcore.api.model.r rVar42 = new com.google.android.libraries.geo.mapcore.api.model.r(48.209206d, 16.372778d);
        U = rVar42;
        com.google.android.libraries.geo.mapcore.api.model.r rVar43 = new com.google.android.libraries.geo.mapcore.api.model.r(14.058324d, 108.277199d);
        V = rVar43;
        com.google.android.libraries.geo.mapcore.api.model.r rVar44 = new com.google.android.libraries.geo.mapcore.api.model.r(52.235474d, 21.004057d);
        W = rVar44;
        com.google.android.libraries.geo.mapcore.api.model.r rVar45 = new com.google.android.libraries.geo.mapcore.api.model.r(-41.28648d, 174.776217d);
        f29979g = rVar45;
        com.google.android.libraries.geo.mapcore.api.model.r rVar46 = new com.google.android.libraries.geo.mapcore.api.model.r(49.875832d, -97.150726d);
        f29980h = rVar46;
        ev evVar = new ev();
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.GB, rVar21);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.AU, rVar6);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.IN, rVar13);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.NZ, rVar45);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.ZA, rVar17);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.AT, rVar42);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.LI, rVar41);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.CA, rVar46);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.BE, rVar4);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.CH, rVar2);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.BG, rVar5);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.CZ, rVar27);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.DK, rVar7);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.DE, rVar9);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.GR, rVar8);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.MX, rVar22);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.US, rVar39);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.FI, rVar10);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.PH, rVar26);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.FR, rVar25);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.IL, rVar15);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.HU, rVar12);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.ID, rVar14);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.IT, rVar29);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.JP, rVar38);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.KR, rVar31);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.LT, rVar20);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.LV, rVar18);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.NL, rVar3);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.NO, rVar24);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.PL, rVar44);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.BR, rVar30);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.PT, rVar19);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.RO, rVar28);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.RU, rVar23);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.SK, rVar33);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.SI, rVar34);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.RS, rVar32);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.SE, rVar35);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.TH, rVar37);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.TR, rVar16);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.UA, rVar40);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.VN, rVar43);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.CN, rVar);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.HK, rVar11);
        evVar.e(com.google.android.libraries.navigation.internal.zy.a.TW, rVar36);
        X = evVar.d();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    public static com.google.android.libraries.navigation.internal.ol.d a(String str) {
        com.google.android.libraries.navigation.internal.zy.a aVar;
        com.google.android.libraries.geo.mapcore.api.model.r rVar;
        if (aq.c(str)) {
            aVar = com.google.android.libraries.navigation.internal.zy.a.ZZ;
        } else {
            aVar = (com.google.android.libraries.navigation.internal.zy.a) com.google.android.libraries.navigation.internal.zy.a.eW.get(com.google.android.libraries.navigation.internal.ya.c.b(str));
            if (aVar == null) {
                aVar = com.google.android.libraries.navigation.internal.zy.a.ZZ;
            }
        }
        if (aVar.equals(com.google.android.libraries.navigation.internal.zy.a.ZZ)) {
            rVar = null;
        } else {
            ez ezVar = X;
            if (ezVar.containsKey(aVar)) {
                rVar = (com.google.android.libraries.geo.mapcore.api.model.r) ezVar.get(aVar);
            } else {
                rVar = null;
            }
        }
        if (rVar == null) {
            Locale locale = Locale.getDefault();
            if (b("en", "GB", locale)) {
                rVar = f29974b;
            } else if (b("en", "AU", locale)) {
                rVar = f29986n;
            } else if (b("en", "IN", locale)) {
                rVar = f29993u;
            } else if (b("en", "NZ", locale)) {
                rVar = f29979g;
            } else if (b("en", "ZA", locale)) {
                rVar = f29997y;
            } else if (b("de", "AT", locale)) {
                rVar = U;
            } else if (b("de", "LI", locale)) {
                rVar = T;
            } else if (b(null, "CA", locale)) {
                rVar = f29980h;
            } else if (b(null, "BE", locale)) {
                rVar = f29984l;
            } else if (b(null, "CH", locale)) {
                rVar = f29982j;
            } else if (b(V6Worldview.ARGENTINA, null, locale)) {
                rVar = f29988p;
            } else if (b("bg", null, locale)) {
                rVar = f29985m;
            } else if (b("ca", null, locale)) {
                rVar = O;
            } else if (b("cs", null, locale)) {
                rVar = I;
            } else if (b("da", null, locale)) {
                rVar = f29987o;
            } else if (b("de", null, locale)) {
                rVar = f29973a;
            } else if (b("el", null, locale)) {
                rVar = f29989q;
            } else if (b("es", "MX", locale)) {
                rVar = D;
            } else if (b("es", LocaleUnitResolver.ImperialCountryCode.US, locale)) {
                rVar = f29978f;
            } else if (b("es", null, locale)) {
                rVar = C;
            } else if (b("fi", null, locale)) {
                rVar = f29990r;
            } else if (b("fil", null, locale) || b("tl", null, locale)) {
                rVar = H;
            } else if (b("fr", null, locale)) {
                rVar = G;
            } else if (b("iw", null, locale) || b("he", null, locale)) {
                rVar = f29995w;
            } else if (b("hi", null, locale)) {
                rVar = f29993u;
            } else if (b("hu", null, locale)) {
                rVar = f29992t;
            } else if (b("id", null, locale) || b(V6Worldview.INDIA, null, locale)) {
                rVar = f29994v;
            } else if (b("it", null, locale)) {
                rVar = f29975c;
            } else if (b("ja", null, locale)) {
                rVar = R;
            } else if (b("ko", null, locale)) {
                rVar = f29976d;
            } else if (b("lt", null, locale)) {
                rVar = B;
            } else if (b("lv", null, locale)) {
                rVar = f29998z;
            } else if (b("nl", null, locale)) {
                rVar = f29983k;
            } else if (b(SVGParser.XML_STYLESHEET_ATTR_ALTERNATE_NO, null, locale)) {
                rVar = F;
            } else if (b(bc.aF, null, locale)) {
                rVar = W;
            } else if (b("pt", "BR", locale)) {
                rVar = K;
            } else if (b("pt", "PT", locale)) {
                rVar = A;
            } else if (b("ro", null, locale)) {
                rVar = J;
            } else if (b(V6Worldview.RUSSIA, null, locale)) {
                rVar = E;
            } else if (b("sk", null, locale)) {
                rVar = M;
            } else if (b("sl", null, locale)) {
                rVar = N;
            } else if (b("sr", null, locale)) {
                rVar = L;
            } else if (b("sv", null, locale)) {
                rVar = P;
            } else if (b("th", null, locale)) {
                rVar = Q;
            } else if (b(V6Worldview.TURKEY, null, locale)) {
                rVar = f29996x;
            } else if (b("uk", null, locale)) {
                rVar = S;
            } else if (b("vi", null, locale)) {
                rVar = V;
            } else if (b("zh", "CN", locale)) {
                rVar = f29981i;
            } else if (b("zh", "HK", locale)) {
                rVar = f29991s;
            } else {
                rVar = b("zh", "TW", locale) ? f29977e : f29978f;
            }
        }
        if (rVar == null) {
            rVar = f29978f;
        }
        Locale locale2 = Locale.getDefault();
        int i7 = 3;
        if (!b("en", null, locale2) && !b("es", LocaleUnitResolver.ImperialCountryCode.US, locale2) && !b("fr", "CA", locale2)) {
            i7 = 5;
        }
        com.google.android.libraries.navigation.internal.ol.a aVar2 = new com.google.android.libraries.navigation.internal.ol.a();
        aVar2.d(rVar);
        aVar2.f30041c = i7;
        return aVar2.a();
    }

    private static boolean b(String str, String str2, Locale locale) {
        if (str == null || com.google.android.libraries.navigation.internal.ya.c.c(str, locale.getLanguage())) {
            return str2 == null || com.google.android.libraries.navigation.internal.ya.c.c(str2, locale.getCountry());
        }
        return false;
    }
}
