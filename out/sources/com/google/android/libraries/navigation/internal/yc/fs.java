package com.google.android.libraries.navigation.internal.yc;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class fs extends ee {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Object[] f39909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f39910e;

    public fs() {
        super(4);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ee, com.google.android.libraries.navigation.internal.yc.ef
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public fs c(Object obj) {
        com.google.android.libraries.navigation.internal.ya.ar.q(obj);
        if (this.f39909d != null) {
            int iJ = fu.j(this.f39852b);
            Object[] objArr = this.f39909d;
            if (iJ <= objArr.length) {
                int length = objArr.length - 1;
                int iHashCode = obj.hashCode();
                int iA = ed.a(iHashCode);
                while (true) {
                    int i7 = iA & length;
                    Object[] objArr2 = this.f39909d;
                    Object obj2 = objArr2[i7];
                    if (obj2 != null) {
                        if (obj2.equals(obj)) {
                            break;
                        }
                        iA = i7 + 1;
                    } else {
                        objArr2[i7] = obj;
                        this.f39910e += iHashCode;
                        super.b(obj);
                        break;
                    }
                }
                return this;
            }
        }
        this.f39909d = null;
        super.b(obj);
        return this;
    }

    public fs h(fs fsVar) {
        if (this.f39909d != null) {
            for (int i7 = 0; i7 < fsVar.f39852b; i7++) {
                Object obj = fsVar.f39851a[i7];
                Objects.requireNonNull(obj);
                c(obj);
            }
        } else {
            a(fsVar.f39851a, fsVar.f39852b);
        }
        return this;
    }

    public fu i() {
        fu fuVarL;
        int i7 = this.f39852b;
        if (i7 == 0) {
            return lx.f40159a;
        }
        if (i7 == 1) {
            Object obj = this.f39851a[0];
            Objects.requireNonNull(obj);
            return new mm(obj);
        }
        if (this.f39909d == null || fu.j(i7) != this.f39909d.length) {
            fuVarL = fu.l(this.f39852b, this.f39851a);
            this.f39852b = fuVarL.size();
        } else {
            int i8 = this.f39852b;
            Object[] objArrCopyOf = this.f39851a;
            if (fu.t(i8, objArrCopyOf.length)) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i8);
            }
            int i9 = this.f39910e;
            Object[] objArr = this.f39909d;
            fuVarL = new lx(objArrCopyOf, i9, objArr, objArr.length - 1, this.f39852b);
        }
        this.f39853c = true;
        this.f39909d = null;
        return fuVarL;
    }

    public final void j(Object... objArr) {
        if (this.f39909d == null) {
            super.d(objArr);
            return;
        }
        for (Object obj : objArr) {
            c(obj);
        }
    }

    public final void k(Iterable iterable) {
        com.google.android.libraries.navigation.internal.ya.ar.q(iterable);
        if (this.f39909d == null) {
            super.e(iterable);
            return;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            c(it.next());
        }
    }

    public final void l(Iterator it) {
        com.google.android.libraries.navigation.internal.ya.ar.q(it);
        while (it.hasNext()) {
            c(it.next());
        }
    }

    public fs(int i7) {
        super(i7);
        this.f39909d = new Object[fu.j(i7)];
    }
}
