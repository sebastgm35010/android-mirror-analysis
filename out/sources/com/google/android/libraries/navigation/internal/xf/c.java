package com.google.android.libraries.navigation.internal.xf;

import com.google.android.libraries.navigation.internal.yc.go;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements com.google.android.libraries.navigation.internal.wz.e {
    public static final InputStream b(com.google.android.libraries.navigation.internal.wz.d dVar) throws IOException {
        InputStream inputStreamD = dVar.f39135a.d(dVar.f39139e);
        ArrayList arrayList = new ArrayList();
        arrayList.add(inputStreamD);
        if (!dVar.f39137c.isEmpty()) {
            List list = dVar.f39137c;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                com.google.android.libraries.navigation.internal.xg.c cVarA = ((com.google.android.libraries.navigation.internal.xg.e) it.next()).a();
                if (cVarA != null) {
                    arrayList2.add(cVarA);
                }
            }
            com.google.android.libraries.navigation.internal.wz.a aVar = !arrayList2.isEmpty() ? new com.google.android.libraries.navigation.internal.wz.a(inputStreamD, arrayList2) : null;
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        for (com.google.android.libraries.navigation.internal.xh.a aVar2 : dVar.f39136b) {
            arrayList.add(com.google.android.libraries.navigation.internal.xh.a.c((InputStream) go.d(arrayList)));
        }
        Collections.reverse(arrayList);
        return (InputStream) arrayList.get(0);
    }

    @Override // com.google.android.libraries.navigation.internal.wz.e
    public final /* bridge */ /* synthetic */ Object a(com.google.android.libraries.navigation.internal.wz.d dVar) throws IOException {
        return b(dVar);
    }
}
