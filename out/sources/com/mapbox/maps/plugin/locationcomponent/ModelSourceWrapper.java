package com.mapbox.maps.plugin.locationcomponent;

import android.util.Log;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.None;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.MapboxLocationComponentException;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.StyleManagerInterface;
import com.mapbox.maps.extension.style.StyleInterface;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.g;
import kotlin.collections.t;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010J\"\u0010\u0013\u001a\u00020\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\u0006\u0010\u0016\u001a\u00020\rJ\u0018\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\rH\u0002J\u000e\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR*\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\fj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r`\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/mapbox/maps/plugin/locationcomponent/ModelSourceWrapper;", "", "sourceId", "", "url", "position", "", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getSourceId", "()Ljava/lang/String;", "sourceProperties", "Ljava/util/HashMap;", "Lcom/mapbox/bindgen/Value;", "Lkotlin/collections/HashMap;", TtmlNode.TAG_STYLE, "Lcom/mapbox/maps/StyleManagerInterface;", "bindTo", "", "setPositionAndOrientation", "lngLat", ModelSourceWrapper.ORIENTATION, "toValue", "updateProperty", "propertyName", EasyDriveProp.VALUE, "updateStyle", "Lcom/mapbox/maps/extension/style/StyleInterface;", "Companion", "plugin-locationcomponent_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ModelSourceWrapper {

    @NotNull
    public static final String DEFAULT_MODEL_NAME = "defaultModel";

    @NotNull
    public static final String MODELS = "models";

    @NotNull
    public static final String ORIENTATION = "orientation";

    @NotNull
    public static final String POSITION = "position";

    @NotNull
    private static final String TAG = "Mbgl-ModelSourceWrapper";

    @NotNull
    public static final String TYPE = "model";

    @NotNull
    public static final String URL = "uri";

    @NotNull
    private final String sourceId;

    @NotNull
    private HashMap<String, Value> sourceProperties;

    @Nullable
    private StyleManagerInterface style;

    @NotNull
    private String url;

    public ModelSourceWrapper(@NotNull String sourceId, @NotNull String url, @NotNull List<Double> position) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(url, "url");
        Intrinsics.j(position, "position");
        this.sourceId = sourceId;
        this.url = url;
        this.sourceProperties = new HashMap<>();
        HashMap map = new HashMap();
        map.put(URL, new Value(this.url));
        List<Double> list = position;
        ArrayList arrayList = new ArrayList(g.v(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new Value(((Number) it.next()).doubleValue()));
        }
        map.put("position", new Value((List<Value>) arrayList));
        List listN = kotlin.collections.f.n(Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d));
        ArrayList arrayList2 = new ArrayList(g.v(listN, 10));
        Iterator it2 = listN.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new Value(((Number) it2.next()).doubleValue()));
        }
        map.put(ORIENTATION, new Value((List<Value>) arrayList2));
        HashMap map2 = new HashMap();
        map2.put(DEFAULT_MODEL_NAME, new Value((HashMap<String, Value>) map));
        this.sourceProperties.put("type", new Value("model"));
        this.sourceProperties.put(MODELS, new Value((HashMap<String, Value>) map2));
    }

    private final void updateProperty(String propertyName, Value value) {
        this.sourceProperties.put(propertyName, value);
        StyleManagerInterface styleManagerInterface = this.style;
        if (styleManagerInterface == null) {
            return;
        }
        Expected<String, None> styleSourceProperty = styleManagerInterface.setStyleSourceProperty(getSourceId(), propertyName, value);
        Intrinsics.i(styleSourceProperty, "styleDelegate.setStyleSo…me,\n        value\n      )");
        String error = styleSourceProperty.getError();
        if (error == null) {
            return;
        }
        MapboxLogger.logE(TAG, "Set source property \"" + propertyName + "\" failed:\nError: " + error + "\nValue set: " + value);
    }

    public final void bindTo(@NotNull StyleManagerInterface style) {
        Intrinsics.j(style, "style");
        this.style = style;
        Expected<String, None> expectedAddStyleSource = style.addStyleSource(this.sourceId, toValue());
        Intrinsics.i(expectedAddStyleSource, "style.addStyleSource(sourceId, toValue())");
        String error = expectedAddStyleSource.getError();
        if (error == null) {
            return;
        }
        Log.e(TAG, this.sourceProperties.toString());
        throw new MapboxLocationComponentException(Intrinsics.s("Add source failed: ", error));
    }

    @NotNull
    public final String getSourceId() {
        return this.sourceId;
    }

    public final void setPositionAndOrientation(@NotNull List<Double> lngLat, @NotNull List<Double> orientation) {
        Intrinsics.j(lngLat, "lngLat");
        Intrinsics.j(orientation, "orientation");
        Pair[] pairArr = new Pair[3];
        List<Double> list = lngLat;
        ArrayList arrayList = new ArrayList(g.v(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new Value(((Number) it.next()).doubleValue()));
        }
        pairArr[0] = TuplesKt.a("position", new Value((List<Value>) arrayList));
        List<Double> list2 = orientation;
        ArrayList arrayList2 = new ArrayList(g.v(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new Value(((Number) it2.next()).doubleValue()));
        }
        pairArr[1] = TuplesKt.a(ORIENTATION, new Value((List<Value>) arrayList2));
        pairArr[2] = TuplesKt.a(URL, new Value(this.url));
        updateProperty(MODELS, new Value((HashMap<String, Value>) t.k(TuplesKt.a(DEFAULT_MODEL_NAME, new Value((HashMap<String, Value>) t.k(pairArr))))));
    }

    @NotNull
    public final Value toValue() {
        return new Value(this.sourceProperties);
    }

    public final void updateStyle(@NotNull StyleInterface style) {
        Intrinsics.j(style, "style");
        this.style = style;
    }
}
