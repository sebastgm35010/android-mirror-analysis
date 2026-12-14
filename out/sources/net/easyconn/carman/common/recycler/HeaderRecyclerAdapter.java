package net.easyconn.carman.common.recycler;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes7.dex */
public class HeaderRecyclerAdapter<T> extends RecyclerView.Adapter<RecyclerViewHolder> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RecyclerAdapter f55061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f55062c;

    private boolean a(int i7) {
        return i7 == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(RecyclerViewHolder recyclerViewHolder, int i7) {
        if (a(i7)) {
            return;
        }
        this.f55061b.onBindViewHolder(recyclerViewHolder, i7 - 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public RecyclerViewHolder onCreateViewHolder(ViewGroup viewGroup, int i7) {
        return i7 == 100000 ? RecyclerViewHolder.b(this.f55062c) : this.f55061b.onCreateViewHolder(viewGroup, i7);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f55061b.getItemCount() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i7) {
        if (a(i7)) {
            return 100000;
        }
        return this.f55061b.getItemViewType(i7 - 1);
    }
}
