package io.grpc.internal;

import io.grpc.Attributes;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes7.dex */
@ThreadSafe
public interface ConnectionClientTransport extends ManagedClientTransport {
    Attributes getAttributes();
}
