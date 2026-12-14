package com.google.android.libraries.navigation.internal.mk;

import android.view.View;
import androidx.annotation.LayoutRes;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class bv extends ck {
    public bv(View view, ax axVar, bx bxVar, cc ccVar, bt btVar, @LayoutRes int i7, boolean z6) {
        super(view, axVar, bxVar, ccVar, btVar, z6);
    }

    @Override // com.google.android.libraries.navigation.internal.mk.ck
    public final void c(cs csVar, cs csVar2) {
        List listA;
        boolean z6 = csVar instanceof ct;
        cv cvVarN = this.f28821g.n();
        if (z6) {
            ((ct) csVar).b();
        }
        if (csVar2 instanceof ct) {
            ((ct) csVar2).a();
        }
        if (csVar != null && (listA = cvVarN.a(csVar, false)) != null) {
            int size = listA.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                } else if (((WeakReference) listA.get(size)).get() == this) {
                    listA.remove(size);
                }
            }
        }
        if (csVar2 == null) {
            return;
        }
        List listA2 = cvVarN.a(csVar2, true);
        int size2 = listA2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            if (((WeakReference) listA2.get(i7)).get() == this) {
                return;
            }
        }
        listA2.add(new WeakReference(this));
    }
}
