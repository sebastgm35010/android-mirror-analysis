package com.google.android.libraries.navigation.internal.mr;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.navigation.internal.mk.bt;
import com.google.android.libraries.navigation.internal.mk.bu;
import com.google.android.libraries.navigation.internal.mk.ck;
import com.google.android.libraries.navigation.internal.mk.cp;
import com.google.android.libraries.navigation.internal.mk.cr;
import com.google.android.libraries.navigation.internal.mk.cs;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends RecyclerView.Adapter implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ml.g f29042a;

    public n(cr crVar) {
        this.f29042a = new com.google.android.libraries.navigation.internal.ml.g(crVar);
        setHasStableIds(true);
    }

    @Override // com.google.android.libraries.navigation.internal.mr.j
    public final void a(m mVar) {
        this.f29042a.f28923f = mVar;
    }

    @Override // com.google.android.libraries.navigation.internal.mr.j
    public final void b(m mVar) {
        this.f29042a.f28924g = mVar;
    }

    public final void c() {
        this.f29042a.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f29042a.a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i7) {
        return ((bu) this.f29042a.f28919b.get(i7)).d().hashCode();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i7) {
        return this.f29042a.b(i7);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i7) {
        this.f29042a.h(((com.google.android.libraries.navigation.internal.ml.f) viewHolder).itemView, i7);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i7) {
        com.google.android.libraries.navigation.internal.ml.g gVar = this.f29042a;
        return new com.google.android.libraries.navigation.internal.ml.f(gVar.c(viewGroup, i7), gVar.d(i7));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        final com.google.android.libraries.navigation.internal.ml.g gVar = this.f29042a;
        final com.google.android.libraries.navigation.internal.ml.f fVar = (com.google.android.libraries.navigation.internal.ml.f) viewHolder;
        gVar.f28922e.post(com.google.android.libraries.navigation.internal.xw.f.b(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ml.e
            @Override // java.lang.Runnable
            public final void run() {
                cp.a(fVar.itemView).f28831a.m();
            }
        }));
        if (gVar.f28923f == null) {
            return;
        }
        int i7 = com.google.android.libraries.navigation.internal.ml.f.f28916b;
        bt btVar = fVar.f28917a;
        cs csVar = ck.j(fVar.itemView).f28824j;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        com.google.android.libraries.navigation.internal.ml.f fVar = (com.google.android.libraries.navigation.internal.ml.f) viewHolder;
        if (this.f29042a.f28924g == null) {
            return;
        }
        int i7 = com.google.android.libraries.navigation.internal.ml.f.f28916b;
        bt btVar = fVar.f28917a;
        cs csVar = ck.j(fVar.itemView).f28824j;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        View view = ((com.google.android.libraries.navigation.internal.ml.f) viewHolder).itemView;
        cr crVar = this.f29042a.f28920c;
        cp.a(view).f28831a.n();
    }
}
