package com.google.android.libraries.navigation.internal.jn;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.CompoundButton;
import com.google.android.apps.gmm.base.logging.ToggleLoggingLayouts$ToggleLoggingFrameLayout;
import com.google.android.apps.gmm.base.logging.ToggleLoggingLayouts$ToggleLoggingLinearLayout;
import com.google.android.apps.gmm.base.logging.ToggleLoggingLayouts$ToggleLoggingRelativeLayout;
import com.google.android.libraries.navigation.internal.jp.n;
import com.google.android.libraries.navigation.internal.ju.ab;
import com.google.android.libraries.navigation.internal.ju.y;
import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ys.cf;
import com.google.android.libraries.navigation.internal.yw.ac;
import com.google.android.libraries.navigation.internal.yw.ai;
import com.google.android.libraries.navigation.internal.yw.ak;
import com.google.android.libraries.navigation.internal.yw.al;
import com.google.android.libraries.navigation.internal.yw.h;
import net.easyconn.carman.wws.R;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f26911a = com.google.android.libraries.navigation.internal.f.e.f24265l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f26912b = com.google.android.libraries.navigation.internal.f.e.f24262i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f26913c = R.animator.design_appbar_state_list_animator;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f26914d = com.google.android.libraries.navigation.internal.f.e.f24263j;

    public static com.google.android.libraries.navigation.internal.jp.d a(View view) {
        return (com.google.android.libraries.navigation.internal.jp.d) view.getTag(f26912b);
    }

    public static com.google.android.libraries.navigation.internal.jp.g b(View view) {
        return (com.google.android.libraries.navigation.internal.jp.g) view.getTag(f26913c);
    }

    public static ab c(View view) {
        ab abVar = (ab) view.getTag(f26911a);
        if (abVar == null) {
            return null;
        }
        Integer num = (Integer) view.getTag(com.google.android.libraries.navigation.internal.f.e.f24256c);
        for (ViewParent parent = view.getParent(); parent != null && num == null; parent = parent.getParent()) {
            if (parent instanceof View) {
                num = (Integer) ((View) parent).getTag(com.google.android.libraries.navigation.internal.f.e.f24256c);
            }
        }
        if (num == null) {
            return abVar;
        }
        com.google.android.libraries.navigation.internal.yw.ab abVar2 = abVar.i() == null ? (com.google.android.libraries.navigation.internal.yw.ab) ac.f41973a.q() : (com.google.android.libraries.navigation.internal.yw.ab) ac.f41973a.r(abVar.i());
        y yVarB = ab.b(abVar);
        com.google.android.libraries.navigation.internal.yw.g gVar = (com.google.android.libraries.navigation.internal.yw.g) h.f42072a.q();
        int iIntValue = num.intValue();
        if (!gVar.f15117b.G()) {
            gVar.x();
        }
        h hVar = (h) gVar.f15117b;
        hVar.f42074b |= 1;
        hVar.f42075c = iIntValue;
        h hVar2 = (h) gVar.v();
        if (!abVar2.f15117b.G()) {
            abVar2.x();
        }
        ac acVar = (ac) abVar2.f15117b;
        hVar2.getClass();
        acVar.f41981h = hVar2;
        acVar.f41976c |= Integer.MIN_VALUE;
        yVarB.g((ac) abVar2.v());
        return yVarB.a();
    }

    public static ab d(ab abVar, cf cfVar) {
        ar.q(cfVar);
        if (abVar == null) {
            return null;
        }
        y yVarB = ab.b(abVar);
        yVarB.f27003c = cfVar;
        return yVarB.a();
    }

    public static void e(View view, com.google.android.libraries.navigation.internal.jp.d dVar) {
        view.setTag(f26912b, dVar);
    }

    public static void f(com.google.android.libraries.navigation.internal.jo.a aVar, View view, com.google.android.libraries.navigation.internal.jp.e eVar) {
        ar.q(aVar);
        view.setTag(f26914d, eVar);
    }

    public static void g(View view, ab abVar) {
        if (am.a(abVar, ab.f26943c)) {
            return;
        }
        view.setTag(f26911a, abVar);
    }

    @Deprecated
    public static com.google.android.libraries.navigation.internal.jp.e h(n nVar, View view) {
        ab abVarC = c(view);
        if (am.a(abVarC, ab.f26943c)) {
            return com.google.android.libraries.navigation.internal.jp.e.f26927a;
        }
        if (abVarC == null) {
            return com.google.android.libraries.navigation.internal.jp.e.f26927a;
        }
        an anVarI = ((view instanceof ToggleLoggingLayouts$ToggleLoggingRelativeLayout) || (view instanceof ToggleLoggingLayouts$ToggleLoggingLinearLayout) || (view instanceof ToggleLoggingLayouts$ToggleLoggingFrameLayout)) ? i(view, 2) : com.google.android.libraries.navigation.internal.ya.a.f39427a;
        if (anVarI.g()) {
            boolean zBooleanValue = ((Boolean) anVarI.c()).booleanValue();
            y yVarB = ab.b(abVarC);
            ai aiVar = (ai) al.f42010a.q();
            int i7 = zBooleanValue ? ak.f42007b : ak.f42008c;
            if (!aiVar.f15117b.G()) {
                aiVar.x();
            }
            al alVar = (al) aiVar.f15117b;
            int i8 = i7 - 1;
            if (i7 == 0) {
                throw null;
            }
            alVar.f42013c = i8;
            alVar.f42012b |= 1;
            yVarB.f27001a = (al) aiVar.v();
            abVarC = yVarB.a();
        }
        com.google.android.libraries.navigation.internal.jp.d dVarA = a(view);
        if (dVarA == null) {
            dVarA = com.google.android.libraries.navigation.internal.jp.d.f26924a;
        }
        return nVar.c(dVarA, abVarC);
    }

    private static an i(View view, int i7) {
        if (view instanceof CompoundButton) {
            return an.i(Boolean.valueOf(((CompoundButton) view).isChecked()));
        }
        int i8 = i7 - 1;
        if (i8 >= 0 && (view instanceof ViewGroup)) {
            int i9 = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i9 >= viewGroup.getChildCount()) {
                    break;
                }
                an anVarI = i(viewGroup.getChildAt(i9), i8);
                if (anVarI.g()) {
                    return anVarI;
                }
                i9++;
            }
        }
        return com.google.android.libraries.navigation.internal.ya.a.f39427a;
    }
}
