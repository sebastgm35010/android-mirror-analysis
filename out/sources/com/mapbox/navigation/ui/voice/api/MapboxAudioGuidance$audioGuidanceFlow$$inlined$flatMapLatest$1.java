package com.mapbox.navigation.ui.voice.api;

import androidx.exifinterface.media.ExifInterface;
import com.mapbox.navigation.ui.voice.internal.MapboxAudioGuidanceVoice;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import org.apache.ftpserver.ftplet.FtpReply;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u008a@"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "R", "Lkotlinx/coroutines/flow/f;", "it", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance$audioGuidanceFlow$$inlined$flatMapLatest$1", f = "MapboxAudioGuidance.kt", i = {}, l = {FtpReply.REPLY_220_SERVICE_READY}, m = "invokeSuspend", n = {}, s = {})
public final class MapboxAudioGuidance$audioGuidanceFlow$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3<kotlinx.coroutines.flow.f, MapboxAudioGuidanceVoice, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ MapboxAudioGuidance this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapboxAudioGuidance$audioGuidanceFlow$$inlined$flatMapLatest$1(Continuation continuation, MapboxAudioGuidance mapboxAudioGuidance) {
        super(3, continuation);
        this.this$0 = mapboxAudioGuidance;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((kotlinx.coroutines.flow.f) obj, (MapboxAudioGuidanceVoice) obj2, (Continuation<? super Unit>) obj3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i7 = this.label;
        if (i7 == 0) {
            ResultKt.b(obj);
            kotlinx.coroutines.flow.f fVar = (kotlinx.coroutines.flow.f) this.L$0;
            MapboxAudioGuidanceVoice mapboxAudioGuidanceVoice = (MapboxAudioGuidanceVoice) this.L$1;
            kotlinx.coroutines.flow.e eVarC = kotlinx.coroutines.flow.g.C(this.this$0.mutedStateFlow, new MapboxAudioGuidance$audioGuidanceFlow$lambda6$$inlined$flatMapLatest$1(null, this.this$0, new Ref.ObjectRef(), mapboxAudioGuidanceVoice));
            this.label = 1;
            if (kotlinx.coroutines.flow.g.o(fVar, eVarC, this) == objC) {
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

    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.flow.f fVar, MapboxAudioGuidanceVoice mapboxAudioGuidanceVoice, @Nullable Continuation<? super Unit> continuation) {
        MapboxAudioGuidance$audioGuidanceFlow$$inlined$flatMapLatest$1 mapboxAudioGuidance$audioGuidanceFlow$$inlined$flatMapLatest$1 = new MapboxAudioGuidance$audioGuidanceFlow$$inlined$flatMapLatest$1(continuation, this.this$0);
        mapboxAudioGuidance$audioGuidanceFlow$$inlined$flatMapLatest$1.L$0 = fVar;
        mapboxAudioGuidance$audioGuidanceFlow$$inlined$flatMapLatest$1.L$1 = mapboxAudioGuidanceVoice;
        return mapboxAudioGuidance$audioGuidanceFlow$$inlined$flatMapLatest$1.invokeSuspend(Unit.f48771a);
    }
}
