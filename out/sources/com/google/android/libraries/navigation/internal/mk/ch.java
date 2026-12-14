package com.google.android.libraries.navigation.internal.mk;

import com.google.android.libraries.navigation.internal.yc.go;
import com.google.android.libraries.navigation.internal.yc.ll;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
public final class ch {
    public static com.google.android.libraries.navigation.internal.mp.k a(dd ddVar, com.google.android.libraries.navigation.internal.mp.k kVar, com.google.android.libraries.navigation.internal.mp.k kVar2) {
        com.google.android.libraries.navigation.internal.mp.m mVarA;
        com.google.android.libraries.navigation.internal.mp.m[] mVarArr = kVar.f28974a;
        int length = mVarArr.length;
        com.google.android.libraries.navigation.internal.mp.m[] mVarArr2 = kVar2.f28974a;
        com.google.android.libraries.navigation.internal.ya.ar.b(length == mVarArr2.length, "ifThenElse was called with incompatible thenNode and elseNode: each CompoundViewProperty should have the same number of PropertyNodes.");
        com.google.android.libraries.navigation.internal.mp.m[] mVarArr3 = (com.google.android.libraries.navigation.internal.mp.m[]) ll.a(mVarArr, length);
        for (int i7 = 0; i7 < mVarArr.length; i7++) {
            com.google.android.libraries.navigation.internal.mp.m mVar = mVarArr[i7];
            com.google.android.libraries.navigation.internal.mp.m mVar2 = mVarArr2[i7];
            if (mVar == null && mVar2 == null) {
                mVarA = null;
            } else {
                com.google.android.libraries.navigation.internal.mp.m rVar = com.google.android.libraries.navigation.internal.mp.m.f28975e;
                if (mVar == rVar && mVar2 == rVar) {
                    mVarA = rVar;
                } else if ((mVar instanceof com.google.android.libraries.navigation.internal.mp.w) && (mVar2 instanceof com.google.android.libraries.navigation.internal.mp.w)) {
                    rVar = new com.google.android.libraries.navigation.internal.mp.r(ddVar, (com.google.android.libraries.navigation.internal.mp.w) mVar, (com.google.android.libraries.navigation.internal.mp.w) mVar2);
                    mVarA = rVar;
                } else {
                    if (!(mVar instanceof com.google.android.libraries.navigation.internal.mp.k) || !(mVar2 instanceof com.google.android.libraries.navigation.internal.mp.k)) {
                        throw new IllegalArgumentException("ifThenElse was called with incompatible thenNode and elseNode: each PropertyNode in thenNode should be compatible with the corresponding PropertyNode in elseNode.");
                    }
                    mVarA = a(ddVar, (com.google.android.libraries.navigation.internal.mp.k) mVar, (com.google.android.libraries.navigation.internal.mp.k) mVar2);
                }
            }
            mVarArr3[i7] = mVarA;
        }
        return new com.google.android.libraries.navigation.internal.mp.k(mVarArr3);
    }

    public static com.google.android.libraries.navigation.internal.mp.w b(by byVar, com.google.android.libraries.navigation.internal.mp.w wVar, com.google.android.libraries.navigation.internal.mp.w wVar2) {
        return new com.google.android.libraries.navigation.internal.mp.r(da.b(byVar), wVar, wVar2);
    }

    public static com.google.android.libraries.navigation.internal.mp.w c(cw cwVar, by byVar) {
        return new com.google.android.libraries.navigation.internal.mp.v(cwVar, byVar, a.f28708e);
    }

    public static com.google.android.libraries.navigation.internal.mp.w d(cw cwVar, dd ddVar) {
        return new com.google.android.libraries.navigation.internal.mp.ac(cwVar, ddVar, a.f28708e);
    }

    public static com.google.android.libraries.navigation.internal.mp.w e(cw cwVar, Object obj) {
        return f(cwVar, obj, a.f28708e);
    }

    public static com.google.android.libraries.navigation.internal.mp.w f(cw cwVar, Object obj, cx cxVar) {
        return new com.google.android.libraries.navigation.internal.mp.t(cwVar, obj, cxVar, com.google.android.libraries.navigation.internal.mu.bi.a(obj));
    }

    public static boolean g(Object obj) {
        if (obj == null) {
            return true;
        }
        if (obj instanceof CharSequence) {
            return ((CharSequence) obj).length() == 0;
        }
        if (obj instanceof Collection) {
            return ((Collection) obj).isEmpty();
        }
        if (obj instanceof Iterable) {
            return go.h((Iterable) obj);
        }
        return false;
    }
}
