package com.spotify.protocol.mappers;

/* JADX INFO: loaded from: classes7.dex */
public interface JsonMapper {
    String toJson(Object obj) throws JsonMappingException;

    JsonArray toJsonArray(String str) throws JsonMappingException;
}
