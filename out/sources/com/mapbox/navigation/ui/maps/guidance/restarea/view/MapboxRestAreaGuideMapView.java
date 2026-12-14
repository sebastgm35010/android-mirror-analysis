package com.mapbox.navigation.ui.maps.guidance.restarea.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.mapbox.bindgen.Expected;
import com.mapbox.navigation.ui.maps.guidance.restarea.model.RestAreaGuideMapError;
import com.mapbox.navigation.ui.maps.guidance.restarea.model.RestAreaGuideMapValue;
import com.mapbox.navigation.ui.maps.guidance.restarea.view.MapboxRestAreaGuideMapView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u001a\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/restarea/view/MapboxRestAreaGuideMapView;", "Landroidx/appcompat/widget/AppCompatImageView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "render", "", "result", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigation/ui/maps/guidance/restarea/model/RestAreaGuideMapError;", "Lcom/mapbox/navigation/ui/maps/guidance/restarea/model/RestAreaGuideMapValue;", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxRestAreaGuideMapView extends AppCompatImageView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapboxRestAreaGuideMapView(@NotNull Context context) {
        super(context);
        Intrinsics.j(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: render$lambda-0, reason: not valid java name */
    public static final Unit m2117render$lambda0(MapboxRestAreaGuideMapView this$0, RestAreaGuideMapError it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        this$0.setImageBitmap(null);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: render$lambda-1, reason: not valid java name */
    public static final Unit m2118render$lambda1(MapboxRestAreaGuideMapView this$0, RestAreaGuideMapValue value) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(value, "value");
        this$0.setImageBitmap(value.getBitmap());
        return Unit.f48771a;
    }

    public final void render(@NotNull Expected<RestAreaGuideMapError, RestAreaGuideMapValue> result) {
        Intrinsics.j(result, "result");
        result.fold(new Expected.Transformer() { // from class: y.a
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return MapboxRestAreaGuideMapView.m2117render$lambda0(this.f60827a, (RestAreaGuideMapError) obj);
            }
        }, new Expected.Transformer() { // from class: y.b
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return MapboxRestAreaGuideMapView.m2118render$lambda1(this.f60828a, (RestAreaGuideMapValue) obj);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapboxRestAreaGuideMapView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapboxRestAreaGuideMapView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        Intrinsics.j(context, "context");
    }
}
