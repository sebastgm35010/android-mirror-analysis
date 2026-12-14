package com.google.android.libraries.navigation.internal.yb;

/* JADX WARN: Enum visitor error
java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.nodes.MethodNode.getBasicBlocks()" is null
	at jadx.core.dex.visitors.EnumVisitor.searchEnumSuperCtrInsn(EnumVisitor.java:495)
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:473)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aa f39548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final aa f39549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final aa f39550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final aa f39551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final aa f39552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final aa f39553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final aa f39554g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final aa f39555h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final aa[] f39556i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ aa[] f39557j;

    static {
        aa aaVar = new aa("STRONG", 0);
        f39548a = aaVar;
        aa aaVar2 = new aa() { // from class: com.google.android.libraries.navigation.internal.yb.u
            @Override // com.google.android.libraries.navigation.internal.yb.aa
            public final bj a(ao aoVar, bj bjVar, bj bjVar2, Object obj) {
                bj bjVarA = super.a(aoVar, bjVar, bjVar2, obj);
                aa.c(bjVar, bjVarA);
                return bjVarA;
            }
        };
        f39549b = aaVar2;
        aa aaVar3 = new aa() { // from class: com.google.android.libraries.navigation.internal.yb.v
            @Override // com.google.android.libraries.navigation.internal.yb.aa
            public final bj a(ao aoVar, bj bjVar, bj bjVar2, Object obj) {
                bj bjVarA = super.a(aoVar, bjVar, bjVar2, obj);
                aa.d(bjVar, bjVarA);
                return bjVarA;
            }
        };
        f39550c = aaVar3;
        aa aaVar4 = new aa() { // from class: com.google.android.libraries.navigation.internal.yb.w
            @Override // com.google.android.libraries.navigation.internal.yb.aa
            public final bj a(ao aoVar, bj bjVar, bj bjVar2, Object obj) {
                bj bjVarA = super.a(aoVar, bjVar, bjVar2, obj);
                aa.c(bjVar, bjVarA);
                aa.d(bjVar, bjVarA);
                return bjVarA;
            }
        };
        f39551d = aaVar4;
        aa aaVar5 = new aa("WEAK", 4);
        f39552e = aaVar5;
        aa aaVar6 = new aa() { // from class: com.google.android.libraries.navigation.internal.yb.x
            @Override // com.google.android.libraries.navigation.internal.yb.aa
            public final bj a(ao aoVar, bj bjVar, bj bjVar2, Object obj) {
                bj bjVarA = super.a(aoVar, bjVar, bjVar2, obj);
                aa.c(bjVar, bjVarA);
                return bjVarA;
            }
        };
        f39553f = aaVar6;
        aa aaVar7 = new aa() { // from class: com.google.android.libraries.navigation.internal.yb.y
            @Override // com.google.android.libraries.navigation.internal.yb.aa
            public final bj a(ao aoVar, bj bjVar, bj bjVar2, Object obj) {
                bj bjVarA = super.a(aoVar, bjVar, bjVar2, obj);
                aa.d(bjVar, bjVarA);
                return bjVarA;
            }
        };
        f39554g = aaVar7;
        aa aaVar8 = new aa() { // from class: com.google.android.libraries.navigation.internal.yb.z
            @Override // com.google.android.libraries.navigation.internal.yb.aa
            public final bj a(ao aoVar, bj bjVar, bj bjVar2, Object obj) {
                bj bjVarA = super.a(aoVar, bjVar, bjVar2, obj);
                aa.c(bjVar, bjVarA);
                aa.d(bjVar, bjVarA);
                return bjVarA;
            }
        };
        f39555h = aaVar8;
        f39557j = new aa[]{aaVar, aaVar2, aaVar3, aaVar4, aaVar5, aaVar6, aaVar7, aaVar8};
        f39556i = new aa[]{aaVar, aaVar2, aaVar3, aaVar4, aaVar5, aaVar6, aaVar7, aaVar8};
    }

    public aa(String str, int i7) {
        super(str, i7);
    }

    static final void c(bj bjVar, bj bjVar2) {
        bjVar2.k(bjVar.b());
        bi.d(bjVar.h(), bjVar2);
        bi.d(bjVar2, bjVar.f());
        bi.f(bjVar);
    }

    static final void d(bj bjVar, bj bjVar2) {
        bjVar2.q(bjVar.c());
        bi.e(bjVar.i(), bjVar2);
        bi.e(bjVar2, bjVar.g());
        bi.g(bjVar);
    }

    public static aa[] values() {
        return (aa[]) f39557j.clone();
    }

    public bj a(ao aoVar, bj bjVar, bj bjVar2, Object obj) {
        return b(aoVar, obj, bjVar.a(), bjVar2);
    }

    final bj b(ao aoVar, Object obj, int i7, bj bjVar) {
        switch (ordinal()) {
            case 0:
                return new at(obj, i7, bjVar);
            case 1:
                return new ar(obj, i7, bjVar);
            case 2:
                return new av(obj, i7, bjVar);
            case 3:
                return new as(obj, i7, bjVar);
            case 4:
                return new bb(aoVar.f39597h, obj, i7, bjVar);
            case 5:
                return new az(aoVar.f39597h, obj, i7, bjVar);
            case 6:
                return new bd(aoVar.f39597h, obj, i7, bjVar);
            case 7:
                return new ba(aoVar.f39597h, obj, i7, bjVar);
            default:
                throw null;
        }
    }
}
