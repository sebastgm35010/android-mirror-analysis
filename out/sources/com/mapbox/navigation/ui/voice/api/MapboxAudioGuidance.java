package com.mapbox.navigation.ui.voice.api;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.mapbox.navigation.core.MapboxNavigation;
import com.mapbox.navigation.core.lifecycle.MapboxNavigationApp;
import com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver;
import com.mapbox.navigation.ui.utils.internal.configuration.NavigationConfigOwner;
import com.mapbox.navigation.ui.utils.internal.datastore.NavigationDataStoreKey;
import com.mapbox.navigation.ui.utils.internal.datastore.NavigationDataStoreKeyKt;
import com.mapbox.navigation.ui.utils.internal.datastore.NavigationDataStoreOwner;
import com.mapbox.navigation.ui.voice.internal.MapboxAudioGuidanceVoice;
import com.mapbox.navigation.ui.voice.internal.MapboxVoiceInstructions;
import com.mapbox.navigation.ui.voice.internal.impl.MapboxAudioGuidanceServices;
import com.mapbox.navigation.ui.voice.options.MapboxSpeechApiOptions;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.flow.i0;
import kotlinx.coroutines.flow.k0;
import kotlinx.coroutines.flow.v;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.x2;
import kotlinx.coroutines.z1;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.apache.ftpserver.ftplet.FtpReply;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 A2\u00020\u0001:\u0001AB!\b\u0001\u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010>\u001a\u00020=\u0012\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b?\u0010@J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004*\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\u0007J\u0013\u0010\u000b\u001a\u00020\nH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u001bJ\r\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u001bJ\u0015\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010)\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u001e\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b,\u0010-\u0012\u0004\b.\u0010\u001bR\u001c\u00100\u001a\b\u0012\u0004\u0012\u00020\r0/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00101R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\u001e0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00101R\u0018\u0010;\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006B"}, d2 = {"Lcom/mapbox/navigation/ui/voice/api/MapboxAudioGuidance;", "Lcom/mapbox/navigation/core/lifecycle/MapboxNavigationObserver;", "Lcom/mapbox/navigation/core/MapboxNavigation;", "mapboxNavigation", "Lkotlinx/coroutines/flow/e;", "Lcom/mapbox/navigation/ui/voice/api/MapboxAudioGuidanceState;", "audioGuidanceFlow", "(Lcom/mapbox/navigation/core/MapboxNavigation;)Lkotlinx/coroutines/flow/e;", "Lcom/mapbox/navigation/ui/voice/internal/MapboxAudioGuidanceVoice;", "audioGuidanceVoice", "", "restoreMutedState", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "muted", "setMutedState", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mapbox/navigation/ui/voice/api/MapboxVoiceInstructionsPlayer;", "getCurrentVoiceInstructionsPlayer", "()Lcom/mapbox/navigation/ui/voice/api/MapboxVoiceInstructionsPlayer;", "onAttached", "(Lcom/mapbox/navigation/core/MapboxNavigation;)V", "onDetached", "Lkotlinx/coroutines/flow/i0;", "stateFlow", "()Lkotlinx/coroutines/flow/i0;", "mute", "()V", "unmute", "toggle", "Lcom/mapbox/navigation/ui/voice/options/MapboxSpeechApiOptions;", "options", "updateSpeechApiOptions", "(Lcom/mapbox/navigation/ui/voice/options/MapboxSpeechApiOptions;)V", "Lcom/mapbox/navigation/ui/voice/internal/impl/MapboxAudioGuidanceServices;", "audioGuidanceServices", "Lcom/mapbox/navigation/ui/voice/internal/impl/MapboxAudioGuidanceServices;", "Lcom/mapbox/navigation/ui/utils/internal/datastore/NavigationDataStoreOwner;", "dataStoreOwner", "Lcom/mapbox/navigation/ui/utils/internal/datastore/NavigationDataStoreOwner;", "Lcom/mapbox/navigation/ui/utils/internal/configuration/NavigationConfigOwner;", "configOwner", "Lcom/mapbox/navigation/ui/utils/internal/configuration/NavigationConfigOwner;", "Lcom/mapbox/navigation/ui/voice/api/VoiceInstructionsPrefetcher;", "trigger", "Lcom/mapbox/navigation/ui/voice/api/VoiceInstructionsPrefetcher;", "getTrigger$annotations", "Lkotlinx/coroutines/flow/v;", "mutedStateFlow", "Lkotlinx/coroutines/flow/v;", "internalStateFlow", "Lkotlinx/coroutines/n0;", "scope", "Lkotlinx/coroutines/n0;", "Lcom/mapbox/navigation/ui/voice/internal/MapboxVoiceInstructions;", "mapboxVoiceInstructions", "Lcom/mapbox/navigation/ui/voice/internal/MapboxVoiceInstructions;", "optionsFlow", "Lkotlinx/coroutines/z1;", "job", "Lkotlinx/coroutines/z1;", "Lkotlinx/coroutines/j0;", "dispatcher", "<init>", "(Lcom/mapbox/navigation/ui/voice/internal/impl/MapboxAudioGuidanceServices;Lkotlinx/coroutines/j0;Lcom/mapbox/navigation/ui/voice/options/MapboxSpeechApiOptions;)V", "Companion", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1})
public final class MapboxAudioGuidance implements MapboxNavigationObserver {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final NavigationDataStoreKey<Boolean> STORE_AUDIO_GUIDANCE_MUTED = NavigationDataStoreKeyKt.booleanDataStoreKey("audio_guidance_muted", false);

