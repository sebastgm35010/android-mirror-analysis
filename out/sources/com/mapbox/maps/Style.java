package com.mapbox.maps;

import android.graphics.Bitmap;
import androidx.annotation.WorkerThread;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.bindgen.None;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Feature;
import com.mapbox.maps.extension.style.StyleInterface;
import com.mapbox.maps.plugin.locationcomponent.ModelSourceWrapper;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.httpapi.SDKConfigParams;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u0084\u00012\u00020\u0001:\u0004\u0084\u0001\u0085\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J$\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J*\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\bJ\"\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014J*\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\bJ.\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J&\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J$\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020!H\u0016J.\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016JZ\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J&\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010,\u001a\u00020\u001d2\b\u0010-\u001a\u0004\u0018\u00010\u001aH\u0016J$\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010/\u001a\u00020\r2\u0006\u00100\u001a\u00020\rH\u0017J$\u00101\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\rH\u0002J\u0010\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\rH\u0016J\b\u00108\u001a\u000209H\u0016J\u0012\u0010:\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\rH\u0016J\b\u0010;\u001a\u00020\rH\u0016J\u001c\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u001d0\f2\u0006\u0010\u0016\u001a\u00020\rH\u0016J\u0018\u0010=\u001a\u0002062\u0006\u0010\u0016\u001a\u00020\r2\u0006\u00107\u001a\u00020\rH\u0016J\u000e\u0010>\u001a\b\u0012\u0004\u0012\u00020?0&H\u0016J\u0010\u0010@\u001a\u0002062\u0006\u00107\u001a\u00020\rH\u0016J\u0018\u0010@\u001a\u0002062\u0006\u0010A\u001a\u00020\r2\u0006\u00107\u001a\u00020\rH\u0017J\u000e\u0010B\u001a\b\u0012\u0004\u0012\u00020?0CH\u0017J\u0010\u0010D\u001a\u0002062\u0006\u00107\u001a\u00020\rH\u0016J\u001c\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u001d0\f2\u0006\u0010\u001f\u001a\u00020\rH\u0016J\u0018\u0010F\u001a\u0002062\u0006\u0010\u001f\u001a\u00020\r2\u0006\u00107\u001a\u00020\rH\u0016J\u000e\u0010G\u001a\b\u0012\u0004\u0012\u00020?0&H\u0016J\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\r0&J\u0010\u0010I\u001a\u0002062\u0006\u00107\u001a\u00020\rH\u0016J\b\u0010J\u001a\u00020KH\u0016J\b\u0010L\u001a\u00020\rH\u0016J\u0010\u0010M\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\rH\u0016J\u0010\u0010N\u001a\u00020\b2\u0006\u0010/\u001a\u00020\rH\u0017J$\u0010O\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010P\u001a\u00020QH\u0016J$\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010S\u001a\u00020TH\u0016J\u001c\u0010U\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\u0016\u001a\u00020\rH\u0016J\b\u0010V\u001a\u00020\bH\u0016J\b\u0010W\u001a\u00020\bH\u0016J\r\u0010X\u001a\u000203H\u0000¢\u0006\u0002\bYJ&\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u0016\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u001c\u0010[\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u000f\u001a\u00020\rH\u0016J\u001c\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u0016\u001a\u00020\rH\u0016J\u001c\u0010]\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010/\u001a\u00020\rH\u0017J\u001c\u0010^\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u001f\u001a\u00020\rH\u0016J\u001c\u0010_\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J$\u0010`\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u00107\u001a\u00020\r2\u0006\u0010a\u001a\u00020\u001dH\u0016J2\u0010b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010S\u001a\u00020T2\f\u0010c\u001a\b\u0012\u0004\u0012\u00020d0CH\u0016J$\u0010e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010f\u001a\u00020gH\u0017J,\u0010e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010h\u001a\u00020\r2\u0006\u0010f\u001a\u00020gH\u0017J\u0010\u0010i\u001a\u0002032\u0006\u0010j\u001a\u00020\rH\u0016J$\u0010k\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J,\u0010l\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u00107\u001a\u00020\r2\u0006\u0010a\u001a\u00020\u001dH\u0016J\u001c\u0010m\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010,\u001a\u00020\u001dH\u0016J$\u0010n\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010A\u001a\u00020\r2\u0006\u0010o\u001a\u00020\u001dH\u0016J,\u0010n\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010A\u001a\u00020\r2\u0006\u00107\u001a\u00020\r2\u0006\u0010a\u001a\u00020\u001dH\u0017J\u001c\u0010p\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010q\u001a\u00020\u001dH\u0017J\u001c\u0010r\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J$\u0010s\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u00107\u001a\u00020\r2\u0006\u0010a\u001a\u00020\u001dH\u0016J$\u0010t\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J,\u0010u\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u00107\u001a\u00020\r2\u0006\u0010a\u001a\u00020\u001dH\u0016J\u001c\u0010v\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J$\u0010w\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u00107\u001a\u00020\r2\u0006\u0010a\u001a\u00020\u001dH\u0016J\u0010\u0010x\u001a\u0002032\u0006\u0010y\u001a\u00020KH\u0016J\u0010\u0010z\u001a\u0002032\u0006\u0010{\u001a\u00020\rH\u0016J\u0010\u0010|\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\rH\u0016J\u0010\u0010}\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\rH\u0016J \u0010~\u001a\u0002032\u0007\u0010\u007f\u001a\u00030\u0080\u00012\r\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\r0CH\u0016J\u0012\u0010\u0082\u0001\u001a\u0002032\u0007\u0010\u007f\u001a\u00030\u0080\u0001H\u0016J!\u0010\u0082\u0001\u001a\u0002032\u0007\u0010\u007f\u001a\u00030\u0080\u00012\r\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\r0CH\u0016J%\u0010\u0083\u0001\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0086\u0001"}, d2 = {"Lcom/mapbox/maps/Style;", "Lcom/mapbox/maps/extension/style/StyleInterface;", "styleManager", "Lcom/mapbox/maps/StyleManagerInterface;", "pixelRatio", "", "(Lcom/mapbox/maps/StyleManagerInterface;F)V", "isStyleValid", "", "getPixelRatio", "()F", "addImage", "Lcom/mapbox/bindgen/Expected;", "", "Lcom/mapbox/bindgen/None;", "imageId", "bitmap", "Landroid/graphics/Bitmap;", "sdf", "image", "Lcom/mapbox/maps/Image;", "addPersistentStyleCustomLayer", "layerId", "layerHost", "Lcom/mapbox/maps/CustomLayerHost;", "layerPosition", "Lcom/mapbox/maps/LayerPosition;", "addPersistentStyleLayer", "properties", "Lcom/mapbox/bindgen/Value;", "addStyleCustomGeometrySource", "sourceId", "options", "Lcom/mapbox/maps/CustomGeometrySourceOptions;", "addStyleCustomLayer", "addStyleImage", "scale", "stretchX", "", "Lcom/mapbox/maps/ImageStretches;", "stretchY", "content", "Lcom/mapbox/maps/ImageContent;", "addStyleLayer", "parameters", "position", "addStyleModel", "modelId", "modelUri", "addStyleSource", "checkNativeStyle", "", "methodName", "getStyleAtmosphereProperty", "Lcom/mapbox/maps/StylePropertyValue;", "property", "getStyleDefaultCamera", "Lcom/mapbox/maps/CameraOptions;", "getStyleImage", "getStyleJSON", "getStyleLayerProperties", "getStyleLayerProperty", "getStyleLayers", "Lcom/mapbox/maps/StyleObjectInfo;", "getStyleLightProperty", "id", "getStyleLights", "", "getStyleProjectionProperty", "getStyleSourceProperties", "getStyleSourceProperty", "getStyleSources", "getStyleSourcesAttribution", "getStyleTerrainProperty", "getStyleTransition", "Lcom/mapbox/maps/TransitionOptions;", "getStyleURI", "hasStyleImage", "hasStyleModel", "invalidateStyleCustomGeometrySourceRegion", "coordinateBounds", "Lcom/mapbox/maps/CoordinateBounds;", "invalidateStyleCustomGeometrySourceTile", "tileId", "Lcom/mapbox/maps/CanonicalTileID;", "isStyleLayerPersistent", "isStyleLoaded", SDKConfigParams.KEY_IS_VALID, "markInvalid", "markInvalid$sdk_publicRelease", "moveStyleLayer", "removeStyleImage", "removeStyleLayer", "removeStyleModel", "removeStyleSource", "setStyleAtmosphere", "setStyleAtmosphereProperty", EasyDriveProp.VALUE, "setStyleCustomGeometrySourceTileData", "featureCollection", "Lcom/mapbox/geojson/Feature;", "setStyleGeoJSONSourceData", "data", "Lcom/mapbox/maps/GeoJSONSourceData;", "dataId", "setStyleJSON", "json", "setStyleLayerProperties", "setStyleLayerProperty", "setStyleLight", "setStyleLightProperty", ToastUtils.MODE.LIGHT, "setStyleLights", "lights", "setStyleProjection", "setStyleProjectionProperty", "setStyleSourceProperties", "setStyleSourceProperty", "setStyleTerrain", "setStyleTerrainProperty", "setStyleTransition", "transitionOptions", "setStyleURI", ModelSourceWrapper.URL, "styleLayerExists", "styleSourceExists", "subscribe", "observer", "Lcom/mapbox/maps/Observer;", com.umeng.analytics.pro.f.ax, "unsubscribe", "updateStyleImageSourceImage", "Companion", "OnStyleLoaded", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Style implements StyleInterface {

    @NotNull
    public static final String DARK = "mapbox://styles/mapbox/dark-v10";

    @NotNull
    public static final String LIGHT = "mapbox://styles/mapbox/light-v10";

    @NotNull
    public static final String MAPBOX_STREETS = "mapbox://styles/mapbox/streets-v11";

    @NotNull
    public static final String OUTDOORS = "mapbox://styles/mapbox/outdoors-v11";

    @NotNull
    public static final String SATELLITE = "mapbox://styles/mapbox/satellite-v9";

    @NotNull
    public static final String SATELLITE_STREETS = "mapbox://styles/mapbox/satellite-streets-v11";

    @NotNull
    private static final String TAG = "Mbgl-Style";

    @NotNull
    public static final String TRAFFIC_DAY = "mapbox://styles/mapbox/traffic-day-v2";

    @NotNull
    public static final String TRAFFIC_NIGHT = "mapbox://styles/mapbox/traffic-night-v2";
    private volatile boolean isStyleValid;
    private final float pixelRatio;

    @NotNull
    private StyleManagerInterface styleManager;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/mapbox/maps/Style$OnStyleLoaded;", "", "onStyleLoaded", "", TtmlNode.TAG_STYLE, "Lcom/mapbox/maps/Style;", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface OnStyleLoaded {
        void onStyleLoaded(@NotNull Style style);
    }

    public Style(@NotNull StyleManagerInterface styleManager, float f7) {
        Intrinsics.j(styleManager, "styleManager");
        this.styleManager = styleManager;
        this.pixelRatio = f7;
        this.isStyleValid = true;
    }

    private final void checkNativeStyle(String methodName) {
        ThreadChecker.INSTANCE.throwIfNotMainThread();
        if (this.isStyleValid) {
            return;
        }
        MapboxLogger.logW(TAG, "Style object (accessing " + methodName + ") should not be stored and used after MapView is destroyed or new style has been loaded.");
    }

    @NotNull
    public final Expected<String, None> addImage(@NotNull String imageId, @NotNull Image image, boolean sdf) {
        Intrinsics.j(imageId, "imageId");
        Intrinsics.j(image, "image");
        return addStyleImage(imageId, getPixelRatio(), image, sdf, kotlin.collections.f.k(), kotlin.collections.f.k(), null);
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> addPersistentStyleCustomLayer(@NotNull String layerId, @NotNull CustomLayerHost layerHost, @Nullable LayerPosition layerPosition) {
        Intrinsics.j(layerId, "layerId");
        Intrinsics.j(layerHost, "layerHost");
        checkNativeStyle("addPersistentStyleCustomLayer");
        Expected<String, None> expectedAddPersistentStyleCustomLayer = this.styleManager.addPersistentStyleCustomLayer(layerId, layerHost, layerPosition);
        Intrinsics.i(expectedAddPersistentStyleCustomLayer, "styleManager.addPersiste…layerHost, layerPosition)");
        return expectedAddPersistentStyleCustomLayer;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> addPersistentStyleLayer(@NotNull Value properties, @Nullable LayerPosition layerPosition) {
        Intrinsics.j(properties, "properties");
        checkNativeStyle("addPersistentStyleLayer");
        Expected<String, None> expectedAddPersistentStyleLayer = this.styleManager.addPersistentStyleLayer(properties, layerPosition);
        Intrinsics.i(expectedAddPersistentStyleLayer, "styleManager.addPersiste…roperties, layerPosition)");
        return expectedAddPersistentStyleLayer;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> addStyleCustomGeometrySource(@NotNull String sourceId, @NotNull CustomGeometrySourceOptions options) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(options, "options");
        checkNativeStyle("addStyleCustomGeometrySource");
        Expected<String, None> expectedAddStyleCustomGeometrySource = this.styleManager.addStyleCustomGeometrySource(sourceId, options);
        Intrinsics.i(expectedAddStyleCustomGeometrySource, "styleManager.addStyleCus…Source(sourceId, options)");
        return expectedAddStyleCustomGeometrySource;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> addStyleCustomLayer(@NotNull String layerId, @NotNull CustomLayerHost layerHost, @Nullable LayerPosition layerPosition) {
        Intrinsics.j(layerId, "layerId");
        Intrinsics.j(layerHost, "layerHost");
        checkNativeStyle("addStyleCustomLayer");
        Expected<String, None> expectedAddStyleCustomLayer = this.styleManager.addStyleCustomLayer(layerId, layerHost, layerPosition);
        Intrinsics.i(expectedAddStyleCustomLayer, "styleManager.addStyleCus…layerHost, layerPosition)");
        return expectedAddStyleCustomLayer;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> addStyleImage(@NotNull String imageId, float scale, @NotNull Image image, boolean sdf, @NotNull List<ImageStretches> stretchX, @NotNull List<ImageStretches> stretchY, @Nullable ImageContent content) {
        Intrinsics.j(imageId, "imageId");
        Intrinsics.j(image, "image");
        Intrinsics.j(stretchX, "stretchX");
        Intrinsics.j(stretchY, "stretchY");
        checkNativeStyle("addStyleImage");
        Expected<String, None> expectedAddStyleImage = this.styleManager.addStyleImage(imageId, scale, image, sdf, stretchX, stretchY, content);
        Intrinsics.i(expectedAddStyleImage, "styleManager.addStyleIma…tchY,\n      content\n    )");
        return expectedAddStyleImage;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> addStyleLayer(@NotNull Value parameters, @Nullable LayerPosition position) {
        Intrinsics.j(parameters, "parameters");
        checkNativeStyle("addStyleLayer");
        Expected<String, None> expectedAddStyleLayer = this.styleManager.addStyleLayer(parameters, position);
        Intrinsics.i(expectedAddStyleLayer, "styleManager.addStyleLayer(parameters, position)");
        return expectedAddStyleLayer;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @MapboxExperimental
    @NotNull
    public Expected<String, None> addStyleModel(@NotNull String modelId, @NotNull String modelUri) {
        Intrinsics.j(modelId, "modelId");
        Intrinsics.j(modelUri, "modelUri");
        checkNativeStyle("addStyleModel");
        Expected<String, None> expectedAddStyleModel = this.styleManager.addStyleModel(modelId, modelUri);
        Intrinsics.i(expectedAddStyleModel, "styleManager.addStyleModel(modelId, modelUri)");
        return expectedAddStyleModel;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> addStyleSource(@NotNull String sourceId, @NotNull Value properties) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(properties, "properties");
        checkNativeStyle("addStyleSource");
        Expected<String, None> expectedAddStyleSource = this.styleManager.addStyleSource(sourceId, properties);
        Intrinsics.i(expectedAddStyleSource, "styleManager.addStyleSource(sourceId, properties)");
        return expectedAddStyleSource;
    }

    @Override // com.mapbox.maps.extension.style.StyleInterface
    public float getPixelRatio() {
        return this.pixelRatio;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public StylePropertyValue getStyleAtmosphereProperty(@NotNull String property) {
        Intrinsics.j(property, "property");
        checkNativeStyle("getStyleAtmosphereProperty");
        StylePropertyValue styleAtmosphereProperty = this.styleManager.getStyleAtmosphereProperty(property);
        Intrinsics.i(styleAtmosphereProperty, "styleManager.getStyleAtmosphereProperty(property)");
        return styleAtmosphereProperty;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public CameraOptions getStyleDefaultCamera() {
        checkNativeStyle("getStyleDefaultCamera");
        CameraOptions styleDefaultCamera = this.styleManager.getStyleDefaultCamera();
        Intrinsics.i(styleDefaultCamera, "styleManager.styleDefaultCamera");
        return styleDefaultCamera;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @Nullable
    public Image getStyleImage(@NotNull String imageId) {
        Intrinsics.j(imageId, "imageId");
        checkNativeStyle("getStyleImage");
        return this.styleManager.getStyleImage(imageId);
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public String getStyleJSON() {
        checkNativeStyle("getStyleJSON");
        String styleJSON = this.styleManager.getStyleJSON();
        Intrinsics.i(styleJSON, "styleManager.styleJSON");
        return styleJSON;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, Value> getStyleLayerProperties(@NotNull String layerId) {
        Intrinsics.j(layerId, "layerId");
        checkNativeStyle("getStyleLayerProperties");
        Expected<String, Value> styleLayerProperties = this.styleManager.getStyleLayerProperties(layerId);
        Intrinsics.i(styleLayerProperties, "styleManager.getStyleLayerProperties(layerId)");
        return styleLayerProperties;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public StylePropertyValue getStyleLayerProperty(@NotNull String layerId, @NotNull String property) {
        Intrinsics.j(layerId, "layerId");
        Intrinsics.j(property, "property");
        checkNativeStyle("getStyleLayerProperty");
        StylePropertyValue styleLayerProperty = this.styleManager.getStyleLayerProperty(layerId, property);
        Intrinsics.i(styleLayerProperty, "styleManager.getStyleLay…operty(layerId, property)");
        return styleLayerProperty;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public List<StyleObjectInfo> getStyleLayers() {
        checkNativeStyle("getStyleLayers");
        List<StyleObjectInfo> styleLayers = this.styleManager.getStyleLayers();
        Intrinsics.i(styleLayers, "styleManager.styleLayers");
        return styleLayers;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public StylePropertyValue getStyleLightProperty(@NotNull String property) {
        Intrinsics.j(property, "property");
        checkNativeStyle("getStyleLightProperty");
        StylePropertyValue styleLightProperty = this.styleManager.getStyleLightProperty(property);
        Intrinsics.i(styleLightProperty, "styleManager.getStyleLightProperty(property)");
        return styleLightProperty;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @MapboxExperimental
    @NotNull
    public List<StyleObjectInfo> getStyleLights() {
        return new ArrayList(0);
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public StylePropertyValue getStyleProjectionProperty(@NotNull String property) {
        Intrinsics.j(property, "property");
        checkNativeStyle("getStyleProjectionProperty");
        StylePropertyValue styleProjectionProperty = this.styleManager.getStyleProjectionProperty(property);
        Intrinsics.i(styleProjectionProperty, "styleManager.getStyleProjectionProperty(property)");
        return styleProjectionProperty;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, Value> getStyleSourceProperties(@NotNull String sourceId) {
        Intrinsics.j(sourceId, "sourceId");
        checkNativeStyle("getStyleSourceProperties");
        Expected<String, Value> styleSourceProperties = this.styleManager.getStyleSourceProperties(sourceId);
        Intrinsics.i(styleSourceProperties, "styleManager.getStyleSourceProperties(sourceId)");
        return styleSourceProperties;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public StylePropertyValue getStyleSourceProperty(@NotNull String sourceId, @NotNull String property) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(property, "property");
        StylePropertyValue styleSourceProperty = this.styleManager.getStyleSourceProperty(sourceId, property);
        Intrinsics.i(styleSourceProperty, "styleManager.getStyleSou…perty(sourceId, property)");
        return styleSourceProperty;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public List<StyleObjectInfo> getStyleSources() {
        checkNativeStyle("getStyleSources");
        List<StyleObjectInfo> styleSources = this.styleManager.getStyleSources();
        Intrinsics.i(styleSources, "styleManager.styleSources");
        return styleSources;
    }

    @NotNull
    public final List<String> getStyleSourcesAttribution() {
        checkNativeStyle("getStyleSourcesAttribution");
        List<StyleObjectInfo> styleSources = getStyleSources();
        ArrayList arrayList = new ArrayList();
        Iterator<StyleObjectInfo> it = styleSources.iterator();
        while (it.hasNext()) {
            String id = it.next().getId();
            Intrinsics.i(id, "sourceId.id");
            Expected<String, Value> styleSourceProperties = getStyleSourceProperties(id);
            if (styleSourceProperties.isValue()) {
                Value value = styleSourceProperties.getValue();
                Object contents = value == null ? null : value.getContents();
                if (contents == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.util.HashMap<kotlin.String, com.mapbox.bindgen.Value>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.String, com.mapbox.bindgen.Value> }");
                }
                arrayList.add(String.valueOf(((HashMap) contents).get("attribution")));
            }
        }
        return arrayList;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public StylePropertyValue getStyleTerrainProperty(@NotNull String property) {
        Intrinsics.j(property, "property");
        checkNativeStyle("getStyleTerrainProperty");
        StylePropertyValue styleTerrainProperty = this.styleManager.getStyleTerrainProperty(property);
        Intrinsics.i(styleTerrainProperty, "styleManager.getStyleTerrainProperty(property)");
        return styleTerrainProperty;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public TransitionOptions getStyleTransition() {
        checkNativeStyle("getStyleTransition");
        TransitionOptions styleTransition = this.styleManager.getStyleTransition();
        Intrinsics.i(styleTransition, "styleManager.styleTransition");
        return styleTransition;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public String getStyleURI() {
        checkNativeStyle("getStyleURI");
        String styleURI = this.styleManager.getStyleURI();
        Intrinsics.i(styleURI, "styleManager.styleURI");
        return styleURI;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    public boolean hasStyleImage(@NotNull String imageId) {
        Intrinsics.j(imageId, "imageId");
        checkNativeStyle("hasStyleImage");
        return this.styleManager.hasStyleImage(imageId);
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @MapboxExperimental
    public boolean hasStyleModel(@NotNull String modelId) {
        Intrinsics.j(modelId, "modelId");
        checkNativeStyle("hasStyleModel");
        return this.styleManager.hasStyleModel(modelId);
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> invalidateStyleCustomGeometrySourceRegion(@NotNull String sourceId, @NotNull CoordinateBounds coordinateBounds) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(coordinateBounds, "coordinateBounds");
        checkNativeStyle("invalidateStyleCustomGeometrySourceRegion");
        Expected<String, None> expectedInvalidateStyleCustomGeometrySourceRegion = this.styleManager.invalidateStyleCustomGeometrySourceRegion(sourceId, coordinateBounds);
        Intrinsics.i(expectedInvalidateStyleCustomGeometrySourceRegion, "styleManager.invalidateS…urceId, coordinateBounds)");
        return expectedInvalidateStyleCustomGeometrySourceRegion;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> invalidateStyleCustomGeometrySourceTile(@NotNull String sourceId, @NotNull CanonicalTileID tileId) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(tileId, "tileId");
        checkNativeStyle("invalidateStyleCustomGeometrySourceTile");
        Expected<String, None> expectedInvalidateStyleCustomGeometrySourceTile = this.styleManager.invalidateStyleCustomGeometrySourceTile(sourceId, tileId);
        Intrinsics.i(expectedInvalidateStyleCustomGeometrySourceTile, "styleManager.invalidateS…rceTile(sourceId, tileId)");
        return expectedInvalidateStyleCustomGeometrySourceTile;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, Boolean> isStyleLayerPersistent(@NotNull String layerId) {
        Intrinsics.j(layerId, "layerId");
        checkNativeStyle("isStyleLayerPersistent");
        Expected<String, Boolean> expectedIsStyleLayerPersistent = this.styleManager.isStyleLayerPersistent(layerId);
        Intrinsics.i(expectedIsStyleLayerPersistent, "styleManager.isStyleLayerPersistent(layerId)");
        return expectedIsStyleLayerPersistent;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    public boolean isStyleLoaded() {
        checkNativeStyle("isStyleLoaded");
        return this.styleManager.isStyleLoaded();
    }

    @Override // com.mapbox.maps.extension.style.StyleInterface
    /* JADX INFO: renamed from: isValid, reason: from getter */
    public boolean getIsStyleValid() {
        return this.isStyleValid;
    }

    public final void markInvalid$sdk_publicRelease() {
        this.isStyleValid = false;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> moveStyleLayer(@NotNull String layerId, @Nullable LayerPosition layerPosition) {
        Intrinsics.j(layerId, "layerId");
        checkNativeStyle("moveStyleLayer");
        Expected<String, None> expectedMoveStyleLayer = this.styleManager.moveStyleLayer(layerId, layerPosition);
        Intrinsics.i(expectedMoveStyleLayer, "styleManager.moveStyleLa…r(layerId, layerPosition)");
        return expectedMoveStyleLayer;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> removeStyleImage(@NotNull String imageId) {
        Intrinsics.j(imageId, "imageId");
        checkNativeStyle("removeStyleImage");
        Expected<String, None> expectedRemoveStyleImage = this.styleManager.removeStyleImage(imageId);
        Intrinsics.i(expectedRemoveStyleImage, "styleManager.removeStyleImage(imageId)");
        return expectedRemoveStyleImage;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> removeStyleLayer(@NotNull String layerId) {
        Intrinsics.j(layerId, "layerId");
        checkNativeStyle("removeStyleLayer");
        Expected<String, None> expectedRemoveStyleLayer = this.styleManager.removeStyleLayer(layerId);
        Intrinsics.i(expectedRemoveStyleLayer, "styleManager.removeStyleLayer(layerId)");
        return expectedRemoveStyleLayer;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @MapboxExperimental
    @NotNull
    public Expected<String, None> removeStyleModel(@NotNull String modelId) {
        Intrinsics.j(modelId, "modelId");
        checkNativeStyle("removeStyleModel");
        Expected<String, None> expectedRemoveStyleModel = this.styleManager.removeStyleModel(modelId);
        Intrinsics.i(expectedRemoveStyleModel, "styleManager.removeStyleModel(modelId)");
        return expectedRemoveStyleModel;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> removeStyleSource(@NotNull String sourceId) {
        Intrinsics.j(sourceId, "sourceId");
        checkNativeStyle("removeStyleSource");
        Expected<String, None> expectedRemoveStyleSource = this.styleManager.removeStyleSource(sourceId);
        Intrinsics.i(expectedRemoveStyleSource, "styleManager.removeStyleSource(sourceId)");
        return expectedRemoveStyleSource;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> setStyleAtmosphere(@NotNull Value properties) {
        Intrinsics.j(properties, "properties");
        checkNativeStyle("setStyleAtmosphere");
        Expected<String, None> styleAtmosphere = this.styleManager.setStyleAtmosphere(properties);
        Intrinsics.i(styleAtmosphere, "styleManager.setStyleAtmosphere(properties)");
        return styleAtmosphere;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> setStyleAtmosphereProperty(@NotNull String property, @NotNull Value value) {
        Intrinsics.j(property, "property");
        Intrinsics.j(value, "value");
        checkNativeStyle("setStyleAtmosphereProperty");
        Expected<String, None> styleAtmosphereProperty = this.styleManager.setStyleAtmosphereProperty(property, value);
        Intrinsics.i(styleAtmosphereProperty, "styleManager.setStyleAtm…Property(property, value)");
        return styleAtmosphereProperty;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> setStyleCustomGeometrySourceTileData(@NotNull String sourceId, @NotNull CanonicalTileID tileId, @NotNull List<Feature> featureCollection) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(tileId, "tileId");
        Intrinsics.j(featureCollection, "featureCollection");
        checkNativeStyle("setStyleCustomGeometrySourceTileData");
        Expected<String, None> styleCustomGeometrySourceTileData = this.styleManager.setStyleCustomGeometrySourceTileData(sourceId, tileId, featureCollection);
        Intrinsics.i(styleCustomGeometrySourceTileData, "styleManager.setStyleCus…ileId, featureCollection)");
        return styleCustomGeometrySourceTileData;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @Deprecated(message = "This method will be removed in the next major release.", replaceWith = @ReplaceWith(expression = "setStyleGeoJSONSourceData(sourceId, dataId, data)", imports = {}))
    @WorkerThread
    @NotNull
    public Expected<String, None> setStyleGeoJSONSourceData(@NotNull String sourceId, @NotNull GeoJSONSourceData data) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(data, "data");
        if (!this.isStyleValid) {
            MapboxLogger.logW(TAG, "Style object (accessing setStyleGeoJSONSourceData) should not be stored and used after MapView is destroyed or new style has been loaded.");
        }
        Expected<String, None> styleGeoJSONSourceData = this.styleManager.setStyleGeoJSONSourceData(sourceId, data);
        Intrinsics.i(styleGeoJSONSourceData, "styleManager.setStyleGeo…ourceData(sourceId, data)");
        return styleGeoJSONSourceData;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    public void setStyleJSON(@NotNull String json) {
        Intrinsics.j(json, "json");
        checkNativeStyle("setStyleJSON");
        this.styleManager.setStyleJSON(json);
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> setStyleLayerProperties(@NotNull String layerId, @NotNull Value properties) {
        Intrinsics.j(layerId, "layerId");
        Intrinsics.j(properties, "properties");
        checkNativeStyle("setStyleLayerProperties");
        Expected<String, None> styleLayerProperties = this.styleManager.setStyleLayerProperties(layerId, properties);
        Intrinsics.i(styleLayerProperties, "styleManager.setStyleLay…ties(layerId, properties)");
        return styleLayerProperties;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> setStyleLayerProperty(@NotNull String layerId, @NotNull String property, @NotNull Value value) {
        Intrinsics.j(layerId, "layerId");
        Intrinsics.j(property, "property");
        Intrinsics.j(value, "value");
        checkNativeStyle("setStyleLayerProperty");
        Expected<String, None> styleLayerProperty = this.styleManager.setStyleLayerProperty(layerId, property, value);
        Intrinsics.i(styleLayerProperty, "styleManager.setStyleLay…layerId, property, value)");
        return styleLayerProperty;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> setStyleLight(@NotNull Value parameters) {
        Intrinsics.j(parameters, "parameters");
        checkNativeStyle("setStyleLight");
        Expected<String, None> styleLight = this.styleManager.setStyleLight(parameters);
        Intrinsics.i(styleLight, "styleManager.setStyleLight(parameters)");
        return styleLight;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> setStyleLightProperty(@NotNull String id, @NotNull Value light) {
        Intrinsics.j(id, "id");
        Intrinsics.j(light, "light");
        checkNativeStyle("setStyleLightProperty");
        Expected<String, None> styleLightProperty = this.styleManager.setStyleLightProperty(id, light);
        Intrinsics.i(styleLightProperty, "styleManager.setStyleLightProperty(id, light)");
        return styleLightProperty;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @MapboxExperimental
    @NotNull
    public Expected<String, None> setStyleLights(@NotNull Value lights) {
        Intrinsics.j(lights, "lights");
        Expected<String, None> expectedCreateNone = ExpectedFactory.createNone();
        Intrinsics.i(expectedCreateNone, "createNone()");
        return expectedCreateNone;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> setStyleProjection(@NotNull Value properties) {
        Intrinsics.j(properties, "properties");
        checkNativeStyle("setStyleProjection");
        Expected<String, None> styleProjection = this.styleManager.setStyleProjection(properties);
        Intrinsics.i(styleProjection, "styleManager.setStyleProjection(properties)");
        return styleProjection;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> setStyleProjectionProperty(@NotNull String property, @NotNull Value value) {
        Intrinsics.j(property, "property");
        Intrinsics.j(value, "value");
        checkNativeStyle("setStyleProjectionProperty");
        Expected<String, None> styleProjectionProperty = this.styleManager.setStyleProjectionProperty(property, value);
        Intrinsics.i(styleProjectionProperty, "styleManager.setStylePro…Property(property, value)");
        return styleProjectionProperty;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> setStyleSourceProperties(@NotNull String sourceId, @NotNull Value properties) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(properties, "properties");
        checkNativeStyle("setStyleSourceProperties");
        Expected<String, None> styleSourceProperties = this.styleManager.setStyleSourceProperties(sourceId, properties);
        Intrinsics.i(styleSourceProperties, "styleManager.setStyleSou…ies(sourceId, properties)");
        return styleSourceProperties;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> setStyleSourceProperty(@NotNull String sourceId, @NotNull String property, @NotNull Value value) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(property, "property");
        Intrinsics.j(value, "value");
        Expected<String, None> styleSourceProperty = this.styleManager.setStyleSourceProperty(sourceId, property, value);
        Intrinsics.i(styleSourceProperty, "styleManager.setStyleSou…ourceId, property, value)");
        return styleSourceProperty;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> setStyleTerrain(@NotNull Value properties) {
        Intrinsics.j(properties, "properties");
        checkNativeStyle("setStyleTerrain");
        Expected<String, None> styleTerrain = this.styleManager.setStyleTerrain(properties);
        Intrinsics.i(styleTerrain, "styleManager.setStyleTerrain(properties)");
        return styleTerrain;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> setStyleTerrainProperty(@NotNull String property, @NotNull Value value) {
        Intrinsics.j(property, "property");
        Intrinsics.j(value, "value");
        checkNativeStyle("setStyleTerrainProperty");
        Expected<String, None> styleTerrainProperty = this.styleManager.setStyleTerrainProperty(property, value);
        Intrinsics.i(styleTerrainProperty, "styleManager.setStyleTer…Property(property, value)");
        return styleTerrainProperty;
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    public void setStyleTransition(@NotNull TransitionOptions transitionOptions) {
        Intrinsics.j(transitionOptions, "transitionOptions");
        checkNativeStyle("setStyleTransition");
        this.styleManager.setStyleTransition(transitionOptions);
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    public void setStyleURI(@NotNull String uri) {
        Intrinsics.j(uri, "uri");
        checkNativeStyle("setStyleURI");
        this.styleManager.setStyleURI(uri);
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    public boolean styleLayerExists(@NotNull String layerId) {
        Intrinsics.j(layerId, "layerId");
        checkNativeStyle("styleLayerExists");
        return this.styleManager.styleLayerExists(layerId);
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    public boolean styleSourceExists(@NotNull String sourceId) {
        Intrinsics.j(sourceId, "sourceId");
        checkNativeStyle("styleSourceExists");
        return this.styleManager.styleSourceExists(sourceId);
    }

    @Override // com.mapbox.maps.ObservableInterface
    public void subscribe(@NotNull Observer observer, @NotNull List<String> events) {
        Intrinsics.j(observer, "observer");
        Intrinsics.j(events, "events");
        checkNativeStyle("subscribe");
        this.styleManager.subscribe(observer, events);
    }

    @Override // com.mapbox.maps.ObservableInterface
    public void unsubscribe(@NotNull Observer observer, @NotNull List<String> events) {
        Intrinsics.j(observer, "observer");
        Intrinsics.j(events, "events");
        checkNativeStyle("unsubscribe");
        this.styleManager.unsubscribe(observer, events);
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @NotNull
    public Expected<String, None> updateStyleImageSourceImage(@NotNull String sourceId, @NotNull Image image) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(image, "image");
        checkNativeStyle("updateStyleImageSourceImage");
        Expected<String, None> expectedUpdateStyleImageSourceImage = this.styleManager.updateStyleImageSourceImage(sourceId, image);
        Intrinsics.i(expectedUpdateStyleImageSourceImage, "styleManager.updateStyle…rceImage(sourceId, image)");
        return expectedUpdateStyleImageSourceImage;
    }

    @NotNull
    public final Expected<String, None> addImage(@NotNull String imageId, @NotNull Image image) {
        Intrinsics.j(imageId, "imageId");
        Intrinsics.j(image, "image");
        return addImage(imageId, image, false);
    }

    @NotNull
    public final Expected<String, None> addImage(@NotNull String imageId, @NotNull Bitmap bitmap, boolean sdf) {
        Intrinsics.j(imageId, "imageId");
        Intrinsics.j(bitmap, "bitmap");
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        return addImage(imageId, new Image(bitmap.getWidth(), bitmap.getHeight(), byteBufferAllocate.array()), sdf);
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @MapboxExperimental
    @NotNull
    public StylePropertyValue getStyleLightProperty(@NotNull String id, @NotNull String property) {
        Intrinsics.j(id, "id");
        Intrinsics.j(property, "property");
        return new StylePropertyValue(Value.nullValue(), StylePropertyValueKind.UNDEFINED);
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @MapboxExperimental
    @NotNull
    public Expected<String, None> setStyleLightProperty(@NotNull String id, @NotNull String property, @NotNull Value value) {
        Intrinsics.j(id, "id");
        Intrinsics.j(property, "property");
        Intrinsics.j(value, "value");
        Expected<String, None> expectedCreateNone = ExpectedFactory.createNone();
        Intrinsics.i(expectedCreateNone, "createNone()");
        return expectedCreateNone;
    }

    @Override // com.mapbox.maps.ObservableInterface
    public void unsubscribe(@NotNull Observer observer) {
        Intrinsics.j(observer, "observer");
        checkNativeStyle("unsubscribe");
        this.styleManager.unsubscribe(observer);
    }

    @Override // com.mapbox.maps.StyleManagerInterface
    @WorkerThread
    @NotNull
    public Expected<String, None> setStyleGeoJSONSourceData(@NotNull String sourceId, @NotNull String dataId, @NotNull GeoJSONSourceData data) {
        Intrinsics.j(sourceId, "sourceId");
        Intrinsics.j(dataId, "dataId");
        Intrinsics.j(data, "data");
        if (!this.isStyleValid) {
            MapboxLogger.logW(TAG, "Style object (accessing setStyleGeoJSONSourceData) should not be stored and used after MapView is destroyed or new style has been loaded.");
        }
        Expected<String, None> styleGeoJSONSourceData = this.styleManager.setStyleGeoJSONSourceData(sourceId, dataId, data);
        Intrinsics.i(styleGeoJSONSourceData, "styleManager.setStyleGeo…a(sourceId, dataId, data)");
        return styleGeoJSONSourceData;
    }

    @Override // com.mapbox.maps.extension.style.StyleInterface
    @NotNull
    public Expected<String, None> addImage(@NotNull String imageId, @NotNull Bitmap bitmap) {
        Intrinsics.j(imageId, "imageId");
        Intrinsics.j(bitmap, "bitmap");
        return addImage(imageId, bitmap, false);
    }
}
