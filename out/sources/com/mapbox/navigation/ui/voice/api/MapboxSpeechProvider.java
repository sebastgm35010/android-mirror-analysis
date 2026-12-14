package com.mapbox.navigation.ui.voice.api;

import android.net.Uri;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.mapbox.api.directions.v5.models.VoiceInstructions;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.common.ResourceData;
import com.mapbox.common.ResourceLoadError;
import com.mapbox.common.ResourceLoadFlags;
import com.mapbox.common.ResourceLoadResult;
import com.mapbox.common.ResourceLoadStatus;
import com.mapbox.navigation.base.internal.accounts.UrlSkuTokenProvider;
import com.mapbox.navigation.route.internal.util.HttpUrlExKt;
import com.mapbox.navigation.ui.utils.internal.resource.ResourceLoadRequest;
import com.mapbox.navigation.ui.utils.internal.resource.ResourceLoader;
import com.mapbox.navigation.ui.utils.internal.resource.ResourceLoaderExtensionsKt;
import com.mapbox.navigation.ui.voice.model.TypeAndAnnouncement;
import com.mapbox.navigation.ui.voice.options.MapboxSpeechApiOptions;
import com.umeng.analytics.pro.bc;
import java.net.MalformedURLException;
import java.net.URL;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import net.easyconn.carman.common.httpapi.HttpConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000  2\u00020\u0001:\u0001 B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u001c\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0018\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0003H\u0002J%\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0019\u001a\u00020\u001aH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001bJ(\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006!"}, d2 = {"Lcom/mapbox/navigation/ui/voice/api/MapboxSpeechProvider;", "", "accessToken", "", bc.N, "urlSkuTokenProvider", "Lcom/mapbox/navigation/base/internal/accounts/UrlSkuTokenProvider;", "options", "Lcom/mapbox/navigation/ui/voice/options/MapboxSpeechApiOptions;", "resourceLoader", "Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoader;", "(Ljava/lang/String;Ljava/lang/String;Lcom/mapbox/navigation/base/internal/accounts/UrlSkuTokenProvider;Lcom/mapbox/navigation/ui/voice/options/MapboxSpeechApiOptions;Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoader;)V", "createError", "Lcom/mapbox/bindgen/Expected;", "", "", CrashHianalyticsData.MESSAGE, "createRequest", "Lcom/mapbox/navigation/ui/utils/internal/resource/ResourceLoadRequest;", "typeAndAnnouncement", "Lcom/mapbox/navigation/ui/voice/model/TypeAndAnnouncement;", "instructionUrl", "instruction", "textType", "load", "voiceInstruction", "Lcom/mapbox/api/directions/v5/models/VoiceInstructions;", "(Lcom/mapbox/api/directions/v5/models/VoiceInstructions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processResponse", "response", "Lcom/mapbox/common/ResourceLoadError;", "Lcom/mapbox/common/ResourceLoadResult;", "Companion", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxSpeechProvider {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    @NotNull
    private static final String VOICE_REQUEST_PATH = "voice/v1/speak";

    @NotNull
    private final String accessToken;

    @NotNull
    private final String language;

    @NotNull
    private final MapboxSpeechApiOptions options;

    @NotNull
    private final ResourceLoader resourceLoader;

    @NotNull
    private final UrlSkuTokenProvider urlSkuTokenProvider;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/mapbox/navigation/ui/voice/api/MapboxSpeechProvider$Companion;", "", "()V", "VOICE_REQUEST_PATH", "", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResourceLoadStatus.values().length];
            iArr[ResourceLoadStatus.AVAILABLE.ordinal()] = 1;
            iArr[ResourceLoadStatus.UNAUTHORIZED.ordinal()] = 2;
            iArr[ResourceLoadStatus.NOT_FOUND.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.voice.api.MapboxSpeechProvider$load$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.ui.voice.api.MapboxSpeechProvider", f = "MapboxSpeechProvider.kt", i = {0}, l = {38}, m = "load", n = {"$this$load_u24lambda_u2d1"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MapboxSpeechProvider.this.load(null, this);
        }
    }

    public MapboxSpeechProvider(@NotNull String accessToken, @NotNull String language, @NotNull UrlSkuTokenProvider urlSkuTokenProvider, @NotNull MapboxSpeechApiOptions options, @NotNull ResourceLoader resourceLoader) {
        Intrinsics.j(accessToken, "accessToken");
        Intrinsics.j(language, "language");
        Intrinsics.j(urlSkuTokenProvider, "urlSkuTokenProvider");
        Intrinsics.j(options, "options");
        Intrinsics.j(resourceLoader, "resourceLoader");
        this.accessToken = accessToken;
        this.language = language;
        this.urlSkuTokenProvider = urlSkuTokenProvider;
        this.options = options;
        this.resourceLoader = resourceLoader;
    }

    private final Expected<Throwable, byte[]> createError(String message) {
        Expected<Throwable, byte[]> expectedCreateError = ExpectedFactory.createError(new Error(message));
        Intrinsics.i(expectedCreateError, "createError(Error(message))");
        return expectedCreateError;
    }

    private final ResourceLoadRequest createRequest(TypeAndAnnouncement typeAndAnnouncement) {
        ResourceLoadRequest resourceLoadRequest = new ResourceLoadRequest(instructionUrl(typeAndAnnouncement.getAnnouncement(), typeAndAnnouncement.getType()));
        resourceLoadRequest.setFlags(ResourceLoadFlags.ACCEPT_EXPIRED);
        return resourceLoadRequest;
    }

    private final String instructionUrl(String instruction, String textType) throws MalformedURLException {
        String str = (String) CollectionsKt___CollectionsKt.t0(StringsKt__StringsKt.D0(this.options.getBaseUri(), new String[]{"//"}, false, 0, 6, null));
        if (str == null) {
            throw new MalformedURLException("Invalid base url");
        }
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("https").authority(str).appendEncodedPath(Intrinsics.s("voice/v1/speak/", UrlUtils.INSTANCE.encodePathSegment(instruction))).appendQueryParameter("textType", textType).appendQueryParameter(bc.N, this.language).appendQueryParameter(HttpUrlExKt.ACCESS_TOKEN_QUERY_PARAM, this.accessToken);
        String gender = this.options.getGender();
        if (gender != null) {
            builderAppendQueryParameter.appendQueryParameter(HttpConstants.GENDER, gender);
        }
        String string = this.urlSkuTokenProvider.obtainUrlWithSkuToken(new URL(builderAppendQueryParameter.build().toString())).toString();
        Intrinsics.i(string, "urlSkuTokenProvider.obta…n(resourceUrl).toString()");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: load$lambda-1$lambda-0, reason: not valid java name */
    public static final TypeAndAnnouncement m2283load$lambda1$lambda0(Throwable it) throws Throwable {
        Intrinsics.j(it, "it");
        throw it;
    }

    private final Expected<Throwable, byte[]> processResponse(Expected<ResourceLoadError, ResourceLoadResult> response) {
        Object objFold = response.fold(new Expected.Transformer() { // from class: com.mapbox.navigation.ui.voice.api.c
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return MapboxSpeechProvider.m2284processResponse$lambda4(this.f45504a, (ResourceLoadError) obj);
            }
        }, new Expected.Transformer() { // from class: com.mapbox.navigation.ui.voice.api.d
            @Override // com.mapbox.bindgen.Expected.Transformer
            public final Object invoke(Object obj) {
                return MapboxSpeechProvider.m2285processResponse$lambda5(this.f45505a, (ResourceLoadResult) obj);
            }
        });
        Intrinsics.i(objFold, "response.fold({\n        …\n            }\n        })");
        return (Expected) objFold;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: processResponse$lambda-4, reason: not valid java name */
    public static final Expected m2284processResponse$lambda4(MapboxSpeechProvider this$0, ResourceLoadError it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        return this$0.createError(it.getType() + ": " + it.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: processResponse$lambda-5, reason: not valid java name */
    public static final Expected m2285processResponse$lambda5(MapboxSpeechProvider this$0, ResourceLoadResult it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        int i7 = WhenMappings.$EnumSwitchMapping$0[it.getStatus().ordinal()];
        if (i7 != 1) {
            if (i7 == 2) {
                return this$0.createError("Your token cannot access this resource.");
            }
            if (i7 == 3) {
                return this$0.createError("Resource is missing.");
            }
            return this$0.createError("Unknown error (status: " + it.getStatus() + ").");
        }
        ResourceData data = it.getData();
        byte[] data2 = data == null ? null : data.getData();
        if (data2 == null) {
            data2 = new byte[0];
        }
        if (!(!(data2.length == 0))) {
            return this$0.createError("No data available.");
        }
        Expected expectedCreateValue = ExpectedFactory.createValue(data2);
        Intrinsics.i(expectedCreateValue, "{\n                      …ob)\n                    }");
        return expectedCreateValue;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object load(@NotNull VoiceInstructions voiceInstructions, @NotNull Continuation<? super Expected<Throwable, byte[]>> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        MapboxSpeechProvider mapboxSpeechProvider;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i7 = anonymousClass1.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i7 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objLoad = anonymousClass1.result;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = anonymousClass1.label;
        try {
            if (i8 == 0) {
                ResultKt.b(objLoad);
                Result.Companion companion = Result.INSTANCE;
                TypeAndAnnouncement valueOrElse = VoiceInstructionsParser.INSTANCE.parse(voiceInstructions).getValueOrElse(new Expected.Transformer() { // from class: com.mapbox.navigation.ui.voice.api.e
                    @Override // com.mapbox.bindgen.Expected.Transformer
                    public final Object invoke(Object obj) {
                        return MapboxSpeechProvider.m2283load$lambda1$lambda0((Throwable) obj);
                    }
                });
                Intrinsics.i(valueOrElse, "VoiceInstructionsParser.…tValueOrElse { throw it }");
                ResourceLoadRequest resourceLoadRequestCreateRequest = createRequest(valueOrElse);
                ResourceLoader resourceLoader = this.resourceLoader;
                anonymousClass1.L$0 = this;
                anonymousClass1.label = 1;
                objLoad = ResourceLoaderExtensionsKt.load(resourceLoader, resourceLoadRequestCreateRequest, anonymousClass1);
                if (objLoad == objC) {
                    return objC;
                }
                mapboxSpeechProvider = this;
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mapboxSpeechProvider = (MapboxSpeechProvider) anonymousClass1.L$0;
                ResultKt.b(objLoad);
            }
            return mapboxSpeechProvider.processResponse((Expected) objLoad);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Object objB = Result.b(ResultKt.a(th));
            Throwable thD = Result.d(objB);
            if (thD != null) {
                objB = ExpectedFactory.createError(thD);
            }
            Intrinsics.i(objB, "runCatching {\n          …createError(it)\n        }");
            return objB;
        }
    }
}
