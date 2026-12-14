package com.mapbox.navigation.ui.voice.api;

import android.content.Context;
import androidx.annotation.UiThread;
import com.mapbox.api.directions.v5.models.VoiceInstructions;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.ui.base.util.MapboxNavigationConsumer;
import com.mapbox.navigation.ui.voice.model.SpeechAnnouncement;
import com.mapbox.navigation.ui.voice.model.SpeechError;
import com.mapbox.navigation.ui.voice.model.SpeechValue;
import com.mapbox.navigation.ui.voice.model.TypeAndAnnouncement;
import com.mapbox.navigation.ui.voice.model.VoiceState;
import com.mapbox.navigation.ui.voice.options.MapboxSpeechApiOptions;
import com.mapbox.navigation.utils.internal.InternalJobControlFactory;
import com.mapbox.navigation.utils.internal.JobControl;
import com.umeng.analytics.pro.bc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0006\u0010\u0019\u001a\u00020\u001aJ\r\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0002\b\u001cJ\u000e\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001fJ(\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\"2\u0018\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\r0%0$J*\u0010'\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\"2\u0018\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\r0%0$H\u0007J\u0010\u0010(\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"H\u0002J\u0012\u0010)\u001a\u0004\u0018\u00010\r2\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\fH\u0002J\u001b\u0010-\u001a\u00020\u001a2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\"0/H\u0001¢\u0006\u0002\b0J%\u00101\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\r0%2\u0006\u0010!\u001a\u00020\"H\u0082@ø\u0001\u0000¢\u0006\u0002\u00102R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0015\u0010\u0011R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u00063"}, d2 = {"Lcom/mapbox/navigation/ui/voice/api/MapboxSpeechApi;", "", "context", "Landroid/content/Context;", "accessToken", "", bc.N, "options", "Lcom/mapbox/navigation/ui/voice/options/MapboxSpeechApiOptions;", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/mapbox/navigation/ui/voice/options/MapboxSpeechApiOptions;)V", "cachedFiles", "", "Lcom/mapbox/navigation/ui/voice/model/TypeAndAnnouncement;", "Lcom/mapbox/navigation/ui/voice/model/SpeechValue;", "mainJobController", "Lcom/mapbox/navigation/utils/internal/JobControl;", "getMainJobController", "()Lcom/mapbox/navigation/utils/internal/JobControl;", "mainJobController$delegate", "Lkotlin/Lazy;", "predownloadJobController", "getPredownloadJobController", "predownloadJobController$delegate", "voiceAPI", "Lcom/mapbox/navigation/ui/voice/api/MapboxVoiceApi;", "cancel", "", "cancelPredownload", "cancelPredownload$libnavui_voice_release", "clean", "announcement", "Lcom/mapbox/navigation/ui/voice/model/SpeechAnnouncement;", "generate", "voiceInstruction", "Lcom/mapbox/api/directions/v5/models/VoiceInstructions;", "consumer", "Lcom/mapbox/navigation/ui/base/util/MapboxNavigationConsumer;", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/navigation/ui/voice/model/SpeechError;", "generatePredownloaded", "getFallbackAnnouncement", "getFromCache", "hasTypeAndAnnouncement", "", "typeAndAnnouncement", "predownload", "instructions", "", "predownload$libnavui_voice_release", "retrieveVoiceFile", "(Lcom/mapbox/api/directions/v5/models/VoiceInstructions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxSpeechApi {

    @NotNull
    private final String accessToken;

    @NotNull
    private final Map<TypeAndAnnouncement, SpeechValue> cachedFiles;

    @NotNull
    private final Context context;

    @NotNull
    private final String language;

    /* JADX INFO: renamed from: mainJobController$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mainJobController;

    @NotNull
    private final MapboxSpeechApiOptions options;

    /* JADX INFO: renamed from: predownloadJobController$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy predownloadJobController;

    @NotNull
    private final MapboxVoiceApi voiceAPI;

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.voice.api.MapboxSpeechApi$generate$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.voice.api.MapboxSpeechApi$generate$1", f = "MapboxSpeechApi.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigationConsumer<Expected<SpeechError, SpeechValue>> $consumer;
        final /* synthetic */ VoiceInstructions $voiceInstruction;
        Object L$0;
        int label;
        final /* synthetic */ MapboxSpeechApi this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MapboxNavigationConsumer<Expected<SpeechError, SpeechValue>> mapboxNavigationConsumer, MapboxSpeechApi mapboxSpeechApi, VoiceInstructions voiceInstructions, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$consumer = mapboxNavigationConsumer;
            this.this$0 = mapboxSpeechApi;
            this.$voiceInstruction = voiceInstructions;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$consumer, this.this$0, this.$voiceInstruction, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            MapboxNavigationConsumer mapboxNavigationConsumer;
            Object objC = kotlin.coroutines.intrinsics.a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                MapboxNavigationConsumer<Expected<SpeechError, SpeechValue>> mapboxNavigationConsumer2 = this.$consumer;
                MapboxSpeechApi mapboxSpeechApi = this.this$0;
                VoiceInstructions voiceInstructions = this.$voiceInstruction;
                this.L$0 = mapboxNavigationConsumer2;
                this.label = 1;
                Object objRetrieveVoiceFile = mapboxSpeechApi.retrieveVoiceFile(voiceInstructions, this);
                if (objRetrieveVoiceFile == objC) {
                    return objC;
                }
                mapboxNavigationConsumer = mapboxNavigationConsumer2;
                obj = objRetrieveVoiceFile;
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mapboxNavigationConsumer = (MapboxNavigationConsumer) this.L$0;
                ResultKt.b(obj);
            }
            mapboxNavigationConsumer.accept(obj);
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.voice.api.MapboxSpeechApi$generatePredownloaded$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.voice.api.MapboxSpeechApi$generatePredownloaded$1", f = "MapboxSpeechApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C08331 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MapboxNavigationConsumer<Expected<SpeechError, SpeechValue>> $consumer;
        final /* synthetic */ VoiceInstructions $voiceInstruction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08331(VoiceInstructions voiceInstructions, MapboxNavigationConsumer<Expected<SpeechError, SpeechValue>> mapboxNavigationConsumer, Continuation<? super C08331> continuation) {
            super(2, continuation);
            this.$voiceInstruction = voiceInstructions;
            this.$consumer = mapboxNavigationConsumer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MapboxSpeechApi.this.new C08331(this.$voiceInstruction, this.$consumer, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            SpeechValue fromCache = MapboxSpeechApi.this.getFromCache(this.$voiceInstruction);
            if (fromCache != null) {
                MapboxNavigationConsumer<Expected<SpeechError, SpeechValue>> mapboxNavigationConsumer = this.$consumer;
                Expected<SpeechError, SpeechValue> expectedCreateValue = ExpectedFactory.createValue(fromCache);
                Intrinsics.i(expectedCreateValue, "createValue(cachedValue)");
                mapboxNavigationConsumer.accept(expectedCreateValue);
            } else {
                SpeechError speechError = new SpeechError(Intrinsics.s("No predownloaded instruction for ", this.$voiceInstruction.announcement()), null, MapboxSpeechApi.this.getFallbackAnnouncement(this.$voiceInstruction));
                MapboxNavigationConsumer<Expected<SpeechError, SpeechValue>> mapboxNavigationConsumer2 = this.$consumer;
                Expected<SpeechError, SpeechValue> expectedCreateError = ExpectedFactory.createError(speechError);
                Intrinsics.i(expectedCreateError, "createError(speechError)");
                mapboxNavigationConsumer2.accept(expectedCreateError);
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((C08331) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.voice.api.MapboxSpeechApi$retrieveVoiceFile$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.ui.voice.api.MapboxSpeechApi", f = "MapboxSpeechApi.kt", i = {0, 0}, l = {161}, m = "retrieveVoiceFile", n = {"this", "voiceInstruction"}, s = {"L$0", "L$1"})
    static final class C08341 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C08341(Continuation<? super C08341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MapboxSpeechApi.this.retrieveVoiceFile(null, this);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MapboxSpeechApi(@NotNull Context context, @NotNull String accessToken, @NotNull String language) {
        this(context, accessToken, language, null, 8, null);
        Intrinsics.j(context, "context");
        Intrinsics.j(accessToken, "accessToken");
        Intrinsics.j(language, "language");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: clean$lambda-1, reason: not valid java name */
    public static final void m2281clean$lambda1(MapboxSpeechApi this$0, SpeechAnnouncement announcement, TypeAndAnnouncement it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(announcement, "$announcement");
        Intrinsics.j(it, "it");
        SpeechValue speechValue = this$0.cachedFiles.get(it);
        if (Intrinsics.e(speechValue == null ? null : speechValue.getAnnouncement(), announcement)) {
            this$0.cachedFiles.remove(it);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SpeechAnnouncement getFallbackAnnouncement(VoiceInstructions voiceInstruction) throws IllegalStateException {
        Throwable error = VoiceInstructionsParser.INSTANCE.parse(voiceInstruction).getError();
        if (error != null) {
            throw new IllegalStateException(error.getMessage());
        }
        String strAnnouncement = voiceInstruction.announcement();
        String strSsmlAnnouncement = voiceInstruction.ssmlAnnouncement();
        Intrinsics.g(strAnnouncement);
        return new SpeechAnnouncement.Builder(strAnnouncement).ssmlAnnouncement(strSsmlAnnouncement).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SpeechValue getFromCache(VoiceInstructions voiceInstruction) {
        TypeAndAnnouncement value = VoiceInstructionsParser.INSTANCE.parse(voiceInstruction).getValue();
        if (value == null) {
            return null;
        }
        return this.cachedFiles.get(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JobControl getMainJobController() {
        return (JobControl) this.mainJobController.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    private final JobControl getPredownloadJobController() {
        return (JobControl) this.predownloadJobController.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    private final boolean hasTypeAndAnnouncement(TypeAndAnnouncement typeAndAnnouncement) {
        return this.cachedFiles.containsKey(typeAndAnnouncement);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object retrieveVoiceFile(VoiceInstructions voiceInstructions, Continuation<? super Expected<SpeechError, SpeechValue>> continuation) throws Throwable {
        C08341 c08341;
        MapboxSpeechApi mapboxSpeechApi;
        if (continuation instanceof C08341) {
            c08341 = (C08341) continuation;
            int i7 = c08341.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c08341.label = i7 - Integer.MIN_VALUE;
            } else {
                c08341 = new C08341(continuation);
            }
        } else {
            c08341 = new C08341(continuation);
        }
        Object objRetrieveVoiceFile = c08341.result;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = c08341.label;
        if (i8 == 0) {
            ResultKt.b(objRetrieveVoiceFile);
            MapboxVoiceApi mapboxVoiceApi = this.voiceAPI;
            c08341.L$0 = this;
            c08341.L$1 = voiceInstructions;
            c08341.label = 1;
            objRetrieveVoiceFile = mapboxVoiceApi.retrieveVoiceFile(voiceInstructions, c08341);
            if (objRetrieveVoiceFile == objC) {
                return objC;
            }
            mapboxSpeechApi = this;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            voiceInstructions = (VoiceInstructions) c08341.L$1;
            mapboxSpeechApi = (MapboxSpeechApi) c08341.L$0;
            ResultKt.b(objRetrieveVoiceFile);
        }
        VoiceState voiceState = (VoiceState) objRetrieveVoiceFile;
        if (voiceState instanceof VoiceState.VoiceFile) {
            String strAnnouncement = voiceInstructions.announcement();
            String strSsmlAnnouncement = voiceInstructions.ssmlAnnouncement();
            Intrinsics.g(strAnnouncement);
            Expected expectedCreateValue = ExpectedFactory.createValue(new SpeechValue(new SpeechAnnouncement.Builder(strAnnouncement).ssmlAnnouncement(strSsmlAnnouncement).file(((VoiceState.VoiceFile) voiceState).getInstructionFile()).build()));
            Intrinsics.i(expectedCreateValue, "createValue(\n           …      )\n                )");
            return expectedCreateValue;
        }
        if (!(voiceState instanceof VoiceState.VoiceError)) {
            throw new NoWhenBranchMatchedException();
        }
        Expected expectedCreateError = ExpectedFactory.createError(new SpeechError(((VoiceState.VoiceError) voiceState).getException(), null, mapboxSpeechApi.getFallbackAnnouncement(voiceInstructions)));
        Intrinsics.i(expectedCreateError, "createError(speechError)");
        return expectedCreateError;
    }

    public final void cancel() {
        Iterator f52632a = getMainJobController().getJob().getChildren().getF52632a();
        while (f52632a.hasNext()) {
            z1.a.a((z1) f52632a.next(), null, 1, null);
        }
        this.voiceAPI.cancel();
    }

    public final void cancelPredownload$libnavui_voice_release() {
        Iterator f52632a = getPredownloadJobController().getJob().getChildren().getF52632a();
        while (f52632a.hasNext()) {
            z1.a.a((z1) f52632a.next(), null, 1, null);
        }
        Map<TypeAndAnnouncement, SpeechValue> map = this.cachedFiles;
        ArrayList arrayList = new ArrayList(map.size());
        Iterator<Map.Entry<TypeAndAnnouncement, SpeechValue>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue().getAnnouncement());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            clean((SpeechAnnouncement) it2.next());
        }
    }

    public final void clean(@NotNull final SpeechAnnouncement announcement) {
        Intrinsics.j(announcement, "announcement");
        this.voiceAPI.clean(announcement);
        VoiceInstructionsParser.INSTANCE.parse(announcement).onValue(new Expected.Action() { // from class: com.mapbox.navigation.ui.voice.api.a
            @Override // com.mapbox.bindgen.Expected.Action
            public final void run(Object obj) {
                MapboxSpeechApi.m2281clean$lambda1(this.f45500a, announcement, (TypeAndAnnouncement) obj);
            }
        });
    }

    public final void generate(@NotNull VoiceInstructions voiceInstruction, @NotNull MapboxNavigationConsumer<Expected<SpeechError, SpeechValue>> consumer) {
        Intrinsics.j(voiceInstruction, "voiceInstruction");
        Intrinsics.j(consumer, "consumer");
        kotlinx.coroutines.l.d(getMainJobController().getScope(), null, null, new AnonymousClass1(consumer, this, voiceInstruction, null), 3, null);
    }

    @ExperimentalPreviewMapboxNavigationAPI
    public final void generatePredownloaded(@NotNull VoiceInstructions voiceInstruction, @NotNull MapboxNavigationConsumer<Expected<SpeechError, SpeechValue>> consumer) {
        Intrinsics.j(voiceInstruction, "voiceInstruction");
        Intrinsics.j(consumer, "consumer");
        kotlinx.coroutines.l.d(getMainJobController().getScope(), null, null, new C08331(voiceInstruction, consumer, null), 3, null);
    }

    @UiThread
    public final void predownload$libnavui_voice_release(@NotNull List<? extends VoiceInstructions> instructions) {
        Intrinsics.j(instructions, "instructions");
        for (VoiceInstructions voiceInstructions : instructions) {
            TypeAndAnnouncement value = VoiceInstructionsParser.INSTANCE.parse(voiceInstructions).getValue();
            if (value != null && !hasTypeAndAnnouncement(value)) {
                kotlinx.coroutines.l.d(getPredownloadJobController().getScope(), null, null, new MapboxSpeechApi$predownload$1$1(this, voiceInstructions, value, null), 3, null);
            }
        }
    }

    @JvmOverloads
    public MapboxSpeechApi(@NotNull Context context, @NotNull String accessToken, @NotNull String language, @NotNull MapboxSpeechApiOptions options) {
        Intrinsics.j(context, "context");
        Intrinsics.j(accessToken, "accessToken");
        Intrinsics.j(language, "language");
        Intrinsics.j(options, "options");
        this.context = context;
        this.accessToken = accessToken;
        this.language = language;
        this.options = options;
        this.cachedFiles = new LinkedHashMap();
        this.mainJobController = LazyKt__LazyJVMKt.b(new Function0<JobControl>() { // from class: com.mapbox.navigation.ui.voice.api.MapboxSpeechApi$mainJobController$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final JobControl invoke() {
                return InternalJobControlFactory.INSTANCE.createMainScopeJobControl();
            }
        });
        this.predownloadJobController = LazyKt__LazyJVMKt.b(new Function0<JobControl>() { // from class: com.mapbox.navigation.ui.voice.api.MapboxSpeechApi$predownloadJobController$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final JobControl invoke() {
                return InternalJobControlFactory.INSTANCE.createDefaultScopeJobControl();
            }
        });
        this.voiceAPI = VoiceApiProvider.INSTANCE.retrieveMapboxVoiceApi(context, accessToken, language, options);
    }

    public /* synthetic */ MapboxSpeechApi(Context context, String str, String str2, MapboxSpeechApiOptions mapboxSpeechApiOptions, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, str2, (i7 & 8) != 0 ? new MapboxSpeechApiOptions.Builder().build() : mapboxSpeechApiOptions);
    }
}
