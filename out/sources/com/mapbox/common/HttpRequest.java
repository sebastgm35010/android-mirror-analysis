package com.mapbox.common;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class HttpRequest implements Serializable {

    @Nullable
    private final byte[] body;

    @NonNull
    private HashMap<String, String> headers;
    private final boolean keepCompression;

    @NonNull
    private HttpMethod method;

    @NonNull
    private final NetworkRestriction networkRestriction;
    private final long timeout;

    @NonNull
    private final UAComponents uaComponents;

    @NonNull
    private final String url;

    public static final class Builder {

        @Nullable
        private byte[] body;

        @NonNull
        private HashMap<String, String> headers;

        @NonNull
        private UAComponents uaComponents;

        @NonNull
        private String url;

        @NonNull
        private HttpMethod method = HttpMethod.GET;
        private boolean keepCompression = false;
        private long timeout = 0;

        @NonNull
        private NetworkRestriction networkRestriction = NetworkRestriction.NONE;

        public Builder body(@Nullable byte[] bArr) {
            this.body = bArr;
            return this;
        }

        public HttpRequest build() {
            if (this.method == null) {
                throw new NullPointerException("method shouldn't be null");
            }
            if (this.url == null) {
                throw new NullPointerException("url shouldn't be null");
            }
            if (this.headers == null) {
                throw new NullPointerException("headers shouldn't be null");
            }
            if (this.networkRestriction == null) {
                throw new NullPointerException("networkRestriction shouldn't be null");
            }
            if (this.uaComponents != null) {
                return new HttpRequest(this.method, this.url, this.headers, this.keepCompression, this.timeout, this.networkRestriction, this.uaComponents, this.body);
            }
            throw new NullPointerException("uaComponents shouldn't be null");
        }

        public Builder headers(@NonNull HashMap<String, String> map) {
            this.headers = map;
            return this;
        }

        public Builder keepCompression(boolean z6) {
            this.keepCompression = z6;
            return this;
        }

        public Builder method(@NonNull HttpMethod httpMethod) {
            this.method = httpMethod;
            return this;
        }

        public Builder networkRestriction(@NonNull NetworkRestriction networkRestriction) {
            this.networkRestriction = networkRestriction;
            return this;
        }

        public Builder timeout(long j7) {
            this.timeout = j7;
            return this;
        }

        public Builder uaComponents(@NonNull UAComponents uAComponents) {
            this.uaComponents = uAComponents;
            return this;
        }

        public Builder url(@NonNull String str) {
            this.url = str;
            return this;
        }
    }

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        HttpRequest httpRequest = (HttpRequest) obj;
        return Objects.equals(this.method, httpRequest.method) && Objects.equals(this.url, httpRequest.url) && Objects.equals(this.headers, httpRequest.headers) && this.keepCompression == httpRequest.keepCompression && this.timeout == httpRequest.timeout && Objects.equals(this.networkRestriction, httpRequest.networkRestriction) && Objects.equals(this.uaComponents, httpRequest.uaComponents) && Objects.equals(this.body, httpRequest.body);
    }

    @Nullable
    public byte[] getBody() {
        return this.body;
    }

    @NonNull
    public HashMap<String, String> getHeaders() {
        return this.headers;
    }

    public boolean getKeepCompression() {
        return this.keepCompression;
    }

    @NonNull
    public HttpMethod getMethod() {
        return this.method;
    }

    @NonNull
    public NetworkRestriction getNetworkRestriction() {
        return this.networkRestriction;
    }

    public long getTimeout() {
        return this.timeout;
    }

    @NonNull
    public UAComponents getUaComponents() {
        return this.uaComponents;
    }

    @NonNull
    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Objects.hash(this.method, this.url, this.headers, Boolean.valueOf(this.keepCompression), Long.valueOf(this.timeout), this.networkRestriction, this.uaComponents, this.body);
    }

    public void setHeaders(@NonNull HashMap<String, String> map) {
        this.headers = map;
    }

    public void setMethod(@NonNull HttpMethod httpMethod) {
        this.method = httpMethod;
    }

    public Builder toBuilder() {
        return new Builder().method(this.method).url(this.url).headers(this.headers).keepCompression(this.keepCompression).timeout(this.timeout).networkRestriction(this.networkRestriction).uaComponents(this.uaComponents).body(this.body);
    }

    public String toString() {
        return "[method: " + RecordUtils.fieldToString(this.method) + ", url: " + RecordUtils.fieldToString(this.url) + ", headers: " + RecordUtils.fieldToString(this.headers) + ", keepCompression: " + RecordUtils.fieldToString(Boolean.valueOf(this.keepCompression)) + ", timeout: " + RecordUtils.fieldToString(Long.valueOf(this.timeout)) + ", networkRestriction: " + RecordUtils.fieldToString(this.networkRestriction) + ", uaComponents: " + RecordUtils.fieldToString(this.uaComponents) + ", body: " + RecordUtils.fieldToString(this.body) + "]";
    }

    private HttpRequest(@NonNull HttpMethod httpMethod, @NonNull String str, @NonNull HashMap<String, String> map, boolean z6, long j7, @NonNull NetworkRestriction networkRestriction, @NonNull UAComponents uAComponents, @Nullable byte[] bArr) {
        this.method = httpMethod;
        this.url = str;
        this.headers = map;
        this.keepCompression = z6;
        this.timeout = j7;
        this.networkRestriction = networkRestriction;
        this.uaComponents = uAComponents;
        this.body = bArr;
    }

    private HttpRequest(@NonNull String str, @NonNull HashMap<String, String> map, @NonNull UAComponents uAComponents, @Nullable byte[] bArr) {
        this.url = str;
        this.headers = map;
        this.uaComponents = uAComponents;
        this.body = bArr;
        this.method = HttpMethod.GET;
        this.keepCompression = false;
        this.timeout = 0L;
        this.networkRestriction = NetworkRestriction.NONE;
    }
}
