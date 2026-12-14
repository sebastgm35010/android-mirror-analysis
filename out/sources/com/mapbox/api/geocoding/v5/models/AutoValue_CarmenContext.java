package com.mapbox.api.geocoding.v5.models;

import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_CarmenContext extends C$AutoValue_CarmenContext {

    static final class GsonTypeAdapter extends TypeAdapter<CarmenContext> {
        private final Gson gson;
        private volatile TypeAdapter<String> string_adapter;

        GsonTypeAdapter(Gson gson) {
            this.gson = gson;
        }

        public String toString() {
            return "TypeAdapter(CarmenContext)";
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.TypeAdapter
        /* JADX INFO: renamed from: read */
        public CarmenContext read2(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            jsonReader.beginObject();
            CarmenContext.Builder builder = CarmenContext.builder();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                } else {
                    strNextName.hashCode();
                    if (strNextName.equals("short_code")) {
                        TypeAdapter<String> adapter = this.string_adapter;
                        if (adapter == null) {
                            adapter = this.gson.getAdapter(String.class);
                            this.string_adapter = adapter;
                        }
                        builder.shortCode(adapter.read2(jsonReader));
                    } else if ("id".equals(strNextName)) {
                        TypeAdapter<String> adapter2 = this.string_adapter;
                        if (adapter2 == null) {
                            adapter2 = this.gson.getAdapter(String.class);
                            this.string_adapter = adapter2;
                        }
                        builder.id(adapter2.read2(jsonReader));
                    } else if ("text".equals(strNextName)) {
                        TypeAdapter<String> adapter3 = this.string_adapter;
                        if (adapter3 == null) {
                            adapter3 = this.gson.getAdapter(String.class);
                            this.string_adapter = adapter3;
                        }
                        builder.text(adapter3.read2(jsonReader));
                    } else if ("wikidata".equals(strNextName)) {
                        TypeAdapter<String> adapter4 = this.string_adapter;
                        if (adapter4 == null) {
                            adapter4 = this.gson.getAdapter(String.class);
                            this.string_adapter = adapter4;
                        }
                        builder.wikidata(adapter4.read2(jsonReader));
                    } else if ("category".equals(strNextName)) {
                        TypeAdapter<String> adapter5 = this.string_adapter;
                        if (adapter5 == null) {
                            adapter5 = this.gson.getAdapter(String.class);
                            this.string_adapter = adapter5;
                        }
                        builder.category(adapter5.read2(jsonReader));
                    } else if ("maki".equals(strNextName)) {
                        TypeAdapter<String> adapter6 = this.string_adapter;
                        if (adapter6 == null) {
                            adapter6 = this.gson.getAdapter(String.class);
                            this.string_adapter = adapter6;
                        }
                        builder.maki(adapter6.read2(jsonReader));
                    } else {
                        jsonReader.skipValue();
                    }
                }
            }
            jsonReader.endObject();
            return builder.build();
        }

        @Override // com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, CarmenContext carmenContext) throws IOException {
            if (carmenContext == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            jsonWriter.name("id");
            if (carmenContext.id() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter = this.string_adapter;
                if (adapter == null) {
                    adapter = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter;
                }
                adapter.write(jsonWriter, carmenContext.id());
            }
            jsonWriter.name("text");
            if (carmenContext.text() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter2 = this.string_adapter;
                if (adapter2 == null) {
                    adapter2 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter2;
                }
                adapter2.write(jsonWriter, carmenContext.text());
            }
            jsonWriter.name("short_code");
            if (carmenContext.shortCode() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter3 = this.string_adapter;
                if (adapter3 == null) {
                    adapter3 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter3;
                }
                adapter3.write(jsonWriter, carmenContext.shortCode());
            }
            jsonWriter.name("wikidata");
            if (carmenContext.wikidata() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter4 = this.string_adapter;
                if (adapter4 == null) {
                    adapter4 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter4;
                }
                adapter4.write(jsonWriter, carmenContext.wikidata());
            }
            jsonWriter.name("category");
            if (carmenContext.category() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter5 = this.string_adapter;
                if (adapter5 == null) {
                    adapter5 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter5;
                }
                adapter5.write(jsonWriter, carmenContext.category());
            }
            jsonWriter.name("maki");
            if (carmenContext.maki() == null) {
                jsonWriter.nullValue();
            } else {
                TypeAdapter<String> adapter6 = this.string_adapter;
                if (adapter6 == null) {
                    adapter6 = this.gson.getAdapter(String.class);
                    this.string_adapter = adapter6;
                }
                adapter6.write(jsonWriter, carmenContext.maki());
            }
            jsonWriter.endObject();
        }
    }

    AutoValue_CarmenContext(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        new CarmenContext(str, str2, str3, str4, str5, str6) { // from class: com.mapbox.api.geocoding.v5.models.$AutoValue_CarmenContext
            private final String category;
            private final String id;
            private final String maki;
            private final String shortCode;
            private final String text;
            private final String wikidata;

            /* JADX INFO: renamed from: com.mapbox.api.geocoding.v5.models.$AutoValue_CarmenContext$Builder */
            static class Builder extends CarmenContext.Builder {
                private String category;
                private String id;
                private String maki;
                private String shortCode;
                private String text;
                private String wikidata;

                @Override // com.mapbox.api.geocoding.v5.models.CarmenContext.Builder
                public CarmenContext build() {
                    return new AutoValue_CarmenContext(this.id, this.text, this.shortCode, this.wikidata, this.category, this.maki);
                }

                @Override // com.mapbox.api.geocoding.v5.models.CarmenContext.Builder
                public CarmenContext.Builder category(@Nullable String str) {
                    this.category = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v5.models.CarmenContext.Builder
                public CarmenContext.Builder id(@Nullable String str) {
                    this.id = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v5.models.CarmenContext.Builder
                public CarmenContext.Builder maki(@Nullable String str) {
                    this.maki = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v5.models.CarmenContext.Builder
                public CarmenContext.Builder shortCode(@Nullable String str) {
                    this.shortCode = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v5.models.CarmenContext.Builder
                public CarmenContext.Builder text(String str) {
                    this.text = str;
                    return this;
                }

                @Override // com.mapbox.api.geocoding.v5.models.CarmenContext.Builder
                public CarmenContext.Builder wikidata(@Nullable String str) {
                    this.wikidata = str;
                    return this;
                }

                Builder() {
                }

                private Builder(CarmenContext carmenContext) {
                    this.id = carmenContext.id();
                    this.text = carmenContext.text();
                    this.shortCode = carmenContext.shortCode();
                    this.wikidata = carmenContext.wikidata();
                    this.category = carmenContext.category();
                    this.maki = carmenContext.maki();
                }
            }

            {
                this.id = str;
                this.text = str2;
                this.shortCode = str3;
                this.wikidata = str4;
                this.category = str5;
                this.maki = str6;
            }

            @Override // com.mapbox.api.geocoding.v5.models.CarmenContext
            @Nullable
            public String category() {
                return this.category;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof CarmenContext)) {
                    return false;
                }
                CarmenContext carmenContext = (CarmenContext) obj;
                String str7 = this.id;
                if (str7 != null ? str7.equals(carmenContext.id()) : carmenContext.id() == null) {
                    String str8 = this.text;
                    if (str8 != null ? str8.equals(carmenContext.text()) : carmenContext.text() == null) {
                        String str9 = this.shortCode;
                        if (str9 != null ? str9.equals(carmenContext.shortCode()) : carmenContext.shortCode() == null) {
                            String str10 = this.wikidata;
                            if (str10 != null ? str10.equals(carmenContext.wikidata()) : carmenContext.wikidata() == null) {
                                String str11 = this.category;
                                if (str11 != null ? str11.equals(carmenContext.category()) : carmenContext.category() == null) {
                                    String str12 = this.maki;
                                    if (str12 == null) {
                                        if (carmenContext.maki() == null) {
                                            return true;
                                        }
                                    } else if (str12.equals(carmenContext.maki())) {
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
                return false;
            }

            public int hashCode() {
                String str7 = this.id;
                int iHashCode = ((str7 == null ? 0 : str7.hashCode()) ^ 1000003) * 1000003;
                String str8 = this.text;
                int iHashCode2 = (iHashCode ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
                String str9 = this.shortCode;
                int iHashCode3 = (iHashCode2 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
                String str10 = this.wikidata;
                int iHashCode4 = (iHashCode3 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
                String str11 = this.category;
                int iHashCode5 = (iHashCode4 ^ (str11 == null ? 0 : str11.hashCode())) * 1000003;
                String str12 = this.maki;
                return iHashCode5 ^ (str12 != null ? str12.hashCode() : 0);
            }

            @Override // com.mapbox.api.geocoding.v5.models.CarmenContext
            @Nullable
            public String id() {
                return this.id;
            }

            @Override // com.mapbox.api.geocoding.v5.models.CarmenContext
            @Nullable
            public String maki() {
                return this.maki;
            }

            @Override // com.mapbox.api.geocoding.v5.models.CarmenContext
            @Nullable
            @SerializedName("short_code")
            public String shortCode() {
                return this.shortCode;
            }

            @Override // com.mapbox.api.geocoding.v5.models.CarmenContext
            @Nullable
            public String text() {
                return this.text;
            }

            @Override // com.mapbox.api.geocoding.v5.models.CarmenContext
            public CarmenContext.Builder toBuilder() {
                return new Builder(this);
            }

            public String toString() {
                return "CarmenContext{id=" + this.id + ", text=" + this.text + ", shortCode=" + this.shortCode + ", wikidata=" + this.wikidata + ", category=" + this.category + ", maki=" + this.maki + "}";
            }

            @Override // com.mapbox.api.geocoding.v5.models.CarmenContext
            @Nullable
            public String wikidata() {
                return this.wikidata;
            }
        };
    }
}
