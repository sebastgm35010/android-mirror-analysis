package com.mapbox.navigation.ui.maneuver.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.StyleRes;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.api.directions.v5.models.BannerComponents;
import com.mapbox.bindgen.Expected;
import com.mapbox.navigation.ui.maneuver.R;
import com.mapbox.navigation.ui.maneuver.databinding.MapboxMainManeuverLayoutBinding;
import com.mapbox.navigation.ui.maneuver.databinding.MapboxManeuverLayoutBinding;
import com.mapbox.navigation.ui.maneuver.databinding.MapboxSubManeuverLayoutBinding;
import com.mapbox.navigation.ui.maneuver.model.Lane;
import com.mapbox.navigation.ui.maneuver.model.Maneuver;
import com.mapbox.navigation.ui.maneuver.model.ManeuverError;
import com.mapbox.navigation.ui.maneuver.model.ManeuverViewOptions;
import com.mapbox.navigation.ui.maneuver.model.PrimaryManeuver;
import com.mapbox.navigation.ui.maneuver.model.RoadShield;
import com.mapbox.navigation.ui.maneuver.model.RoadShieldExKt;
import com.mapbox.navigation.ui.maneuver.model.SecondaryManeuver;
import com.mapbox.navigation.ui.maneuver.model.StepDistance;
import com.mapbox.navigation.ui.maneuver.model.SubManeuver;
import com.mapbox.navigation.ui.maneuver.model.TurnIconResources;
import com.mapbox.navigation.ui.shield.model.RouteShield;
import com.mapbox.navigation.ui.shield.model.RouteShieldError;
import com.mapbox.navigation.ui.shield.model.RouteShieldResult;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.w;
import kotlin.collections.x;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.i0;
import kotlinx.coroutines.flow.k0;
import kotlinx.coroutines.flow.v;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0015\b\u0016\u0012\b\u0010\u008a\u0001\u001a\u00030\u0089\u0001¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001B\u001f\b\u0016\u0012\b\u0010\u008a\u0001\u001a\u00030\u0089\u0001\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0006\b\u008b\u0001\u0010\u008d\u0001B2\b\u0017\u0012\b\u0010\u008a\u0001\u001a\u00030\u0089\u0001\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0007\u0010\u008e\u0001\u001a\u00020\u0018\u0012\b\b\u0002\u0010 \u001a\u00020\u001f¢\u0006\u0006\b\u008b\u0001\u0010\u008f\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u000e2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001e\u0010\u0004J\u0015\u0010!\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J'\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0#¢\u0006\u0004\b\u0003\u0010%J'\u0010(\u001a\u00020\u00022\u0018\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0#0\r¢\u0006\u0004\b(\u0010\u0011J\u0015\u0010+\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b-\u0010\u001bJ\u0015\u0010.\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b.\u0010\u001bJ\u0015\u0010/\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b/\u0010\u001bJ\u0015\u00100\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b0\u0010\u001bJ%\u00104\u001a\u00020\u00022\u0006\u00102\u001a\u0002012\u000e\u00103\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\u0004\b4\u00105J'\u00108\u001a\u00020\u00022\b\u00107\u001a\u0004\u0018\u0001062\u000e\u00103\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\u0004\b8\u00109J'\u0010<\u001a\u00020\u00022\b\u0010;\u001a\u0004\u0018\u00010:2\u000e\u00103\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\u0004\b<\u0010=J\u0015\u0010@\u001a\u00020\u00022\u0006\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\u0002¢\u0006\u0004\bB\u0010\u0004J\u0015\u0010E\u001a\u00020\u00022\u0006\u0010D\u001a\u00020C¢\u0006\u0004\bE\u0010FJ#\u0010I\u001a\u00020\u00022\u0006\u00102\u001a\u0002012\n\b\u0002\u0010H\u001a\u0004\u0018\u00010GH\u0007¢\u0006\u0004\bI\u0010JJ%\u0010N\u001a\u00020\u00022\u0014\u0010M\u001a\u0010\u0012\u0004\u0012\u00020L\u0012\u0006\u0012\u0004\u0018\u00010G0KH\u0007¢\u0006\u0004\bN\u0010OJ\u0019\u0010Q\u001a\u00020\u00022\b\b\u0001\u0010P\u001a\u00020\u0018H\u0007¢\u0006\u0004\bQ\u0010\u001bJ\u0019\u0010R\u001a\u00020\u00022\b\b\u0001\u0010P\u001a\u00020\u0018H\u0007¢\u0006\u0004\bR\u0010\u001bJ\u0019\u0010S\u001a\u00020\u00022\b\b\u0001\u0010P\u001a\u00020\u0018H\u0007¢\u0006\u0004\bS\u0010\u001bJ\u0019\u0010T\u001a\u00020\u00022\b\b\u0001\u0010P\u001a\u00020\u0018H\u0007¢\u0006\u0004\bT\u0010\u001bJ\u0019\u0010U\u001a\u00020\u00022\b\b\u0001\u0010P\u001a\u00020\u0018H\u0007¢\u0006\u0004\bU\u0010\u001bJ\u0019\u0010V\u001a\u00020\u00022\b\b\u0001\u0010P\u001a\u00020\u0018H\u0007¢\u0006\u0004\bV\u0010\u001bJ\u0019\u0010W\u001a\u00020\u00022\b\b\u0001\u0010P\u001a\u00020\u0018H\u0007¢\u0006\u0004\bW\u0010\u001bJ\u0019\u0010X\u001a\u00020\u00022\b\b\u0001\u0010P\u001a\u00020\u0018H\u0007¢\u0006\u0004\bX\u0010\u001bJ\u0019\u0010Y\u001a\u00020\u00022\b\b\u0001\u0010P\u001a\u00020\u0018H\u0007¢\u0006\u0004\bY\u0010\u001bJ\u0019\u0010Z\u001a\u00020\u00022\b\b\u0001\u0010P\u001a\u00020\u0018H\u0007¢\u0006\u0004\bZ\u0010\u001bJ%\u0010[\u001a\u00020\u00022\b\u00107\u001a\u0004\u0018\u0001062\n\b\u0002\u0010H\u001a\u0004\u0018\u00010GH\u0007¢\u0006\u0004\b[\u0010\\J%\u0010]\u001a\u00020\u00022\b\u0010;\u001a\u0004\u0018\u00010:2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010GH\u0007¢\u0006\u0004\b]\u0010^J\u000f\u0010b\u001a\u00020_H\u0001¢\u0006\u0004\b`\u0010aR\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020d0c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u001d\u0010h\u001a\b\u0012\u0004\u0012\u00020d0g8\u0006¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\u0016\u0010l\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0014\u0010o\u001a\u00020n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u0014\u0010q\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u0014\u0010t\u001a\u00020s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0014\u0010w\u001a\u00020v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR\u0014\u0010z\u001a\u00020y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u00140|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010}R\u001b\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\u000e0~8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R4\u0010\u0083\u0001\u001a\u00030\u0081\u00012\b\u0010\u0082\u0001\u001a\u00030\u0081\u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001¨\u0006\u0090\u0001"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/view/MapboxManeuverView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "renderManeuvers", "()V", "Landroid/util/AttributeSet;", "attrs", "initAttributes", "(Landroid/util/AttributeSet;)V", "Landroid/content/res/TypedArray;", "typedArray", "applyAttributes", "(Landroid/content/res/TypedArray;)V", "", "Lcom/mapbox/navigation/ui/maneuver/model/Maneuver;", "maneuvers", "drawUpcomingManeuvers", "(Ljava/util/List;)V", "maneuver", "", "Lcom/mapbox/navigation/ui/shield/model/RouteShield;", "shields", "drawManeuver", "(Lcom/mapbox/navigation/ui/maneuver/model/Maneuver;Ljava/util/Set;)V", "", "visibility", "hideSecondaryManeuver", "(I)V", "showSecondaryManeuver", "updateConstraintsToOnlyPrimary", "updateConstraintsToHaveSecondary", "Lcom/mapbox/navigation/ui/maneuver/model/ManeuverViewOptions;", "options", "updateManeuverViewOptions", "(Lcom/mapbox/navigation/ui/maneuver/model/ManeuverViewOptions;)V", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigation/ui/maneuver/model/ManeuverError;", "(Lcom/mapbox/bindgen/Expected;)V", "Lcom/mapbox/navigation/ui/shield/model/RouteShieldError;", "Lcom/mapbox/navigation/ui/shield/model/RouteShieldResult;", "renderManeuverWith", "Lcom/mapbox/navigation/ui/maneuver/model/TurnIconResources;", "turnIconResources", "updateTurnIconResources", "(Lcom/mapbox/navigation/ui/maneuver/model/TurnIconResources;)V", "updatePrimaryManeuverTextVisibility", "updateSecondaryManeuverVisibility", "updateSubManeuverViewVisibility", "updateUpcomingManeuversVisibility", "Lcom/mapbox/navigation/ui/maneuver/model/PrimaryManeuver;", "primary", "routeShields", "renderPrimary", "(Lcom/mapbox/navigation/ui/maneuver/model/PrimaryManeuver;Ljava/util/Set;)V", "Lcom/mapbox/navigation/ui/maneuver/model/SecondaryManeuver;", "secondary", "renderSecondary", "(Lcom/mapbox/navigation/ui/maneuver/model/SecondaryManeuver;Ljava/util/Set;)V", "Lcom/mapbox/navigation/ui/maneuver/model/SubManeuver;", "sub", "renderSub", "(Lcom/mapbox/navigation/ui/maneuver/model/SubManeuver;Ljava/util/Set;)V", "Lcom/mapbox/navigation/ui/maneuver/model/Lane;", BannerComponents.LANE, "renderAddLanes", "(Lcom/mapbox/navigation/ui/maneuver/model/Lane;)V", "renderRemoveLanes", "Lcom/mapbox/navigation/ui/maneuver/model/StepDistance;", "stepDistance", "renderDistanceRemaining", "(Lcom/mapbox/navigation/ui/maneuver/model/StepDistance;)V", "Lcom/mapbox/navigation/ui/maneuver/model/RoadShield;", "roadShield", "renderPrimaryManeuver", "(Lcom/mapbox/navigation/ui/maneuver/model/PrimaryManeuver;Lcom/mapbox/navigation/ui/maneuver/model/RoadShield;)V", "", "", "shieldMap", "renderManeuverShields", "(Ljava/util/Map;)V", TtmlNode.TAG_STYLE, "updateTurnIconStyle", "updateLaneGuidanceIconStyle", "updatePrimaryManeuverTextAppearance", "updateSecondaryManeuverTextAppearance", "updateSubManeuverTextAppearance", "updateStepDistanceTextAppearance", "updateUpcomingPrimaryManeuverTextAppearance", "updateUpcomingSecondaryManeuverTextAppearance", "updateUpcomingManeuverStepDistanceTextAppearance", "updateStyle", "renderSecondaryManeuver", "(Lcom/mapbox/navigation/ui/maneuver/model/SecondaryManeuver;Lcom/mapbox/navigation/ui/maneuver/model/RoadShield;)V", "renderSubManeuver", "(Lcom/mapbox/navigation/ui/maneuver/model/SubManeuver;Lcom/mapbox/navigation/ui/maneuver/model/RoadShield;)V", "Lcom/mapbox/navigation/ui/maneuver/view/MapboxUpcomingManeuverAdapter;", "getUpcomingManeuverAdapter$libnavui_maneuver_release", "()Lcom/mapbox/navigation/ui/maneuver/view/MapboxUpcomingManeuverAdapter;", "getUpcomingManeuverAdapter", "Lkotlinx/coroutines/flow/v;", "Lcom/mapbox/navigation/ui/maneuver/view/MapboxManeuverViewState;", "_maneuverViewState", "Lkotlinx/coroutines/flow/v;", "Lkotlinx/coroutines/flow/i0;", "maneuverViewState", "Lkotlinx/coroutines/flow/i0;", "getManeuverViewState", "()Lkotlinx/coroutines/flow/i0;", "maneuverViewOptions", "Lcom/mapbox/navigation/ui/maneuver/model/ManeuverViewOptions;", "Lcom/mapbox/navigation/ui/maneuver/view/MapboxLaneGuidanceAdapter;", "laneGuidanceAdapter", "Lcom/mapbox/navigation/ui/maneuver/view/MapboxLaneGuidanceAdapter;", "upcomingManeuverAdapter", "Lcom/mapbox/navigation/ui/maneuver/view/MapboxUpcomingManeuverAdapter;", "Lcom/mapbox/navigation/ui/maneuver/databinding/MapboxManeuverLayoutBinding;", "binding", "Lcom/mapbox/navigation/ui/maneuver/databinding/MapboxManeuverLayoutBinding;", "Lcom/mapbox/navigation/ui/maneuver/databinding/MapboxMainManeuverLayoutBinding;", "mainLayoutBinding", "Lcom/mapbox/navigation/ui/maneuver/databinding/MapboxMainManeuverLayoutBinding;", "Lcom/mapbox/navigation/ui/maneuver/databinding/MapboxSubManeuverLayoutBinding;", "subLayoutBinding", "Lcom/mapbox/navigation/ui/maneuver/databinding/MapboxSubManeuverLayoutBinding;", "", "Ljava/util/Set;", "", "currentlyRenderedManeuvers", "Ljava/util/List;", "", EasyDriveProp.VALUE, "upcomingManeuverRenderingEnabled", "Z", "getUpcomingManeuverRenderingEnabled", "()Z", "setUpcomingManeuverRenderingEnabled", "(Z)V", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;ILcom/mapbox/navigation/ui/maneuver/model/ManeuverViewOptions;)V", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1})
@UiThread
public final class MapboxManeuverView extends ConstraintLayout {

    @NotNull
    private final v _maneuverViewState;

    @NotNull
    private final MapboxManeuverLayoutBinding binding;

    @NotNull
    private final List<Maneuver> currentlyRenderedManeuvers;

    @NotNull
    private final MapboxLaneGuidanceAdapter laneGuidanceAdapter;

    @NotNull
    private final MapboxMainManeuverLayoutBinding mainLayoutBinding;

    @NotNull
    private ManeuverViewOptions maneuverViewOptions;

    @NotNull
    private final i0 maneuverViewState;

    @NotNull
    private final Set<RouteShield> routeShields;

    @NotNull
    private final MapboxSubManeuverLayoutBinding subLayoutBinding;

    @NotNull
    private final MapboxUpcomingManeuverAdapter upcomingManeuverAdapter;
    private boolean upcomingManeuverRenderingEnabled;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MapboxManeuverView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        this(context, attributeSet, i7, null, 8, null);
        Intrinsics.j(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-2, reason: not valid java name */
    public static final void m2088_init_$lambda2(MapboxManeuverView this$0, View view) {
        Intrinsics.j(this$0, "this$0");
        if (this$0.getUpcomingManeuverRenderingEnabled()) {
            if (this$0.binding.upcomingManeuverRecycler.getVisibility() == 8) {
                this$0.updateUpcomingManeuversVisibility(0);
                return;
            }
            this$0.updateUpcomingManeuversVisibility(8);
            this$0.binding.upcomingManeuverRecycler.smoothScrollToPosition(0);
            this$0.updateSubManeuverViewVisibility(this$0.binding.subManeuverLayout.getVisibility());
        }
    }

    private final void applyAttributes(TypedArray typedArray) {
        this.binding.mainManeuverLayout.setBackgroundColor(typedArray.getColor(R.styleable.MapboxManeuverView_maneuverViewBackgroundColor, ContextCompat.getColor(getContext(), R.color.mapbox_main_maneuver_background_color)));
        this.binding.subManeuverLayout.setBackgroundColor(typedArray.getColor(R.styleable.MapboxManeuverView_subManeuverViewBackgroundColor, ContextCompat.getColor(getContext(), R.color.mapbox_sub_maneuver_background_color)));
        this.binding.upcomingManeuverRecycler.setBackgroundColor(typedArray.getColor(R.styleable.MapboxManeuverView_upcomingManeuverViewBackgroundColor, ContextCompat.getColor(getContext(), R.color.mapbox_upcoming_maneuver_background_color)));
        this.laneGuidanceAdapter.updateStyle(typedArray.getResourceId(R.styleable.MapboxManeuverView_laneGuidanceManeuverIconStyle, R.style.MapboxStyleTurnIconManeuver));
        this.mainLayoutBinding.maneuverIcon.updateTurnIconStyle(new ContextThemeWrapper(getContext(), typedArray.getResourceId(R.styleable.MapboxManeuverView_maneuverViewIconStyle, R.style.MapboxStyleTurnIconManeuver)));
        this.subLayoutBinding.subManeuverIcon.updateTurnIconStyle(new ContextThemeWrapper(getContext(), typedArray.getResourceId(R.styleable.MapboxManeuverView_maneuverViewIconStyle, R.style.MapboxStyleTurnIconManeuver)));
        this.upcomingManeuverAdapter.updateUpcomingManeuverIconStyle(new ContextThemeWrapper(getContext(), typedArray.getResourceId(R.styleable.MapboxManeuverView_upcomingManeuverListIconStyle, R.style.MapboxStyleTurnIconManeuver)));
    }

    private final void drawManeuver(Maneuver maneuver, Set<? extends RouteShield> shields) {
        PrimaryManeuver primary = maneuver.getPrimary();
        SecondaryManeuver secondary = maneuver.getSecondary();
        SubManeuver sub = maneuver.getSub();
        Lane laneGuidance = maneuver.getLaneGuidance();
        StepDistance stepDistance = maneuver.getStepDistance();
        if ((secondary == null ? null : secondary.getComponentList()) != null) {
            updateSecondaryManeuverVisibility(0);
            renderSecondary(secondary, shields);
        } else {
            updateSecondaryManeuverVisibility(8);
        }
        renderPrimary(primary, shields);
        renderDistanceRemaining(stepDistance);
        if ((sub == null ? null : sub.getComponentList()) == null && laneGuidance == null) {
            updateSubManeuverViewVisibility(8);
        } else {
            updateSubManeuverViewVisibility(0);
        }
        if ((sub == null ? null : sub.getComponentList()) != null) {
            renderSub(sub, shields);
        } else {
            renderSub(null, x.e());
        }
        if (laneGuidance != null) {
            renderAddLanes(laneGuidance);
        } else {
            renderRemoveLanes();
        }
    }

    private final void drawUpcomingManeuvers(List<Maneuver> maneuvers) {
        this.upcomingManeuverAdapter.addUpcomingManeuvers(maneuvers);
    }

    private final void hideSecondaryManeuver(int visibility) {
        this.mainLayoutBinding.secondaryManeuverText.setVisibility(visibility);
        updateConstraintsToOnlyPrimary();
        this.mainLayoutBinding.primaryManeuverText.setMaxLines(2);
    }

    private final void initAttributes(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.MapboxManeuverView, 0, R.style.MapboxStyleManeuverView);
        Intrinsics.i(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…yleManeuverView\n        )");
        applyAttributes(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: renderManeuvers$lambda-3, reason: not valid java name */
    public static final void m2089renderManeuvers$lambda3(MapboxManeuverView this$0, List list) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(list, "list");
        List list2 = list;
        if (!list2.isEmpty()) {
            this$0.currentlyRenderedManeuvers.clear();
            this$0.currentlyRenderedManeuvers.addAll(list2);
            this$0.renderManeuvers();
        }
    }

    public static /* synthetic */ void renderPrimaryManeuver$default(MapboxManeuverView mapboxManeuverView, PrimaryManeuver primaryManeuver, RoadShield roadShield, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            roadShield = null;
        }
        mapboxManeuverView.renderPrimaryManeuver(primaryManeuver, roadShield);
    }

    public static /* synthetic */ void renderSecondaryManeuver$default(MapboxManeuverView mapboxManeuverView, SecondaryManeuver secondaryManeuver, RoadShield roadShield, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            roadShield = null;
        }
        mapboxManeuverView.renderSecondaryManeuver(secondaryManeuver, roadShield);
    }

    public static /* synthetic */ void renderSubManeuver$default(MapboxManeuverView mapboxManeuverView, SubManeuver subManeuver, RoadShield roadShield, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            roadShield = null;
        }
        mapboxManeuverView.renderSubManeuver(subManeuver, roadShield);
    }

    private final void showSecondaryManeuver() {
        this.mainLayoutBinding.secondaryManeuverText.setVisibility(0);
        updateConstraintsToHaveSecondary();
        this.mainLayoutBinding.primaryManeuverText.setMaxLines(1);
    }

    private final void updateConstraintsToHaveSecondary() {
        ViewGroup.LayoutParams layoutParams = this.mainLayoutBinding.primaryManeuverText.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        layoutParams2.topToTop = -1;
        layoutParams2.bottomToBottom = -1;
        layoutParams2.bottomToTop = this.mainLayoutBinding.secondaryManeuverText.getId();
        requestLayout();
    }

    private final void updateConstraintsToOnlyPrimary() {
        ViewGroup.LayoutParams layoutParams = this.mainLayoutBinding.primaryManeuverText.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        layoutParams2.topToTop = 0;
        layoutParams2.bottomToBottom = 0;
        requestLayout();
    }

    @NotNull
    public final i0 getManeuverViewState() {
        return this.maneuverViewState;
    }

    @VisibleForTesting(otherwise = 5)
    @NotNull
    /* JADX INFO: renamed from: getUpcomingManeuverAdapter$libnavui_maneuver_release, reason: from getter */
    public final MapboxUpcomingManeuverAdapter getUpcomingManeuverAdapter() {
        return this.upcomingManeuverAdapter;
    }

    public final boolean getUpcomingManeuverRenderingEnabled() {
        return this.upcomingManeuverRenderingEnabled;
    }

    public final void renderAddLanes(@NotNull Lane lane) {
        Intrinsics.j(lane, "lane");
        this.laneGuidanceAdapter.addLanes(lane.getAllLanes());
    }

    public final void renderDistanceRemaining(@NotNull StepDistance stepDistance) {
        Intrinsics.j(stepDistance, "stepDistance");
        this.mainLayoutBinding.stepDistance.renderDistanceRemaining(stepDistance);
    }

    @Deprecated(message = "The method is incapable of rendering Mapbox designed route shields. In cases where an instruction contains multiple shields, the method may only render 1 shield instead of multiple shields for that maneuver.", replaceWith = @ReplaceWith(expression = "renderManeuverWith(shields)", imports = {}))
    public final void renderManeuverShields(@NotNull Map<String, RoadShield> shieldMap) {
        Intrinsics.j(shieldMap, "shieldMap");
        List listD0 = CollectionsKt___CollectionsKt.d0(shieldMap.values());
        ArrayList arrayList = new ArrayList(kotlin.collections.g.v(listD0, 10));
        Iterator it = listD0.iterator();
        while (it.hasNext()) {
            arrayList.add(RoadShieldExKt.toRouteShield((RoadShield) it.next()));
        }
        this.routeShields.clear();
        this.routeShields.addAll(arrayList);
        renderManeuvers();
    }

    public final void renderManeuverWith(@NotNull List<? extends Expected<RouteShieldError, RouteShieldResult>> shields) {
        Intrinsics.j(shields, "shields");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : shields) {
            if (((Expected) obj).isError()) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        Pair pair = new Pair(arrayList, arrayList2);
        for (Expected expected : (Iterable) pair.h()) {
            StringBuilder sb = new StringBuilder();
            sb.append("id: ");
            sb.append(getId());
            sb.append(" -- error: ");
            RouteShieldError routeShieldError = (RouteShieldError) expected.getError();
            String errorMessage = null;
            sb.append((Object) (routeShieldError == null ? null : routeShieldError.getUrl()));
            sb.append(" - ");
            RouteShieldError routeShieldError2 = (RouteShieldError) expected.getError();
            if (routeShieldError2 != null) {
                errorMessage = routeShieldError2.getErrorMessage();
            }
            sb.append((Object) errorMessage);
            LoggerProviderKt.logE(sb.toString(), "MapboxManeuverView");
        }
        Iterable iterable = (Iterable) pair.i();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            RouteShieldResult routeShieldResult = (RouteShieldResult) ((Expected) it.next()).getValue();
            if (routeShieldResult != null) {
                arrayList3.add(routeShieldResult);
            }
        }
        ArrayList arrayList4 = new ArrayList(kotlin.collections.g.v(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((RouteShieldResult) it2.next()).getShield());
        }
        this.routeShields.clear();
        this.routeShields.addAll(arrayList4);
        renderManeuvers();
    }

    public final void renderManeuvers(@NotNull Expected<ManeuverError, List<Maneuver>> maneuvers) {
        Intrinsics.j(maneuvers, "maneuvers");
        maneuvers.onValue(new Expected.Action() { // from class: com.mapbox.navigation.ui.maneuver.view.a
            @Override // com.mapbox.bindgen.Expected.Action
            public final void run(Object obj) {
                MapboxManeuverView.m2089renderManeuvers$lambda3(this.f45320a, (List) obj);
            }
        });
    }

    public final void renderPrimary(@NotNull PrimaryManeuver primary, @Nullable Set<? extends RouteShield> routeShields) {
        Intrinsics.j(primary, "primary");
        this.mainLayoutBinding.primaryManeuverText.renderManeuver(primary, routeShields);
        this.mainLayoutBinding.maneuverIcon.renderPrimaryTurnIcon(primary);
    }

    @Deprecated(message = "The method is incapable of rendering Mapbox designed route shields. In cases where an instruction contains multiple shields, the method may only render 1 shield instead of multiple shields for that maneuver.", replaceWith = @ReplaceWith(expression = "renderPrimary(primary, roadShields)", imports = {}))
    @JvmOverloads
    public final void renderPrimaryManeuver(@NotNull PrimaryManeuver primary) {
        Intrinsics.j(primary, "primary");
        renderPrimaryManeuver$default(this, primary, null, 2, null);
    }

    public final void renderRemoveLanes() {
        this.laneGuidanceAdapter.removeLanes();
    }

    public final void renderSecondary(@Nullable SecondaryManeuver secondary, @Nullable Set<? extends RouteShield> routeShields) {
        this.mainLayoutBinding.secondaryManeuverText.renderManeuver(secondary, routeShields);
    }

    @Deprecated(message = "The method is incapable of rendering Mapbox designed route shields. In cases where an instruction contains multiple shields, the method may only render 1 shield instead of multiple shields for that maneuver.", replaceWith = @ReplaceWith(expression = "renderSecondary(secondary, roadShields)", imports = {}))
    @JvmOverloads
    public final void renderSecondaryManeuver(@Nullable SecondaryManeuver secondaryManeuver) {
        renderSecondaryManeuver$default(this, secondaryManeuver, null, 2, null);
    }

    public final void renderSub(@Nullable SubManeuver sub, @Nullable Set<? extends RouteShield> routeShields) {
        this.subLayoutBinding.subManeuverText.renderManeuver(sub, routeShields);
        this.subLayoutBinding.subManeuverIcon.renderSubTurnIcon(sub);
    }

    @Deprecated(message = "The method is incapable of rendering Mapbox designed route shields. In cases where an instruction contains multiple shields, the method may only render 1 shield instead of multiple shields for that maneuver.", replaceWith = @ReplaceWith(expression = "renderSub(sub, roadShields)", imports = {}))
    @JvmOverloads
    public final void renderSubManeuver(@Nullable SubManeuver subManeuver) {
        renderSubManeuver$default(this, subManeuver, null, 2, null);
    }

    public final void setUpcomingManeuverRenderingEnabled(boolean z6) {
        if (z6 != this.upcomingManeuverRenderingEnabled && !z6 && this.binding.upcomingManeuverRecycler.getVisibility() == 0) {
            updateUpcomingManeuversVisibility(8);
        }
        this.upcomingManeuverRenderingEnabled = z6;
    }

    @Deprecated(message = "The function is deprecated.", replaceWith = @ReplaceWith(expression = "updateOptions(options)", imports = {}))
    public final void updateLaneGuidanceIconStyle(@StyleRes int style) {
        this.laneGuidanceAdapter.updateStyle(style);
    }

    public final void updateManeuverViewOptions(@NotNull ManeuverViewOptions options) {
        Intrinsics.j(options, "options");
        this.maneuverViewOptions = options;
        this.subLayoutBinding.subManeuverText.updateOptions(options.getSubManeuverOptions());
        this.mainLayoutBinding.primaryManeuverText.updateOptions(this.maneuverViewOptions.getPrimaryManeuverOptions());
        this.mainLayoutBinding.secondaryManeuverText.updateOptions(this.maneuverViewOptions.getSecondaryManeuverOptions());
        TextViewCompat.setTextAppearance(this.mainLayoutBinding.primaryManeuverText, this.maneuverViewOptions.getPrimaryManeuverOptions().getTextAppearance());
        TextViewCompat.setTextAppearance(this.mainLayoutBinding.secondaryManeuverText, this.maneuverViewOptions.getSecondaryManeuverOptions().getTextAppearance());
        TextViewCompat.setTextAppearance(this.subLayoutBinding.subManeuverText, this.maneuverViewOptions.getSubManeuverOptions().getTextAppearance());
        TextViewCompat.setTextAppearance(this.mainLayoutBinding.stepDistance, this.maneuverViewOptions.getStepDistanceTextAppearance());
        this.binding.mainManeuverLayout.setBackgroundColor(ContextCompat.getColor(getContext(), this.maneuverViewOptions.getManeuverBackgroundColor()));
        this.binding.subManeuverLayout.setBackgroundColor(ContextCompat.getColor(getContext(), this.maneuverViewOptions.getSubManeuverBackgroundColor()));
        this.laneGuidanceAdapter.updateStyle(this.maneuverViewOptions.getLaneGuidanceTurnIconManeuver());
        this.mainLayoutBinding.maneuverIcon.updateTurnIconStyle(new ContextThemeWrapper(getContext(), this.maneuverViewOptions.getTurnIconManeuver()));
        this.subLayoutBinding.subManeuverIcon.updateTurnIconStyle(new ContextThemeWrapper(getContext(), this.maneuverViewOptions.getTurnIconManeuver()));
        this.binding.upcomingManeuverRecycler.setBackgroundColor(ContextCompat.getColor(getContext(), this.maneuverViewOptions.getUpcomingManeuverBackgroundColor()));
        this.upcomingManeuverAdapter.updateManeuverViewOptions(this.maneuverViewOptions);
        this.upcomingManeuverAdapter.updateUpcomingManeuverIconStyle(new ContextThemeWrapper(getContext(), this.maneuverViewOptions.getTurnIconManeuver()));
    }

    @Deprecated(message = "The function is incapable to style the exit text inside a Primary Maneuver.", replaceWith = @ReplaceWith(expression = "updateOptions(options)", imports = {}))
    public final void updatePrimaryManeuverTextAppearance(@StyleRes int style) {
        TextViewCompat.setTextAppearance(this.mainLayoutBinding.primaryManeuverText, style);
    }

    public final void updatePrimaryManeuverTextVisibility(int visibility) {
        this.mainLayoutBinding.primaryManeuverText.setVisibility(visibility);
    }

    @Deprecated(message = "The function is incapable to style the exit text inside a Secondary Maneuver.", replaceWith = @ReplaceWith(expression = "updateOptions(options)", imports = {}))
    public final void updateSecondaryManeuverTextAppearance(@StyleRes int style) {
        TextViewCompat.setTextAppearance(this.mainLayoutBinding.secondaryManeuverText, style);
    }

    public final void updateSecondaryManeuverVisibility(int visibility) {
        if (visibility == 0) {
            showSecondaryManeuver();
        } else if (visibility == 4) {
            hideSecondaryManeuver(4);
        } else {
            if (visibility != 8) {
                return;
            }
            hideSecondaryManeuver(8);
        }
    }

    @Deprecated(message = "The function is deprecated.", replaceWith = @ReplaceWith(expression = "updateOptions(options)", imports = {}))
    public final void updateStepDistanceTextAppearance(@StyleRes int style) {
        TextViewCompat.setTextAppearance(this.mainLayoutBinding.stepDistance, style);
    }

    @Deprecated(message = "The function is deprecated.", replaceWith = @ReplaceWith(expression = "updateOptions(options)", imports = {}))
    public final void updateStyle(@StyleRes int style) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(style, R.styleable.MapboxManeuverView);
        Intrinsics.i(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…eable.MapboxManeuverView)");
        applyAttributes(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Deprecated(message = "The function is incapable to style the exit text inside a Sub Maneuver.", replaceWith = @ReplaceWith(expression = "updateOptions(options)", imports = {}))
    public final void updateSubManeuverTextAppearance(@StyleRes int style) {
        TextViewCompat.setTextAppearance(this.subLayoutBinding.subManeuverText, style);
    }

    public final void updateSubManeuverViewVisibility(int visibility) {
        this.binding.subManeuverLayout.setVisibility(visibility);
    }

    public final void updateTurnIconResources(@NotNull TurnIconResources turnIconResources) {
        Intrinsics.j(turnIconResources, "turnIconResources");
        this.mainLayoutBinding.maneuverIcon.updateTurnIconResources(turnIconResources);
        this.subLayoutBinding.subManeuverIcon.updateTurnIconResources(turnIconResources);
    }

    @Deprecated(message = "The function is deprecated.", replaceWith = @ReplaceWith(expression = "updateOptions(options)", imports = {}))
    public final void updateTurnIconStyle(@StyleRes int style) {
        this.mainLayoutBinding.maneuverIcon.updateTurnIconStyle(new ContextThemeWrapper(getContext(), style));
        this.subLayoutBinding.subManeuverIcon.updateTurnIconStyle(new ContextThemeWrapper(getContext(), style));
        this.upcomingManeuverAdapter.updateUpcomingManeuverIconStyle(new ContextThemeWrapper(getContext(), style));
    }

    @Deprecated(message = "The function is deprecated.", replaceWith = @ReplaceWith(expression = "updateOptions(options)", imports = {}))
    public final void updateUpcomingManeuverStepDistanceTextAppearance(@StyleRes int style) {
        this.upcomingManeuverAdapter.updateUpcomingManeuverStepDistanceTextAppearance(style);
    }

    public final void updateUpcomingManeuversVisibility(int visibility) {
        if (visibility == 0) {
            this._maneuverViewState.setValue(MapboxManeuverViewState.EXPANDED.INSTANCE);
        } else {
            this._maneuverViewState.setValue(MapboxManeuverViewState.COLLAPSED.INSTANCE);
        }
        this.binding.upcomingManeuverRecycler.setVisibility(visibility);
    }

    @Deprecated(message = "The function is incapable to style the exit text inside a Primary Maneuver.", replaceWith = @ReplaceWith(expression = "updateOptions(options)", imports = {}))
    public final void updateUpcomingPrimaryManeuverTextAppearance(@StyleRes int style) {
        this.upcomingManeuverAdapter.updateUpcomingPrimaryManeuverTextAppearance(style);
    }

    @Deprecated(message = "The function is incapable to style the exit text inside a Secondary Maneuver.", replaceWith = @ReplaceWith(expression = "updateOptions(options)", imports = {}))
    public final void updateUpcomingSecondaryManeuverTextAppearance(@StyleRes int style) {
        this.upcomingManeuverAdapter.updateUpcomingSecondaryManeuverTextAppearance(style);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapboxManeuverView(@NotNull Context context) {
        this(context, null);
        Intrinsics.j(context, "context");
    }

    private final void renderManeuvers() {
        if (!this.currentlyRenderedManeuvers.isEmpty()) {
            drawManeuver(this.currentlyRenderedManeuvers.get(0), this.routeShields);
            this.upcomingManeuverAdapter.updateShields(this.routeShields);
            drawUpcomingManeuvers(CollectionsKt___CollectionsKt.a0(this.currentlyRenderedManeuvers, 1));
        }
    }

    @Deprecated(message = "The method is incapable of rendering Mapbox designed route shields. In cases where an instruction contains multiple shields, the method may only render 1 shield instead of multiple shields for that maneuver.", replaceWith = @ReplaceWith(expression = "renderPrimary(primary, roadShields)", imports = {}))
    @JvmOverloads
    public final void renderPrimaryManeuver(@NotNull PrimaryManeuver primary, @Nullable RoadShield roadShield) {
        Intrinsics.j(primary, "primary");
        renderPrimary(primary, roadShield != null ? w.d(RoadShieldExKt.toRouteShield(roadShield)) : null);
    }

    @Deprecated(message = "The method is incapable of rendering Mapbox designed route shields. In cases where an instruction contains multiple shields, the method may only render 1 shield instead of multiple shields for that maneuver.", replaceWith = @ReplaceWith(expression = "renderSecondary(secondary, roadShields)", imports = {}))
    @JvmOverloads
    public final void renderSecondaryManeuver(@Nullable SecondaryManeuver secondary, @Nullable RoadShield roadShield) {
        renderSecondary(secondary, roadShield != null ? w.d(RoadShieldExKt.toRouteShield(roadShield)) : null);
    }

    @Deprecated(message = "The method is incapable of rendering Mapbox designed route shields. In cases where an instruction contains multiple shields, the method may only render 1 shield instead of multiple shields for that maneuver.", replaceWith = @ReplaceWith(expression = "renderSub(sub, roadShields)", imports = {}))
    @JvmOverloads
    public final void renderSubManeuver(@Nullable SubManeuver sub, @Nullable RoadShield roadShield) {
        renderSub(sub, roadShield != null ? w.d(RoadShieldExKt.toRouteShield(roadShield)) : null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MapboxManeuverView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.style.MapboxStyleManeuverView, null, 8, null);
        Intrinsics.j(context, "context");
    }

    public /* synthetic */ MapboxManeuverView(Context context, AttributeSet attributeSet, int i7, ManeuverViewOptions maneuverViewOptions, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, attributeSet, i7, (i8 & 8) != 0 ? new ManeuverViewOptions.Builder().build() : maneuverViewOptions);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MapboxManeuverView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i7, @NotNull ManeuverViewOptions options) {
        super(context, attributeSet, i7);
        Intrinsics.j(context, "context");
        Intrinsics.j(options, "options");
        v vVarA = k0.a(MapboxManeuverViewState.COLLAPSED.INSTANCE);
        this._maneuverViewState = vVarA;
        this.maneuverViewState = kotlinx.coroutines.flow.g.a(vVarA);
        this.maneuverViewOptions = new ManeuverViewOptions.Builder().build();
        Context context2 = getContext();
        Intrinsics.i(context2, "context");
        MapboxLaneGuidanceAdapter mapboxLaneGuidanceAdapter = new MapboxLaneGuidanceAdapter(context2);
        this.laneGuidanceAdapter = mapboxLaneGuidanceAdapter;
        Context context3 = getContext();
        Intrinsics.i(context3, "context");
        MapboxUpcomingManeuverAdapter mapboxUpcomingManeuverAdapter = new MapboxUpcomingManeuverAdapter(context3);
        this.upcomingManeuverAdapter = mapboxUpcomingManeuverAdapter;
        MapboxManeuverLayoutBinding mapboxManeuverLayoutBindingInflate = MapboxManeuverLayoutBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.i(mapboxManeuverLayoutBindingInflate, "inflate(\n        LayoutI… this,\n        true\n    )");
        this.binding = mapboxManeuverLayoutBindingInflate;
        MapboxMainManeuverLayoutBinding mapboxMainManeuverLayoutBindingBind = MapboxMainManeuverLayoutBinding.bind(mapboxManeuverLayoutBindingInflate.getRoot());
        Intrinsics.i(mapboxMainManeuverLayoutBindingBind, "bind(binding.root)");
        this.mainLayoutBinding = mapboxMainManeuverLayoutBindingBind;
        MapboxSubManeuverLayoutBinding mapboxSubManeuverLayoutBindingBind = MapboxSubManeuverLayoutBinding.bind(mapboxManeuverLayoutBindingInflate.getRoot());
        Intrinsics.i(mapboxSubManeuverLayoutBindingBind, "bind(binding.root)");
        this.subLayoutBinding = mapboxSubManeuverLayoutBindingBind;
        this.routeShields = new LinkedHashSet();
        this.currentlyRenderedManeuvers = new ArrayList();
        this.upcomingManeuverRenderingEnabled = true;
        RecyclerView recyclerView = mapboxManeuverLayoutBindingInflate.laneGuidanceRecycler;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setAdapter(mapboxLaneGuidanceAdapter);
        MapboxManeuversList mapboxManeuversList = mapboxManeuverLayoutBindingInflate.upcomingManeuverRecycler;
        mapboxManeuversList.setLayoutManager(new LinearLayoutManager(mapboxManeuversList.getContext(), 1, false));
        mapboxManeuversList.setAdapter(mapboxUpcomingManeuverAdapter);
        setOnClickListener(new View.OnClickListener() { // from class: com.mapbox.navigation.ui.maneuver.view.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapboxManeuverView.m2088_init_$lambda2(this.f45321b, view);
            }
        });
        mapboxSubManeuverLayoutBindingBind.subManeuverText.updateOptions(this.maneuverViewOptions.getSubManeuverOptions());
        mapboxMainManeuverLayoutBindingBind.primaryManeuverText.updateOptions(this.maneuverViewOptions.getPrimaryManeuverOptions());
        mapboxMainManeuverLayoutBindingBind.secondaryManeuverText.updateOptions(this.maneuverViewOptions.getSecondaryManeuverOptions());
        this.maneuverViewOptions = options;
        initAttributes(attributeSet);
    }
}
