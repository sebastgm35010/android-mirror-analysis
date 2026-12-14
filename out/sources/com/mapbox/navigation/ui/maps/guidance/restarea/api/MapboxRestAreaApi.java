package com.mapbox.navigation.ui.maps.guidance.restarea.api;

import android.net.Uri;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.mapbox.api.directions.v5.models.BannerInstructions;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.common.ResourceLoadError;
import com.mapbox.common.ResourceLoadResult;
import com.mapbox.navigation.base.trip.model.RouteProgress;
import com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer;
import com.mapbox.navigation.ui.maps.guidance.restarea.RestAreaAction;
import com.mapbox.navigation.ui.maps.guidance.restarea.RestAreaProcessor;
import com.mapbox.navigation.ui.maps.guidance.restarea.RestAreaResult;
import com.mapbox.navigation.ui.maps.guidance.restarea.model.MapboxRestAreaOptions;
import com.mapbox.navigation.ui.maps.guidance.restarea.model.RestAreaGuideMapError;
import com.mapbox.navigation.ui.maps.guidance.restarea.model.RestAreaGuideMapValue;
import com.mapbox.navigation.ui.utils.internal.resource.ResourceLoadRequest;
import com.mapbox.navigation.ui.utils.internal.resource.ResourceLoader;
import com.mapbox.navigation.ui.utils.internal.resource.ResourceLoaderExtensionsKt;
import com.mapbox.navigation.ui.utils.internal.resource.ResourceLoaderFactory;
import com.mapbox.navigation.utils.internal.InternalJobControlFactory;
import com.mapbox.navigation.utils.internal.JobControl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 /2\u00020\u0001:\u0001/B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0016\u001a\u00020\u0017J(\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0018\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d0\u001cJ(\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\"2\u0018\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d0\u001cJ,\u0010#\u001a\u00020\u00172\b\u0010$\u001a\u0004\u0018\u00010\u00032\u0018\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d0\u001cH\u0002J6\u0010%\u001a\u00020\u00172\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0\u001d2\u0018\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d0\u001cH\u0002J*\u0010)\u001a\u00020\u00172\u0006\u0010*\u001a\u00020+2\u0018\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d0\u001cH\u0002J*\u0010,\u001a\u00020\u00172\u0006\u0010-\u001a\u00020.2\u0018\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d0\u001cH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0013\u0010\u0014¨\u00060"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/restarea/api/MapboxRestAreaApi;", "", "accessToken", "", "options", "Lcom/mapbox/navigation/ui/maps/guidance/restarea/model/MapboxRestAreaOptions;", "(Ljava/lang/String;Lcom/mapbox/navigation/ui/maps/guidance/restarea/model/MapboxRestAreaOptions;)V", "getAccessToken", "()Ljava/lang/String;", "mainJobController", "Lcom/mapbox/navigation/utils/internal/JobControl;", "getMainJobController", "()Lcom/mapbox/navigation/utils/internal/JobControl;", "mainJobController$delegate", "Lkotlin/Lazy;", "getOptions", "()Lcom/mapbox/navigation/ui/maps/guidance/restarea/model/MapboxRestAreaOptions;", "resourceLoader", "Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoader;", "getResourceLoader", "()Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoader;", "resourceLoader$delegate", "cancelAll", "", "generateRestAreaGuideMap", "instructions", "Lcom/mapbox/api/directions/v5/models/BannerInstructions;", "consumer", "Lcom/mapbox/navigation/ui/base/util/MapboxNavigationConsumer;", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigation/ui/maps/guidance/restarea/model/RestAreaGuideMapError;", "Lcom/mapbox/navigation/ui/maps/guidance/restarea/model/RestAreaGuideMapValue;", "generateUpcomingRestAreaGuideMap", "routeProgress", "Lcom/mapbox/navigation/base/trip/model/RouteProgress;", "onError", CrashHianalyticsData.MESSAGE, "onGuideMapResponse", "loadResult", "Lcom/mapbox/common/ResourceLoadError;", "Lcom/mapbox/common/ResourceLoadResult;", "onSvgAvailable", "svg", "", "requestGuideMap", "result", "Lcom/mapbox/navigation/ui/maps/guidance/restarea/RestAreaResult$RestAreaMapAvailable;", "Companion", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxRestAreaApi {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String KEY = "access_token";

    @NotNull
    private final String accessToken;

    /* JADX INFO: renamed from: mainJobController$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mainJobController;

    @NotNull
    private final MapboxRestAreaOptions options;

    /* JADX INFO: renamed from: resourceLoader$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy resourceLoader;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/restarea/api/MapboxRestAreaApi$Companion;", "", "()V", "KEY", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.guidance.restarea.api.MapboxRestAreaApi$requestGuideMap$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.maps.guidance.restarea.api.MapboxRestAreaApi$requestGuideMap$1", f = "MapboxRestAreaApi.kt", i = {}, l = {121}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigationConsumer<Expected<RestAreaGuideMapError, RestAreaGuideMapValue>> $consumer;
        final /* synthetic */ ResourceLoadRequest $loadRequest;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ResourceLoadRequest resourceLoadRequest, MapboxNavigationConsumer<Expected<RestAreaGuideMapError, RestAreaGuideMapValue>> mapboxNavigationConsumer, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$loadRequest = resourceLoadRequest;
            this.$consumer = mapboxNavigationConsumer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MapboxRestAreaApi.this.new AnonymousClass1(this.$loadRequest, this.$consumer, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                ResourceLoader resourceLoader = MapboxRestAreaApi.this.getResourceLoader();
                ResourceLoadRequest resourceLoadRequest = this.$loadRequest;
                this.label = 1;
                obj = ResourceLoaderExtensionsKt.load(resourceLoader, resourceLoadRequest, this);
                if (obj == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            MapboxRestAreaApi.this.onGuideMapResponse((Expected) obj, this.$consumer);
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public MapboxRestAreaApi(@NotNull String accessToken) {
        this(accessToken, null, 2, 0 == true ? 1 : 0);
        Intrinsics.j(accessToken, "accessToken");
    }

    private final JobControl getMainJobController() {
        return (JobControl) this.mainJobController.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ResourceLoader getResourceLoader() {
        return (ResourceLoader) this.resourceLoader.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    private final void onError(String message, MapboxNavigationConsumer<Expected<RestAreaGuideMapError, RestAreaGuideMapValue>> consumer) {
        Expected<RestAreaGuideMapError, RestAreaGuideMapValue> expectedCreateError = ExpectedFactory.createError(new RestAreaGuideMapError(message, null));
        Intrinsics.i(expectedCreateError, "createError(\n           …          )\n            )");
        consumer.accept(expectedCreateError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onGuideMapResponse(Expected<ResourceLoadError, ResourceLoadResult> loadResult, MapboxNavigationConsumer<Expected<RestAreaGuideMapError, RestAreaGuideMapValue>> consumer) {
        RestAreaAction.ProcessRestAreaMapResponse processRestAreaMapResponse = new RestAreaAction.ProcessRestAreaMapResponse(loadResult);
        RestAreaResult restAreaResultProcess = RestAreaProcessor.INSTANCE.process(processRestAreaMapResponse);
        if (restAreaResultProcess instanceof RestAreaResult.RestAreaMapSvg.Success) {
            onSvgAvailable(((RestAreaResult.RestAreaMapSvg.Success) restAreaResultProcess).getData(), consumer);
            return;
        }
        if (restAreaResultProcess instanceof RestAreaResult.RestAreaMapSvg.Failure) {
            onError(((RestAreaResult.RestAreaMapSvg.Failure) restAreaResultProcess).getError(), consumer);
            return;
        }
        if (restAreaResultProcess instanceof RestAreaResult.RestAreaMapSvg.Empty) {
            onError("No service/parking area guide map available.", consumer);
            return;
        }
        onError("Inappropriate " + restAreaResultProcess + " emitted for " + processRestAreaMapResponse + '.', consumer);
    }

    private final void onSvgAvailable(byte[] svg, MapboxNavigationConsumer<Expected<RestAreaGuideMapError, RestAreaGuideMapValue>> consumer) {
        RestAreaAction.ParseSvgToBitmap parseSvgToBitmap = new RestAreaAction.ParseSvgToBitmap(svg, this.options);
        RestAreaResult restAreaResultProcess = RestAreaProcessor.INSTANCE.process(parseSvgToBitmap);
        if (restAreaResultProcess instanceof RestAreaResult.RestAreaBitmap.Success) {
            Expected<RestAreaGuideMapError, RestAreaGuideMapValue> expectedCreateValue = ExpectedFactory.createValue(new RestAreaGuideMapValue(((RestAreaResult.RestAreaBitmap.Success) restAreaResultProcess).getRestAreaGuideMap()));
            Intrinsics.i(expectedCreateValue, "createValue(\n           …ap)\n                    )");
            consumer.accept(expectedCreateValue);
        } else {
            if (restAreaResultProcess instanceof RestAreaResult.RestAreaBitmap.Failure) {
                onError(((RestAreaResult.RestAreaBitmap.Failure) restAreaResultProcess).getError(), consumer);
                return;
            }
            onError("Inappropriate " + restAreaResultProcess + " emitted for " + parseSvgToBitmap + '.', consumer);
        }
    }

    private final void requestGuideMap(RestAreaResult.RestAreaMapAvailable result, MapboxNavigationConsumer<Expected<RestAreaGuideMapError, RestAreaGuideMapValue>> consumer) {
        Uri.Builder builderBuildUpon = Uri.parse(result.getSapaMapUrl()).buildUpon();
        builderBuildUpon.appendQueryParameter("access_token", getAccessToken());
        String string = builderBuildUpon.build().toString();
        Intrinsics.i(string, "parse(result.sapaMapUrl)…     }.build().toString()");
        l.d(getMainJobController().getScope(), null, null, new AnonymousClass1(((RestAreaResult.RestAreaMapRequest) RestAreaProcessor.INSTANCE.process(new RestAreaAction.PrepareRestAreaMapRequest(string))).getRequest(), consumer, null), 3, null);
    }

    public final void cancelAll() {
        f2.f(getMainJobController().getJob(), null, 1, null);
    }

    public final void generateRestAreaGuideMap(@NotNull BannerInstructions instructions, @NotNull MapboxNavigationConsumer<Expected<RestAreaGuideMapError, RestAreaGuideMapValue>> consumer) {
        Intrinsics.j(instructions, "instructions");
        Intrinsics.j(consumer, "consumer");
        RestAreaAction.CheckRestAreaMapAvailability checkRestAreaMapAvailability = new RestAreaAction.CheckRestAreaMapAvailability(instructions);
        RestAreaResult restAreaResultProcess = RestAreaProcessor.INSTANCE.process(checkRestAreaMapAvailability);
        if (restAreaResultProcess instanceof RestAreaResult.RestAreaMapAvailable) {
            requestGuideMap((RestAreaResult.RestAreaMapAvailable) restAreaResultProcess, consumer);
            return;
        }
        if (restAreaResultProcess instanceof RestAreaResult.RestAreaMapUnavailable) {
            onError("No service/parking area guide map available.", consumer);
            return;
        }
        onError("Inappropriate " + restAreaResultProcess + " emitted for " + checkRestAreaMapAvailability + '.', consumer);
    }

    public final void generateUpcomingRestAreaGuideMap(@NotNull RouteProgress routeProgress, @NotNull MapboxNavigationConsumer<Expected<RestAreaGuideMapError, RestAreaGuideMapValue>> consumer) {
        Intrinsics.j(routeProgress, "routeProgress");
        Intrinsics.j(consumer, "consumer");
        RestAreaAction.CheckUpcomingRestStop checkUpcomingRestStop = new RestAreaAction.CheckUpcomingRestStop(routeProgress);
        RestAreaResult restAreaResultProcess = RestAreaProcessor.INSTANCE.process(checkUpcomingRestStop);
        if (restAreaResultProcess instanceof RestAreaResult.RestAreaMapAvailable) {
            requestGuideMap((RestAreaResult.RestAreaMapAvailable) restAreaResultProcess, consumer);
            return;
        }
        if (restAreaResultProcess instanceof RestAreaResult.RestAreaMapUnavailable) {
            onError("No service/parking area guide map available.", consumer);
            return;
        }
        onError("Inappropriate " + restAreaResultProcess + " emitted for " + checkUpcomingRestStop + '.', consumer);
    }

    @NotNull
    public final String getAccessToken() {
        return this.accessToken;
    }

    @NotNull
    public final MapboxRestAreaOptions getOptions() {
        return this.options;
    }

    @JvmOverloads
    public MapboxRestAreaApi(@NotNull String accessToken, @NotNull MapboxRestAreaOptions options) {
        Intrinsics.j(accessToken, "accessToken");
        Intrinsics.j(options, "options");
        this.accessToken = accessToken;
        this.options = options;
        this.mainJobController = LazyKt__LazyJVMKt.b(new Function0<JobControl>() { // from class: com.mapbox.navigation.ui.maps.guidance.restarea.api.MapboxRestAreaApi$mainJobController$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final JobControl invoke() {
                return InternalJobControlFactory.INSTANCE.createMainScopeJobControl();
            }
        });
        this.resourceLoader = LazyKt__LazyJVMKt.b(new Function0<ResourceLoader>() { // from class: com.mapbox.navigation.ui.maps.guidance.restarea.api.MapboxRestAreaApi$resourceLoader$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ResourceLoader invoke() {
                return ResourceLoaderFactory.INSTANCE.getInstance();
            }
        });
    }

    public /* synthetic */ MapboxRestAreaApi(String str, MapboxRestAreaOptions mapboxRestAreaOptions, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i7 & 2) != 0 ? new MapboxRestAreaOptions.Builder().build() : mapboxRestAreaOptions);
    }
}
