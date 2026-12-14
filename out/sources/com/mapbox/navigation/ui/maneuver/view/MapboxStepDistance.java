package com.mapbox.navigation.ui.maneuver.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.UiThread;
import androidx.appcompat.widget.AppCompatTextView;
import com.mapbox.navigation.ui.maneuver.model.StepDistance;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/view/MapboxStepDistance;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "renderDistanceRemaining", "", "stepDistance", "Lcom/mapbox/navigation/ui/maneuver/model/StepDistance;", "renderTotalStepDistance", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class MapboxStepDistance extends AppCompatTextView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapboxStepDistance(@NotNull Context context) {
        super(context);
        Intrinsics.j(context, "context");
    }

    public final void renderDistanceRemaining(@NotNull StepDistance stepDistance) {
        Intrinsics.j(stepDistance, "stepDistance");
        Double distanceRemaining = stepDistance.getDistanceRemaining();
        if (distanceRemaining == null) {
            return;
        }
        setText(stepDistance.getDistanceFormatter().formatDistance(distanceRemaining.doubleValue()));
    }

    public final void renderTotalStepDistance(@NotNull StepDistance stepDistance) {
        Intrinsics.j(stepDistance, "stepDistance");
        setText(stepDistance.getDistanceFormatter().formatDistance(stepDistance.getTotalDistance()));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapboxStepDistance(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapboxStepDistance(@NotNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        Intrinsics.j(context, "context");
    }
}
