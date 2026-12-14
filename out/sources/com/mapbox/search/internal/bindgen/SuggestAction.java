package com.mapbox.search.internal.bindgen;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.search.core.MapboxSearchCoreInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public class SuggestAction implements Serializable {

    @Nullable
    private final byte[] body;

    @NonNull
    private final String endpoint;
    private final boolean multiRetrievable;

    @NonNull
    private final String path;

    @Nullable
    private final String query;

    static {
        BaseMapboxInitializer.init(MapboxSearchCoreInitializerImpl.class);
    }

    public SuggestAction(@NonNull String str, @NonNull String str2, @Nullable String str3, @Nullable byte[] bArr, boolean z6) {
        this.endpoint = str;
        this.path = str2;
        this.query = str3;
        this.body = bArr;
        this.multiRetrievable = z6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SuggestAction suggestAction = (SuggestAction) obj;
        return Objects.equals(this.endpoint, suggestAction.endpoint) && Objects.equals(this.path, suggestAction.path) && Objects.equals(this.query, suggestAction.query) && Objects.equals(this.body, suggestAction.body) && this.multiRetrievable == suggestAction.multiRetrievable;
    }

    @Nullable
    public byte[] getBody() {
        return this.body;
    }

    @NonNull
    public String getEndpoint() {
        return this.endpoint;
    }

    public boolean getMultiRetrievable() {
        return this.multiRetrievable;
    }

    @NonNull
    public String getPath() {
        return this.path;
    }

    @Nullable
    public String getQuery() {
        return this.query;
    }

    public int hashCode() {
        return Objects.hash(this.endpoint, this.path, this.query, this.body, Boolean.valueOf(this.multiRetrievable));
    }

    public String toString() {
        return "[endpoint: " + RecordUtils.fieldToString(this.endpoint) + ", path: " + RecordUtils.fieldToString(this.path) + ", query: " + RecordUtils.fieldToString(this.query) + ", body: " + RecordUtils.fieldToString(this.body) + ", multiRetrievable: " + RecordUtils.fieldToString(Boolean.valueOf(this.multiRetrievable)) + "]";
    }
}
