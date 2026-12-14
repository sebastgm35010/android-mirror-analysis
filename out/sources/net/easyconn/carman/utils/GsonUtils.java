package net.easyconn.carman.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.easyconn.carman.utils.json.NullStringToEmptyAdapterFactory;

/* JADX INFO: loaded from: classes8.dex */
public class GsonUtils {
    private static Gson gson;

    public static synchronized <T> T fromJson(String str, Class<T> cls) {
        getGson();
        return (T) gson.fromJson(str, (Class) cls);
    }

    public static synchronized void getGson() {
        if (gson == null) {
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.serializeNulls();
            gsonBuilder.registerTypeAdapterFactory(new NullStringToEmptyAdapterFactory());
            gson = gsonBuilder.create();
        }
    }

    public static synchronized String getStringValue(String str, String str2) {
        return new JsonParser().parse(str).getAsJsonObject().get(str2).getAsString();
    }

    public static synchronized <T> List<T> parseArray(String str, Class<T> cls) {
        ArrayList arrayList;
        getGson();
        arrayList = new ArrayList();
        if (str != null && str.length() > 0) {
            Iterator<JsonElement> it = parseStringAsJsonArray(str).iterator();
            while (it.hasNext()) {
                arrayList.add(gson.fromJson(it.next(), (Class) cls));
            }
        }
        return arrayList;
    }

    public static synchronized <K, V> Map<K, V> parseMap(String str) {
        getGson();
        return (Map) gson.fromJson(str, new TypeToken<Map<K, V>>() { // from class: net.easyconn.carman.utils.GsonUtils.2
        }.getType());
    }

    public static synchronized JsonArray parseStringAsJsonArray(String str) {
        JsonElement string;
        try {
            string = JsonParser.parseString(str);
        } catch (Throwable th) {
            throw th;
        }
        return string.isJsonArray() ? string.getAsJsonArray() : new JsonArray();
    }

    public static synchronized String toJson(Object obj) {
        getGson();
        return gson.toJson(obj);
    }

    public static synchronized <T> T fromJson(String str, Type type) {
        getGson();
        return (T) gson.fromJson(str, type);
    }

    public static synchronized <T> T fromJson(JsonElement jsonElement, Class<T> cls) {
        getGson();
        return (T) gson.fromJson(jsonElement, (Class) cls);
    }

    public static synchronized <T> List<T> parseArray(String str) {
        getGson();
        return (List) gson.fromJson(str, new TypeToken<List<T>>() { // from class: net.easyconn.carman.utils.GsonUtils.1
        }.getType());
    }

    public static synchronized <T> List<T> parseArray(String str, Type type) {
        ArrayList arrayList;
        getGson();
        arrayList = new ArrayList();
        if (str != null && str.length() > 0) {
            Iterator<JsonElement> it = parseStringAsJsonArray(str).iterator();
            while (it.hasNext()) {
                arrayList.add(gson.fromJson(it.next(), type));
            }
        }
        return arrayList;
    }
}
