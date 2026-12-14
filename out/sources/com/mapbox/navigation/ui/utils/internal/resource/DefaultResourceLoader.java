package com.mapbox.navigation.ui.utils.internal.resource;

import com.mapbox.bindgen.Expected;
import com.mapbox.common.Cancelable;
import com.mapbox.common.NetworkRestriction;
import com.mapbox.common.ReachabilityInterface;
import com.mapbox.common.ResourceDescription;
import com.mapbox.common.ResourceLoadError;
import com.mapbox.common.ResourceLoadFlags;
import com.mapbox.common.ResourceLoadOptions;
import com.mapbox.common.ResourceLoadProgress;
import com.mapbox.common.ResourceLoadProgressCallback;
import com.mapbox.common.ResourceLoadResult;
import com.mapbox.common.ResourceLoadResultCallback;
import com.mapbox.common.TileDataDomain;
import com.mapbox.common.TileStore;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001fB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\tH\u0016J \u0010\u0013\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0018\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\tH\u0002J\u0010\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u000fH\u0016J\u0010\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u000fH\u0016J\f\u0010\u001d\u001a\u00020\u001e*\u00020\u0015H\u0002R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/mapbox/navigation/ui/utils/internal/resource/DefaultResourceLoader;", "Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoader;", "tileStore", "Lcom/mapbox/common/TileStore;", "reachability", "Lcom/mapbox/common/ReachabilityInterface;", "(Lcom/mapbox/common/TileStore;Lcom/mapbox/common/ReachabilityInterface;)V", "cancelableMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/mapbox/common/Cancelable;", "nextRequestId", "Ljava/util/concurrent/atomic/AtomicLong;", "observers", "Ljava/util/Queue;", "Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoadObserver;", "cancel", "", "requestId", "load", "request", "Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoadRequest;", "callback", "Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoadCallback;", "loadOptions", "Lcom/mapbox/common/ResourceLoadOptions;", "registerObserver", "observer", "unregisterObserver", "toResourceDescription", "Lcom/mapbox/common/ResourceDescription;", "CallbackAdapter", "libnavui-util_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DefaultResourceLoader extends ResourceLoader {

    @NotNull
    private final ConcurrentHashMap<Long, Cancelable> cancelableMap;

    @NotNull
    private final AtomicLong nextRequestId;

    @NotNull
    private final Queue<ResourceLoadObserver> observers;

    @NotNull
    private final ReachabilityInterface reachability;

    @NotNull
    private final TileStore tileStore;

    public DefaultResourceLoader(@NotNull TileStore tileStore, @NotNull ReachabilityInterface reachability) {
        Intrinsics.j(tileStore, "tileStore");
        Intrinsics.j(reachability, "reachability");
        this.tileStore = tileStore;
        this.reachability = reachability;
        this.nextRequestId = new AtomicLong(0L);
        this.cancelableMap = new ConcurrentHashMap<>();
        this.observers = new ConcurrentLinkedQueue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: load$lambda-0, reason: not valid java name */
    public static final void m2280load$lambda0(DefaultResourceLoader this$0, long j7, CallbackAdapter callbackAdapter, Expected it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(callbackAdapter, "$callbackAdapter");
        Intrinsics.j(it, "it");
        this$0.cancelableMap.remove(Long.valueOf(j7));
        callbackAdapter.run((Expected<ResourceLoadError, ResourceLoadResult>) it);
    }

    private final ResourceLoadOptions loadOptions(ResourceLoadRequest request, long requestId) {
        NetworkRestriction networkRestriction = request.getNetworkRestriction();
        NetworkRestriction networkRestriction2 = NetworkRestriction.DISALLOW_ALL;
        boolean z6 = networkRestriction != networkRestriction2;
        String strS = Intrinsics.s("DefaultResourceLoader-", Long.valueOf(requestId));
        return (!z6 || this.reachability.isReachable()) ? new ResourceLoadOptions(strS, request.getFlags(), request.getNetworkRestriction(), null) : new ResourceLoadOptions(strS, ResourceLoadFlags.ACCEPT_EXPIRED, networkRestriction2, null);
    }

    private final ResourceDescription toResourceDescription(ResourceLoadRequest resourceLoadRequest) {
        return new ResourceDescription(resourceLoadRequest.getUrl(), TileDataDomain.NAVIGATION);
    }

    @Override // com.mapbox.navigation.ui.utils.internal.resource.ResourceLoader
    public void cancel(long requestId) {
        Cancelable cancelableRemove = this.cancelableMap.remove(Long.valueOf(requestId));
        if (cancelableRemove == null) {
            return;
        }
        cancelableRemove.cancel();
    }

    @Override // com.mapbox.navigation.ui.utils.internal.resource.ResourceLoader
    public long load(@NotNull ResourceLoadRequest request, @NotNull ResourceLoadCallback callback) {
        Intrinsics.j(request, "request");
        Intrinsics.j(callback, "callback");
        return load(this.tileStore, request, callback);
    }

    @Override // com.mapbox.navigation.ui.utils.internal.resource.ResourceLoader
    public void registerObserver(@NotNull ResourceLoadObserver observer) {
        Intrinsics.j(observer, "observer");
        this.observers.add(observer);
    }

    @Override // com.mapbox.navigation.ui.utils.internal.resource.ResourceLoader
    public void unregisterObserver(@NotNull ResourceLoadObserver observer) {
        Intrinsics.j(observer, "observer");
        this.observers.remove(observer);
    }

    @Override // com.mapbox.navigation.ui.utils.internal.resource.ResourceLoader
    public long load(@NotNull TileStore tileStore, @NotNull ResourceLoadRequest request, @NotNull ResourceLoadCallback callback) {
        Intrinsics.j(tileStore, "tileStore");
        Intrinsics.j(request, "request");
        Intrinsics.j(callback, "callback");
        final long jIncrementAndGet = this.nextRequestId.incrementAndGet();
        final CallbackAdapter callbackAdapter = new CallbackAdapter(request, callback, this.observers);
        callbackAdapter.notifyOnStart(request);
        ConcurrentHashMap<Long, Cancelable> concurrentHashMap = this.cancelableMap;
        Long lValueOf = Long.valueOf(jIncrementAndGet);
        Cancelable cancelableLoadResource = tileStore.loadResource(toResourceDescription(request), loadOptions(request, jIncrementAndGet), callbackAdapter, new ResourceLoadResultCallback() { // from class: com.mapbox.navigation.ui.utils.internal.resource.a
            @Override // com.mapbox.common.ResourceLoadResultCallback
            public final void run(Expected expected) {
                DefaultResourceLoader.m2280load$lambda0(this.f45496a, jIncrementAndGet, callbackAdapter, expected);
            }
        });
        Intrinsics.i(cancelableLoadResource, "tileStore.loadResource(\n…Adapter.run(it)\n        }");
        concurrentHashMap.put(lValueOf, cancelableLoadResource);
        return jIncrementAndGet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0004J\u001c\u0010\r\u001a\u00020\f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0016J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/mapbox/navigation/ui/utils/internal/resource/DefaultResourceLoader$CallbackAdapter;", "Lcom/mapbox/common/ResourceLoadProgressCallback;", "Lcom/mapbox/common/ResourceLoadResultCallback;", "request", "Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoadRequest;", "callback", "Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoadCallback;", "observers", "Ljava/util/Queue;", "Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoadObserver;", "(Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoadRequest;Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoadCallback;Ljava/util/Queue;)V", "notifyOnStart", "", "run", "result", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/common/ResourceLoadError;", "Lcom/mapbox/common/ResourceLoadResult;", "progress", "Lcom/mapbox/common/ResourceLoadProgress;", "libnavui-util_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    static final class CallbackAdapter implements ResourceLoadProgressCallback, ResourceLoadResultCallback {

        @NotNull
        private final ResourceLoadCallback callback;

        @NotNull
        private final Queue<ResourceLoadObserver> observers;

        @NotNull
        private final ResourceLoadRequest request;

        public CallbackAdapter(@NotNull ResourceLoadRequest request, @NotNull ResourceLoadCallback callback, @NotNull Queue<ResourceLoadObserver> observers) {
            Intrinsics.j(request, "request");
            Intrinsics.j(callback, "callback");
            Intrinsics.j(observers, "observers");
            this.request = request;
            this.callback = callback;
            this.observers = observers;
        }

        public final void notifyOnStart(@NotNull ResourceLoadRequest request) {
            Intrinsics.j(request, "request");
            this.callback.onStart(request);
            Iterator<T> it = this.observers.iterator();
            while (it.hasNext()) {
                ((ResourceLoadObserver) it.next()).onStart(request);
            }
        }

        @Override // com.mapbox.common.ResourceLoadProgressCallback
        public void run(@NotNull ResourceLoadProgress progress) {
            Intrinsics.j(progress, "progress");
            this.callback.onProgress(this.request, progress);
            Iterator<T> it = this.observers.iterator();
            while (it.hasNext()) {
                ((ResourceLoadObserver) it.next()).onProgress(this.request, progress);
            }
        }

        @Override // com.mapbox.common.ResourceLoadResultCallback
        public void run(@NotNull Expected<ResourceLoadError, ResourceLoadResult> result) {
            Intrinsics.j(result, "result");
            this.callback.onFinish(this.request, result);
            Iterator<T> it = this.observers.iterator();
            while (it.hasNext()) {
                ((ResourceLoadObserver) it.next()).onFinish(this.request, result);
            }
        }
    }
}
