package com.mapbox.navigation.ui.maps.roadname.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.annotation.StyleRes;
import androidx.annotation.UiThread;
import androidx.core.widget.TextViewCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.navigation.ui.maps.databinding.MapboxRoadNameLabelLayoutBinding;
import com.mapbox.navigation.ui.maps.roadname.model.RoadLabel;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated(message = "This view is incapable of rendering multiple shields for a given road name", replaceWith = @ReplaceWith(expression = "MapboxRoadNameView", imports = {}))
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u0012\u0010\u0015\u001a\u00020\u000e2\b\b\u0001\u0010\u0016\u001a\u00020\tH\u0007R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/mapbox/navigation/ui/maps/roadname/view/MapboxRoadNameLabelView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/mapbox/navigation/ui/maps/databinding/MapboxRoadNameLabelLayoutBinding;", "render", "", "roadLabel", "Lcom/mapbox/navigation/ui/maps/roadname/model/RoadLabel;", "showRoadName", "show", "", "showShieldIcon", "updateRoadNameTextAppearance", TtmlNode.TAG_STYLE, "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class MapboxRoadNameLabelView extends LinearLayout {

    @NotNull
    private final MapboxRoadNameLabelLayoutBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "The constructor will not be supported and will be removed.")
    public MapboxRoadNameLabelView(@NotNull Context context) {
        super(context);
        Intrinsics.j(context, "context");
        MapboxRoadNameLabelLayoutBinding mapboxRoadNameLabelLayoutBindingInflate = MapboxRoadNameLabelLayoutBinding.inflate(LayoutInflater.from(getContext()), this);
        Intrinsics.i(mapboxRoadNameLabelLayoutBindingInflate, "inflate(\n        LayoutI…text),\n        this\n    )");
        this.binding = mapboxRoadNameLabelLayoutBindingInflate;
        setOrientation(0);
    }

    @Deprecated(message = "The method will not be supported and will be removed.")
    public final void render(@NotNull RoadLabel roadLabel) {
        Intrinsics.j(roadLabel, "roadLabel");
        showShieldIcon(roadLabel.getShield() != null);
        this.binding.roadNameLabel.setText(roadLabel.getRoadName());
    }

    @Deprecated(message = "The method will not be supported and will be removed.")
    public final void showRoadName(boolean show) {
        this.binding.roadNameLabel.setVisibility(show ? 0 : 8);
    }

    @Deprecated(message = "The method will not be supported and will be removed.")
    public final void showShieldIcon(boolean show) {
        this.binding.roadNameShieldIcon.setVisibility(show ? 0 : 8);
    }

    @Deprecated(message = "The method will not be supported and will be removed.")
    public final void updateRoadNameTextAppearance(@StyleRes int style) {
        TextViewCompat.setTextAppearance(this.binding.roadNameLabel, style);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "The constructor will not be supported and will be removed.")
    public MapboxRoadNameLabelView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.j(context, "context");
        MapboxRoadNameLabelLayoutBinding mapboxRoadNameLabelLayoutBindingInflate = MapboxRoadNameLabelLayoutBinding.inflate(LayoutInflater.from(getContext()), this);
        Intrinsics.i(mapboxRoadNameLabelLayoutBindingInflate, "inflate(\n        LayoutI…text),\n        this\n    )");
        this.binding = mapboxRoadNameLabelLayoutBindingInflate;
        setOrientation(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "The constructor will not be supported and will be removed.")
    public MapboxRoadNameLabelView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        Intrinsics.j(context, "context");
        MapboxRoadNameLabelLayoutBinding mapboxRoadNameLabelLayoutBindingInflate = MapboxRoadNameLabelLayoutBinding.inflate(LayoutInflater.from(getContext()), this);
        Intrinsics.i(mapboxRoadNameLabelLayoutBindingInflate, "inflate(\n        LayoutI…text),\n        this\n    )");
        this.binding = mapboxRoadNameLabelLayoutBindingInflate;
        setOrientation(0);
    }
}
