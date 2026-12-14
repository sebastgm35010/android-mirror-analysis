package com.google.android.libraries.navigation.internal.ml;

import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.SectionIndexer;
import com.google.android.libraries.navigation.internal.mk.bt;
import com.google.android.libraries.navigation.internal.mk.bu;
import com.google.android.libraries.navigation.internal.mk.cp;
import com.google.android.libraries.navigation.internal.mk.cq;
import com.google.android.libraries.navigation.internal.mk.cr;
import com.google.android.libraries.navigation.internal.mk.cu;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends BaseAdapter implements AbsListView.RecyclerListener, SectionIndexer, c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f28925b = new String[26];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f28926a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Filter f28927c;

    static {
        for (char c7 = 'A'; c7 <= 'Z'; c7 = (char) (c7 + 1)) {
            f28925b[c7 - 'A'] = Character.toString(c7);
        }
    }

    public i(cr crVar) {
        this.f28926a = new g(crVar);
    }

    private final char b(int i7) {
        Object objE = this.f28926a.e(i7);
        if (!(objE instanceof cu)) {
            return 'A';
        }
        String strA = ((cu) objE).a();
        if (strA.isEmpty()) {
            return 'A';
        }
        return Character.toUpperCase(strA.charAt(0));
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [com.google.android.libraries.navigation.internal.mk.cs, java.lang.Object] */
    public final void a(i iVar) {
        this.f28926a.g();
        int count = iVar.getCount();
        for (int i7 = 0; i7 < count; i7++) {
            g gVar = this.f28926a;
            g gVar2 = iVar.f28926a;
            bt btVarD = gVar2.d(gVar2.b(i7));
            g gVar3 = iVar.f28926a;
            ?? E = gVar3.e(i7);
            gVar3.i(i7);
            gVar.f(bu.e(btVarD, E));
        }
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f28926a.a();
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.f28927c == null) {
            this.f28927c = new h();
        }
        return this.f28927c;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i7) {
        return this.f28926a.e(i7);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i7) {
        return i7;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getItemViewType(int i7) {
        return this.f28926a.b(i7);
    }

    @Override // android.widget.SectionIndexer
    public final int getPositionForSection(int i7) {
        int i8 = 0;
        int iMax = Math.max(0, i7);
        String[] strArr = f28925b;
        int length = strArr.length;
        char cCharAt = strArr[Math.min(iMax, 25)].charAt(0);
        int iA = this.f28926a.a() - 1;
        while (i8 < iA) {
            int i9 = (i8 + iA) / 2;
            char cB = b(i9);
            if (cB == cCharAt) {
                return i9;
            }
            if (cB < cCharAt) {
                i8 = i9 + 1;
            } else {
                iA = i9 - 1;
            }
        }
        return i8;
    }

    @Override // android.widget.SectionIndexer
    public final int getSectionForPosition(int i7) {
        return b(Math.min(Math.max(0, i7), this.f28926a.a())) - 'A';
    }

    @Override // android.widget.SectionIndexer
    public final Object[] getSections() {
        return f28925b;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001f  */
    @Override // android.widget.Adapter
    public final View getView(int i7, View view, ViewGroup viewGroup) {
        int itemViewType = getItemViewType(i7);
        if (view == null) {
            view = this.f28926a.c(viewGroup, itemViewType);
        } else {
            g gVar = this.f28926a;
            cr crVar = gVar.f28920c;
            cq cqVarA = cp.a(view);
            if (cqVarA == null || !cqVarA.f28831a.f28820f.equals(gVar.d(itemViewType))) {
                view = this.f28926a.c(viewGroup, itemViewType);
            }
        }
        this.f28926a.h(view, i7);
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getViewTypeCount() {
        g gVar = this.f28926a;
        int i7 = gVar.f28921d;
        if (i7 != 0) {
            return i7;
        }
        int iMax = Math.max(1, gVar.f28918a.keySet().size());
        gVar.f28921d = iMax;
        return iMax;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean isEnabled(int i7) {
        this.f28926a.i(i7);
        return true;
    }

    @Override // android.widget.AbsListView.RecyclerListener
    public final void onMovedToScrapHeap(View view) {
        g.j(view);
    }
}
