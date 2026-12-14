package com.google.android.libraries.navigation.internal.am;

import com.google.android.libraries.navigation.internal.jp.e;
import com.google.android.libraries.navigation.internal.ju.ab;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mu.ah;
import com.google.android.libraries.navigation.internal.mu.ai;
import com.google.android.libraries.navigation.internal.mu.ap;
import com.google.android.libraries.navigation.internal.mu.ar;
import com.google.android.libraries.navigation.internal.mu.j;
import com.google.android.libraries.navigation.internal.mu.x;
import com.google.android.libraries.navigation.internal.mu.y;
import kotlin.Deprecated;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public interface b extends cs {

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'a' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Deprecated(message = "Use NO_TINT_DAY_NIGHT_ON_WHITE instead")
        public static final a f20288a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated(message = "Use NO_TINT_DAY_NIGHT_ON_WHITE_WITH_GREY_SHADOW instead")
        public static final a f20289b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f20290c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f20291d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f20292e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f20293f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final a f20294g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final a f20295h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final a f20296i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final a f20297j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final a f20298k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f20299l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final a f20300m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final a f20301n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final a f20302o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final a f20303p;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final /* synthetic */ a[] f20304s;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        @JvmField
        public final ah f20305q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        @JvmField
        public final x f20306r;

        static {
            ah FAB_WHITE_DAY_NIGHT_BACKGROUND = com.google.android.libraries.navigation.internal.ac.a.f11176d;
            Intrinsics.i(FAB_WHITE_DAY_NIGHT_BACKGROUND, "FAB_WHITE_DAY_NIGHT_BACKGROUND");
            a aVar = new a("NO_TINT_ON_WHITE", 0, FAB_WHITE_DAY_NIGHT_BACKGROUND);
            f20288a = aVar;
            ah FAB_WHITE_DAY_NIGHT_BACKGROUND_WITH_GREY_SHADOW = com.google.android.libraries.navigation.internal.ac.a.f11178f;
            Intrinsics.i(FAB_WHITE_DAY_NIGHT_BACKGROUND_WITH_GREY_SHADOW, "FAB_WHITE_DAY_NIGHT_BACKGROUND_WITH_GREY_SHADOW");
            a aVar2 = new a("NO_TINT_ON_WHITE_WITH_GREY_SHADOW", 1, FAB_WHITE_DAY_NIGHT_BACKGROUND_WITH_GREY_SHADOW);
            f20289b = aVar2;
            ah FAB_NIGHT_BACKGROUND_WITH_WHITE_SHADOW = com.google.android.libraries.navigation.internal.ac.a.f11180h;
            Intrinsics.i(FAB_NIGHT_BACKGROUND_WITH_WHITE_SHADOW, "FAB_NIGHT_BACKGROUND_WITH_WHITE_SHADOW");
            a aVar3 = new a("NO_TINT_ON_BLACK_WITH_WHITE_SHADOW", 2, FAB_NIGHT_BACKGROUND_WITH_WHITE_SHADOW);
            f20290c = aVar3;
            Intrinsics.i(FAB_NIGHT_BACKGROUND_WITH_WHITE_SHADOW, "FAB_NIGHT_BACKGROUND_WITH_WHITE_SHADOW");
            a aVar4 = new a("MOD_GREY_ON_NIGHTBLACK_WITH_WHITE_SHADOW", 3, FAB_NIGHT_BACKGROUND_WITH_WHITE_SHADOW, com.google.android.libraries.navigation.internal.y.a.f());
            f20291d = aVar4;
            ah FAB_DARK_BACKGROUND_WITH_WHITE_SHADOW = com.google.android.libraries.navigation.internal.ac.a.f11181i;
            Intrinsics.i(FAB_DARK_BACKGROUND_WITH_WHITE_SHADOW, "FAB_DARK_BACKGROUND_WITH_WHITE_SHADOW");
            a aVar5 = new a("MOD_GREY_ON_DARK_GREY_WITH_WHITE_SHADOW", 4, FAB_DARK_BACKGROUND_WITH_WHITE_SHADOW, com.google.android.libraries.navigation.internal.y.a.g());
            f20292e = aVar5;
            Intrinsics.i(FAB_DARK_BACKGROUND_WITH_WHITE_SHADOW, "FAB_DARK_BACKGROUND_WITH_WHITE_SHADOW");
            a aVar6 = new a("NO_TINT_ON_DARK_GREY_WITH_WHITE_SHADOW", 5, FAB_DARK_BACKGROUND_WITH_WHITE_SHADOW);
            f20293f = aVar6;
            ah FAB_WHITE_BACKGROUND_WITH_GREY_SHADOW = com.google.android.libraries.navigation.internal.ac.a.f11177e;
            Intrinsics.i(FAB_WHITE_BACKGROUND_WITH_GREY_SHADOW, "FAB_WHITE_BACKGROUND_WITH_GREY_SHADOW");
            a aVar7 = new a("WHITE_BACKGROUND_WITH_GREY_SHADOW", 6, FAB_WHITE_BACKGROUND_WITH_GREY_SHADOW);
            f20294g = aVar7;
            ah ahVarC = ai.c();
            Intrinsics.i(ahVarC, "emptyDrawable(...)");
            a aVar8 = new a("NO_TINT_ON_TRANSPARENT", 7, ahVarC);
            f20295h = aVar8;
            x xVarB = com.google.android.libraries.navigation.internal.y.b.b();
            com.google.android.libraries.navigation.internal.aj.a aVar9 = new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.r(), j.f(com.google.android.libraries.navigation.internal.w.a.D));
            com.google.android.libraries.navigation.internal.n.c cVar = com.google.android.libraries.navigation.internal.n.b.f29174e;
            ah ahVarC2 = com.google.android.libraries.navigation.internal.n.b.c(xVarB, aVar9, cVar);
            Intrinsics.i(ahVarC2, "modFabWhiteDayNightBackground(...)");
            a aVar10 = new a("NO_TINT_MOD_DAY_NIGHT_WHITE", 8, ahVarC2);
            f20296i = aVar10;
            Intrinsics.i(FAB_WHITE_DAY_NIGHT_BACKGROUND, "FAB_WHITE_DAY_NIGHT_BACKGROUND");
            a aVar11 = new a("NO_TINT_DAY_NIGHT_ON_WHITE", 9, FAB_WHITE_DAY_NIGHT_BACKGROUND);
            f20297j = aVar11;
            Intrinsics.i(FAB_WHITE_DAY_NIGHT_BACKGROUND_WITH_GREY_SHADOW, "FAB_WHITE_DAY_NIGHT_BACKGROUND_WITH_GREY_SHADOW");
            a aVar12 = new a("NO_TINT_DAY_NIGHT_ON_WHITE_WITH_GREY_SHADOW", 10, FAB_WHITE_DAY_NIGHT_BACKGROUND_WITH_GREY_SHADOW);
            f20298k = aVar12;
            ah FAB_WHITE_DAY_NIGHT_BACKGROUND_WITH_WHITE_SHADOW = com.google.android.libraries.navigation.internal.ac.a.f11179g;
            Intrinsics.i(FAB_WHITE_DAY_NIGHT_BACKGROUND_WITH_WHITE_SHADOW, "FAB_WHITE_DAY_NIGHT_BACKGROUND_WITH_WHITE_SHADOW");
            a aVar13 = new a("NO_TINT_DAY_NIGHT_ON_WHITE_WITH_WHITE_SHADOW", 11, FAB_WHITE_DAY_NIGHT_BACKGROUND_WITH_WHITE_SHADOW);
            f20299l = aVar13;
            ah ahVarC3 = com.google.android.libraries.navigation.internal.n.b.c(y.b(com.google.android.libraries.navigation.internal.jl.a.f26881h, (ar) j.f29077d.get(Integer.valueOf(com.google.android.libraries.navigation.internal.jm.a.f26909a))), com.google.android.libraries.navigation.internal.jl.a.f26880g, cVar);
            Intrinsics.i(ahVarC3, "ripple(...)");
            a aVar14 = new a("MOD_DAY_NIGHT_WHITE_ON_BLUE", 12, ahVarC3, com.google.android.libraries.navigation.internal.jl.a.f26876c);
            f20300m = aVar14;
            ah FAB_LIGHT_BLUE_DAY_NIGHT_GREY_BACKGROUND = com.google.android.libraries.navigation.internal.ac.a.f11182j;
            Intrinsics.i(FAB_LIGHT_BLUE_DAY_NIGHT_GREY_BACKGROUND, "FAB_LIGHT_BLUE_DAY_NIGHT_GREY_BACKGROUND");
            a aVar15 = new a("DAY_NIGHT_GREY_ON_LIGHT_BLUE_GREY", 13, FAB_LIGHT_BLUE_DAY_NIGHT_GREY_BACKGROUND, new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.i(), com.google.android.libraries.navigation.internal.y.a.i()));
            f20301n = aVar15;
            Intrinsics.i(FAB_WHITE_DAY_NIGHT_BACKGROUND, "FAB_WHITE_DAY_NIGHT_BACKGROUND");
            a aVar16 = new a("DAY_NIGHT_BLUE_ON_WHITE", 14, FAB_WHITE_DAY_NIGHT_BACKGROUND, com.google.android.libraries.navigation.internal.jl.a.f26877d);
            f20302o = aVar16;
            Intrinsics.i(FAB_WHITE_DAY_NIGHT_BACKGROUND, "FAB_WHITE_DAY_NIGHT_BACKGROUND");
            a aVar17 = new a("DAY_NIGHT_RED_ON_WHITE", 15, FAB_WHITE_DAY_NIGHT_BACKGROUND, new com.google.android.libraries.navigation.internal.aj.a(com.google.android.libraries.navigation.internal.y.a.o(), j.f(com.google.android.libraries.navigation.internal.w.a.f38151u)));
            f20303p = aVar17;
            a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar10, aVar11, aVar12, aVar13, aVar14, aVar15, aVar16, aVar17};
            f20304s = aVarArr;
            EnumEntriesKt.a(aVarArr);
        }

        private a(String str, int i7, ah ahVar, x xVar) {
            super(str, i7);
            this.f20305q = ahVar;
            this.f20306r = xVar;
        }

        public static a[] values() {
            return (a[]) f20304s.clone();
        }

        public /* synthetic */ a(String str, int i7, ah ahVar) {
            this(str, i7, ahVar, null);
        }
    }

    float a();

    float b();

    int c();

    int d();

    ab e();

    com.google.android.libraries.navigation.internal.mk.c f();

    cs.a g();

    ah h();

    ah i();

    ah j();

    ap k();

    ap l();

    String m();

    boolean p();

    boolean q();

    boolean r();

    boolean s();

    boolean t();

    cs.a v(e eVar);
}
