package com.google.android.libraries.navigation.internal.pa;

import com.google.android.libraries.navigation.internal.ps.bx;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f30969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ h f30970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f30971c = null;

    public d(h hVar, boolean z6) {
        this.f30969a = z6;
        this.f30970b = hVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pa.f
    public final void a(bx bxVar, int i7, Collection collection) {
        List listO;
        if (i7 == 0 && collection != null) {
            this.f30970b.f30972a.m(bxVar, collection);
            this.f30970b.a(collection);
        }
        synchronized (this.f30970b) {
            try {
                if (this.f30969a && i7 == 2) {
                    listO = this.f30971c;
                    if (listO == null) {
                        listO = (List) this.f30970b.f30976e.get(bxVar);
                    }
                    if (listO != null) {
                        listO = er.o(listO);
                    }
                } else {
                    if (this.f30971c == null) {
                        this.f30971c = (List) this.f30970b.f30976e.remove(bxVar);
                    }
                    listO = this.f30971c;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (listO != null) {
            Iterator it = listO.iterator();
            while (it.hasNext()) {
                ((f) it.next()).a(bxVar, i7, collection);
            }
        }
    }
}
