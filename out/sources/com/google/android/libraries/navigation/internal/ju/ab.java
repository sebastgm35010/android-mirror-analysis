package com.google.android.libraries.navigation.internal.ju;

import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.aef.ez;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.ys.bi;
import com.google.android.libraries.navigation.internal.ys.bj;
import com.google.android.libraries.navigation.internal.ys.bk;
import com.google.android.libraries.navigation.internal.ys.bv;
import com.google.android.libraries.navigation.internal.ys.ca;
import com.google.android.libraries.navigation.internal.ys.cf;
import com.google.android.libraries.navigation.internal.ys.cg;
import com.google.android.libraries.navigation.internal.yw.al;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class ab implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f26941a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ju.ab");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ab f26942b = new ab();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ab f26943c = new ab();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f26944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public final String f26945e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final cf f26946f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ez f26947g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.za.n f26948h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f26949i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final aa f26950j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ht.b f26951k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f26952l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ht.b f26953m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ht.b f26954n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final l f26955o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f26956p;

    private ab(al alVar, String str, String str2, cf cfVar, bk bkVar, ez ezVar, com.google.android.libraries.navigation.internal.za.n nVar, boolean z6, aa aaVar, com.google.android.libraries.navigation.internal.acy.b bVar) {
        this.f26951k = com.google.android.libraries.navigation.internal.ht.b.a(alVar);
        this.f26944d = str;
        this.f26945e = str2;
        this.f26952l = null;
        this.f26946f = cfVar;
        this.f26953m = new com.google.android.libraries.navigation.internal.ht.b(bkVar);
        this.f26947g = ezVar;
        this.f26948h = null;
        this.f26949i = false;
        this.f26955o = null;
        this.f26950j = aaVar;
        this.f26956p = null;
        this.f26954n = com.google.android.libraries.navigation.internal.ht.b.a(bVar);
    }

    public static y b(ab abVar) {
        y yVar = new y();
        yVar.f27001a = abVar.j();
        yVar.d(abVar.f26944d);
        yVar.f27002b = abVar.f26945e;
        bk bkVarF = abVar.f();
        if (bkVarF != null) {
            bb bbVar = (bb) bkVarF.H(5);
            bbVar.z(bkVarF);
            yVar.f27004d = (bj) bbVar;
        }
        yVar.f27005e = abVar.f26947g;
        yVar.i(abVar.h());
        yVar.f27008h.b(abVar.a());
        ((i) yVar.f27008h).f26975a = com.google.android.libraries.navigation.internal.ht.b.a(abVar.d());
        yVar.g(abVar.i());
        ((i) yVar.f27008h).f26977c = com.google.android.libraries.navigation.internal.ht.b.a(abVar.g());
        yVar.h(abVar.e());
        yVar.f27006f = null;
        com.google.android.libraries.navigation.internal.ht.b bVar = abVar.f26954n;
        com.google.android.libraries.navigation.internal.acy.b bVar2 = com.google.android.libraries.navigation.internal.acy.b.f14905a;
        yVar.f27009i = (com.google.android.libraries.navigation.internal.acy.b) com.google.android.libraries.navigation.internal.ht.b.e(bVar, (dg) bVar2.H(7), bVar2);
        yVar.f27007g = false;
        cf cfVar = abVar.f26946f;
        if (cfVar != null) {
            yVar.f27003c = cfVar;
        }
        return yVar;
    }

    public static ab c(cf cfVar) {
        y yVar = new y();
        yVar.f27003c = cfVar;
        return yVar.a();
    }

    public final int a() {
        return ((j) this.f26950j).f26983b;
    }

    public final com.google.android.libraries.navigation.internal.ys.t d() {
        com.google.android.libraries.navigation.internal.ys.t tVar = com.google.android.libraries.navigation.internal.ys.t.f40878a;
        return (com.google.android.libraries.navigation.internal.ys.t) com.google.android.libraries.navigation.internal.ht.b.e(((j) this.f26950j).f26984c, (dg) tVar.H(7), tVar);
    }

    public final bi e() {
        bi biVar = bi.f40740a;
        return (bi) com.google.android.libraries.navigation.internal.ht.b.e(((j) this.f26950j).f26987f, (dg) biVar.H(7), biVar);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ab) {
            ab abVar = (ab) obj;
            if (am.a(this.f26951k, abVar.f26951k) && am.a(this.f26944d, abVar.f26944d) && am.a(this.f26945e, abVar.f26945e) && am.a(null, null) && am.a(this.f26946f, abVar.f26946f) && am.a(f(), abVar.f()) && this.f26947g == abVar.f26947g && am.a(null, null) && am.a(null, null) && am.a(this.f26950j, abVar.f26950j) && am.a(null, null)) {
                return true;
            }
        }
        return false;
    }

    public final bk f() {
        bk bkVar = bk.f40756a;
        return (bk) this.f26953m.d((dg) bkVar.H(7), bkVar);
    }

    public final bv g() {
        bv bvVar = bv.f40785a;
        return (bv) com.google.android.libraries.navigation.internal.ht.b.e(((j) this.f26950j).f26986e, (dg) bvVar.H(7), bvVar);
    }

    public final ca h() {
        return ((j) this.f26950j).f26982a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{j(), this.f26944d, this.f26945e, null, this.f26946f, f(), this.f26947g, null, Boolean.FALSE, null, this.f26950j, null});
    }

    public final com.google.android.libraries.navigation.internal.yw.ac i() {
        com.google.android.libraries.navigation.internal.yw.ac acVar = com.google.android.libraries.navigation.internal.yw.ac.f41973a;
        return (com.google.android.libraries.navigation.internal.yw.ac) com.google.android.libraries.navigation.internal.ht.b.e(((j) this.f26950j).f26985d, (dg) acVar.H(7), acVar);
    }

    public final al j() {
        al alVar = al.f42010a;
        return (al) com.google.android.libraries.navigation.internal.ht.b.e(this.f26951k, (dg) alVar.H(7), alVar);
    }

    public final boolean k() {
        return (aq.c(this.f26944d) && aq.c(this.f26945e) && this.f26946f == null) ? false : true;
    }

    public final String toString() {
        bk bkVarF = f();
        ak akVar = new ak("Ue3LoggingCommonParams");
        akVar.h();
        akVar.g("uiState", j());
        String string = this.f26944d;
        com.google.android.libraries.navigation.internal.yw.b bVarA = k.a(string);
        com.google.android.libraries.navigation.internal.yu.ak akVar2 = null;
        if (bVarA != null) {
            int i7 = bVarA.f42052e;
            synchronized (com.google.android.libraries.navigation.internal.ys.x.f40889a) {
                try {
                    if (!com.google.android.libraries.navigation.internal.ys.x.f40890b) {
                        for (Field field : com.google.android.libraries.navigation.internal.ys.x.class.getFields()) {
                            int modifiers = field.getModifiers();
                            if (com.google.android.libraries.navigation.internal.ys.x.class.equals(field.getType()) && Modifier.isPublic(modifiers) && Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers)) {
                                try {
                                    throw null;
                                } catch (IllegalAccessException e7) {
                                    throw new RuntimeException(e7);
                                }
                            }
                        }
                        com.google.android.libraries.navigation.internal.ys.x.f40890b = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            cg aVar = (com.google.android.libraries.navigation.internal.ys.x) com.google.android.libraries.navigation.internal.ys.x.f40889a.get(new com.google.android.libraries.navigation.internal.ys.w(i7));
            if (aVar == null) {
                aVar = new com.google.android.libraries.navigation.internal.ady.a(i7);
            }
            string = bVarA.f42052e == aVar.a() ? Integer.toString(bVarA.f42052e) : String.format(Locale.US, "[%d] %d", Integer.valueOf(bVarA.f42052e), Integer.valueOf(aVar.a()));
        }
        akVar.g("dataElement", string);
        akVar.g("serverEi", this.f26945e);
        akVar.g("splitEventDataReference", null);
        cf cfVar = this.f26946f;
        akVar.g("visualElement", cfVar == null ? null : Integer.toString(cfVar.a()));
        akVar.g("prefetchUpgradeType", this.f26947g);
        akVar.g("clickFeatureFingerprint", null);
        akVar.g("clickFeatureFingerprintScrubbed", null);
        akVar.g("forcedExternalContext", null);
        akVar.g("impressionParams", this.f26950j);
        akVar.g("notificationMetadata", null);
        if ((bkVarF.f40758b & 128) != 0 && (akVar2 = bkVarF.f40760d) == null) {
            akVar2 = com.google.android.libraries.navigation.internal.yu.ak.f40972a;
        }
        akVar.g("bottomSheetParams", akVar2);
        return akVar.toString();
    }

    public /* synthetic */ ab(al alVar, String str, String str2, cf cfVar, bk bkVar, ez ezVar, com.google.android.libraries.navigation.internal.za.n nVar, boolean z6, aa aaVar, com.google.android.libraries.navigation.internal.acy.b bVar, byte[] bArr) {
        this(alVar, str, str2, cfVar, bkVar, ezVar, null, false, aaVar, bVar);
    }

    private ab() {
        this(null, null, null, null, bk.f40756a, null, null, false, aa.g().a(), null);
    }
}
