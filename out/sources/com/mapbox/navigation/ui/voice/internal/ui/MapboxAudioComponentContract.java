package com.mapbox.navigation.ui.voice.internal.ui;

import com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance;
import com.mapbox.navigation.ui.voice.api.MapboxAudioGuidanceState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.f;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.i0;
import kotlinx.coroutines.flow.k0;
import kotlinx.coroutines.n0;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/mapbox/navigation/ui/voice/internal/ui/MapboxAudioComponentContract;", "Lcom/mapbox/navigation/ui/voice/internal/ui/AudioComponentContract;", "", "mute", "()V", "unMute", "Lcom/mapbox/navigation/ui/voice/api/MapboxAudioGuidance;", "audioGuidance", "Lcom/mapbox/navigation/ui/voice/api/MapboxAudioGuidance;", "Lkotlinx/coroutines/flow/i0;", "", "isMuted", "Lkotlinx/coroutines/flow/i0;", "()Lkotlinx/coroutines/flow/i0;", "isVisible", "Lkotlinx/coroutines/n0;", "scope", "<init>", "(Lkotlinx/coroutines/n0;Lcom/mapbox/navigation/ui/voice/api/MapboxAudioGuidance;)V", "libnavui-voice_release"}, k = 1, mv = {1, 5, 1})
public final class MapboxAudioComponentContract implements AudioComponentContract {

    @NotNull
    private final MapboxAudioGuidance audioGuidance;

    @NotNull
    private final i0 isMuted;

    public MapboxAudioComponentContract(@NotNull n0 scope, @NotNull MapboxAudioGuidance audioGuidance) {
        Intrinsics.j(scope, "scope");
        Intrinsics.j(audioGuidance, "audioGuidance");
        this.audioGuidance = audioGuidance;
        final i0 i0VarStateFlow = audioGuidance.stateFlow();
        this.isMuted = g.B(new e() { // from class: com.mapbox.navigation.ui.voice.internal.ui.MapboxAudioComponentContract$special$$inlined$slice$default$1

            /* JADX INFO: renamed from: com.mapbox.navigation.ui.voice.internal.ui.MapboxAudioComponentContract$special$$inlined$slice$default$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/f;", EasyDriveProp.VALUE, "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "com/mapbox/navigation/ui/utils/internal/extensions/StateFlowExKt$slice$$inlined$map$1$2"}, k = 1, mv = {1, 5, 1})
            public static final class AnonymousClass2 implements f {
                final /* synthetic */ f $this_unsafeFlow$inlined;

                /* JADX INFO: renamed from: com.mapbox.navigation.ui.voice.internal.ui.MapboxAudioComponentContract$special$$inlined$slice$default$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                @DebugMetadata(c = "com.mapbox.navigation.ui.voice.internal.ui.MapboxAudioComponentContract$special$$inlined$slice$default$1$2", f = "AudioGuidanceButtonComponent.kt", i = {}, l = {138}, m = "emit", n = {}, s = {})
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

                public AnonymousClass2(f fVar) {
                    this.$this_unsafeFlow$inlined = fVar;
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
                        f fVar = this.$this_unsafeFlow$inlined;
                        Boolean boolA = Boxing.a(((MapboxAudioGuidanceState) obj).getIsMuted());
                        anonymousClass1.label = 1;
                        if (fVar.emit(boolA, anonymousClass1) == objC) {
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
            public Object collect(@NotNull f fVar, @NotNull Continuation continuation) {
                Object objCollect = i0VarStateFlow.collect(new AnonymousClass2(fVar), continuation);
                return objCollect == kotlin.coroutines.intrinsics.a.c() ? objCollect : Unit.f48771a;
            }
        }, scope, e0.a.b(e0.f52868a, 0L, 0L, 3, null), Boolean.valueOf(((MapboxAudioGuidanceState) i0VarStateFlow.getValue()).getIsMuted()));
    }

    @Override // com.mapbox.navigation.ui.voice.internal.ui.AudioComponentContract
    @NotNull
    /* JADX INFO: renamed from: isMuted, reason: from getter */
    public i0 getIsMuted() {
        return this.isMuted;
    }

    @Override // com.mapbox.navigation.ui.voice.internal.ui.AudioComponentContract
    @NotNull
    public i0 isVisible() {
        return k0.a(Boolean.TRUE);
    }

    @Override // com.mapbox.navigation.ui.voice.internal.ui.AudioComponentContract
    public void mute() {
        this.audioGuidance.mute();
    }

    @Override // com.mapbox.navigation.ui.voice.internal.ui.AudioComponentContract
    public void unMute() {
        this.audioGuidance.unmute();
    }
}
