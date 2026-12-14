package com.mapbox.navigation.ui.utils.internal.network;

import com.mapbox.common.DownloadOptions;
import com.mapbox.common.HttpRequest;
import com.mapbox.common.HttpResponse;
import com.mapbox.common.HttpServiceInterceptorInterface;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.collections.k;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0001J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0001J\u001a\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00150\u0014R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/ui/utils/internal/network/HttpServiceInterceptorChain;", "Lcom/mapbox/common/HttpServiceInterceptorInterface;", "()V", "chain", "Ljava/util/Queue;", EasyDriveProp.APP_ADD, "interceptor", "onDownload", "Lcom/mapbox/common/DownloadOptions;", "download", "onRequest", "Lcom/mapbox/common/HttpRequest;", "request", "onResponse", "Lcom/mapbox/common/HttpResponse;", "response", "remove", "removeIf", "", "predicate", "Lkotlin/Function1;", "", "libnavui-util_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class HttpServiceInterceptorChain implements HttpServiceInterceptorInterface {

    @NotNull
    private final Queue<HttpServiceInterceptorInterface> chain = new ConcurrentLinkedQueue();

    @NotNull
    public final HttpServiceInterceptorChain add(@NotNull HttpServiceInterceptorInterface interceptor) {
        Intrinsics.j(interceptor, "interceptor");
        this.chain.add(interceptor);
        return this;
    }

    @Override // com.mapbox.common.HttpServiceInterceptorInterface
    @NotNull
    public DownloadOptions onDownload(@NotNull DownloadOptions download) {
        Intrinsics.j(download, "download");
        Iterator<T> it = this.chain.iterator();
        while (it.hasNext()) {
            download = ((HttpServiceInterceptorInterface) it.next()).onDownload(download);
            Intrinsics.i(download, "interceptor.onDownload(opt)");
        }
        return download;
    }

    @Override // com.mapbox.common.HttpServiceInterceptorInterface
    @NotNull
    public HttpRequest onRequest(@NotNull HttpRequest request) {
        Intrinsics.j(request, "request");
        Iterator<T> it = this.chain.iterator();
        while (it.hasNext()) {
            request = ((HttpServiceInterceptorInterface) it.next()).onRequest(request);
            Intrinsics.i(request, "interceptor.onRequest(req)");
        }
        return request;
    }

    @Override // com.mapbox.common.HttpServiceInterceptorInterface
    @NotNull
    public HttpResponse onResponse(@NotNull HttpResponse response) {
        Intrinsics.j(response, "response");
        Iterator<T> it = this.chain.iterator();
        while (it.hasNext()) {
            response = ((HttpServiceInterceptorInterface) it.next()).onResponse(response);
            Intrinsics.i(response, "interceptor.onResponse(res)");
        }
        return response;
    }

    @NotNull
    public final HttpServiceInterceptorChain remove(@NotNull HttpServiceInterceptorInterface interceptor) {
        Intrinsics.j(interceptor, "interceptor");
        this.chain.remove(interceptor);
        return this;
    }

    public final void removeIf(@NotNull Function1<? super HttpServiceInterceptorInterface, Boolean> predicate) {
        Intrinsics.j(predicate, "predicate");
        k.F(this.chain, predicate);
    }
}
