package com.mapbox.navigation.ui.maneuver.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.StyleRes;
import androidx.annotation.UiThread;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.navigation.ui.maneuver.R;
import com.mapbox.navigation.ui.maneuver.api.MapboxLaneIconsApi;
import com.mapbox.navigation.ui.maneuver.databinding.MapboxItemLaneGuidanceLayoutBinding;
import com.mapbox.navigation.ui.maneuver.model.LaneIndicator;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001fB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0014\u0010\u0010\u001a\u00020\u00112\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\u0012J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u001c\u0010\u0015\u001a\u00020\u00112\n\u0010\u0016\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0014H\u0016J\u001c\u0010\u0018\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0014H\u0016J\u0006\u0010\u001c\u001a\u00020\u0011J\u0010\u0010\u001d\u001a\u00020\u00112\b\b\u0001\u0010\u001e\u001a\u00020\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/view/MapboxLaneGuidanceAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/mapbox/navigation/ui/maneuver/view/MapboxLaneGuidanceAdapter$MapboxLaneGuidanceViewHolder;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "inflater", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "laneApi", "Lcom/mapbox/navigation/ui/maneuver/api/MapboxLaneIconsApi;", "laneIndicatorList", "", "Lcom/mapbox/navigation/ui/maneuver/model/LaneIndicator;", "wrapper", "Landroidx/appcompat/view/ContextThemeWrapper;", "addLanes", "", "", "getItemCount", "", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "removeLanes", "updateStyle", TtmlNode.TAG_STYLE, "MapboxLaneGuidanceViewHolder", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class MapboxLaneGuidanceAdapter extends RecyclerView.Adapter<MapboxLaneGuidanceViewHolder> {

    @NotNull
    private final Context context;
    private final LayoutInflater inflater;

    @NotNull
    private final MapboxLaneIconsApi laneApi;

    @NotNull
    private final List<LaneIndicator> laneIndicatorList;

    @NotNull
    private ContextThemeWrapper wrapper;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/view/MapboxLaneGuidanceAdapter$MapboxLaneGuidanceViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "viewBinding", "Lcom/mapbox/navigation/ui/maneuver/databinding/MapboxItemLaneGuidanceLayoutBinding;", "(Lcom/mapbox/navigation/ui/maneuver/view/MapboxLaneGuidanceAdapter;Lcom/mapbox/navigation/ui/maneuver/databinding/MapboxItemLaneGuidanceLayoutBinding;)V", "bindLaneIndicator", "", "laneIndicator", "Lcom/mapbox/navigation/ui/maneuver/model/LaneIndicator;", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public final class MapboxLaneGuidanceViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ MapboxLaneGuidanceAdapter this$0;

        @NotNull
        private final MapboxItemLaneGuidanceLayoutBinding viewBinding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MapboxLaneGuidanceViewHolder(@NotNull MapboxLaneGuidanceAdapter this$0, MapboxItemLaneGuidanceLayoutBinding viewBinding) {
            super(viewBinding.getRoot());
            Intrinsics.j(this$0, "this$0");
            Intrinsics.j(viewBinding, "viewBinding");
            this.this$0 = this$0;
            this.viewBinding = viewBinding;
        }

        @UiThread
        public final void bindLaneIndicator(@NotNull LaneIndicator laneIndicator) {
            Intrinsics.j(laneIndicator, "laneIndicator");
            this.viewBinding.itemLaneGuidance.renderLane(this.this$0.laneApi.getTurnLane(laneIndicator), this.this$0.wrapper);
        }
    }

    public MapboxLaneGuidanceAdapter(@NotNull Context context) {
        Intrinsics.j(context, "context");
        this.context = context;
        this.inflater = LayoutInflater.from(context);
        this.laneIndicatorList = new ArrayList();
        this.laneApi = new MapboxLaneIconsApi(null, 1, null);
        this.wrapper = new ContextThemeWrapper(context, R.style.MapboxStyleTurnIconManeuver);
    }

    public final void addLanes(@NotNull List<LaneIndicator> laneIndicatorList) {
        Intrinsics.j(laneIndicatorList, "laneIndicatorList");
        List<LaneIndicator> list = laneIndicatorList;
        if (!list.isEmpty()) {
            this.laneIndicatorList.clear();
            this.laneIndicatorList.addAll(list);
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.laneIndicatorList.size();
    }

    public final void removeLanes() {
        if (!this.laneIndicatorList.isEmpty()) {
            this.laneIndicatorList.clear();
            notifyDataSetChanged();
        }
    }

    public final void updateStyle(@StyleRes int style) {
        this.wrapper = new ContextThemeWrapper(this.context, style);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull MapboxLaneGuidanceViewHolder holder, int position) {
        Intrinsics.j(holder, "holder");
        holder.bindLaneIndicator(this.laneIndicatorList.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public MapboxLaneGuidanceViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.j(parent, "parent");
        MapboxItemLaneGuidanceLayoutBinding mapboxItemLaneGuidanceLayoutBindingInflate = MapboxItemLaneGuidanceLayoutBinding.inflate(this.inflater, parent, false);
        Intrinsics.i(mapboxItemLaneGuidanceLayoutBindingInflate, "inflate(inflater, parent, false)");
        return new MapboxLaneGuidanceViewHolder(this, mapboxItemLaneGuidanceLayoutBindingInflate);
    }
}
