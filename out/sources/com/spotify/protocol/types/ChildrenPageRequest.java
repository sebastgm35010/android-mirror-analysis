package com.spotify.protocol.types;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.annotations.SerializedName;
import com.mapbox.maps.MapboxMap;

/* JADX INFO: loaded from: classes7.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ChildrenPageRequest implements Item {

    @SerializedName(MapboxMap.QFE_LIMIT)
    @JsonProperty(MapboxMap.QFE_LIMIT)
    public final int limit;

    @SerializedName("offset")
    @JsonProperty("offset")
    public final int offset;

    @SerializedName("parent_id")
    @JsonProperty("parent_id")
    public final String parentId;

    private ChildrenPageRequest() {
        this(null, 0, 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChildrenPageRequest)) {
            return false;
        }
        ChildrenPageRequest childrenPageRequest = (ChildrenPageRequest) obj;
        if (this.limit != childrenPageRequest.limit || this.offset != childrenPageRequest.offset) {
            return false;
        }
        String str = this.parentId;
        String str2 = childrenPageRequest.parentId;
        if (str != null) {
            return str.equals(str2);
        }
        return str2 == null;
    }

    public int hashCode() {
        String str = this.parentId;
        return ((((str != null ? str.hashCode() : 0) * 31) + this.limit) * 31) + this.offset;
    }

    public String toString() {
        return "ChildrenPageRequest{parentId='" + this.parentId + "', limit=" + this.limit + ", offset=" + this.offset + '}';
    }

    public ChildrenPageRequest(String str, int i7, int i8) {
        this.parentId = str;
        this.limit = i7;
        this.offset = i8;
    }
}