    @NotNull
    private final MapboxAudioGuidanceServices audioGuidanceServices;

    @Nullable
    private NavigationConfigOwner configOwner;

    @Nullable
    private NavigationDataStoreOwner dataStoreOwner;

    @NotNull
    private final v internalStateFlow;

    @Nullable
    private z1 job;

    @NotNull
    private final MapboxVoiceInstructions mapboxVoiceInstructions;

    @NotNull
    private v mutedStateFlow;

    @NotNull
    private final v optionsFlow;

    @NotNull
    private final n0 scope;

    @Nullable
    private VoiceInstructionsPrefetcher trigger;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007J\b\u0010\n\u001a\u00020\u0007H\u0007R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/mapbox/navigation/ui/voice/api/MapboxAudioGuidance$Companion;", "", "()V", "STORE_AUDIO_GUIDANCE_MUTED", "Lcom/mapbox/navigation/ui/utils/internal/datastore/NavigationDataStoreKey;", "", "create", "Lcom/mapbox/navigation/ui/voice/api/MapboxAudioGuidance;", "options", "Lcom/mapbox/navigation/ui/voice/options/MapboxSpeechApiOptions;", "getRegisteredInstance", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ MapboxAudioGuidance create$default(Companion companion, MapboxSpeechApiOptions mapboxSpeechApiOptions, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                mapboxSpeechApiOptions = new MapboxSpeechApiOptions.Builder().build();
            }
            return companion.create(mapboxSpeechApiOptions);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final MapboxAudioGuidance create() {
            return create$default(this, null, 1, null);
        }

        @JvmStatic
        @NotNull
        public final MapboxAudioGuidance getRegisteredInstance() {
            MapboxAudioGuidance mapboxAudioGuidance = (MapboxAudioGuidance) CollectionsKt___CollectionsKt.i0(MapboxNavigationApp.getObservers(Reflection.b(MapboxAudioGuidance.class)));
            if (mapboxAudioGuidance != null) {
                return mapboxAudioGuidance;
            }
            MapboxAudioGuidance mapboxAudioGuidanceCreate$default = create$default(this, null, 1, null);
            MapboxNavigationApp.registerObserver(mapboxAudioGuidanceCreate$default);
            return mapboxAudioGuidanceCreate$default;
        }

        private Companion() {
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final MapboxAudioGuidance create(@NotNull MapboxSpeechApiOptions options) {
            Intrinsics.j(options, "options");
            return new MapboxAudioGuidance(new MapboxAudioGuidanceServices(), d1.c().p(), options);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance$audioGuidanceVoice$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lcom/mapbox/navigation/ui/voice/options/MapboxSpeechApiOptions;", "voiceLanguage", "deviceLanguage", "options"}, k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance$audioGuidanceVoice$1", f = "MapboxAudioGuidance.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function4<String, String, MapboxSpeechApiOptions, Continuation<? super Pair<? extends String, ? extends MapboxSpeechApiOptions>>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(4, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            String str = (String) this.L$0;
            String str2 = (String) this.L$1;
            MapboxSpeechApiOptions mapboxSpeechApiOptions = (MapboxSpeechApiOptions) this.L$2;
            if (str == null) {
                str = str2;
            }
            return TuplesKt.a(str, mapboxSpeechApiOptions);
        }

        @Override // kotlin.jvm.functions.Function4
        @Nullable
        public final Object invoke(@Nullable String str, @NotNull String str2, @NotNull MapboxSpeechApiOptions mapboxSpeechApiOptions, @Nullable Continuation<? super Pair<String, MapboxSpeechApiOptions>> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = str;
            anonymousClass1.L$1 = str2;
            anonymousClass1.L$2 = mapboxSpeechApiOptions;
            return anonymousClass1.invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance$mute$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance$mute$1", f = "MapboxAudioGuidance.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, s = {})
    static final class C08281 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        int label;

        C08281(Continuation<? super C08281> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MapboxAudioGuidance.this.new C08281(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                MapboxAudioGuidance mapboxAudioGuidance = MapboxAudioGuidance.this;
                this.label = 1;
                if (mapboxAudioGuidance.setMutedState(true, this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C08281) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance$onAttached$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance$onAttached$1", f = "MapboxAudioGuidance.kt", i = {}, l = {72, 73}, m = "invokeSuspend", n = {}, s = {})
    static final class C08291 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigation $mapboxNavigation;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08291(MapboxNavigation mapboxNavigation, Continuation<? super C08291> continuation) {
            super(2, continuation);
            this.$mapboxNavigation = mapboxNavigation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MapboxAudioGuidance.this.new C08291(this.$mapboxNavigation, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 != 0) {
                if (i7 == 1) {
                    ResultKt.b(obj);
                } else {
                    if (i7 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                return Unit.f48771a;
            }
            ResultKt.b(obj);
            MapboxAudioGuidance mapboxAudioGuidance = MapboxAudioGuidance.this;
            this.label = 1;
            if (mapboxAudioGuidance.restoreMutedState(this) == objC) {
                return objC;
            }
            kotlinx.coroutines.flow.e eVarAudioGuidanceFlow = MapboxAudioGuidance.this.audioGuidanceFlow(this.$mapboxNavigation);
            this.label = 2;
            if (kotlinx.coroutines.flow.g.h(eVarAudioGuidanceFlow, this) == objC) {
                return objC;
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C08291) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance$restoreMutedState$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance", f = "MapboxAudioGuidance.kt", i = {}, l = {FtpReply.REPLY_213_FILE_STATUS}, m = "restoreMutedState", n = {}, s = {})
    static final class C08301 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C08301(Continuation<? super C08301> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MapboxAudioGuidance.this.restoreMutedState(this);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance$toggle$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance$toggle$1", f = "MapboxAudioGuidance.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C08311 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        int label;

        C08311(Continuation<? super C08311> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MapboxAudioGuidance.this.new C08311(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            if (((Boolean) MapboxAudioGuidance.this.mutedStateFlow.getValue()).booleanValue()) {
                MapboxAudioGuidance.this.unmute();
            } else {
                MapboxAudioGuidance.this.mute();
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C08311) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance$unmute$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance$unmute$1", f = "MapboxAudioGuidance.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
    static final class C08321 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        int label;

        C08321(Continuation<? super C08321> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MapboxAudioGuidance.this.new C08321(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                MapboxAudioGuidance mapboxAudioGuidance = MapboxAudioGuidance.this;
                this.label = 1;
                if (mapboxAudioGuidance.setMutedState(false, this) == objC) {
                    return objC;
                }
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C08321) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    @VisibleForTesting(otherwise = 2)
    public MapboxAudioGuidance(@NotNull MapboxAudioGuidanceServices audioGuidanceServices, @NotNull j0 dispatcher, @NotNull MapboxSpeechApiOptions options) {
        Intrinsics.j(audioGuidanceServices, "audioGuidanceServices");
        Intrinsics.j(dispatcher, "dispatcher");
        Intrinsics.j(options, "options");
        this.audioGuidanceServices = audioGuidanceServices;
        this.mutedStateFlow = k0.a(Boolean.FALSE);
        this.internalStateFlow = k0.a(new MapboxAudioGuidanceState(false, false, false, null, null, 31, null));
        this.scope = o0.a(x2.b(null, 1, null).plus(dispatcher));
        this.mapboxVoiceInstructions = audioGuidanceServices.mapboxVoiceInstructions();
        this.optionsFlow = k0.a(options);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final kotlinx.coroutines.flow.e audioGuidanceFlow(MapboxNavigation mapboxNavigation) {
        return kotlinx.coroutines.flow.g.C(audioGuidanceVoice(mapboxNavigation), new MapboxAudioGuidance$audioGuidanceFlow$$inlined$flatMapLatest$1(null, this));
    }

    private final kotlinx.coroutines.flow.e audioGuidanceVoice(final MapboxNavigation mapboxNavigation) {
        kotlinx.coroutines.flow.e eVarVoiceLanguage = this.mapboxVoiceInstructions.voiceLanguage();
        NavigationConfigOwner navigationConfigOwner = this.configOwner;
        Intrinsics.g(navigationConfigOwner);
        final kotlinx.coroutines.flow.e eVarL = kotlinx.coroutines.flow.g.l(kotlinx.coroutines.flow.g.k(eVarVoiceLanguage, navigationConfigOwner.language(), this.optionsFlow, new AnonymousClass1(null)));
        return new kotlinx.coroutines.flow.e() { // from class: com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance$audioGuidanceVoice$$inlined$map$1

            /* JADX INFO: renamed from: com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance$audioGuidanceVoice$$inlined$map$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/f;", EasyDriveProp.VALUE, "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1})
            public static final class AnonymousClass2 implements kotlinx.coroutines.flow.f {
                final /* synthetic */ MapboxNavigation $this_audioGuidanceVoice$inlined;
                final /* synthetic */ kotlinx.coroutines.flow.f $this_unsafeFlow$inlined;
                final /* synthetic */ MapboxAudioGuidance this$0;

                /* JADX INFO: renamed from: com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance$audioGuidanceVoice$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                @DebugMetadata(c = "com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance$audioGuidanceVoice$$inlined$map$1$2", f = "MapboxAudioGuidance.kt", i = {}, l = {143}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(kotlinx.coroutines.flow.f fVar, MapboxAudioGuidance mapboxAudioGuidance, MapboxNavigation mapboxNavigation) {
                    this.$this_unsafeFlow$inlined = fVar;
                    this.this$0 = mapboxAudioGuidance;
                    this.$this_audioGuidanceVoice$inlined = mapboxNavigation;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.f
                @Nullable
                public Object emit(Object obj, @NotNull Continuation continuation) throws Throwable {
                    AnonymousClass1 anonymousClass1;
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
                    Object obj2 = anonymousClass1.result;
                    Object objC = kotlin.coroutines.intrinsics.a.c();
                    int i8 = anonymousClass1.label;
                    if (i8 == 0) {
                        ResultKt.b(obj2);
                        kotlinx.coroutines.flow.f fVar = this.$this_unsafeFlow$inlined;
                        Pair pair = (Pair) obj;
                        String str = (String) pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String();
                        MapboxSpeechApiOptions mapboxSpeechApiOptions = (MapboxSpeechApiOptions) pair.getSecond();
                        VoiceInstructionsPrefetcher voiceInstructionsPrefetcher = this.this$0.trigger;
                        if (voiceInstructionsPrefetcher != null) {
                            voiceInstructionsPrefetcher.onDetached(this.$this_audioGuidanceVoice$inlined);
                        }
                        MapboxAudioGuidanceVoice mapboxAudioGuidanceVoice = this.this$0.audioGuidanceServices.mapboxAudioGuidanceVoice(this.$this_audioGuidanceVoice$inlined, str, mapboxSpeechApiOptions);
                        MapboxAudioGuidance mapboxAudioGuidance = this.this$0;
                        VoiceInstructionsPrefetcher voiceInstructionsPrefetcher2 = new VoiceInstructionsPrefetcher(mapboxAudioGuidanceVoice.getMapboxSpeechApi$libnavui_voice_release());
                        voiceInstructionsPrefetcher2.onAttached(this.$this_audioGuidanceVoice$inlined);
                        Unit unit = Unit.f48771a;
                        mapboxAudioGuidance.trigger = voiceInstructionsPrefetcher2;
                        anonymousClass1.label = 1;
                        if (fVar.emit(mapboxAudioGuidanceVoice, anonymousClass1) == objC) {
                            return objC;
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.b(obj2);
                    }
                    return Unit.f48771a;
                }
            }

            @Override // kotlinx.coroutines.flow.e
            @Nullable
            public Object collect(@NotNull kotlinx.coroutines.flow.f fVar, @NotNull Continuation continuation) {
                Object objCollect = eVarL.collect(new AnonymousClass2(fVar, this, mapboxNavigation), continuation);
                return objCollect == kotlin.coroutines.intrinsics.a.c() ? objCollect : Unit.f48771a;
            }
        };
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final MapboxAudioGuidance create() {
        return INSTANCE.create();
    }

    @JvmStatic
    @NotNull
    public static final MapboxAudioGuidance getRegisteredInstance() {
        return INSTANCE.getRegisteredInstance();
    }

    private static /* synthetic */ void getTrigger$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object restoreMutedState(Continuation<? super Unit> continuation) throws Throwable {
        C08301 c08301;
        v vVar;
        if (continuation instanceof C08301) {
            c08301 = (C08301) continuation;
            int i7 = c08301.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c08301.label = i7 - Integer.MIN_VALUE;
            } else {
                c08301 = new C08301(continuation);
            }
        } else {
            c08301 = new C08301(continuation);
        }
        Object objR = c08301.result;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = c08301.label;
        if (i8 == 0) {
            ResultKt.b(objR);
            NavigationDataStoreOwner navigationDataStoreOwner = this.dataStoreOwner;
            if (navigationDataStoreOwner != null) {
                v vVar2 = this.mutedStateFlow;
                kotlinx.coroutines.flow.e eVar = navigationDataStoreOwner.read(STORE_AUDIO_GUIDANCE_MUTED);
                c08301.L$0 = navigationDataStoreOwner;
                c08301.L$1 = vVar2;
                c08301.label = 1;
                objR = kotlinx.coroutines.flow.g.r(eVar, c08301);
                if (objR == objC) {
                    return objC;
                }
                vVar = vVar2;
            }
            return Unit.f48771a;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        vVar = (v) c08301.L$1;
        ResultKt.b(objR);
        vVar.setValue(objR);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object setMutedState(boolean z6, Continuation<? super Unit> continuation) {
        this.mutedStateFlow.setValue(Boxing.a(z6));
        NavigationDataStoreOwner navigationDataStoreOwner = this.dataStoreOwner;
        if (navigationDataStoreOwner != null) {
            Object objWrite = navigationDataStoreOwner.write(STORE_AUDIO_GUIDANCE_MUTED, Boxing.a(z6), continuation);
            return objWrite == kotlin.coroutines.intrinsics.a.c() ? objWrite : Unit.f48771a;
        }
        if (kotlin.coroutines.intrinsics.a.c() == null) {
            return null;
        }
        return Unit.f48771a;
    }

    @Nullable
    public final MapboxVoiceInstructionsPlayer getCurrentVoiceInstructionsPlayer() {
        return this.audioGuidanceServices.getVoiceInstructionsPlayer();
    }

    public final void mute() {
        kotlinx.coroutines.l.d(this.scope, null, null, new C08281(null), 3, null);
    }

    @Override // com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onAttached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        Context applicationContext = mapboxNavigation.getNavigationOptions().getApplicationContext();
        this.dataStoreOwner = this.audioGuidanceServices.dataStoreOwner(applicationContext);
        this.configOwner = this.audioGuidanceServices.configOwner(applicationContext);
        this.mapboxVoiceInstructions.registerObservers(mapboxNavigation);
        this.job = kotlinx.coroutines.l.d(this.scope, null, null, new C08291(mapboxNavigation, null), 3, null);
    }

    @Override // com.mapbox.navigation.core.lifecycle.MapboxNavigationObserver
    public void onDetached(@NotNull MapboxNavigation mapboxNavigation) {
        Intrinsics.j(mapboxNavigation, "mapboxNavigation");
        this.mapboxVoiceInstructions.unregisterObservers(mapboxNavigation);
        VoiceInstructionsPrefetcher voiceInstructionsPrefetcher = this.trigger;
        if (voiceInstructionsPrefetcher != null) {
            voiceInstructionsPrefetcher.onDetached(mapboxNavigation);
        }
        z1 z1Var = this.job;
        if (z1Var != null) {
            z1.a.a(z1Var, null, 1, null);
        }
        this.job = null;
    }

    @NotNull
    public final i0 stateFlow() {
        return this.internalStateFlow;
    }

    public final void toggle() {
        kotlinx.coroutines.l.d(this.scope, null, null, new C08311(null), 3, null);
    }

    public final void unmute() {
        kotlinx.coroutines.l.d(this.scope, null, null, new C08321(null), 3, null);
    }

    public final void updateSpeechApiOptions(@NotNull MapboxSpeechApiOptions options) {
        Intrinsics.j(options, "options");
        this.optionsFlow.setValue(options);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final MapboxAudioGuidance create(@NotNull MapboxSpeechApiOptions mapboxSpeechApiOptions) {
        return INSTANCE.create(mapboxSpeechApiOptions);
    }
}
