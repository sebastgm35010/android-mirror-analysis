package com.mapbox.navigation.ui.maneuver.model;

import androidx.annotation.DrawableRes;
import com.mapbox.navigation.ui.maneuver.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000)\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0003\b\u0084\u0001\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0002\u008f\u0001B\u0091\u0005\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\t\u001a\u00020\u0003\u0012\b\b\u0001\u0010\n\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\f\u001a\u00020\u0003\u0012\b\b\u0001\u0010\r\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u001c\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u001d\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u001e\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u001f\u001a\u00020\u0003\u0012\b\b\u0001\u0010 \u001a\u00020\u0003\u0012\b\b\u0001\u0010!\u001a\u00020\u0003\u0012\b\b\u0001\u0010\"\u001a\u00020\u0003\u0012\b\b\u0001\u0010#\u001a\u00020\u0003\u0012\b\b\u0001\u0010$\u001a\u00020\u0003\u0012\b\b\u0001\u0010%\u001a\u00020\u0003\u0012\b\b\u0001\u0010&\u001a\u00020\u0003\u0012\b\b\u0001\u0010'\u001a\u00020\u0003\u0012\b\b\u0001\u0010(\u001a\u00020\u0003\u0012\b\b\u0001\u0010)\u001a\u00020\u0003\u0012\b\b\u0001\u0010*\u001a\u00020\u0003\u0012\b\b\u0001\u0010+\u001a\u00020\u0003\u0012\b\b\u0001\u0010,\u001a\u00020\u0003\u0012\b\b\u0001\u0010-\u001a\u00020\u0003\u0012\b\b\u0001\u0010.\u001a\u00020\u0003\u0012\b\b\u0001\u0010/\u001a\u00020\u0003\u0012\b\b\u0001\u00100\u001a\u00020\u0003\u0012\b\b\u0001\u00101\u001a\u00020\u0003\u0012\b\b\u0001\u00102\u001a\u00020\u0003\u0012\b\b\u0001\u00103\u001a\u00020\u0003\u0012\b\b\u0001\u00104\u001a\u00020\u0003\u0012\b\b\u0001\u00105\u001a\u00020\u0003\u0012\b\b\u0001\u00106\u001a\u00020\u0003\u0012\b\b\u0001\u00107\u001a\u00020\u0003\u0012\b\b\u0001\u00108\u001a\u00020\u0003\u0012\b\b\u0001\u00109\u001a\u00020\u0003\u0012\b\b\u0001\u0010:\u001a\u00020\u0003\u0012\b\b\u0001\u0010;\u001a\u00020\u0003\u0012\b\b\u0001\u0010<\u001a\u00020\u0003\u0012\b\b\u0001\u0010=\u001a\u00020\u0003\u0012\b\b\u0001\u0010>\u001a\u00020\u0003\u0012\b\b\u0001\u0010?\u001a\u00020\u0003\u0012\b\b\u0001\u0010@\u001a\u00020\u0003\u0012\b\b\u0001\u0010A\u001a\u00020\u0003\u0012\b\b\u0001\u0010B\u001a\u00020\u0003\u0012\b\b\u0001\u0010C\u001a\u00020\u0003¢\u0006\u0002\u0010DJ\u0016\u0010\u0087\u0001\u001a\u00030\u0088\u00012\t\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\t\u0010\u008a\u0001\u001a\u00020\u0003H\u0016J\b\u0010\u008b\u0001\u001a\u00030\u008c\u0001J\n\u0010\u008d\u0001\u001a\u00030\u008e\u0001H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u0010FR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bG\u0010FR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u0010FR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bI\u0010FR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010FR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bK\u0010FR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bL\u0010FR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bM\u0010FR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bN\u0010FR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bO\u0010FR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bP\u0010FR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010FR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bR\u0010FR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bS\u0010FR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bT\u0010FR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bU\u0010FR\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bV\u0010FR\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bW\u0010FR\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bX\u0010FR\u0011\u0010\u0016\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bY\u0010FR\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010FR\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b[\u0010FR\u0011\u0010\u0019\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010FR\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b]\u0010FR\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b^\u0010FR\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b_\u0010FR\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b`\u0010FR\u0011\u0010\u001e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\ba\u0010FR\u0011\u0010\u001f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bb\u0010FR\u0011\u0010 \u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bc\u0010FR\u0011\u0010!\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bd\u0010FR\u0011\u0010\"\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\be\u0010FR\u0011\u0010#\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bf\u0010FR\u0011\u0010$\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bg\u0010FR\u0011\u0010%\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bh\u0010FR\u0011\u0010&\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bi\u0010FR\u0011\u0010'\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bj\u0010FR\u0011\u0010(\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bk\u0010FR\u0011\u0010)\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bl\u0010FR\u0011\u0010*\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bm\u0010FR\u0011\u0010+\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bn\u0010FR\u0011\u0010,\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bo\u0010FR\u0011\u0010-\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bp\u0010FR\u0011\u0010.\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bq\u0010FR\u0011\u0010/\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\br\u0010FR\u0011\u00100\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bs\u0010FR\u0011\u00101\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bt\u0010FR\u0011\u00102\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bu\u0010FR\u0011\u00103\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bv\u0010FR\u0011\u00104\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bw\u0010FR\u0011\u00105\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bx\u0010FR\u0011\u00106\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\by\u0010FR\u0011\u00107\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bz\u0010FR\u0011\u00108\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b{\u0010FR\u0011\u00109\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b|\u0010FR\u0011\u0010:\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b}\u0010FR\u0011\u0010;\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b~\u0010FR\u0011\u0010<\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010FR\u0012\u0010=\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0080\u0001\u0010FR\u0012\u0010>\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0081\u0001\u0010FR\u0012\u0010?\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0082\u0001\u0010FR\u0012\u0010@\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0083\u0001\u0010FR\u0012\u0010A\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0084\u0001\u0010FR\u0012\u0010B\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0085\u0001\u0010FR\u0012\u0010C\u001a\u00020\u0003¢\u0006\t\n\u0000\u001a\u0005\b\u0086\u0001\u0010F¨\u0006\u0090\u0001"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/LaneIconResources;", "", "laneOppositeSlightTurnOrSlightTurn", "", "laneOppositeSlightTurnOrSlightTurnUsingSlightTurn", "laneOppositeSlightTurnOrStraightOrSlightTurn", "laneOppositeSlightTurnOrStraightOrSlightTurnUsingSlightTurn", "laneOppositeSlightTurnOrStraightOrSlightTurnUsingStraight", "laneOppositeSlightTurnOrStraightOrTurn", "laneOppositeSlightTurnOrStraightOrTurnUsingStraight", "laneOppositeSlightTurnOrStraightOrTurnUsingTurn", "laneOppositeSlightTurnOrTurn", "laneOppositeSlightTurnOrTurnUsingTurn", "laneOppositeTurnOrSlightTurn", "laneOppositeTurnOrSlightTurnUsingSlightTurn", "laneOppositeTurnOrStraightOrSlightTurn", "laneOppositeTurnOrStraightOrSlightTurnUsingSlightTurn", "laneOppositeTurnOrStraightOrSlightTurnUsingStraight", "laneOppositeTurnOrStraightOrTurn", "laneOppositeTurnOrStraightOrTurnUsingStraight", "laneOppositeTurnOrStraightOrTurnUsingTurn", "laneOppositeTurnOrTurn", "laneOppositeTurnOrTurnUsingTurn", "laneSharpTurn", "laneSharpTurnUsingSharpTurn", "laneSlightTurn", "laneSlightTurnOrSharpTurn", "laneSlightTurnOrSharpTurnUsingSharpTurn", "laneSlightTurnOrSharpTurnUsingSlightTurn", "laneSlightTurnOrTurn", "laneSlightTurnOrTurnUsingSlightTurn", "laneSlightTurnOrTurnUsingTurn", "laneSlightTurnOrUturn", "laneSlightTurnOrUturnUsingSlightTurn", "laneSlightTurnOrUturnUsingUturn", "laneSlightTurnUsingSlightTurn", "laneStraight", "laneStraightOrSharpTurn", "laneStraightOrSharpTurnUsingSharpTurn", "laneStraightOrSharpTurnUsingStraight", "laneStraightOrSlightTurn", "laneStraightOrSlightTurnOrTurn", "laneStraightOrSlightTurnOrTurnUsingSlightTurn", "laneStraightOrSlightTurnOrTurnUsingStraight", "laneStraightOrSlightTurnOrTurnUsingTurn", "laneStraightOrSlightTurnUsingSlightTurn", "laneStraightOrSlightTurnUsingStraight", "laneStraightOrTurn", "laneStraightOrTurnOrUturn", "laneStraightOrTurnOrUturnUsingStraight", "laneStraightOrTurnOrUturnUsingTurn", "laneStraightOrTurnOrUturnUsingUturn", "laneStraightOrTurnUsingStraight", "laneStraightOrTurnUsingTurn", "laneStraightOrUturn", "laneStraightOrUturnUsingStraight", "laneStraightOrUturnUsingUturn", "laneStraightUsingStraight", "laneTurn", "laneTurnOrSharpTurn", "laneTurnOrSharpTurnUsingSharpTurn", "laneTurnOrSharpTurnUsingTurn", "laneTurnOrUturn", "laneTurnOrUturnUsingTurn", "laneTurnOrUturnUsingUturn", "laneTurnUsingTurn", "laneUturn", "laneUturnUsingUturn", "(IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII)V", "getLaneOppositeSlightTurnOrSlightTurn", "()I", "getLaneOppositeSlightTurnOrSlightTurnUsingSlightTurn", "getLaneOppositeSlightTurnOrStraightOrSlightTurn", "getLaneOppositeSlightTurnOrStraightOrSlightTurnUsingSlightTurn", "getLaneOppositeSlightTurnOrStraightOrSlightTurnUsingStraight", "getLaneOppositeSlightTurnOrStraightOrTurn", "getLaneOppositeSlightTurnOrStraightOrTurnUsingStraight", "getLaneOppositeSlightTurnOrStraightOrTurnUsingTurn", "getLaneOppositeSlightTurnOrTurn", "getLaneOppositeSlightTurnOrTurnUsingTurn", "getLaneOppositeTurnOrSlightTurn", "getLaneOppositeTurnOrSlightTurnUsingSlightTurn", "getLaneOppositeTurnOrStraightOrSlightTurn", "getLaneOppositeTurnOrStraightOrSlightTurnUsingSlightTurn", "getLaneOppositeTurnOrStraightOrSlightTurnUsingStraight", "getLaneOppositeTurnOrStraightOrTurn", "getLaneOppositeTurnOrStraightOrTurnUsingStraight", "getLaneOppositeTurnOrStraightOrTurnUsingTurn", "getLaneOppositeTurnOrTurn", "getLaneOppositeTurnOrTurnUsingTurn", "getLaneSharpTurn", "getLaneSharpTurnUsingSharpTurn", "getLaneSlightTurn", "getLaneSlightTurnOrSharpTurn", "getLaneSlightTurnOrSharpTurnUsingSharpTurn", "getLaneSlightTurnOrSharpTurnUsingSlightTurn", "getLaneSlightTurnOrTurn", "getLaneSlightTurnOrTurnUsingSlightTurn", "getLaneSlightTurnOrTurnUsingTurn", "getLaneSlightTurnOrUturn", "getLaneSlightTurnOrUturnUsingSlightTurn", "getLaneSlightTurnOrUturnUsingUturn", "getLaneSlightTurnUsingSlightTurn", "getLaneStraight", "getLaneStraightOrSharpTurn", "getLaneStraightOrSharpTurnUsingSharpTurn", "getLaneStraightOrSharpTurnUsingStraight", "getLaneStraightOrSlightTurn", "getLaneStraightOrSlightTurnOrTurn", "getLaneStraightOrSlightTurnOrTurnUsingSlightTurn", "getLaneStraightOrSlightTurnOrTurnUsingStraight", "getLaneStraightOrSlightTurnOrTurnUsingTurn", "getLaneStraightOrSlightTurnUsingSlightTurn", "getLaneStraightOrSlightTurnUsingStraight", "getLaneStraightOrTurn", "getLaneStraightOrTurnOrUturn", "getLaneStraightOrTurnOrUturnUsingStraight", "getLaneStraightOrTurnOrUturnUsingTurn", "getLaneStraightOrTurnOrUturnUsingUturn", "getLaneStraightOrTurnUsingStraight", "getLaneStraightOrTurnUsingTurn", "getLaneStraightOrUturn", "getLaneStraightOrUturnUsingStraight", "getLaneStraightOrUturnUsingUturn", "getLaneStraightUsingStraight", "getLaneTurn", "getLaneTurnOrSharpTurn", "getLaneTurnOrSharpTurnUsingSharpTurn", "getLaneTurnOrSharpTurnUsingTurn", "getLaneTurnOrUturn", "getLaneTurnOrUturnUsingTurn", "getLaneTurnOrUturnUsingUturn", "getLaneTurnUsingTurn", "getLaneUturn", "getLaneUturnUsingUturn", "equals", "", "other", "hashCode", "toBuilder", "Lcom/mapbox/navigation/ui/maneuver/model/LaneIconResources$Builder;", "toString", "", "Builder", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class LaneIconResources {
    private final int laneOppositeSlightTurnOrSlightTurn;
    private final int laneOppositeSlightTurnOrSlightTurnUsingSlightTurn;
    private final int laneOppositeSlightTurnOrStraightOrSlightTurn;
    private final int laneOppositeSlightTurnOrStraightOrSlightTurnUsingSlightTurn;
    private final int laneOppositeSlightTurnOrStraightOrSlightTurnUsingStraight;
    private final int laneOppositeSlightTurnOrStraightOrTurn;
    private final int laneOppositeSlightTurnOrStraightOrTurnUsingStraight;
    private final int laneOppositeSlightTurnOrStraightOrTurnUsingTurn;
    private final int laneOppositeSlightTurnOrTurn;
    private final int laneOppositeSlightTurnOrTurnUsingTurn;
    private final int laneOppositeTurnOrSlightTurn;
    private final int laneOppositeTurnOrSlightTurnUsingSlightTurn;
    private final int laneOppositeTurnOrStraightOrSlightTurn;
    private final int laneOppositeTurnOrStraightOrSlightTurnUsingSlightTurn;
    private final int laneOppositeTurnOrStraightOrSlightTurnUsingStraight;
    private final int laneOppositeTurnOrStraightOrTurn;
    private final int laneOppositeTurnOrStraightOrTurnUsingStraight;
    private final int laneOppositeTurnOrStraightOrTurnUsingTurn;
    private final int laneOppositeTurnOrTurn;
    private final int laneOppositeTurnOrTurnUsingTurn;
    private final int laneSharpTurn;
    private final int laneSharpTurnUsingSharpTurn;
    private final int laneSlightTurn;
    private final int laneSlightTurnOrSharpTurn;
    private final int laneSlightTurnOrSharpTurnUsingSharpTurn;
    private final int laneSlightTurnOrSharpTurnUsingSlightTurn;
    private final int laneSlightTurnOrTurn;
    private final int laneSlightTurnOrTurnUsingSlightTurn;
    private final int laneSlightTurnOrTurnUsingTurn;
    private final int laneSlightTurnOrUturn;
    private final int laneSlightTurnOrUturnUsingSlightTurn;
    private final int laneSlightTurnOrUturnUsingUturn;
    private final int laneSlightTurnUsingSlightTurn;
    private final int laneStraight;
    private final int laneStraightOrSharpTurn;
    private final int laneStraightOrSharpTurnUsingSharpTurn;
    private final int laneStraightOrSharpTurnUsingStraight;
    private final int laneStraightOrSlightTurn;
    private final int laneStraightOrSlightTurnOrTurn;
    private final int laneStraightOrSlightTurnOrTurnUsingSlightTurn;
    private final int laneStraightOrSlightTurnOrTurnUsingStraight;
    private final int laneStraightOrSlightTurnOrTurnUsingTurn;
    private final int laneStraightOrSlightTurnUsingSlightTurn;
    private final int laneStraightOrSlightTurnUsingStraight;
    private final int laneStraightOrTurn;
    private final int laneStraightOrTurnOrUturn;
    private final int laneStraightOrTurnOrUturnUsingStraight;
    private final int laneStraightOrTurnOrUturnUsingTurn;
    private final int laneStraightOrTurnOrUturnUsingUturn;
    private final int laneStraightOrTurnUsingStraight;
    private final int laneStraightOrTurnUsingTurn;
    private final int laneStraightOrUturn;
    private final int laneStraightOrUturnUsingStraight;
    private final int laneStraightOrUturnUsingUturn;
    private final int laneStraightUsingStraight;
    private final int laneTurn;
    private final int laneTurnOrSharpTurn;
    private final int laneTurnOrSharpTurnUsingSharpTurn;
    private final int laneTurnOrSharpTurnUsingTurn;
    private final int laneTurnOrUturn;
    private final int laneTurnOrUturnUsingTurn;
    private final int laneTurnOrUturnUsingUturn;
    private final int laneTurnUsingTurn;
    private final int laneUturn;
    private final int laneUturnUsingUturn;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\bA\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010E\u001a\u00020FJ\u0010\u0010\u0003\u001a\u00020\u00002\b\b\u0001\u0010\u0003\u001a\u00020\u0004J\u0010\u0010\u0005\u001a\u00020\u00002\b\b\u0001\u0010\u0005\u001a\u00020\u0004J\u0010\u0010\u0006\u001a\u00020\u00002\b\b\u0001\u0010\u0006\u001a\u00020\u0004J\u0010\u0010\u0007\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\u0004J\u0010\u0010\b\u001a\u00020\u00002\b\b\u0001\u0010\b\u001a\u00020\u0004J\u0010\u0010\t\u001a\u00020\u00002\b\b\u0001\u0010\t\u001a\u00020\u0004J\u0010\u0010\n\u001a\u00020\u00002\b\b\u0001\u0010\n\u001a\u00020\u0004J\u0010\u0010\u000b\u001a\u00020\u00002\b\b\u0001\u0010\u000b\u001a\u00020\u0004J\u0010\u0010\f\u001a\u00020\u00002\b\b\u0001\u0010\f\u001a\u00020\u0004J\u0010\u0010\r\u001a\u00020\u00002\b\b\u0001\u0010\r\u001a\u00020\u0004J\u0010\u0010\u000e\u001a\u00020\u00002\b\b\u0001\u0010\u000e\u001a\u00020\u0004J\u0010\u0010\u000f\u001a\u00020\u00002\b\b\u0001\u0010\u000f\u001a\u00020\u0004J\u0010\u0010\u0010\u001a\u00020\u00002\b\b\u0001\u0010\u0010\u001a\u00020\u0004J\u0010\u0010\u0011\u001a\u00020\u00002\b\b\u0001\u0010\u0011\u001a\u00020\u0004J\u0010\u0010\u0012\u001a\u00020\u00002\b\b\u0001\u0010\u0012\u001a\u00020\u0004J\u0010\u0010\u0013\u001a\u00020\u00002\b\b\u0001\u0010\u0013\u001a\u00020\u0004J\u0010\u0010\u0014\u001a\u00020\u00002\b\b\u0001\u0010\u0014\u001a\u00020\u0004J\u0010\u0010\u0015\u001a\u00020\u00002\b\b\u0001\u0010\u0015\u001a\u00020\u0004J\u0010\u0010\u0016\u001a\u00020\u00002\b\b\u0001\u0010\u0016\u001a\u00020\u0004J\u0010\u0010\u0017\u001a\u00020\u00002\b\b\u0001\u0010\u0017\u001a\u00020\u0004J\u0010\u0010\u0018\u001a\u00020\u00002\b\b\u0001\u0010\u0018\u001a\u00020\u0004J\u0010\u0010\u0019\u001a\u00020\u00002\b\b\u0001\u0010\u0019\u001a\u00020\u0004J\u0010\u0010\u001a\u001a\u00020\u00002\b\b\u0001\u0010\u001a\u001a\u00020\u0004J\u0010\u0010\u001b\u001a\u00020\u00002\b\b\u0001\u0010\u001b\u001a\u00020\u0004J\u0010\u0010\u001c\u001a\u00020\u00002\b\b\u0001\u0010\u001c\u001a\u00020\u0004J\u0010\u0010\u001d\u001a\u00020\u00002\b\b\u0001\u0010\u001d\u001a\u00020\u0004J\u0010\u0010\u001e\u001a\u00020\u00002\b\b\u0001\u0010\u001e\u001a\u00020\u0004J\u0010\u0010\u001f\u001a\u00020\u00002\b\b\u0001\u0010\u001f\u001a\u00020\u0004J\u0010\u0010 \u001a\u00020\u00002\b\b\u0001\u0010 \u001a\u00020\u0004J\u0010\u0010!\u001a\u00020\u00002\b\b\u0001\u0010!\u001a\u00020\u0004J\u0010\u0010\"\u001a\u00020\u00002\b\b\u0001\u0010\"\u001a\u00020\u0004J\u0010\u0010#\u001a\u00020\u00002\b\b\u0001\u0010#\u001a\u00020\u0004J\u0010\u0010$\u001a\u00020\u00002\b\b\u0001\u0010$\u001a\u00020\u0004J\u0010\u0010%\u001a\u00020\u00002\b\b\u0001\u0010%\u001a\u00020\u0004J\u0010\u0010&\u001a\u00020\u00002\b\b\u0001\u0010&\u001a\u00020\u0004J\u0010\u0010'\u001a\u00020\u00002\b\b\u0001\u0010'\u001a\u00020\u0004J\u0010\u0010(\u001a\u00020\u00002\b\b\u0001\u0010(\u001a\u00020\u0004J\u0010\u0010)\u001a\u00020\u00002\b\b\u0001\u0010)\u001a\u00020\u0004J\u0010\u0010*\u001a\u00020\u00002\b\b\u0001\u0010*\u001a\u00020\u0004J\u0010\u0010+\u001a\u00020\u00002\b\b\u0001\u0010+\u001a\u00020\u0004J\u0010\u0010,\u001a\u00020\u00002\b\b\u0001\u0010,\u001a\u00020\u0004J\u0010\u0010-\u001a\u00020\u00002\b\b\u0001\u0010-\u001a\u00020\u0004J\u0010\u0010.\u001a\u00020\u00002\b\b\u0001\u0010.\u001a\u00020\u0004J\u0010\u0010/\u001a\u00020\u00002\b\b\u0001\u0010/\u001a\u00020\u0004J\u0010\u00100\u001a\u00020\u00002\b\b\u0001\u00100\u001a\u00020\u0004J\u0010\u00101\u001a\u00020\u00002\b\b\u0001\u00101\u001a\u00020\u0004J\u0010\u00102\u001a\u00020\u00002\b\b\u0001\u00102\u001a\u00020\u0004J\u0010\u00103\u001a\u00020\u00002\b\b\u0001\u00103\u001a\u00020\u0004J\u0010\u00104\u001a\u00020\u00002\b\b\u0001\u00104\u001a\u00020\u0004J\u0010\u00105\u001a\u00020\u00002\b\b\u0001\u00105\u001a\u00020\u0004J\u0010\u00106\u001a\u00020\u00002\b\b\u0001\u00106\u001a\u00020\u0004J\u0010\u00107\u001a\u00020\u00002\b\b\u0001\u00107\u001a\u00020\u0004J\u0010\u00108\u001a\u00020\u00002\b\b\u0001\u00108\u001a\u00020\u0004J\u0010\u00109\u001a\u00020\u00002\b\b\u0001\u00109\u001a\u00020\u0004J\u0010\u0010:\u001a\u00020\u00002\b\b\u0001\u0010:\u001a\u00020\u0004J\u0010\u0010;\u001a\u00020\u00002\b\b\u0001\u0010;\u001a\u00020\u0004J\u0010\u0010<\u001a\u00020\u00002\b\b\u0001\u0010<\u001a\u00020\u0004J\u0010\u0010=\u001a\u00020\u00002\b\b\u0001\u0010=\u001a\u00020\u0004J\u0010\u0010>\u001a\u00020\u00002\b\b\u0001\u0010>\u001a\u00020\u0004J\u0010\u0010?\u001a\u00020\u00002\b\b\u0001\u0010?\u001a\u00020\u0004J\u0010\u0010@\u001a\u00020\u00002\b\b\u0001\u0010@\u001a\u00020\u0004J\u0010\u0010A\u001a\u00020\u00002\b\b\u0001\u0010A\u001a\u00020\u0004J\u0010\u0010B\u001a\u00020\u00002\b\b\u0001\u0010B\u001a\u00020\u0004J\u0010\u0010C\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\u0004J\u0010\u0010D\u001a\u00020\u00002\b\b\u0001\u0010D\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/mapbox/navigation/ui/maneuver/model/LaneIconResources$Builder;", "", "()V", "laneOppositeSlightTurnOrSlightTurn", "", "laneOppositeSlightTurnOrSlightTurnUsingSlightTurn", "laneOppositeSlightTurnOrStraightOrSlightTurn", "laneOppositeSlightTurnOrStraightOrSlightTurnUsingSlightTurn", "laneOppositeSlightTurnOrStraightOrSlightTurnUsingStraight", "laneOppositeSlightTurnOrStraightOrTurn", "laneOppositeSlightTurnOrStraightOrTurnUsingStraight", "laneOppositeSlightTurnOrStraightOrTurnUsingTurn", "laneOppositeSlightTurnOrTurn", "laneOppositeSlightTurnOrTurnUsingTurn", "laneOppositeTurnOrSlightTurn", "laneOppositeTurnOrSlightTurnUsingSlightTurn", "laneOppositeTurnOrStraightOrSlightTurn", "laneOppositeTurnOrStraightOrSlightTurnUsingSlightTurn", "laneOppositeTurnOrStraightOrSlightTurnUsingStraight", "laneOppositeTurnOrStraightOrTurn", "laneOppositeTurnOrStraightOrTurnUsingStraight", "laneOppositeTurnOrStraightOrTurnUsingTurn", "laneOppositeTurnOrTurn", "laneOppositeTurnOrTurnUsingTurn", "laneSharpTurn", "laneSharpTurnUsingSharpTurn", "laneSlightTurn", "laneSlightTurnOrSharpTurn", "laneSlightTurnOrSharpTurnUsingSharpTurn", "laneSlightTurnOrSharpTurnUsingSlightTurn", "laneSlightTurnOrTurn", "laneSlightTurnOrTurnUsingSlightTurn", "laneSlightTurnOrTurnUsingTurn", "laneSlightTurnOrUturn", "laneSlightTurnOrUturnUsingSlightTurn", "laneSlightTurnOrUturnUsingUturn", "laneSlightTurnUsingSlightTurn", "laneStraight", "laneStraightOrSharpTurn", "laneStraightOrSharpTurnUsingSharpTurn", "laneStraightOrSharpTurnUsingStraight", "laneStraightOrSlightTurn", "laneStraightOrSlightTurnOrTurn", "laneStraightOrSlightTurnOrTurnUsingSlightTurn", "laneStraightOrSlightTurnOrTurnUsingStraight", "laneStraightOrSlightTurnOrTurnUsingTurn", "laneStraightOrSlightTurnUsingSlightTurn", "laneStraightOrSlightTurnUsingStraight", "laneStraightOrTurn", "laneStraightOrTurnOrUturn", "laneStraightOrTurnOrUturnUsingStraight", "laneStraightOrTurnOrUturnUsingTurn", "laneStraightOrTurnOrUturnUsingUturn", "laneStraightOrTurnUsingStraight", "laneStraightOrTurnUsingTurn", "laneStraightOrUturn", "laneStraightOrUturnUsingStraight", "laneStraightOrUturnUsingUturn", "laneStraightUsingStraight", "laneTurn", "laneTurnOrSharpTurn", "laneTurnOrSharpTurnUsingSharpTurn", "laneTurnOrSharpTurnUsingTurn", "laneTurnOrUturn", "laneTurnOrUturnUsingTurn", "laneTurnOrUturnUsingUturn", "laneTurnUsingTurn", "laneUturn", "laneUturnUsingUturn", "build", "Lcom/mapbox/navigation/ui/maneuver/model/LaneIconResources;", "libnavui-maneuver_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {
        private int laneOppositeSlightTurnOrSlightTurn = R.drawable.mapbox_lane_opposite_slight_turn_or_slight_turn;
        private int laneOppositeSlightTurnOrSlightTurnUsingSlightTurn = R.drawable.mapbox_lane_opposite_slight_turn_or_slight_turn_using_slight_turn;
        private int laneOppositeSlightTurnOrStraightOrSlightTurn = R.drawable.mapbox_lane_opposite_slight_turn_or_straight_or_slight_turn;
        private int laneOppositeSlightTurnOrStraightOrSlightTurnUsingSlightTurn = R.drawable.mapbox_lane_opposite_slight_turn_or_straight_or_slight_turn_using_slight_turn;
        private int laneOppositeSlightTurnOrStraightOrSlightTurnUsingStraight = R.drawable.mapbox_lane_opposite_slight_turn_or_straight_or_slight_turn_using_straight;
        private int laneOppositeSlightTurnOrStraightOrTurn = R.drawable.mapbox_lane_opposite_slight_turn_or_straight_or_turn;
        private int laneOppositeSlightTurnOrStraightOrTurnUsingStraight = R.drawable.mapbox_lane_opposite_slight_turn_or_straight_or_turn_using_straight;
        private int laneOppositeSlightTurnOrStraightOrTurnUsingTurn = R.drawable.mapbox_lane_opposite_slight_turn_or_straight_or_turn_using_turn;
        private int laneOppositeSlightTurnOrTurn = R.drawable.mapbox_lane_opposite_slight_turn_or_turn;
        private int laneOppositeSlightTurnOrTurnUsingTurn = R.drawable.mapbox_lane_opposite_slight_turn_or_turn_using_turn;
        private int laneOppositeTurnOrSlightTurn = R.drawable.mapbox_lane_opposite_turn_or_slight_turn;
        private int laneOppositeTurnOrSlightTurnUsingSlightTurn = R.drawable.mapbox_lane_opposite_turn_or_slight_turn_using_slight_turn;
        private int laneOppositeTurnOrStraightOrSlightTurn = R.drawable.mapbox_lane_opposite_turn_or_straight_or_slight_turn;
        private int laneOppositeTurnOrStraightOrSlightTurnUsingSlightTurn = R.drawable.mapbox_lane_opposite_turn_or_straight_or_slight_turn_using_slight_turn;
        private int laneOppositeTurnOrStraightOrSlightTurnUsingStraight = R.drawable.mapbox_lane_opposite_turn_or_straight_or_slight_turn_using_straight;
        private int laneOppositeTurnOrStraightOrTurn = R.drawable.mapbox_lane_opposite_turn_or_straight_or_turn;
        private int laneOppositeTurnOrStraightOrTurnUsingStraight = R.drawable.mapbox_lane_opposite_turn_or_straight_or_turn_using_straight;
        private int laneOppositeTurnOrStraightOrTurnUsingTurn = R.drawable.mapbox_lane_opposite_turn_or_straight_or_turn_using_turn;
        private int laneOppositeTurnOrTurn = R.drawable.mapbox_lane_opposite_turn_or_turn;
        private int laneOppositeTurnOrTurnUsingTurn = R.drawable.mapbox_lane_opposite_turn_or_turn_using_turn;
        private int laneSharpTurn = R.drawable.mapbox_lane_sharp_turn;
        private int laneSharpTurnUsingSharpTurn = R.drawable.mapbox_lane_sharp_turn_using_sharp_turn;
        private int laneSlightTurn = R.drawable.mapbox_lane_slight_turn;
        private int laneSlightTurnOrSharpTurn = R.drawable.mapbox_lane_slight_turn_or_sharp_turn;
        private int laneSlightTurnOrSharpTurnUsingSharpTurn = R.drawable.mapbox_lane_slight_turn_or_sharp_turn_using_sharp_turn;
        private int laneSlightTurnOrSharpTurnUsingSlightTurn = R.drawable.mapbox_lane_slight_turn_or_sharp_turn_using_slight_turn;
        private int laneSlightTurnOrTurn = R.drawable.mapbox_lane_slight_turn_or_turn;
        private int laneSlightTurnOrTurnUsingSlightTurn = R.drawable.mapbox_lane_slight_turn_or_turn_using_slight_turn;
        private int laneSlightTurnOrTurnUsingTurn = R.drawable.mapbox_lane_slight_turn_or_turn_using_turn;
        private int laneSlightTurnOrUturn = R.drawable.mapbox_lane_slight_turn_or_uturn;
        private int laneSlightTurnOrUturnUsingSlightTurn = R.drawable.mapbox_lane_slight_turn_or_uturn_using_slight_turn;
        private int laneSlightTurnOrUturnUsingUturn = R.drawable.mapbox_lane_slight_turn_or_uturn_using_uturn;
        private int laneSlightTurnUsingSlightTurn = R.drawable.mapbox_lane_slight_turn_using_slight_turn;
        private int laneStraight = R.drawable.mapbox_lane_straight;
        private int laneStraightOrSharpTurn = R.drawable.mapbox_lane_straight_or_sharp_turn;
        private int laneStraightOrSharpTurnUsingSharpTurn = R.drawable.mapbox_lane_straight_or_sharp_turn_using_sharp_turn;
        private int laneStraightOrSharpTurnUsingStraight = R.drawable.mapbox_lane_straight_or_sharp_turn_using_straight;
        private int laneStraightOrSlightTurn = R.drawable.mapbox_lane_straight_or_slight_turn;
        private int laneStraightOrSlightTurnOrTurn = R.drawable.mapbox_lane_straight_or_slight_turn_or_turn;
        private int laneStraightOrSlightTurnOrTurnUsingSlightTurn = R.drawable.mapbox_lane_straight_or_slight_turn_or_turn_using_slight_turn;
        private int laneStraightOrSlightTurnOrTurnUsingStraight = R.drawable.mapbox_lane_straight_or_slight_turn_or_turn_using_straight;
        private int laneStraightOrSlightTurnOrTurnUsingTurn = R.drawable.mapbox_lane_straight_or_slight_turn_or_turn_using_turn;
        private int laneStraightOrSlightTurnUsingSlightTurn = R.drawable.mapbox_lane_straight_or_slight_turn_using_slight_turn;
        private int laneStraightOrSlightTurnUsingStraight = R.drawable.mapbox_lane_straight_or_slight_turn_using_straight;
        private int laneStraightOrTurn = R.drawable.mapbox_lane_straight_or_turn;
        private int laneStraightOrTurnOrUturn = R.drawable.mapbox_lane_straight_or_turn_or_uturn;
        private int laneStraightOrTurnOrUturnUsingStraight = R.drawable.mapbox_lane_straight_or_turn_or_uturn_using_straight;
        private int laneStraightOrTurnOrUturnUsingTurn = R.drawable.mapbox_lane_straight_or_turn_or_uturn_using_turn;
        private int laneStraightOrTurnOrUturnUsingUturn = R.drawable.mapbox_lane_straight_or_turn_or_uturn_using_uturn;
        private int laneStraightOrTurnUsingStraight = R.drawable.mapbox_lane_straight_or_turn_using_straight;
        private int laneStraightOrTurnUsingTurn = R.drawable.mapbox_lane_straight_or_turn_using_turn;
        private int laneStraightOrUturn = R.drawable.mapbox_lane_straight_or_uturn;
        private int laneStraightOrUturnUsingStraight = R.drawable.mapbox_lane_straight_or_uturn_using_straight;
        private int laneStraightOrUturnUsingUturn = R.drawable.mapbox_lane_straight_or_uturn_using_uturn;
        private int laneStraightUsingStraight = R.drawable.mapbox_lane_straight_using_straight;
        private int laneTurn = R.drawable.mapbox_lane_turn;
        private int laneTurnOrSharpTurn = R.drawable.mapbox_lane_turn_or_sharp_turn;
        private int laneTurnOrSharpTurnUsingSharpTurn = R.drawable.mapbox_lane_turn_or_sharp_turn_using_sharp_turn;
        private int laneTurnOrSharpTurnUsingTurn = R.drawable.mapbox_lane_turn_or_sharp_turn_using_turn;
        private int laneTurnOrUturn = R.drawable.mapbox_lane_turn_or_uturn;
        private int laneTurnOrUturnUsingTurn = R.drawable.mapbox_lane_turn_or_uturn_using_turn;
        private int laneTurnOrUturnUsingUturn = R.drawable.mapbox_lane_turn_or_uturn_using_uturn;
        private int laneTurnUsingTurn = R.drawable.mapbox_lane_turn_using_turn;
        private int laneUturn = R.drawable.mapbox_lane_uturn;
        private int laneUturnUsingUturn = R.drawable.mapbox_lane_uturn_using_uturn;

        @NotNull
        public final LaneIconResources build() {
            return new LaneIconResources(this.laneOppositeSlightTurnOrSlightTurn, this.laneOppositeSlightTurnOrSlightTurnUsingSlightTurn, this.laneOppositeSlightTurnOrStraightOrSlightTurn, this.laneOppositeSlightTurnOrStraightOrSlightTurnUsingSlightTurn, this.laneOppositeSlightTurnOrStraightOrSlightTurnUsingStraight, this.laneOppositeSlightTurnOrStraightOrTurn, this.laneOppositeSlightTurnOrStraightOrTurnUsingStraight, this.laneOppositeSlightTurnOrStraightOrTurnUsingTurn, this.laneOppositeSlightTurnOrTurn, this.laneOppositeSlightTurnOrTurnUsingTurn, this.laneOppositeTurnOrSlightTurn, this.laneOppositeTurnOrSlightTurnUsingSlightTurn, this.laneOppositeTurnOrStraightOrSlightTurn, this.laneOppositeTurnOrStraightOrSlightTurnUsingSlightTurn, this.laneOppositeTurnOrStraightOrSlightTurnUsingStraight, this.laneOppositeTurnOrStraightOrTurn, this.laneOppositeTurnOrStraightOrTurnUsingStraight, this.laneOppositeTurnOrStraightOrTurnUsingTurn, this.laneOppositeTurnOrTurn, this.laneOppositeTurnOrTurnUsingTurn, this.laneSharpTurn, this.laneSharpTurnUsingSharpTurn, this.laneSlightTurn, this.laneSlightTurnOrSharpTurn, this.laneSlightTurnOrSharpTurnUsingSharpTurn, this.laneSlightTurnOrSharpTurnUsingSlightTurn, this.laneSlightTurnOrTurn, this.laneSlightTurnOrTurnUsingSlightTurn, this.laneSlightTurnOrTurnUsingTurn, this.laneSlightTurnOrUturn, this.laneSlightTurnOrUturnUsingSlightTurn, this.laneSlightTurnOrUturnUsingUturn, this.laneSlightTurnUsingSlightTurn, this.laneStraight, this.laneStraightOrSharpTurn, this.laneStraightOrSharpTurnUsingSharpTurn, this.laneStraightOrSharpTurnUsingStraight, this.laneStraightOrSlightTurn, this.laneStraightOrSlightTurnOrTurn, this.laneStraightOrSlightTurnOrTurnUsingSlightTurn, this.laneStraightOrSlightTurnOrTurnUsingStraight, this.laneStraightOrSlightTurnOrTurnUsingTurn, this.laneStraightOrSlightTurnUsingSlightTurn, this.laneStraightOrSlightTurnUsingStraight, this.laneStraightOrTurn, this.laneStraightOrTurnOrUturn, this.laneStraightOrTurnOrUturnUsingStraight, this.laneStraightOrTurnOrUturnUsingTurn, this.laneStraightOrTurnOrUturnUsingUturn, this.laneStraightOrTurnUsingStraight, this.laneStraightOrTurnUsingTurn, this.laneStraightOrUturn, this.laneStraightOrUturnUsingStraight, this.laneStraightOrUturnUsingUturn, this.laneStraightUsingStraight, this.laneTurn, this.laneTurnOrSharpTurn, this.laneTurnOrSharpTurnUsingSharpTurn, this.laneTurnOrSharpTurnUsingTurn, this.laneTurnOrUturn, this.laneTurnOrUturnUsingTurn, this.laneTurnOrUturnUsingUturn, this.laneTurnUsingTurn, this.laneUturn, this.laneUturnUsingUturn, null);
        }

        @NotNull
        public final Builder laneOppositeSlightTurnOrSlightTurn(@DrawableRes int laneOppositeSlightTurnOrSlightTurn) {
            this.laneOppositeSlightTurnOrSlightTurn = laneOppositeSlightTurnOrSlightTurn;
            return this;
        }

        @NotNull
        public final Builder laneOppositeSlightTurnOrSlightTurnUsingSlightTurn(@DrawableRes int laneOppositeSlightTurnOrSlightTurnUsingSlightTurn) {
            this.laneOppositeSlightTurnOrSlightTurnUsingSlightTurn = laneOppositeSlightTurnOrSlightTurnUsingSlightTurn;
            return this;
        }

        @NotNull
        public final Builder laneOppositeSlightTurnOrStraightOrSlightTurn(@DrawableRes int laneOppositeSlightTurnOrStraightOrSlightTurn) {
            this.laneOppositeSlightTurnOrStraightOrSlightTurn = laneOppositeSlightTurnOrStraightOrSlightTurn;
            return this;
        }

        @NotNull
        public final Builder laneOppositeSlightTurnOrStraightOrSlightTurnUsingSlightTurn(@DrawableRes int laneOppositeSlightTurnOrStraightOrSlightTurnUsingSlightTurn) {
            this.laneOppositeSlightTurnOrStraightOrSlightTurnUsingSlightTurn = laneOppositeSlightTurnOrStraightOrSlightTurnUsingSlightTurn;
            return this;
        }

        @NotNull
        public final Builder laneOppositeSlightTurnOrStraightOrSlightTurnUsingStraight(@DrawableRes int laneOppositeSlightTurnOrStraightOrSlightTurnUsingStraight) {
            this.laneOppositeSlightTurnOrStraightOrSlightTurnUsingStraight = laneOppositeSlightTurnOrStraightOrSlightTurnUsingStraight;
            return this;
        }

        @NotNull
        public final Builder laneOppositeSlightTurnOrStraightOrTurn(@DrawableRes int laneOppositeSlightTurnOrStraightOrTurn) {
            this.laneOppositeSlightTurnOrStraightOrTurn = laneOppositeSlightTurnOrStraightOrTurn;
            return this;
        }

        @NotNull
        public final Builder laneOppositeSlightTurnOrStraightOrTurnUsingStraight(@DrawableRes int laneOppositeSlightTurnOrStraightOrTurnUsingStraight) {
            this.laneOppositeSlightTurnOrStraightOrTurnUsingStraight = laneOppositeSlightTurnOrStraightOrTurnUsingStraight;
            return this;
        }

        @NotNull
        public final Builder laneOppositeSlightTurnOrStraightOrTurnUsingTurn(@DrawableRes int laneOppositeSlightTurnOrStraightOrTurnUsingTurn) {
            this.laneOppositeSlightTurnOrStraightOrTurnUsingTurn = laneOppositeSlightTurnOrStraightOrTurnUsingTurn;
            return this;
        }

        @NotNull
        public final Builder laneOppositeSlightTurnOrTurn(@DrawableRes int laneOppositeSlightTurnOrTurn) {
            this.laneOppositeSlightTurnOrTurn = laneOppositeSlightTurnOrTurn;
            return this;
        }

        @NotNull
        public final Builder laneOppositeSlightTurnOrTurnUsingTurn(@DrawableRes int laneOppositeSlightTurnOrTurnUsingTurn) {
            this.laneOppositeSlightTurnOrTurnUsingTurn = laneOppositeSlightTurnOrTurnUsingTurn;
            return this;
        }

        @NotNull
        public final Builder laneOppositeTurnOrSlightTurn(@DrawableRes int laneOppositeTurnOrSlightTurn) {
            this.laneOppositeTurnOrSlightTurn = laneOppositeTurnOrSlightTurn;
            return this;
        }

        @NotNull
        public final Builder laneOppositeTurnOrSlightTurnUsingSlightTurn(@DrawableRes int laneOppositeTurnOrSlightTurnUsingSlightTurn) {
            this.laneOppositeTurnOrSlightTurnUsingSlightTurn = laneOppositeTurnOrSlightTurnUsingSlightTurn;
            return this;
        }

        @NotNull
        public final Builder laneOppositeTurnOrStraightOrSlightTurn(@DrawableRes int laneOppositeTurnOrStraightOrSlightTurn) {
            this.laneOppositeTurnOrStraightOrSlightTurn = laneOppositeTurnOrStraightOrSlightTurn;
            return this;
        }

        @NotNull
        public final Builder laneOppositeTurnOrStraightOrSlightTurnUsingSlightTurn(@DrawableRes int laneOppositeTurnOrStraightOrSlightTurnUsingSlightTurn) {
            this.laneOppositeTurnOrStraightOrSlightTurnUsingSlightTurn = laneOppositeTurnOrStraightOrSlightTurnUsingSlightTurn;
            return this;
        }

        @NotNull
        public final Builder laneOppositeTurnOrStraightOrSlightTurnUsingStraight(@DrawableRes int laneOppositeTurnOrStraightOrSlightTurnUsingStraight) {
            this.laneOppositeTurnOrStraightOrSlightTurnUsingStraight = laneOppositeTurnOrStraightOrSlightTurnUsingStraight;
            return this;
        }

        @NotNull
        public final Builder laneOppositeTurnOrStraightOrTurn(@DrawableRes int laneOppositeTurnOrStraightOrTurn) {
            this.laneOppositeTurnOrStraightOrTurn = laneOppositeTurnOrStraightOrTurn;
            return this;
        }

        @NotNull
        public final Builder laneOppositeTurnOrStraightOrTurnUsingStraight(@DrawableRes int laneOppositeTurnOrStraightOrTurnUsingStraight) {
            this.laneOppositeTurnOrStraightOrTurnUsingStraight = laneOppositeTurnOrStraightOrTurnUsingStraight;
            return this;
        }

        @NotNull
        public final Builder laneOppositeTurnOrStraightOrTurnUsingTurn(@DrawableRes int laneOppositeTurnOrStraightOrTurnUsingTurn) {
            this.laneOppositeTurnOrStraightOrTurnUsingTurn = laneOppositeTurnOrStraightOrTurnUsingTurn;
            return this;
        }

        @NotNull
        public final Builder laneOppositeTurnOrTurn(@DrawableRes int laneOppositeTurnOrTurn) {
            this.laneOppositeTurnOrTurn = laneOppositeTurnOrTurn;
            return this;
        }

        @NotNull
        public final Builder laneOppositeTurnOrTurnUsingTurn(@DrawableRes int laneOppositeTurnOrTurnUsingTurn) {
            this.laneOppositeTurnOrTurnUsingTurn = laneOppositeTurnOrTurnUsingTurn;
            return this;
        }

        @NotNull
        public final Builder laneSharpTurn(@DrawableRes int laneSharpTurn) {
            this.laneSharpTurn = laneSharpTurn;
            return this;
        }

        @NotNull
        public final Builder laneSharpTurnUsingSharpTurn(@DrawableRes int laneSharpTurnUsingSharpTurn) {
            this.laneSharpTurnUsingSharpTurn = laneSharpTurnUsingSharpTurn;
            return this;
        }

        @NotNull
        public final Builder laneSlightTurn(@DrawableRes int laneSlightTurn) {
            this.laneSlightTurn = laneSlightTurn;
            return this;
        }

        @NotNull
        public final Builder laneSlightTurnOrSharpTurn(@DrawableRes int laneSlightTurnOrSharpTurn) {
            this.laneSlightTurnOrSharpTurn = laneSlightTurnOrSharpTurn;
            return this;
        }

        @NotNull
        public final Builder laneSlightTurnOrSharpTurnUsingSharpTurn(@DrawableRes int laneSlightTurnOrSharpTurnUsingSharpTurn) {
            this.laneSlightTurnOrSharpTurnUsingSharpTurn = laneSlightTurnOrSharpTurnUsingSharpTurn;
            return this;
        }

        @NotNull
        public final Builder laneSlightTurnOrSharpTurnUsingSlightTurn(@DrawableRes int laneSlightTurnOrSharpTurnUsingSlightTurn) {
            this.laneSlightTurnOrSharpTurnUsingSlightTurn = laneSlightTurnOrSharpTurnUsingSlightTurn;
            return this;
        }

        @NotNull
        public final Builder laneSlightTurnOrTurn(@DrawableRes int laneSlightTurnOrTurn) {
            this.laneSlightTurnOrTurn = laneSlightTurnOrTurn;
            return this;
        }

        @NotNull
        public final Builder laneSlightTurnOrTurnUsingSlightTurn(@DrawableRes int laneSlightTurnOrTurnUsingSlightTurn) {
            this.laneSlightTurnOrTurnUsingSlightTurn = laneSlightTurnOrTurnUsingSlightTurn;
            return this;
        }

        @NotNull
        public final Builder laneSlightTurnOrTurnUsingTurn(@DrawableRes int laneSlightTurnOrTurnUsingTurn) {
            this.laneSlightTurnOrTurnUsingTurn = laneSlightTurnOrTurnUsingTurn;
            return this;
        }

        @NotNull
        public final Builder laneSlightTurnOrUturn(@DrawableRes int laneSlightTurnOrUturn) {
            this.laneSlightTurnOrUturn = laneSlightTurnOrUturn;
            return this;
        }

        @NotNull
        public final Builder laneSlightTurnOrUturnUsingSlightTurn(@DrawableRes int laneSlightTurnOrUturnUsingSlightTurn) {
            this.laneSlightTurnOrUturnUsingSlightTurn = laneSlightTurnOrUturnUsingSlightTurn;
            return this;
        }

        @NotNull
        public final Builder laneSlightTurnOrUturnUsingUturn(@DrawableRes int laneSlightTurnOrUturnUsingUturn) {
            this.laneSlightTurnOrUturnUsingUturn = laneSlightTurnOrUturnUsingUturn;
            return this;
        }

        @NotNull
        public final Builder laneSlightTurnUsingSlightTurn(@DrawableRes int laneSlightTurnUsingSlightTurn) {
            this.laneSlightTurnUsingSlightTurn = laneSlightTurnUsingSlightTurn;
            return this;
        }

        @NotNull
        public final Builder laneStraight(@DrawableRes int laneStraight) {
            this.laneStraight = laneStraight;
            return this;
        }

        @NotNull
        public final Builder laneStraightOrSharpTurn(@DrawableRes int laneStraightOrSharpTurn) {
            this.laneStraightOrSharpTurn = laneStraightOrSharpTurn;
            return this;
        }

        @NotNull
        public final Builder laneStraightOrSharpTurnUsingSharpTurn(@DrawableRes int laneStraightOrSharpTurnUsingSharpTurn) {
            this.laneStraightOrSharpTurnUsingSharpTurn = laneStraightOrSharpTurnUsingSharpTurn;
            return this;
        }

        @NotNull
        public final Builder laneStraightOrSharpTurnUsingStraight(@DrawableRes int laneStraightOrSharpTurnUsingStraight) {
            this.laneStraightOrSharpTurnUsingStraight = laneStraightOrSharpTurnUsingStraight;
            return this;
        }

        @NotNull
        public final Builder laneStraightOrSlightTurn(@DrawableRes int laneStraightOrSlightTurn) {
            this.laneStraightOrSlightTurn = laneStraightOrSlightTurn;
            return this;
        }

        @NotNull
        public final Builder laneStraightOrSlightTurnOrTurn(@DrawableRes int laneStraightOrSlightTurnOrTurn) {
            this.laneStraightOrSlightTurnOrTurn = laneStraightOrSlightTurnOrTurn;
            return this;
        }

        @NotNull
        public final Builder laneStraightOrSlightTurnOrTurnUsingSlightTurn(@DrawableRes int laneStraightOrSlightTurnOrTurnUsingSlightTurn) {
            this.laneStraightOrSlightTurnOrTurnUsingSlightTurn = laneStraightOrSlightTurnOrTurnUsingSlightTurn;
            return this;
        }

        @NotNull
        public final Builder laneStraightOrSlightTurnOrTurnUsingStraight(@DrawableRes int laneStraightOrSlightTurnOrTurnUsingStraight) {
            this.laneStraightOrSlightTurnOrTurnUsingStraight = laneStraightOrSlightTurnOrTurnUsingStraight;
            return this;
        }

        @NotNull
        public final Builder laneStraightOrSlightTurnOrTurnUsingTurn(@DrawableRes int laneStraightOrSlightTurnOrTurnUsingTurn) {
            this.laneStraightOrSlightTurnOrTurnUsingTurn = laneStraightOrSlightTurnOrTurnUsingTurn;
            return this;
        }

        @NotNull
        public final Builder laneStraightOrSlightTurnUsingSlightTurn(@DrawableRes int laneStraightOrSlightTurnUsingSlightTurn) {
            this.laneStraightOrSlightTurnUsingSlightTurn = laneStraightOrSlightTurnUsingSlightTurn;
            return this;
        }

        @NotNull
        public final Builder laneStraightOrSlightTurnUsingStraight(@DrawableRes int laneStraightOrSlightTurnUsingStraight) {
            this.laneStraightOrSlightTurnUsingStraight = laneStraightOrSlightTurnUsingStraight;
            return this;
        }

        @NotNull
        public final Builder laneStraightOrTurn(@DrawableRes int laneStraightOrTurn) {
            this.laneStraightOrTurn = laneStraightOrTurn;
            return this;
        }

        @NotNull
        public final Builder laneStraightOrTurnOrUturn(@DrawableRes int laneStraightOrTurnOrUturn) {
            this.laneStraightOrTurnOrUturn = laneStraightOrTurnOrUturn;
            return this;
        }

        @NotNull
        public final Builder laneStraightOrTurnOrUturnUsingStraight(@DrawableRes int laneStraightOrTurnOrUturnUsingStraight) {
            this.laneStraightOrTurnOrUturnUsingStraight = laneStraightOrTurnOrUturnUsingStraight;
            return this;
        }

        @NotNull
        public final Builder laneStraightOrTurnOrUturnUsingTurn(@DrawableRes int laneStraightOrTurnOrUturnUsingTurn) {
            this.laneStraightOrTurnOrUturnUsingTurn = laneStraightOrTurnOrUturnUsingTurn;
            return this;
        }

        @NotNull
        public final Builder laneStraightOrTurnOrUturnUsingUturn(@DrawableRes int laneStraightOrTurnOrUturnUsingUturn) {
            this.laneStraightOrTurnOrUturnUsingUturn = laneStraightOrTurnOrUturnUsingUturn;
            return this;
        }

        @NotNull
        public final Builder laneStraightOrTurnUsingStraight(@DrawableRes int laneStraightOrTurnUsingStraight) {
            this.laneStraightOrTurnUsingStraight = laneStraightOrTurnUsingStraight;
            return this;
        }

        @NotNull
        public final Builder laneStraightOrTurnUsingTurn(@DrawableRes int laneStraightOrTurnUsingTurn) {
            this.laneStraightOrTurnUsingTurn = laneStraightOrTurnUsingTurn;
            return this;
        }

        @NotNull
        public final Builder laneStraightOrUturn(@DrawableRes int laneStraightOrUturn) {
            this.laneStraightOrUturn = laneStraightOrUturn;
            return this;
        }

        @NotNull
        public final Builder laneStraightOrUturnUsingStraight(@DrawableRes int laneStraightOrUturnUsingStraight) {
            this.laneStraightOrUturnUsingStraight = laneStraightOrUturnUsingStraight;
            return this;
        }

        @NotNull
        public final Builder laneStraightOrUturnUsingUturn(@DrawableRes int laneStraightOrUturnUsingUturn) {
            this.laneStraightOrUturnUsingUturn = laneStraightOrUturnUsingUturn;
            return this;
        }

        @NotNull
        public final Builder laneStraightUsingStraight(@DrawableRes int laneStraightUsingStraight) {
            this.laneStraightUsingStraight = laneStraightUsingStraight;
            return this;
        }

        @NotNull
        public final Builder laneTurn(@DrawableRes int laneTurn) {
            this.laneTurn = laneTurn;
            return this;
        }

        @NotNull
        public final Builder laneTurnOrSharpTurn(@DrawableRes int laneTurnOrSharpTurn) {
            this.laneTurnOrSharpTurn = laneTurnOrSharpTurn;
            return this;
        }

        @NotNull
        public final Builder laneTurnOrSharpTurnUsingSharpTurn(@DrawableRes int laneTurnOrSharpTurnUsingSharpTurn) {
            this.laneTurnOrSharpTurnUsingSharpTurn = laneTurnOrSharpTurnUsingSharpTurn;
            return this;
        }

        @NotNull
        public final Builder laneTurnOrSharpTurnUsingTurn(@DrawableRes int laneTurnOrSharpTurnUsingTurn) {
            this.laneTurnOrSharpTurnUsingTurn = laneTurnOrSharpTurnUsingTurn;
            return this;
        }

        @NotNull
        public final Builder laneTurnOrUturn(@DrawableRes int laneTurnOrUturn) {
            this.laneTurnOrUturn = laneTurnOrUturn;
            return this;
        }

        @NotNull
        public final Builder laneTurnOrUturnUsingTurn(@DrawableRes int laneTurnOrUturnUsingTurn) {
            this.laneTurnOrUturnUsingTurn = laneTurnOrUturnUsingTurn;
            return this;
        }

        @NotNull
        public final Builder laneTurnOrUturnUsingUturn(@DrawableRes int laneTurnOrUturnUsingUturn) {
            this.laneTurnOrUturnUsingUturn = laneTurnOrUturnUsingUturn;
            return this;
        }

        @NotNull
        public final Builder laneTurnUsingTurn(@DrawableRes int laneTurnUsingTurn) {
            this.laneTurnUsingTurn = laneTurnUsingTurn;
            return this;
        }

        @NotNull
        public final Builder laneUturn(@DrawableRes int laneUturn) {
            this.laneUturn = laneUturn;
            return this;
        }

        @NotNull
        public final Builder laneUturnUsingUturn(@DrawableRes int laneUturnUsingUturn) {
            this.laneUturnUsingUturn = laneUturnUsingUturn;
            return this;
        }
    }

    public /* synthetic */ LaneIconResources(int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27, int i28, int i29, int i30, int i31, int i32, int i33, int i34, int i35, int i36, int i37, int i38, int i39, int i40, int i41, int i42, int i43, int i44, int i45, int i46, int i47, int i48, int i49, int i50, int i51, int i52, int i53, int i54, int i55, int i56, int i57, int i58, int i59, int i60, int i61, int i62, int i63, int i64, int i65, int i66, int i67, int i68, int i69, int i70, int i71, DefaultConstructorMarker defaultConstructorMarker) {
        this(i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29, i30, i31, i32, i33, i34, i35, i36, i37, i38, i39, i40, i41, i42, i43, i44, i45, i46, i47, i48, i49, i50, i51, i52, i53, i54, i55, i56, i57, i58, i59, i60, i61, i62, i63, i64, i65, i66, i67, i68, i69, i70, i71);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(LaneIconResources.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.ui.maneuver.model.LaneIconResources");
        }
        LaneIconResources laneIconResources = (LaneIconResources) other;
        return this.laneOppositeSlightTurnOrSlightTurn == laneIconResources.laneOppositeSlightTurnOrSlightTurn && this.laneOppositeSlightTurnOrSlightTurnUsingSlightTurn == laneIconResources.laneOppositeSlightTurnOrSlightTurnUsingSlightTurn && this.laneOppositeSlightTurnOrStraightOrSlightTurn == laneIconResources.laneOppositeSlightTurnOrStraightOrSlightTurn && this.laneOppositeSlightTurnOrStraightOrSlightTurnUsingSlightTurn == laneIconResources.laneOppositeSlightTurnOrStraightOrSlightTurnUsingSlightTurn && this.laneOppositeSlightTurnOrStraightOrSlightTurnUsingStraight == laneIconResources.laneOppositeSlightTurnOrStraightOrSlightTurnUsingStraight && this.laneOppositeSlightTurnOrStraightOrTurn == laneIconResources.laneOppositeSlightTurnOrStraightOrTurn && this.laneOppositeSlightTurnOrStraightOrTurnUsingStraight == laneIconResources.laneOppositeSlightTurnOrStraightOrTurnUsingStraight && this.laneOppositeSlightTurnOrStraightOrTurnUsingTurn == laneIconResources.laneOppositeSlightTurnOrStraightOrTurnUsingTurn && this.laneOppositeSlightTurnOrTurn == laneIconResources.laneOppositeSlightTurnOrTurn && this.laneOppositeSlightTurnOrTurnUsingTurn == laneIconResources.laneOppositeSlightTurnOrTurnUsingTurn && this.laneOppositeTurnOrSlightTurn == laneIconResources.laneOppositeTurnOrSlightTurn && this.laneOppositeTurnOrSlightTurnUsingSlightTurn == laneIconResources.laneOppositeTurnOrSlightTurnUsingSlightTurn && this.laneOppositeTurnOrStraightOrSlightTurn == laneIconResources.laneOppositeTurnOrStraightOrSlightTurn && this.laneOppositeTurnOrStraightOrSlightTurnUsingSlightTurn == laneIconResources.laneOppositeTurnOrStraightOrSlightTurnUsingSlightTurn && this.laneOppositeTurnOrStraightOrSlightTurnUsingStraight == laneIconResources.laneOppositeTurnOrStraightOrSlightTurnUsingStraight && this.laneOppositeTurnOrStraightOrTurn == laneIconResources.laneOppositeTurnOrStraightOrTurn && this.laneOppositeTurnOrStraightOrTurnUsingStraight == laneIconResources.laneOppositeTurnOrStraightOrTurnUsingStraight && this.laneOppositeTurnOrStraightOrTurnUsingTurn == laneIconResources.laneOppositeTurnOrStraightOrTurnUsingTurn && this.laneOppositeTurnOrTurn == laneIconResources.laneOppositeTurnOrTurn && this.laneOppositeTurnOrTurnUsingTurn == laneIconResources.laneOppositeTurnOrTurnUsingTurn && this.laneSharpTurn == laneIconResources.laneSharpTurn && this.laneSharpTurnUsingSharpTurn == laneIconResources.laneSharpTurnUsingSharpTurn && this.laneSlightTurn == laneIconResources.laneSlightTurn && this.laneSlightTurnOrSharpTurn == laneIconResources.laneSlightTurnOrSharpTurn && this.laneSlightTurnOrSharpTurnUsingSharpTurn == laneIconResources.laneSlightTurnOrSharpTurnUsingSharpTurn && this.laneSlightTurnOrSharpTurnUsingSlightTurn == laneIconResources.laneSlightTurnOrSharpTurnUsingSlightTurn && this.laneSlightTurnOrTurn == laneIconResources.laneSlightTurnOrTurn && this.laneSlightTurnOrTurnUsingSlightTurn == laneIconResources.laneSlightTurnOrTurnUsingSlightTurn && this.laneSlightTurnOrTurnUsingTurn == laneIconResources.laneSlightTurnOrTurnUsingTurn && this.laneSlightTurnOrUturn == laneIconResources.laneSlightTurnOrUturn && this.laneSlightTurnOrUturnUsingSlightTurn == laneIconResources.laneSlightTurnOrUturnUsingSlightTurn && this.laneSlightTurnOrUturnUsingUturn == laneIconResources.laneSlightTurnOrUturnUsingUturn && this.laneSlightTurnUsingSlightTurn == laneIconResources.laneSlightTurnUsingSlightTurn && this.laneStraight == laneIconResources.laneStraight && this.laneStraightOrSharpTurn == laneIconResources.laneStraightOrSharpTurn && this.laneStraightOrSharpTurnUsingSharpTurn == laneIconResources.laneStraightOrSharpTurnUsingSharpTurn && this.laneStraightOrSharpTurnUsingStraight == laneIconResources.laneStraightOrSharpTurnUsingStraight && this.laneStraightOrSlightTurn == laneIconResources.laneStraightOrSlightTurn && this.laneStraightOrSlightTurnOrTurn == laneIconResources.laneStraightOrSlightTurnOrTurn && this.laneStraightOrSlightTurnOrTurnUsingSlightTurn == laneIconResources.laneStraightOrSlightTurnOrTurnUsingSlightTurn && this.laneStraightOrSlightTurnOrTurnUsingStraight == laneIconResources.laneStraightOrSlightTurnOrTurnUsingStraight && this.laneStraightOrSlightTurnOrTurnUsingTurn == laneIconResources.laneStraightOrSlightTurnOrTurnUsingTurn && this.laneStraightOrSlightTurnUsingSlightTurn == laneIconResources.laneStraightOrSlightTurnUsingSlightTurn && this.laneStraightOrSlightTurnUsingStraight == laneIconResources.laneStraightOrSlightTurnUsingStraight && this.laneStraightOrTurn == laneIconResources.laneStraightOrTurn && this.laneStraightOrTurnOrUturn == laneIconResources.laneStraightOrTurnOrUturn && this.laneStraightOrTurnOrUturnUsingStraight == laneIconResources.laneStraightOrTurnOrUturnUsingStraight && this.laneStraightOrTurnOrUturnUsingTurn == laneIconResources.laneStraightOrTurnOrUturnUsingTurn && this.laneStraightOrTurnOrUturnUsingUturn == laneIconResources.laneStraightOrTurnOrUturnUsingUturn && this.laneStraightOrTurnUsingStraight == laneIconResources.laneStraightOrTurnUsingStraight && this.laneStraightOrTurnUsingTurn == laneIconResources.laneStraightOrTurnUsingTurn && this.laneStraightOrUturn == laneIconResources.laneStraightOrUturn && this.laneStraightOrUturnUsingStraight == laneIconResources.laneStraightOrUturnUsingStraight && this.laneStraightOrUturnUsingUturn == laneIconResources.laneStraightOrUturnUsingUturn && this.laneStraightUsingStraight == laneIconResources.laneStraightUsingStraight && this.laneTurn == laneIconResources.laneTurn && this.laneTurnOrSharpTurn == laneIconResources.laneTurnOrSharpTurn && this.laneTurnOrSharpTurnUsingSharpTurn == laneIconResources.laneTurnOrSharpTurnUsingSharpTurn && this.laneTurnOrSharpTurnUsingTurn == laneIconResources.laneTurnOrSharpTurnUsingTurn && this.laneTurnOrUturn == laneIconResources.laneTurnOrUturn && this.laneTurnOrUturnUsingTurn == laneIconResources.laneTurnOrUturnUsingTurn && this.laneTurnOrUturnUsingUturn == laneIconResources.laneTurnOrUturnUsingUturn && this.laneTurnUsingTurn == laneIconResources.laneTurnUsingTurn && this.laneUturn == laneIconResources.laneUturn && this.laneUturnUsingUturn == laneIconResources.laneUturnUsingUturn;
    }

    public final int getLaneOppositeSlightTurnOrSlightTurn() {
        return this.laneOppositeSlightTurnOrSlightTurn;
    }

    public final int getLaneOppositeSlightTurnOrSlightTurnUsingSlightTurn() {
        return this.laneOppositeSlightTurnOrSlightTurnUsingSlightTurn;
    }

    public final int getLaneOppositeSlightTurnOrStraightOrSlightTurn() {
        return this.laneOppositeSlightTurnOrStraightOrSlightTurn;
    }

    public final int getLaneOppositeSlightTurnOrStraightOrSlightTurnUsingSlightTurn() {
        return this.laneOppositeSlightTurnOrStraightOrSlightTurnUsingSlightTurn;
    }

    public final int getLaneOppositeSlightTurnOrStraightOrSlightTurnUsingStraight() {
        return this.laneOppositeSlightTurnOrStraightOrSlightTurnUsingStraight;
    }

    public final int getLaneOppositeSlightTurnOrStraightOrTurn() {
        return this.laneOppositeSlightTurnOrStraightOrTurn;
    }

    public final int getLaneOppositeSlightTurnOrStraightOrTurnUsingStraight() {
        return this.laneOppositeSlightTurnOrStraightOrTurnUsingStraight;
    }

    public final int getLaneOppositeSlightTurnOrStraightOrTurnUsingTurn() {
        return this.laneOppositeSlightTurnOrStraightOrTurnUsingTurn;
    }

    public final int getLaneOppositeSlightTurnOrTurn() {
        return this.laneOppositeSlightTurnOrTurn;
    }

    public final int getLaneOppositeSlightTurnOrTurnUsingTurn() {
        return this.laneOppositeSlightTurnOrTurnUsingTurn;
    }

    public final int getLaneOppositeTurnOrSlightTurn() {
        return this.laneOppositeTurnOrSlightTurn;
    }

    public final int getLaneOppositeTurnOrSlightTurnUsingSlightTurn() {
        return this.laneOppositeTurnOrSlightTurnUsingSlightTurn;
    }

    public final int getLaneOppositeTurnOrStraightOrSlightTurn() {
        return this.laneOppositeTurnOrStraightOrSlightTurn;
    }

    public final int getLaneOppositeTurnOrStraightOrSlightTurnUsingSlightTurn() {
        return this.laneOppositeTurnOrStraightOrSlightTurnUsingSlightTurn;
    }

    public final int getLaneOppositeTurnOrStraightOrSlightTurnUsingStraight() {
        return this.laneOppositeTurnOrStraightOrSlightTurnUsingStraight;
    }

    public final int getLaneOppositeTurnOrStraightOrTurn() {
        return this.laneOppositeTurnOrStraightOrTurn;
    }

    public final int getLaneOppositeTurnOrStraightOrTurnUsingStraight() {
        return this.laneOppositeTurnOrStraightOrTurnUsingStraight;
    }

    public final int getLaneOppositeTurnOrStraightOrTurnUsingTurn() {
        return this.laneOppositeTurnOrStraightOrTurnUsingTurn;
    }

    public final int getLaneOppositeTurnOrTurn() {
        return this.laneOppositeTurnOrTurn;
    }

    public final int getLaneOppositeTurnOrTurnUsingTurn() {
        return this.laneOppositeTurnOrTurnUsingTurn;
    }

    public final int getLaneSharpTurn() {
        return this.laneSharpTurn;
    }

    public final int getLaneSharpTurnUsingSharpTurn() {
        return this.laneSharpTurnUsingSharpTurn;
    }

    public final int getLaneSlightTurn() {
        return this.laneSlightTurn;
    }

    public final int getLaneSlightTurnOrSharpTurn() {
        return this.laneSlightTurnOrSharpTurn;
    }

    public final int getLaneSlightTurnOrSharpTurnUsingSharpTurn() {
        return this.laneSlightTurnOrSharpTurnUsingSharpTurn;
    }

    public final int getLaneSlightTurnOrSharpTurnUsingSlightTurn() {
        return this.laneSlightTurnOrSharpTurnUsingSlightTurn;
    }

    public final int getLaneSlightTurnOrTurn() {
        return this.laneSlightTurnOrTurn;
    }

    public final int getLaneSlightTurnOrTurnUsingSlightTurn() {
        return this.laneSlightTurnOrTurnUsingSlightTurn;
    }

    public final int getLaneSlightTurnOrTurnUsingTurn() {
        return this.laneSlightTurnOrTurnUsingTurn;
    }

    public final int getLaneSlightTurnOrUturn() {
        return this.laneSlightTurnOrUturn;
    }

    public final int getLaneSlightTurnOrUturnUsingSlightTurn() {
        return this.laneSlightTurnOrUturnUsingSlightTurn;
    }

    public final int getLaneSlightTurnOrUturnUsingUturn() {
        return this.laneSlightTurnOrUturnUsingUturn;
    }

    public final int getLaneSlightTurnUsingSlightTurn() {
        return this.laneSlightTurnUsingSlightTurn;
    }

    public final int getLaneStraight() {
        return this.laneStraight;
    }

    public final int getLaneStraightOrSharpTurn() {
        return this.laneStraightOrSharpTurn;
    }

    public final int getLaneStraightOrSharpTurnUsingSharpTurn() {
        return this.laneStraightOrSharpTurnUsingSharpTurn;
    }

    public final int getLaneStraightOrSharpTurnUsingStraight() {
        return this.laneStraightOrSharpTurnUsingStraight;
    }

    public final int getLaneStraightOrSlightTurn() {
        return this.laneStraightOrSlightTurn;
    }

    public final int getLaneStraightOrSlightTurnOrTurn() {
        return this.laneStraightOrSlightTurnOrTurn;
    }

    public final int getLaneStraightOrSlightTurnOrTurnUsingSlightTurn() {
        return this.laneStraightOrSlightTurnOrTurnUsingSlightTurn;
    }

    public final int getLaneStraightOrSlightTurnOrTurnUsingStraight() {
        return this.laneStraightOrSlightTurnOrTurnUsingStraight;
    }

    public final int getLaneStraightOrSlightTurnOrTurnUsingTurn() {
        return this.laneStraightOrSlightTurnOrTurnUsingTurn;
    }

    public final int getLaneStraightOrSlightTurnUsingSlightTurn() {
        return this.laneStraightOrSlightTurnUsingSlightTurn;
    }

    public final int getLaneStraightOrSlightTurnUsingStraight() {
        return this.laneStraightOrSlightTurnUsingStraight;
    }

    public final int getLaneStraightOrTurn() {
        return this.laneStraightOrTurn;
    }

    public final int getLaneStraightOrTurnOrUturn() {
        return this.laneStraightOrTurnOrUturn;
    }

    public final int getLaneStraightOrTurnOrUturnUsingStraight() {
        return this.laneStraightOrTurnOrUturnUsingStraight;
    }

    public final int getLaneStraightOrTurnOrUturnUsingTurn() {
        return this.laneStraightOrTurnOrUturnUsingTurn;
    }

    public final int getLaneStraightOrTurnOrUturnUsingUturn() {
        return this.laneStraightOrTurnOrUturnUsingUturn;
    }

    public final int getLaneStraightOrTurnUsingStraight() {
        return this.laneStraightOrTurnUsingStraight;
    }

    public final int getLaneStraightOrTurnUsingTurn() {
        return this.laneStraightOrTurnUsingTurn;
    }

    public final int getLaneStraightOrUturn() {
        return this.laneStraightOrUturn;
    }

    public final int getLaneStraightOrUturnUsingStraight() {
        return this.laneStraightOrUturnUsingStraight;
    }

    public final int getLaneStraightOrUturnUsingUturn() {
        return this.laneStraightOrUturnUsingUturn;
    }

    public final int getLaneStraightUsingStraight() {
        return this.laneStraightUsingStraight;
    }

    public final int getLaneTurn() {
        return this.laneTurn;
    }

    public final int getLaneTurnOrSharpTurn() {
        return this.laneTurnOrSharpTurn;
    }

    public final int getLaneTurnOrSharpTurnUsingSharpTurn() {
        return this.laneTurnOrSharpTurnUsingSharpTurn;
    }

    public final int getLaneTurnOrSharpTurnUsingTurn() {
        return this.laneTurnOrSharpTurnUsingTurn;
    }

    public final int getLaneTurnOrUturn() {
        return this.laneTurnOrUturn;
    }

    public final int getLaneTurnOrUturnUsingTurn() {
        return this.laneTurnOrUturnUsingTurn;
    }

    public final int getLaneTurnOrUturnUsingUturn() {
        return this.laneTurnOrUturnUsingUturn;
    }

    public final int getLaneTurnUsingTurn() {
        return this.laneTurnUsingTurn;
    }

    public final int getLaneUturn() {
        return this.laneUturn;
    }

    public final int getLaneUturnUsingUturn() {
        return this.laneUturnUsingUturn;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((this.laneOppositeSlightTurnOrSlightTurn * 31) + this.laneOppositeSlightTurnOrSlightTurnUsingSlightTurn) * 31) + this.laneOppositeSlightTurnOrStraightOrSlightTurn) * 31) + this.laneOppositeSlightTurnOrStraightOrSlightTurnUsingSlightTurn) * 31) + this.laneOppositeSlightTurnOrStraightOrSlightTurnUsingStraight) * 31) + this.laneOppositeSlightTurnOrStraightOrTurn) * 31) + this.laneOppositeSlightTurnOrStraightOrTurnUsingStraight) * 31) + this.laneOppositeSlightTurnOrStraightOrTurnUsingTurn) * 31) + this.laneOppositeSlightTurnOrTurn) * 31) + this.laneOppositeSlightTurnOrTurnUsingTurn) * 31) + this.laneOppositeTurnOrSlightTurn) * 31) + this.laneOppositeTurnOrSlightTurnUsingSlightTurn) * 31) + this.laneOppositeTurnOrStraightOrSlightTurn) * 31) + this.laneOppositeTurnOrStraightOrSlightTurnUsingSlightTurn) * 31) + this.laneOppositeTurnOrStraightOrSlightTurnUsingStraight) * 31) + this.laneOppositeTurnOrStraightOrTurn) * 31) + this.laneOppositeTurnOrStraightOrTurnUsingStraight) * 31) + this.laneOppositeTurnOrStraightOrTurnUsingTurn) * 31) + this.laneOppositeTurnOrTurn) * 31) + this.laneOppositeTurnOrTurnUsingTurn) * 31) + this.laneSharpTurn) * 31) + this.laneSharpTurnUsingSharpTurn) * 31) + this.laneSlightTurn) * 31) + this.laneSlightTurnOrSharpTurn) * 31) + this.laneSlightTurnOrSharpTurnUsingSharpTurn) * 31) + this.laneSlightTurnOrSharpTurnUsingSlightTurn) * 31) + this.laneSlightTurnOrTurn) * 31) + this.laneSlightTurnOrTurnUsingSlightTurn) * 31) + this.laneSlightTurnOrTurnUsingTurn) * 31) + this.laneSlightTurnOrUturn) * 31) + this.laneSlightTurnOrUturnUsingSlightTurn) * 31) + this.laneSlightTurnOrUturnUsingUturn) * 31) + this.laneSlightTurnUsingSlightTurn) * 31) + this.laneStraight) * 31) + this.laneStraightOrSharpTurn) * 31) + this.laneStraightOrSharpTurnUsingSharpTurn) * 31) + this.laneStraightOrSharpTurnUsingStraight) * 31) + this.laneStraightOrSlightTurn) * 31) + this.laneStraightOrSlightTurnOrTurn) * 31) + this.laneStraightOrSlightTurnOrTurnUsingSlightTurn) * 31) + this.laneStraightOrSlightTurnOrTurnUsingStraight) * 31) + this.laneStraightOrSlightTurnOrTurnUsingTurn) * 31) + this.laneStraightOrSlightTurnUsingSlightTurn) * 31) + this.laneStraightOrSlightTurnUsingStraight) * 31) + this.laneStraightOrTurn) * 31) + this.laneStraightOrTurnOrUturn) * 31) + this.laneStraightOrTurnOrUturnUsingStraight) * 31) + this.laneStraightOrTurnOrUturnUsingTurn) * 31) + this.laneStraightOrTurnOrUturnUsingUturn) * 31) + this.laneStraightOrTurnUsingStraight) * 31) + this.laneStraightOrTurnUsingTurn) * 31) + this.laneStraightOrUturn) * 31) + this.laneStraightOrUturnUsingStraight) * 31) + this.laneStraightOrUturnUsingUturn) * 31) + this.laneStraightUsingStraight) * 31) + this.laneTurn) * 31) + this.laneTurnOrSharpTurn) * 31) + this.laneTurnOrSharpTurnUsingSharpTurn) * 31) + this.laneTurnOrSharpTurnUsingTurn) * 31) + this.laneTurnOrUturn) * 31) + this.laneTurnOrUturnUsingTurn) * 31) + this.laneTurnOrUturnUsingUturn) * 31) + this.laneTurnUsingTurn) * 31) + this.laneUturn) * 31) + this.laneUturnUsingUturn;
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder().laneOppositeSlightTurnOrSlightTurn(this.laneOppositeSlightTurnOrSlightTurn).laneOppositeSlightTurnOrSlightTurnUsingSlightTurn(this.laneOppositeSlightTurnOrSlightTurnUsingSlightTurn).laneOppositeSlightTurnOrStraightOrSlightTurn(this.laneOppositeSlightTurnOrStraightOrSlightTurn).laneOppositeSlightTurnOrStraightOrSlightTurnUsingSlightTurn(this.laneOppositeSlightTurnOrStraightOrSlightTurnUsingSlightTurn).laneOppositeSlightTurnOrStraightOrSlightTurnUsingStraight(this.laneOppositeSlightTurnOrStraightOrSlightTurnUsingStraight).laneOppositeSlightTurnOrStraightOrTurn(this.laneOppositeSlightTurnOrStraightOrTurn).laneOppositeSlightTurnOrStraightOrTurnUsingStraight(this.laneOppositeSlightTurnOrStraightOrTurnUsingStraight).laneOppositeSlightTurnOrStraightOrTurnUsingTurn(this.laneOppositeSlightTurnOrStraightOrTurnUsingTurn).laneOppositeSlightTurnOrTurn(this.laneOppositeSlightTurnOrTurn).laneOppositeSlightTurnOrTurnUsingTurn(this.laneOppositeSlightTurnOrTurnUsingTurn).laneOppositeTurnOrSlightTurn(this.laneOppositeTurnOrSlightTurn).laneOppositeTurnOrSlightTurnUsingSlightTurn(this.laneOppositeTurnOrSlightTurnUsingSlightTurn).laneOppositeTurnOrStraightOrSlightTurn(this.laneOppositeTurnOrStraightOrSlightTurn).laneOppositeTurnOrStraightOrSlightTurnUsingSlightTurn(this.laneOppositeTurnOrStraightOrSlightTurnUsingSlightTurn).laneOppositeTurnOrStraightOrSlightTurnUsingStraight(this.laneOppositeTurnOrStraightOrSlightTurnUsingStraight).laneOppositeTurnOrStraightOrTurn(this.laneOppositeTurnOrStraightOrTurn).laneOppositeTurnOrStraightOrTurnUsingStraight(this.laneOppositeTurnOrStraightOrTurnUsingStraight).laneOppositeTurnOrStraightOrTurnUsingTurn(this.laneOppositeTurnOrStraightOrTurnUsingTurn).laneOppositeTurnOrTurn(this.laneOppositeTurnOrTurn).laneOppositeTurnOrTurnUsingTurn(this.laneOppositeTurnOrTurnUsingTurn).laneSharpTurn(this.laneSharpTurn).laneSharpTurnUsingSharpTurn(this.laneSharpTurnUsingSharpTurn).laneSlightTurn(this.laneSlightTurn).laneSlightTurnOrSharpTurn(this.laneSlightTurnOrSharpTurn).laneSlightTurnOrSharpTurnUsingSharpTurn(this.laneSlightTurnOrSharpTurnUsingSharpTurn).laneSlightTurnOrSharpTurnUsingSlightTurn(this.laneSlightTurnOrSharpTurnUsingSlightTurn).laneSlightTurnOrTurn(this.laneSlightTurnOrTurn).laneSlightTurnOrTurnUsingSlightTurn(this.laneSlightTurnOrTurnUsingSlightTurn).laneSlightTurnOrTurnUsingTurn(this.laneSlightTurnOrTurnUsingTurn).laneSlightTurnOrUturn(this.laneSlightTurnOrUturn).laneSlightTurnOrUturnUsingSlightTurn(this.laneSlightTurnOrUturnUsingSlightTurn).laneSlightTurnOrUturnUsingUturn(this.laneSlightTurnOrUturnUsingUturn).laneSlightTurnUsingSlightTurn(this.laneSlightTurnUsingSlightTurn).laneStraight(this.laneStraight).laneStraightOrSharpTurn(this.laneStraightOrSharpTurn).laneStraightOrSharpTurnUsingSharpTurn(this.laneStraightOrSharpTurnUsingSharpTurn).laneStraightOrSharpTurnUsingStraight(this.laneStraightOrSharpTurnUsingStraight).laneStraightOrSlightTurn(this.laneStraightOrSlightTurn).laneStraightOrSlightTurnOrTurn(this.laneStraightOrSlightTurnOrTurn).laneStraightOrSlightTurnOrTurnUsingSlightTurn(this.laneStraightOrSlightTurnOrTurnUsingSlightTurn).laneStraightOrSlightTurnOrTurnUsingStraight(this.laneStraightOrSlightTurnOrTurnUsingStraight).laneStraightOrSlightTurnOrTurnUsingTurn(this.laneStraightOrSlightTurnOrTurnUsingTurn).laneStraightOrSlightTurnUsingSlightTurn(this.laneStraightOrSlightTurnUsingSlightTurn).laneStraightOrSlightTurnUsingStraight(this.laneStraightOrSlightTurnUsingStraight).laneStraightOrTurn(this.laneStraightOrTurn).laneStraightOrTurnOrUturn(this.laneStraightOrTurnOrUturn).laneStraightOrTurnOrUturnUsingStraight(this.laneStraightOrTurnOrUturnUsingStraight).laneStraightOrTurnOrUturnUsingTurn(this.laneStraightOrTurnOrUturnUsingTurn).laneStraightOrTurnOrUturnUsingUturn(this.laneStraightOrTurnOrUturnUsingUturn).laneStraightOrTurnUsingStraight(this.laneStraightOrTurnUsingStraight).laneStraightOrTurnUsingTurn(this.laneStraightOrTurnUsingTurn).laneStraightOrUturn(this.laneStraightOrUturn).laneStraightOrUturnUsingStraight(this.laneStraightOrUturnUsingStraight).laneStraightOrUturnUsingUturn(this.laneStraightOrUturnUsingUturn).laneStraightUsingStraight(this.laneStraightUsingStraight).laneTurn(this.laneTurn).laneTurnOrSharpTurn(this.laneTurnOrSharpTurn).laneTurnOrSharpTurnUsingSharpTurn(this.laneTurnOrSharpTurnUsingSharpTurn).laneTurnOrSharpTurnUsingTurn(this.laneTurnOrSharpTurnUsingTurn).laneTurnOrUturn(this.laneTurnOrUturn).laneTurnOrUturnUsingTurn(this.laneTurnOrUturnUsingTurn).laneTurnOrUturnUsingUturn(this.laneTurnOrUturnUsingUturn).laneTurnUsingTurn(this.laneTurnUsingTurn).laneUturn(this.laneUturn).laneUturnUsingUturn(this.laneUturnUsingUturn);
    }

    @NotNull
    public String toString() {
        return "LaneIconResources(laneOppositeSlightTurnOrSlightTurn=" + this.laneOppositeSlightTurnOrSlightTurn + ", laneOppositeSlightTurnOrSlightTurnUsingSlightTurn=" + this.laneOppositeSlightTurnOrSlightTurnUsingSlightTurn + ", laneOppositeSlightTurnOrStraightOrSlightTurn=" + this.laneOppositeSlightTurnOrStraightOrSlightTurn + ", laneOppositeSlightTurnOrStraightOrSlightTurnUsingSlightTurn=" + this.laneOppositeSlightTurnOrStraightOrSlightTurnUsingSlightTurn + ", laneOppositeSlightTurnOrStraightOrSlightTurnUsingStraight=" + this.laneOppositeSlightTurnOrStraightOrSlightTurnUsingStraight + ", laneOppositeSlightTurnOrStraightOrTurn=" + this.laneOppositeSlightTurnOrStraightOrTurn + ", laneOppositeSlightTurnOrStraightOrTurnUsingStraight=" + this.laneOppositeSlightTurnOrStraightOrTurnUsingStraight + ", laneOppositeSlightTurnOrStraightOrTurnUsingTurn=" + this.laneOppositeSlightTurnOrStraightOrTurnUsingTurn + ", laneOppositeSlightTurnOrTurn=" + this.laneOppositeSlightTurnOrTurn + ", laneOppositeSlightTurnOrTurnUsingTurn=" + this.laneOppositeSlightTurnOrTurnUsingTurn + ", laneOppositeTurnOrSlightTurn=" + this.laneOppositeTurnOrSlightTurn + ", laneOppositeTurnOrSlightTurnUsingSlightTurn=" + this.laneOppositeTurnOrSlightTurnUsingSlightTurn + ", laneOppositeTurnOrStraightOrSlightTurn=" + this.laneOppositeTurnOrStraightOrSlightTurn + ", laneOppositeTurnOrStraightOrSlightTurnUsingSlightTurn=" + this.laneOppositeTurnOrStraightOrSlightTurnUsingSlightTurn + ", laneOppositeTurnOrStraightOrSlightTurnUsingStraight=" + this.laneOppositeTurnOrStraightOrSlightTurnUsingStraight + ", laneOppositeTurnOrStraightOrTurn=" + this.laneOppositeTurnOrStraightOrTurn + ", laneOppositeTurnOrStraightOrTurnUsingStraight=" + this.laneOppositeTurnOrStraightOrTurnUsingStraight + ", laneOppositeTurnOrStraightOrTurnUsingTurn=" + this.laneOppositeTurnOrStraightOrTurnUsingTurn + ", laneOppositeTurnOrTurn=" + this.laneOppositeTurnOrTurn + ", laneOppositeTurnOrTurnUsingTurn=" + this.laneOppositeTurnOrTurnUsingTurn + ", laneSharpTurn=" + this.laneSharpTurn + ", laneSharpTurnUsingSharpTurn=" + this.laneSharpTurnUsingSharpTurn + ", laneSlightTurn=" + this.laneSlightTurn + ", laneSlightTurnOrSharpTurn=" + this.laneSlightTurnOrSharpTurn + ", laneSlightTurnOrSharpTurnUsingSharpTurn=" + this.laneSlightTurnOrSharpTurnUsingSharpTurn + ", laneSlightTurnOrSharpTurnUsingSlightTurn=" + this.laneSlightTurnOrSharpTurnUsingSlightTurn + ", laneSlightTurnOrTurn=" + this.laneSlightTurnOrTurn + ", laneSlightTurnOrTurnUsingSlightTurn=" + this.laneSlightTurnOrTurnUsingSlightTurn + ", laneSlightTurnOrTurnUsingTurn=" + this.laneSlightTurnOrTurnUsingTurn + ", laneSlightTurnOrUturn=" + this.laneSlightTurnOrUturn + ", laneSlightTurnOrUturnUsingSlightTurn=" + this.laneSlightTurnOrUturnUsingSlightTurn + ", laneSlightTurnOrUturnUsingUturn=" + this.laneSlightTurnOrUturnUsingUturn + ", laneSlightTurnUsingSlightTurn=" + this.laneSlightTurnUsingSlightTurn + ", laneStraight=" + this.laneStraight + ", laneStraightOrSharpTurn=" + this.laneStraightOrSharpTurn + ", laneStraightOrSharpTurnUsingSharpTurn=" + this.laneStraightOrSharpTurnUsingSharpTurn + ", laneStraightOrSharpTurnUsingStraight=" + this.laneStraightOrSharpTurnUsingStraight + ", laneStraightOrSlightTurn=" + this.laneStraightOrSlightTurn + ", laneStraightOrSlightTurnOrTurn=" + this.laneStraightOrSlightTurnOrTurn + ", laneStraightOrSlightTurnOrTurnUsingSlightTurn=" + this.laneStraightOrSlightTurnOrTurnUsingSlightTurn + ", laneStraightOrSlightTurnOrTurnUsingStraight=" + this.laneStraightOrSlightTurnOrTurnUsingStraight + ", laneStraightOrSlightTurnOrTurnUsingTurn=" + this.laneStraightOrSlightTurnOrTurnUsingTurn + ", laneStraightOrSlightTurnUsingSlightTurn=" + this.laneStraightOrSlightTurnUsingSlightTurn + ", laneStraightOrSlightTurnUsingStraight=" + this.laneStraightOrSlightTurnUsingStraight + ", laneStraightOrTurn=" + this.laneStraightOrTurn + ", laneStraightOrTurnOrUturn=" + this.laneStraightOrTurnOrUturn + ", laneStraightOrTurnOrUturnUsingStraight=" + this.laneStraightOrTurnOrUturnUsingStraight + ", laneStraightOrTurnOrUturnUsingTurn=" + this.laneStraightOrTurnOrUturnUsingTurn + ", laneStraightOrTurnOrUturnUsingUturn=" + this.laneStraightOrTurnOrUturnUsingUturn + ", laneStraightOrTurnUsingStraight=" + this.laneStraightOrTurnUsingStraight + ", laneStraightOrTurnUsingTurn=" + this.laneStraightOrTurnUsingTurn + ", laneStraightOrUturn=" + this.laneStraightOrUturn + ", laneStraightOrUturnUsingStraight=" + this.laneStraightOrUturnUsingStraight + ", laneStraightOrUturnUsingUturn=" + this.laneStraightOrUturnUsingUturn + ", laneStraightUsingStraight=" + this.laneStraightUsingStraight + ", laneTurn=" + this.laneTurn + ", laneTurnOrSharpTurn=" + this.laneTurnOrSharpTurn + ", laneTurnOrSharpTurnUsingSharpTurn=" + this.laneTurnOrSharpTurnUsingSharpTurn + ", laneTurnOrSharpTurnUsingTurn=" + this.laneTurnOrSharpTurnUsingTurn + ", laneTurnOrUturn=" + this.laneTurnOrUturn + ", laneTurnOrUturnUsingTurn=" + this.laneTurnOrUturnUsingTurn + ", laneTurnOrUturnUsingUturn=" + this.laneTurnOrUturnUsingUturn + ", laneTurnUsingTurn=" + this.laneTurnUsingTurn + ", laneUturn=" + this.laneUturn + ", laneUturnUsingUturn=" + this.laneUturnUsingUturn + ')';
    }

    private LaneIconResources(@DrawableRes int i7, @DrawableRes int i8, @DrawableRes int i9, @DrawableRes int i10, @DrawableRes int i11, @DrawableRes int i12, @DrawableRes int i13, @DrawableRes int i14, @DrawableRes int i15, @DrawableRes int i16, @DrawableRes int i17, @DrawableRes int i18, @DrawableRes int i19, @DrawableRes int i20, @DrawableRes int i21, @DrawableRes int i22, @DrawableRes int i23, @DrawableRes int i24, @DrawableRes int i25, @DrawableRes int i26, @DrawableRes int i27, @DrawableRes int i28, @DrawableRes int i29, @DrawableRes int i30, @DrawableRes int i31, @DrawableRes int i32, @DrawableRes int i33, @DrawableRes int i34, @DrawableRes int i35, @DrawableRes int i36, @DrawableRes int i37, @DrawableRes int i38, @DrawableRes int i39, @DrawableRes int i40, @DrawableRes int i41, @DrawableRes int i42, @DrawableRes int i43, @DrawableRes int i44, @DrawableRes int i45, @DrawableRes int i46, @DrawableRes int i47, @DrawableRes int i48, @DrawableRes int i49, @DrawableRes int i50, @DrawableRes int i51, @DrawableRes int i52, @DrawableRes int i53, @DrawableRes int i54, @DrawableRes int i55, @DrawableRes int i56, @DrawableRes int i57, @DrawableRes int i58, @DrawableRes int i59, @DrawableRes int i60, @DrawableRes int i61, @DrawableRes int i62, @DrawableRes int i63, @DrawableRes int i64, @DrawableRes int i65, @DrawableRes int i66, @DrawableRes int i67, @DrawableRes int i68, @DrawableRes int i69, @DrawableRes int i70, @DrawableRes int i71) {
        this.laneOppositeSlightTurnOrSlightTurn = i7;
        this.laneOppositeSlightTurnOrSlightTurnUsingSlightTurn = i8;
        this.laneOppositeSlightTurnOrStraightOrSlightTurn = i9;
        this.laneOppositeSlightTurnOrStraightOrSlightTurnUsingSlightTurn = i10;
        this.laneOppositeSlightTurnOrStraightOrSlightTurnUsingStraight = i11;
        this.laneOppositeSlightTurnOrStraightOrTurn = i12;
        this.laneOppositeSlightTurnOrStraightOrTurnUsingStraight = i13;
        this.laneOppositeSlightTurnOrStraightOrTurnUsingTurn = i14;
        this.laneOppositeSlightTurnOrTurn = i15;
        this.laneOppositeSlightTurnOrTurnUsingTurn = i16;
        this.laneOppositeTurnOrSlightTurn = i17;
        this.laneOppositeTurnOrSlightTurnUsingSlightTurn = i18;
        this.laneOppositeTurnOrStraightOrSlightTurn = i19;
        this.laneOppositeTurnOrStraightOrSlightTurnUsingSlightTurn = i20;
        this.laneOppositeTurnOrStraightOrSlightTurnUsingStraight = i21;
        this.laneOppositeTurnOrStraightOrTurn = i22;
        this.laneOppositeTurnOrStraightOrTurnUsingStraight = i23;
        this.laneOppositeTurnOrStraightOrTurnUsingTurn = i24;
        this.laneOppositeTurnOrTurn = i25;
        this.laneOppositeTurnOrTurnUsingTurn = i26;
        this.laneSharpTurn = i27;
        this.laneSharpTurnUsingSharpTurn = i28;
        this.laneSlightTurn = i29;
        this.laneSlightTurnOrSharpTurn = i30;
        this.laneSlightTurnOrSharpTurnUsingSharpTurn = i31;
        this.laneSlightTurnOrSharpTurnUsingSlightTurn = i32;
        this.laneSlightTurnOrTurn = i33;
        this.laneSlightTurnOrTurnUsingSlightTurn = i34;
        this.laneSlightTurnOrTurnUsingTurn = i35;
        this.laneSlightTurnOrUturn = i36;
        this.laneSlightTurnOrUturnUsingSlightTurn = i37;
        this.laneSlightTurnOrUturnUsingUturn = i38;
        this.laneSlightTurnUsingSlightTurn = i39;
        this.laneStraight = i40;
        this.laneStraightOrSharpTurn = i41;
        this.laneStraightOrSharpTurnUsingSharpTurn = i42;
        this.laneStraightOrSharpTurnUsingStraight = i43;
        this.laneStraightOrSlightTurn = i44;
        this.laneStraightOrSlightTurnOrTurn = i45;
        this.laneStraightOrSlightTurnOrTurnUsingSlightTurn = i46;
        this.laneStraightOrSlightTurnOrTurnUsingStraight = i47;
        this.laneStraightOrSlightTurnOrTurnUsingTurn = i48;
        this.laneStraightOrSlightTurnUsingSlightTurn = i49;
        this.laneStraightOrSlightTurnUsingStraight = i50;
        this.laneStraightOrTurn = i51;
        this.laneStraightOrTurnOrUturn = i52;
        this.laneStraightOrTurnOrUturnUsingStraight = i53;
        this.laneStraightOrTurnOrUturnUsingTurn = i54;
        this.laneStraightOrTurnOrUturnUsingUturn = i55;
        this.laneStraightOrTurnUsingStraight = i56;
        this.laneStraightOrTurnUsingTurn = i57;
        this.laneStraightOrUturn = i58;
        this.laneStraightOrUturnUsingStraight = i59;
        this.laneStraightOrUturnUsingUturn = i60;
        this.laneStraightUsingStraight = i61;
        this.laneTurn = i62;
        this.laneTurnOrSharpTurn = i63;
        this.laneTurnOrSharpTurnUsingSharpTurn = i64;
        this.laneTurnOrSharpTurnUsingTurn = i65;
        this.laneTurnOrUturn = i66;
        this.laneTurnOrUturnUsingTurn = i67;
        this.laneTurnOrUturnUsingUturn = i68;
        this.laneTurnUsingTurn = i69;
        this.laneUturn = i70;
        this.laneUturnUsingUturn = i71;
    }
}
