package com.google.android.libraries.navigation.internal.mk;

import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class cy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f28840a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.mq.l f28841b = new com.google.android.libraries.navigation.internal.mq.l();

    @Deprecated
    public static int a(cs csVar) {
        com.google.android.libraries.navigation.internal.ya.ar.q(csVar);
        com.google.android.libraries.navigation.internal.xv.a aVarD = com.google.android.libraries.navigation.internal.xv.d.d("VPB.invalidate ", csVar);
        try {
            ArrayList<ck> arrayList = new ArrayList();
            c(csVar, new com.google.android.libraries.navigation.internal.mq.c(arrayList));
            int i7 = 0;
            for (ck ckVar : arrayList) {
                if (ckVar.f28824j == csVar) {
                    i7++;
                    ckVar.m();
                }
            }
            au auVar = (au) f28841b.a(csVar);
            if (auVar != null) {
                auVar.a();
            }
            aVarD.close();
            return i7;
        } catch (Throwable th) {
            try {
                aVarD.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Deprecated
    public static View b(View view, cc ccVar, Class cls) {
        ck ckVarH = ck.h(view, new cj(ccVar));
        if (ckVarH == null) {
            return null;
        }
        View view2 = ckVarH.f28817c;
        if (cls.isInstance(view2)) {
            return view2;
        }
        return null;
    }

    public static void c(cs csVar, com.google.android.libraries.navigation.internal.ya.aa aaVar) {
        Iterator it = f28840a.iterator();
        while (it.hasNext()) {
            List listA = ((ax) it.next()).n().a(csVar, false);
            if (listA != null) {
                int size = listA.size();
                for (int i7 = 0; i7 < size; i7++) {
                    bv bvVar = (bv) ((WeakReference) listA.get(i7)).get();
                    if (bvVar != null) {
                        ((com.google.android.libraries.navigation.internal.mq.c) aaVar).a(bvVar);
                    }
                }
            }
        }
    }

    public static void d(View view) {
        ck ckVarJ = ck.j(view);
        if (ckVarJ != null) {
            ckVarJ.q(ckVarJ.f28824j, 1);
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                d(viewGroup.getChildAt(i7));
            }
        }
    }
}
