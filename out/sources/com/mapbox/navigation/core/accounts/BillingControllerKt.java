package com.mapbox.navigation.core.accounts;

import com.mapbox.common.SessionSKUIdentifier;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"publicName", "", "Lcom/mapbox/common/SessionSKUIdentifier;", "getPublicName", "(Lcom/mapbox/common/SessionSKUIdentifier;)Ljava/lang/String;", "libnavigation-core_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class BillingControllerKt {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SessionSKUIdentifier.values().length];
            iArr[SessionSKUIdentifier.NAV2_SES_TRIP.ordinal()] = 1;
            iArr[SessionSKUIdentifier.NAV2_SES_FDTRIP.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getPublicName(SessionSKUIdentifier sessionSKUIdentifier) {
        int i7 = WhenMappings.$EnumSwitchMapping$0[sessionSKUIdentifier.ordinal()];
        if (i7 == 1) {
            return "Active Guidance Trip Session";
        }
        if (i7 == 2) {
            return "Free Drive Trip Session";
        }
        throw new NoWhenBranchMatchedException();
    }
}
