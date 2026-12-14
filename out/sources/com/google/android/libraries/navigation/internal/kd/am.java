package com.google.android.libraries.navigation.internal.kd;

/* JADX INFO: loaded from: classes4.dex */
public final class am {
    public static final z A;
    public static final z B;
    public static final z C;
    public static final z D;
    public static final z E;
    public static final z F;
    public static final z G;
    public static final z H;
    public static final z I;
    public static final z J;
    public static final y K;
    public static final y L;
    public static final y M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f27406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z f27407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ae f27408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z f27409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final z f27410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final y f27411f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final y f27412g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final z f27413h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final z f27414i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final z f27415j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final z f27416k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final y f27417l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final y f27418m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final t f27419n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final s f27420o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final t f27421p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final t f27422q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final t f27423r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final t f27424s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final t f27425t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final t f27426u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final t f27427v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final z f27428w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final z f27429x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final z f27430y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final z f27431z;

    static {
        x xVar = x.PLATFORM_INFRASTRUCTURE;
        f27406a = new z("ClientParametersAgeBeforeUpdateMinutes", xVar, 10, 2025);
        f27407b = new z("ClientParametersCacheAgeMinutes", xVar, 10, 2025);
        f27408c = new ae("ClientParametersFetchTime", xVar, 10, 2025);
        f27409d = new z("ClientParametersLoadsFromDiskTimeMillis", xVar, 10, 2025);
        f27410e = new z("UiThreadBlockedForClientParametersTimeMillis", xVar, 10, 2025);
        f27411f = new y("ClientParametersLoadsFromDisk", xVar, 10, 2025);
        f27412g = new y("ClientParametersForegroundLoadsFromDisk", xVar, 10, 2025);
        com.google.android.libraries.navigation.internal.kq.x xVar2 = b.f27472b;
        f27413h = new z("ClientParametersForegroundLoadTotalDiskSpaceMb", xVar, 8, 2023, xVar2);
        f27414i = new z("ClientParametersForegroundLoadAvailableDiskSpaceMb", xVar, 8, 2023, xVar2);
        f27415j = new z("ClientParametersForegroundLoadNoFileTotalDiskSpaceMb", xVar, 8, 2023, xVar2);
        f27416k = new z("ClientParametersForegroundLoadNoFileAvailableDiskSpaceMb", xVar, 8, 2023, xVar2);
        f27417l = new y("ClientParametersInitialLoadCount", xVar, 10, 2025);
        f27418m = new y("ClientParametersForegroundInitialLoadCount", xVar);
        f27419n = new t("ServerResetSignalReceivedCount", xVar, 10, 2025);
        f27420o = new s("ServerResetSignalClientParametersIsOutdated", xVar, 10, 2025);
        f27421p = new t("ServerResetSignalTriggeredCpRefetchCount", xVar, 10, 2025);
        f27422q = new t("NetworkSentGmmAllBytes", xVar, 10, 2025);
        f27423r = new t("NetworkSentGmmAllMessages", xVar, 10, 2025);
        f27424s = new t("NetworkSentGmmCompressedBytes", xVar, 10, 2025);
        f27425t = new t("NetworkSentGmmCompressedMessages", xVar, 10, 2025);
        f27426u = new t("NetworkSentGmmVersionHeaderBytes", xVar, 10, 2025);
        f27427v = new t("NetworkSentGmmVersionHeaderMessages", xVar, 10, 2025);
        f27428w = new z("NetworkLatency", xVar, 10, 2025);
        f27429x = new z("NetworkSentHttpBytes", xVar, 10, 2025);
        f27430y = new z("NetworkReceivedHttpBytes", xVar, 10, 2025);
        f27431z = new z("NetworkSentProtoBytes", xVar, 10, 2025);
        A = new z("NetworkReceivedProtoBytes", xVar, 10, 2025);
        B = new z("NetworkReceivedBytesPerSecond", xVar, 10, 2025);
        com.google.android.libraries.navigation.internal.kq.x xVar3 = com.google.android.libraries.navigation.internal.kq.al.f27705a;
        C = new z("NetworkReceivedBytesPerSession", xVar, xVar3);
        D = new z("NetworkSentBytesPerSession", xVar, xVar3);
        E = new z("NetworkProtosPerSession", xVar, xVar3);
        F = new z("NetworkHttpPerSession", xVar, xVar3);
        G = new z("NetworkSentBytesPerSecondDuringSession", xVar, xVar3);
        H = new z("NetworkReceivedBytesPerSecondDuringSession", xVar, xVar3);
        new z("NetworkGrpcMetadataBytes", xVar, 10, 2025);
        I = new z("TotalRequestSizeBytesCompressed", xVar, 10, 2025);
        J = new z("TotalResponseSizeBytesCompressed", xVar, 10, 2025);
        new z("GmsComplianceFailureDuration", xVar, 10, 2025);
        new z("GmsComplianceSuccessDuration", xVar, 10, 2025);
        K = new y("ClientParametersAccountCapabilityMissingInHeterodyne", xVar, 10, 2025);
        L = new y("ClientParametersAccountCapabilityMissingInAppSpecificProperties", xVar, 10, 2025);
        M = new y("ClientParametersAccountCapabilityPresentInBoth", xVar, 10, 2025);
        new z("EomTransitionMinutes", xVar, 5, 2027);
        new z("PhenotypeServerTokenSizeBytes", xVar, 10, 2025);
    }
}
