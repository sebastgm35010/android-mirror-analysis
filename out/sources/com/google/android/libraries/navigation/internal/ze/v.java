package com.google.android.libraries.navigation.internal.ze;

import com.google.android.libraries.navigation.internal.yc.eg;
import com.google.android.libraries.navigation.internal.yc.ht;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends x {
    public v(eg egVar, boolean z6) {
        super(egVar, z6);
        q();
    }

    @Override // com.google.android.libraries.navigation.internal.ze.x
    public final /* bridge */ /* synthetic */ Object t(List list) {
        ArrayList arrayListE = ht.e(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            w wVar = (w) it.next();
            arrayListE.add(wVar != null ? wVar.f42407a : null);
        }
        return Collections.unmodifiableList(arrayListE);
    }
}
