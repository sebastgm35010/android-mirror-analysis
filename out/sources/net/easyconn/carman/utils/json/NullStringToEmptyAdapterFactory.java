package net.easyconn.carman.utils.json;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class NullStringToEmptyAdapterFactory implements TypeAdapterFactory {
    @Override // com.google.gson.TypeAdapterFactory
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        Class<? super T> rawType = typeToken.getRawType();
        if (rawType == String.class) {
            return new StringNullAdapter();
        }
        if (rawType == JSONObject.class) {
            return new JSONObjectAdapter();
        }
        if (rawType == Integer.class || rawType == Integer.TYPE) {
            return new IntTypeAdapter();
        }
        if (rawType == Float.class || rawType == Float.TYPE) {
            return new FloatTypeAdapter();
        }
        if (rawType == Double.class || rawType == Double.TYPE) {
            return new DoubleTypeAdapter();
        }
        return null;
    }
}
