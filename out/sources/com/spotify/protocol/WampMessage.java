package com.spotify.protocol;

import com.spotify.protocol.mappers.JsonArray;
import com.spotify.protocol.mappers.JsonObject;

/* JADX INFO: loaded from: classes7.dex */
public class WampMessage {
    private final JsonArray mJsonArray;

    public WampMessage(JsonArray jsonArray) {
        this.mJsonArray = jsonArray;
    }

    public int getAction() {
        return this.mJsonArray.getIntAt(0);
    }

    public int getIntAt(int i7) {
        return this.mJsonArray.getIntAt(i7);
    }

    public JsonObject getObjectAt(int i7) {
        return this.mJsonArray.getObjectAt(i7);
    }

    public String getStringAt(int i7) {
        return this.mJsonArray.getStringAt(i7);
    }
}
