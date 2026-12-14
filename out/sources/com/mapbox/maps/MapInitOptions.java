package com.mapbox.maps;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.mapbox.maps.plugin.Plugin;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b1\b\u0086\b\u0018\u0000 D2\u00020\u0001:\u0001DBk\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014¢\u0006\u0002\u0010\u0015J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0007HÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010;\u001a\u00020\u000eHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\t\u0010>\u001a\u00020\u0014HÆ\u0003Jo\u0010?\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014HÆ\u0001J\u0013\u0010@\u001a\u00020\u000e2\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010B\u001a\u00020\u0014HÖ\u0001J\t\u0010C\u001a\u00020\u0010HÖ\u0001R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u0006E"}, d2 = {"Lcom/mapbox/maps/MapInitOptions;", "", "context", "Landroid/content/Context;", "resourceOptions", "Lcom/mapbox/maps/ResourceOptions;", "mapOptions", "Lcom/mapbox/maps/MapOptions;", "plugins", "", "Lcom/mapbox/maps/plugin/Plugin;", "cameraOptions", "Lcom/mapbox/maps/CameraOptions;", "textureView", "", "styleUri", "", "attrs", "Landroid/util/AttributeSet;", "antialiasingSampleCount", "", "(Landroid/content/Context;Lcom/mapbox/maps/ResourceOptions;Lcom/mapbox/maps/MapOptions;Ljava/util/List;Lcom/mapbox/maps/CameraOptions;ZLjava/lang/String;Landroid/util/AttributeSet;I)V", "getAntialiasingSampleCount", "()I", "setAntialiasingSampleCount", "(I)V", "getAttrs", "()Landroid/util/AttributeSet;", "setAttrs", "(Landroid/util/AttributeSet;)V", "getCameraOptions", "()Lcom/mapbox/maps/CameraOptions;", "setCameraOptions", "(Lcom/mapbox/maps/CameraOptions;)V", "getContext", "()Landroid/content/Context;", "getMapOptions", "()Lcom/mapbox/maps/MapOptions;", "setMapOptions", "(Lcom/mapbox/maps/MapOptions;)V", "getPlugins", "()Ljava/util/List;", "setPlugins", "(Ljava/util/List;)V", "getResourceOptions", "()Lcom/mapbox/maps/ResourceOptions;", "setResourceOptions", "(Lcom/mapbox/maps/ResourceOptions;)V", "getStyleUri", "()Ljava/lang/String;", "getTextureView", "()Z", "setTextureView", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "Companion", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class MapInitOptions {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final List<Plugin.Mapbox> defaultPluginList = kotlin.collections.f.n(new Plugin.Mapbox(Plugin.MAPBOX_CAMERA_PLUGIN_ID), new Plugin.Mapbox(Plugin.MAPBOX_GESTURES_PLUGIN_ID), new Plugin.Mapbox(Plugin.MAPBOX_COMPASS_PLUGIN_ID), new Plugin.Mapbox(Plugin.MAPBOX_LOGO_PLUGIN_ID), new Plugin.Mapbox(Plugin.MAPBOX_ATTRIBUTION_PLUGIN_ID), new Plugin.Mapbox(Plugin.MAPBOX_LOCATION_COMPONENT_PLUGIN_ID), new Plugin.Mapbox(Plugin.MAPBOX_SCALEBAR_PLUGIN_ID), new Plugin.Mapbox(Plugin.MAPBOX_ANNOTATION_PLUGIN_ID), new Plugin.Mapbox(Plugin.MAPBOX_LIFECYCLE_PLUGIN_ID), new Plugin.Mapbox(Plugin.MAPBOX_MAP_OVERLAY_PLUGIN_ID), new Plugin.Mapbox(Plugin.MAPBOX_VIEWPORT_PLUGIN_ID));
    private int antialiasingSampleCount;

    @Nullable
    private AttributeSet attrs;

    @Nullable
    private CameraOptions cameraOptions;

    @NotNull
    private final Context context;

    @NotNull
    private MapOptions mapOptions;

    @NotNull
    private List<? extends Plugin> plugins;

    @NotNull
    private ResourceOptions resourceOptions;

    @Nullable
    private final String styleUri;
    private boolean textureView;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/mapbox/maps/MapInitOptions$Companion;", "", "()V", "defaultPluginList", "", "Lcom/mapbox/maps/plugin/Plugin$Mapbox;", "getDefaultPluginList", "()Ljava/util/List;", "getDefaultMapOptions", "Lcom/mapbox/maps/MapOptions;", "context", "Landroid/content/Context;", "getDefaultResourceOptions", "Lcom/mapbox/maps/ResourceOptions;", "sdk_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MapOptions getDefaultMapOptions(@NotNull Context context) {
            Intrinsics.j(context, "context");
            MapOptions mapOptionsBuild = MapInitOptionsKt.applyDefaultParams(new MapOptions.Builder(), context).build();
            Intrinsics.i(mapOptionsBuild, "Builder().applyDefaultParams(context).build()");
            return mapOptionsBuild;
        }

        @NotNull
        public final List<Plugin.Mapbox> getDefaultPluginList() {
            return MapInitOptions.defaultPluginList;
        }

        @NotNull
        public final ResourceOptions getDefaultResourceOptions(@NotNull Context context) {
            Intrinsics.j(context, "context");
            return ResourceOptionsManager.Companion.getDefault$default(ResourceOptionsManager.INSTANCE, context, null, 2, null).getResourceOptions();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MapInitOptions(@NotNull Context context) {
        this(context, null, null, null, null, false, null, null, 0, TypedValues.PositionType.TYPE_POSITION_TYPE, null);
        Intrinsics.j(context, "context");
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ResourceOptions getResourceOptions() {
        return this.resourceOptions;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MapOptions getMapOptions() {
        return this.mapOptions;
    }

    @NotNull
    public final List<Plugin> component4() {
        return this.plugins;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CameraOptions getCameraOptions() {
        return this.cameraOptions;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getTextureView() {
        return this.textureView;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getStyleUri() {
        return this.styleUri;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getAntialiasingSampleCount() {
        return this.antialiasingSampleCount;
    }

    @NotNull
    public final MapInitOptions copy(@NotNull Context context, @NotNull ResourceOptions resourceOptions, @NotNull MapOptions mapOptions, @NotNull List<? extends Plugin> plugins, @Nullable CameraOptions cameraOptions, boolean textureView, @Nullable String styleUri, @Nullable AttributeSet attrs, int antialiasingSampleCount) {
        Intrinsics.j(context, "context");
        Intrinsics.j(resourceOptions, "resourceOptions");
        Intrinsics.j(mapOptions, "mapOptions");
        Intrinsics.j(plugins, "plugins");
        return new MapInitOptions(context, resourceOptions, mapOptions, plugins, cameraOptions, textureView, styleUri, attrs, antialiasingSampleCount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapInitOptions)) {
            return false;
        }
        MapInitOptions mapInitOptions = (MapInitOptions) other;
        return Intrinsics.e(this.context, mapInitOptions.context) && Intrinsics.e(this.resourceOptions, mapInitOptions.resourceOptions) && Intrinsics.e(this.mapOptions, mapInitOptions.mapOptions) && Intrinsics.e(this.plugins, mapInitOptions.plugins) && Intrinsics.e(this.cameraOptions, mapInitOptions.cameraOptions) && this.textureView == mapInitOptions.textureView && Intrinsics.e(this.styleUri, mapInitOptions.styleUri) && Intrinsics.e(this.attrs, mapInitOptions.attrs) && this.antialiasingSampleCount == mapInitOptions.antialiasingSampleCount;
    }

    public final int getAntialiasingSampleCount() {
        return this.antialiasingSampleCount;
    }

    @Nullable
    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    @Nullable
    public final CameraOptions getCameraOptions() {
        return this.cameraOptions;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final MapOptions getMapOptions() {
        return this.mapOptions;
    }

    @NotNull
    public final List<Plugin> getPlugins() {
        return this.plugins;
    }

    @NotNull
    public final ResourceOptions getResourceOptions() {
        return this.resourceOptions;
    }

    @Nullable
    public final String getStyleUri() {
        return this.styleUri;
    }

    public final boolean getTextureView() {
        return this.textureView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v20 */
    public int hashCode() {
        int iHashCode = ((((((this.context.hashCode() * 31) + this.resourceOptions.hashCode()) * 31) + this.mapOptions.hashCode()) * 31) + this.plugins.hashCode()) * 31;
        CameraOptions cameraOptions = this.cameraOptions;
        int iHashCode2 = (iHashCode + (cameraOptions == null ? 0 : cameraOptions.hashCode())) * 31;
        boolean z6 = this.textureView;
        ?? r6 = z6;
        if (z6) {
            r6 = 1;
        }
        int i7 = (iHashCode2 + r6) * 31;
        String str = this.styleUri;
        int iHashCode3 = (i7 + (str == null ? 0 : str.hashCode())) * 31;
        AttributeSet attributeSet = this.attrs;
        return ((iHashCode3 + (attributeSet != null ? attributeSet.hashCode() : 0)) * 31) + Integer.hashCode(this.antialiasingSampleCount);
    }

    public final void setAntialiasingSampleCount(int i7) {
        this.antialiasingSampleCount = i7;
    }

    public final void setAttrs(@Nullable AttributeSet attributeSet) {
        this.attrs = attributeSet;
    }

    public final void setCameraOptions(@Nullable CameraOptions cameraOptions) {
        this.cameraOptions = cameraOptions;
    }

    public final void setMapOptions(@NotNull MapOptions mapOptions) {
        Intrinsics.j(mapOptions, "<set-?>");
        this.mapOptions = mapOptions;
    }

    public final void setPlugins(@NotNull List<? extends Plugin> list) {
        Intrinsics.j(list, "<set-?>");
        this.plugins = list;
    }

    public final void setResourceOptions(@NotNull ResourceOptions resourceOptions) {
        Intrinsics.j(resourceOptions, "<set-?>");
        this.resourceOptions = resourceOptions;
    }

    public final void setTextureView(boolean z6) {
        this.textureView = z6;
    }

    @NotNull
    public String toString() {
        return "MapInitOptions(context=" + this.context + ", resourceOptions=" + this.resourceOptions + ", mapOptions=" + this.mapOptions + ", plugins=" + this.plugins + ", cameraOptions=" + this.cameraOptions + ", textureView=" + this.textureView + ", styleUri=" + ((Object) this.styleUri) + ", attrs=" + this.attrs + ", antialiasingSampleCount=" + this.antialiasingSampleCount + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MapInitOptions(@NotNull Context context, @NotNull ResourceOptions resourceOptions) {
        this(context, resourceOptions, null, null, null, false, null, null, 0, TypedValues.PositionType.TYPE_CURVE_FIT, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(resourceOptions, "resourceOptions");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MapInitOptions(@NotNull Context context, @NotNull ResourceOptions resourceOptions, @NotNull MapOptions mapOptions) {
        this(context, resourceOptions, mapOptions, null, null, false, null, null, 0, 504, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(resourceOptions, "resourceOptions");
        Intrinsics.j(mapOptions, "mapOptions");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MapInitOptions(@NotNull Context context, @NotNull ResourceOptions resourceOptions, @NotNull MapOptions mapOptions, @NotNull List<? extends Plugin> plugins) {
        this(context, resourceOptions, mapOptions, plugins, null, false, null, null, 0, 496, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(resourceOptions, "resourceOptions");
        Intrinsics.j(mapOptions, "mapOptions");
        Intrinsics.j(plugins, "plugins");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MapInitOptions(@NotNull Context context, @NotNull ResourceOptions resourceOptions, @NotNull MapOptions mapOptions, @NotNull List<? extends Plugin> plugins, @Nullable CameraOptions cameraOptions) {
        this(context, resourceOptions, mapOptions, plugins, cameraOptions, false, null, null, 0, 480, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(resourceOptions, "resourceOptions");
        Intrinsics.j(mapOptions, "mapOptions");
        Intrinsics.j(plugins, "plugins");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MapInitOptions(@NotNull Context context, @NotNull ResourceOptions resourceOptions, @NotNull MapOptions mapOptions, @NotNull List<? extends Plugin> plugins, @Nullable CameraOptions cameraOptions, boolean z6) {
        this(context, resourceOptions, mapOptions, plugins, cameraOptions, z6, null, null, 0, 448, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(resourceOptions, "resourceOptions");
        Intrinsics.j(mapOptions, "mapOptions");
        Intrinsics.j(plugins, "plugins");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MapInitOptions(@NotNull Context context, @NotNull ResourceOptions resourceOptions, @NotNull MapOptions mapOptions, @NotNull List<? extends Plugin> plugins, @Nullable CameraOptions cameraOptions, boolean z6, @Nullable String str) {
        this(context, resourceOptions, mapOptions, plugins, cameraOptions, z6, str, null, 0, 384, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(resourceOptions, "resourceOptions");
        Intrinsics.j(mapOptions, "mapOptions");
        Intrinsics.j(plugins, "plugins");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MapInitOptions(@NotNull Context context, @NotNull ResourceOptions resourceOptions, @NotNull MapOptions mapOptions, @NotNull List<? extends Plugin> plugins, @Nullable CameraOptions cameraOptions, boolean z6, @Nullable String str, @Nullable AttributeSet attributeSet) {
        this(context, resourceOptions, mapOptions, plugins, cameraOptions, z6, str, attributeSet, 0, 256, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(resourceOptions, "resourceOptions");
        Intrinsics.j(mapOptions, "mapOptions");
        Intrinsics.j(plugins, "plugins");
    }

    @JvmOverloads
    public MapInitOptions(@NotNull Context context, @NotNull ResourceOptions resourceOptions, @NotNull MapOptions mapOptions, @NotNull List<? extends Plugin> plugins, @Nullable CameraOptions cameraOptions, boolean z6, @Nullable String str, @Nullable AttributeSet attributeSet, int i7) {
        Intrinsics.j(context, "context");
        Intrinsics.j(resourceOptions, "resourceOptions");
        Intrinsics.j(mapOptions, "mapOptions");
        Intrinsics.j(plugins, "plugins");
        this.context = context;
        this.resourceOptions = resourceOptions;
        this.mapOptions = mapOptions;
        this.plugins = plugins;
        this.cameraOptions = cameraOptions;
        this.textureView = z6;
        this.styleUri = str;
        this.attrs = attributeSet;
        this.antialiasingSampleCount = i7;
    }

    public /* synthetic */ MapInitOptions(Context context, ResourceOptions resourceOptions, MapOptions mapOptions, List list, CameraOptions cameraOptions, boolean z6, String str, AttributeSet attributeSet, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i8 & 2) != 0 ? INSTANCE.getDefaultResourceOptions(context) : resourceOptions, (i8 & 4) != 0 ? INSTANCE.getDefaultMapOptions(context) : mapOptions, (i8 & 8) != 0 ? defaultPluginList : list, (i8 & 16) != 0 ? null : cameraOptions, (i8 & 32) != 0 ? false : z6, (i8 & 64) != 0 ? Style.MAPBOX_STREETS : str, (i8 & 128) == 0 ? attributeSet : null, (i8 & 256) != 0 ? 1 : i7);
    }
}
