package com.google.android.libraries.navigation.internal.wf;

import com.google.android.libraries.navigation.RouteInfo;
import com.google.android.libraries.navigation.RoutingOptions;
import com.google.android.libraries.navigation.TimeAndDistance;
import com.google.maps.api.android.lib6.common.apiexception.ApiIllegalArgumentException;

/* JADX INFO: loaded from: classes4.dex */
public final class fw implements RouteInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fw f38539a = new fw(null, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TimeAndDistance f38540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TimeAndDistance f38541c;

    public fw(TimeAndDistance timeAndDistance, TimeAndDistance timeAndDistance2) {
        this.f38540b = timeAndDistance;
        this.f38541c = timeAndDistance2;
    }

    @Override // com.google.android.libraries.navigation.RouteInfo
    public final TimeAndDistance getTimeAndDistance(@RoutingOptions.RoutingStrategy int i7) {
        if (i7 == 0) {
            return this.f38540b;
        }
        if (i7 == 1) {
            return this.f38541c;
        }
        throw new ApiIllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.b(i7, "Unknown routing strategy: "));
    }
}
