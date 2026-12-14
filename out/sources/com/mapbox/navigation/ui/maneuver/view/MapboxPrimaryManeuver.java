package com.mapbox.navigation.ui.maneuver.view;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.AppCompatTextView;
import com.mapbox.navigation.ui.maneuver.R;
import com.mapbox.navigation.ui.maneuver.model.ManeuverInstructionGenerator;
import com.mapbox.navigation.ui.maneuver.model.ManeuverPrimaryOptions;
import com.mapbox.navigation.ui.maneuver.model.PrimaryManeuver;
import com.mapbox.navigation.ui.maneuver.model.RoadShield;
import com.mapbox.navigation.ui.maneuver.model.RoadShieldExKt;
import com.mapbox.navigation.ui.shield.model.RouteShield;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.w;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B+\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\r\u0010\r\u001a\u00020\u000bH\u0001¢\u0006\u0002\b\u000eJ\u001c\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007J\u001e\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017J\u000e\u0010\u0019\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/view/MapboxPrimaryManeuver;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "options", "Lcom/mapbox/navigation/ui/maneuver/model/ManeuverPrimaryOptions;", "(Landroid/content/Context;Landroid/util/AttributeSet;ILcom/mapbox/navigation/ui/maneuver/model/ManeuverPrimaryOptions;)V", "getOptions", "getOptions$libnavui_maneuver_release", "render", "", "maneuver", "Lcom/mapbox/navigation/ui/maneuver/model/PrimaryManeuver;", "roadShield", "Lcom/mapbox/navigation/ui/maneuver/model/RoadShield;", "renderManeuver", "routeShields", "", "Lcom/mapbox/navigation/ui/shield/model/RouteShield;", "updateOptions", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class MapboxPrimaryManeuver extends AppCompatTextView {

    @NotNull
    private ManeuverPrimaryOptions options;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapboxPrimaryManeuver(@NotNull Context context) {
        this(context, null);
        Intrinsics.j(context, "context");
    }

    public static /* synthetic */ void render$default(MapboxPrimaryManeuver mapboxPrimaryManeuver, PrimaryManeuver primaryManeuver, RoadShield roadShield, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            roadShield = null;
        }
        mapboxPrimaryManeuver.render(primaryManeuver, roadShield);
    }

    @VisibleForTesting(otherwise = 5)
    @NotNull
    /* JADX INFO: renamed from: getOptions$libnavui_maneuver_release, reason: from getter */
    public final ManeuverPrimaryOptions getOptions() {
        return this.options;
    }

    @Deprecated(message = "The method may or may not render multiple shields for a given instruction", replaceWith = @ReplaceWith(expression = "renderManeuver(maneuver, roadShields)", imports = {}))
    @JvmOverloads
    public final void render(@NotNull PrimaryManeuver maneuver) {
        Intrinsics.j(maneuver, "maneuver");
        render$default(this, maneuver, null, 2, null);
    }

    public final void renderManeuver(@NotNull PrimaryManeuver maneuver, @Nullable Set<? extends RouteShield> routeShields) {
        Intrinsics.j(maneuver, "maneuver");
        Context context = getContext();
        Intrinsics.i(context, "context");
        MapboxExitText mapboxExitText = new MapboxExitText(context);
        mapboxExitText.updateTextAppearance(this.options.getExitOptions().getTextAppearance());
        mapboxExitText.updateExitProperties(this.options.getExitOptions().getMutcdExitProperties());
        ManeuverInstructionGenerator maneuverInstructionGenerator = ManeuverInstructionGenerator.INSTANCE;
        Context context2 = getContext();
        Intrinsics.i(context2, "context");
        SpannableStringBuilder spannableStringBuilderGeneratePrimary = maneuverInstructionGenerator.generatePrimary(context2, getLineHeight(), mapboxExitText, maneuver, routeShields);
        if (spannableStringBuilderGeneratePrimary.length() > 0) {
            setText(spannableStringBuilderGeneratePrimary);
        }
    }

    public final void updateOptions(@NotNull ManeuverPrimaryOptions options) {
        Intrinsics.j(options, "options");
        this.options = options;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapboxPrimaryManeuver(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.style.MapboxStylePrimaryManeuver, null, 8, null);
        Intrinsics.j(context, "context");
    }

    @Deprecated(message = "The method may or may not render multiple shields for a given instruction", replaceWith = @ReplaceWith(expression = "renderManeuver(maneuver, roadShields)", imports = {}))
    @JvmOverloads
    public final void render(@NotNull PrimaryManeuver maneuver, @Nullable RoadShield roadShield) {
        Intrinsics.j(maneuver, "maneuver");
        renderManeuver(maneuver, roadShield != null ? w.d(RoadShieldExKt.toRouteShield(roadShield)) : null);
    }

    public /* synthetic */ MapboxPrimaryManeuver(Context context, AttributeSet attributeSet, int i7, ManeuverPrimaryOptions maneuverPrimaryOptions, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, i7, (i8 & 8) != 0 ? new ManeuverPrimaryOptions.Builder().build() : maneuverPrimaryOptions);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapboxPrimaryManeuver(@NotNull Context context, @Nullable AttributeSet attributeSet, int i7, @NotNull ManeuverPrimaryOptions options) {
        super(context, attributeSet, i7);
        Intrinsics.j(context, "context");
        Intrinsics.j(options, "options");
        new ManeuverPrimaryOptions.Builder().build();
        this.options = options;
    }
}
