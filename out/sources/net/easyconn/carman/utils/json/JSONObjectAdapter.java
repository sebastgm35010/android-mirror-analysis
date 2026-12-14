package net.easyconn.carman.utils.json;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class JSONObjectAdapter extends TypeAdapter<JSONObject> {

    /* JADX INFO: renamed from: net.easyconn.carman.utils.json.JSONObjectAdapter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$gson$stream$JsonToken;

        static {
            int[] iArr = new int[JsonToken.values().length];
            $SwitchMap$com$google$gson$stream$JsonToken = iArr;
            try {
                iArr[JsonToken.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.END_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.END_OBJECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.NAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.NUMBER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.BOOLEAN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.NULL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$gson$stream$JsonToken[JsonToken.END_DOCUMENT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    private JSONArray readArray(JsonReader jsonReader) throws JSONException, IOException {
        JSONArray jSONArray = new JSONArray();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            switch (AnonymousClass1.$SwitchMap$com$google$gson$stream$JsonToken[jsonReader.peek().ordinal()]) {
                case 1:
                    jSONArray.put(readArray(jsonReader));
                    break;
                case 2:
                    jsonReader.endArray();
                    break;
                case 3:
                    jSONArray.put(readObject(jsonReader));
                    break;
                case 4:
                    jsonReader.endObject();
                    return jSONArray;
                case 5:
                    jsonReader.nextName();
                    break;
                case 6:
                    jSONArray.put(jsonReader.nextString());
                    break;
                case 7:
                    jSONArray.put(jsonReader.nextDouble());
                    break;
                case 8:
                    jSONArray.put(jsonReader.nextBoolean());
                    break;
                case 9:
                    jSONArray.put((Object) null);
                    break;
            }
        }
        jsonReader.endArray();
        return jSONArray;
    }

    private JSONObject readObject(JsonReader jsonReader) throws JSONException, IOException {
        JSONObject jSONObject = new JSONObject();
        jsonReader.beginObject();
        String strNextName = null;
        while (jsonReader.hasNext()) {
            switch (AnonymousClass1.$SwitchMap$com$google$gson$stream$JsonToken[jsonReader.peek().ordinal()]) {
                case 1:
                    jSONObject.put(strNextName, readArray(jsonReader));
                    break;
                case 2:
                    jsonReader.endArray();
                    break;
                case 3:
                    jSONObject.put(strNextName, readObject(jsonReader));
                    break;
                case 4:
                    jsonReader.endObject();
                    return jSONObject;
                case 5:
                    strNextName = jsonReader.nextName();
                    break;
                case 6:
                    jSONObject.put(strNextName, jsonReader.nextString());
                    break;
                case 7:
                    jSONObject.put(strNextName, jsonReader.nextDouble());
                    break;
                case 8:
                    jSONObject.put(strNextName, jsonReader.nextBoolean());
                    break;
                case 9:
                    jSONObject.put(strNextName, (Object) null);
                    break;
            }
        }
        jsonReader.endObject();
        return jSONObject;
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read, reason: avoid collision after fix types in other method */
    public JSONObject read2(JsonReader jsonReader) throws IOException {
        try {
            return readObject(jsonReader);
        } catch (JSONException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    @Override // com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, JSONObject jSONObject) throws IOException {
        try {
            jsonWriter.jsonValue(jSONObject.toString());
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }
}
