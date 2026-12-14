package com.mapbox.navigation.core.internal.dump;

import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001f\u0010\f\u001a\u00020\r2\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u000f\"\u00020\u0004¢\u0006\u0002\u0010\u0010J\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012J\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u001f\u0010\u0015\u001a\u00020\u00162\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u000f\"\u00020\u0004¢\u0006\u0002\u0010\u0017R(\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00048F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/mapbox/navigation/core/internal/dump/MapboxDumpRegistry;", "", "()V", EasyDriveProp.VALUE, "Lcom/mapbox/navigation/core/internal/dump/MapboxDumpInterceptor;", "defaultInterceptor", "getDefaultInterceptor", "()Lcom/mapbox/navigation/core/internal/dump/MapboxDumpInterceptor;", "setDefaultInterceptor", "(Lcom/mapbox/navigation/core/internal/dump/MapboxDumpInterceptor;)V", "delegate", "Lcom/mapbox/navigation/core/internal/dump/MapboxDumpRegistryDelegate;", "addInterceptors", "", "interceptors", "", "([Lcom/mapbox/navigation/core/internal/dump/MapboxDumpInterceptor;)Z", "getInterceptors", "", "command", "", "removeInterceptors", "", "([Lcom/mapbox/navigation/core/internal/dump/MapboxDumpInterceptor;)V", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxDumpRegistry {

    @NotNull
    public static final MapboxDumpRegistry INSTANCE = new MapboxDumpRegistry();

    @NotNull
    private static final MapboxDumpRegistryDelegate delegate = new MapboxDumpRegistryDelegate();

    private MapboxDumpRegistry() {
    }

    public final boolean addInterceptors(@NotNull MapboxDumpInterceptor... interceptors) {
        Intrinsics.j(interceptors, "interceptors");
        return delegate.addInterceptors((MapboxDumpInterceptor[]) Arrays.copyOf(interceptors, interceptors.length));
    }

    @Nullable
    public final MapboxDumpInterceptor getDefaultInterceptor() {
        return delegate.getDefaultInterceptor();
    }

    @NotNull
    public final List<MapboxDumpInterceptor> getInterceptors() {
        return delegate.getInterceptors();
    }

    public final void removeInterceptors(@NotNull MapboxDumpInterceptor... interceptors) {
        Intrinsics.j(interceptors, "interceptors");
        delegate.removeInterceptors((MapboxDumpInterceptor[]) Arrays.copyOf(interceptors, interceptors.length));
    }

    public final void setDefaultInterceptor(@Nullable MapboxDumpInterceptor mapboxDumpInterceptor) {
        delegate.setDefaultInterceptor(mapboxDumpInterceptor);
    }

    @NotNull
    public final List<MapboxDumpInterceptor> getInterceptors(@NotNull String command) {
        Intrinsics.j(command, "command");
        return delegate.getInterceptors(command);
    }
}
