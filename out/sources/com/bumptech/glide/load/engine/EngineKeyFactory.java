package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class EngineKeyFactory {
    EngineKeyFactory() {
    }

    EngineKey buildKey(Object obj, Key key, int i7, int i8, Map<Class<?>, Transformation<?>> map, Class<?> cls, Class<?> cls2, Options options) {
        return new EngineKey(obj, key, i7, i8, map, cls, cls2, options);
    }
}
