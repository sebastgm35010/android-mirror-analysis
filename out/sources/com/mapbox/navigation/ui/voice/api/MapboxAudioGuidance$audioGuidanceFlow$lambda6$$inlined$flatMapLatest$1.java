package com.mapbox.navigation.ui.voice.api;

import androidx.exifinterface.media.ExifInterface;
import com.mapbox.api.directions.v5.models.VoiceInstructions;
import com.mapbox.navigation.ui.voice.internal.MapboxAudioGuidanceVoice;
import com.mapbox.navigation.ui.voice.internal.MapboxVoiceInstructions;
import com.mapbox.navigation.ui.voice.model.SpeechAnnouncement;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.v;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.apache.ftpserver.ftplet.FtpReply;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance$audioGuidanceFlow$lambda-6$$inlined$flatMapLatest$1, reason: invalid class name */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0003\u001a\u00028\u0000H\u008a@"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "R", "Lkotlinx/coroutines/flow/f;", "it", "", "<anonymous>"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance$audioGuidanceFlow$lambda-6$$inlined$flatMapLatest$1", f = "MapboxAudioGuidance.kt", i = {}, l = {FtpReply.REPLY_226_CLOSING_DATA_CONNECTION}, m = "invokeSuspend", n = {}, s = {})
public final class MapboxAudioGuidance$audioGuidanceFlow$lambda6$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3<kotlinx.coroutines.flow.f, Boolean, Continuation<? super Unit>, Object> {
    final /* synthetic */ MapboxAudioGuidanceVoice $audioGuidance$inlined;
    final /* synthetic */ Ref.ObjectRef $lastPlayedInstructions$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ MapboxAudioGuidance this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapboxAudioGuidance$audioGuidanceFlow$lambda6$$inlined$flatMapLatest$1(Continuation continuation, MapboxAudioGuidance mapboxAudioGuidance, Ref.ObjectRef objectRef, MapboxAudioGuidanceVoice mapboxAudioGuidanceVoice) {
        super(3, continuation);
        this.this$0 = mapboxAudioGuidance;
        this.$lastPlayedInstructions$inlined = objectRef;
        this.$audioGuidance$inlined = mapboxAudioGuidanceVoice;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((kotlinx.coroutines.flow.f) obj, (Boolean) obj2, (Continuation<? super Unit>) obj3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i7 = this.label;
        if (i7 == 0) {
            ResultKt.b(obj);
            kotlinx.coroutines.flow.f fVar = (kotlinx.coroutines.flow.f) this.L$0;
            final boolean zBooleanValue = ((Boolean) this.L$1).booleanValue();
            final kotlinx.coroutines.flow.e eVarVoiceInstructions = this.this$0.mapboxVoiceInstructions.voiceInstructions();
            final MapboxAudioGuidance mapboxAudioGuidance = this.this$0;
            final kotlinx.coroutines.flow.e eVar = new kotlinx.coroutines.flow.e() { // from class: com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance$audioGuidanceFlow$lambda-6$lambda-5$$inlined$map$1

                /* JADX INFO: renamed from: com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance$audioGuidanceFlow$lambda-6$lambda-5$$inlined$map$1$2, reason: invalid class name */
                @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/f;", EasyDriveProp.VALUE, "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1})
                public static final class AnonymousClass2 implements kotlinx.coroutines.flow.f {
                    final /* synthetic */ boolean $isMuted$inlined;
                    final /* synthetic */ kotlinx.coroutines.flow.f $this_unsafeFlow$inlined;
                    final /* synthetic */ MapboxAudioGuidance this$0;

                    /* JADX INFO: renamed from: com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance$audioGuidanceFlow$lambda-6$lambda-5$$inlined$map$1$2$1, reason: invalid class name */
                    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                    @DebugMetadata(c = "com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance$audioGuidanceFlow$lambda-6$lambda-5$$inlined$map$1$2", f = "MapboxAudioGuidance.kt", i = {}, l = {137}, m = "emit", n = {}, s = {})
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

                    public AnonymousClass2(kotlinx.coroutines.flow.f fVar, MapboxAudioGuidance mapboxAudioGuidance, boolean z6) {
                        this.$this_unsafeFlow$inlined = fVar;
                        this.this$0 = mapboxAudioGuidance;
                        this.$isMuted$inlined = z6;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
                    @Override // kotlinx.coroutines.flow.f
                    @Nullable
                    public Object emit(Object obj, @NotNull Continuation continuation) throws Throwable {
                        AnonymousClass1 anonymousClass1;
                        Object value;
                        MapboxAudioGuidanceState mapboxAudioGuidanceState;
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
                            MapboxVoiceInstructions.State state = (MapboxVoiceInstructions.State) obj;
                            v vVar = this.this$0.internalStateFlow;
                            do {
                                value = vVar.getValue();
                                boolean isFirst = state.getIsFirst();
                                mapboxAudioGuidanceState = new MapboxAudioGuidanceState(state.getIsPlayable(), this.$isMuted$inlined, isFirst, state.getVoiceInstructions(), null, 16, null);
                            } while (!vVar.a(value, mapboxAudioGuidanceState));
                            anonymousClass1.label = 1;
                            if (fVar.emit(mapboxAudioGuidanceState, anonymousClass1) == objC) {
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
                public Object collect(@NotNull kotlinx.coroutines.flow.f fVar2, @NotNull Continuation continuation) {
                    Object objCollect = eVarVoiceInstructions.collect(new AnonymousClass2(fVar2, mapboxAudioGuidance, zBooleanValue), continuation);
                    return objCollect == kotlin.coroutines.intrinsics.a.c() ? objCollect : Unit.f48771a;
                }
            };
            if (!zBooleanValue) {
                final Ref.ObjectRef objectRef = this.$lastPlayedInstructions$inlined;
                final kotlinx.coroutines.flow.e eVar2 = new kotlinx.coroutines.flow.e() { // from class: com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance$audioGuidanceFlow$lambda-6$lambda-5$$inlined$filter$1

                    /* JADX INFO: renamed from: com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance$audioGuidanceFlow$lambda-6$lambda-5$$inlined$filter$1$2, reason: invalid class name */
                    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/f;", EasyDriveProp.VALUE, "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1})
                    public static final class AnonymousClass2 implements kotlinx.coroutines.flow.f {
                        final /* synthetic */ Ref.ObjectRef $lastPlayedInstructions$inlined;
                        final /* synthetic */ kotlinx.coroutines.flow.f $this_unsafeFlow$inlined;

                        /* JADX INFO: renamed from: com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance$audioGuidanceFlow$lambda-6$lambda-5$$inlined$filter$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                        @DebugMetadata(c = "com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance$audioGuidanceFlow$lambda-6$lambda-5$$inlined$filter$1$2", f = "MapboxAudioGuidance.kt", i = {}, l = {137}, m = "emit", n = {}, s = {})
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            Object L$1;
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

                        public AnonymousClass2(kotlinx.coroutines.flow.f fVar, Ref.ObjectRef objectRef) {
                            this.$this_unsafeFlow$inlined = fVar;
                            this.$lastPlayedInstructions$inlined = objectRef;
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
                                if (!Intrinsics.e(((MapboxAudioGuidanceState) obj).getVoiceInstructions(), this.$lastPlayedInstructions$inlined.f49119b)) {
                                    anonymousClass1.label = 1;
                                    if (fVar.emit(obj, anonymousClass1) == objC) {
                                        return objC;
                                    }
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
                    public Object collect(@NotNull kotlinx.coroutines.flow.f fVar2, @NotNull Continuation continuation) {
                        Object objCollect = eVar.collect(new AnonymousClass2(fVar2, objectRef), continuation);
                        return objCollect == kotlin.coroutines.intrinsics.a.c() ? objCollect : Unit.f48771a;
                    }
                };
                final Ref.ObjectRef objectRef2 = this.$lastPlayedInstructions$inlined;
                final MapboxAudioGuidanceVoice mapboxAudioGuidanceVoice = this.$audioGuidance$inlined;
                final MapboxAudioGuidance mapboxAudioGuidance2 = this.this$0;
                eVar = new kotlinx.coroutines.flow.e() { // from class: com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance$audioGuidanceFlow$lambda-6$lambda-5$$inlined$map$2

                    /* JADX INFO: renamed from: com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance$audioGuidanceFlow$lambda-6$lambda-5$$inlined$map$2$2, reason: invalid class name */
                    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/f;", EasyDriveProp.VALUE, "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1})
                    public static final class AnonymousClass2 implements kotlinx.coroutines.flow.f {
                        final /* synthetic */ MapboxAudioGuidanceVoice $audioGuidance$inlined;
                        final /* synthetic */ Ref.ObjectRef $lastPlayedInstructions$inlined;
                        final /* synthetic */ kotlinx.coroutines.flow.f $this_unsafeFlow$inlined;
                        final /* synthetic */ MapboxAudioGuidance this$0;

                        /* JADX INFO: renamed from: com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance$audioGuidanceFlow$lambda-6$lambda-5$$inlined$map$2$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                        @DebugMetadata(c = "com.mapbox.navigation.ui.voice.api.MapboxAudioGuidance$audioGuidanceFlow$lambda-6$lambda-5$$inlined$map$2$2", f = "MapboxAudioGuidance.kt", i = {0, 1}, l = {139, 141, 143}, m = "emit", n = {"this", "this"}, s = {"L$0", "L$0"})
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            Object L$1;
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

                        public AnonymousClass2(kotlinx.coroutines.flow.f fVar, Ref.ObjectRef objectRef, MapboxAudioGuidanceVoice mapboxAudioGuidanceVoice, MapboxAudioGuidance mapboxAudioGuidance) {
                            this.$this_unsafeFlow$inlined = fVar;
                            this.$lastPlayedInstructions$inlined = objectRef;
                            this.$audioGuidance$inlined = mapboxAudioGuidanceVoice;
                            this.this$0 = mapboxAudioGuidance;
                        }

                        /* JADX WARN: Code duplicated, block: B:35:0x00cf A[RETURN] */
                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.f
                        @Nullable
                        public Object emit(Object obj, @NotNull Continuation continuation) throws Throwable {
                            AnonymousClass1 anonymousClass1;
                            AnonymousClass2 anonymousClass2;
                            kotlinx.coroutines.flow.f fVar;
                            SpeechAnnouncement speechAnnouncement;
                            v vVar;
                            Object value;
                            MapboxAudioGuidanceState mapboxAudioGuidanceState;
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
                                kotlinx.coroutines.flow.f fVar2 = this.$this_unsafeFlow$inlined;
                                MapboxAudioGuidanceState mapboxAudioGuidanceState2 = (MapboxAudioGuidanceState) obj;
                                this.$lastPlayedInstructions$inlined.f49119b = mapboxAudioGuidanceState2.getVoiceInstructions();
                                if (mapboxAudioGuidanceState2.getIsFirst()) {
                                    MapboxAudioGuidanceVoice mapboxAudioGuidanceVoice = this.$audioGuidance$inlined;
                                    VoiceInstructions voiceInstructions = mapboxAudioGuidanceState2.getVoiceInstructions();
                                    anonymousClass1.L$0 = this;
                                    anonymousClass1.L$1 = fVar2;
                                    anonymousClass1.label = 1;
                                    Object objSpeak = mapboxAudioGuidanceVoice.speak(voiceInstructions, anonymousClass1);
                                    if (objSpeak == objC) {
                                        return objC;
                                    }
                                    anonymousClass2 = this;
                                    obj2 = objSpeak;
                                    fVar = fVar2;
                                    speechAnnouncement = (SpeechAnnouncement) obj2;
                                    vVar = anonymousClass2.this$0.internalStateFlow;
                                    do {
                                        value = vVar.getValue();
                                        MapboxAudioGuidanceState mapboxAudioGuidanceState3 = (MapboxAudioGuidanceState) value;
                                        mapboxAudioGuidanceState = new MapboxAudioGuidanceState(mapboxAudioGuidanceState3.getIsPlayable(), mapboxAudioGuidanceState3.getIsMuted(), mapboxAudioGuidanceState3.getIsFirst(), mapboxAudioGuidanceState3.getVoiceInstructions(), speechAnnouncement);
                                    } while (!vVar.a(value, mapboxAudioGuidanceState));
                                    anonymousClass1.L$0 = null;
                                    anonymousClass1.L$1 = null;
                                    anonymousClass1.label = 3;
                                    if (fVar.emit(mapboxAudioGuidanceState, anonymousClass1) == objC) {
                                        return objC;
                                    }
                                } else {
                                    MapboxAudioGuidanceVoice mapboxAudioGuidanceVoice2 = this.$audioGuidance$inlined;
                                    VoiceInstructions voiceInstructions2 = mapboxAudioGuidanceState2.getVoiceInstructions();
                                    anonymousClass1.L$0 = this;
                                    anonymousClass1.L$1 = fVar2;
                                    anonymousClass1.label = 2;
                                    Object objSpeakPredownloaded = mapboxAudioGuidanceVoice2.speakPredownloaded(voiceInstructions2, anonymousClass1);
                                    if (objSpeakPredownloaded == objC) {
                                        return objC;
                                    }
                                    anonymousClass2 = this;
                                    obj2 = objSpeakPredownloaded;
                                    fVar = fVar2;
                                    speechAnnouncement = (SpeechAnnouncement) obj2;
                                    vVar = anonymousClass2.this$0.internalStateFlow;
                                    do {
                                        value = vVar.getValue();
                                        MapboxAudioGuidanceState mapboxAudioGuidanceState4 = (MapboxAudioGuidanceState) value;
                                        mapboxAudioGuidanceState = new MapboxAudioGuidanceState(mapboxAudioGuidanceState4.getIsPlayable(), mapboxAudioGuidanceState4.getIsMuted(), mapboxAudioGuidanceState4.getIsFirst(), mapboxAudioGuidanceState4.getVoiceInstructions(), speechAnnouncement);
                                    } while (!vVar.a(value, mapboxAudioGuidanceState));
                                    anonymousClass1.L$0 = null;
                                    anonymousClass1.L$1 = null;
                                    anonymousClass1.label = 3;
                                    if (fVar.emit(mapboxAudioGuidanceState, anonymousClass1) == objC) {
                                        return objC;
                                    }
                                }
                            } else if (i8 == 1) {
                                fVar = (kotlinx.coroutines.flow.f) anonymousClass1.L$1;
                                anonymousClass2 = (AnonymousClass2) anonymousClass1.L$0;
                                ResultKt.b(obj2);
                                speechAnnouncement = (SpeechAnnouncement) obj2;
                                vVar = anonymousClass2.this$0.internalStateFlow;
                                do {
                                    value = vVar.getValue();
                                    MapboxAudioGuidanceState mapboxAudioGuidanceState5 = (MapboxAudioGuidanceState) value;
                                    mapboxAudioGuidanceState = new MapboxAudioGuidanceState(mapboxAudioGuidanceState5.getIsPlayable(), mapboxAudioGuidanceState5.getIsMuted(), mapboxAudioGuidanceState5.getIsFirst(), mapboxAudioGuidanceState5.getVoiceInstructions(), speechAnnouncement);
                                } while (!vVar.a(value, mapboxAudioGuidanceState));
                                anonymousClass1.L$0 = null;
                                anonymousClass1.L$1 = null;
                                anonymousClass1.label = 3;
                                if (fVar.emit(mapboxAudioGuidanceState, anonymousClass1) == objC) {
                                    return objC;
                                }
                            } else if (i8 == 2) {
                                fVar = (kotlinx.coroutines.flow.f) anonymousClass1.L$1;
                                anonymousClass2 = (AnonymousClass2) anonymousClass1.L$0;
                                ResultKt.b(obj2);
                                speechAnnouncement = (SpeechAnnouncement) obj2;
                                vVar = anonymousClass2.this$0.internalStateFlow;
                                do {
                                    value = vVar.getValue();
                                    MapboxAudioGuidanceState mapboxAudioGuidanceState6 = (MapboxAudioGuidanceState) value;
                                    mapboxAudioGuidanceState = new MapboxAudioGuidanceState(mapboxAudioGuidanceState6.getIsPlayable(), mapboxAudioGuidanceState6.getIsMuted(), mapboxAudioGuidanceState6.getIsFirst(), mapboxAudioGuidanceState6.getVoiceInstructions(), speechAnnouncement);
                                } while (!vVar.a(value, mapboxAudioGuidanceState));
                                anonymousClass1.L$0 = null;
                                anonymousClass1.L$1 = null;
                                anonymousClass1.label = 3;
                                if (fVar.emit(mapboxAudioGuidanceState, anonymousClass1) == objC) {
                                    return objC;
                                }
                            } else {
                                if (i8 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.b(obj2);
                            }
                            return Unit.f48771a;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.e
                    @Nullable
                    public Object collect(@NotNull kotlinx.coroutines.flow.f fVar2, @NotNull Continuation continuation) {
                        Object objCollect = eVar2.collect(new AnonymousClass2(fVar2, objectRef2, mapboxAudioGuidanceVoice, mapboxAudioGuidance2), continuation);
                        return objCollect == kotlin.coroutines.intrinsics.a.c() ? objCollect : Unit.f48771a;
                    }
                };
            }
            this.label = 1;
            if (kotlinx.coroutines.flow.g.o(fVar, eVar, this) == objC) {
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
    public final Object invoke(@NotNull kotlinx.coroutines.flow.f fVar, Boolean bool, @Nullable Continuation<? super Unit> continuation) {
        MapboxAudioGuidance$audioGuidanceFlow$lambda6$$inlined$flatMapLatest$1 mapboxAudioGuidance$audioGuidanceFlow$lambda6$$inlined$flatMapLatest$1 = new MapboxAudioGuidance$audioGuidanceFlow$lambda6$$inlined$flatMapLatest$1(continuation, this.this$0, this.$lastPlayedInstructions$inlined, this.$audioGuidance$inlined);
        mapboxAudioGuidance$audioGuidanceFlow$lambda6$$inlined$flatMapLatest$1.L$0 = fVar;
        mapboxAudioGuidance$audioGuidanceFlow$lambda6$$inlined$flatMapLatest$1.L$1 = bool;
        return mapboxAudioGuidance$audioGuidanceFlow$lambda6$$inlined$flatMapLatest$1.invokeSuspend(Unit.f48771a);
    }
}
