package com.google.android.libraries.navigation.internal.ug;

import android.content.Context;
import com.google.android.libraries.navigation.internal.bs.cg;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.cy;
import com.google.android.libraries.navigation.internal.sn.h;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.ye.j;
import com.google.android.libraries.navigation.internal.zp.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class d implements com.google.android.libraries.navigation.internal.uh.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final j f37452a = j.e("com.google.android.libraries.navigation.internal.ug.d");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f37453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f37454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f37455d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.tr.a f37456e;

    public d(Context context, g gVar) {
        this.f37453b = context;
        this.f37454c = gVar;
    }

    @Override // com.google.android.libraries.navigation.internal.cg.a
    public List<? extends com.google.android.libraries.navigation.internal.uh.a> a() {
        return this.f37455d;
    }

    @Override // com.google.android.libraries.navigation.internal.uh.c
    public com.google.android.libraries.navigation.internal.tr.a b() {
        return this.f37456e;
    }

    public g c() {
        return this.f37454c;
    }

    public CharSequence d() {
        return this.f37454c.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void e(h hVar, boolean z6, List<? extends com.google.android.libraries.navigation.internal.tr.a> list, cs csVar) {
        this.f37454c.d(hVar, z6);
        int i7 = 0;
        if (list.isEmpty()) {
            this.f37456e = null;
            ((com.google.android.libraries.navigation.internal.ye.h) f37452a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1874)).p("Unexpected state: no header steps.");
        } else {
            this.f37456e = list.get(0);
        }
        er erVarF = hVar.c().f34054b.F();
        Iterator<? extends com.google.android.libraries.navigation.internal.tr.a> it = list.iterator();
        int i8 = 0;
        while (it.hasNext()) {
            com.google.android.libraries.navigation.internal.bo.d.a aVarD = it.next().d();
            if (aVarD != null && aVarD.f20565a == l.DESTINATION) {
                i8++;
            }
        }
        if (i8 != this.f37455d.size()) {
            this.f37455d.clear();
        }
        ArrayList arrayList = new ArrayList();
        for (com.google.android.libraries.navigation.internal.tr.a aVar : list) {
            arrayList.add(aVar.n());
            com.google.android.libraries.navigation.internal.bo.d.a aVarD2 = aVar.d();
            if (aVarD2 != null && aVarD2.f20565a == l.DESTINATION) {
                int i9 = i7 + 1;
                String strT = ((cg) erVarF.get(i9)).T();
                if (this.f37455d.size() > i7) {
                    ((com.google.android.libraries.navigation.internal.uh.a) this.f37455d.get(i7)).i(strT, arrayList);
                } else {
                    a aVar2 = new a(this.f37453b, strT, i7, arrayList);
                    aVar2.h(csVar);
                    this.f37455d.add(aVar2);
                }
                arrayList = new ArrayList();
                i7 = i9;
            }
        }
        cy.a(this);
    }
}
