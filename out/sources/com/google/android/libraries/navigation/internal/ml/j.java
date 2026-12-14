package com.google.android.libraries.navigation.internal.ml;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.google.android.libraries.navigation.internal.mk.ck;
import com.google.android.libraries.navigation.internal.mk.cr;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends PagerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f28928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cr f28929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f28930c = new HashMap();

    public j(cr crVar) {
        this.f28928a = new g(crVar);
        this.f28929b = crVar;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup viewGroup, int i7, Object obj) {
        cs csVar = (cs) obj;
        View view = (View) this.f28930c.get(csVar);
        ar.q(view);
        viewGroup.removeView(view);
        this.f28930c.remove(csVar);
        g.j(view);
        this.f28928a.f28920c.b(view);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.f28928a.a();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object obj) {
        int iIndexOf = this.f28928a.f28919b.indexOf(obj);
        if (iIndexOf < 0) {
            return -2;
        }
        return iIndexOf;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i7) {
        g gVar = this.f28928a;
        Object objD = gVar.d(gVar.b(i7));
        this.f28928a.e(i7);
        if (!(objD instanceof d)) {
            return "";
        }
        Context context = this.f28929b.f28835d;
        return ((d) objD).a();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup viewGroup, int i7) {
        g gVar = this.f28928a;
        View viewC = gVar.c(viewGroup, gVar.b(i7));
        viewGroup.addView(viewC);
        this.f28928a.h(viewC, i7);
        ck ckVarJ = ck.j(viewC);
        ar.q(ckVarJ);
        Map map = this.f28930c;
        cs csVar = ckVarJ.f28824j;
        map.put(csVar, viewC);
        return csVar;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        return this.f28930c.get((cs) obj) == view;
    }
}
