package net.easyconn.custom.home.staggered_grid;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.List;
import net.easyconn.custom.home.b;
import net.easyconn.custom.home.staggered_grid.StaggeredGridItem;
import net.easyconn.custom.home.staggered_grid.viewholder.ViewFinder;
import q5.a;

/* JADX INFO: loaded from: classes8.dex */
public class StaggeredRecyclerAdapter<T extends StaggeredGridItem> extends RecyclerView.Adapter<ViewFinder> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Context f58547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected List f58548c;

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void b(StaggeredGridItem staggeredGridItem) {
        int iIndexOf = this.f58548c.indexOf(staggeredGridItem);
        if (iIndexOf < 0 || iIndexOf >= this.f58548c.size()) {
            b.f58460a.b("StaggeredRecyclerAdapter", "This position exceeds the length of the StaggeredRecyclerAdapter");
        } else {
            notifyItemChanged(iIndexOf);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewFinder viewFinder, int i7) {
        StaggeredGridLayoutManager.LayoutParams layoutParams;
        final StaggeredGridItem staggeredGridItem = (StaggeredGridItem) this.f58548c.get(i7);
        staggeredGridItem.onBindViewHolder(viewFinder, i7);
        staggeredGridItem.setStaggeredActionListener(new a() { // from class: q5.b
            @Override // q5.a
            public final void a() {
                this.f60070a.b(staggeredGridItem);
            }
        });
        viewFinder.itemView.setTag(staggeredGridItem.key);
        if (!(viewFinder.itemView.getLayoutParams() instanceof StaggeredGridLayoutManager.LayoutParams) || (layoutParams = (StaggeredGridLayoutManager.LayoutParams) viewFinder.itemView.getLayoutParams()) == null) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = -2;
        layoutParams.setFullSpan(staggeredGridItem.isSingleLine());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public ViewFinder onCreateViewHolder(ViewGroup viewGroup, int i7) {
        for (StaggeredGridItem staggeredGridItem : this.f58548c) {
            if (i7 == staggeredGridItem.getItemType()) {
                r5.a aVarCreate = ViewFinder.create(LayoutInflater.from(this.f58547b).inflate(staggeredGridItem.getItemLayout(), viewGroup, false));
                staggeredGridItem.onCreate(aVarCreate);
                return (ViewFinder) aVarCreate;
            }
        }
        throw new RuntimeException("wrong viewType");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void onViewAttachedToWindow(ViewFinder viewFinder) {
        super.onViewAttachedToWindow(viewFinder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void onViewDetachedFromWindow(ViewFinder viewFinder) {
        super.onViewDetachedFromWindow(viewFinder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f58548c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i7) {
        return ((StaggeredGridItem) this.f58548c.get(i7)).getItemType();
    }
}
