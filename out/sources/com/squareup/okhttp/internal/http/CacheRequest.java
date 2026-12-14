package com.squareup.okhttp.internal.http;

import java.io.IOException;
import okio.b0;

/* JADX INFO: loaded from: classes7.dex */
public interface CacheRequest {
    void abort();

    b0 body() throws IOException;
}
