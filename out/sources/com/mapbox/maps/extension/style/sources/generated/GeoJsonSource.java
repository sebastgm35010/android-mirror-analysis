package com.mapbox.maps.extension.style.sources.generated;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.GeoJson;
import com.mapbox.geojson.Geometry;
import com.mapbox.maps.GeoJSONSourceData;
import com.mapbox.maps.MapboxStyleException;
import com.mapbox.maps.StyleManager;
import com.mapbox.maps.StylePropertyValue;
import com.mapbox.maps.extension.style.StyleInterface;
import com.mapbox.maps.extension.style.expressions.generated.Expression;
import com.mapbox.maps.extension.style.layers.properties.PropertyValue;
import com.mapbox.maps.extension.style.sources.Source;
import com.mapbox.maps.extension.style.types.PromoteId;
import com.mapbox.maps.extension.style.types.SourceDsl;
import com.mapbox.maps.extension.style.utils.TypeUtils;
import com.mapbox.maps.extension.style.utils.TypeUtilsKt;
import java.util.HashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.f;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 K2\u00020\u0001:\u0002JKB\u000f\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u00107\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001e2\b\u00108\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<H\u0016J\u001c\u0010\u001f\u001a\u00020\u00002\u0006\u0010=\u001a\u00020\u00062\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u0006H\u0007J\u001c\u0010>\u001a\u00020\u00002\u0006\u0010=\u001a\u00020?2\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u0006H\u0007J\u001c\u0010@\u001a\u00020\u00002\u0006\u0010=\u001a\u00020A2\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u0006H\u0007J\u001c\u0010B\u001a\u00020\u00002\u0006\u0010=\u001a\u00020C2\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u0006H\u0007J\r\u0010D\u001a\u00020\u0006H\u0010¢\u0006\u0002\bEJ\u0010\u0010'\u001a\u00020\u00002\b\b\u0002\u0010=\u001a\u00020\nJ\u001c\u0010F\u001a\u00020:2\u0006\u0010\u001f\u001a\u00020\u00062\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u0006H\u0002J\u001c\u0010G\u001a\u00020:2\u0006\u0010H\u001a\u00020\u001e2\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u0006H\u0002J\u001c\u0010I\u001a\u00020\u00002\u0006\u0010=\u001a\u00020\u00062\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u0006H\u0007R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\t\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\fR1\u0010\u0013\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014j\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0015\u0018\u0001`\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\fR\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b \u0010\bR\u0013\u0010!\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0010R\u0013\u0010#\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b$\u0010\u0010R\u0013\u0010%\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b&\u0010\fR\u0013\u0010'\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b(\u0010\fR\u0013\u0010)\u001a\u0004\u0018\u00010*8F¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0013\u0010-\u001a\u0004\u0018\u00010.8F¢\u0006\u0006\u001a\u0004\b/\u00100R\u001b\u00101\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b3\u00104¨\u0006L"}, d2 = {"Lcom/mapbox/maps/extension/style/sources/generated/GeoJsonSource;", "Lcom/mapbox/maps/extension/style/sources/Source;", "builder", "Lcom/mapbox/maps/extension/style/sources/generated/GeoJsonSource$Builder;", "(Lcom/mapbox/maps/extension/style/sources/generated/GeoJsonSource$Builder;)V", "attribution", "", "getAttribution", "()Ljava/lang/String;", "buffer", "", "getBuffer", "()Ljava/lang/Long;", "cluster", "", "getCluster", "()Ljava/lang/Boolean;", "clusterMaxZoom", "getClusterMaxZoom", "clusterProperties", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getClusterProperties", "()Ljava/util/HashMap;", "clusterRadius", "getClusterRadius", "currentData", "currentDataId", "currentGeoJson", "Lcom/mapbox/geojson/GeoJson;", "data", "getData", "generateId", "getGenerateId", "lineMetrics", "getLineMetrics", "maxzoom", "getMaxzoom", "prefetchZoomDelta", "getPrefetchZoomDelta", "promoteId", "Lcom/mapbox/maps/extension/style/types/PromoteId;", "getPromoteId", "()Lcom/mapbox/maps/extension/style/types/PromoteId;", "tolerance", "", "getTolerance", "()Ljava/lang/Double;", "workerHandler", "Landroid/os/Handler;", "getWorkerHandler", "()Landroid/os/Handler;", "workerHandler$delegate", "Lkotlin/Lazy;", "applyGeoJsonData", "dataId", "bindTo", "", "delegate", "Lcom/mapbox/maps/extension/style/StyleInterface;", EasyDriveProp.VALUE, "feature", "Lcom/mapbox/geojson/Feature;", "featureCollection", "Lcom/mapbox/geojson/FeatureCollection;", "geometry", "Lcom/mapbox/geojson/Geometry;", "getType", "getType$extension_style_publicRelease", "setData", "setGeoJson", "geoJson", "url", "Builder", "Companion", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GeoJsonSource extends Source {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String TAG = "GeoJsonSource";

    @NotNull
    private static final HandlerThread workerThread;

    @Nullable
    private String currentData;

    @Nullable
    private String currentDataId;

    @Nullable
    private GeoJson currentGeoJson;

    /* JADX INFO: renamed from: workerHandler$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy workerHandler;

    @Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0003J\u0010\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020 J\u0010\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\"J\u000e\u0010#\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001eJ*\u0010$\u001a\u00020\u00002\"\u0010\u001c\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0013j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001`\u0015J\u0016\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020(J\u001e\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u00032\u0006\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020(J\u0010\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\u001eJ\u001c\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0007J\u001c\u0010+\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020,2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0007J\u001c\u0010-\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020.2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0007J\u0010\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\"J\u001c\u0010\f\u001a\u0002002\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0002J\u001c\u00101\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u0002022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0007J\u0010\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\"J\u0010\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\u001eJ\u0010\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\u001eJ\u000e\u00106\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u000207J\u0010\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u000209J\u001c\u0010:\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0007R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0004R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\u0004R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R8\u0010\u0012\u001a&\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00140\u0013j\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0014`\u0015X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0007R8\u0010\u0019\u001a&\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00140\u0013j\u0012\u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0014`\u0015X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017¨\u0006;"}, d2 = {"Lcom/mapbox/maps/extension/style/sources/generated/GeoJsonSource$Builder;", "", "sourceId", "", "(Ljava/lang/String;)V", "data", "getData$extension_style_publicRelease", "()Ljava/lang/String;", "setData$extension_style_publicRelease", "dataId", "getDataId$extension_style_publicRelease", "setDataId$extension_style_publicRelease", "geoJson", "Lcom/mapbox/geojson/GeoJson;", "getGeoJson$extension_style_publicRelease", "()Lcom/mapbox/geojson/GeoJson;", "setGeoJson$extension_style_publicRelease", "(Lcom/mapbox/geojson/GeoJson;)V", "properties", "Ljava/util/HashMap;", "Lcom/mapbox/maps/extension/style/layers/properties/PropertyValue;", "Lkotlin/collections/HashMap;", "getProperties$extension_style_publicRelease", "()Ljava/util/HashMap;", "getSourceId", "volatileProperties", "getVolatileProperties$extension_style_publicRelease", "attribution", EasyDriveProp.VALUE, "buffer", "", "build", "Lcom/mapbox/maps/extension/style/sources/generated/GeoJsonSource;", "cluster", "", "clusterMaxZoom", "clusterProperties", "clusterProperty", "propertyName", "mapExpr", "Lcom/mapbox/maps/extension/style/expressions/generated/Expression;", "operatorExpr", "clusterRadius", "feature", "Lcom/mapbox/geojson/Feature;", "featureCollection", "Lcom/mapbox/geojson/FeatureCollection;", "generateId", "", "geometry", "Lcom/mapbox/geojson/Geometry;", "lineMetrics", "maxzoom", "prefetchZoomDelta", "promoteId", "Lcom/mapbox/maps/extension/style/types/PromoteId;", "tolerance", "", "url", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @SourceDsl
    public static final class Builder {

        @Nullable
        private String data;

        @Nullable
        private String dataId;

        @Nullable
        private GeoJson geoJson;

        @NotNull
        private final HashMap<String, PropertyValue<?>> properties;

        @NotNull
        private final String sourceId;

        @NotNull
        private final HashMap<String, PropertyValue<?>> volatileProperties;

        public Builder(@NotNull String sourceId) {
            Intrinsics.j(sourceId, "sourceId");
            this.sourceId = sourceId;
            this.properties = new HashMap<>();
            this.volatileProperties = new HashMap<>();
        }

        public static /* synthetic */ Builder buffer$default(Builder builder, long j7, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                j7 = 128;
            }
            return builder.buffer(j7);
        }

        public static /* synthetic */ Builder cluster$default(Builder builder, boolean z6, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                z6 = false;
            }
            return builder.cluster(z6);
        }

        public static /* synthetic */ Builder clusterRadius$default(Builder builder, long j7, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                j7 = 50;
            }
            return builder.clusterRadius(j7);
        }

        public static /* synthetic */ Builder data$default(Builder builder, String str, String str2, int i7, Object obj) {
            if ((i7 & 2) != 0) {
                str2 = null;
            }
            return builder.data(str, str2);
        }

        public static /* synthetic */ Builder feature$default(Builder builder, Feature feature, String str, int i7, Object obj) {
            if ((i7 & 2) != 0) {
                str = null;
            }
            return builder.feature(feature, str);
        }

        public static /* synthetic */ Builder featureCollection$default(Builder builder, FeatureCollection featureCollection, String str, int i7, Object obj) {
            if ((i7 & 2) != 0) {
                str = null;
            }
            return builder.featureCollection(featureCollection, str);
        }

        public static /* synthetic */ Builder generateId$default(Builder builder, boolean z6, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                z6 = false;
            }
            return builder.generateId(z6);
        }

        private final void geoJson(GeoJson geoJson, String dataId) {
            this.geoJson = geoJson;
            this.dataId = dataId;
            this.data = null;
        }

        static /* synthetic */ void geoJson$default(Builder builder, GeoJson geoJson, String str, int i7, Object obj) {
            if ((i7 & 2) != 0) {
                str = null;
            }
            builder.geoJson(geoJson, str);
        }

        public static /* synthetic */ Builder geometry$default(Builder builder, Geometry geometry, String str, int i7, Object obj) {
            if ((i7 & 2) != 0) {
                str = null;
            }
            return builder.geometry(geometry, str);
        }

        public static /* synthetic */ Builder lineMetrics$default(Builder builder, boolean z6, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                z6 = false;
            }
            return builder.lineMetrics(z6);
        }

        public static /* synthetic */ Builder maxzoom$default(Builder builder, long j7, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                j7 = 18;
            }
            return builder.maxzoom(j7);
        }

        public static /* synthetic */ Builder prefetchZoomDelta$default(Builder builder, long j7, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                j7 = 4;
            }
            return builder.prefetchZoomDelta(j7);
        }

        public static /* synthetic */ Builder tolerance$default(Builder builder, double d7, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                d7 = 0.375d;
            }
            return builder.tolerance(d7);
        }

        public static /* synthetic */ Builder url$default(Builder builder, String str, String str2, int i7, Object obj) {
            if ((i7 & 2) != 0) {
                str2 = null;
            }
            return builder.url(str, str2);
        }

        @NotNull
        public final Builder attribution(@NotNull String value) {
            Intrinsics.j(value, "value");
            PropertyValue<?> propertyValue = new PropertyValue<>("attribution", TypeUtils.INSTANCE.wrapToValue(value));
            getProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            return this;
        }

        @NotNull
        public final Builder buffer(long value) {
            PropertyValue<?> propertyValue = new PropertyValue<>("buffer", TypeUtils.INSTANCE.wrapToValue(Long.valueOf(value)));
            getProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            return this;
        }

        @NotNull
        public final GeoJsonSource build() {
            PropertyValue<?> propertyValue = new PropertyValue<>("data", TypeUtils.INSTANCE.wrapToValue(""));
            this.properties.put(propertyValue.getPropertyName(), propertyValue);
            return new GeoJsonSource(this);
        }

        @NotNull
        public final Builder cluster(boolean value) {
            PropertyValue<?> propertyValue = new PropertyValue<>("cluster", TypeUtils.INSTANCE.wrapToValue(Boolean.valueOf(value)));
            getProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            return this;
        }

        @NotNull
        public final Builder clusterMaxZoom(long value) {
            PropertyValue<?> propertyValue = new PropertyValue<>("clusterMaxZoom", TypeUtils.INSTANCE.wrapToValue(Long.valueOf(value)));
            getProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            return this;
        }

        @NotNull
        public final Builder clusterProperties(@NotNull HashMap<String, Object> value) {
            Intrinsics.j(value, "value");
            PropertyValue<?> propertyValue = new PropertyValue<>("clusterProperties", TypeUtils.INSTANCE.wrapToValue(value));
            getProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            return this;
        }

        @NotNull
        public final Builder clusterProperty(@NotNull String propertyName, @NotNull Expression operatorExpr, @NotNull Expression mapExpr) {
            Value value;
            Intrinsics.j(propertyName, "propertyName");
            Intrinsics.j(operatorExpr, "operatorExpr");
            Intrinsics.j(mapExpr, "mapExpr");
            PropertyValue<?> propertyValue = getProperties$extension_style_publicRelease().get("clusterProperties");
            Object contents = (propertyValue == null || (value = propertyValue.getValue()) == null) ? null : value.getContents();
            HashMap map = contents instanceof HashMap ? (HashMap) contents : null;
            if (map == null) {
                map = new HashMap();
            }
            map.put(propertyName, new Value((List<Value>) f.n(operatorExpr, mapExpr)));
            PropertyValue<?> propertyValue2 = new PropertyValue<>("clusterProperties", TypeUtils.INSTANCE.wrapToValue(map));
            getProperties$extension_style_publicRelease().put(propertyValue2.getPropertyName(), propertyValue2);
            return this;
        }

        @NotNull
        public final Builder clusterRadius(long value) {
            PropertyValue<?> propertyValue = new PropertyValue<>("clusterRadius", TypeUtils.INSTANCE.wrapToValue(Long.valueOf(value)));
            getProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            return this;
        }

        @JvmOverloads
        @NotNull
        public final Builder data(@NotNull String value) {
            Intrinsics.j(value, "value");
            return data$default(this, value, null, 2, null);
        }

        @JvmOverloads
        @NotNull
        public final Builder feature(@NotNull Feature value) {
            Intrinsics.j(value, "value");
            return feature$default(this, value, null, 2, null);
        }

        @JvmOverloads
        @NotNull
        public final Builder featureCollection(@NotNull FeatureCollection value) {
            Intrinsics.j(value, "value");
            return featureCollection$default(this, value, null, 2, null);
        }

        @NotNull
        public final Builder generateId(boolean value) {
            PropertyValue<?> propertyValue = new PropertyValue<>("generateId", TypeUtils.INSTANCE.wrapToValue(Boolean.valueOf(value)));
            getProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            return this;
        }

        @JvmOverloads
        @NotNull
        public final Builder geometry(@NotNull Geometry value) {
            Intrinsics.j(value, "value");
            return geometry$default(this, value, null, 2, null);
        }

        @Nullable
        /* JADX INFO: renamed from: getData$extension_style_publicRelease, reason: from getter */
        public final String getData() {
            return this.data;
        }

        @Nullable
        /* JADX INFO: renamed from: getDataId$extension_style_publicRelease, reason: from getter */
        public final String getDataId() {
            return this.dataId;
        }

        @Nullable
        /* JADX INFO: renamed from: getGeoJson$extension_style_publicRelease, reason: from getter */
        public final GeoJson getGeoJson() {
            return this.geoJson;
        }

        @NotNull
        public final HashMap<String, PropertyValue<?>> getProperties$extension_style_publicRelease() {
            return this.properties;
        }

        @NotNull
        public final String getSourceId() {
            return this.sourceId;
        }

        @NotNull
        public final HashMap<String, PropertyValue<?>> getVolatileProperties$extension_style_publicRelease() {
            return this.volatileProperties;
        }

        @NotNull
        public final Builder lineMetrics(boolean value) {
            PropertyValue<?> propertyValue = new PropertyValue<>("lineMetrics", TypeUtils.INSTANCE.wrapToValue(Boolean.valueOf(value)));
            getProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            return this;
        }

        @NotNull
        public final Builder maxzoom(long value) {
            PropertyValue<?> propertyValue = new PropertyValue<>("maxzoom", TypeUtils.INSTANCE.wrapToValue(Long.valueOf(value)));
            getProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            return this;
        }

        @NotNull
        public final Builder prefetchZoomDelta(long value) {
            PropertyValue<?> propertyValue = new PropertyValue<>("prefetch-zoom-delta", TypeUtils.INSTANCE.wrapToValue(Long.valueOf(value)));
            getVolatileProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            return this;
        }

        @NotNull
        public final Builder promoteId(@NotNull PromoteId value) {
            Intrinsics.j(value, "value");
            PropertyValue<?> propertyValue = new PropertyValue<>("promoteId", value.toValue$extension_style_publicRelease());
            getProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            return this;
        }

        public final void setData$extension_style_publicRelease(@Nullable String str) {
            this.data = str;
        }

        public final void setDataId$extension_style_publicRelease(@Nullable String str) {
            this.dataId = str;
        }

        public final void setGeoJson$extension_style_publicRelease(@Nullable GeoJson geoJson) {
            this.geoJson = geoJson;
        }

        @NotNull
        public final Builder tolerance(double value) {
            PropertyValue<?> propertyValue = new PropertyValue<>("tolerance", TypeUtils.INSTANCE.wrapToValue(Double.valueOf(value)));
            getProperties$extension_style_publicRelease().put(propertyValue.getPropertyName(), propertyValue);
            return this;
        }

        @JvmOverloads
        @NotNull
        public final Builder url(@NotNull String value) {
            Intrinsics.j(value, "value");
            return url$default(this, value, null, 2, null);
        }

        @JvmOverloads
        @NotNull
        public final Builder data(@NotNull String value, @Nullable String dataId) {
            Intrinsics.j(value, "value");
            setGeoJson$extension_style_publicRelease(null);
            setData$extension_style_publicRelease(value);
            setDataId$extension_style_publicRelease(dataId);
            return this;
        }

        @JvmOverloads
        @NotNull
        public final Builder feature(@NotNull Feature value, @Nullable String dataId) {
            Intrinsics.j(value, "value");
            geoJson(value, dataId);
            return this;
        }

        @JvmOverloads
        @NotNull
        public final Builder featureCollection(@NotNull FeatureCollection value, @Nullable String dataId) {
            Intrinsics.j(value, "value");
            geoJson(value, dataId);
            return this;
        }

        @JvmOverloads
        @NotNull
        public final Builder geometry(@NotNull Geometry value, @Nullable String dataId) {
            Intrinsics.j(value, "value");
            geoJson(value, dataId);
            return this;
        }

        @JvmOverloads
        @NotNull
        public final Builder url(@NotNull String value, @Nullable String dataId) {
            Intrinsics.j(value, "value");
            data(value, dataId);
            return this;
        }

        @NotNull
        public final Builder clusterProperty(@NotNull String propertyName, @NotNull Expression mapExpr) {
            Value value;
            Intrinsics.j(propertyName, "propertyName");
            Intrinsics.j(mapExpr, "mapExpr");
            PropertyValue<?> propertyValue = getProperties$extension_style_publicRelease().get("clusterProperties");
            Object contents = (propertyValue == null || (value = propertyValue.getValue()) == null) ? null : value.getContents();
            HashMap map = contents instanceof HashMap ? (HashMap) contents : null;
            if (map == null) {
                map = new HashMap();
            }
            map.put(propertyName, mapExpr);
            PropertyValue<?> propertyValue2 = new PropertyValue<>("clusterProperties", TypeUtils.INSTANCE.wrapToValue(map));
            getProperties$extension_style_publicRelease().put(propertyValue2.getPropertyName(), propertyValue2);
            return this;
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0000¢\u0006\u0002\b&R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\t\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\bR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\fR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\fR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\bR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\bR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u00020\u001e8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u0002\u001a\u0004\b \u0010!¨\u0006'"}, d2 = {"Lcom/mapbox/maps/extension/style/sources/generated/GeoJsonSource$Companion;", "", "()V", "TAG", "", "defaultBuffer", "", "getDefaultBuffer", "()Ljava/lang/Long;", "defaultCluster", "", "getDefaultCluster", "()Ljava/lang/Boolean;", "defaultClusterMaxZoom", "getDefaultClusterMaxZoom", "defaultClusterRadius", "getDefaultClusterRadius", "defaultGenerateId", "getDefaultGenerateId", "defaultLineMetrics", "getDefaultLineMetrics", "defaultMaxzoom", "getDefaultMaxzoom", "defaultPrefetchZoomDelta", "getDefaultPrefetchZoomDelta", "defaultTolerance", "", "getDefaultTolerance", "()Ljava/lang/Double;", "workerThread", "Landroid/os/HandlerThread;", "getWorkerThread$extension_style_publicRelease$annotations", "getWorkerThread$extension_style_publicRelease", "()Landroid/os/HandlerThread;", "toGeoJsonData", "Lcom/mapbox/maps/GeoJSONSourceData;", "geoJson", "Lcom/mapbox/geojson/GeoJson;", "toGeoJsonData$extension_style_publicRelease", "extension-style_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @VisibleForTesting(otherwise = 2)
        public static /* synthetic */ void getWorkerThread$extension_style_publicRelease$annotations() {
        }

        @Nullable
        public final Long getDefaultBuffer() {
            Object objUnwrapToAny;
            StylePropertyValue styleSourcePropertyDefaultValue = StyleManager.getStyleSourcePropertyDefaultValue("geojson", "buffer");
            Intrinsics.i(styleSourcePropertyDefaultValue, "getStyleSourcePropertyDe…alue(\"geojson\", \"buffer\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourcePropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleSourcePropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            return (Long) objUnwrapToAny;
        }

        @Nullable
        public final Boolean getDefaultCluster() {
            Object objUnwrapToAny;
            StylePropertyValue styleSourcePropertyDefaultValue = StyleManager.getStyleSourcePropertyDefaultValue("geojson", "cluster");
            Intrinsics.i(styleSourcePropertyDefaultValue, "getStyleSourcePropertyDe…lue(\"geojson\", \"cluster\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourcePropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleSourcePropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            return (Boolean) objUnwrapToAny;
        }

        @Nullable
        public final Long getDefaultClusterMaxZoom() {
            Object objUnwrapToAny;
            StylePropertyValue styleSourcePropertyDefaultValue = StyleManager.getStyleSourcePropertyDefaultValue("geojson", "clusterMaxZoom");
            Intrinsics.i(styleSourcePropertyDefaultValue, "getStyleSourcePropertyDe…ojson\", \"clusterMaxZoom\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourcePropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleSourcePropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            return (Long) objUnwrapToAny;
        }

        @Nullable
        public final Long getDefaultClusterRadius() {
            Object objUnwrapToAny;
            StylePropertyValue styleSourcePropertyDefaultValue = StyleManager.getStyleSourcePropertyDefaultValue("geojson", "clusterRadius");
            Intrinsics.i(styleSourcePropertyDefaultValue, "getStyleSourcePropertyDe…eojson\", \"clusterRadius\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourcePropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleSourcePropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            return (Long) objUnwrapToAny;
        }

        @Nullable
        public final Boolean getDefaultGenerateId() {
            Object objUnwrapToAny;
            StylePropertyValue styleSourcePropertyDefaultValue = StyleManager.getStyleSourcePropertyDefaultValue("geojson", "generateId");
            Intrinsics.i(styleSourcePropertyDefaultValue, "getStyleSourcePropertyDe…(\"geojson\", \"generateId\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourcePropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleSourcePropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            return (Boolean) objUnwrapToAny;
        }

        @Nullable
        public final Boolean getDefaultLineMetrics() {
            Object objUnwrapToAny;
            StylePropertyValue styleSourcePropertyDefaultValue = StyleManager.getStyleSourcePropertyDefaultValue("geojson", "lineMetrics");
            Intrinsics.i(styleSourcePropertyDefaultValue, "getStyleSourcePropertyDe…\"geojson\", \"lineMetrics\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourcePropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleSourcePropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            return (Boolean) objUnwrapToAny;
        }

        @Nullable
        public final Long getDefaultMaxzoom() {
            Object objUnwrapToAny;
            StylePropertyValue styleSourcePropertyDefaultValue = StyleManager.getStyleSourcePropertyDefaultValue("geojson", "maxzoom");
            Intrinsics.i(styleSourcePropertyDefaultValue, "getStyleSourcePropertyDe…lue(\"geojson\", \"maxzoom\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourcePropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleSourcePropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            return (Long) objUnwrapToAny;
        }

        @Nullable
        public final Long getDefaultPrefetchZoomDelta() {
            Object objUnwrapToAny;
            StylePropertyValue styleSourcePropertyDefaultValue = StyleManager.getStyleSourcePropertyDefaultValue("geojson", "prefetch-zoom-delta");
            Intrinsics.i(styleSourcePropertyDefaultValue, "getStyleSourcePropertyDe…\", \"prefetch-zoom-delta\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourcePropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleSourcePropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            return (Long) objUnwrapToAny;
        }

        @Nullable
        public final Double getDefaultTolerance() {
            Object objUnwrapToAny;
            StylePropertyValue styleSourcePropertyDefaultValue = StyleManager.getStyleSourcePropertyDefaultValue("geojson", "tolerance");
            Intrinsics.i(styleSourcePropertyDefaultValue, "getStyleSourcePropertyDe…e(\"geojson\", \"tolerance\")");
            try {
                int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourcePropertyDefaultValue.getKind().ordinal()];
                if (i7 == 1) {
                    Value value = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                        throw new UnsupportedOperationException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else if (i7 == 2) {
                    Value value2 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value2, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                } else {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            throw new IllegalArgumentException("Property is undefined");
                        }
                        throw new UnsupportedOperationException("parsing " + styleSourcePropertyDefaultValue.getKind() + " is not supported yet");
                    }
                    Value value3 = styleSourcePropertyDefaultValue.getValue();
                    Intrinsics.i(value3, "this.value");
                    objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                    if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                        throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                    }
                }
            } catch (RuntimeException unused) {
                objUnwrapToAny = null;
            }
            return (Double) objUnwrapToAny;
        }

        @NotNull
        public final HandlerThread getWorkerThread$extension_style_publicRelease() {
            return GeoJsonSource.workerThread;
        }

        @NotNull
        public final GeoJSONSourceData toGeoJsonData$extension_style_publicRelease(@NotNull GeoJson geoJson) {
            Intrinsics.j(geoJson, "geoJson");
            if (geoJson instanceof Feature) {
                GeoJSONSourceData geoJSONSourceDataValueOf = GeoJSONSourceData.valueOf((Feature) geoJson);
                Intrinsics.i(geoJSONSourceDataValueOf, "valueOf(geoJson)");
                return geoJSONSourceDataValueOf;
            }
            if (geoJson instanceof Geometry) {
                GeoJSONSourceData geoJSONSourceDataValueOf2 = GeoJSONSourceData.valueOf((Geometry) geoJson);
                Intrinsics.i(geoJSONSourceDataValueOf2, "valueOf(geoJson)");
                return geoJSONSourceDataValueOf2;
            }
            if (!(geoJson instanceof FeatureCollection)) {
                throw new RuntimeException("Incorrect GeoJson data format");
            }
            List<Feature> listFeatures = ((FeatureCollection) geoJson).features();
            Intrinsics.g(listFeatures);
            GeoJSONSourceData geoJSONSourceDataValueOf3 = GeoJSONSourceData.valueOf(listFeatures);
            Intrinsics.i(geoJSONSourceDataValueOf3, "valueOf(geoJson.features()!!)");
            return geoJSONSourceDataValueOf3;
        }

        private Companion() {
        }
    }

    static {
        HandlerThread handlerThread = new HandlerThread("GEOJSON_PARSER", 0);
        handlerThread.start();
        workerThread = handlerThread;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Deprecated(level = DeprecationLevel.ERROR, message = "SourceGeoJson constructor is deprecated, use Builder class instead")
    public GeoJsonSource(@NotNull Builder builder) {
        super(builder.getSourceId());
        Intrinsics.j(builder, "builder");
        this.workerHandler = LazyKt__LazyJVMKt.b(new Function0<Handler>() { // from class: com.mapbox.maps.extension.style.sources.generated.GeoJsonSource$workerHandler$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Handler invoke() {
                return new Handler(GeoJsonSource.INSTANCE.getWorkerThread$extension_style_publicRelease().getLooper());
            }
        });
        getSourceProperties$extension_style_publicRelease().putAll(builder.getProperties$extension_style_publicRelease());
        getVolatileSourceProperties$extension_style_publicRelease().putAll(builder.getVolatileProperties$extension_style_publicRelease());
        this.currentGeoJson = builder.getGeoJson();
        this.currentData = builder.getData();
        this.currentDataId = builder.getDataId();
    }

    private final GeoJsonSource applyGeoJsonData(GeoJson data, String dataId) {
        setGeoJson(data, dataId);
        return this;
    }

    public static /* synthetic */ GeoJsonSource data$default(GeoJsonSource geoJsonSource, String str, String str2, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str2 = null;
        }
        return geoJsonSource.data(str, str2);
    }

    public static /* synthetic */ GeoJsonSource feature$default(GeoJsonSource geoJsonSource, Feature feature, String str, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str = null;
        }
        return geoJsonSource.feature(feature, str);
    }

    public static /* synthetic */ GeoJsonSource featureCollection$default(GeoJsonSource geoJsonSource, FeatureCollection featureCollection, String str, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str = null;
        }
        return geoJsonSource.featureCollection(featureCollection, str);
    }

    public static /* synthetic */ GeoJsonSource geometry$default(GeoJsonSource geoJsonSource, Geometry geometry, String str, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str = null;
        }
        return geoJsonSource.geometry(geometry, str);
    }

    private final Handler getWorkerHandler() {
        return (Handler) this.workerHandler.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    public static /* synthetic */ GeoJsonSource prefetchZoomDelta$default(GeoJsonSource geoJsonSource, long j7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            j7 = 4;
        }
        return geoJsonSource.prefetchZoomDelta(j7);
    }

    private final void setData(final String data, final String dataId) {
        final StyleInterface delegate$extension_style_publicRelease = getDelegate();
        if (delegate$extension_style_publicRelease != null) {
            getWorkerHandler().removeCallbacksAndMessages(null);
            getWorkerHandler().post(new Runnable() { // from class: com.mapbox.maps.extension.style.sources.generated.a
                @Override // java.lang.Runnable
                public final void run() {
                    GeoJsonSource.m1848setData$lambda3$lambda2(dataId, delegate$extension_style_publicRelease, this, data);
                }
            });
        }
        this.currentData = data;
        this.currentDataId = dataId;
        this.currentGeoJson = null;
    }

    static /* synthetic */ void setData$default(GeoJsonSource geoJsonSource, String str, String str2, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str2 = null;
        }
        geoJsonSource.setData(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setData$lambda-3$lambda-2, reason: not valid java name */
    public static final void m1848setData$lambda3$lambda2(String str, StyleInterface style, GeoJsonSource this$0, String data) {
        Intrinsics.j(style, "$style");
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(data, "$data");
        if (str != null) {
            style.setStyleGeoJSONSourceData(this$0.getSourceId(), str, GeoJSONSourceData.valueOf(data));
        } else {
            style.setStyleGeoJSONSourceData(this$0.getSourceId(), GeoJSONSourceData.valueOf(data));
        }
    }

    private final void setGeoJson(final GeoJson geoJson, final String dataId) {
        final StyleInterface delegate$extension_style_publicRelease = getDelegate();
        if (delegate$extension_style_publicRelease != null) {
            getWorkerHandler().removeCallbacksAndMessages(null);
            getWorkerHandler().post(new Runnable() { // from class: com.mapbox.maps.extension.style.sources.generated.b
                @Override // java.lang.Runnable
                public final void run() {
                    GeoJsonSource.m1849setGeoJson$lambda1$lambda0(dataId, delegate$extension_style_publicRelease, this, geoJson);
                }
            });
        }
        this.currentGeoJson = geoJson;
        this.currentDataId = dataId;
        this.currentData = null;
    }

    static /* synthetic */ void setGeoJson$default(GeoJsonSource geoJsonSource, GeoJson geoJson, String str, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str = null;
        }
        geoJsonSource.setGeoJson(geoJson, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setGeoJson$lambda-1$lambda-0, reason: not valid java name */
    public static final void m1849setGeoJson$lambda1$lambda0(String str, StyleInterface style, GeoJsonSource this$0, GeoJson geoJson) {
        Intrinsics.j(style, "$style");
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(geoJson, "$geoJson");
        if (str != null) {
            style.setStyleGeoJSONSourceData(this$0.getSourceId(), str, INSTANCE.toGeoJsonData$extension_style_publicRelease(geoJson));
        } else {
            style.setStyleGeoJSONSourceData(this$0.getSourceId(), INSTANCE.toGeoJsonData$extension_style_publicRelease(geoJson));
        }
    }

    public static /* synthetic */ GeoJsonSource url$default(GeoJsonSource geoJsonSource, String str, String str2, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str2 = null;
        }
        return geoJsonSource.url(str, str2);
    }

    @Override // com.mapbox.maps.extension.style.sources.Source, com.mapbox.maps.extension.style.StyleContract.StyleSourceExtension
    public void bindTo(@NotNull StyleInterface delegate) {
        Intrinsics.j(delegate, "delegate");
        super.bindTo(delegate);
        GeoJson geoJson = this.currentGeoJson;
        if (geoJson != null) {
            setGeoJson(geoJson, this.currentDataId);
        }
        String str = this.currentData;
        if (str == null) {
            return;
        }
        setData(str, this.currentDataId);
    }

    @JvmOverloads
    @NotNull
    public final GeoJsonSource data(@NotNull String value) {
        Intrinsics.j(value, "value");
        return data$default(this, value, null, 2, null);
    }

    @JvmOverloads
    @NotNull
    public final GeoJsonSource feature(@NotNull Feature value) {
        Intrinsics.j(value, "value");
        return feature$default(this, value, null, 2, null);
    }

    @JvmOverloads
    @NotNull
    public final GeoJsonSource featureCollection(@NotNull FeatureCollection value) {
        Intrinsics.j(value, "value");
        return featureCollection$default(this, value, null, 2, null);
    }

    @JvmOverloads
    @NotNull
    public final GeoJsonSource geometry(@NotNull Geometry value) {
        Intrinsics.j(value, "value");
        return geometry$default(this, value, null, 2, null);
    }

    @Nullable
    public final String getAttribution() {
        Object objUnwrapToAny;
        StyleInterface delegate$extension_style_publicRelease = getDelegate();
        if (delegate$extension_style_publicRelease == null) {
            throw new MapboxStyleException("Couldn't get attribution: source is not added to style yet.");
        }
        try {
            StylePropertyValue styleSourceProperty = delegate$extension_style_publicRelease.getStyleSourceProperty(getSourceId(), "attribution");
            Intrinsics.i(styleSourceProperty, "it.getStyleSourceProperty(sourceId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourceProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleSourceProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleSourceProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleSourceProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleSourceProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Source", "Get source property attribution failed: " + ((Object) e7.getMessage()));
            Log.e("Mbgl-Source", Intrinsics.s("Value returned: ", delegate$extension_style_publicRelease.getStyleSourceProperty(getSourceId(), "attribution")));
            objUnwrapToAny = null;
        }
        return (String) objUnwrapToAny;
    }

    @Nullable
    public final Long getBuffer() {
        Object objUnwrapToAny;
        StyleInterface delegate$extension_style_publicRelease = getDelegate();
        if (delegate$extension_style_publicRelease == null) {
            throw new MapboxStyleException("Couldn't get buffer: source is not added to style yet.");
        }
        try {
            StylePropertyValue styleSourceProperty = delegate$extension_style_publicRelease.getStyleSourceProperty(getSourceId(), "buffer");
            Intrinsics.i(styleSourceProperty, "it.getStyleSourceProperty(sourceId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourceProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleSourceProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleSourceProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleSourceProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleSourceProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Source", "Get source property buffer failed: " + ((Object) e7.getMessage()));
            Log.e("Mbgl-Source", Intrinsics.s("Value returned: ", delegate$extension_style_publicRelease.getStyleSourceProperty(getSourceId(), "buffer")));
            objUnwrapToAny = null;
        }
        return (Long) objUnwrapToAny;
    }

    @Nullable
    public final Boolean getCluster() {
        Object objUnwrapToAny;
        StyleInterface delegate$extension_style_publicRelease = getDelegate();
        if (delegate$extension_style_publicRelease == null) {
            throw new MapboxStyleException("Couldn't get cluster: source is not added to style yet.");
        }
        try {
            StylePropertyValue styleSourceProperty = delegate$extension_style_publicRelease.getStyleSourceProperty(getSourceId(), "cluster");
            Intrinsics.i(styleSourceProperty, "it.getStyleSourceProperty(sourceId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourceProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleSourceProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleSourceProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleSourceProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleSourceProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Source", "Get source property cluster failed: " + ((Object) e7.getMessage()));
            Log.e("Mbgl-Source", Intrinsics.s("Value returned: ", delegate$extension_style_publicRelease.getStyleSourceProperty(getSourceId(), "cluster")));
            objUnwrapToAny = null;
        }
        return (Boolean) objUnwrapToAny;
    }

    @Nullable
    public final Long getClusterMaxZoom() {
        Object objUnwrapToAny;
        StyleInterface delegate$extension_style_publicRelease = getDelegate();
        if (delegate$extension_style_publicRelease == null) {
            throw new MapboxStyleException("Couldn't get clusterMaxZoom: source is not added to style yet.");
        }
        try {
            StylePropertyValue styleSourceProperty = delegate$extension_style_publicRelease.getStyleSourceProperty(getSourceId(), "clusterMaxZoom");
            Intrinsics.i(styleSourceProperty, "it.getStyleSourceProperty(sourceId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourceProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleSourceProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleSourceProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleSourceProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleSourceProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Source", "Get source property clusterMaxZoom failed: " + ((Object) e7.getMessage()));
            Log.e("Mbgl-Source", Intrinsics.s("Value returned: ", delegate$extension_style_publicRelease.getStyleSourceProperty(getSourceId(), "clusterMaxZoom")));
            objUnwrapToAny = null;
        }
        return (Long) objUnwrapToAny;
    }

    @Nullable
    public final HashMap<String, Object> getClusterProperties() {
        Object objUnwrapToAny;
        StyleInterface delegate$extension_style_publicRelease = getDelegate();
        if (delegate$extension_style_publicRelease == null) {
            throw new MapboxStyleException("Couldn't get clusterProperties: source is not added to style yet.");
        }
        try {
            StylePropertyValue styleSourceProperty = delegate$extension_style_publicRelease.getStyleSourceProperty(getSourceId(), "clusterProperties");
            Intrinsics.i(styleSourceProperty, "it.getStyleSourceProperty(sourceId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourceProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleSourceProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof HashMap)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) HashMap.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleSourceProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof HashMap)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) HashMap.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleSourceProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleSourceProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof HashMap)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) HashMap.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Source", "Get source property clusterProperties failed: " + ((Object) e7.getMessage()));
            Log.e("Mbgl-Source", Intrinsics.s("Value returned: ", delegate$extension_style_publicRelease.getStyleSourceProperty(getSourceId(), "clusterProperties")));
            objUnwrapToAny = null;
        }
        return (HashMap) objUnwrapToAny;
    }

    @Nullable
    public final Long getClusterRadius() {
        Object objUnwrapToAny;
        StyleInterface delegate$extension_style_publicRelease = getDelegate();
        if (delegate$extension_style_publicRelease == null) {
            throw new MapboxStyleException("Couldn't get clusterRadius: source is not added to style yet.");
        }
        try {
            StylePropertyValue styleSourceProperty = delegate$extension_style_publicRelease.getStyleSourceProperty(getSourceId(), "clusterRadius");
            Intrinsics.i(styleSourceProperty, "it.getStyleSourceProperty(sourceId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourceProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleSourceProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleSourceProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleSourceProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleSourceProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Source", "Get source property clusterRadius failed: " + ((Object) e7.getMessage()));
            Log.e("Mbgl-Source", Intrinsics.s("Value returned: ", delegate$extension_style_publicRelease.getStyleSourceProperty(getSourceId(), "clusterRadius")));
            objUnwrapToAny = null;
        }
        return (Long) objUnwrapToAny;
    }

    @Nullable
    public final String getData() {
        Object objUnwrapToAny;
        StyleInterface delegate$extension_style_publicRelease = getDelegate();
        if (delegate$extension_style_publicRelease == null) {
            throw new MapboxStyleException("Couldn't get data: source is not added to style yet.");
        }
        try {
            StylePropertyValue styleSourceProperty = delegate$extension_style_publicRelease.getStyleSourceProperty(getSourceId(), "data");
            Intrinsics.i(styleSourceProperty, "it.getStyleSourceProperty(sourceId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourceProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleSourceProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleSourceProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleSourceProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleSourceProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof String)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) String.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Source", "Get source property data failed: " + ((Object) e7.getMessage()));
            Log.e("Mbgl-Source", Intrinsics.s("Value returned: ", delegate$extension_style_publicRelease.getStyleSourceProperty(getSourceId(), "data")));
            objUnwrapToAny = null;
        }
        return (String) objUnwrapToAny;
    }

    @Nullable
    public final Boolean getGenerateId() {
        Object objUnwrapToAny;
        StyleInterface delegate$extension_style_publicRelease = getDelegate();
        if (delegate$extension_style_publicRelease == null) {
            throw new MapboxStyleException("Couldn't get generateId: source is not added to style yet.");
        }
        try {
            StylePropertyValue styleSourceProperty = delegate$extension_style_publicRelease.getStyleSourceProperty(getSourceId(), "generateId");
            Intrinsics.i(styleSourceProperty, "it.getStyleSourceProperty(sourceId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourceProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleSourceProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleSourceProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleSourceProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleSourceProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Source", "Get source property generateId failed: " + ((Object) e7.getMessage()));
            Log.e("Mbgl-Source", Intrinsics.s("Value returned: ", delegate$extension_style_publicRelease.getStyleSourceProperty(getSourceId(), "generateId")));
            objUnwrapToAny = null;
        }
        return (Boolean) objUnwrapToAny;
    }

    @Nullable
    public final Boolean getLineMetrics() {
        Object objUnwrapToAny;
        StyleInterface delegate$extension_style_publicRelease = getDelegate();
        if (delegate$extension_style_publicRelease == null) {
            throw new MapboxStyleException("Couldn't get lineMetrics: source is not added to style yet.");
        }
        try {
            StylePropertyValue styleSourceProperty = delegate$extension_style_publicRelease.getStyleSourceProperty(getSourceId(), "lineMetrics");
            Intrinsics.i(styleSourceProperty, "it.getStyleSourceProperty(sourceId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourceProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleSourceProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleSourceProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleSourceProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleSourceProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Boolean)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Boolean.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Source", "Get source property lineMetrics failed: " + ((Object) e7.getMessage()));
            Log.e("Mbgl-Source", Intrinsics.s("Value returned: ", delegate$extension_style_publicRelease.getStyleSourceProperty(getSourceId(), "lineMetrics")));
            objUnwrapToAny = null;
        }
        return (Boolean) objUnwrapToAny;
    }

    @Nullable
    public final Long getMaxzoom() {
        Object objUnwrapToAny;
        StyleInterface delegate$extension_style_publicRelease = getDelegate();
        if (delegate$extension_style_publicRelease == null) {
            throw new MapboxStyleException("Couldn't get maxzoom: source is not added to style yet.");
        }
        try {
            StylePropertyValue styleSourceProperty = delegate$extension_style_publicRelease.getStyleSourceProperty(getSourceId(), "maxzoom");
            Intrinsics.i(styleSourceProperty, "it.getStyleSourceProperty(sourceId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourceProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleSourceProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleSourceProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleSourceProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleSourceProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Source", "Get source property maxzoom failed: " + ((Object) e7.getMessage()));
            Log.e("Mbgl-Source", Intrinsics.s("Value returned: ", delegate$extension_style_publicRelease.getStyleSourceProperty(getSourceId(), "maxzoom")));
            objUnwrapToAny = null;
        }
        return (Long) objUnwrapToAny;
    }

    @Nullable
    public final Long getPrefetchZoomDelta() {
        Object objUnwrapToAny;
        StyleInterface delegate$extension_style_publicRelease = getDelegate();
        if (delegate$extension_style_publicRelease == null) {
            throw new MapboxStyleException("Couldn't get prefetch-zoom-delta: source is not added to style yet.");
        }
        try {
            StylePropertyValue styleSourceProperty = delegate$extension_style_publicRelease.getStyleSourceProperty(getSourceId(), "prefetch-zoom-delta");
            Intrinsics.i(styleSourceProperty, "it.getStyleSourceProperty(sourceId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourceProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleSourceProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleSourceProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleSourceProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleSourceProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Long)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Long.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Source", "Get source property prefetch-zoom-delta failed: " + ((Object) e7.getMessage()));
            Log.e("Mbgl-Source", Intrinsics.s("Value returned: ", delegate$extension_style_publicRelease.getStyleSourceProperty(getSourceId(), "prefetch-zoom-delta")));
            objUnwrapToAny = null;
        }
        return (Long) objUnwrapToAny;
    }

    @Nullable
    public final PromoteId getPromoteId() {
        Object objUnwrapToAny;
        StyleInterface delegate$extension_style_publicRelease = getDelegate();
        if (delegate$extension_style_publicRelease == null) {
            throw new MapboxStyleException("Couldn't get promoteId: source is not added to style yet.");
        }
        try {
            StylePropertyValue styleSourceProperty = delegate$extension_style_publicRelease.getStyleSourceProperty(getSourceId(), "promoteId");
            Intrinsics.i(styleSourceProperty, "it.getStyleSourceProperty(sourceId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourceProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleSourceProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
            } else if (i7 == 2) {
                Value value2 = styleSourceProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleSourceProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleSourceProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Source", "Get source property promoteId failed: " + ((Object) e7.getMessage()));
            Log.e("Mbgl-Source", Intrinsics.s("Value returned: ", delegate$extension_style_publicRelease.getStyleSourceProperty(getSourceId(), "promoteId")));
            objUnwrapToAny = null;
        }
        if (objUnwrapToAny == null) {
            return null;
        }
        return PromoteId.INSTANCE.fromProperty$extension_style_publicRelease(objUnwrapToAny);
    }

    @Nullable
    public final Double getTolerance() {
        Object objUnwrapToAny;
        StyleInterface delegate$extension_style_publicRelease = getDelegate();
        if (delegate$extension_style_publicRelease == null) {
            throw new MapboxStyleException("Couldn't get tolerance: source is not added to style yet.");
        }
        try {
            StylePropertyValue styleSourceProperty = delegate$extension_style_publicRelease.getStyleSourceProperty(getSourceId(), "tolerance");
            Intrinsics.i(styleSourceProperty, "it.getStyleSourceProperty(sourceId, propertyName)");
            int i7 = TypeUtilsKt.WhenMappings.$EnumSwitchMapping$0[styleSourceProperty.getKind().ordinal()];
            if (i7 == 1) {
                Value value = styleSourceProperty.getValue();
                Intrinsics.i(value, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToAny(value);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new UnsupportedOperationException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else if (i7 == 2) {
                Value value2 = styleSourceProperty.getValue();
                Intrinsics.i(value2, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToStyleTransition(value2);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            } else {
                if (i7 != 3) {
                    if (i7 == 4) {
                        throw new IllegalArgumentException("Property is undefined");
                    }
                    throw new UnsupportedOperationException("parsing " + styleSourceProperty.getKind() + " is not supported yet");
                }
                Value value3 = styleSourceProperty.getValue();
                Intrinsics.i(value3, "this.value");
                objUnwrapToAny = TypeUtilsKt.unwrapToExpression(value3);
                if (objUnwrapToAny != null && !(objUnwrapToAny instanceof Double)) {
                    throw new IllegalArgumentException("Requested type " + ((Object) Double.class.getSimpleName()) + " doesn't match " + ((Object) objUnwrapToAny.getClass().getSimpleName()));
                }
            }
        } catch (RuntimeException e7) {
            Log.e("Mbgl-Source", "Get source property tolerance failed: " + ((Object) e7.getMessage()));
            Log.e("Mbgl-Source", Intrinsics.s("Value returned: ", delegate$extension_style_publicRelease.getStyleSourceProperty(getSourceId(), "tolerance")));
            objUnwrapToAny = null;
        }
        return (Double) objUnwrapToAny;
    }

    @Override // com.mapbox.maps.extension.style.sources.Source
    @NotNull
    public String getType$extension_style_publicRelease() {
        return "geojson";
    }

    @NotNull
    public final GeoJsonSource prefetchZoomDelta(long value) {
        setVolatileProperty$extension_style_publicRelease(new PropertyValue<>("prefetch-zoom-delta", TypeUtils.INSTANCE.wrapToValue(Long.valueOf(value))));
        return this;
    }

    @JvmOverloads
    @NotNull
    public final GeoJsonSource url(@NotNull String value) {
        Intrinsics.j(value, "value");
        return url$default(this, value, null, 2, null);
    }

    @JvmOverloads
    @NotNull
    public final GeoJsonSource data(@NotNull String value, @Nullable String dataId) {
        Intrinsics.j(value, "value");
        setData(value, dataId);
        return this;
    }

    @JvmOverloads
    @NotNull
    public final GeoJsonSource feature(@NotNull Feature value, @Nullable String dataId) {
        Intrinsics.j(value, "value");
        return applyGeoJsonData(value, dataId);
    }

    @JvmOverloads
    @NotNull
    public final GeoJsonSource featureCollection(@NotNull FeatureCollection value, @Nullable String dataId) {
        Intrinsics.j(value, "value");
        return applyGeoJsonData(value, dataId);
    }

    @JvmOverloads
    @NotNull
    public final GeoJsonSource geometry(@NotNull Geometry value, @Nullable String dataId) {
        Intrinsics.j(value, "value");
        return applyGeoJsonData(value, dataId);
    }

    @JvmOverloads
    @NotNull
    public final GeoJsonSource url(@NotNull String value, @Nullable String dataId) {
        Intrinsics.j(value, "value");
        data(value, dataId);
        return this;
    }
}
