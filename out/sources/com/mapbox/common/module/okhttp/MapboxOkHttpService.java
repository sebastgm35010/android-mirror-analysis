package com.mapbox.common.module.okhttp;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.common.net.HttpHeaders;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.common.DownloadOptions;
import com.mapbox.common.DownloadStatusCallback;
import com.mapbox.common.GetLifecycleStateCallback;
import com.mapbox.common.HttpMethod;
import com.mapbox.common.HttpRequest;
import com.mapbox.common.HttpRequestError;
import com.mapbox.common.HttpRequestErrorType;
import com.mapbox.common.HttpResponse;
import com.mapbox.common.HttpResponseCallback;
import com.mapbox.common.HttpResponseData;
import com.mapbox.common.HttpServiceInterceptorInterface;
import com.mapbox.common.HttpServiceInterface;
import com.mapbox.common.LifecycleMonitorFactory;
import com.mapbox.common.LifecycleMonitorInterface;
import com.mapbox.common.LifecycleMonitoringState;
import com.mapbox.common.LifecycleObserver;
import com.mapbox.common.LifecycleState;
import com.mapbox.common.MapboxSDKCommon;
import com.mapbox.common.NetworkRestriction;
import com.mapbox.common.NetworkStatus;
import com.mapbox.common.OfflineSwitch;
import com.mapbox.common.OfflineSwitchObserver;
import com.mapbox.common.ReachabilityChanged;
import com.mapbox.common.ReachabilityFactory;
import com.mapbox.common.ReachabilityInterface;
import com.mapbox.common.ResultCallback;
import com.mapbox.common.UploadOptions;
import com.mapbox.common.UploadServiceInterface;
import com.mapbox.common.UploadStatusCallback;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.Call;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: loaded from: classes5.dex */
public class MapboxOkHttpService implements HttpServiceInterface, UploadServiceInterface {
    private static final String TAG = "MapboxOkHttpService";
    private static final List<String> allowFromBackgroundList = Arrays.asList("https://api.mapbox.com/sdk-sessions/v1", "https://events.mapbox.com", "https://config.mapbox.com", "https://api-events-staging.tilestream.net", "https://api-events-config-staging.tilestream.net", "https://cloudfront-staging.tilestream.net");
    private static final String emptyHostname = "";
    private final AtomicBoolean allowBackgroundRequests;
    private final LazyClient downloadClient;
    private final Map<Long, QueuedRequest> foregroundRequests;
    private final LazyClient httpClient;
    private LifecycleMonitorInterface lifecycleMonitor;
    private LifecycleObserver lifecycleObserver;
    private LifecycleState lifecycleState;
    private NetworkStatus networkStatus;
    private final AtomicBoolean offline;
    private final OfflineSwitchObserver offlineObserver;
    private final AtomicBoolean pauseRequestsOnDemand;

    @VisibleForTesting(otherwise = 2)
    protected final Map<Long, CallbackWrapper> pendingCalls;
    private final ReachabilityInterface reachability;
    protected final ReachabilityChanged reachabilityChanged;

    /* JADX INFO: renamed from: com.mapbox.common.module.okhttp.MapboxOkHttpService$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$mapbox$common$HttpMethod;
        static final /* synthetic */ int[] $SwitchMap$com$mapbox$common$NetworkRestriction;

