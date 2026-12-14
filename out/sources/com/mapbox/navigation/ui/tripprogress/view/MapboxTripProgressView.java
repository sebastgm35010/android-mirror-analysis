package com.mapbox.navigation.ui.tripprogress.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.StyleRes;
import androidx.annotation.UiThread;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.bindgen.Expected;
import com.mapbox.navigation.ui.tripprogress.R;
import com.mapbox.navigation.ui.tripprogress.databinding.MapboxTripProgressLayoutBinding;
import com.mapbox.navigation.ui.tripprogress.model.RouteLegTripOverview;
import com.mapbox.navigation.ui.tripprogress.model.TripOverviewError;
import com.mapbox.navigation.ui.tripprogress.model.TripOverviewValue;
import com.mapbox.navigation.ui.tripprogress.model.TripProgressUpdateValue;
import com.mapbox.navigation.ui.tripprogress.model.TripProgressViewOptions;
import com.mapbox.navigation.ui.tripprogress.view.MapboxTripProgressView;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tB!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\"\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u000b2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015J\u001a\u0010\u0018\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015J\u000e\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0005J\u0012\u0010\u001a\u001a\u00020\u00102\b\b\u0001\u0010\u001b\u001a\u00020\u000bH\u0007R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/mapbox/navigation/ui/tripprogress/view/MapboxTripProgressView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "options", "Lcom/mapbox/navigation/ui/tripprogress/model/TripProgressViewOptions;", "(Landroid/content/Context;Lcom/mapbox/navigation/ui/tripprogress/model/TripProgressViewOptions;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/mapbox/navigation/ui/tripprogress/databinding/MapboxTripProgressLayoutBinding;", "render", "", "result", "Lcom/mapbox/navigation/ui/tripprogress/model/TripProgressUpdateValue;", "renderLegOverview", "legIndex", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigation/ui/tripprogress/model/TripOverviewError;", "Lcom/mapbox/navigation/ui/tripprogress/model/TripOverviewValue;", "renderTripOverview", "updateOptions", "updateStyle", TtmlNode.TAG_STYLE, "libnavui-tripprogress_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class MapboxTripProgressView extends FrameLayout {

    @NotNull
    private final MapboxTripProgressLayoutBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public MapboxTripProgressView(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.j(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: renderLegOverview$lambda-5, reason: not valid java name */
    public static final void m2271renderLegOverview$lambda5(int i7, MapboxTripProgressView this$0, TripOverviewValue tripOverview) {
        Object next;
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(tripOverview, "tripOverview");
        Iterator<T> it = tripOverview.getRouteLegTripDetail().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((RouteLegTripOverview) next).getLegIndex() != i7);
        RouteLegTripOverview routeLegTripOverview = (RouteLegTripOverview) next;
        if (routeLegTripOverview != null) {
            TimeRemainingView timeRemainingView = this$0.binding.timeRemainingText;
            SpannableString timeRemaining = tripOverview.getFormatter().getTimeRemaining(routeLegTripOverview.getLegTime());
            TextView.BufferType bufferType = TextView.BufferType.SPANNABLE;
            timeRemainingView.renderTimeRemaining(timeRemaining, bufferType);
            this$0.binding.distanceRemainingText.renderDistanceRemaining(tripOverview.getFormatter().getDistanceRemaining(routeLegTripOverview.getLegDistance()), bufferType);
            this$0.binding.estimatedTimeToArriveText.renderEstimatedArrivalTime(tripOverview.getFormatter().getEstimatedTimeToArrival(routeLegTripOverview.getEstimatedTimeToArrival()), bufferType);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: renderTripOverview$lambda-2, reason: not valid java name */
    public static final void m2272renderTripOverview$lambda2(MapboxTripProgressView this$0, TripOverviewValue tripOverview) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(tripOverview, "tripOverview");
        TimeRemainingView timeRemainingView = this$0.binding.timeRemainingText;
        SpannableString timeRemaining = tripOverview.getFormatter().getTimeRemaining(tripOverview.getTotalTime());
        TextView.BufferType bufferType = TextView.BufferType.SPANNABLE;
        timeRemainingView.renderTimeRemaining(timeRemaining, bufferType);
        this$0.binding.distanceRemainingText.renderDistanceRemaining(tripOverview.getFormatter().getDistanceRemaining(tripOverview.getTotalDistance()), bufferType);
        this$0.binding.estimatedTimeToArriveText.renderEstimatedArrivalTime(tripOverview.getFormatter().getEstimatedTimeToArrival(tripOverview.getTotalEstimatedTimeToArrival()), bufferType);
    }

    public final void render(@NotNull TripProgressUpdateValue result) {
        Intrinsics.j(result, "result");
        TimeRemainingView timeRemainingView = this.binding.timeRemainingText;
        SpannableString timeRemaining = result.getFormatter().getTimeRemaining(result.getCurrentLegTimeRemaining());
        TextView.BufferType bufferType = TextView.BufferType.SPANNABLE;
        timeRemainingView.renderTimeRemaining(timeRemaining, bufferType);
        this.binding.distanceRemainingText.renderDistanceRemaining(result.getFormatter().getDistanceRemaining(result.getDistanceRemaining()), bufferType);
        this.binding.estimatedTimeToArriveText.renderEstimatedArrivalTime(result.getFormatter().getEstimatedTimeToArrival(result.getEstimatedTimeToArrival()), bufferType);
    }

    public final void renderLegOverview(final int legIndex, @NotNull Expected<TripOverviewError, TripOverviewValue> result) {
        Intrinsics.j(result, "result");
        result.onValue(new Expected.Action() { // from class: c0.b
            @Override // com.mapbox.bindgen.Expected.Action
            public final void run(Object obj) {
                MapboxTripProgressView.m2271renderLegOverview$lambda5(legIndex, this, (TripOverviewValue) obj);
            }
        });
    }

    public final void renderTripOverview(@NotNull Expected<TripOverviewError, TripOverviewValue> result) {
        Intrinsics.j(result, "result");
        result.onValue(new Expected.Action() { // from class: c0.a
            @Override // com.mapbox.bindgen.Expected.Action
            public final void run(Object obj) {
                MapboxTripProgressView.m2272renderTripOverview$lambda2(this.f1754a, (TripOverviewValue) obj);
            }
        });
    }

    public final void updateOptions(@NotNull TripProgressViewOptions options) {
        Intrinsics.j(options, "options");
        TextViewCompat.setTextAppearance(this.binding.timeRemainingText, options.getTimeRemainingTextAppearance());
        TextViewCompat.setTextAppearance(this.binding.distanceRemainingText, options.getDistanceRemainingTextAppearance());
        TextViewCompat.setTextAppearance(this.binding.estimatedTimeToArriveText, options.getEstimatedArrivalTimeTextAppearance());
        this.binding.distanceRemainingIcon.setImageResource(options.getDistanceRemainingIcon());
        this.binding.estimatedTimeToArriveIcon.setImageResource(options.getEstimatedArrivalTimeIcon());
        ColorStateList distanceRemainingIconTint = options.getDistanceRemainingIconTint();
        if (distanceRemainingIconTint != null) {
            this.binding.distanceRemainingIcon.setImageTintList(distanceRemainingIconTint);
        }
        ColorStateList estimatedArrivalTimeIconTint = options.getEstimatedArrivalTimeIconTint();
        if (estimatedArrivalTimeIconTint != null) {
            this.binding.estimatedTimeToArriveIcon.setImageTintList(estimatedArrivalTimeIconTint);
        }
        setBackgroundColor(ContextCompat.getColor(getContext(), options.getBackgroundColor()));
    }

    @Deprecated(message = "The function is deprecated.", replaceWith = @ReplaceWith(expression = "updateOptions(options)", imports = {}))
    public final void updateStyle(@StyleRes int style) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(style, R.styleable.MapboxTripProgressView);
        try {
            TripProgressViewOptions.Builder builder = new TripProgressViewOptions.Builder();
            builder.timeRemainingTextAppearance(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MapboxTripProgressView_timeRemainingTextAppearance, R.style.MapboxStyleTimeRemaining));
            builder.distanceRemainingTextAppearance(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MapboxTripProgressView_distanceRemainingTextAppearance, R.style.MapboxStyleDistanceRemaining));
            builder.estimatedArrivalTimeTextAppearance(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MapboxTripProgressView_estimatedArrivalTimeTextAppearance, R.style.MapboxStyleEstimatedArrivalTime));
            builder.distanceRemainingIcon(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MapboxTripProgressView_distanceRemainingIcon, R.drawable.mapbox_ic_pin));
            builder.estimatedArrivalTimeIcon(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MapboxTripProgressView_estimatedArrivalTimeIcon, R.drawable.mapbox_ic_time));
            ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.MapboxTripProgressView_distanceRemainingIconTint);
            if (colorStateList != null) {
                builder.distanceRemainingIconTint(colorStateList);
            }
            ColorStateList colorStateList2 = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.MapboxTripProgressView_estimatedArrivalTimeIconTint);
            if (colorStateList2 != null) {
                builder.estimatedArrivalTimeIconTint(colorStateList2);
            }
            builder.backgroundColor(typedArrayObtainStyledAttributes.getResourceId(R.styleable.MapboxTripProgressView_tripProgressViewBackgroundColor, R.color.mapbox_trip_progress_view_background_color));
            updateOptions(builder.build());
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public /* synthetic */ MapboxTripProgressView(Context context, TripProgressViewOptions tripProgressViewOptions, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i7 & 2) != 0 ? new TripProgressViewOptions.Builder().build() : tripProgressViewOptions);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MapboxTripProgressView(@NotNull Context context, @NotNull TripProgressViewOptions options) {
        super(context);
        Intrinsics.j(context, "context");
        Intrinsics.j(options, "options");
        MapboxTripProgressLayoutBinding mapboxTripProgressLayoutBindingInflate = MapboxTripProgressLayoutBinding.inflate(LayoutInflater.from(getContext()), this);
        Intrinsics.i(mapboxTripProgressLayoutBindingInflate, "inflate(\n            Lay…           this\n        )");
        this.binding = mapboxTripProgressLayoutBindingInflate;
        updateOptions(options);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapboxTripProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapboxTripProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        Intrinsics.j(context, "context");
        MapboxTripProgressLayoutBinding mapboxTripProgressLayoutBindingInflate = MapboxTripProgressLayoutBinding.inflate(LayoutInflater.from(getContext()), this);
        Intrinsics.i(mapboxTripProgressLayoutBindingInflate, "inflate(\n            Lay…           this\n        )");
        this.binding = mapboxTripProgressLayoutBindingInflate;
        updateStyle(i7);
    }
}
