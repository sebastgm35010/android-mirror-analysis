package com.google.android.libraries.navigation.internal.zi;

import io.grpc.internal.GrpcUtil;

/* JADX INFO: loaded from: classes4.dex */
public abstract class n {
    public static n d(String str) {
        return new c(str, GrpcUtil.DEFAULT_PORT_SSL, GrpcUtil.DEFAULT_PORT_SSL);
    }

    public abstract int a();

    public abstract int b();

    public abstract String c();
}