        static {
            int[] iArr = new int[HttpMethod.values().length];
            $SwitchMap$com$mapbox$common$HttpMethod = iArr;
            try {
                iArr[HttpMethod.HEAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$mapbox$common$HttpMethod[HttpMethod.GET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$mapbox$common$HttpMethod[HttpMethod.POST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[NetworkRestriction.values().length];
            $SwitchMap$com$mapbox$common$NetworkRestriction = iArr2;
            try {
                iArr2[NetworkRestriction.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$mapbox$common$NetworkRestriction[NetworkRestriction.DISALLOW_EXPENSIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$mapbox$common$NetworkRestriction[NetworkRestriction.DISALLOW_ALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private class HttpServiceGetLifecycleStateCallback implements GetLifecycleStateCallback {
        private HttpServiceGetLifecycleStateCallback() {
        }

        @Override // com.mapbox.common.GetLifecycleStateCallback
        public void run(@NonNull Expected<String, LifecycleState> expected) {
            if (expected.isValue()) {
                MapboxOkHttpService.this.lifecycleState = expected.getValue();
            } else {
                MapboxOkHttpService.this.lifecycleState = LifecycleState.UNKNOWN;
            }
        }

        /* synthetic */ HttpServiceGetLifecycleStateCallback(MapboxOkHttpService mapboxOkHttpService, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    private class HttpServiceLifecycleObserver implements LifecycleObserver {
        private HttpServiceLifecycleObserver() {
        }

        @Override // com.mapbox.common.LifecycleObserver
        public void onLifecycleStateChanged(@NonNull LifecycleState lifecycleState) {
            boolean z6 = MapboxOkHttpService.this.lifecycleState == LifecycleState.FOREGROUND || MapboxOkHttpService.this.lifecycleState == LifecycleState.MOVING_FOREGROUND;
            MapboxOkHttpService.this.lifecycleState = lifecycleState;
            if (MapboxOkHttpService.this.foregroundRequests.isEmpty() || z6 || !MapboxOkHttpService.this.canSendForegroundRequest()) {
                return;
            }
            MapboxOkHttpService.this.processForegroundQueue();
        }

        @Override // com.mapbox.common.LifecycleObserver
        public void onMonitoringStateChanged(@NonNull LifecycleMonitoringState lifecycleMonitoringState, @Nullable String str) {
            if (str != null || lifecycleMonitoringState == LifecycleMonitoringState.STOPPED) {
                MapboxOkHttpService.this.lifecycleState = LifecycleState.UNKNOWN;
            }
        }

        /* synthetic */ HttpServiceLifecycleObserver(MapboxOkHttpService mapboxOkHttpService, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    private class HttpServiceOfflineSwitchObserver implements OfflineSwitchObserver {
        private HttpServiceOfflineSwitchObserver() {
        }

        @Override // com.mapbox.common.OfflineSwitchObserver
        public void statusChanged(boolean z6) {
            MapboxOkHttpService.this.offline.set(!z6);
            if (z6) {
                return;
            }
            Iterator<CallbackWrapper> it = MapboxOkHttpService.this.pendingCalls.values().iterator();
            while (it.hasNext()) {
                it.next().cancel(new HttpRequestError(HttpRequestErrorType.CONNECTION_ERROR, "Connection lost"));
            }
        }

        /* synthetic */ HttpServiceOfflineSwitchObserver(MapboxOkHttpService mapboxOkHttpService, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    private class QueuedRequest {
        public final Call call;
        public final CallbackWrapper callback;

        public QueuedRequest(Call call, CallbackWrapper callbackWrapper) {
            this.call = call;
            this.callback = callbackWrapper;
        }
    }

    public MapboxOkHttpService() {
        ReachabilityInterface reachabilityInterfaceReachability = ReachabilityFactory.reachability("");
        this.reachability = reachabilityInterfaceReachability;
        this.networkStatus = reachabilityInterfaceReachability.currentNetworkStatus();
        HttpServiceOfflineSwitchObserver httpServiceOfflineSwitchObserver = new HttpServiceOfflineSwitchObserver(this, null);
        this.offlineObserver = httpServiceOfflineSwitchObserver;
        this.offline = new AtomicBoolean(false);
        ReachabilityChanged reachabilityChanged = new ReachabilityChanged() { // from class: com.mapbox.common.module.okhttp.a
            @Override // com.mapbox.common.ReachabilityChanged
            public final void run(NetworkStatus networkStatus) {
                this.f45018a.lambda$new$0(networkStatus);
            }
        };
        this.reachabilityChanged = reachabilityChanged;
        this.foregroundRequests = new ConcurrentHashMap();
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        this.allowBackgroundRequests = atomicBoolean;
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
        this.pauseRequestsOnDemand = atomicBoolean2;
        this.lifecycleMonitor = null;
        this.lifecycleObserver = null;
        this.lifecycleState = LifecycleState.UNKNOWN;
        this.pendingCalls = new ConcurrentHashMap();
        this.httpClient = new LazyClient(null, false);
        this.downloadClient = new LazyClient(null, true);
        OfflineSwitch.getInstance().registerObserver(httpServiceOfflineSwitchObserver);
        reachabilityInterfaceReachability.addListener(reachabilityChanged);
        reachabilityInterfaceReachability.start();
        Context context = MapboxSDKCommon.INSTANCE.getContext();
        if (context != null) {
            String packageName = context.getPackageName();
            Resources resources = context.getResources();
            if (resources != null) {
                int identifier = resources.getIdentifier("com.mapbox.common.http.allow_background_requests", "bool", packageName);
                if (identifier != 0) {
                    atomicBoolean.set(resources.getBoolean(identifier));
                }
                int identifier2 = resources.getIdentifier("com.mapbox.common.http.pause_requests_on_demand", "bool", packageName);
                if (identifier2 != 0) {
                    atomicBoolean2.set(resources.getBoolean(identifier2));
                }
            }
        }
        if (!atomicBoolean.get() || atomicBoolean2.get()) {
            disableBackgroundRequests();
        }
    }

    private boolean allowAlways(String str) {
        Iterator<String> it = allowFromBackgroundList.iterator();
        while (it.hasNext()) {
            if (str.startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    static Request buildRequest(@NonNull HttpRequest httpRequest) throws IllegalArgumentException {
        Request.Builder builder = new Request.Builder();
        String url = httpRequest.getUrl();
        builder.url(url).tag(url.toLowerCase(Locale.US));
        for (Map.Entry<String, String> entry : httpRequest.getHeaders().entrySet()) {
            builder.addHeader(entry.getKey(), entry.getValue());
        }
        if (httpRequest.getKeepCompression()) {
            builder.addHeader(HttpHeaders.ACCEPT_ENCODING, "gzip, deflate");
        }
        int i7 = AnonymousClass1.$SwitchMap$com$mapbox$common$HttpMethod[httpRequest.getMethod().ordinal()];
        if (i7 == 1) {
            builder.head();
        } else if (i7 == 2) {
            builder.get();
        } else if (i7 == 3) {
            byte[] body = httpRequest.getBody();
            if (body == null) {
                body = new byte[0];
            }
            builder.post(RequestBody.create((MediaType) null, body));
        }
        return builder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean canSendForegroundRequest() {
        LifecycleState lifecycleState = this.lifecycleState;
        return lifecycleState == LifecycleState.FOREGROUND || lifecycleState == LifecycleState.MOVING_FOREGROUND || lifecycleState == LifecycleState.UNKNOWN;
    }

    private boolean checkAndRemovePauseInBackgroundHeader(Request request) {
        for (int i7 = 0; i7 < request.headers().size(); i7++) {
            String strName = request.headers().name(i7);
            if (strName.equalsIgnoreCase("X-Mapbox-Pause-In-Background")) {
                request.newBuilder().headers(request.headers().newBuilder().removeAll(strName).build()).build();
                return true;
            }
        }
        return false;
    }

    @NonNull
    static HashMap<String, String> generateOutputHeaders(@NonNull Response response) {
        HashMap<String, String> map = new HashMap<>();
        Headers headers = response.headers();
        for (int i7 = 0; i7 < headers.size(); i7++) {
            map.put(headers.name(i7).toLowerCase(), headers.value(i7));
        }
        return map;
    }

    private void handleResponse(HttpResponseCallback httpResponseCallback, HttpRequest httpRequest, Expected<HttpRequestError, HttpResponseData> expected) {
        httpResponseCallback.run(new HttpResponse(httpRequest, expected));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(NetworkStatus networkStatus) {
        this.networkStatus = networkStatus;
    }

    private boolean needToPauseRequest(Request request) {
        boolean zCheckAndRemovePauseInBackgroundHeader = checkAndRemovePauseInBackgroundHeader(request);
        if (canSendForegroundRequest()) {
            return false;
        }
        if (this.pauseRequestsOnDemand.get() && zCheckAndRemovePauseInBackgroundHeader) {
            return true;
        }
        if (this.allowBackgroundRequests.get()) {
            return false;
        }
        return !allowAlways(request.url().getUrl());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processForegroundQueue() {
        while (!this.foregroundRequests.isEmpty() && canSendForegroundRequest()) {
            Map.Entry<Long, QueuedRequest> next = this.foregroundRequests.entrySet().iterator().next();
            Long key = next.getKey();
            QueuedRequest value = next.getValue();
            value.call.enqueue(value.callback);
            this.foregroundRequests.remove(key);
        }
    }

    void addDownloadCall(@NonNull Request request, @NonNull CallbackWrapper.RequestCallback requestCallback, long j7, Long l6, NetworkRestriction networkRestriction) {
        if (this.offline.get()) {
            requestCallback.onFailure(new HttpRequestError(HttpRequestErrorType.CONNECTION_ERROR, "Not connected"));
            return;
        }
        int i7 = AnonymousClass1.$SwitchMap$com$mapbox$common$NetworkRestriction[networkRestriction.ordinal()];
        if (i7 != 2) {
            if (i7 == 3) {
                requestCallback.onFailure(new HttpRequestError(HttpRequestErrorType.CONNECTION_ERROR, "Not allowed"));
                return;
            }
        } else if (this.networkStatus == NetworkStatus.REACHABLE_VIA_WWAN) {
            requestCallback.onFailure(new HttpRequestError(HttpRequestErrorType.CONNECTION_ERROR, "No connection satisfies network restriction"));
            return;
        }
        Call callNewCall = this.downloadClient.get().newCall(request);
        callNewCall.timeout().timeout(l6.longValue(), TimeUnit.SECONDS);
        CallbackWrapper callbackWrapper = new CallbackWrapper(this, j7, callNewCall, requestCallback);
        if (needToPauseRequest(request)) {
            this.foregroundRequests.put(Long.valueOf(j7), new QueuedRequest(callNewCall, callbackWrapper));
        } else {
            callNewCall.enqueue(callbackWrapper);
        }
        this.pendingCalls.put(Long.valueOf(j7), callbackWrapper);
    }

    void addUploadCall(@NonNull Request request, @NonNull CallbackWrapper.RequestCallback requestCallback, long j7, Long l6, NetworkRestriction networkRestriction) {
        if (this.offline.get()) {
            requestCallback.onFailure(new HttpRequestError(HttpRequestErrorType.CONNECTION_ERROR, "Not connected"));
            return;
        }
        int i7 = AnonymousClass1.$SwitchMap$com$mapbox$common$NetworkRestriction[networkRestriction.ordinal()];
        if (i7 != 2) {
            if (i7 == 3) {
                requestCallback.onFailure(new HttpRequestError(HttpRequestErrorType.CONNECTION_ERROR, "Not allowed"));
                return;
            }
        } else if (this.networkStatus == NetworkStatus.REACHABLE_VIA_WWAN) {
            requestCallback.onFailure(new HttpRequestError(HttpRequestErrorType.CONNECTION_ERROR, "No connection satisfies network restriction"));
            return;
        }
        Call callNewCall = this.downloadClient.get().newCall(request);
        callNewCall.timeout().timeout(l6.longValue(), TimeUnit.SECONDS);
        CallbackWrapper callbackWrapper = new CallbackWrapper(this, j7, callNewCall, requestCallback);
        if (needToPauseRequest(request)) {
            this.foregroundRequests.put(Long.valueOf(j7), new QueuedRequest(callNewCall, callbackWrapper));
        } else {
            callNewCall.enqueue(callbackWrapper);
        }
        this.pendingCalls.put(Long.valueOf(j7), callbackWrapper);
    }

    @Override // com.mapbox.common.HttpServiceInterface
    public void cancelRequest(long j7, @NonNull ResultCallback resultCallback) {
        boolean z6;
        CallbackWrapper callbackWrapper = this.pendingCalls.get(Long.valueOf(j7));
        if (callbackWrapper != null) {
            callbackWrapper.cancel();
            removeCall(j7);
            z6 = true;
        } else {
            z6 = false;
        }
        resultCallback.run(z6);
    }

    @Override // com.mapbox.common.UploadServiceInterface
    public void cancelUpload(long j7, @NonNull ResultCallback resultCallback) {
        cancelRequest(j7, resultCallback);
    }

    @VisibleForTesting(otherwise = 2)
    public void disableBackgroundRequests() {
        this.allowBackgroundRequests.set(false);
        if (this.lifecycleMonitor == null || this.lifecycleObserver == null) {
            this.lifecycleMonitor = LifecycleMonitorFactory.getOrCreate();
            AnonymousClass1 anonymousClass1 = null;
            HttpServiceLifecycleObserver httpServiceLifecycleObserver = new HttpServiceLifecycleObserver(this, anonymousClass1);
            this.lifecycleObserver = httpServiceLifecycleObserver;
            this.lifecycleMonitor.registerObserver(httpServiceLifecycleObserver);
            this.lifecycleMonitor.getLifecycleState(new HttpServiceGetLifecycleStateCallback(this, anonymousClass1));
        }
    }

    @VisibleForTesting(otherwise = 2)
    public void disablePauseRequestsOnDemand() {
        this.pauseRequestsOnDemand.set(false);
    }

    @Override // com.mapbox.common.HttpServiceInterface
    public long download(@NonNull DownloadOptions downloadOptions, @NonNull DownloadStatusCallback downloadStatusCallback) {
        long newId = IdGenerator.getNewId();
        new DownloadRunnable(downloadOptions, downloadStatusCallback, newId, this).run();
        return newId;
    }

    @VisibleForTesting(otherwise = 2)
    public void enableBackgroundRequests() {
        this.allowBackgroundRequests.set(true);
    }

    @VisibleForTesting(otherwise = 2)
    public void enablePauseRequestsOnDemand() {
        this.pauseRequestsOnDemand.set(true);
        if (this.lifecycleMonitor == null || this.lifecycleObserver == null) {
            this.lifecycleMonitor = LifecycleMonitorFactory.getOrCreate();
            AnonymousClass1 anonymousClass1 = null;
            HttpServiceLifecycleObserver httpServiceLifecycleObserver = new HttpServiceLifecycleObserver(this, anonymousClass1);
            this.lifecycleObserver = httpServiceLifecycleObserver;
            this.lifecycleMonitor.registerObserver(httpServiceLifecycleObserver);
            this.lifecycleMonitor.getLifecycleState(new HttpServiceGetLifecycleStateCallback(this, anonymousClass1));
        }
    }

    @VisibleForTesting(otherwise = 2)
    public int getForegroundQueueSize() {
        return this.foregroundRequests.size();
    }

    void removeCall(long j7) {
        this.pendingCalls.remove(Long.valueOf(j7));
        this.foregroundRequests.remove(Long.valueOf(j7));
    }

    @Override // com.mapbox.common.HttpServiceInterface
    public long request(@NonNull HttpRequest httpRequest, @NonNull HttpResponseCallback httpResponseCallback) {
        long newId = IdGenerator.getNewId();
        if (this.offline.get()) {
            handleResponse(httpResponseCallback, httpRequest, ExpectedFactory.createError(new HttpRequestError(HttpRequestErrorType.CONNECTION_ERROR, "Not connected")));
            return newId;
        }
        int i7 = AnonymousClass1.$SwitchMap$com$mapbox$common$NetworkRestriction[httpRequest.getNetworkRestriction().ordinal()];
        if (i7 != 2) {
            if (i7 == 3) {
                handleResponse(httpResponseCallback, httpRequest, ExpectedFactory.createError(new HttpRequestError(HttpRequestErrorType.CONNECTION_ERROR, "Not allowed")));
                return newId;
            }
        } else if (this.networkStatus == NetworkStatus.REACHABLE_VIA_WWAN) {
            handleResponse(httpResponseCallback, httpRequest, ExpectedFactory.createError(new HttpRequestError(HttpRequestErrorType.CONNECTION_ERROR, "No connection satisfies network restriction")));
            return newId;
        }
        try {
            Request requestBuildRequest = buildRequest(httpRequest);
            Call callNewCall = this.httpClient.get().newCall(requestBuildRequest);
            callNewCall.timeout().timeout(httpRequest.getTimeout(), TimeUnit.SECONDS);
            CallbackWrapper callbackWrapper = new CallbackWrapper(this, newId, callNewCall, new HttpCallback(httpRequest, httpResponseCallback));
            this.pendingCalls.put(Long.valueOf(newId), callbackWrapper);
            if (needToPauseRequest(requestBuildRequest)) {
                this.foregroundRequests.put(Long.valueOf(newId), new QueuedRequest(callNewCall, callbackWrapper));
            } else {
                callNewCall.enqueue(callbackWrapper);
            }
        } catch (Exception e7) {
            handleResponse(httpResponseCallback, httpRequest, ExpectedFactory.createError(new HttpRequestError(HttpRequestErrorType.OTHER_ERROR, String.valueOf(e7.getMessage()))));
        }
        return newId;
    }

    @Override // com.mapbox.common.HttpServiceInterface
    public void setInterceptor(@Nullable HttpServiceInterceptorInterface httpServiceInterceptorInterface) {
    }

    @Override // com.mapbox.common.HttpServiceInterface
    public void setMaxRequestsPerHost(byte b7) {
        this.httpClient.setMaxRequestsPerHost(b7);
        this.downloadClient.setMaxRequestsPerHost(b7);
    }

    @Override // com.mapbox.common.HttpServiceInterface
    public boolean supportsKeepCompression() {
        return true;
    }

    @Override // com.mapbox.common.UploadServiceInterface
    public long upload(@NonNull UploadOptions uploadOptions, @NonNull UploadStatusCallback uploadStatusCallback) {
        long newId = IdGenerator.getNewId();
        new UploadRunnable(uploadOptions, uploadStatusCallback, newId, this).run();
        return newId;
    }
}
