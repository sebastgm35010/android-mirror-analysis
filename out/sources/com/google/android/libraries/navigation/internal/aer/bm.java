package com.google.android.libraries.navigation.internal.aer;

import io.grpc.Metadata;

/* JADX INFO: loaded from: classes4.dex */
final class bm extends bl {
    public bm(String str, boolean z6, bn bnVar) {
        super(str, z6);
        com.google.android.libraries.navigation.internal.ya.ar.i(!str.endsWith(Metadata.BINARY_HEADER_SUFFIX), "ASCII header is named %s.  Only binary headers may end with %s", str, Metadata.BINARY_HEADER_SUFFIX);
        com.google.android.libraries.navigation.internal.ya.ar.r(bnVar, "marshaller");
    }
}
