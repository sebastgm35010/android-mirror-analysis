package com.mapbox.navigation.ui.voice.api;

import com.mapbox.api.directions.v5.models.VoiceInstructions;
import com.mapbox.bindgen.Expected;
import com.mapbox.navigation.ui.voice.model.SpeechError;
import com.mapbox.navigation.ui.voice.model.SpeechValue;
import com.mapbox.navigation.ui.voice.model.TypeAndAnnouncement;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.mapbox.navigation.ui.voice.api.MapboxSpeechApi$predownload$1$1", f = "MapboxSpeechApi.kt", i = {}, l = {140}, m = "invokeSuspend", n = {}, s = {})
final class MapboxSpeechApi$predownload$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ VoiceInstructions $instruction;
    final /* synthetic */ TypeAndAnnouncement $typeAndAnnouncement;
    int label;
    final /* synthetic */ MapboxSpeechApi this$0;

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.voice.api.MapboxSpeechApi$predownload$1$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.ui.voice.api.MapboxSpeechApi$predownload$1$1$1", f = "MapboxSpeechApi.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ TypeAndAnnouncement $typeAndAnnouncement;
        final /* synthetic */ Expected<SpeechError, SpeechValue> $voiceFile;
        int label;
        final /* synthetic */ MapboxSpeechApi this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Expected<SpeechError, SpeechValue> expected, MapboxSpeechApi mapboxSpeechApi, TypeAndAnnouncement typeAndAnnouncement, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$voiceFile = expected;
            this.this$0 = mapboxSpeechApi;
            this.$typeAndAnnouncement = typeAndAnnouncement;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invokeSuspend$lambda-0, reason: not valid java name */
        public static final void m2282invokeSuspend$lambda0(MapboxSpeechApi mapboxSpeechApi, TypeAndAnnouncement typeAndAnnouncement, SpeechValue speechValue) {
            Map map = mapboxSpeechApi.cachedFiles;
            Intrinsics.i(speechValue, "speechValue");
            map.put(typeAndAnnouncement, speechValue);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$voiceFile, this.this$0, this.$typeAndAnnouncement, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.a.c();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            Expected<SpeechError, SpeechValue> expected = this.$voiceFile;
            final MapboxSpeechApi mapboxSpeechApi = this.this$0;
            final TypeAndAnnouncement typeAndAnnouncement = this.$typeAndAnnouncement;
            expected.onValue(new Expected.Action() { // from class: com.mapbox.navigation.ui.voice.api.b
                @Override // com.mapbox.bindgen.Expected.Action
                public final void run(Object obj2) {
                    MapboxSpeechApi$predownload$1$1.AnonymousClass1.m2282invokeSuspend$lambda0(mapboxSpeechApi, typeAndAnnouncement, (SpeechValue) obj2);
                }
            });
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MapboxSpeechApi$predownload$1$1(MapboxSpeechApi mapboxSpeechApi, VoiceInstructions voiceInstructions, TypeAndAnnouncement typeAndAnnouncement, Continuation<? super MapboxSpeechApi$predownload$1$1> continuation) {
        super(2, continuation);
        this.this$0 = mapboxSpeechApi;
        this.$instruction = voiceInstructions;
        this.$typeAndAnnouncement = typeAndAnnouncement;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MapboxSpeechApi$predownload$1$1(this.this$0, this.$instruction, this.$typeAndAnnouncement, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i7 = this.label;
        if (i7 == 0) {
            ResultKt.b(obj);
            MapboxSpeechApi mapboxSpeechApi = this.this$0;
            VoiceInstructions voiceInstructions = this.$instruction;
            this.label = 1;
            obj = mapboxSpeechApi.retrieveVoiceFile(voiceInstructions, this);
            if (obj == objC) {
                return objC;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
        }
        kotlinx.coroutines.l.d(this.this$0.getMainJobController().getScope(), null, null, new AnonymousClass1((Expected) obj, this.this$0, this.$typeAndAnnouncement, null), 3, null);
        return Unit.f48771a;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
        return ((MapboxSpeechApi$predownload$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
    }
}
