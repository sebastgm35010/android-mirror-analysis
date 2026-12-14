package com.mapbox.navigation.base.maneuver.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0013\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0003\b¯\u0001\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0012\u0010\n\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0012\u0010\f\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u0012\u0010\u000e\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0005R\u0012\u0010\u0010\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0005R\u0012\u0010\u0012\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0005R\u0012\u0010\u0014\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0005R\u0012\u0010\u0016\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0005R\u0012\u0010\u0018\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0005R\u0012\u0010\u001a\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0005R\u0012\u0010\u001c\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0005R\u0012\u0010\u001e\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0005R\u0012\u0010 \u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0005R\u0012\u0010\"\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0005R\u0012\u0010$\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0005R\u0012\u0010&\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u0005R\u0012\u0010(\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u0005R\u0012\u0010*\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u0005R\u0012\u0010,\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\u0005R\u0012\u0010.\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u0005R\u0012\u00100\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u0005R\u0012\u00102\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u0005R\u0012\u00104\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b5\u0010\u0005R\u0012\u00106\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b7\u0010\u0005R\u0012\u00108\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b9\u0010\u0005R\u0012\u0010:\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b;\u0010\u0005R\u0012\u0010<\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b=\u0010\u0005R\u0012\u0010>\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b?\u0010\u0005R\u0012\u0010@\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bA\u0010\u0005R\u0012\u0010B\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bC\u0010\u0005R\u0012\u0010D\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bE\u0010\u0005R\u0012\u0010F\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bG\u0010\u0005R\u0012\u0010H\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bI\u0010\u0005R\u0012\u0010J\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bK\u0010\u0005R\u0012\u0010L\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bM\u0010\u0005R\u0012\u0010N\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bO\u0010\u0005R\u0012\u0010P\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010\u0005R\u0012\u0010R\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bS\u0010\u0005R\u0012\u0010T\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bU\u0010\u0005R\u0012\u0010V\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bW\u0010\u0005R\u0012\u0010X\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bY\u0010\u0005R\u0012\u0010Z\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\u0005R\u0012\u0010\\\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b]\u0010\u0005R\u0012\u0010^\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b_\u0010\u0005R\u0012\u0010`\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\ba\u0010\u0005R\u0012\u0010b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bc\u0010\u0005R\u0012\u0010d\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\be\u0010\u0005R\u0012\u0010f\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bg\u0010\u0005R\u0012\u0010h\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bi\u0010\u0005R\u0012\u0010j\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bk\u0010\u0005R\u0012\u0010l\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bm\u0010\u0005R\u0012\u0010n\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bo\u0010\u0005R\u0012\u0010p\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bq\u0010\u0005R\u0012\u0010r\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bs\u0010\u0005R\u0012\u0010t\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bu\u0010\u0005R\u0012\u0010v\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\bw\u0010\u0005R\u0012\u0010x\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\by\u0010\u0005R\u0012\u0010z\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b{\u0010\u0005R\u0012\u0010|\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b}\u0010\u0005R\u0012\u0010~\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u007f\u0010\u0005R\u0014\u0010\u0080\u0001\u001a\u00020\u0003X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0081\u0001\u0010\u0005R\u0014\u0010\u0082\u0001\u001a\u00020\u0003X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0083\u0001\u0010\u0005R\u0014\u0010\u0084\u0001\u001a\u00020\u0003X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0085\u0001\u0010\u0005R\u0014\u0010\u0086\u0001\u001a\u00020\u0003X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0087\u0001\u0010\u0005R\u0014\u0010\u0088\u0001\u001a\u00020\u0003X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0089\u0001\u0010\u0005R\u0014\u0010\u008a\u0001\u001a\u00020\u0003X¦\u0004¢\u0006\u0007\u001a\u0005\b\u008b\u0001\u0010\u0005R\u0014\u0010\u008c\u0001\u001a\u00020\u0003X¦\u0004¢\u0006\u0007\u001a\u0005\b\u008d\u0001\u0010\u0005R\u0014\u0010\u008e\u0001\u001a\u00020\u0003X¦\u0004¢\u0006\u0007\u001a\u0005\b\u008f\u0001\u0010\u0005R\u0014\u0010\u0090\u0001\u001a\u00020\u0003X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0091\u0001\u0010\u0005R\u0014\u0010\u0092\u0001\u001a\u00020\u0003X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0093\u0001\u0010\u0005R\u0014\u0010\u0094\u0001\u001a\u00020\u0003X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0095\u0001\u0010\u0005R\u0014\u0010\u0096\u0001\u001a\u00020\u0003X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0097\u0001\u0010\u0005R\u0014\u0010\u0098\u0001\u001a\u00020\u0003X¦\u0004¢\u0006\u0007\u001a\u0005\b\u0099\u0001\u0010\u0005R\u0014\u0010\u009a\u0001\u001a\u00020\u0003X¦\u0004¢\u0006\u0007\u001a\u0005\b\u009b\u0001\u0010\u0005R\u0014\u0010\u009c\u0001\u001a\u00020\u0003X¦\u0004¢\u0006\u0007\u001a\u0005\b\u009d\u0001\u0010\u0005R\u0014\u0010\u009e\u0001\u001a\u00020\u0003X¦\u0004¢\u0006\u0007\u001a\u0005\b\u009f\u0001\u0010\u0005R\u0014\u0010 \u0001\u001a\u00020\u0003X¦\u0004¢\u0006\u0007\u001a\u0005\b¡\u0001\u0010\u0005R\u0014\u0010¢\u0001\u001a\u00020\u0003X¦\u0004¢\u0006\u0007\u001a\u0005\b£\u0001\u0010\u0005R\u0014\u0010¤\u0001\u001a\u00020\u0003X¦\u0004¢\u0006\u0007\u001a\u0005\b¥\u0001\u0010\u0005R\u0014\u0010¦\u0001\u001a\u00020\u0003X¦\u0004¢\u0006\u0007\u001a\u0005\b§\u0001\u0010\u0005R\u0014\u0010¨\u0001\u001a\u00020\u0003X¦\u0004¢\u0006\u0007\u001a\u0005\b©\u0001\u0010\u0005R\u0014\u0010ª\u0001\u001a\u00020\u0003X¦\u0004¢\u0006\u0007\u001a\u0005\b«\u0001\u0010\u0005R\u0014\u0010¬\u0001\u001a\u00020\u0003X¦\u0004¢\u0006\u0007\u001a\u0005\b\u00ad\u0001\u0010\u0005R\u0014\u0010®\u0001\u001a\u00020\u0003X¦\u0004¢\u0006\u0007\u001a\u0005\b¯\u0001\u0010\u0005R\u0014\u0010°\u0001\u001a\u00020\u0003X¦\u0004¢\u0006\u0007\u001a\u0005\b±\u0001\u0010\u0005¨\u0006²\u0001"}, d2 = {"Lcom/mapbox/navigation/base/maneuver/model/BaseTurnIconResources;", "", "turnIconArrive", "", "getTurnIconArrive", "()I", "turnIconArriveLeft", "getTurnIconArriveLeft", "turnIconArriveRight", "getTurnIconArriveRight", "turnIconArriveStraight", "getTurnIconArriveStraight", "turnIconContinue", "getTurnIconContinue", "turnIconContinueLeft", "getTurnIconContinueLeft", "turnIconContinueRight", "getTurnIconContinueRight", "turnIconContinueSlightLeft", "getTurnIconContinueSlightLeft", "turnIconContinueSlightRight", "getTurnIconContinueSlightRight", "turnIconContinueStraight", "getTurnIconContinueStraight", "turnIconContinueUturn", "getTurnIconContinueUturn", "turnIconDepart", "getTurnIconDepart", "turnIconDepartLeft", "getTurnIconDepartLeft", "turnIconDepartRight", "getTurnIconDepartRight", "turnIconDepartStraight", "getTurnIconDepartStraight", "turnIconEndRoadLeft", "getTurnIconEndRoadLeft", "turnIconEndRoadRight", "getTurnIconEndRoadRight", "turnIconFork", "getTurnIconFork", "turnIconForkLeft", "getTurnIconForkLeft", "turnIconForkRight", "getTurnIconForkRight", "turnIconForkSlightLeft", "getTurnIconForkSlightLeft", "turnIconForkSlightRight", "getTurnIconForkSlightRight", "turnIconForkStraight", "getTurnIconForkStraight", "turnIconInvalid", "getTurnIconInvalid", "turnIconInvalidLeft", "getTurnIconInvalidLeft", "turnIconInvalidRight", "getTurnIconInvalidRight", "turnIconInvalidSlightLeft", "getTurnIconInvalidSlightLeft", "turnIconInvalidSlightRight", "getTurnIconInvalidSlightRight", "turnIconInvalidStraight", "getTurnIconInvalidStraight", "turnIconInvalidUturn", "getTurnIconInvalidUturn", "turnIconMergeLeft", "getTurnIconMergeLeft", "turnIconMergeRight", "getTurnIconMergeRight", "turnIconMergeSlightLeft", "getTurnIconMergeSlightLeft", "turnIconMergeSlightRight", "getTurnIconMergeSlightRight", "turnIconMergeStraight", "getTurnIconMergeStraight", "turnIconNewNameLeft", "getTurnIconNewNameLeft", "turnIconNewNameRight", "getTurnIconNewNameRight", "turnIconNewNameSharpLeft", "getTurnIconNewNameSharpLeft", "turnIconNewNameSharpRight", "getTurnIconNewNameSharpRight", "turnIconNewNameSlightLeft", "getTurnIconNewNameSlightLeft", "turnIconNewNameSlightRight", "getTurnIconNewNameSlightRight", "turnIconNewNameStraight", "getTurnIconNewNameStraight", "turnIconNotificationLeft", "getTurnIconNotificationLeft", "turnIconNotificationRight", "getTurnIconNotificationRight", "turnIconNotificationSharpLeft", "getTurnIconNotificationSharpLeft", "turnIconNotificationSharpRight", "getTurnIconNotificationSharpRight", "turnIconNotificationSlightLeft", "getTurnIconNotificationSlightLeft", "turnIconNotificationSlightRight", "getTurnIconNotificationSlightRight", "turnIconNotificationStraight", "getTurnIconNotificationStraight", "turnIconOffRamp", "getTurnIconOffRamp", "turnIconOffRampLeft", "getTurnIconOffRampLeft", "turnIconOffRampRight", "getTurnIconOffRampRight", "turnIconOffRampSlightLeft", "getTurnIconOffRampSlightLeft", "turnIconOffRampSlightRight", "getTurnIconOffRampSlightRight", "turnIconOnRamp", "getTurnIconOnRamp", "turnIconOnRampLeft", "getTurnIconOnRampLeft", "turnIconOnRampRight", "getTurnIconOnRampRight", "turnIconOnRampSharpLeft", "getTurnIconOnRampSharpLeft", "turnIconOnRampSharpRight", "getTurnIconOnRampSharpRight", "turnIconOnRampSlightLeft", "getTurnIconOnRampSlightLeft", "turnIconOnRampSlightRight", "getTurnIconOnRampSlightRight", "turnIconOnRampStraight", "getTurnIconOnRampStraight", "turnIconRamp", "getTurnIconRamp", "turnIconRotary", "getTurnIconRotary", "turnIconRotaryLeft", "getTurnIconRotaryLeft", "turnIconRotaryRight", "getTurnIconRotaryRight", "turnIconRotarySharpLeft", "getTurnIconRotarySharpLeft", "turnIconRotarySharpRight", "getTurnIconRotarySharpRight", "turnIconRotarySlightLeft", "getTurnIconRotarySlightLeft", "turnIconRotarySlightRight", "getTurnIconRotarySlightRight", "turnIconRotaryStraight", "getTurnIconRotaryStraight", "turnIconRoundabout", "getTurnIconRoundabout", "turnIconRoundaboutLeft", "getTurnIconRoundaboutLeft", "turnIconRoundaboutRight", "getTurnIconRoundaboutRight", "turnIconRoundaboutSharpLeft", "getTurnIconRoundaboutSharpLeft", "turnIconRoundaboutSharpRight", "getTurnIconRoundaboutSharpRight", "turnIconRoundaboutSlightLeft", "getTurnIconRoundaboutSlightLeft", "turnIconRoundaboutSlightRight", "getTurnIconRoundaboutSlightRight", "turnIconRoundaboutStraight", "getTurnIconRoundaboutStraight", "turnIconTurnLeft", "getTurnIconTurnLeft", "turnIconTurnRight", "getTurnIconTurnRight", "turnIconTurnSharpLeft", "getTurnIconTurnSharpLeft", "turnIconTurnSharpRight", "getTurnIconTurnSharpRight", "turnIconTurnSlightLeft", "getTurnIconTurnSlightLeft", "turnIconTurnSlightRight", "getTurnIconTurnSlightRight", "turnIconTurnStraight", "getTurnIconTurnStraight", "turnIconUturn", "getTurnIconUturn", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface BaseTurnIconResources {
    int getTurnIconArrive();

    int getTurnIconArriveLeft();

    int getTurnIconArriveRight();

    int getTurnIconArriveStraight();

    int getTurnIconContinue();

    int getTurnIconContinueLeft();

    int getTurnIconContinueRight();

    int getTurnIconContinueSlightLeft();

    int getTurnIconContinueSlightRight();

    int getTurnIconContinueStraight();

    int getTurnIconContinueUturn();

    int getTurnIconDepart();

    int getTurnIconDepartLeft();

    int getTurnIconDepartRight();

    int getTurnIconDepartStraight();

    int getTurnIconEndRoadLeft();

    int getTurnIconEndRoadRight();

    int getTurnIconFork();

    int getTurnIconForkLeft();

    int getTurnIconForkRight();

    int getTurnIconForkSlightLeft();

    int getTurnIconForkSlightRight();

    int getTurnIconForkStraight();

    int getTurnIconInvalid();

    int getTurnIconInvalidLeft();

    int getTurnIconInvalidRight();

    int getTurnIconInvalidSlightLeft();

    int getTurnIconInvalidSlightRight();

    int getTurnIconInvalidStraight();

    int getTurnIconInvalidUturn();

    int getTurnIconMergeLeft();

    int getTurnIconMergeRight();

    int getTurnIconMergeSlightLeft();

    int getTurnIconMergeSlightRight();

    int getTurnIconMergeStraight();

    int getTurnIconNewNameLeft();

    int getTurnIconNewNameRight();

    int getTurnIconNewNameSharpLeft();

    int getTurnIconNewNameSharpRight();

    int getTurnIconNewNameSlightLeft();

    int getTurnIconNewNameSlightRight();

    int getTurnIconNewNameStraight();

    int getTurnIconNotificationLeft();

    int getTurnIconNotificationRight();

    int getTurnIconNotificationSharpLeft();

    int getTurnIconNotificationSharpRight();

    int getTurnIconNotificationSlightLeft();

    int getTurnIconNotificationSlightRight();

    int getTurnIconNotificationStraight();

    int getTurnIconOffRamp();

    int getTurnIconOffRampLeft();

    int getTurnIconOffRampRight();

    int getTurnIconOffRampSlightLeft();

    int getTurnIconOffRampSlightRight();

    int getTurnIconOnRamp();

    int getTurnIconOnRampLeft();

    int getTurnIconOnRampRight();

    int getTurnIconOnRampSharpLeft();

    int getTurnIconOnRampSharpRight();

    int getTurnIconOnRampSlightLeft();

    int getTurnIconOnRampSlightRight();

    int getTurnIconOnRampStraight();

    int getTurnIconRamp();

    int getTurnIconRotary();

    int getTurnIconRotaryLeft();

    int getTurnIconRotaryRight();

    int getTurnIconRotarySharpLeft();

    int getTurnIconRotarySharpRight();

    int getTurnIconRotarySlightLeft();

    int getTurnIconRotarySlightRight();

    int getTurnIconRotaryStraight();

    int getTurnIconRoundabout();

    int getTurnIconRoundaboutLeft();

    int getTurnIconRoundaboutRight();

    int getTurnIconRoundaboutSharpLeft();

    int getTurnIconRoundaboutSharpRight();

    int getTurnIconRoundaboutSlightLeft();

    int getTurnIconRoundaboutSlightRight();

    int getTurnIconRoundaboutStraight();

    int getTurnIconTurnLeft();

    int getTurnIconTurnRight();

    int getTurnIconTurnSharpLeft();

    int getTurnIconTurnSharpRight();

    int getTurnIconTurnSlightLeft();

    int getTurnIconTurnSlightRight();

    int getTurnIconTurnStraight();

    int getTurnIconUturn();
}
