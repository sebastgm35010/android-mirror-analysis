package com.mapbox.navigation.ui.maps.guidance.junction.api;

import android.net.Uri;
import androidx.annotation.UiThread;
import com.mapbox.api.directions.v5.models.BannerInstructions;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.common.ResourceLoadError;
import com.mapbox.common.ResourceLoadResult;
import com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer;
import com.mapbox.navigation.ui.maps.guidance.junction.JunctionAction;
import com.mapbox.navigation.ui.maps.guidance.junction.JunctionProcessor;
import com.mapbox.navigation.ui.maps.guidance.junction.JunctionResult;
import com.mapbox.navigation.ui.maps.guidance.junction.model.JunctionError;
import com.mapbox.navigation.ui.maps.guidance.junction.model.JunctionValue;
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
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0010\u001a\u00020\u0011J(\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0018\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00170\u0016J*\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001c2\u0018\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00170\u0016H\u0002J*\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001f2\u0018\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00170\u0016H\u0002J6\u0010 \u001a\u00020\u00112\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0\u00172\u0018\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00170\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000e¨\u0006%"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/junction/api/MapboxJunctionApi;", "", "accessToken", "", "(Ljava/lang/String;)V", "mainJobController", "Lcom/mapbox/navigation/utils/internal/JobControl;", "getMainJobController", "()Lcom/mapbox/navigation/utils/internal/JobControl;", "mainJobController$delegate", "Lkotlin/Lazy;", "resourceLoader", "Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoader;", "getResourceLoader", "()Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoader;", "resourceLoader$delegate", "cancelAll", "", "generateJunction", "instructions", "Lcom/mapbox/api/directions/v5/models/BannerInstructions;", "consumer", "Lcom/mapbox/navigation/ui/base/util/MapboxNavigationConsumer;", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigation/ui/maps/guidance/junction/model/JunctionError;", "Lcom/mapbox/navigation/ui/maps/guidance/junction/model/JunctionValue;", "makeJunctionRequest", "result", "Lcom/mapbox/navigation/ui/maps/guidance/junction/JunctionResult$JunctionAvailable;", "onJunctionAvailable", "data", "", "onJunctionResponse", "loadResult", "Lcom/mapbox/common/ResourceLoadError;", "Lcom/mapbox/common/ResourceLoadResult;", "Companion", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@UiThread
public final class MapboxJunctionApi {

    @Deprecated
    @NotNull
    private static final String ACCESS_TOKEN = "access_token";

    @NotNull
    private static final Companion Companion = new Companion(null);

    @NotNull
    private final String accessToken;

    /* JADX INFO: renamed from: mainJobController$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mainJobController;

    /* JADX INFO: renamed from: resourceLoader$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy resourceLoader;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/junction/api/MapboxJunctionApi$Companion;", "", "()V", "ACCESS_TOKEN", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.guidance.junction.api.MapboxJunctionApi$makeJunctionRequest$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.maps.guidance.junction.api.MapboxJunctionApi$makeJunctionRequest$1", f = "MapboxJunctionApi.kt", i = {}, l = {98}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigationConsumer<Expected<JunctionError, JunctionValue>> $consumer;
        final /* synthetic */ ResourceLoadRequest $loadRequest;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ResourceLoadRequest resourceLoadRequest, MapboxNavigationConsumer<Expected<JunctionError, JunctionValue>> mapboxNavigationConsumer, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$loadRequest = resourceLoadRequest;
            this.$consumer = mapboxNavigationConsumer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MapboxJunctionApi.this.new AnonymousClass1(this.$loadRequest, this.$consumer, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                ResourceLoader resourceLoader = MapboxJunctionApi.this.getResourceLoader();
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
            MapboxJunctionApi.this.onJunctionResponse((Expected) obj, this.$consumer);
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    public MapboxJunctionApi(@NotNull String accessToken) {
        Intrinsics.j(accessToken, "accessToken");
        this.accessToken = accessToken;
        this.mainJobController = LazyKt__LazyJVMKt.b(new Function0<JobControl>() { // from class: com.mapbox.navigation.ui.maps.guidance.junction.api.MapboxJunctionApi$mainJobController$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final JobControl invoke() {
                return InternalJobControlFactory.INSTANCE.createMainScopeJobControl();
            }
        });
        this.resourceLoader = LazyKt__LazyJVMKt.b(new Function0<ResourceLoader>() { // from class: com.mapbox.navigation.ui.maps.guidance.junction.api.MapboxJunctionApi$resourceLoader$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ResourceLoader invoke() {
                return ResourceLoaderFactory.INSTANCE.getInstance();
            }
        });
    }

    private final JobControl getMainJobController() {
        return (JobControl) this.mainJobController.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ResourceLoader getResourceLoader() {
        return (ResourceLoader) this.resourceLoader.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    private final void makeJunctionRequest(JunctionResult.JunctionAvailable result, MapboxNavigationConsumer<Expected<JunctionError, JunctionValue>> consumer) {
        Uri.Builder builderBuildUpon = Uri.parse(result.getJunctionUrl()).buildUpon();
        builderBuildUpon.appendQueryParameter("access_token", this.accessToken);
        String string = builderBuildUpon.build().toString();
        Intrinsics.i(string, "parse(result.junctionUrl…     }.build().toString()");
        l.d(getMainJobController().getScope(), null, null, new AnonymousClass1(((JunctionResult.JunctionRequest) JunctionProcessor.INSTANCE.process(new JunctionAction.PrepareJunctionRequest(string))).getRequest(), consumer, null), 3, null);
    }

    private final void onJunctionAvailable(byte[] data, MapboxNavigationConsumer<Expected<JunctionError, JunctionValue>> consumer) {
        JunctionAction.ParseRasterToBitmap parseRasterToBitmap = new JunctionAction.ParseRasterToBitmap(data);
        JunctionResult junctionResultProcess = JunctionProcessor.INSTANCE.process(parseRasterToBitmap);
        if (junctionResultProcess instanceof JunctionResult.JunctionBitmap.Success) {
            Expected<JunctionError, JunctionValue> expectedCreateValue = ExpectedFactory.createValue(new JunctionValue(((JunctionResult.JunctionBitmap.Success) junctionResultProcess).getJunction()));
            Intrinsics.i(expectedCreateValue, "createValue(JunctionValue(result.junction))");
            consumer.accept(expectedCreateValue);
        } else {
            if (junctionResultProcess instanceof JunctionResult.JunctionBitmap.Failure) {
                Expected<JunctionError, JunctionValue> expectedCreateError = ExpectedFactory.createError(new JunctionError(((JunctionResult.JunctionBitmap.Failure) junctionResultProcess).getMessage(), null));
                Intrinsics.i(expectedCreateError, "createError(JunctionError(result.message, null))");
                consumer.accept(expectedCreateError);
                return;
            }
            Expected<JunctionError, JunctionValue> expectedCreateError2 = ExpectedFactory.createError(new JunctionError("Inappropriate " + junctionResultProcess + " emitted for " + parseRasterToBitmap + '.', null));
            Intrinsics.i(expectedCreateError2, "createError(\n           …ll)\n                    )");
            consumer.accept(expectedCreateError2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onJunctionResponse(Expected<ResourceLoadError, ResourceLoadResult> loadResult, MapboxNavigationConsumer<Expected<JunctionError, JunctionValue>> consumer) {
        JunctionAction.ProcessJunctionResponse processJunctionResponse = new JunctionAction.ProcessJunctionResponse(loadResult);
        JunctionResult junctionResultProcess = JunctionProcessor.INSTANCE.process(processJunctionResponse);
        if (junctionResultProcess instanceof JunctionResult.JunctionRaster.Success) {
            onJunctionAvailable(((JunctionResult.JunctionRaster.Success) junctionResultProcess).getData(), consumer);
            return;
        }
        if (junctionResultProcess instanceof JunctionResult.JunctionRaster.Failure) {
            Expected<JunctionError, JunctionValue> expectedCreateError = ExpectedFactory.createError(new JunctionError(((JunctionResult.JunctionRaster.Failure) junctionResultProcess).getError(), null));
            Intrinsics.i(expectedCreateError, "createError(JunctionError(result.error, null))");
            consumer.accept(expectedCreateError);
        } else {
            if (junctionResultProcess instanceof JunctionResult.JunctionRaster.Empty) {
                Expected<JunctionError, JunctionValue> expectedCreateError2 = ExpectedFactory.createError(new JunctionError("No junction available for current maneuver.", null));
                Intrinsics.i(expectedCreateError2, "createError(\n           …ll)\n                    )");
                consumer.accept(expectedCreateError2);
                return;
            }
            Expected<JunctionError, JunctionValue> expectedCreateError3 = ExpectedFactory.createError(new JunctionError("Inappropriate " + junctionResultProcess + " emitted for " + processJunctionResponse + '.', null));
            Intrinsics.i(expectedCreateError3, "createError(\n           …ll)\n                    )");
            consumer.accept(expectedCreateError3);
        }
    }

    public final void cancelAll() {
        f2.f(getMainJobController().getJob(), null, 1, null);
    }

    public final void generateJunction(@NotNull BannerInstructions instructions, @NotNull MapboxNavigationConsumer<Expected<JunctionError, JunctionValue>> consumer) {
        Intrinsics.j(instructions, "instructions");
        Intrinsics.j(consumer, "consumer");
        JunctionAction.CheckJunctionAvailability checkJunctionAvailability = new JunctionAction.CheckJunctionAvailability(instructions);
        JunctionResult junctionResultProcess = JunctionProcessor.INSTANCE.process(checkJunctionAvailability);
        if (junctionResultProcess instanceof JunctionResult.JunctionAvailable) {
            makeJunctionRequest((JunctionResult.JunctionAvailable) junctionResultProcess, consumer);
            return;
        }
        if (junctionResultProcess instanceof JunctionResult.JunctionUnavailable) {
            Expected<JunctionError, JunctionValue> expectedCreateError = ExpectedFactory.createError(new JunctionError("No junction available for current maneuver.", null));
            Intrinsics.i(expectedCreateError, "createError(\n           …ll)\n                    )");
            consumer.accept(expectedCreateError);
            return;
        }
        Expected<JunctionError, JunctionValue> expectedCreateError2 = ExpectedFactory.createError(new JunctionError("Inappropriate " + junctionResultProcess + " emitted for " + checkJunctionAvailability + '.', null));
        Intrinsics.i(expectedCreateError2, "createError(\n           …ll)\n                    )");
        consumer.accept(expectedCreateError2);
    }
}
