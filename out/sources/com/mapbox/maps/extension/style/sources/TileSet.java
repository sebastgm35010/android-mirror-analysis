package com.mapbox.maps.extension.style.sources;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.extension.style.sources.generated.Encoding;
import com.mapbox.maps.extension.style.sources.generated.Scheme;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003`\u0004:\u0002\b\tB\u000f\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/mapbox/maps/extension/style/sources/TileSet;", "Ljava/util/HashMap;", "", "Lcom/mapbox/bindgen/Value;", "Lkotlin/collections/HashMap;", "builder", "Lcom/mapbox/maps/extension/style/sources/TileSet$Builder;", "(Lcom/mapbox/maps/extension/style/sources/TileSet$Builder;)V", "Builder", "RasterDemBuilder", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TileSet extends HashMap<String, Value> {

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0003J\u0016\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0005J\u0006\u0010\u0015\u001a\u00020\u0016J\u0014\u0010\u0017\u001a\u00020\u00002\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0005J\u0014\u0010\u0018\u001a\u00020\u00002\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005J\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0003J\u0014\u0010\u001a\u001a\u00020\u00002\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005J\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0003J\u0010\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u001dJ\u0010\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u001dJ\u000e\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0003J\u000e\u0010 \u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020!J\u000e\u0010\"\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0003J\u0010\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u0003R0\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\bj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t`\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006$"}, d2 = {"Lcom/mapbox/maps/extension/style/sources/TileSet$Builder;", "", "tilejson", "", "tiles", "", "(Ljava/lang/String;Ljava/util/List;)V", "parameters", "Ljava/util/HashMap;", "Lcom/mapbox/bindgen/Value;", "Lkotlin/collections/HashMap;", "getParameters$extension_style_publicRelease", "()Ljava/util/HashMap;", "getTilejson", "()Ljava/lang/String;", "getTiles", "()Ljava/util/List;", "attribution", EasyDriveProp.VALUE, "bounds", "", "build", "Lcom/mapbox/maps/extension/style/sources/TileSet;", TtmlNode.CENTER, "data", "description", "grids", "legend", "maxZoom", "", "minZoom", "name", "scheme", "Lcom/mapbox/maps/extension/style/sources/generated/Scheme;", "template", WiseOpenHianalyticsData.UNION_VERSION, "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static class Builder {

        @NotNull
        private final HashMap<String, Value> parameters;

        @NotNull
        private final String tilejson;

        @NotNull
        private final List<String> tiles;

        public Builder(@NotNull String tilejson, @NotNull List<String> tiles) {
            Intrinsics.j(tilejson, "tilejson");
            Intrinsics.j(tiles, "tiles");
            this.tilejson = tilejson;
            this.tiles = tiles;
            HashMap<String, Value> map = new HashMap<>();
            this.parameters = map;
            map.put("tilejson", new Value(tilejson));
            List<String> list = tiles;
            ArrayList arrayList = new ArrayList(g.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new Value((String) it.next()));
            }
            map.put("tiles", new Value((List<Value>) arrayList));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Builder bounds$default(Builder builder, List list, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bounds");
            }
            if ((i7 & 1) != 0) {
                list = f.n(Double.valueOf(-180.0d), Double.valueOf(-90.0d), Double.valueOf(180.0d), Double.valueOf(90.0d));
            }
            return builder.bounds(list);
        }

        public static /* synthetic */ Builder maxZoom$default(Builder builder, int i7, int i8, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: maxZoom");
            }
            if ((i8 & 1) != 0) {
                i7 = 30;
            }
            return builder.maxZoom(i7);
        }

        public static /* synthetic */ Builder minZoom$default(Builder builder, int i7, int i8, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: minZoom");
            }
            if ((i8 & 1) != 0) {
                i7 = 0;
            }
            return builder.minZoom(i7);
        }

        public static /* synthetic */ Builder version$default(Builder builder, String str, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: version");
            }
            if ((i7 & 1) != 0) {
                str = "1.0.0";
            }
            return builder.version(str);
        }

        @NotNull
        public final Builder attribution(@NotNull String value) {
            Intrinsics.j(value, "value");
            getParameters$extension_style_publicRelease().put("attribution", new Value(value));
            return this;
        }

        @NotNull
        public final Builder bounds(@NotNull List<Double> value) {
            Intrinsics.j(value, "value");
            HashMap<String, Value> parameters$extension_style_publicRelease = getParameters$extension_style_publicRelease();
            List<Double> list = value;
            ArrayList arrayList = new ArrayList(g.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new Value(((Number) it.next()).doubleValue()));
            }
            parameters$extension_style_publicRelease.put("bounds", new Value((List<Value>) arrayList));
            return this;
        }

        @NotNull
        public final TileSet build() {
            return new TileSet(this, null);
        }

        @NotNull
        public final Builder center(@NotNull List<Double> value) {
            Intrinsics.j(value, "value");
            HashMap<String, Value> parameters$extension_style_publicRelease = getParameters$extension_style_publicRelease();
            List<Double> list = value;
            ArrayList arrayList = new ArrayList(g.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new Value(((Number) it.next()).doubleValue()));
            }
            parameters$extension_style_publicRelease.put(TtmlNode.CENTER, new Value((List<Value>) arrayList));
            return this;
        }

        @NotNull
        public final Builder data(@NotNull List<String> value) {
            Intrinsics.j(value, "value");
            HashMap<String, Value> parameters$extension_style_publicRelease = getParameters$extension_style_publicRelease();
            List<String> list = value;
            ArrayList arrayList = new ArrayList(g.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new Value((String) it.next()));
            }
            parameters$extension_style_publicRelease.put("data", new Value((List<Value>) arrayList));
            return this;
        }

        @NotNull
        public final Builder description(@NotNull String value) {
            Intrinsics.j(value, "value");
            getParameters$extension_style_publicRelease().put("description", new Value(value));
            return this;
        }

        @NotNull
        public final HashMap<String, Value> getParameters$extension_style_publicRelease() {
            return this.parameters;
        }

        @NotNull
        public final String getTilejson() {
            return this.tilejson;
        }

        @NotNull
        public final List<String> getTiles() {
            return this.tiles;
        }

        @NotNull
        public final Builder grids(@NotNull List<String> value) {
            Intrinsics.j(value, "value");
            HashMap<String, Value> parameters$extension_style_publicRelease = getParameters$extension_style_publicRelease();
            List<String> list = value;
            ArrayList arrayList = new ArrayList(g.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new Value((String) it.next()));
            }
            parameters$extension_style_publicRelease.put("grids", new Value((List<Value>) arrayList));
            return this;
        }

        @NotNull
        public final Builder legend(@NotNull String value) {
            Intrinsics.j(value, "value");
            getParameters$extension_style_publicRelease().put("legend", new Value(value));
            return this;
        }

        @NotNull
        public final Builder maxZoom(int value) {
            getParameters$extension_style_publicRelease().put("maxzoom", new Value(value));
            return this;
        }

        @NotNull
        public final Builder minZoom(int value) {
            getParameters$extension_style_publicRelease().put("minzoom", new Value(value));
            return this;
        }

        @NotNull
        public final Builder name(@NotNull String value) {
            Intrinsics.j(value, "value");
            getParameters$extension_style_publicRelease().put("name", new Value(value));
            return this;
        }

        @NotNull
        public final Builder scheme(@NotNull Scheme value) {
            Intrinsics.j(value, "value");
            getParameters$extension_style_publicRelease().put("scheme", new Value(value.getValue()));
            return this;
        }

        @NotNull
        public final Builder template(@NotNull String value) {
            Intrinsics.j(value, "value");
            getParameters$extension_style_publicRelease().put("template", new Value(value));
            return this;
        }

        @NotNull
        public final Builder version(@NotNull String value) {
            Intrinsics.j(value, "value");
            getParameters$extension_style_publicRelease().put(WiseOpenHianalyticsData.UNION_VERSION, new Value(value));
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/mapbox/maps/extension/style/sources/TileSet$RasterDemBuilder;", "Lcom/mapbox/maps/extension/style/sources/TileSet$Builder;", "tilejson", "", "tiles", "", "(Ljava/lang/String;Ljava/util/List;)V", "encoding", EasyDriveProp.VALUE, "Lcom/mapbox/maps/extension/style/sources/generated/Encoding;", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class RasterDemBuilder extends Builder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RasterDemBuilder(@NotNull String tilejson, @NotNull List<String> tiles) {
            super(tilejson, tiles);
            Intrinsics.j(tilejson, "tilejson");
            Intrinsics.j(tiles, "tiles");
        }

        @NotNull
        public final RasterDemBuilder encoding(@NotNull Encoding value) {
            Intrinsics.j(value, "value");
            getParameters$extension_style_publicRelease().put("encoding", new Value(value.getValue()));
            return this;
        }
    }

    public /* synthetic */ TileSet(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof String) {
            return containsKey((String) obj);
        }
        return false;
    }

    public /* bridge */ boolean containsValue(Value value) {
        return super.containsValue((Object) value);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, Value>> entrySet() {
        return getEntries();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Value get(Object obj) {
        if (obj instanceof String) {
            return get((String) obj);
        }
        return null;
    }

    public /* bridge */ Set<Map.Entry<String, Value>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public final /* bridge */ Value getOrDefault(Object obj, Value value) {
        return !(obj instanceof String) ? value : getOrDefault((String) obj, value);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<Value> getValues() {
        return super.values();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Value remove(Object obj) {
        if (obj instanceof String) {
            return remove((String) obj);
        }
        return null;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<Value> values() {
        return getValues();
    }

    private TileSet(Builder builder) {
        super(builder.getParameters$extension_style_publicRelease());
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof Value) {
            return containsValue((Value) obj);
        }
        return false;
    }

    public /* bridge */ Value get(String str) {
        return (Value) super.get((Object) str);
    }

    public /* bridge */ Value getOrDefault(String str, Value value) {
        return (Value) super.getOrDefault((Object) str, value);
    }

    public /* bridge */ Value remove(String str) {
        return (Value) super.remove((Object) str);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if ((obj instanceof String) && (obj2 instanceof Value)) {
            return remove((String) obj, (Value) obj2);
        }
        return false;
    }

    public /* bridge */ boolean remove(String str, Value value) {
        return super.remove((Object) str, (Object) value);
    }
}
