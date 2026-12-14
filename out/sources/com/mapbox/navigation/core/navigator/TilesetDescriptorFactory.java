package com.mapbox.navigation.core.navigator;

import com.mapbox.common.TilesetDescriptor;
import com.mapbox.navigation.base.options.RoutingTilesOptions;
import com.mapbox.navigator.CacheHandle;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B!\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ,\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0007J\u001c\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J\u0006\u0010\u0010\u001a\u00020\nJ\u000e\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/mapbox/navigation/core/navigator/TilesetDescriptorFactory;", "", "routingTilesOptions", "Lcom/mapbox/navigation/base/options/RoutingTilesOptions;", "cache", "Lcom/mapbox/navigator/CacheHandle;", "nativeFactoryWrapper", "Lcom/mapbox/navigation/core/navigator/TilesetDescriptorFactory$NativeFactoryWrapper;", "(Lcom/mapbox/navigation/base/options/RoutingTilesOptions;Lcom/mapbox/navigator/CacheHandle;Lcom/mapbox/navigation/core/navigator/TilesetDescriptorFactory$NativeFactoryWrapper;)V", "build", "Lcom/mapbox/common/TilesetDescriptor;", "tilesDataset", "", "tilesProfile", "tilesVersion", "combineDatasetWithProfile", "getLatest", "getSpecificVersion", "NativeFactoryWrapper", "NativeFactoryWrapperImpl", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TilesetDescriptorFactory {

    @NotNull
    private final CacheHandle cache;

    @NotNull
    private final NativeFactoryWrapper nativeFactoryWrapper;

    @NotNull
    private final RoutingTilesOptions routingTilesOptions;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/core/navigator/TilesetDescriptorFactory$NativeFactoryWrapper;", "", "build", "Lcom/mapbox/common/TilesetDescriptor;", "tilesDatasetAndProfile", "", "tilesVersion", "getLatest", "cache", "Lcom/mapbox/navigator/CacheHandle;", "getSpecificVersion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface NativeFactoryWrapper {
        @NotNull
        TilesetDescriptor build(@NotNull String tilesDatasetAndProfile, @NotNull String tilesVersion);

        @NotNull
        TilesetDescriptor getLatest(@NotNull CacheHandle cache);

        @NotNull
        TilesetDescriptor getSpecificVersion(@NotNull CacheHandle cache, @NotNull String tilesVersion);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\f"}, d2 = {"Lcom/mapbox/navigation/core/navigator/TilesetDescriptorFactory$NativeFactoryWrapperImpl;", "Lcom/mapbox/navigation/core/navigator/TilesetDescriptorFactory$NativeFactoryWrapper;", "()V", "build", "Lcom/mapbox/common/TilesetDescriptor;", "tilesDatasetAndProfile", "", "tilesVersion", "getLatest", "cache", "Lcom/mapbox/navigator/CacheHandle;", "getSpecificVersion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class NativeFactoryWrapperImpl implements NativeFactoryWrapper {
        @Override // com.mapbox.navigation.core.navigator.TilesetDescriptorFactory.NativeFactoryWrapper
        @NotNull
        public TilesetDescriptor build(@NotNull String tilesDatasetAndProfile, @NotNull String tilesVersion) {
            Intrinsics.j(tilesDatasetAndProfile, "tilesDatasetAndProfile");
            Intrinsics.j(tilesVersion, "tilesVersion");
            TilesetDescriptor tilesetDescriptorBuild = com.mapbox.navigator.TilesetDescriptorFactory.build(tilesDatasetAndProfile, tilesVersion);
            Intrinsics.i(tilesetDescriptorBuild, "build(tilesDatasetAndProfile, tilesVersion)");
            return tilesetDescriptorBuild;
        }

        @Override // com.mapbox.navigation.core.navigator.TilesetDescriptorFactory.NativeFactoryWrapper
        @NotNull
        public TilesetDescriptor getLatest(@NotNull CacheHandle cache) {
            Intrinsics.j(cache, "cache");
            TilesetDescriptor latest = com.mapbox.navigator.TilesetDescriptorFactory.getLatest(cache);
            Intrinsics.i(latest, "getLatest(cache)");
            return latest;
        }

        @Override // com.mapbox.navigation.core.navigator.TilesetDescriptorFactory.NativeFactoryWrapper
        @NotNull
        public TilesetDescriptor getSpecificVersion(@NotNull CacheHandle cache, @NotNull String tilesVersion) {
            Intrinsics.j(cache, "cache");
            Intrinsics.j(tilesVersion, "tilesVersion");
            TilesetDescriptor specificVersion = com.mapbox.navigator.TilesetDescriptorFactory.getSpecificVersion(cache, tilesVersion);
            Intrinsics.i(specificVersion, "getSpecificVersion(cache, tilesVersion)");
            return specificVersion;
        }
    }

    public TilesetDescriptorFactory(@NotNull RoutingTilesOptions routingTilesOptions, @NotNull CacheHandle cache, @NotNull NativeFactoryWrapper nativeFactoryWrapper) {
        Intrinsics.j(routingTilesOptions, "routingTilesOptions");
        Intrinsics.j(cache, "cache");
        Intrinsics.j(nativeFactoryWrapper, "nativeFactoryWrapper");
        this.routingTilesOptions = routingTilesOptions;
        this.cache = cache;
        this.nativeFactoryWrapper = nativeFactoryWrapper;
    }

    public static /* synthetic */ TilesetDescriptor build$default(TilesetDescriptorFactory tilesetDescriptorFactory, String str, String str2, String str3, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str = null;
        }
        if ((i7 & 2) != 0) {
            str2 = null;
        }
        if ((i7 & 4) != 0) {
            str3 = null;
        }
        return tilesetDescriptorFactory.build(str, str2, str3);
    }

    private final String combineDatasetWithProfile(String tilesDataset, String tilesProfile) {
        if (tilesDataset == null) {
            tilesDataset = this.routingTilesOptions.getTilesDataset();
        }
        if (tilesProfile == null) {
            tilesProfile = this.routingTilesOptions.getTilesProfile();
        }
        String str = tilesDataset + "/" + tilesProfile;
        Intrinsics.i(str, "StringBuilder().apply {\n…ile)\n        }.toString()");
        return str;
    }

    @JvmOverloads
    @NotNull
    public final TilesetDescriptor build() {
        return build$default(this, null, null, null, 7, null);
    }

    @NotNull
    public final TilesetDescriptor getLatest() {
        return this.nativeFactoryWrapper.getLatest(this.cache);
    }

    @NotNull
    public final TilesetDescriptor getSpecificVersion(@NotNull String tilesVersion) {
        Intrinsics.j(tilesVersion, "tilesVersion");
        return this.nativeFactoryWrapper.getSpecificVersion(this.cache, tilesVersion);
    }

    @JvmOverloads
    @NotNull
    public final TilesetDescriptor build(@Nullable String str) {
        return build$default(this, str, null, null, 6, null);
    }

    @JvmOverloads
    @NotNull
    public final TilesetDescriptor build(@Nullable String str, @Nullable String str2) {
        return build$default(this, str, str2, null, 4, null);
    }

    @JvmOverloads
    @NotNull
    public final TilesetDescriptor build(@Nullable String tilesDataset, @Nullable String tilesProfile, @Nullable String tilesVersion) {
        NativeFactoryWrapper nativeFactoryWrapper = this.nativeFactoryWrapper;
        String strCombineDatasetWithProfile = combineDatasetWithProfile(tilesDataset, tilesProfile);
        if (tilesVersion == null) {
            tilesVersion = this.routingTilesOptions.getTilesVersion();
        }
        return nativeFactoryWrapper.build(strCombineDatasetWithProfile, tilesVersion);
    }

    public /* synthetic */ TilesetDescriptorFactory(RoutingTilesOptions routingTilesOptions, CacheHandle cacheHandle, NativeFactoryWrapper nativeFactoryWrapper, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(routingTilesOptions, cacheHandle, (i7 & 4) != 0 ? new NativeFactoryWrapperImpl() : nativeFactoryWrapper);
    }
}
