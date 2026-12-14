package com.google.android.libraries.navigation.internal.adh;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class dt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ef f15243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ef f15244b;

    static {
        di diVar = di.f15213a;
        f15244b = null;
        f15243a = new eh();
    }

    public static void A(int i7, List list, ev evVar, boolean z6) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i8 = 0;
        if (!(list instanceof cm)) {
            if (!z6) {
                while (i8 < list.size()) {
                    ((aj) evVar).f15057a.k(i7, ((Long) list.get(i8)).longValue());
                    i8++;
                }
                return;
            }
            aj ajVar = (aj) evVar;
            ajVar.f15057a.u(i7, 2);
            int i9 = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                i9 += 8;
            }
            ajVar.f15057a.w(i9);
            while (i8 < list.size()) {
                ajVar.f15057a.l(((Long) list.get(i8)).longValue());
                i8++;
            }
            return;
        }
        cm cmVar = (cm) list;
        if (!z6) {
            while (i8 < cmVar.f15174b) {
                ((aj) evVar).f15057a.k(i7, cmVar.a(i8));
                i8++;
            }
            return;
        }
        aj ajVar2 = (aj) evVar;
        ajVar2.f15057a.u(i7, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < cmVar.f15174b; i12++) {
            cmVar.a(i12);
            i11 += 8;
        }
        ajVar2.f15057a.w(i11);
        while (i8 < cmVar.f15174b) {
            ajVar2.f15057a.l(cmVar.a(i8));
            i8++;
        }
    }

    public static void B(int i7, List list, ev evVar, boolean z6) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i8 = 0;
        if (!(list instanceof bj)) {
            if (!z6) {
                while (i8 < list.size()) {
                    ((aj) evVar).f15057a.aj(i7, ((Integer) list.get(i8)).intValue());
                    i8++;
                }
                return;
            }
            aj ajVar = (aj) evVar;
            ajVar.f15057a.u(i7, 2);
            int iP = 0;
            for (int i9 = 0; i9 < list.size(); i9++) {
                iP += ai.P(((Integer) list.get(i9)).intValue());
            }
            ajVar.f15057a.w(iP);
            while (i8 < list.size()) {
                ajVar.f15057a.ak(((Integer) list.get(i8)).intValue());
                i8++;
            }
            return;
        }
        bj bjVar = (bj) list;
        if (!z6) {
            while (i8 < bjVar.f15128b) {
                ((aj) evVar).f15057a.aj(i7, bjVar.d(i8));
                i8++;
            }
            return;
        }
        aj ajVar2 = (aj) evVar;
        ajVar2.f15057a.u(i7, 2);
        int iP2 = 0;
        for (int i10 = 0; i10 < bjVar.f15128b; i10++) {
            iP2 += ai.P(bjVar.d(i10));
        }
        ajVar2.f15057a.w(iP2);
        while (i8 < bjVar.f15128b) {
            ajVar2.f15057a.ak(bjVar.d(i8));
            i8++;
        }
    }

    public static void C(int i7, List list, ev evVar, boolean z6) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i8 = 0;
        if (!(list instanceof cm)) {
            if (!z6) {
                while (i8 < list.size()) {
                    ((aj) evVar).f15057a.al(i7, ((Long) list.get(i8)).longValue());
                    i8++;
                }
                return;
            }
            aj ajVar = (aj) evVar;
            ajVar.f15057a.u(i7, 2);
            int iR = 0;
            for (int i9 = 0; i9 < list.size(); i9++) {
                iR += ai.R(((Long) list.get(i9)).longValue());
            }
            ajVar.f15057a.w(iR);
            while (i8 < list.size()) {
                ajVar.f15057a.am(((Long) list.get(i8)).longValue());
                i8++;
            }
            return;
        }
        cm cmVar = (cm) list;
        if (!z6) {
            while (i8 < cmVar.f15174b) {
                ((aj) evVar).f15057a.al(i7, cmVar.a(i8));
                i8++;
            }
            return;
        }
        aj ajVar2 = (aj) evVar;
        ajVar2.f15057a.u(i7, 2);
        int iR2 = 0;
        for (int i10 = 0; i10 < cmVar.f15174b; i10++) {
            iR2 += ai.R(cmVar.a(i10));
        }
        ajVar2.f15057a.w(iR2);
        while (i8 < cmVar.f15174b) {
            ajVar2.f15057a.am(cmVar.a(i8));
            i8++;
        }
    }

    public static void D(int i7, List list, ev evVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i8 = 0;
        if (!(list instanceof cj)) {
            while (i8 < list.size()) {
                ((aj) evVar).f15057a.s(i7, (String) list.get(i8));
                i8++;
            }
            return;
        }
        cj cjVar = (cj) list;
        while (i8 < list.size()) {
            Object objC = cjVar.c();
            if (objC instanceof String) {
                ((aj) evVar).f15057a.s(i7, (String) objC);
            } else {
                ((aj) evVar).f15057a.az(i7, (x) objC);
            }
            i8++;
        }
    }

    public static void E(int i7, List list, ev evVar, boolean z6) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i8 = 0;
        if (!(list instanceof bj)) {
            if (!z6) {
                while (i8 < list.size()) {
                    ((aj) evVar).f15057a.v(i7, ((Integer) list.get(i8)).intValue());
                    i8++;
                }
                return;
            }
            aj ajVar = (aj) evVar;
            ajVar.f15057a.u(i7, 2);
            int iW = 0;
            for (int i9 = 0; i9 < list.size(); i9++) {
                iW += ai.W(((Integer) list.get(i9)).intValue());
            }
            ajVar.f15057a.w(iW);
            while (i8 < list.size()) {
                ajVar.f15057a.w(((Integer) list.get(i8)).intValue());
                i8++;
            }
            return;
        }
        bj bjVar = (bj) list;
        if (!z6) {
            while (i8 < bjVar.f15128b) {
                ((aj) evVar).f15057a.v(i7, bjVar.d(i8));
                i8++;
            }
            return;
        }
        aj ajVar2 = (aj) evVar;
        ajVar2.f15057a.u(i7, 2);
        int iW2 = 0;
        for (int i10 = 0; i10 < bjVar.f15128b; i10++) {
            iW2 += ai.W(bjVar.d(i10));
        }
        ajVar2.f15057a.w(iW2);
        while (i8 < bjVar.f15128b) {
            ajVar2.f15057a.w(bjVar.d(i8));
            i8++;
        }
    }

    public static void F(int i7, List list, ev evVar, boolean z6) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i8 = 0;
        if (!(list instanceof cm)) {
            if (!z6) {
                while (i8 < list.size()) {
                    ((aj) evVar).f15057a.x(i7, ((Long) list.get(i8)).longValue());
                    i8++;
                }
                return;
            }
            aj ajVar = (aj) evVar;
            ajVar.f15057a.u(i7, 2);
            int iY = 0;
            for (int i9 = 0; i9 < list.size(); i9++) {
                iY += ai.Y(((Long) list.get(i9)).longValue());
            }
            ajVar.f15057a.w(iY);
            while (i8 < list.size()) {
                ajVar.f15057a.y(((Long) list.get(i8)).longValue());
                i8++;
            }
            return;
        }
        cm cmVar = (cm) list;
        if (!z6) {
            while (i8 < cmVar.f15174b) {
                ((aj) evVar).f15057a.x(i7, cmVar.a(i8));
                i8++;
            }
            return;
        }
        aj ajVar2 = (aj) evVar;
        ajVar2.f15057a.u(i7, 2);
        int iY2 = 0;
        for (int i10 = 0; i10 < cmVar.f15174b; i10++) {
            iY2 += ai.Y(cmVar.a(i10));
        }
        ajVar2.f15057a.w(iY2);
        while (i8 < cmVar.f15174b) {
            ajVar2.f15057a.y(cmVar.a(i8));
            i8++;
        }
    }

    static boolean G(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static int H(int i7, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * ai.ap(i7);
    }

    static int I(int i7, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * ai.aq(i7);
    }

    static int a(List list) {
        int iG;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof bj) {
            bj bjVar = (bj) list;
            iG = 0;
            while (i7 < size) {
                iG += ai.G(bjVar.d(i7));
                i7++;
            }
        } else {
            iG = 0;
            while (i7 < size) {
                iG += ai.G(((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
        return iG;
    }

    static int b(List list) {
        return list.size() * 4;
    }

    static int c(List list) {
        return list.size() * 8;
    }

    static int d(List list) {
        int iG;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof bj) {
            bj bjVar = (bj) list;
            iG = 0;
            while (i7 < size) {
                iG += ai.G(bjVar.d(i7));
                i7++;
            }
        } else {
            iG = 0;
            while (i7 < size) {
                iG += ai.G(((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
        return iG;
    }

    static int e(List list) {
        int iY;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof cm) {
            cm cmVar = (cm) list;
            iY = 0;
            while (i7 < size) {
                iY += ai.Y(cmVar.a(i7));
                i7++;
            }
        } else {
            iY = 0;
            while (i7 < size) {
                iY += ai.Y(((Long) list.get(i7)).longValue());
                i7++;
            }
        }
        return iY;
    }

    static int f(int i7, Object obj, dr drVar) {
        return obj instanceof ci ? ai.I(i7, (ci) obj) : ai.U(i7) + ai.M((cy) obj, drVar);
    }

    static int g(List list) {
        int iP;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof bj) {
            bj bjVar = (bj) list;
            iP = 0;
            while (i7 < size) {
                iP += ai.P(bjVar.d(i7));
                i7++;
            }
        } else {
            iP = 0;
            while (i7 < size) {
                iP += ai.P(((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
        return iP;
    }

    static int h(List list) {
        int iR;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof cm) {
            cm cmVar = (cm) list;
            iR = 0;
            while (i7 < size) {
                iR += ai.R(cmVar.a(i7));
                i7++;
            }
        } else {
            iR = 0;
            while (i7 < size) {
                iR += ai.R(((Long) list.get(i7)).longValue());
                i7++;
            }
        }
        return iR;
    }

    static int i(List list) {
        int iW;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof bj) {
            bj bjVar = (bj) list;
            iW = 0;
            while (i7 < size) {
                iW += ai.W(bjVar.d(i7));
                i7++;
            }
        } else {
            iW = 0;
            while (i7 < size) {
                iW += ai.W(((Integer) list.get(i7)).intValue());
                i7++;
            }
        }
        return iW;
    }

    static int j(List list) {
        int iY;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof cm) {
            cm cmVar = (cm) list;
            iY = 0;
            while (i7 < size) {
                iY += ai.Y(cmVar.a(i7));
                i7++;
            }
        } else {
            iY = 0;
            while (i7 < size) {
                iY += ai.Y(((Long) list.get(i7)).longValue());
                i7++;
            }
        }
        return iY;
    }

    static Object k(Object obj, int i7, List list, bo boVar, Object obj2, ef efVar) {
        if (boVar == null) {
            return obj2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i8 = 0;
            for (int i9 = 0; i9 < size; i9++) {
                Integer num = (Integer) list.get(i9);
                int iIntValue = num.intValue();
                if (boVar.a(iIntValue)) {
                    if (i9 != i8) {
                        list.set(i8, num);
                    }
                    i8++;
                } else {
                    obj2 = l(obj, i7, iIntValue, obj2, efVar);
                }
            }
            if (i8 != size) {
                list.subList(i8, size).clear();
                return obj2;
            }
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = ((Integer) it.next()).intValue();
                if (!boVar.a(iIntValue2)) {
                    obj2 = l(obj, i7, iIntValue2, obj2, efVar);
                    it.remove();
                }
            }
        }
        return obj2;
    }

    static Object l(Object obj, int i7, int i8, Object obj2, ef efVar) {
        if (obj2 == null) {
            obj2 = efVar.c(obj);
        }
        efVar.l(obj2, i7, i8);
        return obj2;
    }

    static void m(as asVar, Object obj, Object obj2) {
        av avVarB = asVar.b(obj2);
        if (avVarB.h()) {
            return;
        }
        av avVarC = asVar.c(obj);
        int iA = avVarB.f15076b.a();
        for (int i7 = 0; i7 < iA; i7++) {
            avVarC.f(avVarB.f15076b.e(i7));
        }
        Iterator it = avVarB.f15076b.b().iterator();
        while (it.hasNext()) {
            avVarC.f((Map.Entry) it.next());
        }
    }

    static void n(ef efVar, Object obj, Object obj2) {
        efVar.o(obj, efVar.e(efVar.d(obj), efVar.d(obj2)));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void o(int i7, List list, ev evVar, boolean z6) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i8 = 0;
        if (!(list instanceof m)) {
            if (!z6) {
                while (i8 < list.size()) {
                    ((aj) evVar).f15057a.ay(i7, ((Boolean) list.get(i8)).booleanValue());
                    i8++;
                }
                return;
            }
            aj ajVar = (aj) evVar;
            ajVar.f15057a.u(i7, 2);
            int i9 = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                ((Boolean) list.get(i10)).booleanValue();
                i9++;
            }
            ajVar.f15057a.w(i9);
            while (i8 < list.size()) {
                ajVar.f15057a.ax(((Boolean) list.get(i8)).booleanValue() ? (byte) 1 : (byte) 0);
                i8++;
            }
            return;
        }
        m mVar = (m) list;
        if (!z6) {
            while (i8 < mVar.f15328b) {
                ((aj) evVar).f15057a.ay(i7, mVar.g(i8));
                i8++;
            }
            return;
        }
        aj ajVar2 = (aj) evVar;
        ajVar2.f15057a.u(i7, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < mVar.f15328b; i12++) {
            mVar.g(i12);
            i11++;
        }
        ajVar2.f15057a.w(i11);
        while (i8 < mVar.f15328b) {
            ajVar2.f15057a.ax(mVar.g(i8) ? (byte) 1 : (byte) 0);
            i8++;
        }
    }

    public static void p(int i7, List list, ev evVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((aj) evVar).f15057a.az(i7, (x) list.get(i8));
        }
    }

    public static void q(int i7, List list, ev evVar, boolean z6) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i8 = 0;
        if (!(list instanceof ak)) {
            if (!z6) {
                while (i8 < list.size()) {
                    ((aj) evVar).f15057a.ae(i7, ((Double) list.get(i8)).doubleValue());
                    i8++;
                }
                return;
            }
            aj ajVar = (aj) evVar;
            ajVar.f15057a.u(i7, 2);
            int i9 = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                i9 += 8;
            }
            ajVar.f15057a.w(i9);
            while (i8 < list.size()) {
                ajVar.f15057a.af(((Double) list.get(i8)).doubleValue());
                i8++;
            }
            return;
        }
        ak akVar = (ak) list;
        if (!z6) {
            while (i8 < akVar.f15059b) {
                ((aj) evVar).f15057a.ae(i7, akVar.d(i8));
                i8++;
            }
            return;
        }
        aj ajVar2 = (aj) evVar;
        ajVar2.f15057a.u(i7, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < akVar.f15059b; i12++) {
            akVar.d(i12);
            i11 += 8;
        }
        ajVar2.f15057a.w(i11);
        while (i8 < akVar.f15059b) {
            ajVar2.f15057a.af(akVar.d(i8));
            i8++;
        }
    }

    public static void r(int i7, List list, ev evVar, boolean z6) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i8 = 0;
        if (!(list instanceof bj)) {
            if (!z6) {
                while (i8 < list.size()) {
                    ((aj) evVar).f15057a.m(i7, ((Integer) list.get(i8)).intValue());
                    i8++;
                }
                return;
            }
            aj ajVar = (aj) evVar;
            ajVar.f15057a.u(i7, 2);
            int iG = 0;
            for (int i9 = 0; i9 < list.size(); i9++) {
                iG += ai.G(((Integer) list.get(i9)).intValue());
            }
            ajVar.f15057a.w(iG);
            while (i8 < list.size()) {
                ajVar.f15057a.n(((Integer) list.get(i8)).intValue());
                i8++;
            }
            return;
        }
        bj bjVar = (bj) list;
        if (!z6) {
            while (i8 < bjVar.f15128b) {
                ((aj) evVar).f15057a.m(i7, bjVar.d(i8));
                i8++;
            }
            return;
        }
        aj ajVar2 = (aj) evVar;
        ajVar2.f15057a.u(i7, 2);
        int iG2 = 0;
        for (int i10 = 0; i10 < bjVar.f15128b; i10++) {
            iG2 += ai.G(bjVar.d(i10));
        }
        ajVar2.f15057a.w(iG2);
        while (i8 < bjVar.f15128b) {
            ajVar2.f15057a.n(bjVar.d(i8));
            i8++;
        }
    }

    public static void s(int i7, List list, ev evVar, boolean z6) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i8 = 0;
        if (!(list instanceof bj)) {
            if (!z6) {
                while (i8 < list.size()) {
                    ((aj) evVar).f15057a.i(i7, ((Integer) list.get(i8)).intValue());
                    i8++;
                }
                return;
            }
            aj ajVar = (aj) evVar;
            ajVar.f15057a.u(i7, 2);
            int i9 = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                i9 += 4;
            }
            ajVar.f15057a.w(i9);
            while (i8 < list.size()) {
                ajVar.f15057a.j(((Integer) list.get(i8)).intValue());
                i8++;
            }
            return;
        }
        bj bjVar = (bj) list;
        if (!z6) {
            while (i8 < bjVar.f15128b) {
                ((aj) evVar).f15057a.i(i7, bjVar.d(i8));
                i8++;
            }
            return;
        }
        aj ajVar2 = (aj) evVar;
        ajVar2.f15057a.u(i7, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < bjVar.f15128b; i12++) {
            bjVar.d(i12);
            i11 += 4;
        }
        ajVar2.f15057a.w(i11);
        while (i8 < bjVar.f15128b) {
            ajVar2.f15057a.j(bjVar.d(i8));
            i8++;
        }
    }

    public static void t(int i7, List list, ev evVar, boolean z6) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i8 = 0;
        if (!(list instanceof cm)) {
            if (!z6) {
                while (i8 < list.size()) {
                    ((aj) evVar).f15057a.k(i7, ((Long) list.get(i8)).longValue());
                    i8++;
                }
                return;
            }
            aj ajVar = (aj) evVar;
            ajVar.f15057a.u(i7, 2);
            int i9 = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                i9 += 8;
            }
            ajVar.f15057a.w(i9);
            while (i8 < list.size()) {
                ajVar.f15057a.l(((Long) list.get(i8)).longValue());
                i8++;
            }
            return;
        }
        cm cmVar = (cm) list;
        if (!z6) {
            while (i8 < cmVar.f15174b) {
                ((aj) evVar).f15057a.k(i7, cmVar.a(i8));
                i8++;
            }
            return;
        }
        aj ajVar2 = (aj) evVar;
        ajVar2.f15057a.u(i7, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < cmVar.f15174b; i12++) {
            cmVar.a(i12);
            i11 += 8;
        }
        ajVar2.f15057a.w(i11);
        while (i8 < cmVar.f15174b) {
            ajVar2.f15057a.l(cmVar.a(i8));
            i8++;
        }
    }

    public static void u(int i7, List list, ev evVar, boolean z6) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i8 = 0;
        if (!(list instanceof ay)) {
            if (!z6) {
                while (i8 < list.size()) {
                    ((aj) evVar).f15057a.ag(i7, ((Float) list.get(i8)).floatValue());
                    i8++;
                }
                return;
            }
            aj ajVar = (aj) evVar;
            ajVar.f15057a.u(i7, 2);
            int i9 = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                i9 += 4;
            }
            ajVar.f15057a.w(i9);
            while (i8 < list.size()) {
                ajVar.f15057a.ah(((Float) list.get(i8)).floatValue());
                i8++;
            }
            return;
        }
        ay ayVar = (ay) list;
        if (!z6) {
            while (i8 < ayVar.f15112b) {
                ((aj) evVar).f15057a.ag(i7, ayVar.d(i8));
                i8++;
            }
            return;
        }
        aj ajVar2 = (aj) evVar;
        ajVar2.f15057a.u(i7, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < ayVar.f15112b; i12++) {
            ayVar.d(i12);
            i11 += 4;
        }
        ajVar2.f15057a.w(i11);
        while (i8 < ayVar.f15112b) {
            ajVar2.f15057a.ah(ayVar.d(i8));
            i8++;
        }
    }

    public static void v(int i7, List list, ev evVar, dr drVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((aj) evVar).i(i7, list.get(i8), drVar);
        }
    }

    public static void w(int i7, List list, ev evVar, boolean z6) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i8 = 0;
        if (!(list instanceof bj)) {
            if (!z6) {
                while (i8 < list.size()) {
                    ((aj) evVar).f15057a.m(i7, ((Integer) list.get(i8)).intValue());
                    i8++;
                }
                return;
            }
            aj ajVar = (aj) evVar;
            ajVar.f15057a.u(i7, 2);
            int iG = 0;
            for (int i9 = 0; i9 < list.size(); i9++) {
                iG += ai.G(((Integer) list.get(i9)).intValue());
            }
            ajVar.f15057a.w(iG);
            while (i8 < list.size()) {
                ajVar.f15057a.n(((Integer) list.get(i8)).intValue());
                i8++;
            }
            return;
        }
        bj bjVar = (bj) list;
        if (!z6) {
            while (i8 < bjVar.f15128b) {
                ((aj) evVar).f15057a.m(i7, bjVar.d(i8));
                i8++;
            }
            return;
        }
        aj ajVar2 = (aj) evVar;
        ajVar2.f15057a.u(i7, 2);
        int iG2 = 0;
        for (int i10 = 0; i10 < bjVar.f15128b; i10++) {
            iG2 += ai.G(bjVar.d(i10));
        }
        ajVar2.f15057a.w(iG2);
        while (i8 < bjVar.f15128b) {
            ajVar2.f15057a.n(bjVar.d(i8));
            i8++;
        }
    }

    public static void x(int i7, List list, ev evVar, boolean z6) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i8 = 0;
        if (!(list instanceof cm)) {
            if (!z6) {
                while (i8 < list.size()) {
                    ((aj) evVar).f15057a.x(i7, ((Long) list.get(i8)).longValue());
                    i8++;
                }
                return;
            }
            aj ajVar = (aj) evVar;
            ajVar.f15057a.u(i7, 2);
            int iY = 0;
            for (int i9 = 0; i9 < list.size(); i9++) {
                iY += ai.Y(((Long) list.get(i9)).longValue());
            }
            ajVar.f15057a.w(iY);
            while (i8 < list.size()) {
                ajVar.f15057a.y(((Long) list.get(i8)).longValue());
                i8++;
            }
            return;
        }
        cm cmVar = (cm) list;
        if (!z6) {
            while (i8 < cmVar.f15174b) {
                ((aj) evVar).f15057a.x(i7, cmVar.a(i8));
                i8++;
            }
            return;
        }
        aj ajVar2 = (aj) evVar;
        ajVar2.f15057a.u(i7, 2);
        int iY2 = 0;
        for (int i10 = 0; i10 < cmVar.f15174b; i10++) {
            iY2 += ai.Y(cmVar.a(i10));
        }
        ajVar2.f15057a.w(iY2);
        while (i8 < cmVar.f15174b) {
            ajVar2.f15057a.y(cmVar.a(i8));
            i8++;
        }
    }

    public static void y(int i7, List list, ev evVar, dr drVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i8 = 0; i8 < list.size(); i8++) {
            ((aj) evVar).l(i7, list.get(i8), drVar);
        }
    }

    public static void z(int i7, List list, ev evVar, boolean z6) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        int i8 = 0;
        if (!(list instanceof bj)) {
            if (!z6) {
                while (i8 < list.size()) {
                    ((aj) evVar).f15057a.i(i7, ((Integer) list.get(i8)).intValue());
                    i8++;
                }
                return;
            }
            aj ajVar = (aj) evVar;
            ajVar.f15057a.u(i7, 2);
            int i9 = 0;
            for (int i10 = 0; i10 < list.size(); i10++) {
                i9 += 4;
            }
            ajVar.f15057a.w(i9);
            while (i8 < list.size()) {
                ajVar.f15057a.j(((Integer) list.get(i8)).intValue());
                i8++;
            }
            return;
        }
        bj bjVar = (bj) list;
        if (!z6) {
            while (i8 < bjVar.f15128b) {
                ((aj) evVar).f15057a.i(i7, bjVar.d(i8));
                i8++;
            }
            return;
        }
        aj ajVar2 = (aj) evVar;
        ajVar2.f15057a.u(i7, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < bjVar.f15128b; i12++) {
            bjVar.d(i12);
            i11 += 4;
        }
        ajVar2.f15057a.w(i11);
        while (i8 < bjVar.f15128b) {
            ajVar2.f15057a.j(bjVar.d(i8));
            i8++;
        }
    }
}
