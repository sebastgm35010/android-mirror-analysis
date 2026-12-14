package com.mapbox.maps;

import com.mapbox.maps.extension.observable.eventdata.MapLoadingErrorEventData;
import com.mapbox.maps.extension.observable.eventdata.StyleDataLoadedEventData;
import com.mapbox.maps.extension.observable.eventdata.StyleLoadedEventData;
import com.mapbox.maps.extension.observable.model.StyleDataType;
import com.mapbox.maps.plugin.delegates.listeners.OnMapLoadErrorListener;
import com.mapbox.maps.plugin.delegates.listeners.OnStyleDataLoadedListener;
import com.mapbox.maps.plugin.delegates.listeners.OnStyleLoadedListener;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 *2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001*B%\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0007J\u0006\u0010\u001d\u001a\u00020\u001bJ\u0010\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010!\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020\u001bH\u0002J\b\u0010&\u001a\u00020\u001bH\u0002J:\u0010'\u001a\u00020\u001b2\b\u0010(\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0018\u001a\u00020\u00072\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00072\b\u0010)\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/mapbox/maps/StyleObserver;", "Lcom/mapbox/maps/plugin/delegates/listeners/OnStyleLoadedListener;", "Lcom/mapbox/maps/plugin/delegates/listeners/OnMapLoadErrorListener;", "Lcom/mapbox/maps/plugin/delegates/listeners/OnStyleDataLoadedListener;", "nativeMap", "Lcom/mapbox/maps/MapInterface;", "styleLoadedListener", "Lcom/mapbox/maps/Style$OnStyleLoaded;", "nativeObserver", "Lcom/mapbox/maps/NativeObserver;", "pixelRatio", "", "(Lcom/mapbox/maps/MapInterface;Lcom/mapbox/maps/Style$OnStyleLoaded;Lcom/mapbox/maps/NativeObserver;F)V", "getStyleListeners", "Ljava/util/concurrent/CopyOnWriteArraySet;", "isWaitingStyleDataStyleEvent", "", "()Z", "loadStyleErrorListener", "loadedStyle", "Lcom/mapbox/maps/Style;", "preLoadedStyle", "styleDataSourcesLoadedListener", "styleDataSpritesLoadedListener", "styleDataStyleLoadedListener", "userStyleLoadedListener", "addGetStyleListener", "", "loadedListener", "onDestroy", "onMapLoadError", "eventData", "Lcom/mapbox/maps/extension/observable/eventdata/MapLoadingErrorEventData;", "onStyleDataLoaded", "Lcom/mapbox/maps/extension/observable/eventdata/StyleDataLoadedEventData;", "onStyleLoaded", "Lcom/mapbox/maps/extension/observable/eventdata/StyleLoadedEventData;", "onStyleSourcesReady", "onStyleSpritesReady", "setLoadStyleListener", "userOnStyleLoaded", "onMapLoadErrorListener", "Companion", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class StyleObserver implements OnStyleLoadedListener, OnMapLoadErrorListener, OnStyleDataLoadedListener {

    @NotNull
    public static final String TAG = "Mbgl-StyleObserver";

    @NotNull
    private final CopyOnWriteArraySet<Style.OnStyleLoaded> getStyleListeners;

    @Nullable
    private OnMapLoadErrorListener loadStyleErrorListener;

    @Nullable
    private Style loadedStyle;

    @NotNull
    private final MapInterface nativeMap;

    @NotNull
    private final NativeObserver nativeObserver;
    private final float pixelRatio;

    @Nullable
    private Style preLoadedStyle;

    @Nullable
    private Style.OnStyleLoaded styleDataSourcesLoadedListener;

    @Nullable
    private Style.OnStyleLoaded styleDataSpritesLoadedListener;

    @Nullable
    private Style.OnStyleLoaded styleDataStyleLoadedListener;

    @NotNull
    private final Style.OnStyleLoaded styleLoadedListener;

    @Nullable
    private Style.OnStyleLoaded userStyleLoadedListener;

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StyleDataType.values().length];
            iArr[StyleDataType.STYLE.ordinal()] = 1;
            iArr[StyleDataType.SPRITE.ordinal()] = 2;
            iArr[StyleDataType.SOURCES.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public StyleObserver(@NotNull MapInterface nativeMap, @NotNull Style.OnStyleLoaded styleLoadedListener, @NotNull NativeObserver nativeObserver, float f7) {
        Intrinsics.j(nativeMap, "nativeMap");
        Intrinsics.j(styleLoadedListener, "styleLoadedListener");
        Intrinsics.j(nativeObserver, "nativeObserver");
        this.nativeMap = nativeMap;
        this.styleLoadedListener = styleLoadedListener;
        this.nativeObserver = nativeObserver;
        this.pixelRatio = f7;
        this.getStyleListeners = new CopyOnWriteArraySet<>();
        nativeObserver.addOnStyleLoadedListener(this);
        nativeObserver.addOnMapLoadErrorListener(this);
        nativeObserver.addOnStyleDataLoadedListener(this);
    }

    private final boolean isWaitingStyleDataStyleEvent() {
        return this.styleDataStyleLoadedListener != null;
    }

    private final void onStyleSourcesReady() {
        Style.OnStyleLoaded onStyleLoaded = this.styleDataSourcesLoadedListener;
        if (onStyleLoaded == null) {
            return;
        }
        Unit unit = null;
        this.styleDataSourcesLoadedListener = null;
        Style style = this.preLoadedStyle;
        if (style != null) {
            onStyleLoaded.onStyleLoaded(style);
            unit = Unit.f48771a;
        }
        if (unit == null) {
            MapboxLogger.logE(TAG, "Style is not initialized yet although SOURCES event has arrived!");
        }
    }

    private final void onStyleSpritesReady() {
        Style.OnStyleLoaded onStyleLoaded = this.styleDataSpritesLoadedListener;
        if (onStyleLoaded == null) {
            return;
        }
        Unit unit = null;
        this.styleDataSpritesLoadedListener = null;
        Style style = this.preLoadedStyle;
        if (style != null) {
            onStyleLoaded.onStyleLoaded(style);
            unit = Unit.f48771a;
        }
        if (unit == null) {
            MapboxLogger.logE(TAG, "Style is not initialized yet although SPRITES event has arrived!");
        }
    }

    public final void addGetStyleListener(@NotNull Style.OnStyleLoaded loadedListener) {
        Intrinsics.j(loadedListener, "loadedListener");
        this.getStyleListeners.add(loadedListener);
    }

    public final void onDestroy() {
        this.userStyleLoadedListener = null;
        this.styleDataStyleLoadedListener = null;
        this.styleDataSpritesLoadedListener = null;
        this.styleDataSourcesLoadedListener = null;
        this.loadStyleErrorListener = null;
        Style style = this.preLoadedStyle;
        if (style != null) {
            style.markInvalid$sdk_publicRelease();
        }
        this.preLoadedStyle = null;
        Style style2 = this.loadedStyle;
        if (style2 != null) {
            style2.markInvalid$sdk_publicRelease();
        }
        this.loadedStyle = null;
        this.getStyleListeners.clear();
        this.nativeObserver.removeOnMapLoadErrorListener(this);
        this.nativeObserver.removeOnStyleLoadedListener(this);
        this.nativeObserver.removeOnStyleDataLoadedListener(this);
    }

    @Override // com.mapbox.maps.plugin.delegates.listeners.OnMapLoadErrorListener
    public void onMapLoadError(@NotNull MapLoadingErrorEventData eventData) {
        Intrinsics.j(eventData, "eventData");
        MapboxLogger.logE(TAG, "OnMapLoadError: " + eventData.getType() + ", message: " + eventData.getMessage() + ", sourceID: " + ((Object) eventData.getSourceId()) + ", tileID: " + eventData.getTileId());
        OnMapLoadErrorListener onMapLoadErrorListener = this.loadStyleErrorListener;
        if (onMapLoadErrorListener == null) {
            return;
        }
        onMapLoadErrorListener.onMapLoadError(eventData);
    }

    @Override // com.mapbox.maps.plugin.delegates.listeners.OnStyleDataLoadedListener
    public void onStyleDataLoaded(@NotNull StyleDataLoadedEventData eventData) {
        Intrinsics.j(eventData, "eventData");
        int i7 = WhenMappings.$EnumSwitchMapping$0[eventData.getType().ordinal()];
        if (i7 == 1) {
            Style style = new Style(this.nativeMap, this.pixelRatio);
            Style.OnStyleLoaded onStyleLoaded = this.styleDataStyleLoadedListener;
            if (onStyleLoaded != null) {
                onStyleLoaded.onStyleLoaded(style);
            }
            Unit unit = Unit.f48771a;
            this.preLoadedStyle = style;
            this.styleDataStyleLoadedListener = null;
            return;
        }
        if (i7 == 2) {
            if (isWaitingStyleDataStyleEvent()) {
                return;
            }
            onStyleSpritesReady();
        } else if (i7 == 3 && !isWaitingStyleDataStyleEvent()) {
            onStyleSourcesReady();
        }
    }

    @Override // com.mapbox.maps.plugin.delegates.listeners.OnStyleLoadedListener
    public void onStyleLoaded(@NotNull StyleLoadedEventData eventData) {
        Intrinsics.j(eventData, "eventData");
        Style style = this.loadedStyle;
        if (style != null) {
            style.markInvalid$sdk_publicRelease();
        }
        Style style2 = this.preLoadedStyle;
        this.loadedStyle = style2;
        if (style2 == null) {
            throw new MapboxMapException("Style is not initialized on onStyleLoaded callback!");
        }
        onStyleSpritesReady();
        onStyleSourcesReady();
        this.styleLoadedListener.onStyleLoaded(style2);
        Style.OnStyleLoaded onStyleLoaded = this.userStyleLoadedListener;
        if (onStyleLoaded != null) {
            this.userStyleLoadedListener = null;
            onStyleLoaded.onStyleLoaded(style2);
        }
        Iterator<T> it = this.getStyleListeners.iterator();
        while (it.hasNext()) {
            ((Style.OnStyleLoaded) it.next()).onStyleLoaded(style2);
        }
        this.getStyleListeners.clear();
    }

    public final void setLoadStyleListener(@Nullable Style.OnStyleLoaded userOnStyleLoaded, @NotNull Style.OnStyleLoaded styleDataStyleLoadedListener, @Nullable Style.OnStyleLoaded styleDataSpritesLoadedListener, @Nullable Style.OnStyleLoaded styleDataSourcesLoadedListener, @Nullable OnMapLoadErrorListener onMapLoadErrorListener) {
        Intrinsics.j(styleDataStyleLoadedListener, "styleDataStyleLoadedListener");
        this.nativeObserver.resubscribeStyleLoadListeners();
        this.userStyleLoadedListener = userOnStyleLoaded;
        this.styleDataStyleLoadedListener = styleDataStyleLoadedListener;
        this.styleDataSpritesLoadedListener = styleDataSpritesLoadedListener;
        this.styleDataSourcesLoadedListener = styleDataSourcesLoadedListener;
        this.loadStyleErrorListener = onMapLoadErrorListener;
    }
}
