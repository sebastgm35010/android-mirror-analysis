package io.grpc.internal;

import javax.annotation.Nullable;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes7.dex */
@ThreadSafe
interface TransportProvider {
    @Nullable
    ClientTransport obtainActiveTransport();
}
