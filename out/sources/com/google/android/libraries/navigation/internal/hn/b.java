package com.google.android.libraries.navigation.internal.hn;

import com.google.android.libraries.navigation.internal.yc.ez;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ez f26019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ez f26020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ez f26021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ez f26022d;

    static {
        com.google.android.libraries.navigation.internal.ke.a aVar = com.google.android.libraries.navigation.internal.ke.a.PRIMARY_MAP;
        com.google.android.libraries.navigation.internal.ke.a aVar2 = com.google.android.libraries.navigation.internal.ke.a.AUXILIARY_CLUSTER_MAP;
        f26019a = ez.l(aVar, "First map tile has rendered", aVar2, "First map tile has rendered AUXILIARY_CLUSTER_MAP");
        f26020b = ez.l(aVar, "Map view settled", aVar2, "Map view settled AUXILIARY_CLUSTER_MAP");
        f26021c = ez.l(aVar, "Full viewport displayed", aVar2, "Full viewport displayed AUXILIARY_CLUSTER_MAP");
        f26022d = ez.l(aVar, "All labels placed after map view settled", aVar2, "All labels placed after map view settled AUXILIARY_CLUSTER_MAP");
    }
}
