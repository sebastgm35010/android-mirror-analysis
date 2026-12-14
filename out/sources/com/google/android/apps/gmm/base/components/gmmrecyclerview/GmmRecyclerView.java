package com.google.android.apps.gmm.base.components.gmmrecyclerview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.navigation.internal.mk.ah;
import com.google.android.libraries.navigation.internal.mk.by;
import com.google.android.libraries.navigation.internal.mk.dd;
import com.google.android.libraries.navigation.internal.mp.f;
import com.google.android.libraries.navigation.internal.mp.g;
import com.google.android.libraries.navigation.internal.mp.m;
import com.google.android.libraries.navigation.internal.mr.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class GmmRecyclerView extends RecyclerView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f2299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f2300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f2301c;

    public GmmRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2301c = new ArrayList();
    }

    @SafeVarargs
    public static g a(final dd ddVar, m... mVarArr) {
        f fVar = new f(com.google.android.libraries.navigation.internal.k.a.f27293a, com.google.android.libraries.navigation.internal.mr.g.c(new e(1)), ah.af(new by() { // from class: com.google.android.libraries.navigation.internal.mk.t
            @Override // com.google.android.libraries.navigation.internal.mk.by
            public final Object a(cs csVar, Context context) {
                bs bsVar = new bs();
                Iterator it = ((Iterable) ddVar.a(csVar)).iterator();
                while (it.hasNext()) {
                    bsVar.a((bu) it.next());
                }
                return bsVar;
            }
        }));
        fVar.e(mVarArr);
        return fVar;
    }

    private final void d(int i7, int i8, c cVar) {
        boolean z6 = false;
        if (!ViewCompat.hasNestedScrollingParent(this)) {
            if (ViewCompat.startNestedScroll(this, (i7 != 0 ? 1 : 0) | (i8 != 0 ? 2 : 0))) {
                int[] iArr = new int[2];
                ViewCompat.dispatchNestedPreScroll(this, i7, i8, iArr, null);
                i7 -= iArr[0];
                i8 -= iArr[1];
                z6 = true;
            }
        }
        cVar.a(i7, i8);
        if (z6) {
            ViewCompat.stopNestedScroll(this);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void addOnItemTouchListener(RecyclerView.OnItemTouchListener onItemTouchListener) {
        super.addOnItemTouchListener(onItemTouchListener);
        this.f2301c.add(onItemTouchListener);
    }

    final /* synthetic */ void b(int i7, int i8) {
        super.scrollBy(i7, i8);
    }

    final /* synthetic */ void c(int i7, int i8) {
        super.smoothScrollBy(i7, i8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f2301c.isEmpty()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f2299a = motionEvent.getX();
            this.f2300b = motionEvent.getY();
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (action != 2) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        boolean z6 = getLayoutManager().canScrollHorizontally() && !getLayoutManager().canScrollVertically();
        boolean z7 = !getLayoutManager().canScrollHorizontally() && getLayoutManager().canScrollVertically();
        float fAbs = Math.abs(this.f2299a - motionEvent.getX());
        float fAbs2 = Math.abs(this.f2300b - motionEvent.getY());
        if ((!z6 || fAbs >= fAbs2) && (!z7 || fAbs <= fAbs2)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void removeOnItemTouchListener(RecyclerView.OnItemTouchListener onItemTouchListener) {
        this.f2301c.remove(onItemTouchListener);
        super.removeOnItemTouchListener(onItemTouchListener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void scrollBy(int i7, int i8) {
        d(i7, i8, new c() { // from class: com.google.android.apps.gmm.base.components.gmmrecyclerview.a
            @Override // com.google.android.apps.gmm.base.components.gmmrecyclerview.c
            public final void a(int i9, int i10) {
                this.f2302a.b(i9, i10);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void smoothScrollBy(int i7, int i8) {
        d(i7, i8, new c() { // from class: com.google.android.apps.gmm.base.components.gmmrecyclerview.b
            @Override // com.google.android.apps.gmm.base.components.gmmrecyclerview.c
            public final void a(int i9, int i10) {
                this.f2303a.c(i9, i10);
            }
        });
    }
}
