package com.google.android.libraries.navigation.internal.aaf;

import com.google.android.gms.maps.model.FeatureType;
import com.google.android.libraries.navigation.internal.yc.lw;

/* JADX INFO: loaded from: classes4.dex */
public final class bm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final com.google.android.libraries.navigation.internal.yc.ez f6337a;

    static {
        com.google.android.libraries.navigation.internal.abd.bp bpVar = com.google.android.libraries.navigation.internal.abd.bp.ADMINISTRATIVE_AREA1;
        com.google.android.libraries.navigation.internal.abd.bp bpVar2 = com.google.android.libraries.navigation.internal.abd.bp.ADMINISTRATIVE_AREA2;
        com.google.android.libraries.navigation.internal.abd.bp bpVar3 = com.google.android.libraries.navigation.internal.abd.bp.COUNTRY;
        com.google.android.libraries.navigation.internal.abd.bp bpVar4 = com.google.android.libraries.navigation.internal.abd.bp.LOCALITY;
        com.google.android.libraries.navigation.internal.abd.bp bpVar5 = com.google.android.libraries.navigation.internal.abd.bp.POSTAL_CODE;
        com.google.android.libraries.navigation.internal.abd.bp bpVar6 = com.google.android.libraries.navigation.internal.abd.bp.SCHOOL_DISTRICT_V2;
        com.google.android.libraries.navigation.internal.yc.bo.a(FeatureType.ADMINISTRATIVE_AREA_LEVEL_1, bpVar);
        com.google.android.libraries.navigation.internal.yc.bo.a(FeatureType.ADMINISTRATIVE_AREA_LEVEL_2, bpVar2);
        com.google.android.libraries.navigation.internal.yc.bo.a(FeatureType.COUNTRY, bpVar3);
        com.google.android.libraries.navigation.internal.yc.bo.a(FeatureType.LOCALITY, bpVar4);
        com.google.android.libraries.navigation.internal.yc.bo.a(FeatureType.POSTAL_CODE, bpVar5);
        com.google.android.libraries.navigation.internal.yc.bo.a(FeatureType.SCHOOL_DISTRICT, bpVar6);
        f6337a = lw.a(6, new Object[]{FeatureType.ADMINISTRATIVE_AREA_LEVEL_1, bpVar, FeatureType.ADMINISTRATIVE_AREA_LEVEL_2, bpVar2, FeatureType.COUNTRY, bpVar3, FeatureType.LOCALITY, bpVar4, FeatureType.POSTAL_CODE, bpVar5, FeatureType.SCHOOL_DISTRICT, bpVar6});
    }
}
