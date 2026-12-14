package com.mapbox.bindgen;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class Value {

    @Nullable
    private Object contents;

    private Value(@Nullable Object obj) {
        this.contents = obj;
    }

    private void buildJson(JsonWriter jsonWriter) throws IOException {
        Object obj = this.contents;
        if (obj == null) {
            jsonWriter.nullValue();
            return;
        }
        if (obj instanceof Double) {
            jsonWriter.value(((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Long) {
            jsonWriter.value(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Boolean) {
            jsonWriter.value(((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof String) {
            jsonWriter.value((String) obj);
            return;
        }
        if (obj instanceof List) {
            jsonWriter.beginArray();
            Iterator it = ((List) this.contents).iterator();
            while (it.hasNext()) {
                ((Value) it.next()).buildJson(jsonWriter);
            }
            jsonWriter.endArray();
            return;
        }
        if (!(obj instanceof HashMap)) {
            throw new RuntimeException("Unhandled value type");
        }
        jsonWriter.beginObject();
        for (Map.Entry entry : ((HashMap) this.contents).entrySet()) {
            jsonWriter.name((String) entry.getKey());
            ((Value) entry.getValue()).buildJson(jsonWriter);
        }
        jsonWriter.endObject();
    }

    @NonNull
    private static Value buildValueFromTree(@NonNull JsonElement jsonElement) {
        if (jsonElement.isJsonNull()) {
            return nullValue();
        }
        if (jsonElement.isJsonPrimitive()) {
            JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
            if (asJsonPrimitive.isNumber()) {
                return asJsonPrimitive.getAsString().indexOf(46) > -1 ? valueOf(asJsonPrimitive.getAsDouble()) : valueOf(asJsonPrimitive.getAsLong());
            }
            return asJsonPrimitive.isString() ? valueOf(asJsonPrimitive.getAsString()) : valueOf(asJsonPrimitive.getAsBoolean());
        }
        if (jsonElement.isJsonArray()) {
            JsonArray asJsonArray = jsonElement.getAsJsonArray();
            ArrayList arrayList = new ArrayList(asJsonArray.size());
            Iterator<JsonElement> it = asJsonArray.iterator();
            while (it.hasNext()) {
                arrayList.add(buildValueFromTree(it.next()));
            }
            return valueOf(arrayList);
        }
        if (!jsonElement.isJsonObject()) {
            throw new RuntimeException("Unhandled JsonElement node type");
        }
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        HashMap map = new HashMap(asJsonObject.size());
        for (Map.Entry<String, JsonElement> entry : asJsonObject.entrySet()) {
            map.put(entry.getKey(), buildValueFromTree(entry.getValue()));
        }
        return valueOf((HashMap<String, Value>) map);
    }

    @NonNull
    public static Expected<String, Value> fromJson(@NonNull String str) {
        try {
            return ExpectedFactory.createValue(fromJsonHelper(str));
        } catch (JsonSyntaxException e7) {
            return ExpectedFactory.createError(e7.getMessage());
        }
    }

    @NonNull
    private static Value fromJsonHelper(@NonNull String str) throws JsonSyntaxException {
        return buildValueFromTree(JsonParser.parseString(str));
    }

    @NonNull
    public static Value nullValue() {
        return new Value();
    }

    @NonNull
    public static Value valueOf(double d7) {
        return new Value(Double.valueOf(d7));
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof Value) {
            Object obj2 = this.contents;
            if (obj2 == null && ((Value) obj).contents == null) {
                return true;
            }
            if (obj2 == null) {
                return false;
            }
            Value value = (Value) obj;
            if (value.contents == null) {
                return false;
            }
            if (obj2.getClass().isAssignableFrom(value.contents.getClass())) {
                return this.contents.equals(value.contents);
            }
        }
        return this.contents.equals(obj);
    }

    @Nullable
    public Object getContents() {
        return this.contents;
    }

    public int hashCode() {
        Object obj = this.contents;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    @NonNull
    public String toJson() {
        StringWriter stringWriter = new StringWriter();
        try {
            JsonWriter jsonWriter = new JsonWriter(stringWriter);
            try {
                buildJson(jsonWriter);
                jsonWriter.close();
            } catch (Throwable th) {
                try {
                    jsonWriter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        return stringWriter.toString();
    }

    public String toString() {
        Object obj = this.contents;
        return obj == null ? "" : obj.toString();
    }

    @NonNull
    public static Value valueOf(long j7) {
        return new Value(Long.valueOf(j7));
    }

    public Value(double d7) {
        this.contents = Double.valueOf(d7);
    }

    @NonNull
    public static Value valueOf(boolean z6) {
        return new Value(Boolean.valueOf(z6));
    }

    @NonNull
    public static Value valueOf(@NonNull String str) {
        return new Value(str);
    }

    public Value(long j7) {
        this.contents = Long.valueOf(j7);
    }

    @NonNull
    public static Value valueOf(@NonNull List<Value> list) {
        return new Value(list);
    }

    @NonNull
    public static Value valueOf(@NonNull HashMap<String, Value> map) {
        return new Value(map);
    }

    public Value(boolean z6) {
        this.contents = Boolean.valueOf(z6);
    }

    public Value(@NonNull String str) {
        this.contents = str;
    }

    public Value(@NonNull List<Value> list) {
        this.contents = list;
    }

    public Value(@NonNull HashMap<String, Value> map) {
        this.contents = map;
    }

    private Value() {
        this.contents = null;
    }
}
