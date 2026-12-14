package com.google.android.libraries.navigation.internal.ze;

import com.google.android.libraries.navigation.internal.yc.eg;
import com.google.android.libraries.navigation.internal.yc.ht;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
abstract class x extends n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f42408b;

    public x(eg egVar, boolean z6) {
        super(egVar, z6, true);
        List listEmptyList = egVar.isEmpty() ? Collections.emptyList() : ht.e(egVar.size());
        for (int i7 = 0; i7 < egVar.size(); i7++) {
            listEmptyList.add(null);
        }
        this.f42408b = listEmptyList;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.n
    public final void g(int i7, Object obj) {
        List list = this.f42408b;
        if (list != null) {
            list.set(i7, new w(obj));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ze.n
    public final void i() {
        List list = this.f42408b;
        if (list != null) {
            d(t(list));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ze.n
    public final void s(m mVar) {
        super.s(mVar);
        this.f42408b = null;
    }

    public abstract Object t(List list);
}
