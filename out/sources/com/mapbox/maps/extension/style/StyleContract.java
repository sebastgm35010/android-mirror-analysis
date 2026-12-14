package com.mapbox.maps.extension.style;

import com.blankj.utilcode.util.ToastUtils;
import com.mapbox.maps.LayerPosition;
import com.mapbox.maps.MapboxExperimental;
import com.mapbox.maps.plugin.locationcomponent.ModelSourceWrapper;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\bf\u0018\u00002\u00020\u0001:\t\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n¨\u0006\u000b"}, d2 = {"Lcom/mapbox/maps/extension/style/StyleContract;", "", "StyleAtmosphereExtension", "StyleExtension", "StyleImageExtension", "StyleLayerExtension", "StyleLightExtension", "StyleModelExtension", "StyleProjectionExtension", "StyleSourceExtension", "StyleTerrainExtension", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface StyleContract {

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/mapbox/maps/extension/style/StyleContract$StyleAtmosphereExtension;", "", "bindTo", "", "delegate", "Lcom/mapbox/maps/extension/style/StyleInterface;", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface StyleAtmosphereExtension {
        void bindTo(@NotNull StyleInterface delegate);
    }

    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\nR\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u0011X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\nR\u0014\u0010\u0017\u001a\u0004\u0018\u00010\u0018X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\nR\u0012\u0010\u001e\u001a\u00020\u001fX¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010\"\u001a\u0004\u0018\u00010#X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/mapbox/maps/extension/style/StyleContract$StyleExtension;", "", "atmosphere", "Lcom/mapbox/maps/extension/style/StyleContract$StyleAtmosphereExtension;", "getAtmosphere", "()Lcom/mapbox/maps/extension/style/StyleContract$StyleAtmosphereExtension;", "images", "", "Lcom/mapbox/maps/extension/style/StyleContract$StyleImageExtension;", "getImages", "()Ljava/util/List;", "layers", "Lkotlin/Pair;", "Lcom/mapbox/maps/extension/style/StyleContract$StyleLayerExtension;", "Lcom/mapbox/maps/LayerPosition;", "getLayers", ToastUtils.MODE.LIGHT, "Lcom/mapbox/maps/extension/style/StyleContract$StyleLightExtension;", "getLight", "()Lcom/mapbox/maps/extension/style/StyleContract$StyleLightExtension;", ModelSourceWrapper.MODELS, "Lcom/mapbox/maps/extension/style/StyleContract$StyleModelExtension;", "getModels", "projection", "Lcom/mapbox/maps/extension/style/StyleContract$StyleProjectionExtension;", "getProjection", "()Lcom/mapbox/maps/extension/style/StyleContract$StyleProjectionExtension;", "sources", "Lcom/mapbox/maps/extension/style/StyleContract$StyleSourceExtension;", "getSources", "styleUri", "", "getStyleUri", "()Ljava/lang/String;", "terrain", "Lcom/mapbox/maps/extension/style/StyleContract$StyleTerrainExtension;", "getTerrain", "()Lcom/mapbox/maps/extension/style/StyleContract$StyleTerrainExtension;", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface StyleExtension {
        @Nullable
        StyleAtmosphereExtension getAtmosphere();

        @NotNull
        List<StyleImageExtension> getImages();

        @NotNull
        List<Pair<StyleLayerExtension, LayerPosition>> getLayers();

        @Nullable
        StyleLightExtension getLight();

        @NotNull
        List<StyleModelExtension> getModels();

        @Nullable
        StyleProjectionExtension getProjection();

        @NotNull
        List<StyleSourceExtension> getSources();

        @NotNull
        String getStyleUri();

        @Nullable
        StyleTerrainExtension getTerrain();
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/mapbox/maps/extension/style/StyleContract$StyleImageExtension;", "", "bindTo", "", "delegate", "Lcom/mapbox/maps/extension/style/StyleInterface;", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface StyleImageExtension {
        void bindTo(@NotNull StyleInterface delegate);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¨\u0006\b"}, d2 = {"Lcom/mapbox/maps/extension/style/StyleContract$StyleLayerExtension;", "", "bindTo", "", "delegate", "Lcom/mapbox/maps/extension/style/StyleInterface;", "position", "Lcom/mapbox/maps/LayerPosition;", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface StyleLayerExtension {

        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        public static final class DefaultImpls {
            public static /* synthetic */ void bindTo$default(StyleLayerExtension styleLayerExtension, StyleInterface styleInterface, LayerPosition layerPosition, int i7, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bindTo");
                }
                if ((i7 & 2) != 0) {
                    layerPosition = null;
                }
                styleLayerExtension.bindTo(styleInterface, layerPosition);
            }
        }

        void bindTo(@NotNull StyleInterface delegate, @Nullable LayerPosition position);
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/mapbox/maps/extension/style/StyleContract$StyleLightExtension;", "", "bindTo", "", "delegate", "Lcom/mapbox/maps/extension/style/StyleInterface;", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface StyleLightExtension {
        void bindTo(@NotNull StyleInterface delegate);
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bç\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/mapbox/maps/extension/style/StyleContract$StyleModelExtension;", "", "bindTo", "", "delegate", "Lcom/mapbox/maps/extension/style/StyleInterface;", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    @MapboxExperimental
    public interface StyleModelExtension {
        void bindTo(@NotNull StyleInterface delegate);
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/mapbox/maps/extension/style/StyleContract$StyleProjectionExtension;", "", "bindTo", "", "delegate", "Lcom/mapbox/maps/extension/style/StyleInterface;", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface StyleProjectionExtension {
        void bindTo(@NotNull StyleInterface delegate);
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/mapbox/maps/extension/style/StyleContract$StyleSourceExtension;", "", "bindTo", "", "delegate", "Lcom/mapbox/maps/extension/style/StyleInterface;", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface StyleSourceExtension {
        void bindTo(@NotNull StyleInterface delegate);
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/mapbox/maps/extension/style/StyleContract$StyleTerrainExtension;", "", "bindTo", "", "delegate", "Lcom/mapbox/maps/extension/style/StyleInterface;", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface StyleTerrainExtension {
        void bindTo(@NotNull StyleInterface delegate);
    }
}
