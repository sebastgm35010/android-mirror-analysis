package com.google.android.libraries.navigation.internal.adh;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class at extends as {
    @Override // com.google.android.libraries.navigation.internal.adh.as
    public final int a(Map.Entry entry) {
        return ((bg) entry.getKey()).f15120b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.as
    public final av b(Object obj) {
        return ((be) obj).A;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.as
    public final av c(Object obj) {
        return ((be) obj).g();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.as
    public final Object d(ar arVar, cy cyVar, int i7) {
        return arVar.a(cyVar, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.as
    public final Object e(Object obj, dl dlVar, Object obj2, ar arVar, av avVar, Object obj3, ef efVar) throws IOException {
        Object objValueOf;
        Object objK;
        bh bhVar = (bh) obj2;
        int iA = bhVar.a();
        if (bhVar.b() != es.f15296n) {
            switch (bhVar.b().ordinal()) {
                case 0:
                    objValueOf = Double.valueOf(dlVar.a());
                    break;
                case 1:
                    objValueOf = Float.valueOf(dlVar.b());
                    break;
                case 2:
                    objValueOf = Long.valueOf(dlVar.k());
                    break;
                case 3:
                    objValueOf = Long.valueOf(dlVar.n());
                    break;
                case 4:
                    objValueOf = Integer.valueOf(dlVar.f());
                    break;
                case 5:
                    objValueOf = Long.valueOf(dlVar.j());
                    break;
                case 6:
                    objValueOf = Integer.valueOf(dlVar.e());
                    break;
                case 7:
                    objValueOf = Boolean.valueOf(dlVar.O());
                    break;
                case 8:
                    objValueOf = dlVar.u();
                    break;
                case 9:
                    if (!bhVar.f()) {
                        Object objK2 = avVar.k(bhVar.f15126d);
                        if (objK2 instanceof bi) {
                            dr drVarB = di.f15213a.b(objK2);
                            if (!((bi) objK2).G()) {
                                Object objE = drVarB.e();
                                drVarB.g(objE, objK2);
                                avVar.m(bhVar.f15126d, objE);
                                objK2 = objE;
                            }
                            dlVar.w(objK2, drVarB, arVar);
                            return obj3;
                        }
                    }
                    Class<?> cls = bhVar.f15125c.getClass();
                    ad adVar = (ad) dlVar;
                    adVar.N(3);
                    objValueOf = adVar.r(di.f15213a.a(cls), arVar);
                    break;
                case 10:
                    if (!bhVar.f()) {
                        Object objK3 = avVar.k(bhVar.f15126d);
                        if (objK3 instanceof bi) {
                            dr drVarB2 = di.f15213a.b(objK3);
                            if (!((bi) objK3).G()) {
                                Object objE2 = drVarB2.e();
                                drVarB2.g(objE2, objK3);
                                avVar.m(bhVar.f15126d, objE2);
                                objK3 = objE2;
                            }
                            dlVar.x(objK3, drVarB2, arVar);
                            return obj3;
                        }
                    }
                    objValueOf = dlVar.t(bhVar.f15125c.getClass(), arVar);
                    break;
                case 11:
                    objValueOf = dlVar.o();
                    break;
                case 12:
                    objValueOf = Integer.valueOf(dlVar.i());
                    break;
                case 13:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 14:
                    objValueOf = Integer.valueOf(dlVar.g());
                    break;
                case 15:
                    objValueOf = Long.valueOf(dlVar.l());
                    break;
                case 16:
                    objValueOf = Integer.valueOf(dlVar.h());
                    break;
                case 17:
                    objValueOf = Long.valueOf(dlVar.m());
                    break;
                default:
                    objValueOf = null;
                    break;
            }
        } else {
            int iF = dlVar.f();
            if (bhVar.f15126d.f15119a.a(iF) == null) {
                return dt.l(obj, iA, iF, obj3, efVar);
            }
            objValueOf = Integer.valueOf(iF);
        }
        if (bhVar.f()) {
            avVar.l(bhVar.f15126d, objValueOf);
        } else {
            int iOrdinal = bhVar.b().ordinal();
            if ((iOrdinal == 9 || iOrdinal == 10) && (objK = avVar.k(bhVar.f15126d)) != null) {
                Charset charset = ca.f15142a;
                objValueOf = ((cy) objK).aH().l((cy) objValueOf).w();
            }
            avVar.m(bhVar.f15126d, objValueOf);
        }
        return obj3;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.as
    public final void f(Object obj) {
        b(obj).e();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.as
    public final void g(dl dlVar, Object obj, ar arVar, av avVar) throws IOException {
        bh bhVar = (bh) obj;
        avVar.m(bhVar.f15126d, dlVar.t(bhVar.f15125c.getClass(), arVar));
    }

    @Override // com.google.android.libraries.navigation.internal.adh.as
    public final void h(x xVar, Object obj, ar arVar, av avVar) throws IOException {
        bh bhVar = (bh) obj;
        cx cxVarAk = bhVar.f15125c.ak();
        ac acVarK = xVar.k();
        cxVarAk.p(acVarK, arVar);
        avVar.m(bhVar.f15126d, cxVarAk.w());
        acVarK.z(0);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.as
    public final void i(ev evVar, Map.Entry entry) throws IOException {
        bg bgVar = (bg) entry.getKey();
        if (!bgVar.f15122d) {
            es esVar = es.f15283a;
            switch (bgVar.f15121c.ordinal()) {
                case 0:
                    evVar.c(bgVar.f15120b, ((Double) entry.getValue()).doubleValue());
                    break;
                case 1:
                    evVar.h(bgVar.f15120b, ((Float) entry.getValue()).floatValue());
                    break;
                case 2:
                    evVar.k(bgVar.f15120b, ((Long) entry.getValue()).longValue());
                    break;
                case 3:
                    evVar.u(bgVar.f15120b, ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    evVar.j(bgVar.f15120b, ((Integer) entry.getValue()).intValue());
                    break;
                case 5:
                    evVar.g(bgVar.f15120b, ((Long) entry.getValue()).longValue());
                    break;
                case 6:
                    evVar.f(bgVar.f15120b, ((Integer) entry.getValue()).intValue());
                    break;
                case 7:
                    evVar.a(bgVar.f15120b, ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 8:
                    evVar.s(bgVar.f15120b, (String) entry.getValue());
                    break;
                case 9:
                    evVar.i(bgVar.f15120b, entry.getValue(), di.f15213a.a(entry.getValue().getClass()));
                    break;
                case 10:
                    evVar.l(bgVar.f15120b, entry.getValue(), di.f15213a.a(entry.getValue().getClass()));
                    break;
                case 11:
                    evVar.b(bgVar.f15120b, (x) entry.getValue());
                    break;
                case 12:
                    evVar.t(bgVar.f15120b, ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    evVar.j(bgVar.f15120b, ((Integer) entry.getValue()).intValue());
                    break;
                case 14:
                    evVar.n(bgVar.f15120b, ((Integer) entry.getValue()).intValue());
                    break;
                case 15:
                    evVar.o(bgVar.f15120b, ((Long) entry.getValue()).longValue());
                    break;
                case 16:
                    evVar.p(bgVar.f15120b, ((Integer) entry.getValue()).intValue());
                    break;
                case 17:
                    evVar.q(bgVar.f15120b, ((Long) entry.getValue()).longValue());
                    break;
            }
        }
        es esVar2 = es.f15283a;
        switch (bgVar.f15121c.ordinal()) {
            case 0:
                dt.q(bgVar.f15120b, (List) entry.getValue(), evVar, false);
                break;
            case 1:
                dt.u(bgVar.f15120b, (List) entry.getValue(), evVar, false);
                break;
            case 2:
                dt.x(bgVar.f15120b, (List) entry.getValue(), evVar, false);
                break;
            case 3:
                dt.F(bgVar.f15120b, (List) entry.getValue(), evVar, false);
                break;
            case 4:
                dt.w(bgVar.f15120b, (List) entry.getValue(), evVar, false);
                break;
            case 5:
                dt.t(bgVar.f15120b, (List) entry.getValue(), evVar, false);
                break;
            case 6:
                dt.s(bgVar.f15120b, (List) entry.getValue(), evVar, false);
                break;
            case 7:
                dt.o(bgVar.f15120b, (List) entry.getValue(), evVar, false);
                break;
            case 8:
                dt.D(bgVar.f15120b, (List) entry.getValue(), evVar);
                break;
            case 9:
                List list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    dt.v(bgVar.f15120b, (List) entry.getValue(), evVar, di.f15213a.a(list.get(0).getClass()));
                    break;
                }
                break;
            case 10:
                List list2 = (List) entry.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    dt.y(bgVar.f15120b, (List) entry.getValue(), evVar, di.f15213a.a(list2.get(0).getClass()));
                    break;
                }
                break;
            case 11:
                dt.p(bgVar.f15120b, (List) entry.getValue(), evVar);
                break;
            case 12:
                dt.E(bgVar.f15120b, (List) entry.getValue(), evVar, false);
                break;
            case 13:
                dt.w(bgVar.f15120b, (List) entry.getValue(), evVar, false);
                break;
            case 14:
                dt.z(bgVar.f15120b, (List) entry.getValue(), evVar, false);
                break;
            case 15:
                dt.A(bgVar.f15120b, (List) entry.getValue(), evVar, false);
                break;
            case 16:
                dt.B(bgVar.f15120b, (List) entry.getValue(), evVar, false);
                break;
            case 17:
                dt.C(bgVar.f15120b, (List) entry.getValue(), evVar, false);
                break;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.as
    public final boolean j(cy cyVar) {
        return cyVar instanceof be;
    }
}
