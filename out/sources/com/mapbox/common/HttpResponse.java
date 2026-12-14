package com.mapbox.common;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class HttpResponse implements Serializable {

    @NonNull
    private final HttpRequest request;

    @NonNull
    private final Expected<HttpRequestError, HttpResponseData> result;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public HttpResponse(@NonNull HttpRequest httpRequest, @NonNull Expected<HttpRequestError, HttpResponseData> expected) {
        this.request = httpRequest;
        this.result = expected;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        HttpResponse httpResponse = (HttpResponse) obj;
        return Objects.equals(this.request, httpResponse.request) && Objects.equals(this.result, httpResponse.result);
    }

    @NonNull
    public HttpRequest getRequest() {
        return this.request;
    }

    @NonNull
    public Expected<HttpRequestError, HttpResponseData> getResult() {
        return this.result;
    }

    public int hashCode() {
        return Objects.hash(this.request, this.result);
    }

    public String toString() {
        return "[request: " + RecordUtils.fieldToString(this.request) + ", result: " + RecordUtils.fieldToString(this.result) + "]";
    }
}
