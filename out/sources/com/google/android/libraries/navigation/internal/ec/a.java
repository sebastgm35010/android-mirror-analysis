package com.google.android.libraries.navigation.internal.ec;

import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.ez;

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
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f23627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f23628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f23629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f23630d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ a[] f23631g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ez f23632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ez f23633f;

    static {
        int i7 = com.google.android.libraries.navigation.internal.ed.c.f23716h;
        int i8 = com.google.android.libraries.navigation.internal.ed.c.f23726r;
        int i9 = com.google.android.libraries.navigation.internal.ed.c.f23730v;
        int i10 = com.google.android.libraries.navigation.internal.ed.c.f23718j;
        int i11 = com.google.android.libraries.navigation.internal.ed.c.f23722n;
        int i12 = com.google.android.libraries.navigation.internal.ed.c.f23728t;
        int i13 = com.google.android.libraries.navigation.internal.ed.c.f23732x;
        int i14 = com.google.android.libraries.navigation.internal.ed.c.f23720l;
        int i15 = com.google.android.libraries.navigation.internal.ed.c.f23724p;
        a aVar = new a("DEFAULT_CONE", 0, i7, i8, i9, i10, i11, i11, i7, i12, i13, i14, i15, i15);
        f23627a = aVar;
        int i16 = com.google.android.libraries.navigation.internal.ed.c.f23717i;
        int i17 = com.google.android.libraries.navigation.internal.ed.c.f23727s;
        int i18 = com.google.android.libraries.navigation.internal.ed.c.f23731w;
        int i19 = com.google.android.libraries.navigation.internal.ed.c.f23719k;
        int i20 = com.google.android.libraries.navigation.internal.ed.c.f23723o;
        int i21 = com.google.android.libraries.navigation.internal.ed.c.f23729u;
        int i22 = com.google.android.libraries.navigation.internal.ed.c.f23733y;
        int i23 = com.google.android.libraries.navigation.internal.ed.c.f23721m;
        int i24 = com.google.android.libraries.navigation.internal.ed.c.f23725q;
        a aVar2 = new a("CONE_MAP_COLORS2", 1, i16, i17, i18, i19, i20, i20, i16, i21, i22, i23, i24, i24);
        f23628b = aVar2;
        int i25 = com.google.android.libraries.navigation.internal.ed.c.ao;
        int i26 = com.google.android.libraries.navigation.internal.ed.c.at;
        int i27 = com.google.android.libraries.navigation.internal.ed.c.av;
        int i28 = com.google.android.libraries.navigation.internal.ed.c.ap;
        int i29 = com.google.android.libraries.navigation.internal.ed.c.ar;
        int i30 = com.google.android.libraries.navigation.internal.ed.c.au;
        int i31 = com.google.android.libraries.navigation.internal.ed.c.aw;
        int i32 = com.google.android.libraries.navigation.internal.ed.c.aq;
        int i33 = com.google.android.libraries.navigation.internal.ed.c.as;
        a aVar3 = new a("TRAVEL_MODE_CONE", 2, i25, i26, i27, i28, i29, i29, i25, i30, i31, i32, i33, i33);
        f23629c = aVar3;
        int i34 = com.google.android.libraries.navigation.internal.ed.c.P;
        int i35 = com.google.android.libraries.navigation.internal.ed.c.U;
        int i36 = com.google.android.libraries.navigation.internal.ed.c.W;
        int i37 = com.google.android.libraries.navigation.internal.ed.c.Q;
        int i38 = com.google.android.libraries.navigation.internal.ed.c.S;
        int i39 = com.google.android.libraries.navigation.internal.ed.c.V;
        int i40 = com.google.android.libraries.navigation.internal.ed.c.X;
        int i41 = com.google.android.libraries.navigation.internal.ed.c.R;
        int i42 = com.google.android.libraries.navigation.internal.ed.c.T;
        a aVar4 = new a("INCOGNITO_CONE", 3, i34, i35, i36, i37, i38, i38, i34, i39, i40, i41, i42, i42);
        f23630d = aVar4;
        f23631g = new a[]{aVar, aVar2, aVar3, aVar4};
    }

    private a(String str, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
        super(str, i7);
        ev evVar = new ev();
        evVar.e(4, Integer.valueOf(i8));
        evVar.e(3, Integer.valueOf(i9));
        evVar.e(2, Integer.valueOf(i10));
        evVar.e(1, Integer.valueOf(i11));
        evVar.e(0, Integer.valueOf(i12));
        evVar.e(-1, Integer.valueOf(i13));
        this.f23632e = evVar.d();
        ev evVar2 = new ev();
        evVar2.e(4, Integer.valueOf(i14));
        evVar2.e(3, Integer.valueOf(i15));
        evVar2.e(2, Integer.valueOf(i16));
        evVar2.e(1, Integer.valueOf(i17));
        evVar2.e(0, Integer.valueOf(i18));
        evVar2.e(-1, Integer.valueOf(i19));
        this.f23633f = evVar2.d();
    }

    public static a[] values() {
        return (a[]) f23631g.clone();
    }
}
