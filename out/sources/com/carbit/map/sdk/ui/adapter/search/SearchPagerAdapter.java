package com.carbit.map.sdk.ui.adapter.search;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.carbit.map.sdk.ui.view.search.SearchCollectView;
import com.carbit.map.sdk.ui.view.search.SearchHistoryView;
import com.carbit.map.sdk.ui.view.search.SearchNearbyView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B\u0019\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\bH\u0016J\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/carbit/map/sdk/ui/adapter/search/SearchPagerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/carbit/map/sdk/ui/adapter/search/SearchPagerAdapter$MyViewHolder;", "group", "", "land", "(ZZ)V", "getItemCount", "", "getItemViewType", "position", "onBindViewHolder", "", "holder", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "MyViewHolder", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SearchPagerAdapter extends RecyclerView.Adapter<MyViewHolder> {
    private final boolean group;
    private final boolean land;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/carbit/map/sdk/ui/adapter/search/SearchPagerAdapter$MyViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class MyViewHolder extends RecyclerView.ViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MyViewHolder(@NotNull View itemView) {
            super(itemView);
            Intrinsics.j(itemView, "itemView");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchPagerAdapter() {
        boolean z6 = false;
        this(z6, z6, 3, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return position;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull MyViewHolder holder, int position) {
        Intrinsics.j(holder, "holder");
    }

    public /* synthetic */ SearchPagerAdapter(boolean z6, boolean z7, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? false : z6, (i7 & 2) != 0 ? true : z7);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public MyViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        View searchHistoryView;
        Intrinsics.j(parent, "parent");
        if (viewType == 0) {
            Context context = parent.getContext();
            Intrinsics.i(context, "parent.context");
            searchHistoryView = new SearchHistoryView(context, null, this.group, 2, null);
        } else if (viewType != 1) {
            Context context2 = parent.getContext();
            Intrinsics.i(context2, "parent.context");
            searchHistoryView = new SearchCollectView(context2, null, this.group, 2, null);
        } else {
            Context context3 = parent.getContext();
            Intrinsics.i(context3, "parent.context");
            searchHistoryView = new SearchNearbyView(context3, null, this.group, this.land, 2, null);
        }
        searchHistoryView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return new MyViewHolder(searchHistoryView);
    }

    public SearchPagerAdapter(boolean z6, boolean z7) {
        this.group = z6;
        this.land = z7;
    }
}
