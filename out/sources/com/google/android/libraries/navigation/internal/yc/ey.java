package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class ey implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f39876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f39877b;

    public ey(ez ezVar) {
        Object[] objArr = new Object[ezVar.size()];
        Object[] objArr2 = new Object[ezVar.size()];
        nj njVarListIterator = ezVar.entrySet().listIterator();
        int i7 = 0;
        while (njVarListIterator.hasNext()) {
            Map.Entry entry = (Map.Entry) njVarListIterator.next();
            objArr[i7] = entry.getKey();
            objArr2[i7] = entry.getValue();
            i7++;
        }
        this.f39876a = objArr;
        this.f39877b = objArr2;
    }

    public ev a(int i7) {
        return new ev(i7);
    }

    final Object readResolve() {
        Object obj = this.f39876a;
        if (obj instanceof fu) {
            fu fuVar = (fu) obj;
            eg egVar = (eg) this.f39877b;
            ev evVarA = a(fuVar.size());
            nj njVarListIterator = fuVar.listIterator();
            nj njVarListIterator2 = egVar.listIterator();
            while (njVarListIterator.hasNext()) {
                evVarA.e(njVarListIterator.next(), njVarListIterator2.next());
            }
            return evVarA.d();
        }
        Object obj2 = this.f39877b;
        Object[] objArr = (Object[]) obj;
        ev evVarA2 = a(objArr.length);
        for (int i7 = 0; i7 < objArr.length; i7++) {
            evVarA2.e(objArr[i7], ((Object[]) obj2)[i7]);
        }
        return evVarA2.d();
    }
}
