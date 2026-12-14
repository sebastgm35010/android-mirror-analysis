package com.google.android.libraries.navigation.internal.na;

import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ya.bw;
import com.mapbox.api.directions.v5.DirectionsCriteria;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final br f29183a = bw.a(new br() { // from class: com.google.android.libraries.navigation.internal.na.c
        @Override // com.google.android.libraries.navigation.internal.ya.br
        public final Object a() {
            System.setProperty("GRPC_EXPERIMENTAL_XDS_DUALSTACK_ENDPOINTS", DirectionsCriteria.OVERVIEW_FALSE);
            return null;
        }
    });
}
