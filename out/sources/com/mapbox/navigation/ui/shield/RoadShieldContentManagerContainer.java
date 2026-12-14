package com.mapbox.navigation.ui.shield;

import com.mapbox.bindgen.Expected;
import com.mapbox.navigation.ui.shield.internal.model.RouteShieldToDownload;
import com.mapbox.navigation.ui.shield.model.RouteShieldError;
import com.mapbox.navigation.ui.shield.model.RouteShieldResult;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\b\u001a\u00020\tH\u0016J1\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f0\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0011R\u001b\u0010\u0003\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"Lcom/mapbox/navigation/ui/shield/RoadShieldContentManagerContainer;", "Lcom/mapbox/navigation/ui/shield/RoadShieldContentManager;", "()V", "contentManager", "getContentManager", "()Lcom/mapbox/navigation/ui/shield/RoadShieldContentManager;", "contentManager$delegate", "Lkotlin/Lazy;", "cancelAll", "", "getShields", "", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigation/ui/shield/model/RouteShieldError;", "Lcom/mapbox/navigation/ui/shield/model/RouteShieldResult;", "shieldsToDownload", "Lcom/mapbox/navigation/ui/shield/internal/model/RouteShieldToDownload;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "libnavui-shield_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RoadShieldContentManagerContainer implements RoadShieldContentManager {

    @NotNull
    public static final RoadShieldContentManagerContainer INSTANCE = new RoadShieldContentManagerContainer();

    /* JADX INFO: renamed from: contentManager$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy contentManager = LazyKt__LazyJVMKt.b(new Function0<RoadShieldContentManagerImpl>() { // from class: com.mapbox.navigation.ui.shield.RoadShieldContentManagerContainer$contentManager$2
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final RoadShieldContentManagerImpl invoke() {
            return new RoadShieldContentManagerImpl(null, 1, 0 == true ? 1 : 0);
        }
    });

    private RoadShieldContentManagerContainer() {
    }

    private final RoadShieldContentManager getContentManager() {
        return (RoadShieldContentManager) contentManager.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    @Override // com.mapbox.navigation.ui.shield.RoadShieldContentManager
    public void cancelAll() {
        getContentManager().cancelAll();
    }

    @Override // com.mapbox.navigation.ui.shield.RoadShieldContentManager
    @Nullable
    public Object getShields(@NotNull List<? extends RouteShieldToDownload> list, @NotNull Continuation<? super List<? extends Expected<RouteShieldError, RouteShieldResult>>> continuation) {
        return getContentManager().getShields(list, continuation);
    }
}
