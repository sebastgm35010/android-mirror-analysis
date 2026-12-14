package com.mapbox.navigation.ui.maps.roadname.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import androidx.annotation.UiThread;
import androidx.appcompat.widget.AppCompatTextView;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.mapbox.api.directions.v5.models.MapboxShield;
import com.mapbox.bindgen.Expected;
import com.mapbox.navigation.base.road.model.Road;
import com.mapbox.navigation.base.road.model.RoadComponent;
import com.mapbox.navigation.ui.shield.model.RouteShield;
import com.mapbox.navigation.ui.shield.model.RouteShieldError;
import com.mapbox.navigation.ui.shield.model.RouteShieldResult;
import com.mapbox.navigation.ui.utils.internal.extensions.BitmapEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0010H\u0002J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\b\u0010\u001a\u001a\u00020\u0017H\u0002J \u0010\u001b\u001a\u00020\u00172\u0018\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001e0\u001dJ\u001e\u0010\u0016\u001a\u00020\u0017*\u00020\u00122\u0006\u0010!\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0010H\u0002R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/mapbox/navigation/ui/maps/roadname/view/MapboxRoadNameView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "roadComponents", "", "Lcom/mapbox/navigation/base/road/model/RoadComponent;", "shields", "", "Lcom/mapbox/navigation/ui/shield/model/RouteShield;", "createSpannableBuilderWithShieldOrText", "Landroid/text/SpannableStringBuilder;", "fallback", "", "shield", "renderRoadName", "", "road", "Lcom/mapbox/navigation/base/road/model/Road;", "renderRoadNameLabel", "renderRoadNameWith", "expectedShields", "", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigation/ui/shield/model/RouteShieldError;", "Lcom/mapbox/navigation/ui/shield/model/RouteShieldResult;", "text", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class MapboxRoadNameView extends AppCompatTextView {

    @NotNull
    private final List<RoadComponent> roadComponents;

    @NotNull
    private final Set<RouteShield> shields;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapboxRoadNameView(@NotNull Context context) {
        super(context);
        Intrinsics.j(context, "context");
        this.shields = new LinkedHashSet();
        this.roadComponents = new ArrayList();
    }

    private final SpannableStringBuilder createSpannableBuilderWithShieldOrText(String fallback, RouteShield shield) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fallback);
        Resources resources = getContext().getResources();
        Intrinsics.i(resources, "context.resources");
        Bitmap bitmap = shield.toBitmap(resources, Integer.valueOf(getLineHeight()));
        if (bitmap != null) {
            int lineHeight = getLineHeight();
            Resources resources2 = getContext().getResources();
            Intrinsics.i(resources2, "context.resources");
            spannableStringBuilder.setSpan(new ImageSpan(BitmapEx.drawableWithHeight(bitmap, lineHeight, resources2)), 0, fallback.length(), 33);
        }
        return spannableStringBuilder;
    }

    private final void renderRoadNameLabel() {
        Object next;
        RouteShield routeShield;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (RoadComponent roadComponent : this.roadComponents) {
            MapboxShield shield = roadComponent.getShield();
            RouteShield routeShield2 = null;
            Object obj = null;
            if (shield == null) {
                routeShield = null;
            } else {
                Iterator<T> it = this.shields.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    RouteShield routeShield3 = (RouteShield) next;
                    if ((routeShield3 instanceof RouteShield.MapboxDesignedShield) && ((RouteShield.MapboxDesignedShield) routeShield3).compareWith(shield)) {
                        break;
                    }
                }
                routeShield = (RouteShield) next;
            }
            if (routeShield == null) {
                String imageBaseUrl = roadComponent.getImageBaseUrl();
                if (imageBaseUrl != null) {
                    for (Object obj2 : this.shields) {
                        RouteShield routeShield4 = (RouteShield) obj2;
                        if ((routeShield4 instanceof RouteShield.MapboxLegacyShield) && ((RouteShield.MapboxLegacyShield) routeShield4).compareWith(imageBaseUrl)) {
                            obj = obj2;
                            break;
                        }
                    }
                    routeShield2 = (RouteShield) obj;
                }
            } else {
                routeShield2 = routeShield;
            }
            renderRoadName(spannableStringBuilder, roadComponent.getText(), routeShield2);
        }
        setText(spannableStringBuilder);
    }

    public final void renderRoadName(@NotNull Road road) {
        Intrinsics.j(road, "road");
        this.roadComponents.clear();
        this.roadComponents.addAll(road.getComponents());
        renderRoadNameLabel();
    }

    public final void renderRoadNameWith(@NotNull List<? extends Expected<RouteShieldError, RouteShieldResult>> expectedShields) {
        Intrinsics.j(expectedShields, "expectedShields");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = expectedShields.iterator();
        while (it.hasNext()) {
            RouteShieldResult routeShieldResult = (RouteShieldResult) ((Expected) it.next()).getValue();
            if (routeShieldResult != null) {
                arrayList.add(routeShieldResult);
            }
        }
        ArrayList arrayList2 = new ArrayList(g.v(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((RouteShieldResult) it2.next()).getShield());
        }
        this.shields.clear();
        this.shields.addAll(arrayList2);
        renderRoadNameLabel();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapboxRoadNameView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.j(context, "context");
        this.shields = new LinkedHashSet();
        this.roadComponents = new ArrayList();
    }

    private final void renderRoadName(SpannableStringBuilder spannableStringBuilder, String str, RouteShield routeShield) {
        if ((routeShield != null ? spannableStringBuilder.append((CharSequence) createSpannableBuilderWithShieldOrText(str, routeShield)) : null) == null) {
            spannableStringBuilder.append((CharSequence) str);
        }
        spannableStringBuilder.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapboxRoadNameView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        Intrinsics.j(context, "context");
        this.shields = new LinkedHashSet();
        this.roadComponents = new ArrayList();
    }
}
