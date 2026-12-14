package com.google.android.libraries.navigation.internal.mk;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import java.util.Map;
import net.easyconn.carman.wws.R;

/* JADX INFO: loaded from: classes4.dex */
public class ck {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.xt.ah f28815a = new com.google.android.libraries.navigation.internal.xt.ah() { // from class: com.google.android.libraries.navigation.internal.mk.ci
        @Override // com.google.android.libraries.navigation.internal.xt.ah, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map f28816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f28817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final bx f28818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final cc f28819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final bt f28820f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ax f28821g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f28822h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final boolean f28823i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public cs f28824j;

    public ck(View view, ax axVar, bx bxVar, cc ccVar, bt btVar, boolean z6) {
        this.f28817c = view;
        this.f28821g = axVar;
        this.f28818d = bxVar;
        this.f28819e = ccVar;
        this.f28820f = btVar;
        this.f28823i = z6;
    }

    public static ck h(View view, com.google.android.libraries.navigation.internal.ya.as asVar) {
        ck ckVarJ = j(view);
        if (ckVarJ == null) {
            return i(view, asVar);
        }
        return asVar.a(ckVarJ) ? ckVarJ : i(ckVarJ.f28817c, asVar);
    }

    static ck i(View view, com.google.android.libraries.navigation.internal.ya.as asVar) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            ck ckVarH = h(viewGroup.getChildAt(i7), asVar);
            if (ckVarH != null) {
                return ckVarH;
            }
        }
        return null;
    }

    public static ck j(View view) {
        return (ck) view.getTag(R.drawable.background_mutcd_outer_layout);
    }

    public static cs k(View view) {
        ck ckVarJ = j(view);
        if (ckVarJ == null) {
            return null;
        }
        return ckVarJ.f28824j;
    }

    private static void s(View view, cs csVar, int i7) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                View childAt = viewGroup.getChildAt(i8);
                if (childAt != null) {
                    ck ckVarJ = j(childAt);
                    if (ckVarJ != null) {
                        View view2 = ckVarJ.f28817c;
                        cs csVar2 = ckVarJ.f28824j;
                        cs csVarB = ckVarJ.b(csVar, view2.getContext());
                        ckVarJ.p(csVarB);
                        int i9 = i7 - 1;
                        int i10 = (i9 == 0 || i9 == 3 || csVarB == csVar2) ? i7 : 2;
                        AutoCloseable autoCloseableD = (csVar == csVarB || csVarB == null) ? f28815a : com.google.android.libraries.navigation.internal.xv.d.d("ViewBinding.bindChildViewModel ", csVarB);
                        try {
                            ckVarJ.r(csVarB, i10);
                            autoCloseableD.close();
                            ckVarJ.f28821g.h();
                            if (csVar == null) {
                                bl.a(ckVarJ.a(), ckVarJ.f28821g.p(), i7);
                            } else {
                                bl.b(ckVarJ.a(), ckVarJ.f28821g.p(), csVar, i7);
                            }
                        } catch (Throwable th) {
                            try {
                                autoCloseableD.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } else {
                        ck ckVarJ2 = j(childAt);
                        if (ckVarJ2 != null) {
                            ckVarJ2.r(csVar, i7);
                        } else if (t(childAt, i7)) {
                            s(childAt, csVar, i7);
                        }
                    }
                }
            }
        }
    }

    private static boolean t(View view, int i7) {
        if (i7 != 3) {
            return true;
        }
        if (view.getTag(R.drawable.abc_item_background_holo_dark) == null) {
            return false;
        }
        view.setTag(R.drawable.abc_item_background_holo_dark, null);
        return true;
    }

    public bx a() {
        return bx.f28804a;
    }

    public cs b(cs csVar, Context context) {
        return csVar;
    }

    public void c(cs csVar, cs csVar2) {
    }

    public void d(cs csVar) {
    }

    public cq e() {
        return null;
    }

    public void f(cq cqVar) {
    }

    public final View g() {
        return this.f28817c;
    }

    public final Object l(bq bqVar) {
        Map map = this.f28816b;
        if (map != null) {
            return map.get(bqVar);
        }
        return null;
    }

    public final void m() {
        q(this.f28824j, 2);
    }

    public final void n() {
        q(null, 4);
    }

    public final void o(bq bqVar, Object obj) {
        if (obj != null) {
            if (this.f28816b == null) {
                this.f28816b = new HashMap();
            }
            this.f28816b.put(bqVar, obj);
        } else {
            Map map = this.f28816b;
            if (map != null) {
                map.remove(bqVar);
            }
        }
    }

    final void p(cs csVar) {
        cs csVar2 = this.f28824j;
        this.f28824j = csVar;
        if (csVar != csVar2) {
            c(csVar2, csVar);
        }
    }

    public final void q(cs csVar, int i7) {
        p(csVar);
        d(csVar);
        r(csVar, i7);
    }

    public final void r(cs csVar, int i7) {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            throw new IllegalStateException("Curvular bindings need to be done from the UI Thread. The current thread is ".concat(String.valueOf(Thread.currentThread())));
        }
        if (t(this.f28817c, i7)) {
            s(this.f28817c, csVar, i7);
            ax axVar = this.f28821g;
            View view = this.f28817c;
            axVar.h();
            cs csVar2 = this.f28824j;
            cx cxVarP = this.f28821g.p();
            if (this.f28824j == null) {
                bl.a(this.f28818d, cxVarP, i7);
                this.f28822h = 0;
                return;
            }
            com.google.android.libraries.navigation.internal.ya.ar.k(i7 != 4);
            int i8 = view.getContext().getResources().getConfiguration().orientation;
            if (i8 != this.f28822h) {
                this.f28822h = i8;
                i7 = 1;
            }
            bl.b(this.f28818d, cxVarP, csVar2, i7);
        }
    }
}
