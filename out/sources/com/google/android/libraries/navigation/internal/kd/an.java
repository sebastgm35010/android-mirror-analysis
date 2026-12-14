package com.google.android.libraries.navigation.internal.kd;

/* JADX INFO: loaded from: classes4.dex */
public final class an {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f27432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f27433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f27434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z f27435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z f27436e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z f27437f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z f27438g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final y f27439h;

    public an() {
        this.f27432a = null;
        this.f27433b = null;
        this.f27434c = null;
        this.f27435d = null;
        this.f27436e = null;
        this.f27437f = null;
        this.f27438g = null;
        this.f27439h = null;
    }

    public an(String str) {
        String strConcat = "RequestPerformanceNumTries".concat(str);
        x xVar = x.REQUEST_PERFORMANCE;
        this.f27432a = new y(strConcat, xVar);
        this.f27433b = new z("RequestPerformanceNetworkLatency".concat(str), xVar);
        this.f27434c = new z("RequestPerformanceEndToEndLatency".concat(str), xVar);
        this.f27435d = new z("RequestPerformanceEndToEndSuccessLatency".concat(str), xVar);
        this.f27436e = new z("RequestPerformanceSentBytes".concat(str), xVar);
        this.f27437f = new z("RequestPerformanceReceivedBytes".concat(str), xVar);
        new z("RequestPerformanceMetadataSentBytes".concat(str), xVar);
        this.f27438g = new z("RequestPerformanceServerTime".concat(str), xVar);
        this.f27439h = new y("RequestPerformanceStatus".concat(str), xVar);
    }
}
