package com.google.android.libraries.navigation.internal.kd;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f27488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z f27489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z f27490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z f27491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final z f27492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final z f27493f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final z f27494g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ae f27495h;

    static {
        x xVar = x.DIRECTIONS;
        f27488a = new z("DirectionsRpcLocationRequirementTimeMillis", xVar, 4, 2024);
        f27489b = new z("DirectionsRpcReadFromWireTimeMillis", xVar, 4, 2024);
        f27490c = new z("DirectionsRpcRequirementsFulfillmentTimeMillis", xVar, 4, 2024);
        f27491d = new z("DirectionsRpcServerFulfillmentTimeMillis", xVar, 4, 2024);
        f27492e = new z("DirectionsRpcTransmissionTimeMillis", xVar, 4, 2024);
        f27493f = new z("DirectionsRpcWriteToWireTimeMillis", xVar, 4, 2024);
        new z("OfflineDirectionsSavedTime", xVar, 4, 2024);
        f27494g = new z("OnlineDirectionsUiFullQueryResponseSize", xVar);
        new ad("DirectionsZeroSuggestResultsLoadingTime", xVar, 4, 2024);
        f27495h = new ae("DirectionsResponseProtoGmmServerParseTime", xVar, 4, 2024);
        new ad("PlacesheetLoadedToDirectionsPrefetchCompleteTime", xVar);
    }
}
