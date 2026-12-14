package com.mapbox.bindgen;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class HashMapKeyValueExtractor {

    @NonNull
    private final Object[] keys;

    @NonNull
    private final Object[] values;

    public HashMapKeyValueExtractor(@NonNull HashMap<Object, Object> map) {
        Set<Object> setKeySet = map.keySet();
        int size = setKeySet.size();
        this.keys = new Object[size];
        this.values = new Object[size];
        int i7 = 0;
        for (Object obj : setKeySet) {
            this.keys[i7] = obj;
            this.values[i7] = map.get(obj);
            i7++;
        }
    }

    @NonNull
    public Object[] getKeys() {
        return this.keys;
    }

    @NonNull
    public Object[] getValues() {
        return this.values;
    }
}
