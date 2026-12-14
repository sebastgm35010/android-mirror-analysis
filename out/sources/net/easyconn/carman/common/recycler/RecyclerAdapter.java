package net.easyconn.carman.common.recycler;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public abstract class RecyclerAdapter<T> extends RecyclerView.Adapter<RecyclerViewHolder> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f55063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f55064c = new ArrayList();

    public void a(Object obj) {
        this.f55064c.add(obj);
    }

    public void b() {
        List list = this.f55064c;
        if (list != null) {
            list.clear();
        }
    }

    public abstract void c(RecyclerViewHolder recyclerViewHolder, Object obj, int i7);

    public int d(Object obj) {
        List list = this.f55064c;
        if (list == null || list.size() <= 0) {
            return -1;
        }
        return this.f55064c.indexOf(obj);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(RecyclerViewHolder recyclerViewHolder, int i7) {
        c(recyclerViewHolder, this.f55064c.get(i7), i7);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public RecyclerViewHolder onCreateViewHolder(ViewGroup viewGroup, int i7) {
        return RecyclerViewHolder.a(viewGroup.getContext(), viewGroup, this.f55063b);
    }

    public void g(int i7) {
        this.f55063b = i7;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List list = this.f55064c;
        if (list != null) {
            return list.size();
        }
        return 0;
    }
}
