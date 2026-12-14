package com.spotify.protocol.types;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.annotations.SerializedName;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.mapbox.maps.MapboxMap;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ListItems implements Item {

    @SerializedName("items")
    @JsonProperty("items")
    public final ListItem[] items;

    @SerializedName(MapboxMap.QFE_LIMIT)
    @JsonProperty(MapboxMap.QFE_LIMIT)
    public final int limit;

    @SerializedName("offset")
    @JsonProperty("offset")
    public final int offset;

    @SerializedName(FileDownloadModel.TOTAL)
    @JsonProperty(FileDownloadModel.TOTAL)
    public final int total;

    private ListItems() {
        this(0, 0, 0, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ListItems)) {
            return false;
        }
        ListItems listItems = (ListItems) obj;
        if (this.limit == listItems.limit && this.offset == listItems.offset && this.total == listItems.total) {
            return Arrays.equals(this.items, listItems.items);
        }
        return false;
    }

    public int hashCode() {
        return (((((this.limit * 31) + this.offset) * 31) + this.total) * 31) + Arrays.hashCode(this.items);
    }

    public String toString() {
        return "ListItems{limit=" + this.limit + ", offset=" + this.offset + ", total=" + this.total + ", items=" + Arrays.toString(this.items) + '}';
    }

    public ListItems(int i7, int i8, int i9, ListItem[] listItemArr) {
        this.limit = i7;
        this.offset = i8;
        this.total = i9;
        this.items = listItemArr;
    }
}
