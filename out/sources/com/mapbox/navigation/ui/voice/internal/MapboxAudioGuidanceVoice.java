package com.mapbox.navigation.ui.voice.internal;

import com.mapbox.api.directions.v5.models.VoiceInstructions;
import com.mapbox.bindgen.Expected;
import com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer;
import com.mapbox.navigation.ui.voice.api.MapboxSpeechApi;
import com.mapbox.navigation.ui.voice.api.MapboxVoiceInstructionsPlayer;
import com.mapbox.navigation.ui.voice.model.SpeechAnnouncement;
import com.mapbox.navigation.ui.voice.model.SpeechError;
import com.mapbox.navigation.ui.voice.model.SpeechValue;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.j;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.n2;
import kotlinx.coroutines.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001d\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\rJT\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f25\u0010\u000f\u001a1\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00120\u0011\u0012\u0004\u0012\u00020\u00150\u0010¢\u0006\u0002\b\u0016H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0017J\u001d\u0010\u0018\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\rJT\u0010\u0019\u001a\u00020\n*\u00020\u00032\u0006\u0010\u001a\u001a\u00020\f25\u0010\u000f\u001a1\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00120\u0011\u0012\u0004\u0012\u00020\u00150\u0010¢\u0006\u0002\b\u0016H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\n*\u00020\u00052\u0006\u0010\u001d\u001a\u00020\nH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001eR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001f"}, d2 = {"Lcom/mapbox/navigation/ui/voice/internal/MapboxAudioGuidanceVoice;", "", "mapboxSpeechApi", "Lcom/mapbox/navigation/ui/voice/api/MapboxSpeechApi;", "mapboxVoiceInstructionsPlayer", "Lcom/mapbox/navigation/ui/voice/api/MapboxVoiceInstructionsPlayer;", "(Lcom/mapbox/navigation/ui/voice/api/MapboxSpeechApi;Lcom/mapbox/navigation/ui/voice/api/MapboxVoiceInstructionsPlayer;)V", "getMapboxSpeechApi$libnavui_voice_release", "()Lcom/mapbox/navigation/ui/voice/api/MapboxSpeechApi;", "speak", "Lcom/mapbox/navigation/ui/voice/model/SpeechAnnouncement;", "voiceInstructions", "Lcom/mapbox/api/directions/v5/models/VoiceInstructions;", "(Lcom/mapbox/api/directions/v5/models/VoiceInstructions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "speakInternal", "generateBlock", "Lkotlin/Function3;", "Lcom/mapbox/navigation/ui/base/util/MapboxNavigationConsumer;", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigation/ui/voice/model/SpeechError;", "Lcom/mapbox/navigation/ui/voice/model/SpeechValue;", "", "Lkotlin/ExtensionFunctionType;", "(Lcom/mapbox/api/directions/v5/models/VoiceInstructions;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "speakPredownloaded", "generateAsync", "instructions", "(Lcom/mapbox/navigation/ui/voice/api/MapboxSpeechApi;Lcom/mapbox/api/directions/v5/models/VoiceInstructions;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "play", "announcement", "(Lcom/mapbox/navigation/ui/voice/api/MapboxVoiceInstructionsPlayer;Lcom/mapbox/navigation/ui/voice/model/SpeechAnnouncement;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxAudioGuidanceVoice {

    @NotNull
    private final MapboxSpeechApi mapboxSpeechApi;

    @NotNull
    private final MapboxVoiceInstructionsPlayer mapboxVoiceInstructionsPlayer;

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.voice.internal.MapboxAudioGuidanceVoice$speak$2, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function3<MapboxSpeechApi, VoiceInstructions, MapboxNavigationConsumer<Expected<SpeechError, SpeechValue>>, Unit> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(3, MapboxSpeechApi.class, "generate", "generate(Lcom/mapbox/api/directions/v5/models/VoiceInstructions;Lcom/mapbox/navigation/ui/base/util/MapboxNavigationConsumer;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((MapboxSpeechApi) obj, (VoiceInstructions) obj2, (MapboxNavigationConsumer<Expected<SpeechError, SpeechValue>>) obj3);
            return Unit.f48771a;
        }

        public final void invoke(@NotNull MapboxSpeechApi p6, @NotNull VoiceInstructions p7, @NotNull MapboxNavigationConsumer<Expected<SpeechError, SpeechValue>> p8) {
            Intrinsics.j(p6, "p0");
            Intrinsics.j(p7, "p1");
            Intrinsics.j(p8, "p2");
            p6.generate(p7, p8);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.voice.internal.MapboxAudioGuidanceVoice$speakInternal$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.ui.voice.internal.MapboxAudioGuidanceVoice", f = "MapboxAudioGuidanceVoice.kt", i = {0, 1, 1}, l = {54, 56, 59, 59}, m = "speakInternal", n = {"this", "this", "announcement"}, s = {"L$0", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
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
            return MapboxAudioGuidanceVoice.this.speakInternal(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.voice.internal.MapboxAudioGuidanceVoice$speakInternal$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.voice.internal.MapboxAudioGuidanceVoice$speakInternal$2", f = "MapboxAudioGuidanceVoice.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C08352 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ SpeechAnnouncement $announcement;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08352(SpeechAnnouncement speechAnnouncement, Continuation<? super C08352> continuation) {
            super(2, continuation);
            this.$announcement = speechAnnouncement;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MapboxAudioGuidanceVoice.this.new C08352(this.$announcement, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            MapboxAudioGuidanceVoice.this.getMapboxSpeechApi().clean(this.$announcement);
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C08352) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.voice.internal.MapboxAudioGuidanceVoice$speakPredownloaded$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    /* synthetic */ class C08362 extends FunctionReferenceImpl implements Function3<MapboxSpeechApi, VoiceInstructions, MapboxNavigationConsumer<Expected<SpeechError, SpeechValue>>, Unit> {
        public static final C08362 INSTANCE = new C08362();

        C08362() {
            super(3, MapboxSpeechApi.class, "generatePredownloaded", "generatePredownloaded(Lcom/mapbox/api/directions/v5/models/VoiceInstructions;Lcom/mapbox/navigation/ui/base/util/MapboxNavigationConsumer;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((MapboxSpeechApi) obj, (VoiceInstructions) obj2, (MapboxNavigationConsumer<Expected<SpeechError, SpeechValue>>) obj3);
            return Unit.f48771a;
        }

        public final void invoke(@NotNull MapboxSpeechApi p6, @NotNull VoiceInstructions p7, @NotNull MapboxNavigationConsumer<Expected<SpeechError, SpeechValue>> p8) {
            Intrinsics.j(p6, "p0");
            Intrinsics.j(p7, "p1");
            Intrinsics.j(p8, "p2");
            p6.generatePredownloaded(p7, p8);
        }
    }

    public MapboxAudioGuidanceVoice(@NotNull MapboxSpeechApi mapboxSpeechApi, @NotNull MapboxVoiceInstructionsPlayer mapboxVoiceInstructionsPlayer) {
        Intrinsics.j(mapboxSpeechApi, "mapboxSpeechApi");
        Intrinsics.j(mapboxVoiceInstructionsPlayer, "mapboxVoiceInstructionsPlayer");
        this.mapboxSpeechApi = mapboxSpeechApi;
        this.mapboxVoiceInstructionsPlayer = mapboxVoiceInstructionsPlayer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object generateAsync(final MapboxSpeechApi mapboxSpeechApi, VoiceInstructions voiceInstructions, Function3<? super MapboxSpeechApi, ? super VoiceInstructions, ? super MapboxNavigationConsumer<Expected<SpeechError, SpeechValue>>, Unit> function3, Continuation<? super SpeechAnnouncement> continuation) {
        final q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        function3.invoke(mapboxSpeechApi, voiceInstructions, new MapboxNavigationConsumer() { // from class: com.mapbox.navigation.ui.voice.internal.MapboxAudioGuidanceVoice$generateAsync$2$1
            @Override // com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer
            public final void accept(@NotNull Expected<SpeechError, SpeechValue> value) {
                Intrinsics.j(value, "value");
                SpeechValue value2 = value.getValue();
                SpeechAnnouncement announcement = value2 == null ? null : value2.getAnnouncement();
                if (announcement == null) {
                    SpeechError error = value.getError();
                    Intrinsics.g(error);
                    announcement = error.getFallback();
                }
                qVar.resumeWith(Result.b(announcement));
            }
        });
        qVar.w(new Function1<Throwable, Unit>() { // from class: com.mapbox.navigation.ui.voice.internal.MapboxAudioGuidanceVoice$generateAsync$2$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f48771a;
            }

            public final void invoke(@Nullable Throwable th) {
                mapboxSpeechApi.cancel();
            }
        });
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object play(final MapboxVoiceInstructionsPlayer mapboxVoiceInstructionsPlayer, final SpeechAnnouncement speechAnnouncement, Continuation<? super SpeechAnnouncement> continuation) {
        final q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(continuation), 1);
        qVar.z();
        mapboxVoiceInstructionsPlayer.play(speechAnnouncement, new MapboxNavigationConsumer() { // from class: com.mapbox.navigation.ui.voice.internal.MapboxAudioGuidanceVoice$play$2$1
            @Override // com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer
            public final void accept(@NotNull SpeechAnnouncement it) {
                Intrinsics.j(it, "it");
                qVar.resumeWith(Result.b(speechAnnouncement));
            }
        });
        qVar.w(new Function1<Throwable, Unit>() { // from class: com.mapbox.navigation.ui.voice.internal.MapboxAudioGuidanceVoice$play$2$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f48771a;
            }

            public final void invoke(@Nullable Throwable th) {
                mapboxVoiceInstructionsPlayer.clear();
            }
        });
        Object objU = qVar.u();
        if (objU == kotlin.coroutines.intrinsics.a.c()) {
            DebugProbesKt.c(continuation);
        }
        return objU;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x009f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.mapbox.api.directions.v5.models.VoiceInstructions] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v7, types: [com.mapbox.navigation.ui.voice.model.SpeechAnnouncement, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r11v0, types: [kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3<? super com.mapbox.navigation.ui.voice.api.MapboxSpeechApi, ? super com.mapbox.api.directions.v5.models.VoiceInstructions, ? super com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer<com.mapbox.bindgen.Expected<com.mapbox.navigation.ui.voice.model.SpeechError, com.mapbox.navigation.ui.voice.model.SpeechValue>>, kotlin.Unit>] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [com.mapbox.navigation.ui.voice.model.SpeechAnnouncement] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.mapbox.navigation.ui.voice.internal.MapboxAudioGuidanceVoice] */
    public final Object speakInternal(VoiceInstructions voiceInstructions, Function3<? super MapboxSpeechApi, ? super VoiceInstructions, ? super MapboxNavigationConsumer<Expected<SpeechError, SpeechValue>>, Unit> function3, Continuation<? super SpeechAnnouncement> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        MapboxAudioGuidanceVoice mapboxAudioGuidanceVoice;
        MapboxAudioGuidanceVoice mapboxAudioGuidanceVoice2;
        ?? r10;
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
        Object objGenerateAsync = anonymousClass1.result;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = anonymousClass1.label;
        try {
            if (i8 != 0) {
                if (i8 == 1) {
                    MapboxAudioGuidanceVoice mapboxAudioGuidanceVoice3 = (MapboxAudioGuidanceVoice) anonymousClass1.L$0;
                    ResultKt.b(objGenerateAsync);
                    mapboxAudioGuidanceVoice = mapboxAudioGuidanceVoice3;
                } else if (i8 == 2) {
                    SpeechAnnouncement speechAnnouncement = (SpeechAnnouncement) anonymousClass1.L$1;
                    MapboxAudioGuidanceVoice mapboxAudioGuidanceVoice4 = (MapboxAudioGuidanceVoice) anonymousClass1.L$0;
                    ResultKt.b(objGenerateAsync);
                    voiceInstructions = speechAnnouncement;
                    mapboxAudioGuidanceVoice2 = mapboxAudioGuidanceVoice4;
                    n2 n2Var = n2.f53143b;
                    C08352 c08352 = mapboxAudioGuidanceVoice2.new C08352(voiceInstructions, null);
                    anonymousClass1.L$0 = voiceInstructions;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 3;
                    function3 = j.g(n2Var, c08352, anonymousClass1);
                    r10 = voiceInstructions;
                    if (function3 == objC) {
                        return objC;
                    }
                } else {
                    if (i8 != 3) {
                        if (i8 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Throwable th = (Throwable) anonymousClass1.L$0;
                        ResultKt.b(objGenerateAsync);
                        throw th;
                    }
                    SpeechAnnouncement speechAnnouncement2 = (SpeechAnnouncement) anonymousClass1.L$0;
                    ResultKt.b(objGenerateAsync);
                    r10 = speechAnnouncement2;
                }
                return r10;
            }
            ResultKt.b(objGenerateAsync);
            if (voiceInstructions == 0) {
                getMapboxSpeechApi().cancel();
                this.mapboxVoiceInstructionsPlayer.clear();
                return null;
            }
            MapboxSpeechApi mapboxSpeechApi = getMapboxSpeechApi();
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            objGenerateAsync = generateAsync(mapboxSpeechApi, voiceInstructions, function3, anonymousClass1);
            if (objGenerateAsync == objC) {
                return objC;
            }
            mapboxAudioGuidanceVoice = this;
            SpeechAnnouncement speechAnnouncement3 = (SpeechAnnouncement) objGenerateAsync;
            MapboxVoiceInstructionsPlayer mapboxVoiceInstructionsPlayer = mapboxAudioGuidanceVoice.mapboxVoiceInstructionsPlayer;
            anonymousClass1.L$0 = mapboxAudioGuidanceVoice;
            anonymousClass1.L$1 = speechAnnouncement3;
            anonymousClass1.label = 2;
            Object objPlay = mapboxAudioGuidanceVoice.play(mapboxVoiceInstructionsPlayer, speechAnnouncement3, anonymousClass1);
            voiceInstructions = speechAnnouncement3;
            mapboxAudioGuidanceVoice2 = mapboxAudioGuidanceVoice;
            if (objPlay == objC) {
                return objC;
            }
            n2 n2Var2 = n2.f53143b;
            C08352 c08353 = mapboxAudioGuidanceVoice2.new C08352(voiceInstructions, null);
            anonymousClass1.L$0 = voiceInstructions;
            anonymousClass1.L$1 = null;
            anonymousClass1.label = 3;
            function3 = j.g(n2Var2, c08353, anonymousClass1);
            r10 = voiceInstructions;
            if (function3 == objC) {
                return objC;
            }
            return r10;
        } catch (Throwable th2) {
            ?? r8 = function3;
            ?? r11 = voiceInstructions;
            n2 n2Var3 = n2.f53143b;
            C08352 c08354 = new C08352(r11, null);
            anonymousClass1.L$0 = th2;
            anonymousClass1.L$1 = null;
            anonymousClass1.label = 4;
            if (j.g(n2Var3, c08354, anonymousClass1) == objC) {
                return objC;
            }
            throw th2;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: getMapboxSpeechApi$libnavui_voice_release, reason: from getter */
    public final MapboxSpeechApi getMapboxSpeechApi() {
        return this.mapboxSpeechApi;
    }

    @Nullable
    public final Object speak(@Nullable VoiceInstructions voiceInstructions, @NotNull Continuation<? super SpeechAnnouncement> continuation) {
        return speakInternal(voiceInstructions, AnonymousClass2.INSTANCE, continuation);
    }

    @Nullable
    public final Object speakPredownloaded(@Nullable VoiceInstructions voiceInstructions, @NotNull Continuation<? super SpeechAnnouncement> continuation) {
        return speakInternal(voiceInstructions, C08362.INSTANCE, continuation);
    }
}
