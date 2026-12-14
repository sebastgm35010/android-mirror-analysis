package com.google.android.libraries.navigation.internal.mr;

import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.navigation.internal.mk.cq;
import com.google.android.libraries.navigation.internal.mk.cr;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends RecyclerView.RecycledViewPool {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final cr f29036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f29037b;

    public i(cr crVar, n nVar) {
        this.f29036a = crVar;
        this.f29037b = nVar;
    }

    private static boolean a(int i7) {
        return i7 >= 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final void clear() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final RecyclerView.ViewHolder getRecycledView(int i7) {
        if (!a(i7)) {
            return super.getRecycledView(i7);
        }
        cq cqVarE = this.f29036a.e(this.f29037b.f29042a.d(i7), null, false);
        if (cqVarE == null) {
            return null;
        }
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) cqVarE.a().getTag(2131361932);
        if (viewHolder != null) {
            return viewHolder;
        }
        cqVarE.d();
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final void putRecycledView(RecyclerView.ViewHolder viewHolder) {
        viewHolder.itemView.setAccessibilityDelegate(null);
        if (!a(viewHolder.getItemViewType())) {
            super.putRecycledView(viewHolder);
        } else {
            viewHolder.itemView.setTag(2131361932, viewHolder);
            this.f29036a.b(viewHolder.itemView);
        }
    }
}
