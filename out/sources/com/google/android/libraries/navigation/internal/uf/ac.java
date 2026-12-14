package com.google.android.libraries.navigation.internal.uf;

import com.google.android.apps.gmm.base.components.gmmrecyclerview.GmmRecyclerView;
import com.google.android.libraries.navigation.internal.mk.ah;
import com.google.android.libraries.navigation.internal.mk.bt;
import com.google.android.libraries.navigation.internal.mk.ch;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mk.dd;
import com.google.android.libraries.navigation.internal.yc.em;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ac extends bt<com.google.android.libraries.navigation.internal.uh.c> implements com.google.android.libraries.navigation.internal.xv.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f37420a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.wo.b f37421b = com.google.android.libraries.navigation.internal.wo.b.d("StepListLayout");

    @Override // com.google.android.libraries.navigation.internal.mk.bt
    protected final com.google.android.libraries.navigation.internal.mp.g a() {
        return GmmRecyclerView.a(new dd() { // from class: com.google.android.libraries.navigation.internal.uf.ab
            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final Object a(cs csVar) {
                com.google.android.libraries.navigation.internal.uh.c cVar = (com.google.android.libraries.navigation.internal.uh.c) csVar;
                int i7 = ac.f37420a;
                em emVar = new em();
                List<? extends com.google.android.libraries.navigation.internal.uh.a> listA = cVar.a();
                if (listA.isEmpty()) {
                    return emVar.g();
                }
                List<? extends com.google.android.libraries.navigation.internal.uh.b> listF = listA.get(0).f();
                for (int i8 = 0; i8 < listF.size(); i8++) {
                    if (i8 == 0) {
                        com.google.android.libraries.navigation.internal.tr.a aVarB = cVar.b();
                        if (aVarB != null) {
                            emVar.h(ah.a(new z(), aVarB));
                        }
                    } else {
                        com.google.android.libraries.navigation.internal.uh.b bVar = listF.get(i8);
                        emVar.h(ah.a(new m(), bVar));
                        emVar.h(ah.a(new aa(), bVar));
                    }
                }
                for (int i9 = 1; i9 < listA.size(); i9++) {
                    com.google.android.libraries.navigation.internal.uh.a aVar = listA.get(i9);
                    List<? extends com.google.android.libraries.navigation.internal.uh.b> listF2 = aVar.f();
                    int i10 = 0;
                    while (i10 < listF2.size()) {
                        com.google.android.libraries.navigation.internal.uh.b bVar2 = listF2.get(i10);
                        if (i10 == 0) {
                            if (!aVar.c().booleanValue()) {
                                emVar.h(ah.a(new l(), aVar));
                            }
                            i10 = 0;
                        }
                        if (aVar.c().booleanValue()) {
                            emVar.h(ah.a(new m(), bVar2));
                            emVar.h(ah.a(new aa(), bVar2));
                        }
                        i10++;
                    }
                }
                return emVar.g();
            }

            @Override // com.google.android.libraries.navigation.internal.mk.dd
            public final /* synthetic */ boolean b() {
                return false;
            }
        }, ah.n(com.google.android.libraries.navigation.internal.n.b.c(com.google.android.libraries.navigation.internal.y.b.b(), com.google.android.libraries.navigation.internal.y.b.a(), com.google.android.libraries.navigation.internal.n.b.f29171b)), ah.aD(Boolean.FALSE), ch.e(com.google.android.libraries.navigation.internal.mk.e.DIVIDER, null), ah.S(-2), ah.ae(-1), ch.e(com.google.android.libraries.navigation.internal.mr.b.ITEM_ANIMATOR, null));
    }

    @Override // com.google.android.libraries.navigation.internal.xv.e
    public final com.google.android.libraries.navigation.internal.wo.b c() {
        return f37421b;
    }
}
