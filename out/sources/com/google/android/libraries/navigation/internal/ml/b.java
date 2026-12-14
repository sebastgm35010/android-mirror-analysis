package com.google.android.libraries.navigation.internal.ml;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.google.android.libraries.navigation.internal.mk.cp;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends PagerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final List f28912a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Map f28913b = new HashMap();

    protected void a(View view) {
        throw null;
    }

    public final void b(List list) {
        this.f28912a.clear();
        if (list != null) {
            this.f28912a.addAll(list);
        }
        notifyDataSetChanged();
    }

    protected abstract View c();

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup viewGroup, int i7, Object obj) {
        cs csVar = (cs) obj;
        View view = (View) this.f28913b.get(csVar);
        viewGroup.removeView(view);
        cp.a(view).e();
        this.f28913b.remove(csVar);
        a(view);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.f28912a.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object obj) {
        int iIndexOf = this.f28912a.indexOf((cs) obj);
        if (iIndexOf < 0) {
            return -2;
        }
        return iIndexOf;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup viewGroup, int i7) {
        cs csVar = (cs) this.f28912a.get(i7);
        ar.r(csVar, com.google.android.libraries.navigation.internal.b.b.b(i7, "Null model at position "));
        View viewC = c();
        ar.r(viewC, com.google.android.libraries.navigation.internal.b.b.b(i7, "Null view for model at position "));
        viewGroup.addView(viewC);
        cp.a(viewC).c(csVar);
        this.f28913b.put(csVar, viewC);
        return csVar;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        return this.f28913b.get((cs) obj) == view;
    }
}
