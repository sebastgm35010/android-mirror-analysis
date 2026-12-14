package com.google.android.libraries.navigation.internal.rr;

import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.bs.bs;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private bn f34755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f34756b;

    public g(bs bsVar) {
        bn bnVarA = bsVar.a();
        this.f34755a = bnVarA;
        this.f34756b = bnVarA.A.indexOf(bsVar);
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final bs next() {
        bn bnVar = this.f34755a;
        ar.q(bnVar);
        bs bsVar = (bs) bnVar.A.get(this.f34756b);
        this.f34756b++;
        while (true) {
            bn bnVar2 = this.f34755a;
            if (bnVar2 == null || this.f34756b < bnVar2.A.size()) {
                break;
            }
            this.f34755a = this.f34755a.M;
            this.f34756b = 0;
        }
        return bsVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        bn bnVar = this.f34755a;
        return bnVar != null && this.f34756b < bnVar.A.size();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
