package com.google.android.libraries.navigation.internal.mk;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AdapterView;
import com.google.android.libraries.navigation.internal.yc.hk;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class bg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hk f28774a = new com.google.android.libraries.navigation.internal.yc.aw();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bf f28775b = new bf();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f28776c = new Object();

    private final void c(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                return;
            } else {
                a(viewGroup.getChildAt(childCount));
            }
        }
    }

    final void a(View view) {
        cq cqVarA = cp.a(view);
        if (cqVarA != null) {
            b(cqVarA);
        } else if (view instanceof ViewGroup) {
            c((ViewGroup) view);
        }
    }

    public final void b(cq cqVar) {
        ck ckVar = cqVar.f28831a;
        View view = ckVar.f28817c;
        if (!ckVar.f28823i) {
            bt btVar = ckVar.f28820f;
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
            ckVar.n();
            view.setPressed(false);
            synchronized (this.f28776c) {
                try {
                    if (this.f28775b.f28773a.containsKey(btVar)) {
                        List listC = this.f28774a.c(btVar);
                        if (listC.size() < 4) {
                            listC.add(cqVar);
                            return;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        View viewA = cqVar.a();
        if ((viewA instanceof ViewGroup) && !(viewA instanceof AdapterView) && ck.j(viewA) == null) {
            c((ViewGroup) viewA);
        }
    }
}
