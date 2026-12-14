package com.google.android.libraries.navigation.internal.wz;

import android.net.Uri;
import com.google.android.libraries.navigation.internal.yc.go;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.xg.a f39135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f39136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f39137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Uri f39138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Uri f39139e;

    public d(c cVar) {
        this.f39135a = cVar.f39130b;
        this.f39136b = cVar.f39131c;
        this.f39137c = cVar.f39132d;
        this.f39138d = cVar.f39133e;
        this.f39139e = cVar.f39134f;
    }

    public final List a(OutputStream outputStream) throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(outputStream);
        if (!this.f39137c.isEmpty()) {
            List list = this.f39137c;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                com.google.android.libraries.navigation.internal.xg.d dVarB = ((com.google.android.libraries.navigation.internal.xg.e) it.next()).b();
                if (dVarB != null) {
                    arrayList2.add(dVarB);
                }
            }
            b bVar = !arrayList2.isEmpty() ? new b(outputStream, arrayList2) : null;
            if (bVar != null) {
                arrayList.add(bVar);
            }
        }
        for (com.google.android.libraries.navigation.internal.xh.a aVar : this.f39136b) {
            arrayList.add(com.google.android.libraries.navigation.internal.xh.a.d((OutputStream) go.d(arrayList)));
        }
        Collections.reverse(arrayList);
        return arrayList;
    }
}
