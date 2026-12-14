package com.mapbox.navigation.ui.maps.guidance.signboard.api;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import com.mapbox.api.directions.v5.models.BannerInstructions;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.common.ResourceLoadError;
import com.mapbox.common.ResourceLoadResult;
import com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer;
import com.mapbox.navigation.ui.maps.guidance.signboard.SignboardAction;
import com.mapbox.navigation.ui.maps.guidance.signboard.SignboardProcessor;
import com.mapbox.navigation.ui.maps.guidance.signboard.SignboardResult;
import com.mapbox.navigation.ui.maps.guidance.signboard.model.MapboxSignboardOptions;
import com.mapbox.navigation.ui.maps.guidance.signboard.model.SignboardError;
import com.mapbox.navigation.ui.maps.guidance.signboard.model.SignboardValue;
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
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\u0018\u0000 +2\u00020\u0001:\u0001+B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\u000bJ\u0006\u0010\u0017\u001a\u00020\u0018J(\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001b2\u0018\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001e0\u001dJ*\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020#2\u0018\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001e0\u001dH\u0002J6\u0010$\u001a\u00020\u00182\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0\u001e2\u0018\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001e0\u001dH\u0002J*\u0010(\u001a\u00020\u00182\u0006\u0010)\u001a\u00020*2\u0018\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001e0\u001dH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015¨\u0006,"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/signboard/api/MapboxSignboardApi;", "", "accessToken", "", "applicationContext", "Landroid/content/Context;", "options", "Lcom/mapbox/navigation/ui/maps/guidance/signboard/model/MapboxSignboardOptions;", "(Ljava/lang/String;Landroid/content/Context;Lcom/mapbox/navigation/ui/maps/guidance/signboard/model/MapboxSignboardOptions;)V", "parser", "Lcom/mapbox/navigation/ui/maps/guidance/signboard/api/SvgToBitmapParser;", "(Ljava/lang/String;Lcom/mapbox/navigation/ui/maps/guidance/signboard/api/SvgToBitmapParser;Lcom/mapbox/navigation/ui/maps/guidance/signboard/model/MapboxSignboardOptions;)V", "mainJobController", "Lcom/mapbox/navigation/utils/internal/JobControl;", "getMainJobController", "()Lcom/mapbox/navigation/utils/internal/JobControl;", "mainJobController$delegate", "Lkotlin/Lazy;", "resourceLoader", "Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoader;", "getResourceLoader", "()Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoader;", "resourceLoader$delegate", "cancelAll", "", "generateSignboard", "instructions", "Lcom/mapbox/api/directions/v5/models/BannerInstructions;", "consumer", "Lcom/mapbox/navigation/ui/base/util/MapboxNavigationConsumer;", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigation/ui/maps/guidance/signboard/model/SignboardError;", "Lcom/mapbox/navigation/ui/maps/guidance/signboard/model/SignboardValue;", "makeSignboardRequest", "result", "Lcom/mapbox/navigation/ui/maps/guidance/signboard/SignboardResult$SignboardAvailable;", "onSignboardResponse", "loadResult", "Lcom/mapbox/common/ResourceLoadError;", "Lcom/mapbox/common/ResourceLoadResult;", "onSvgAvailable", "svg", "", "Companion", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxSignboardApi {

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
    private final MapboxSignboardOptions options;

    @NotNull
    private final SvgToBitmapParser parser;

    /* JADX INFO: renamed from: resourceLoader$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy resourceLoader;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/ui/maps/guidance/signboard/api/MapboxSignboardApi$Companion;", "", "()V", "KEY", "", "libnavui-maps_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.maps.guidance.signboard.api.MapboxSignboardApi$makeSignboardRequest$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.maps.guidance.signboard.api.MapboxSignboardApi$makeSignboardRequest$1", f = "MapboxSignboardApi.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigationConsumer<Expected<SignboardError, SignboardValue>> $consumer;
        final /* synthetic */ ResourceLoadRequest $loadRequest;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ResourceLoadRequest resourceLoadRequest, MapboxNavigationConsumer<Expected<SignboardError, SignboardValue>> mapboxNavigationConsumer, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$loadRequest = resourceLoadRequest;
            this.$consumer = mapboxNavigationConsumer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MapboxSignboardApi.this.new AnonymousClass1(this.$loadRequest, this.$consumer, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                ResourceLoader resourceLoader = MapboxSignboardApi.this.getResourceLoader();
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
            MapboxSignboardApi.this.onSignboardResponse((Expected) obj, this.$consumer);
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MapboxSignboardApi(@NotNull String accessToken, @NotNull SvgToBitmapParser parser) {
        this(accessToken, parser, (MapboxSignboardOptions) null, 4, (DefaultConstructorMarker) null);
        Intrinsics.j(accessToken, "accessToken");
        Intrinsics.j(parser, "parser");
    }

    private final JobControl getMainJobController() {
        return (JobControl) this.mainJobController.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ResourceLoader getResourceLoader() {
        return (ResourceLoader) this.resourceLoader.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    private final void makeSignboardRequest(SignboardResult.SignboardAvailable result, MapboxNavigationConsumer<Expected<SignboardError, SignboardValue>> consumer) {
        Uri.Builder builderBuildUpon = Uri.parse(result.getSignboardUrl()).buildUpon();
        builderBuildUpon.appendQueryParameter("access_token", this.accessToken);
        String string = builderBuildUpon.build().toString();
        Intrinsics.i(string, "parse(result.signboardUr…     }.build().toString()");
        l.d(getMainJobController().getScope(), null, null, new AnonymousClass1(((SignboardResult.SignboardRequest) SignboardProcessor.INSTANCE.process(new SignboardAction.PrepareSignboardRequest(string))).getRequest(), consumer, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSignboardResponse(Expected<ResourceLoadError, ResourceLoadResult> loadResult, MapboxNavigationConsumer<Expected<SignboardError, SignboardValue>> consumer) {
        SignboardAction.ProcessSignboardResponse processSignboardResponse = new SignboardAction.ProcessSignboardResponse(loadResult);
        SignboardResult signboardResultProcess = SignboardProcessor.INSTANCE.process(processSignboardResponse);
        if (signboardResultProcess instanceof SignboardResult.SignboardSvg.Success) {
            onSvgAvailable(((SignboardResult.SignboardSvg.Success) signboardResultProcess).getData(), consumer);
            return;
        }
        if (signboardResultProcess instanceof SignboardResult.SignboardSvg.Failure) {
            Expected<SignboardError, SignboardValue> expectedCreateError = ExpectedFactory.createError(new SignboardError(((SignboardResult.SignboardSvg.Failure) signboardResultProcess).getError(), null));
            Intrinsics.i(expectedCreateError, "createError(SignboardError(result.error, null))");
            consumer.accept(expectedCreateError);
        } else {
            if (signboardResultProcess instanceof SignboardResult.SignboardSvg.Empty) {
                Expected<SignboardError, SignboardValue> expectedCreateError2 = ExpectedFactory.createError(new SignboardError("No signboard available for current maneuver.", null));
                Intrinsics.i(expectedCreateError2, "createError(\n           …ll)\n                    )");
                consumer.accept(expectedCreateError2);
                return;
            }
            Expected<SignboardError, SignboardValue> expectedCreateError3 = ExpectedFactory.createError(new SignboardError("Inappropriate " + signboardResultProcess + " emitted for " + processSignboardResponse + '.', null));
            Intrinsics.i(expectedCreateError3, "createError(\n           …ll)\n                    )");
            consumer.accept(expectedCreateError3);
        }
    }

    private final void onSvgAvailable(byte[] svg, MapboxNavigationConsumer<Expected<SignboardError, SignboardValue>> consumer) {
        SignboardAction.ParseSvgToBitmap parseSvgToBitmap = new SignboardAction.ParseSvgToBitmap(svg, this.parser, this.options);
        SignboardResult signboardResultProcess = SignboardProcessor.INSTANCE.process(parseSvgToBitmap);
        if (signboardResultProcess instanceof SignboardResult.SignboardBitmap.Success) {
            Expected<SignboardError, SignboardValue> expectedCreateValue = ExpectedFactory.createValue(new SignboardValue(((SignboardResult.SignboardBitmap.Success) signboardResultProcess).getSignboard()));
            Intrinsics.i(expectedCreateValue, "createValue(SignboardValue(result.signboard))");
            consumer.accept(expectedCreateValue);
        } else {
            if (signboardResultProcess instanceof SignboardResult.SignboardBitmap.Failure) {
                Expected<SignboardError, SignboardValue> expectedCreateError = ExpectedFactory.createError(new SignboardError(((SignboardResult.SignboardBitmap.Failure) signboardResultProcess).getMessage(), null));
                Intrinsics.i(expectedCreateError, "createError(SignboardError(result.message, null))");
                consumer.accept(expectedCreateError);
                return;
            }
            Expected<SignboardError, SignboardValue> expectedCreateError2 = ExpectedFactory.createError(new SignboardError("Inappropriate " + signboardResultProcess + " emitted for " + parseSvgToBitmap + '.', null));
            Intrinsics.i(expectedCreateError2, "createError(\n           …ll)\n                    )");
            consumer.accept(expectedCreateError2);
        }
    }

    public final void cancelAll() {
        f2.f(getMainJobController().getJob(), null, 1, null);
    }

    public final void generateSignboard(@NotNull BannerInstructions instructions, @NotNull MapboxNavigationConsumer<Expected<SignboardError, SignboardValue>> consumer) {
        Intrinsics.j(instructions, "instructions");
        Intrinsics.j(consumer, "consumer");
        SignboardAction.CheckSignboardAvailability checkSignboardAvailability = new SignboardAction.CheckSignboardAvailability(instructions);
        SignboardResult signboardResultProcess = SignboardProcessor.INSTANCE.process(checkSignboardAvailability);
        if (signboardResultProcess instanceof SignboardResult.SignboardAvailable) {
            makeSignboardRequest((SignboardResult.SignboardAvailable) signboardResultProcess, consumer);
            return;
        }
        if (signboardResultProcess instanceof SignboardResult.SignboardUnavailable) {
            Expected<SignboardError, SignboardValue> expectedCreateError = ExpectedFactory.createError(new SignboardError("No signboard available for current maneuver.", null));
            Intrinsics.i(expectedCreateError, "createError(\n           …ll)\n                    )");
            consumer.accept(expectedCreateError);
            return;
        }
        Expected<SignboardError, SignboardValue> expectedCreateError2 = ExpectedFactory.createError(new SignboardError("Inappropriate " + signboardResultProcess + " emitted for " + checkSignboardAvailability + '.', null));
        Intrinsics.i(expectedCreateError2, "createError(\n           …ll)\n                    )");
        consumer.accept(expectedCreateError2);
    }

    @JvmOverloads
    public MapboxSignboardApi(@NotNull String accessToken, @NotNull SvgToBitmapParser parser, @NotNull MapboxSignboardOptions options) {
        Intrinsics.j(accessToken, "accessToken");
        Intrinsics.j(parser, "parser");
        Intrinsics.j(options, "options");
        this.accessToken = accessToken;
        this.parser = parser;
        this.options = options;
        this.mainJobController = LazyKt__LazyJVMKt.b(new Function0<JobControl>() { // from class: com.mapbox.navigation.ui.maps.guidance.signboard.api.MapboxSignboardApi$mainJobController$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final JobControl invoke() {
                return InternalJobControlFactory.INSTANCE.createMainScopeJobControl();
            }
        });
        this.resourceLoader = LazyKt__LazyJVMKt.b(new Function0<ResourceLoader>() { // from class: com.mapbox.navigation.ui.maps.guidance.signboard.api.MapboxSignboardApi$resourceLoader$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ResourceLoader invoke() {
                return ResourceLoaderFactory.INSTANCE.getInstance();
            }
        });
    }

    public /* synthetic */ MapboxSignboardApi(String str, SvgToBitmapParser svgToBitmapParser, MapboxSignboardOptions mapboxSignboardOptions, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, svgToBitmapParser, (i7 & 4) != 0 ? new MapboxSignboardOptions.Builder().build() : mapboxSignboardOptions);
    }

    public /* synthetic */ MapboxSignboardApi(String str, Context context, MapboxSignboardOptions mapboxSignboardOptions, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, context, (i7 & 4) != 0 ? new MapboxSignboardOptions.Builder().build() : mapboxSignboardOptions);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MapboxSignboardApi(@NotNull String accessToken, @NotNull Context applicationContext, @NotNull MapboxSignboardOptions options) {
        Intrinsics.j(accessToken, "accessToken");
        Intrinsics.j(applicationContext, "applicationContext");
        Intrinsics.j(options, "options");
        AssetManager assets = applicationContext.getAssets();
        Intrinsics.i(assets, "applicationContext.assets");
        this(accessToken, new MapboxSvgToBitmapParser(new MapboxExternalFileResolver(assets)), options);
    }
}
