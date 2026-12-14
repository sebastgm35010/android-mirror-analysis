package com.mapbox.maps;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.text.Html;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.res.ResourcesCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mapbox.annotation.module.MapboxModuleType;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.module.provider.MapboxModuleProvider;
import com.mapbox.common.module.provider.ModuleProviderArgument;
import com.mapbox.geojson.Point;
import com.mapbox.maps.attribution.AttributionLayout;
import com.mapbox.maps.attribution.AttributionMeasure;
import com.mapbox.maps.attribution.AttributionParser;
import com.mapbox.maps.extension.observable.ObservableExtensionKt;
import com.mapbox.maps.extension.observable.model.StyleDataType;
import com.mapbox.maps.module.MapTelemetry;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 m2\u00020\u0001:\u0002mnB!\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB5\b\u0011\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0002J \u0010\"\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$H\u0002J,\u0010&\u001a\u00020'2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.J\u0006\u00100\u001a\u000201J\u000e\u00102\u001a\u0002012\u0006\u00103\u001a\u000204J\u000e\u00105\u001a\u0002062\u0006\u0010\u0004\u001a\u00020'J\u0018\u00107\u001a\u0002082\u0006\u0010!\u001a\u00020 2\u0006\u00109\u001a\u00020:H\u0002J\u0018\u0010;\u001a\u00020<2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010#\u001a\u00020$H\u0002J(\u0010=\u001a\u00020>2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010!\u001a\u00020 2\u0006\u00109\u001a\u00020:2\u0006\u0010?\u001a\u00020\u0011H\u0002J\u0006\u0010@\u001a\u000201J\u0018\u0010A\u001a\u0002012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J \u0010B\u001a\u0002012\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020HH\u0002J(\u0010B\u001a\u0002012\u0006\u0010!\u001a\u00020 2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020F2\u0006\u0010I\u001a\u00020JH\u0002J(\u0010K\u001a\u0002012\u0006\u0010#\u001a\u00020$2\u0006\u0010C\u001a\u00020D2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020JH\u0002J(\u0010K\u001a\u0002012\u0006\u0010!\u001a\u00020 2\u0006\u0010C\u001a\u00020D2\u0006\u0010L\u001a\u00020M2\u0006\u0010I\u001a\u00020JH\u0002J(\u0010O\u001a\u0002012\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020$2\u0006\u0010C\u001a\u00020D2\u0006\u0010L\u001a\u00020MH\u0002J(\u0010P\u001a\u00020F2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020$2\u0006\u0010L\u001a\u00020MH\u0002J\u0006\u0010Q\u001a\u00020RJ\u0006\u0010S\u001a\u00020TJ\u0006\u0010U\u001a\u000208J\u0006\u0010V\u001a\u000208J\b\u0010W\u001a\u00020:H\u0007J\u000e\u0010X\u001a\u0002012\u0006\u0010Y\u001a\u00020'J\u000e\u0010Z\u001a\u0002012\u0006\u0010[\u001a\u00020TJ\u000e\u0010\\\u001a\u0002012\u0006\u0010]\u001a\u000208J\u000e\u0010^\u001a\u0002012\u0006\u0010_\u001a\u00020\u001aJ\u000e\u0010`\u001a\u0002012\u0006\u0010a\u001a\u000208J\u0010\u0010b\u001a\u0002012\u0006\u0010c\u001a\u00020:H\u0007J\u000e\u0010d\u001a\u0002012\u0006\u00103\u001a\u00020\u0013J\u001c\u0010e\u001a\u0002012\u0006\u0010\f\u001a\u00020\r2\f\u0010f\u001a\b\u0012\u0004\u0012\u0002080)J \u0010g\u001a\b\u0012\u0004\u0012\u00020i0h2\u0006\u0010j\u001a\u00020k2\b\u0010Y\u001a\u0004\u0018\u00010'H\u0007J\u000e\u0010l\u001a\u0002012\u0006\u0010\f\u001a\u00020\rJ\u001c\u0010l\u001a\u0002012\u0006\u0010\f\u001a\u00020\r2\f\u0010f\u001a\b\u0012\u0004\u0012\u0002080)R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00030\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006o"}, d2 = {"Lcom/mapbox/maps/Snapshotter;", "", "context", "Landroid/content/Context;", "options", "Lcom/mapbox/maps/MapSnapshotOptions;", "overlayOptions", "Lcom/mapbox/maps/SnapshotOverlayOptions;", "(Landroid/content/Context;Lcom/mapbox/maps/MapSnapshotOptions;Lcom/mapbox/maps/SnapshotOverlayOptions;)V", "Ljava/lang/ref/WeakReference;", "coreSnapshotter", "Lcom/mapbox/maps/MapSnapshotterInterface;", "observer", "Lcom/mapbox/maps/Observer;", "(Ljava/lang/ref/WeakReference;Lcom/mapbox/maps/MapSnapshotOptions;Lcom/mapbox/maps/SnapshotOverlayOptions;Lcom/mapbox/maps/MapSnapshotterInterface;Lcom/mapbox/maps/Observer;)V", "mapSnapshotOptions", "pixelRatio", "", "snapshotCreatedCallback", "Lcom/mapbox/maps/SnapshotCreatedListener;", "getSnapshotCreatedCallback$sdk_publicRelease", "()Lcom/mapbox/maps/SnapshotCreatedListener;", "setSnapshotCreatedCallback$sdk_publicRelease", "(Lcom/mapbox/maps/SnapshotCreatedListener;)V", "snapshotOverlayOptions", "snapshotStyleCallback", "Lcom/mapbox/maps/SnapshotStyleListener;", "getSnapshotStyleCallback$sdk_publicRelease", "()Lcom/mapbox/maps/SnapshotStyleListener;", "setSnapshotStyleCallback$sdk_publicRelease", "(Lcom/mapbox/maps/SnapshotStyleListener;)V", "addOverlay", "Lcom/mapbox/maps/Snapshot;", "mapSnapshot", "calculateLogoScale", "snapshot", "Landroid/graphics/Bitmap;", "logo", "cameraForCoordinates", "Lcom/mapbox/maps/CameraOptions;", "coordinates", "", "Lcom/mapbox/geojson/Point;", "padding", "Lcom/mapbox/maps/EdgeInsets;", "bearing", "", "pitch", "cancel", "", "clearData", "callback", "Lcom/mapbox/maps/AsyncOperationResultCallback;", "coordinateBoundsForCamera", "Lcom/mapbox/maps/CoordinateBounds;", "createAttributionString", "", "shortText", "", "createScaledLogo", "Lcom/mapbox/maps/Snapshotter$Logo;", "createTextView", "Landroid/widget/TextView;", "scale", "destroy", "dispatchTelemetryTurnstileEvent", "drawAttribution", "canvas", "Landroid/graphics/Canvas;", "measure", "Lcom/mapbox/maps/attribution/AttributionMeasure;", "anchorPoint", "Landroid/graphics/PointF;", TtmlNode.TAG_LAYOUT, "Lcom/mapbox/maps/attribution/AttributionLayout;", "drawLogo", "margin", "", "placement", "drawOverlay", "getAttributionMeasure", "getCameraState", "Lcom/mapbox/maps/CameraState;", "getSize", "Lcom/mapbox/maps/Size;", "getStyleJson", "getStyleUri", "isInTileMode", "setCamera", "cameraOptions", "setSize", "size", "setStyleJson", "styleJson", "setStyleListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setStyleUri", "styleUri", "setTileMode", "set", TtmlNode.START, "subscribe", com.umeng.analytics.pro.f.ax, "tileCover", "", "Lcom/mapbox/maps/CanonicalTileID;", "tileCoverOptions", "Lcom/mapbox/maps/TileCoverOptions;", "unsubscribe", "Companion", "Logo", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class Snapshotter {

    @NotNull
    private static final List<String> STYLE_LOAD_EVENTS_LIST = kotlin.collections.f.n(MapEvents.MAP_LOADING_ERROR, MapEvents.STYLE_DATA_LOADED, MapEvents.STYLE_LOADED, MapEvents.STYLE_IMAGE_MISSING);

    @NotNull
    private static final String TAG = "Snapshotter";

    @NotNull
    private final WeakReference<Context> context;

    @NotNull
    private final MapSnapshotterInterface coreSnapshotter;

    @NotNull
    private final MapSnapshotOptions mapSnapshotOptions;

    @NotNull
    private final Observer observer;
    private final float pixelRatio;

    @Nullable
    private SnapshotCreatedListener snapshotCreatedCallback;

    @NotNull
    private final SnapshotOverlayOptions snapshotOverlayOptions;

    @Nullable
    private SnapshotStyleListener snapshotStyleCallback;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/mapbox/maps/Snapshotter$Logo;", "", "large", "Landroid/graphics/Bitmap;", "small", "scale", "", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;F)V", "getLarge", "()Landroid/graphics/Bitmap;", "getScale", "()F", "getSmall", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final /* data */ class Logo {

        @NotNull
        private final Bitmap large;
        private final float scale;

        @NotNull
        private final Bitmap small;

        public Logo(@NotNull Bitmap large, @NotNull Bitmap small, float f7) {
            Intrinsics.j(large, "large");
            Intrinsics.j(small, "small");
            this.large = large;
            this.small = small;
            this.scale = f7;
        }

        public static /* synthetic */ Logo copy$default(Logo logo, Bitmap bitmap, Bitmap bitmap2, float f7, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                bitmap = logo.large;
            }
            if ((i7 & 2) != 0) {
                bitmap2 = logo.small;
            }
            if ((i7 & 4) != 0) {
                f7 = logo.scale;
            }
            return logo.copy(bitmap, bitmap2, f7);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Bitmap getLarge() {
            return this.large;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Bitmap getSmall() {
            return this.small;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final float getScale() {
            return this.scale;
        }

        @NotNull
        public final Logo copy(@NotNull Bitmap large, @NotNull Bitmap small, float scale) {
            Intrinsics.j(large, "large");
            Intrinsics.j(small, "small");
            return new Logo(large, small, scale);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Logo)) {
                return false;
            }
            Logo logo = (Logo) other;
            return Intrinsics.e(this.large, logo.large) && Intrinsics.e(this.small, logo.small) && Intrinsics.e(Float.valueOf(this.scale), Float.valueOf(logo.scale));
        }

        @NotNull
        public final Bitmap getLarge() {
            return this.large;
        }

        public final float getScale() {
            return this.scale;
        }

        @NotNull
        public final Bitmap getSmall() {
            return this.small;
        }

        public int hashCode() {
            return (((this.large.hashCode() * 31) + this.small.hashCode()) * 31) + Float.hashCode(this.scale);
        }

        @NotNull
        public String toString() {
            return "Logo(large=" + this.large + ", small=" + this.small + ", scale=" + this.scale + ')';
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public Snapshotter(@NotNull Context context, @NotNull MapSnapshotOptions options) {
        this(context, options, (SnapshotOverlayOptions) null, 4, (DefaultConstructorMarker) null);
        Intrinsics.j(context, "context");
        Intrinsics.j(options, "options");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: _init_$lambda-1, reason: not valid java name */
    public static final void m1835_init_$lambda1(WeakReference weakSelf, Event event) {
        SnapshotStyleListener snapshotStyleCallback;
        SnapshotStyleListener snapshotStyleCallback2;
        Intrinsics.j(weakSelf, "$weakSelf");
        Intrinsics.j(event, "event");
        Snapshotter snapshotter = (Snapshotter) weakSelf.get();
        if (snapshotter == null) {
            return;
        }
        String type = event.getType();
        switch (type.hashCode()) {
            case -1354993786:
                if (type.equals(MapEvents.MAP_LOADING_ERROR)) {
                    SnapshotStyleListener snapshotStyleCallback3 = snapshotter.getSnapshotStyleCallback();
                    if (snapshotStyleCallback3 != null) {
                        snapshotStyleCallback3.onDidFailLoadingStyle(ObservableExtensionKt.getMapLoadingErrorEventData(event).getMessage());
                    }
                    snapshotter.coreSnapshotter.unsubscribe(snapshotter.observer);
                    break;
                }
                break;
            case -1225930792:
                if (type.equals(MapEvents.STYLE_IMAGE_MISSING) && (snapshotStyleCallback = snapshotter.getSnapshotStyleCallback()) != null) {
                    snapshotStyleCallback.onStyleImageMissing(ObservableExtensionKt.getStyleImageMissingEventData(event).getId());
                }
                break;
            case -152575071:
                if (type.equals(MapEvents.STYLE_LOADED)) {
                    SnapshotStyleListener snapshotStyleCallback4 = snapshotter.getSnapshotStyleCallback();
                    if (snapshotStyleCallback4 != null) {
                        snapshotStyleCallback4.onDidFullyLoadStyle(new Style(snapshotter.coreSnapshotter, snapshotter.pixelRatio));
                    }
                    snapshotter.coreSnapshotter.unsubscribe(snapshotter.observer);
                    break;
                }
                break;
            case -131807892:
                if (type.equals(MapEvents.STYLE_DATA_LOADED) && ObservableExtensionKt.getStyleDataLoadedEventData(event).getType() == StyleDataType.STYLE && (snapshotStyleCallback2 = snapshotter.getSnapshotStyleCallback()) != null) {
                    snapshotStyleCallback2.onDidFinishLoadingStyle(new Style(snapshotter.coreSnapshotter, snapshotter.pixelRatio));
                }
                break;
        }
    }

    private final Snapshot addOverlay(Snapshot mapSnapshot) {
        Context context = this.context.get();
        if (context != null) {
            drawOverlay(mapSnapshot, mapSnapshot.get_bitmap(), new Canvas(mapSnapshot.get_bitmap()), ((int) context.getResources().getDisplayMetrics().density) * 4);
        }
        return mapSnapshot;
    }

    private final float calculateLogoScale(Context context, Bitmap snapshot, Bitmap logo) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        Intrinsics.i(displayMetrics, "context.resources.displayMetrics");
        float fMin = Math.min((logo.getWidth() / (displayMetrics.widthPixels / snapshot.getWidth())) / logo.getWidth(), (logo.getHeight() / (displayMetrics.heightPixels / snapshot.getHeight())) / logo.getHeight()) * 2;
        float f7 = 1.0f;
        if (fMin <= 1.0f) {
            f7 = 0.6f;
            if (fMin >= 0.6f) {
                return fMin;
            }
        }
        return f7;
    }

    private final String createAttributionString(Snapshot mapSnapshot, boolean shortText) {
        Context context = this.context.get();
        if (context == null) {
            return "";
        }
        AttributionParser.Options options = new AttributionParser.Options(context);
        Object[] array = mapSnapshot.attributions().toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        String[] strArr = (String[]) array;
        return options.withAttributionData((String[]) Arrays.copyOf(strArr, strArr.length)).withCopyrightSign(false).withImproveMap(false).build().createAttributionString(shortText);
    }

    private final Logo createScaledLogo(Context context, Bitmap snapshot) {
        Bitmap logo = BitmapFactory.decodeResource(context.getResources(), R.drawable.mapbox_logo_icon, null);
        Intrinsics.i(logo, "logo");
        float fCalculateLogoScale = calculateLogoScale(context, snapshot, logo);
        Matrix matrix = new Matrix();
        matrix.postScale(fCalculateLogoScale, fCalculateLogoScale);
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), R.drawable.mapbox_logo_helmet, null);
        Bitmap large = Bitmap.createBitmap(logo, 0, 0, logo.getWidth(), logo.getHeight(), matrix, true);
        Bitmap small = Bitmap.createBitmap(bitmapDecodeResource, 0, 0, bitmapDecodeResource.getWidth(), bitmapDecodeResource.getHeight(), matrix, true);
        Intrinsics.i(large, "large");
        Intrinsics.i(small, "small");
        return new Logo(large, small, fCalculateLogoScale);
    }

    private final TextView createTextView(Context context, Snapshot mapSnapshot, boolean shortText, float scale) {
        int color = ResourcesCompat.getColor(context.getResources(), R.color.mapbox_gray_dark, context.getTheme());
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        TextView textView = new TextView(context);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        String strCreateAttributionString = createAttributionString(mapSnapshot, shortText);
        if (strCreateAttributionString.length() > 0) {
            textView.setSingleLine(true);
            textView.setTextSize(10 * scale);
            textView.setTextColor(color);
            textView.setBackgroundResource(R.drawable.mapbox_rounded_corner);
            textView.setText(Html.fromHtml(strCreateAttributionString));
            textView.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            textView.layout(0, 0, textView.getMeasuredWidth(), textView.getMeasuredHeight());
        }
        return textView;
    }

    private final void dispatchTelemetryTurnstileEvent(final Context context, final MapSnapshotOptions options) {
        ((MapTelemetry) MapboxModuleProvider.INSTANCE.createModule(MapboxModuleType.MapTelemetry, new Function1<MapboxModuleType, ModuleProviderArgument[]>() { // from class: com.mapbox.maps.Snapshotter.dispatchTelemetryTurnstileEvent.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final ModuleProviderArgument[] invoke(@NotNull MapboxModuleType it) {
                Intrinsics.j(it, "it");
                return new ModuleProviderArgument[]{new ModuleProviderArgument(Context.class, context.getApplicationContext()), new ModuleProviderArgument(String.class, options.getResourceOptions().getAccessToken())};
            }
        })).onAppUserTurnstileEvent();
    }

    private final void drawAttribution(Snapshot mapSnapshot, Canvas canvas, AttributionMeasure measure, AttributionLayout layout) {
        PointF anchorPoint = layout.getAnchorPoint();
        if (anchorPoint != null) {
            drawAttribution(canvas, measure, anchorPoint);
            return;
        }
        Bitmap bitmap = mapSnapshot.get_bitmap();
        MapboxLogger.logE(TAG, "Could not generate attribution for snapshot size: " + bitmap.getWidth() + 'x' + bitmap.getHeight() + ". You are required to provide your own attribution for the used sources: " + mapSnapshot.attributions());
    }

    private final void drawLogo(Snapshot mapSnapshot, Canvas canvas, int margin, AttributionLayout layout) {
        drawLogo(mapSnapshot.get_bitmap(), canvas, margin, layout);
    }

    private final void drawOverlay(Snapshot mapSnapshot, Bitmap snapshot, Canvas canvas, int margin) {
        AttributionMeasure attributionMeasure;
        AttributionLayout attributionLayoutMeasure;
        Context context = this.context.get();
        if (context == null || (attributionLayoutMeasure = (attributionMeasure = getAttributionMeasure(context, mapSnapshot, snapshot, margin)).measure()) == null) {
            return;
        }
        if (this.snapshotOverlayOptions.getShowLogo()) {
            drawLogo(mapSnapshot, canvas, margin, attributionLayoutMeasure);
        }
        if (this.snapshotOverlayOptions.getShowAttributes()) {
            drawAttribution(mapSnapshot, canvas, attributionMeasure, attributionLayoutMeasure);
        }
    }

    private final AttributionMeasure getAttributionMeasure(Context context, Snapshot mapSnapshot, Bitmap snapshot, int margin) {
        Logo logoCreateScaledLogo = createScaledLogo(context, snapshot);
        return new AttributionMeasure(snapshot, logoCreateScaledLogo.getLarge(), logoCreateScaledLogo.getSmall(), createTextView(context, mapSnapshot, false, logoCreateScaledLogo.getScale()), createTextView(context, mapSnapshot, true, logoCreateScaledLogo.getScale()), margin);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: start$lambda-4, reason: not valid java name */
    public static final void m1836start$lambda4(Snapshotter this$0, Expected result) {
        SnapshotCreatedListener snapshotCreatedCallback;
        Unit unit;
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(result, "result");
        if (!result.isValue()) {
            String str = (String) result.getError();
            if (str == null) {
                str = "Undefined error happened.";
            }
            MapboxLogger.logE(TAG, str);
            SnapshotCreatedListener snapshotCreatedCallback2 = this$0.getSnapshotCreatedCallback();
            if (snapshotCreatedCallback2 == null) {
                return;
            }
            snapshotCreatedCallback2.onSnapshotResult(null);
            return;
        }
        MapSnapshot mapSnapshot = (MapSnapshot) result.getValue();
        if (mapSnapshot == null || (snapshotCreatedCallback = this$0.getSnapshotCreatedCallback()) == null) {
            unit = null;
        } else {
            snapshotCreatedCallback.onSnapshotResult(this$0.addOverlay(new Snapshot(mapSnapshot)));
            unit = Unit.f48771a;
        }
        if (unit == null) {
            String str2 = (String) result.getError();
            if (str2 == null) {
                str2 = "Snapshot is empty.";
            }
            MapboxLogger.logE(TAG, str2);
            SnapshotCreatedListener snapshotCreatedCallback3 = this$0.getSnapshotCreatedCallback();
            if (snapshotCreatedCallback3 == null) {
                return;
            }
            snapshotCreatedCallback3.onSnapshotResult(null);
        }
    }

    @NotNull
    public final CameraOptions cameraForCoordinates(@NotNull List<Point> coordinates, @NotNull EdgeInsets padding, double bearing, double pitch) {
        Intrinsics.j(coordinates, "coordinates");
        Intrinsics.j(padding, "padding");
        CameraOptions cameraOptionsCameraForCoordinates = this.coreSnapshotter.cameraForCoordinates(coordinates, padding, Double.valueOf(bearing), Double.valueOf(pitch));
        Intrinsics.i(cameraOptionsCameraForCoordinates, "coreSnapshotter.cameraFo… padding, bearing, pitch)");
        return cameraOptionsCameraForCoordinates;
    }

    public final void cancel() {
        this.coreSnapshotter.cancel();
        this.snapshotCreatedCallback = null;
    }

    public final void clearData(@NotNull AsyncOperationResultCallback callback) {
        Intrinsics.j(callback, "callback");
        Map.clearData(this.mapSnapshotOptions.getResourceOptions(), callback);
    }

    @NotNull
    public final CoordinateBounds coordinateBoundsForCamera(@NotNull CameraOptions options) {
        Intrinsics.j(options, "options");
        CoordinateBounds coordinateBoundsCoordinateBoundsForCamera = this.coreSnapshotter.coordinateBoundsForCamera(options);
        Intrinsics.i(coordinateBoundsCoordinateBoundsForCamera, "coreSnapshotter.coordinateBoundsForCamera(options)");
        return coordinateBoundsCoordinateBoundsForCamera;
    }

    public final void destroy() {
        cancel();
        this.coreSnapshotter.unsubscribe(this.observer);
        this.snapshotStyleCallback = null;
    }

    @NotNull
    public final CameraState getCameraState() {
        CameraState cameraState = this.coreSnapshotter.getCameraState();
        Intrinsics.i(cameraState, "coreSnapshotter.cameraState");
        return cameraState;
    }

    @NotNull
    public final Size getSize() {
        Size size = this.coreSnapshotter.getSize();
        Intrinsics.i(size, "coreSnapshotter.size");
        return size;
    }

    @Nullable
    /* JADX INFO: renamed from: getSnapshotCreatedCallback$sdk_publicRelease, reason: from getter */
    public final SnapshotCreatedListener getSnapshotCreatedCallback() {
        return this.snapshotCreatedCallback;
    }

    @Nullable
    /* JADX INFO: renamed from: getSnapshotStyleCallback$sdk_publicRelease, reason: from getter */
    public final SnapshotStyleListener getSnapshotStyleCallback() {
        return this.snapshotStyleCallback;
    }

    @NotNull
    public final String getStyleJson() {
        String styleJSON = this.coreSnapshotter.getStyleJSON();
        Intrinsics.i(styleJSON, "coreSnapshotter.styleJSON");
        return styleJSON;
    }

    @NotNull
    public final String getStyleUri() {
        String styleURI = this.coreSnapshotter.getStyleURI();
        Intrinsics.i(styleURI, "coreSnapshotter.styleURI");
        return styleURI;
    }

    @Deprecated(message = "This method will be removed in the next major release.")
    public final boolean isInTileMode() {
        return this.coreSnapshotter.isInTileMode();
    }

    public final void setCamera(@NotNull CameraOptions cameraOptions) {
        Intrinsics.j(cameraOptions, "cameraOptions");
        this.coreSnapshotter.setCamera(cameraOptions);
    }

    public final void setSize(@NotNull Size size) {
        Intrinsics.j(size, "size");
        this.coreSnapshotter.setSize(size);
    }

    public final void setSnapshotCreatedCallback$sdk_publicRelease(@Nullable SnapshotCreatedListener snapshotCreatedListener) {
        this.snapshotCreatedCallback = snapshotCreatedListener;
    }

    public final void setSnapshotStyleCallback$sdk_publicRelease(@Nullable SnapshotStyleListener snapshotStyleListener) {
        this.snapshotStyleCallback = snapshotStyleListener;
    }

    public final void setStyleJson(@NotNull String styleJson) {
        Intrinsics.j(styleJson, "styleJson");
        this.coreSnapshotter.setStyleJSON(styleJson);
    }

    public final void setStyleListener(@NotNull SnapshotStyleListener listener) {
        Intrinsics.j(listener, "listener");
        this.snapshotStyleCallback = listener;
    }

    public final void setStyleUri(@NotNull String styleUri) {
        Intrinsics.j(styleUri, "styleUri");
        this.coreSnapshotter.setStyleURI(styleUri);
    }

    @Deprecated(message = "This method will be removed in the next major release.")
    public final void setTileMode(boolean set) {
        this.coreSnapshotter.setTileMode(set);
    }

    public final void start(@NotNull SnapshotCreatedListener callback) {
        Intrinsics.j(callback, "callback");
        this.snapshotCreatedCallback = callback;
        if (getStyleJson().length() == 0 && getStyleUri().length() == 0) {
            throw new IllegalStateException("It's required to call setUri or setJson to provide a style definition before calling start.");
        }
        this.coreSnapshotter.start(new SnapshotCompleteCallback() { // from class: com.mapbox.maps.p
            @Override // com.mapbox.maps.SnapshotCompleteCallback
            public final void run(Expected expected) {
                Snapshotter.m1836start$lambda4(this.f45072a, expected);
            }
        });
    }

    public final void subscribe(@NotNull Observer observer, @NotNull List<String> events) {
        Intrinsics.j(observer, "observer");
        Intrinsics.j(events, "events");
        this.coreSnapshotter.subscribe(observer, events);
    }

    @MapboxExperimental
    @NotNull
    public final List<CanonicalTileID> tileCover(@NotNull TileCoverOptions tileCoverOptions, @Nullable CameraOptions cameraOptions) {
        Intrinsics.j(tileCoverOptions, "tileCoverOptions");
        List<CanonicalTileID> listTileCover = this.coreSnapshotter.tileCover(tileCoverOptions, cameraOptions);
        Intrinsics.i(listTileCover, "coreSnapshotter.tileCove…erOptions, cameraOptions)");
        return listTileCover;
    }

    public final void unsubscribe(@NotNull Observer observer, @NotNull List<String> events) {
        Intrinsics.j(observer, "observer");
        Intrinsics.j(events, "events");
        this.coreSnapshotter.unsubscribe(observer, events);
    }

    public /* synthetic */ Snapshotter(Context context, MapSnapshotOptions mapSnapshotOptions, SnapshotOverlayOptions snapshotOverlayOptions, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, mapSnapshotOptions, (i7 & 4) != 0 ? new SnapshotOverlayOptions(false, false, 3, null) : snapshotOverlayOptions);
    }

    private final void drawLogo(Bitmap snapshot, Canvas canvas, int margin, AttributionLayout placement) {
        Bitmap logo = placement.getLogo();
        if (logo == null) {
            return;
        }
        canvas.drawBitmap(logo, margin, (snapshot.getHeight() - logo.getHeight()) - margin, (Paint) null);
    }

    public final void unsubscribe(@NotNull Observer observer) {
        Intrinsics.j(observer, "observer");
        this.coreSnapshotter.unsubscribe(observer);
    }

    @JvmOverloads
    public Snapshotter(@NotNull Context context, @NotNull MapSnapshotOptions options, @NotNull SnapshotOverlayOptions overlayOptions) {
        Intrinsics.j(context, "context");
        Intrinsics.j(options, "options");
        Intrinsics.j(overlayOptions, "overlayOptions");
        this.context = new WeakReference<>(context);
        this.mapSnapshotOptions = options;
        this.snapshotOverlayOptions = overlayOptions;
        this.pixelRatio = context.getResources().getDisplayMetrics().density;
        this.coreSnapshotter = new MapSnapshotter(options);
        dispatchTelemetryTurnstileEvent(context, options);
        final WeakReference weakReference = new WeakReference(this);
        Observer observer = new Observer() { // from class: com.mapbox.maps.q
            @Override // com.mapbox.maps.Observer
            public final void notify(Event event) {
                Snapshotter.m1835_init_$lambda1(weakReference, event);
            }
        };
        this.observer = observer;
        subscribe(observer, STYLE_LOAD_EVENTS_LIST);
    }

    private final void drawAttribution(Canvas canvas, AttributionMeasure measure, PointF anchorPoint) {
        canvas.save();
        canvas.translate(anchorPoint.x, anchorPoint.y);
        measure.getTextView().draw(canvas);
        canvas.restore();
    }

    @VisibleForTesting(otherwise = 2)
    public Snapshotter(@NotNull WeakReference<Context> context, @NotNull MapSnapshotOptions options, @NotNull SnapshotOverlayOptions overlayOptions, @NotNull MapSnapshotterInterface coreSnapshotter, @NotNull Observer observer) {
        Intrinsics.j(context, "context");
        Intrinsics.j(options, "options");
        Intrinsics.j(overlayOptions, "overlayOptions");
        Intrinsics.j(coreSnapshotter, "coreSnapshotter");
        Intrinsics.j(observer, "observer");
        this.context = context;
        this.mapSnapshotOptions = options;
        this.snapshotOverlayOptions = overlayOptions;
        this.coreSnapshotter = coreSnapshotter;
        this.observer = observer;
        this.pixelRatio = 1.0f;
    }
}
