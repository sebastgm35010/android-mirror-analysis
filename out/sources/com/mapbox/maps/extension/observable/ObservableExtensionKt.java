package com.mapbox.maps.extension.observable;

import com.mapbox.bindgen.Value;
import com.mapbox.maps.Event;
import com.mapbox.maps.MapEvents;
import com.mapbox.maps.ObservableInterface;
import com.mapbox.maps.Observer;
import com.mapbox.maps.extension.observable.eventdata.CameraChangedEventData;
import com.mapbox.maps.extension.observable.eventdata.MapIdleEventData;
import com.mapbox.maps.extension.observable.eventdata.MapLoadedEventData;
import com.mapbox.maps.extension.observable.eventdata.MapLoadingErrorEventData;
import com.mapbox.maps.extension.observable.eventdata.RenderFrameFinishedEventData;
import com.mapbox.maps.extension.observable.eventdata.RenderFrameStartedEventData;
import com.mapbox.maps.extension.observable.eventdata.ResourceEventData;
import com.mapbox.maps.extension.observable.eventdata.SourceAddedEventData;
import com.mapbox.maps.extension.observable.eventdata.SourceDataLoadedEventData;
import com.mapbox.maps.extension.observable.eventdata.SourceRemovedEventData;
import com.mapbox.maps.extension.observable.eventdata.StyleDataLoadedEventData;
import com.mapbox.maps.extension.observable.eventdata.StyleImageMissingEventData;
import com.mapbox.maps.extension.observable.eventdata.StyleImageUnusedEventData;
import com.mapbox.maps.extension.observable.eventdata.StyleLoadedEventData;
import com.mapbox.maps.extension.observable.model.DataSourceType;
import com.mapbox.maps.extension.observable.model.Error;
import com.mapbox.maps.extension.observable.model.MapLoadErrorType;
import com.mapbox.maps.extension.observable.model.RenderMode;
import com.mapbox.maps.extension.observable.model.Request;
import com.mapbox.maps.extension.observable.model.RequestPriority;
import com.mapbox.maps.extension.observable.model.RequestType;
import com.mapbox.maps.extension.observable.model.Response;
import com.mapbox.maps.extension.observable.model.ResponseErrorReason;
import com.mapbox.maps.extension.observable.model.ResponseSourceType;
import com.mapbox.maps.extension.observable.model.SourceDataType;
import com.mapbox.maps.extension.observable.model.StyleDataType;
import com.mapbox.maps.extension.observable.model.TileID;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.e;
import kotlin.collections.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0000\n\u0002\u0010\u000e\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\u001a\n\u0010$\u001a\u00020%*\u00020&\u001a\n\u0010'\u001a\u00020(*\u00020&\u001a\n\u0010)\u001a\u00020**\u00020&\u001a\n\u0010+\u001a\u00020,*\u00020&\u001a\n\u0010-\u001a\u00020.*\u00020&\u001a\n\u0010/\u001a\u000200*\u00020&\u001a\n\u00101\u001a\u000202*\u00020&\u001a\n\u00103\u001a\u000204*\u00020&\u001a\n\u00105\u001a\u000206*\u00020&\u001a\n\u00107\u001a\u000208*\u00020&\u001a\n\u00109\u001a\u00020:*\u00020&\u001a\n\u0010;\u001a\u00020<*\u00020&\u001a\n\u0010=\u001a\u00020>*\u00020&\u001a\n\u0010?\u001a\u00020@*\u00020&\u001a \u0010A\u001a\u00020B*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020D0C2\u0006\u0010E\u001a\u00020\u0001H\u0000\u001a \u0010F\u001a\u00020G*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020D0C2\u0006\u0010E\u001a\u00020\u0001H\u0000\u001a&\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00010I*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020D0C2\u0006\u0010E\u001a\u00020\u0001H\u0000\u001a \u0010J\u001a\u00020K*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020D0C2\u0006\u0010E\u001a\u00020\u0001H\u0000\u001a,\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020D0C*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020D0C2\u0006\u0010E\u001a\u00020\u0001H\u0000\u001a \u0010M\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020D0C2\u0006\u0010E\u001a\u00020\u0001H\u0000\u001a'\u0010N\u001a\u0004\u0018\u00010B*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020D0C2\u0006\u0010E\u001a\u00020\u0001H\u0000¢\u0006\u0002\u0010O\u001a'\u0010P\u001a\u0004\u0018\u00010G*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020D0C2\u0006\u0010E\u001a\u00020\u0001H\u0000¢\u0006\u0002\u0010Q\u001a'\u0010R\u001a\u0004\u0018\u00010K*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020D0C2\u0006\u0010E\u001a\u00020\u0001H\u0000¢\u0006\u0002\u0010S\u001a.\u0010T\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020D\u0018\u00010C*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020D0C2\u0006\u0010E\u001a\u00020\u0001H\u0000\u001a\"\u0010U\u001a\u0004\u0018\u00010\u0001*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020D0C2\u0006\u0010E\u001a\u00020\u0001H\u0000\u001a\u0012\u0010V\u001a\u00020W*\u00020X2\u0006\u0010Y\u001a\u00020Z\u001a\u0012\u0010[\u001a\u00020W*\u00020X2\u0006\u0010Y\u001a\u00020Z\u001a\u0012\u0010\\\u001a\u00020W*\u00020X2\u0006\u0010Y\u001a\u00020Z\u001a\u0012\u0010]\u001a\u00020W*\u00020X2\u0006\u0010Y\u001a\u00020Z\u001a\u0012\u0010^\u001a\u00020W*\u00020X2\u0006\u0010Y\u001a\u00020Z\u001a\u0012\u0010_\u001a\u00020W*\u00020X2\u0006\u0010Y\u001a\u00020Z\u001a\u0012\u0010`\u001a\u00020W*\u00020X2\u0006\u0010Y\u001a\u00020Z\u001a\u0012\u0010a\u001a\u00020W*\u00020X2\u0006\u0010Y\u001a\u00020Z\u001a\u0012\u0010b\u001a\u00020W*\u00020X2\u0006\u0010Y\u001a\u00020Z\u001a\u0012\u0010c\u001a\u00020W*\u00020X2\u0006\u0010Y\u001a\u00020Z\u001a\u0012\u0010d\u001a\u00020W*\u00020X2\u0006\u0010Y\u001a\u00020Z\u001a\u0012\u0010e\u001a\u00020W*\u00020X2\u0006\u0010Y\u001a\u00020Z\u001a\u0012\u0010f\u001a\u00020W*\u00020X2\u0006\u0010Y\u001a\u00020Z\u001a\u0012\u0010g\u001a\u00020W*\u00020X2\u0006\u0010Y\u001a\u00020Z\u001a\u0012\u0010h\u001a\u00020W*\u00020X2\u0006\u0010Y\u001a\u00020Z\u001a\u0012\u0010i\u001a\u00020W*\u00020X2\u0006\u0010Y\u001a\u00020Z\u001a\u0012\u0010j\u001a\u00020W*\u00020X2\u0006\u0010Y\u001a\u00020Z\u001a\u0012\u0010k\u001a\u00020W*\u00020X2\u0006\u0010Y\u001a\u00020Z\u001a\u0012\u0010l\u001a\u00020W*\u00020X2\u0006\u0010Y\u001a\u00020Z\u001a\u0012\u0010m\u001a\u00020W*\u00020X2\u0006\u0010Y\u001a\u00020Z\u001a\u0012\u0010n\u001a\u00020W*\u00020X2\u0006\u0010Y\u001a\u00020Z\u001a\u0012\u0010o\u001a\u00020W*\u00020X2\u0006\u0010Y\u001a\u00020Z\u001a\u0012\u0010p\u001a\u00020W*\u00020X2\u0006\u0010Y\u001a\u00020Z\u001a\u0012\u0010q\u001a\u00020W*\u00020X2\u0006\u0010Y\u001a\u00020Z\u001a\u0012\u0010r\u001a\u00020W*\u00020X2\u0006\u0010Y\u001a\u00020Z\u001a\u0012\u0010s\u001a\u00020W*\u00020X2\u0006\u0010Y\u001a\u00020Z\u001a\u0012\u0010t\u001a\u00020W*\u00020X2\u0006\u0010Y\u001a\u00020Z\u001a\u0012\u0010u\u001a\u00020W*\u00020X2\u0006\u0010Y\u001a\u00020Z\u001a \u0010v\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020D0C2\u0006\u0010E\u001a\u00020\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0016\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0017\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0018\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0019\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001a\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001c\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001d\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001e\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010 \u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010!\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\"\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010#\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006w"}, d2 = {"BEGIN", "", "CANCELLED", "DASH", "DATA_ID", "DATA_SOURCE", "END", "ERROR", "EXPIRES", "E_TAG", "ID", "KIND", "LOADED", "LOADING_METHOD", "MESSAGE", "MODIFIED", "MUST_REVALIDATE", "NEEDS_REPAINT", "NOT_MODIFIED", "NO_CONTENT", "PLACEMENT_CHANGED", "PRIORITY", "REASON", "RENDER_MODE", "REQUEST", "RESPONSE", "SIZE", "SOURCE", "SOURCE_ID", "TILE_ID", "TYPE", "UNDERLINE", "URL", "X", "Y", "Z", "getCameraChangedEventData", "Lcom/mapbox/maps/extension/observable/eventdata/CameraChangedEventData;", "Lcom/mapbox/maps/Event;", "getMapIdleEventData", "Lcom/mapbox/maps/extension/observable/eventdata/MapIdleEventData;", "getMapLoadedEventData", "Lcom/mapbox/maps/extension/observable/eventdata/MapLoadedEventData;", "getMapLoadingErrorEventData", "Lcom/mapbox/maps/extension/observable/eventdata/MapLoadingErrorEventData;", "getRenderFrameFinishedEventData", "Lcom/mapbox/maps/extension/observable/eventdata/RenderFrameFinishedEventData;", "getRenderFrameStartedEventData", "Lcom/mapbox/maps/extension/observable/eventdata/RenderFrameStartedEventData;", "getResourceEventData", "Lcom/mapbox/maps/extension/observable/eventdata/ResourceEventData;", "getSourceAddedEventData", "Lcom/mapbox/maps/extension/observable/eventdata/SourceAddedEventData;", "getSourceDataLoadedEventData", "Lcom/mapbox/maps/extension/observable/eventdata/SourceDataLoadedEventData;", "getSourceRemovedEventData", "Lcom/mapbox/maps/extension/observable/eventdata/SourceRemovedEventData;", "getStyleDataLoadedEventData", "Lcom/mapbox/maps/extension/observable/eventdata/StyleDataLoadedEventData;", "getStyleImageMissingEventData", "Lcom/mapbox/maps/extension/observable/eventdata/StyleImageMissingEventData;", "getStyleImageUnusedEventData", "Lcom/mapbox/maps/extension/observable/eventdata/StyleImageUnusedEventData;", "getStyleLoadedEventData", "Lcom/mapbox/maps/extension/observable/eventdata/StyleLoadedEventData;", "nonNullBoolean", "", "", "Lcom/mapbox/bindgen/Value;", "name", "nonNullInt", "", "nonNullList", "", "nonNullLong", "", "nonNullMap", "nonNullString", "nullableBoolean", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Boolean;", "nullableInt", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Integer;", "nullableLong", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Long;", "nullableMap", "nullableString", "subscribeCameraChange", "", "Lcom/mapbox/maps/ObservableInterface;", "observer", "Lcom/mapbox/maps/Observer;", "subscribeMapIdle", "subscribeMapLoaded", "subscribeMapLoadingError", "subscribeRenderFrameFinished", "subscribeRenderFrameStarted", "subscribeResourceRequest", "subscribeSourceAdded", "subscribeSourceDataLoaded", "subscribeSourceRemoved", "subscribeStyleDataLoaded", "subscribeStyleImageMissing", "subscribeStyleImageUnused", "subscribeStyleLoaded", "unsubscribeCameraChange", "unsubscribeMapIdle", "unsubscribeMapLoaded", "unsubscribeMapLoadingError", "unsubscribeRenderFrameFinished", "unsubscribeRenderFrameStarted", "unsubscribeResourceRequest", "unsubscribeSourceAdded", "unsubscribeSourceDataLoaded", "unsubscribeSourceRemoved", "unsubscribeStyleDataFinished", "unsubscribeStyleImageMissing", "unsubscribeStyleImageUnused", "unsubscribeStyleLoaded", "validEnumValue", "sdk-base_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ObservableExtensionKt {

    @NotNull
    private static final String BEGIN = "begin";

    @NotNull
    private static final String CANCELLED = "cancelled";

    @NotNull
    private static final String DASH = "-";

    @NotNull
    private static final String DATA_ID = "data-id";

    @NotNull
    private static final String DATA_SOURCE = "data-source";

    @NotNull
    private static final String END = "end";

    @NotNull
    private static final String ERROR = "error";

    @NotNull
    private static final String EXPIRES = "expires";

    @NotNull
    private static final String E_TAG = "etag";

    @NotNull
    private static final String ID = "id";

    @NotNull
    private static final String KIND = "kind";

    @NotNull
    private static final String LOADED = "loaded";

    @NotNull
    private static final String LOADING_METHOD = "loading-method";

    @NotNull
    private static final String MESSAGE = "message";

    @NotNull
    private static final String MODIFIED = "modified";

    @NotNull
    private static final String MUST_REVALIDATE = "must-revalidate";

    @NotNull
    private static final String NEEDS_REPAINT = "needs-repaint";

    @NotNull
    private static final String NOT_MODIFIED = "not-modified";

    @NotNull
    private static final String NO_CONTENT = "no-content";

    @NotNull
    private static final String PLACEMENT_CHANGED = "placement-changed";

    @NotNull
    private static final String PRIORITY = "priority";

    @NotNull
    private static final String REASON = "reason";

    @NotNull
    private static final String RENDER_MODE = "render-mode";

    @NotNull
    private static final String REQUEST = "request";

    @NotNull
    private static final String RESPONSE = "response";

    @NotNull
    private static final String SIZE = "size";

    @NotNull
    private static final String SOURCE = "source";

    @NotNull
    private static final String SOURCE_ID = "source-id";

    @NotNull
    private static final String TILE_ID = "tile-id";

    @NotNull
    private static final String TYPE = "type";

    @NotNull
    private static final String UNDERLINE = "_";

    @NotNull
    private static final String URL = "url";

    @NotNull
    private static final String X = "x";

    @NotNull
    private static final String Y = "y";

    @NotNull
    private static final String Z = "z";

    @NotNull
    public static final CameraChangedEventData getCameraChangedEventData(@NotNull Event event) {
        Intrinsics.j(event, "<this>");
        Object contents = event.getData().getContents();
        if (contents == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, com.mapbox.bindgen.Value>");
        }
        Map map = (Map) contents;
        return new CameraChangedEventData(nonNullLong(map, BEGIN), nullableLong(map, "end"));
    }

    @NotNull
    public static final MapIdleEventData getMapIdleEventData(@NotNull Event event) {
        Intrinsics.j(event, "<this>");
        Object contents = event.getData().getContents();
        if (contents == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, com.mapbox.bindgen.Value>");
        }
        Map map = (Map) contents;
        return new MapIdleEventData(nonNullLong(map, BEGIN), nullableLong(map, "end"));
    }

    @NotNull
    public static final MapLoadedEventData getMapLoadedEventData(@NotNull Event event) {
        Intrinsics.j(event, "<this>");
        Object contents = event.getData().getContents();
        if (contents == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, com.mapbox.bindgen.Value>");
        }
        Map map = (Map) contents;
        return new MapLoadedEventData(nonNullLong(map, BEGIN), nullableLong(map, "end"));
    }

    @NotNull
    public static final MapLoadingErrorEventData getMapLoadingErrorEventData(@NotNull Event event) {
        Intrinsics.j(event, "<this>");
        Object contents = event.getData().getContents();
        if (contents == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, com.mapbox.bindgen.Value>");
        }
        Map map = (Map) contents;
        Map<String, Value> mapNullableMap = nullableMap(map, TILE_ID);
        return new MapLoadingErrorEventData(nonNullLong(map, BEGIN), nullableLong(map, "end"), MapLoadErrorType.valueOf(validEnumValue(map, "type")), nonNullString(map, "message"), nullableString(map, SOURCE_ID), mapNullableMap == null ? null : new TileID(nonNullLong(mapNullableMap, "z"), nonNullLong(mapNullableMap, X), nonNullLong(mapNullableMap, Y)));
    }

    @NotNull
    public static final RenderFrameFinishedEventData getRenderFrameFinishedEventData(@NotNull Event event) {
        Intrinsics.j(event, "<this>");
        Object contents = event.getData().getContents();
        if (contents == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, com.mapbox.bindgen.Value>");
        }
        Map map = (Map) contents;
        return new RenderFrameFinishedEventData(nonNullLong(map, BEGIN), nullableLong(map, "end"), RenderMode.valueOf(validEnumValue(map, RENDER_MODE)), nonNullBoolean(map, NEEDS_REPAINT), nonNullBoolean(map, PLACEMENT_CHANGED));
    }

    @NotNull
    public static final RenderFrameStartedEventData getRenderFrameStartedEventData(@NotNull Event event) {
        Intrinsics.j(event, "<this>");
        Object contents = event.getData().getContents();
        if (contents == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, com.mapbox.bindgen.Value>");
        }
        Map map = (Map) contents;
        return new RenderFrameStartedEventData(nonNullLong(map, BEGIN), nullableLong(map, "end"));
    }

    @NotNull
    public static final ResourceEventData getResourceEventData(@NotNull Event event) {
        Response response;
        Intrinsics.j(event, "<this>");
        Object contents = event.getData().getContents();
        if (contents == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, com.mapbox.bindgen.Value>");
        }
        Map map = (Map) contents;
        Map<String, Value> mapNonNullMap = nonNullMap(map, REQUEST);
        Map<String, Value> mapNullableMap = nullableMap(map, RESPONSE);
        Map<String, Value> mapNullableMap2 = mapNullableMap == null ? null : nullableMap(mapNullableMap, "error");
        long jNonNullLong = nonNullLong(map, BEGIN);
        Long lNullableLong = nullableLong(map, "end");
        DataSourceType dataSourceTypeValueOf = DataSourceType.valueOf(validEnumValue(map, DATA_SOURCE));
        Request request = new Request(nonNullList(mapNonNullMap, LOADING_METHOD), nonNullString(mapNonNullMap, "url"), RequestType.valueOf(validEnumValue(mapNonNullMap, KIND)), RequestPriority.valueOf(validEnumValue(mapNonNullMap, PRIORITY)));
        if (mapNullableMap == null) {
            response = null;
        } else {
            response = new Response(nullableString(mapNullableMap, "etag"), nonNullBoolean(mapNullableMap, MUST_REVALIDATE), nonNullBoolean(mapNullableMap, NO_CONTENT), nullableString(mapNullableMap, MODIFIED), ResponseSourceType.valueOf(validEnumValue(mapNullableMap, SOURCE)), nonNullBoolean(mapNullableMap, NOT_MODIFIED), nullableString(mapNullableMap, EXPIRES), nonNullInt(mapNullableMap, SIZE), mapNullableMap2 != null ? new Error(ResponseErrorReason.valueOf(validEnumValue(mapNullableMap2, REASON)), nonNullString(mapNullableMap2, "message")) : null);
        }
        return new ResourceEventData(jNonNullLong, lNullableLong, dataSourceTypeValueOf, request, response, nonNullBoolean(map, CANCELLED));
    }

    @NotNull
    public static final SourceAddedEventData getSourceAddedEventData(@NotNull Event event) {
        Intrinsics.j(event, "<this>");
        Object contents = event.getData().getContents();
        if (contents == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, com.mapbox.bindgen.Value>");
        }
        Map map = (Map) contents;
        return new SourceAddedEventData(nonNullLong(map, BEGIN), nullableLong(map, "end"), nonNullString(map, "id"));
    }

    @NotNull
    public static final SourceDataLoadedEventData getSourceDataLoadedEventData(@NotNull Event event) {
        Intrinsics.j(event, "<this>");
        Object contents = event.getData().getContents();
        if (contents == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, com.mapbox.bindgen.Value>");
        }
        Map map = (Map) contents;
        Map<String, Value> mapNullableMap = nullableMap(map, TILE_ID);
        return new SourceDataLoadedEventData(nonNullLong(map, BEGIN), nullableLong(map, "end"), nonNullString(map, "id"), SourceDataType.valueOf(validEnumValue(map, "type")), nullableBoolean(map, LOADED), mapNullableMap == null ? null : new TileID(nonNullLong(mapNullableMap, "z"), nonNullLong(mapNullableMap, X), nonNullLong(mapNullableMap, Y)), nullableString(map, DATA_ID));
    }

    @NotNull
    public static final SourceRemovedEventData getSourceRemovedEventData(@NotNull Event event) {
        Intrinsics.j(event, "<this>");
        Object contents = event.getData().getContents();
        if (contents == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, com.mapbox.bindgen.Value>");
        }
        Map map = (Map) contents;
        return new SourceRemovedEventData(nonNullLong(map, BEGIN), nullableLong(map, "end"), nonNullString(map, "id"));
    }

    @NotNull
    public static final StyleDataLoadedEventData getStyleDataLoadedEventData(@NotNull Event event) {
        Intrinsics.j(event, "<this>");
        Object contents = event.getData().getContents();
        if (contents == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, com.mapbox.bindgen.Value>");
        }
        Map map = (Map) contents;
        return new StyleDataLoadedEventData(nonNullLong(map, BEGIN), nullableLong(map, "end"), StyleDataType.valueOf(validEnumValue(map, "type")));
    }

    @NotNull
    public static final StyleImageMissingEventData getStyleImageMissingEventData(@NotNull Event event) {
        Intrinsics.j(event, "<this>");
        Object contents = event.getData().getContents();
        if (contents == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, com.mapbox.bindgen.Value>");
        }
        Map map = (Map) contents;
        return new StyleImageMissingEventData(nonNullLong(map, BEGIN), nullableLong(map, "end"), nonNullString(map, "id"));
    }

    @NotNull
    public static final StyleImageUnusedEventData getStyleImageUnusedEventData(@NotNull Event event) {
        Intrinsics.j(event, "<this>");
        Object contents = event.getData().getContents();
        if (contents == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, com.mapbox.bindgen.Value>");
        }
        Map map = (Map) contents;
        return new StyleImageUnusedEventData(nonNullLong(map, BEGIN), nullableLong(map, "end"), nonNullString(map, "id"));
    }

    @NotNull
    public static final StyleLoadedEventData getStyleLoadedEventData(@NotNull Event event) {
        Intrinsics.j(event, "<this>");
        Object contents = event.getData().getContents();
        if (contents == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, com.mapbox.bindgen.Value>");
        }
        Map map = (Map) contents;
        return new StyleLoadedEventData(nonNullLong(map, BEGIN), nullableLong(map, "end"));
    }

    public static final boolean nonNullBoolean(@NotNull Map<String, ? extends Value> map, @NotNull String name) {
        Intrinsics.j(map, "<this>");
        Intrinsics.j(name, "name");
        Value value = map.get(name);
        Intrinsics.g(value);
        Object contents = value.getContents();
        if (contents != null) {
            return ((Boolean) contents).booleanValue();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static final int nonNullInt(@NotNull Map<String, ? extends Value> map, @NotNull String name) {
        Intrinsics.j(map, "<this>");
        Intrinsics.j(name, "name");
        Value value = map.get(name);
        Intrinsics.g(value);
        Object contents = value.getContents();
        if (contents != null) {
            return (int) ((Long) contents).longValue();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
    }

    @NotNull
    public static final List<String> nonNullList(@NotNull Map<String, ? extends Value> map, @NotNull String name) {
        Intrinsics.j(map, "<this>");
        Intrinsics.j(name, "name");
        Value value = map.get(name);
        Intrinsics.g(value);
        Object contents = value.getContents();
        if (contents == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.mapbox.bindgen.Value>");
        }
        List list = (List) contents;
        ArrayList arrayList = new ArrayList(g.v(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Value) it.next()).toString());
        }
        return arrayList;
    }

    public static final long nonNullLong(@NotNull Map<String, ? extends Value> map, @NotNull String name) {
        Intrinsics.j(map, "<this>");
        Intrinsics.j(name, "name");
        Value value = map.get(name);
        Intrinsics.g(value);
        Object contents = value.getContents();
        if (contents != null) {
            return ((Long) contents).longValue();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
    }

    @NotNull
    public static final Map<String, Value> nonNullMap(@NotNull Map<String, ? extends Value> map, @NotNull String name) {
        Intrinsics.j(map, "<this>");
        Intrinsics.j(name, "name");
        Value value = map.get(name);
        Intrinsics.g(value);
        Object contents = value.getContents();
        if (contents != null) {
            return (Map) contents;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, com.mapbox.bindgen.Value>");
    }

    @NotNull
    public static final String nonNullString(@NotNull Map<String, ? extends Value> map, @NotNull String name) {
        Intrinsics.j(map, "<this>");
        Intrinsics.j(name, "name");
        Value value = map.get(name);
        Intrinsics.g(value);
        Object contents = value.getContents();
        if (contents != null) {
            return (String) contents;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
    }

    @Nullable
    public static final Boolean nullableBoolean(@NotNull Map<String, ? extends Value> map, @NotNull String name) {
        Intrinsics.j(map, "<this>");
        Intrinsics.j(name, "name");
        Value value = map.get(name);
        return (Boolean) (value == null ? null : value.getContents());
    }

    @Nullable
    public static final Integer nullableInt(@NotNull Map<String, ? extends Value> map, @NotNull String name) {
        Intrinsics.j(map, "<this>");
        Intrinsics.j(name, "name");
        Value value = map.get(name);
        Integer num = (Integer) (value == null ? null : value.getContents());
        if (num == null) {
            return null;
        }
        return num;
    }

    @Nullable
    public static final Long nullableLong(@NotNull Map<String, ? extends Value> map, @NotNull String name) {
        Intrinsics.j(map, "<this>");
        Intrinsics.j(name, "name");
        Value value = map.get(name);
        return (Long) (value == null ? null : value.getContents());
    }

    @Nullable
    public static final Map<String, Value> nullableMap(@NotNull Map<String, ? extends Value> map, @NotNull String name) {
        Intrinsics.j(map, "<this>");
        Intrinsics.j(name, "name");
        Value value = map.get(name);
        return (Map) (value == null ? null : value.getContents());
    }

    @Nullable
    public static final String nullableString(@NotNull Map<String, ? extends Value> map, @NotNull String name) {
        Intrinsics.j(map, "<this>");
        Intrinsics.j(name, "name");
        Value value = map.get(name);
        return (String) (value == null ? null : value.getContents());
    }

    public static final void subscribeCameraChange(@NotNull ObservableInterface observableInterface, @NotNull Observer observer) {
        Intrinsics.j(observableInterface, "<this>");
        Intrinsics.j(observer, "observer");
        observableInterface.subscribe(observer, e.e(MapEvents.CAMERA_CHANGED));
    }

    public static final void subscribeMapIdle(@NotNull ObservableInterface observableInterface, @NotNull Observer observer) {
        Intrinsics.j(observableInterface, "<this>");
        Intrinsics.j(observer, "observer");
        observableInterface.subscribe(observer, e.e(MapEvents.MAP_IDLE));
    }

    public static final void subscribeMapLoaded(@NotNull ObservableInterface observableInterface, @NotNull Observer observer) {
        Intrinsics.j(observableInterface, "<this>");
        Intrinsics.j(observer, "observer");
        observableInterface.subscribe(observer, e.e(MapEvents.MAP_LOADED));
    }

    public static final void subscribeMapLoadingError(@NotNull ObservableInterface observableInterface, @NotNull Observer observer) {
        Intrinsics.j(observableInterface, "<this>");
        Intrinsics.j(observer, "observer");
        observableInterface.subscribe(observer, e.e(MapEvents.MAP_LOADING_ERROR));
    }

    public static final void subscribeRenderFrameFinished(@NotNull ObservableInterface observableInterface, @NotNull Observer observer) {
        Intrinsics.j(observableInterface, "<this>");
        Intrinsics.j(observer, "observer");
        observableInterface.subscribe(observer, e.e(MapEvents.RENDER_FRAME_FINISHED));
    }

    public static final void subscribeRenderFrameStarted(@NotNull ObservableInterface observableInterface, @NotNull Observer observer) {
        Intrinsics.j(observableInterface, "<this>");
        Intrinsics.j(observer, "observer");
        observableInterface.subscribe(observer, e.e(MapEvents.RENDER_FRAME_STARTED));
    }

    public static final void subscribeResourceRequest(@NotNull ObservableInterface observableInterface, @NotNull Observer observer) {
        Intrinsics.j(observableInterface, "<this>");
        Intrinsics.j(observer, "observer");
        observableInterface.subscribe(observer, e.e(MapEvents.RESOURCE_REQUEST));
    }

    public static final void subscribeSourceAdded(@NotNull ObservableInterface observableInterface, @NotNull Observer observer) {
        Intrinsics.j(observableInterface, "<this>");
        Intrinsics.j(observer, "observer");
        observableInterface.subscribe(observer, e.e(MapEvents.SOURCE_ADDED));
    }

    public static final void subscribeSourceDataLoaded(@NotNull ObservableInterface observableInterface, @NotNull Observer observer) {
        Intrinsics.j(observableInterface, "<this>");
        Intrinsics.j(observer, "observer");
        observableInterface.subscribe(observer, e.e(MapEvents.SOURCE_DATA_LOADED));
    }

    public static final void subscribeSourceRemoved(@NotNull ObservableInterface observableInterface, @NotNull Observer observer) {
        Intrinsics.j(observableInterface, "<this>");
        Intrinsics.j(observer, "observer");
        observableInterface.subscribe(observer, e.e(MapEvents.SOURCE_REMOVED));
    }

    public static final void subscribeStyleDataLoaded(@NotNull ObservableInterface observableInterface, @NotNull Observer observer) {
        Intrinsics.j(observableInterface, "<this>");
        Intrinsics.j(observer, "observer");
        observableInterface.subscribe(observer, e.e(MapEvents.STYLE_DATA_LOADED));
    }

    public static final void subscribeStyleImageMissing(@NotNull ObservableInterface observableInterface, @NotNull Observer observer) {
        Intrinsics.j(observableInterface, "<this>");
        Intrinsics.j(observer, "observer");
        observableInterface.subscribe(observer, e.e(MapEvents.STYLE_IMAGE_MISSING));
    }

    public static final void subscribeStyleImageUnused(@NotNull ObservableInterface observableInterface, @NotNull Observer observer) {
        Intrinsics.j(observableInterface, "<this>");
        Intrinsics.j(observer, "observer");
        observableInterface.subscribe(observer, e.e(MapEvents.STYLE_IMAGE_REMOVE_UNUSED));
    }

    public static final void subscribeStyleLoaded(@NotNull ObservableInterface observableInterface, @NotNull Observer observer) {
        Intrinsics.j(observableInterface, "<this>");
        Intrinsics.j(observer, "observer");
        observableInterface.subscribe(observer, e.e(MapEvents.STYLE_LOADED));
    }

    public static final void unsubscribeCameraChange(@NotNull ObservableInterface observableInterface, @NotNull Observer observer) {
        Intrinsics.j(observableInterface, "<this>");
        Intrinsics.j(observer, "observer");
        observableInterface.unsubscribe(observer, e.e(MapEvents.CAMERA_CHANGED));
    }

    public static final void unsubscribeMapIdle(@NotNull ObservableInterface observableInterface, @NotNull Observer observer) {
        Intrinsics.j(observableInterface, "<this>");
        Intrinsics.j(observer, "observer");
        observableInterface.unsubscribe(observer, e.e(MapEvents.MAP_IDLE));
    }

    public static final void unsubscribeMapLoaded(@NotNull ObservableInterface observableInterface, @NotNull Observer observer) {
        Intrinsics.j(observableInterface, "<this>");
        Intrinsics.j(observer, "observer");
        observableInterface.unsubscribe(observer, e.e(MapEvents.MAP_LOADED));
    }

    public static final void unsubscribeMapLoadingError(@NotNull ObservableInterface observableInterface, @NotNull Observer observer) {
        Intrinsics.j(observableInterface, "<this>");
        Intrinsics.j(observer, "observer");
        observableInterface.unsubscribe(observer, e.e(MapEvents.MAP_LOADING_ERROR));
    }

    public static final void unsubscribeRenderFrameFinished(@NotNull ObservableInterface observableInterface, @NotNull Observer observer) {
        Intrinsics.j(observableInterface, "<this>");
        Intrinsics.j(observer, "observer");
        observableInterface.unsubscribe(observer, e.e(MapEvents.RENDER_FRAME_FINISHED));
    }

    public static final void unsubscribeRenderFrameStarted(@NotNull ObservableInterface observableInterface, @NotNull Observer observer) {
        Intrinsics.j(observableInterface, "<this>");
        Intrinsics.j(observer, "observer");
        observableInterface.unsubscribe(observer, e.e(MapEvents.RENDER_FRAME_STARTED));
    }

    public static final void unsubscribeResourceRequest(@NotNull ObservableInterface observableInterface, @NotNull Observer observer) {
        Intrinsics.j(observableInterface, "<this>");
        Intrinsics.j(observer, "observer");
        observableInterface.unsubscribe(observer, e.e(MapEvents.RESOURCE_REQUEST));
    }

    public static final void unsubscribeSourceAdded(@NotNull ObservableInterface observableInterface, @NotNull Observer observer) {
        Intrinsics.j(observableInterface, "<this>");
        Intrinsics.j(observer, "observer");
        observableInterface.unsubscribe(observer, e.e(MapEvents.SOURCE_ADDED));
    }

    public static final void unsubscribeSourceDataLoaded(@NotNull ObservableInterface observableInterface, @NotNull Observer observer) {
        Intrinsics.j(observableInterface, "<this>");
        Intrinsics.j(observer, "observer");
        observableInterface.unsubscribe(observer, e.e(MapEvents.SOURCE_DATA_LOADED));
    }

    public static final void unsubscribeSourceRemoved(@NotNull ObservableInterface observableInterface, @NotNull Observer observer) {
        Intrinsics.j(observableInterface, "<this>");
        Intrinsics.j(observer, "observer");
        observableInterface.unsubscribe(observer, e.e(MapEvents.SOURCE_REMOVED));
    }

    public static final void unsubscribeStyleDataFinished(@NotNull ObservableInterface observableInterface, @NotNull Observer observer) {
        Intrinsics.j(observableInterface, "<this>");
        Intrinsics.j(observer, "observer");
        observableInterface.unsubscribe(observer, e.e(MapEvents.STYLE_DATA_LOADED));
    }

    public static final void unsubscribeStyleImageMissing(@NotNull ObservableInterface observableInterface, @NotNull Observer observer) {
        Intrinsics.j(observableInterface, "<this>");
        Intrinsics.j(observer, "observer");
        observableInterface.unsubscribe(observer, e.e(MapEvents.STYLE_IMAGE_MISSING));
    }

    public static final void unsubscribeStyleImageUnused(@NotNull ObservableInterface observableInterface, @NotNull Observer observer) {
        Intrinsics.j(observableInterface, "<this>");
        Intrinsics.j(observer, "observer");
        observableInterface.unsubscribe(observer, e.e(MapEvents.STYLE_IMAGE_REMOVE_UNUSED));
    }

    public static final void unsubscribeStyleLoaded(@NotNull ObservableInterface observableInterface, @NotNull Observer observer) {
        Intrinsics.j(observableInterface, "<this>");
        Intrinsics.j(observer, "observer");
        observableInterface.unsubscribe(observer, e.e(MapEvents.STYLE_LOADED));
    }

    @NotNull
    public static final String validEnumValue(@NotNull Map<String, ? extends Value> map, @NotNull String name) {
        Intrinsics.j(map, "<this>");
        Intrinsics.j(name, "name");
        String strNonNullString = nonNullString(map, name);
        Locale US = Locale.US;
        Intrinsics.i(US, "US");
        if (strNonNullString == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        String upperCase = strNonNullString.toUpperCase(US);
        Intrinsics.i(upperCase, "(this as java.lang.String).toUpperCase(locale)");
        return m.E(upperCase, DASH, UNDERLINE, false, 4, null);
    }
}
