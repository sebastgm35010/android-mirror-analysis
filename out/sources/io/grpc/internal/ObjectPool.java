package io.grpc.internal;

import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes7.dex */
@ThreadSafe
public interface ObjectPool<T> {
    T getObject();

    T returnObject(Object obj);
}
