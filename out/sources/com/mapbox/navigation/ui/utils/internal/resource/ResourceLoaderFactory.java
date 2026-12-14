package com.mapbox.navigation.ui.utils.internal.resource;

import com.mapbox.common.ReachabilityFactory;
import com.mapbox.common.ReachabilityInterface;
import com.mapbox.common.TileStore;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nR\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoaderFactory;", "", "()V", "sharedLoader", "Lcom/mapbox/navigation/ui/utils/internal/resource/DefaultResourceLoader;", "getSharedLoader", "()Lcom/mapbox/navigation/ui/utils/internal/resource/DefaultResourceLoader;", "sharedLoader$delegate", "Lkotlin/Lazy;", "getInstance", "Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoader;", "libnavui-util_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ResourceLoaderFactory {

    @NotNull
    public static final ResourceLoaderFactory INSTANCE = new ResourceLoaderFactory();

    /* JADX INFO: renamed from: sharedLoader$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy sharedLoader = LazyKt__LazyJVMKt.b(new Function0<DefaultResourceLoader>() { // from class: com.mapbox.navigation.ui.utils.internal.resource.ResourceLoaderFactory$sharedLoader$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final DefaultResourceLoader invoke() {
            TileStore tileStoreCreate = TileStore.create();
            Intrinsics.i(tileStoreCreate, "create()");
            ReachabilityInterface reachabilityInterfaceReachability = ReachabilityFactory.reachability(null);
            Intrinsics.i(reachabilityInterfaceReachability, "reachability(null)");
            return new DefaultResourceLoader(tileStoreCreate, reachabilityInterfaceReachability);
        }
    });

    private ResourceLoaderFactory() {
    }

    private final DefaultResourceLoader getSharedLoader() {
        return (DefaultResourceLoader) sharedLoader.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @NotNull
    public final ResourceLoader getInstance() {
        return getSharedLoader();
    }
}
