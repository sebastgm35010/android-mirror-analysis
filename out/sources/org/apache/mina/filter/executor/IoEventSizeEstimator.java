package org.apache.mina.filter.executor;

import org.apache.mina.core.session.IoEvent;

/* JADX INFO: loaded from: classes8.dex */
public interface IoEventSizeEstimator {
    int estimateSize(IoEvent ioEvent);
}
