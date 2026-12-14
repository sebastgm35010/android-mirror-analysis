package com.squareup.okhttp.internal.http;

import com.squareup.okhttp.Headers;
import com.squareup.okhttp.MediaType;
import com.squareup.okhttp.ResponseBody;
import okio.h;

/* JADX INFO: loaded from: classes7.dex */
public final class RealResponseBody extends ResponseBody {
    private final Headers headers;
    private final h source;

    public RealResponseBody(Headers headers, h hVar) {
        this.headers = headers;
        this.source = hVar;
    }

    @Override // com.squareup.okhttp.ResponseBody
    public long contentLength() {
        return OkHeaders.contentLength(this.headers);
    }

    @Override // com.squareup.okhttp.ResponseBody
    public MediaType contentType() {
        String str = this.headers.get("Content-Type");
        if (str != null) {
            return MediaType.parse(str);
        }
        return null;
    }

    @Override // com.squareup.okhttp.ResponseBody
    public h source() {
        return this.source;
    }
}
