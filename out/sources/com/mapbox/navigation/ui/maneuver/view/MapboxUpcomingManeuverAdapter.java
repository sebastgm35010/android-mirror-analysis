package com.mapbox.navigation.ui.maneuver.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.StyleRes;
import androidx.annotation.UiThread;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.navigation.ui.maneuver.databinding.MapboxItemUpcomingManeuversLayoutBinding;
import com.mapbox.navigation.ui.maneuver.databinding.MapboxMainManeuverLayoutBinding;
import com.mapbox.navigation.ui.maneuver.model.Maneuver;
import com.mapbox.navigation.ui.maneuver.model.ManeuverPrimaryOptions;
import com.mapbox.navigation.ui.maneuver.model.ManeuverSecondaryOptions;
import com.mapbox.navigation.ui.maneuver.model.ManeuverViewOptions;
import com.mapbox.navigation.ui.maneuver.model.PrimaryManeuver;
import com.mapbox.navigation.ui.maneuver.model.RoadShield;
import com.mapbox.navigation.ui.maneuver.model.RoadShieldExKt;
import com.mapbox.navigation.ui.maneuver.model.SecondaryManeuver;
import com.mapbox.navigation.ui.maneuver.model.StepDistance;
import com.mapbox.navigation.ui.shield.model.RouteShield;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\b\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u00010B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0014\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u001c\u0010\u0019\u001a\u00020\u00142\n\u0010\u001a\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0018H\u0016J\u001c\u0010\u001c\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0018H\u0016J\u000e\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\nJ\u001e\u0010\"\u001a\u00020\u00142\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020%\u0012\u0006\u0012\u0004\u0018\u00010&0$H\u0007J\u0014\u0010'\u001a\u00020\u00142\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\r0)J\u000e\u0010*\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u000fJ\u0012\u0010,\u001a\u00020\u00142\b\b\u0001\u0010-\u001a\u00020\u0018H\u0007J\u0012\u0010.\u001a\u00020\u00142\b\b\u0001\u0010-\u001a\u00020\u0018H\u0007J\u0012\u0010/\u001a\u00020\u00142\b\b\u0001\u0010-\u001a\u00020\u0018H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/view/MapboxUpcomingManeuverAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/mapbox/navigation/ui/maneuver/view/MapboxUpcomingManeuverAdapter$MapboxUpcomingManeuverViewHolder;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "inflater", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "options", "Lcom/mapbox/navigation/ui/maneuver/model/ManeuverViewOptions;", "routeShields", "", "Lcom/mapbox/navigation/ui/shield/model/RouteShield;", "turnIconContextThemeWrapper", "Landroidx/appcompat/view/ContextThemeWrapper;", "upcomingManeuverList", "", "Lcom/mapbox/navigation/ui/maneuver/model/Maneuver;", "addUpcomingManeuvers", "", "upcomingManeuvers", "", "getItemCount", "", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "updateManeuverViewOptions", "maneuverViewOptions", "updateRoadShields", "shieldMap", "", "", "Lcom/mapbox/navigation/ui/maneuver/model/RoadShield;", "updateShields", "shields", "", "updateUpcomingManeuverIconStyle", "contextThemeWrapper", "updateUpcomingManeuverStepDistanceTextAppearance", TtmlNode.TAG_STYLE, "updateUpcomingPrimaryManeuverTextAppearance", "updateUpcomingSecondaryManeuverTextAppearance", "MapboxUpcomingManeuverViewHolder", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class MapboxUpcomingManeuverAdapter extends RecyclerView.Adapter<MapboxUpcomingManeuverViewHolder> {

    @NotNull
    private final Context context;
    private final LayoutInflater inflater;

    @Nullable
    private ManeuverViewOptions options;

    @NotNull
    private final Set<RouteShield> routeShields;

    @Nullable
    private ContextThemeWrapper turnIconContextThemeWrapper;

    @NotNull
    private final List<Maneuver> upcomingManeuverList;

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0002J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bJ \u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0002J\"\u0010\u0012\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0002J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\bH\u0002J\b\u0010\u0019\u001a\u00020\bH\u0002J\b\u0010\u001a\u001a\u00020\bH\u0002J\b\u0010\u001b\u001a\u00020\bH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u001c"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/view/MapboxUpcomingManeuverAdapter$MapboxUpcomingManeuverViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "viewBinding", "Lcom/mapbox/navigation/ui/maneuver/databinding/MapboxMainManeuverLayoutBinding;", "(Lcom/mapbox/navigation/ui/maneuver/view/MapboxUpcomingManeuverAdapter;Lcom/mapbox/navigation/ui/maneuver/databinding/MapboxMainManeuverLayoutBinding;)V", "getViewBinding", "()Lcom/mapbox/navigation/ui/maneuver/databinding/MapboxMainManeuverLayoutBinding;", "applyOptions", "", "bindUpcomingManeuver", "maneuver", "Lcom/mapbox/navigation/ui/maneuver/model/Maneuver;", "drawPrimaryManeuver", "primary", "Lcom/mapbox/navigation/ui/maneuver/model/PrimaryManeuver;", "routeShields", "", "Lcom/mapbox/navigation/ui/shield/model/RouteShield;", "drawSecondaryManeuver", "secondary", "Lcom/mapbox/navigation/ui/maneuver/model/SecondaryManeuver;", "drawTotalStepDistance", "stepDistance", "Lcom/mapbox/navigation/ui/maneuver/model/StepDistance;", "updateConstraintsToHaveSecondary", "updateConstraintsToOnlyPrimary", "updateTextAppearances", "updateTurnIconStyle", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @UiThread
    public final class MapboxUpcomingManeuverViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ MapboxUpcomingManeuverAdapter this$0;

        @NotNull
        private final MapboxMainManeuverLayoutBinding viewBinding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MapboxUpcomingManeuverViewHolder(@NotNull MapboxUpcomingManeuverAdapter this$0, MapboxMainManeuverLayoutBinding viewBinding) {
            super(viewBinding.getRoot());
            Intrinsics.j(this$0, "this$0");
            Intrinsics.j(viewBinding, "viewBinding");
            this.this$0 = this$0;
            this.viewBinding = viewBinding;
        }

        private final void applyOptions() {
            ManeuverViewOptions maneuverViewOptions = this.this$0.options;
            if (maneuverViewOptions != null) {
                getViewBinding().primaryManeuverText.updateOptions(maneuverViewOptions.getPrimaryManeuverOptions());
                getViewBinding().secondaryManeuverText.updateOptions(maneuverViewOptions.getSecondaryManeuverOptions());
            }
        }

        private final void drawPrimaryManeuver(PrimaryManeuver primary, Set<? extends RouteShield> routeShields) {
            this.viewBinding.primaryManeuverText.renderManeuver(primary, routeShields);
            this.viewBinding.maneuverIcon.renderPrimaryTurnIcon(primary);
        }

        private final void drawSecondaryManeuver(SecondaryManeuver secondary, Set<? extends RouteShield> routeShields) {
            if (secondary == null) {
                updateConstraintsToOnlyPrimary();
                this.viewBinding.secondaryManeuverText.setVisibility(8);
                this.viewBinding.primaryManeuverText.setMaxLines(2);
            } else {
                this.viewBinding.secondaryManeuverText.setVisibility(0);
                this.viewBinding.secondaryManeuverText.renderManeuver(secondary, routeShields);
                updateConstraintsToHaveSecondary();
                this.viewBinding.primaryManeuverText.setMaxLines(1);
            }
        }

        private final void drawTotalStepDistance(StepDistance stepDistance) {
            this.viewBinding.stepDistance.renderTotalStepDistance(stepDistance);
        }

        private final void updateConstraintsToHaveSecondary() {
            ViewGroup.LayoutParams layoutParams = this.viewBinding.primaryManeuverText.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.topToTop = -1;
            layoutParams2.bottomToBottom = -1;
            layoutParams2.bottomToTop = this.viewBinding.secondaryManeuverText.getId();
            this.viewBinding.getRoot().requestLayout();
        }

        private final void updateConstraintsToOnlyPrimary() {
            ViewGroup.LayoutParams layoutParams = this.viewBinding.primaryManeuverText.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.topToTop = 0;
            layoutParams2.bottomToBottom = 0;
            this.viewBinding.getRoot().requestLayout();
        }

        private final void updateTextAppearances() {
            ManeuverPrimaryOptions primaryManeuverOptions;
            ManeuverSecondaryOptions secondaryManeuverOptions;
            ManeuverViewOptions maneuverViewOptions = this.this$0.options;
            Integer numValueOf = (maneuverViewOptions == null || (primaryManeuverOptions = maneuverViewOptions.getPrimaryManeuverOptions()) == null) ? null : Integer.valueOf(primaryManeuverOptions.getTextAppearance());
            if (numValueOf != null) {
                TextViewCompat.setTextAppearance(getViewBinding().primaryManeuverText, numValueOf.intValue());
            }
            ManeuverViewOptions maneuverViewOptions2 = this.this$0.options;
            Integer numValueOf2 = (maneuverViewOptions2 == null || (secondaryManeuverOptions = maneuverViewOptions2.getSecondaryManeuverOptions()) == null) ? null : Integer.valueOf(secondaryManeuverOptions.getTextAppearance());
            if (numValueOf2 != null) {
                TextViewCompat.setTextAppearance(getViewBinding().secondaryManeuverText, numValueOf2.intValue());
            }
            ManeuverViewOptions maneuverViewOptions3 = this.this$0.options;
            Integer numValueOf3 = maneuverViewOptions3 != null ? Integer.valueOf(maneuverViewOptions3.getStepDistanceTextAppearance()) : null;
            if (numValueOf3 != null) {
                TextViewCompat.setTextAppearance(getViewBinding().stepDistance, numValueOf3.intValue());
            }
        }

        private final void updateTurnIconStyle() {
            ContextThemeWrapper contextThemeWrapper = this.this$0.turnIconContextThemeWrapper;
            if (contextThemeWrapper != null) {
                getViewBinding().maneuverIcon.updateTurnIconStyle(contextThemeWrapper);
            }
        }

        public final void bindUpcomingManeuver(@NotNull Maneuver maneuver) {
            Intrinsics.j(maneuver, "maneuver");
            PrimaryManeuver primary = maneuver.getPrimary();
            SecondaryManeuver secondary = maneuver.getSecondary();
            StepDistance stepDistance = maneuver.getStepDistance();
            updateTurnIconStyle();
            applyOptions();
            drawPrimaryManeuver(primary, this.this$0.routeShields);
            drawSecondaryManeuver(secondary, this.this$0.routeShields);
            drawTotalStepDistance(stepDistance);
            updateTextAppearances();
        }

        @NotNull
        public final MapboxMainManeuverLayoutBinding getViewBinding() {
            return this.viewBinding;
        }
    }

    public MapboxUpcomingManeuverAdapter(@NotNull Context context) {
        Intrinsics.j(context, "context");
        this.context = context;
        this.inflater = LayoutInflater.from(context);
        this.upcomingManeuverList = new ArrayList();
        this.routeShields = new LinkedHashSet();
    }

    public final void addUpcomingManeuvers(@NotNull List<Maneuver> upcomingManeuvers) {
        Intrinsics.j(upcomingManeuvers, "upcomingManeuvers");
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new MapboxManeuverDiffCallback(this.upcomingManeuverList, upcomingManeuvers));
        Intrinsics.i(diffResultCalculateDiff, "calculateDiff(diffCallback)");
        this.upcomingManeuverList.clear();
        this.upcomingManeuverList.addAll(upcomingManeuvers);
        diffResultCalculateDiff.dispatchUpdatesTo(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.upcomingManeuverList.size();
    }

    public final void updateManeuverViewOptions(@NotNull ManeuverViewOptions maneuverViewOptions) {
        Intrinsics.j(maneuverViewOptions, "maneuverViewOptions");
        this.options = maneuverViewOptions;
    }

    @Deprecated(message = "The method may or may not render multiple shields for a given instruction", replaceWith = @ReplaceWith(expression = "updateShields(shields)", imports = {}))
    public final void updateRoadShields(@NotNull Map<String, RoadShield> shieldMap) {
        Intrinsics.j(shieldMap, "shieldMap");
        Iterator<Map.Entry<String, RoadShield>> it = shieldMap.entrySet().iterator();
        while (it.hasNext()) {
            RoadShield value = it.next().getValue();
            if (value != null) {
                this.routeShields.add(RoadShieldExKt.toRouteShield(value));
            }
        }
    }

    public final void updateShields(@NotNull Set<? extends RouteShield> shields) {
        Intrinsics.j(shields, "shields");
        this.routeShields.addAll(shields);
    }

    public final void updateUpcomingManeuverIconStyle(@NotNull ContextThemeWrapper contextThemeWrapper) {
        Intrinsics.j(contextThemeWrapper, "contextThemeWrapper");
        this.turnIconContextThemeWrapper = contextThemeWrapper;
    }

    @Deprecated(message = "The method will only apply customized text appearance for step distance.", replaceWith = @ReplaceWith(expression = "this.updateManeuverViewOptions(maneuverViewOptions)", imports = {}))
    public final void updateUpcomingManeuverStepDistanceTextAppearance(@StyleRes int style) {
        ManeuverViewOptions maneuverViewOptions = this.options;
        ManeuverViewOptions.Builder builder = maneuverViewOptions == null ? null : maneuverViewOptions.toBuilder();
        if (builder == null) {
            builder = new ManeuverViewOptions.Builder();
        }
        this.options = builder.stepDistanceTextAppearance(style).build();
    }

    @Deprecated(message = "The method will only apply customized text appearance for primary maneuver.", replaceWith = @ReplaceWith(expression = "this.updateManeuverViewOptions(maneuverViewOptions)", imports = {}))
    public final void updateUpcomingPrimaryManeuverTextAppearance(@StyleRes int style) {
        ManeuverPrimaryOptions primaryManeuverOptions;
        ManeuverViewOptions maneuverViewOptions = this.options;
        ManeuverPrimaryOptions.Builder builder = null;
        ManeuverViewOptions.Builder builder2 = maneuverViewOptions == null ? null : maneuverViewOptions.toBuilder();
        if (builder2 == null) {
            builder2 = new ManeuverViewOptions.Builder();
        }
        ManeuverViewOptions maneuverViewOptions2 = this.options;
        if (maneuverViewOptions2 != null && (primaryManeuverOptions = maneuverViewOptions2.getPrimaryManeuverOptions()) != null) {
            builder = primaryManeuverOptions.toBuilder();
        }
        if (builder == null) {
            builder = new ManeuverPrimaryOptions.Builder();
        }
        this.options = builder2.primaryManeuverOptions(builder.textAppearance(style).build()).build();
    }

    @Deprecated(message = "The method will only apply customized text appearance for secondary maneuver.", replaceWith = @ReplaceWith(expression = "this.updateManeuverViewOptions(maneuverViewOptions)", imports = {}))
    public final void updateUpcomingSecondaryManeuverTextAppearance(@StyleRes int style) {
        ManeuverSecondaryOptions secondaryManeuverOptions;
        ManeuverViewOptions maneuverViewOptions = this.options;
        ManeuverSecondaryOptions.Builder builder = (maneuverViewOptions == null || (secondaryManeuverOptions = maneuverViewOptions.getSecondaryManeuverOptions()) == null) ? null : secondaryManeuverOptions.toBuilder();
        if (builder == null) {
            builder = new ManeuverSecondaryOptions.Builder();
        }
        ManeuverViewOptions maneuverViewOptions2 = this.options;
        ManeuverViewOptions.Builder builder2 = maneuverViewOptions2 != null ? maneuverViewOptions2.toBuilder() : null;
        if (builder2 == null) {
            builder2 = new ManeuverViewOptions.Builder();
        }
        this.options = builder2.secondaryManeuverOptions(builder.textAppearance(style).build()).build();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull MapboxUpcomingManeuverViewHolder holder, int position) {
        Intrinsics.j(holder, "holder");
        holder.bindUpcomingManeuver(this.upcomingManeuverList.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    public MapboxUpcomingManeuverViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.j(parent, "parent");
        MapboxItemUpcomingManeuversLayoutBinding mapboxItemUpcomingManeuversLayoutBindingInflate = MapboxItemUpcomingManeuversLayoutBinding.inflate(this.inflater, parent, false);
        Intrinsics.i(mapboxItemUpcomingManeuversLayoutBindingInflate, "inflate(inflater, parent, false)");
        MapboxMainManeuverLayoutBinding mapboxMainManeuverLayoutBindingBind = MapboxMainManeuverLayoutBinding.bind(mapboxItemUpcomingManeuversLayoutBindingInflate.getRoot());
        Intrinsics.i(mapboxMainManeuverLayoutBindingBind, "bind(binding.root)");
        return new MapboxUpcomingManeuverViewHolder(this, mapboxMainManeuverLayoutBindingBind);
    }
}
