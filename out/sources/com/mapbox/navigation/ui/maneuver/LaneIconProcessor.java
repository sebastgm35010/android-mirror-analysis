package com.mapbox.navigation.ui.maneuver;

import androidx.exifinterface.media.ExifInterface;
import com.mapbox.navigation.ui.maneuver.model.LaneIcon;
import com.mapbox.navigation.ui.maneuver.model.LaneIconResources;
import com.mapbox.navigation.ui.maneuver.model.LaneIndicator;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.f;
import kotlin.collections.t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\b\u0000\u0018\u0000 $2\u00020\u0001:\u0001$B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001c\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fJ\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0015H\u0002J\u0018\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007H\u0002J\u0018\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007H\u0002J&\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u00072\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013H\u0002J/\u0010\u001e\u001a\u00020\u001b\"\u0004\b\u0000\u0010\u001f*\b\u0012\u0004\u0012\u0002H\u001f0\u00132\u0006\u0010 \u001a\u0002H\u001f2\u0006\u0010!\u001a\u00020\bH\u0000¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006%"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/LaneIconProcessor;", "", "laneIconResources", "Lcom/mapbox/navigation/ui/maneuver/model/LaneIconResources;", "(Lcom/mapbox/navigation/ui/maneuver/model/LaneIconResources;)V", "availableLaneNames", "", "", "", "getLaneIconResources", "()Lcom/mapbox/navigation/ui/maneuver/model/LaneIconResources;", "convertDirectionsToLaneName", "Lkotlin/Pair;", "", "laneIndication", "Lcom/mapbox/navigation/ui/maneuver/model/LaneIndicator;", "getLaneIcon", "Lcom/mapbox/navigation/ui/maneuver/model/LaneIcon;", "getSortedIndications", "", "directions", "", "isLaneLeftward", "direction", "drivingSide", "isLaneRightward", "prependOpposite", "", "toLeftward", "turnLaneList", "rearrange", ExifInterface.GPS_DIRECTION_TRUE, "item", "newIndex", "rearrange$libnavui_maneuver_release", "(Ljava/util/List;Ljava/lang/Object;I)V", "Companion", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LaneIconProcessor {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String LANE = "lane";

    @Deprecated
    @NotNull
    private static final String OPPOSITE = "opposite";

    @Deprecated
    @NotNull
    private static final String OPPOSITE_SHARP_TURN = "opposite sharp turn";

    @Deprecated
    @NotNull
    private static final String OPPOSITE_SLIGHT_TURN = "opposite slight turn";

    @Deprecated
    @NotNull
    private static final String OPPOSITE_TURN = "opposite turn";

    @Deprecated
    @NotNull
    private static final String SHARP_TURN = "sharp turn";

    @Deprecated
    @NotNull
    private static final String SLIGHT_TURN = "slight turn";

    @Deprecated
    @NotNull
    private static final String STRAIGHT = "straight";

    @Deprecated
    @NotNull
    private static final String TURN = "turn";

    @Deprecated
    @NotNull
    private static final String USING = "using";

    @Deprecated
    @NotNull
    private static final String U_TURN = "uturn";

    @NotNull
    private final Map<String, Integer> availableLaneNames;

    @NotNull
    private final LaneIconResources laneIconResources;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/LaneIconProcessor$Companion;", "", "()V", "LANE", "", "OPPOSITE", "OPPOSITE_SHARP_TURN", "OPPOSITE_SLIGHT_TURN", "OPPOSITE_TURN", "SHARP_TURN", "SLIGHT_TURN", "STRAIGHT", "TURN", "USING", "U_TURN", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public LaneIconProcessor(@NotNull LaneIconResources laneIconResources) {
        Intrinsics.j(laneIconResources, "laneIconResources");
        this.laneIconResources = laneIconResources;
        this.availableLaneNames = t.l(TuplesKt.a("lane opposite slight turn or slight turn", Integer.valueOf(laneIconResources.getLaneOppositeSlightTurnOrSlightTurn())), TuplesKt.a("lane opposite slight turn or slight turn using slight turn", Integer.valueOf(laneIconResources.getLaneOppositeSlightTurnOrSlightTurnUsingSlightTurn())), TuplesKt.a("lane opposite slight turn or straight or slight turn", Integer.valueOf(laneIconResources.getLaneOppositeSlightTurnOrStraightOrSlightTurn())), TuplesKt.a("lane opposite slight turn or straight or slight turn using slight turn", Integer.valueOf(laneIconResources.getLaneOppositeSlightTurnOrStraightOrSlightTurnUsingSlightTurn())), TuplesKt.a("lane opposite slight turn or straight or slight turn using straight", Integer.valueOf(laneIconResources.getLaneOppositeSlightTurnOrStraightOrSlightTurnUsingStraight())), TuplesKt.a("lane opposite slight turn or straight or turn", Integer.valueOf(laneIconResources.getLaneOppositeSlightTurnOrStraightOrTurn())), TuplesKt.a("lane opposite slight turn or straight or turn using straight", Integer.valueOf(laneIconResources.getLaneOppositeSlightTurnOrStraightOrTurnUsingStraight())), TuplesKt.a("lane opposite slight turn or straight or turn using turn", Integer.valueOf(laneIconResources.getLaneOppositeSlightTurnOrStraightOrTurnUsingTurn())), TuplesKt.a("lane opposite slight turn or turn", Integer.valueOf(laneIconResources.getLaneOppositeSlightTurnOrTurn())), TuplesKt.a("lane opposite slight turn or turn using turn", Integer.valueOf(laneIconResources.getLaneOppositeSlightTurnOrTurnUsingTurn())), TuplesKt.a("lane opposite turn or slight turn", Integer.valueOf(laneIconResources.getLaneOppositeTurnOrSlightTurn())), TuplesKt.a("lane opposite turn or slight turn using slight turn", Integer.valueOf(laneIconResources.getLaneOppositeTurnOrSlightTurnUsingSlightTurn())), TuplesKt.a("lane opposite turn or straight or slight turn", Integer.valueOf(laneIconResources.getLaneOppositeTurnOrStraightOrSlightTurn())), TuplesKt.a("lane opposite turn or straight or slight turn using slight turn", Integer.valueOf(laneIconResources.getLaneOppositeTurnOrStraightOrSlightTurnUsingSlightTurn())), TuplesKt.a("lane opposite turn or straight or slight turn using straight", Integer.valueOf(laneIconResources.getLaneOppositeTurnOrStraightOrSlightTurnUsingStraight())), TuplesKt.a("lane opposite turn or straight or turn", Integer.valueOf(laneIconResources.getLaneOppositeTurnOrStraightOrTurn())), TuplesKt.a("lane opposite turn or straight or turn using straight", Integer.valueOf(laneIconResources.getLaneOppositeTurnOrStraightOrTurnUsingStraight())), TuplesKt.a("lane opposite turn or straight or turn using turn", Integer.valueOf(laneIconResources.getLaneOppositeTurnOrStraightOrTurnUsingTurn())), TuplesKt.a("lane opposite turn or turn", Integer.valueOf(laneIconResources.getLaneOppositeTurnOrTurn())), TuplesKt.a("lane opposite turn or turn using turn", Integer.valueOf(laneIconResources.getLaneOppositeTurnOrTurnUsingTurn())), TuplesKt.a("lane sharp turn", Integer.valueOf(laneIconResources.getLaneSharpTurn())), TuplesKt.a("lane sharp turn using sharp turn", Integer.valueOf(laneIconResources.getLaneSharpTurnUsingSharpTurn())), TuplesKt.a("lane slight turn", Integer.valueOf(laneIconResources.getLaneSlightTurn())), TuplesKt.a("lane slight turn or sharp turn", Integer.valueOf(laneIconResources.getLaneSlightTurnOrSharpTurn())), TuplesKt.a("lane slight turn or sharp turn using sharp turn", Integer.valueOf(laneIconResources.getLaneSlightTurnOrSharpTurnUsingSharpTurn())), TuplesKt.a("lane slight turn or sharp turn using slight turn", Integer.valueOf(laneIconResources.getLaneSlightTurnOrSharpTurnUsingSlightTurn())), TuplesKt.a("lane slight turn or turn", Integer.valueOf(laneIconResources.getLaneSlightTurnOrTurn())), TuplesKt.a("lane slight turn or turn using slight turn", Integer.valueOf(laneIconResources.getLaneSlightTurnOrTurnUsingSlightTurn())), TuplesKt.a("lane slight turn or turn using turn", Integer.valueOf(laneIconResources.getLaneSlightTurnOrTurnUsingTurn())), TuplesKt.a("lane slight turn or uturn", Integer.valueOf(laneIconResources.getLaneSlightTurnOrUturn())), TuplesKt.a("lane slight turn or uturn using slight turn", Integer.valueOf(laneIconResources.getLaneSlightTurnOrUturnUsingSlightTurn())), TuplesKt.a("lane slight turn or uturn using uturn", Integer.valueOf(laneIconResources.getLaneSlightTurnOrUturnUsingUturn())), TuplesKt.a("lane slight turn using slight turn", Integer.valueOf(laneIconResources.getLaneSlightTurnUsingSlightTurn())), TuplesKt.a("lane straight", Integer.valueOf(laneIconResources.getLaneStraight())), TuplesKt.a("lane straight or sharp turn", Integer.valueOf(laneIconResources.getLaneStraightOrSharpTurn())), TuplesKt.a("lane straight or sharp turn using sharp turn", Integer.valueOf(laneIconResources.getLaneStraightOrSharpTurnUsingSharpTurn())), TuplesKt.a("lane straight or sharp turn using straight", Integer.valueOf(laneIconResources.getLaneStraightOrSharpTurnUsingStraight())), TuplesKt.a("lane straight or slight turn", Integer.valueOf(laneIconResources.getLaneStraightOrSlightTurn())), TuplesKt.a("lane straight or slight turn or turn", Integer.valueOf(laneIconResources.getLaneStraightOrSlightTurnOrTurn())), TuplesKt.a("lane straight or slight turn or turn using slight turn", Integer.valueOf(laneIconResources.getLaneStraightOrSlightTurnOrTurnUsingSlightTurn())), TuplesKt.a("lane straight or slight turn or turn using straight", Integer.valueOf(laneIconResources.getLaneStraightOrSlightTurnOrTurnUsingStraight())), TuplesKt.a("lane straight or slight turn or turn using turn", Integer.valueOf(laneIconResources.getLaneStraightOrSlightTurnOrTurnUsingTurn())), TuplesKt.a("lane straight or slight turn using slight turn", Integer.valueOf(laneIconResources.getLaneStraightOrSlightTurnUsingSlightTurn())), TuplesKt.a("lane straight or slight turn using straight", Integer.valueOf(laneIconResources.getLaneStraightOrSlightTurnUsingStraight())), TuplesKt.a("lane straight or turn", Integer.valueOf(laneIconResources.getLaneStraightOrTurn())), TuplesKt.a("lane straight or turn or uturn", Integer.valueOf(laneIconResources.getLaneStraightOrTurnOrUturn())), TuplesKt.a("lane straight or turn or uturn using straight", Integer.valueOf(laneIconResources.getLaneStraightOrTurnOrUturnUsingStraight())), TuplesKt.a("lane straight or turn or uturn using turn", Integer.valueOf(laneIconResources.getLaneStraightOrTurnOrUturnUsingTurn())), TuplesKt.a("lane straight or turn or uturn using uturn", Integer.valueOf(laneIconResources.getLaneStraightOrTurnOrUturnUsingUturn())), TuplesKt.a("lane straight or turn using straight", Integer.valueOf(laneIconResources.getLaneStraightOrTurnUsingStraight())), TuplesKt.a("lane straight or turn using turn", Integer.valueOf(laneIconResources.getLaneStraightOrTurnUsingTurn())), TuplesKt.a("lane straight or uturn", Integer.valueOf(laneIconResources.getLaneStraightOrUturn())), TuplesKt.a("lane straight or uturn using straight", Integer.valueOf(laneIconResources.getLaneStraightOrUturnUsingStraight())), TuplesKt.a("lane straight or uturn using uturn", Integer.valueOf(laneIconResources.getLaneStraightOrUturnUsingUturn())), TuplesKt.a("lane straight using straight", Integer.valueOf(laneIconResources.getLaneStraightUsingStraight())), TuplesKt.a("lane turn", Integer.valueOf(laneIconResources.getLaneTurn())), TuplesKt.a("lane turn or sharp turn", Integer.valueOf(laneIconResources.getLaneTurnOrSharpTurn())), TuplesKt.a("lane turn or sharp turn using sharp turn", Integer.valueOf(laneIconResources.getLaneTurnOrSharpTurnUsingSharpTurn())), TuplesKt.a("lane turn or sharp turn using turn", Integer.valueOf(laneIconResources.getLaneTurnOrSharpTurnUsingTurn())), TuplesKt.a("lane turn or uturn", Integer.valueOf(laneIconResources.getLaneTurnOrUturn())), TuplesKt.a("lane turn or uturn using turn", Integer.valueOf(laneIconResources.getLaneTurnOrUturnUsingTurn())), TuplesKt.a("lane turn or uturn using uturn", Integer.valueOf(laneIconResources.getLaneTurnOrUturnUsingUturn())), TuplesKt.a("lane turn using turn", Integer.valueOf(laneIconResources.getLaneTurnUsingTurn())), TuplesKt.a("lane uturn", Integer.valueOf(laneIconResources.getLaneUturn())), TuplesKt.a("lane uturn using uturn", Integer.valueOf(laneIconResources.getLaneUturnUsingUturn())));
    }

    private final Pair<String, Boolean> convertDirectionsToLaneName(LaneIndicator laneIndication) {
        boolean z6;
        String strE;
        String drivingSide = laneIndication.getDrivingSide();
        String activeDirection = laneIndication.getActiveDirection();
        List<String> arrayList = new ArrayList<>();
        arrayList.addAll(laneIndication.getDirections());
        boolean z7 = false;
        boolean z8 = false;
        for (String str : arrayList) {
            if (isLaneLeftward(str, drivingSide)) {
                z7 = true;
            } else if (isLaneRightward(str, drivingSide)) {
                z8 = true;
            }
        }
        if (!z7 || !z8) {
            z6 = z7;
        } else if (activeDirection != null && isLaneLeftward(activeDirection, drivingSide)) {
            prependOpposite(false, drivingSide, arrayList);
        } else {
            prependOpposite(true, drivingSide, arrayList);
        }
        int i7 = 0;
        for (Object obj : arrayList) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                f.u();
            }
            arrayList.set(i7, m.E(m.E((String) obj, "left", "turn", false, 4, null), "right", "turn", false, 4, null));
            i7 = i8;
        }
        String strE2 = null;
        if (activeDirection != null && (strE = m.E(activeDirection, "left", "turn", false, 4, null)) != null) {
            strE2 = m.E(strE, "right", "turn", false, 4, null);
        }
        if (arrayList.size() > 3) {
            if (strE2 != null) {
                rearrange$libnavui_maneuver_release(arrayList, strE2, 0);
            }
            arrayList = CollectionsKt___CollectionsKt.U0(CollectionsKt___CollectionsKt.M0(arrayList, 3));
        }
        String strS = Intrinsics.s("lane ", CollectionsKt___CollectionsKt.p0(getSortedIndications(arrayList), " or ", null, null, 0, null, null, 62, null));
        if (strE2 != null) {
            strS = strS + " using " + strE2;
        }
        return new Pair<>(strS, Boolean.valueOf(z6));
    }

    private final List<String> getSortedIndications(List<String> directions) {
        ArrayList arrayList = new ArrayList();
        if (directions.contains(OPPOSITE_SHARP_TURN)) {
            arrayList.add(OPPOSITE_SHARP_TURN);
        }
        if (directions.contains(OPPOSITE_TURN)) {
            arrayList.add(OPPOSITE_TURN);
        }
        if (directions.contains(OPPOSITE_SLIGHT_TURN)) {
            arrayList.add(OPPOSITE_SLIGHT_TURN);
        }
        if (directions.contains("straight")) {
            arrayList.add("straight");
        }
        if (directions.contains(SLIGHT_TURN)) {
            arrayList.add(SLIGHT_TURN);
        }
        if (directions.contains("turn")) {
            arrayList.add("turn");
        }
        if (directions.contains(SHARP_TURN)) {
            arrayList.add(SHARP_TURN);
        }
        if (directions.contains("uturn")) {
            arrayList.add("uturn");
        }
        return arrayList;
    }

    private final boolean isLaneLeftward(String direction, String drivingSide) {
        return Intrinsics.e(direction, "uturn") ? Intrinsics.e(drivingSide, "right") : StringsKt__StringsKt.N(direction, "left", false, 2, null);
    }

    private final boolean isLaneRightward(String direction, String drivingSide) {
        return Intrinsics.e(direction, "uturn") ? Intrinsics.e(drivingSide, "left") : StringsKt__StringsKt.N(direction, "right", false, 2, null);
    }

    private final void prependOpposite(boolean toLeftward, String drivingSide, List<String> turnLaneList) {
        int i7 = 0;
        if (toLeftward) {
            for (Object obj : turnLaneList) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    f.u();
                }
                String str = (String) obj;
                if (isLaneLeftward(str, drivingSide)) {
                    turnLaneList.set(i7, Intrinsics.s("opposite ", str));
                }
                i7 = i8;
            }
            return;
        }
        if (toLeftward) {
            return;
        }
        for (Object obj2 : turnLaneList) {
            int i9 = i7 + 1;
            if (i7 < 0) {
                f.u();
            }
            String str2 = (String) obj2;
            if (isLaneRightward(str2, drivingSide)) {
                turnLaneList.set(i7, Intrinsics.s("opposite ", str2));
            }
            i7 = i9;
        }
    }

    @NotNull
    public final LaneIcon getLaneIcon(@NotNull LaneIndicator laneIndication) {
        Intrinsics.j(laneIndication, "laneIndication");
        Pair<String, Boolean> pairConvertDirectionsToLaneName = convertDirectionsToLaneName(laneIndication);
        String str = (String) pairConvertDirectionsToLaneName.h();
        boolean zBooleanValue = ((Boolean) pairConvertDirectionsToLaneName.i()).booleanValue();
        if (this.availableLaneNames.containsKey(str)) {
            Integer num = this.availableLaneNames.get(str);
            Intrinsics.g(num);
            return new LaneIcon(num.intValue(), zBooleanValue);
        }
        if (laneIndication.getActiveDirection() == null) {
            Integer num2 = this.availableLaneNames.get("lane straight");
            Intrinsics.g(num2);
            return new LaneIcon(num2.intValue(), zBooleanValue);
        }
        String strE = m.E(m.E(laneIndication.getActiveDirection(), "right", "turn", false, 4, null), "left", "turn", false, 4, null);
        String str2 = "lane " + strE + " using " + strE;
        if (this.availableLaneNames.containsKey(str)) {
            Integer num3 = this.availableLaneNames.get(str2);
            Intrinsics.g(num3);
            return new LaneIcon(num3.intValue(), zBooleanValue);
        }
        Integer num4 = this.availableLaneNames.get("lane straight");
        Intrinsics.g(num4);
        return new LaneIcon(num4.intValue(), zBooleanValue);
    }

    @NotNull
    public final LaneIconResources getLaneIconResources() {
        return this.laneIconResources;
    }

    public final <T> void rearrange$libnavui_maneuver_release(@NotNull List<T> list, T t6, int i7) {
        Intrinsics.j(list, "<this>");
        int iIndexOf = list.indexOf(t6);
        if (iIndexOf < 0) {
            return;
        }
        list.remove(iIndexOf);
        list.add(i7, t6);
    }
}
