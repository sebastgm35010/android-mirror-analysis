package com.mapbox.navigation.core.replay.history;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/e;", "Lkotlinx/coroutines/flow/f;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1})
public final class ReplayHistorySession$mapDistinct$$inlined$map$1 implements kotlinx.coroutines.flow.e {
    final /* synthetic */ kotlinx.coroutines.flow.e $this_unsafeTransform$inlined;
    final /* synthetic */ Function2 $transform$inlined$1;

    /* JADX INFO: renamed from: com.mapbox.navigation.core.replay.history.ReplayHistorySession$mapDistinct$$inlined$map$1$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/f;", EasyDriveProp.VALUE, "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1})
    public static final class AnonymousClass2 implements kotlinx.coroutines.flow.f {
        final /* synthetic */ kotlinx.coroutines.flow.f $this_unsafeFlow$inlined;
        final /* synthetic */ Function2 $transform$inlined$1;

        /* JADX INFO: renamed from: com.mapbox.navigation.core.replay.history.ReplayHistorySession$mapDistinct$$inlined$map$1$2$1, reason: invalid class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        @DebugMetadata(c = "com.mapbox.navigation.core.replay.history.ReplayHistorySession$mapDistinct$$inlined$map$1$2", f = "ReplayHistorySession.kt", i = {}, l = {136, 136}, m = "emit", n = {}, s = {})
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

        public AnonymousClass2(kotlinx.coroutines.flow.f fVar, Function2 function2) {
            this.$this_unsafeFlow$inlined = fVar;
            this.$transform$inlined$1 = function2;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.f
        @Nullable
        public Object emit(Object obj, @NotNull Continuation continuation) throws Throwable {
            AnonymousClass1 anonymousClass1;
            kotlinx.coroutines.flow.f fVar;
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
            if (i8 != 0) {
                if (i8 == 1) {
                    fVar = (kotlinx.coroutines.flow.f) anonymousClass1.L$0;
                    ResultKt.b(obj2);
                } else {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj2);
                }
                return Unit.f48771a;
            }
            ResultKt.b(obj2);
            kotlinx.coroutines.flow.f fVar2 = this.$this_unsafeFlow$inlined;
            Function2 function2 = this.$transform$inlined$1;
            anonymousClass1.L$0 = fVar2;
            anonymousClass1.label = 1;
            Object objInvoke = function2.invoke(obj, anonymousClass1);
            if (objInvoke == objC) {
                return objC;
            }
            obj2 = objInvoke;
            fVar = fVar2;
            anonymousClass1.L$0 = null;
            anonymousClass1.label = 2;
            if (fVar.emit(obj2, anonymousClass1) == objC) {
                return objC;
            }
            return Unit.f48771a;
        }

        @Nullable
        public Object emit$$forInline(Object obj, @NotNull Continuation continuation) {
            InlineMarker.c(4);
            new AnonymousClass1(continuation);
            InlineMarker.c(5);
            kotlinx.coroutines.flow.f fVar = this.$this_unsafeFlow$inlined;
            Function2 function2 = this.$transform$inlined$1;
            InlineMarker.c(0);
            Object objInvoke = function2.invoke(obj, continuation);
            InlineMarker.c(1);
            InlineMarker.c(0);
            fVar.emit(objInvoke, continuation);
            InlineMarker.c(1);
            return Unit.f48771a;
        }
    }

    public ReplayHistorySession$mapDistinct$$inlined$map$1(kotlinx.coroutines.flow.e eVar, Function2 function2) {
        this.$this_unsafeTransform$inlined = eVar;
        this.$transform$inlined$1 = function2;
    }

    @Override // kotlinx.coroutines.flow.e
    @Nullable
    public Object collect(@NotNull kotlinx.coroutines.flow.f fVar, @NotNull Continuation continuation) {
        Object objCollect = this.$this_unsafeTransform$inlined.collect(new AnonymousClass2(fVar, this.$transform$inlined$1), continuation);
        return objCollect == kotlin.coroutines.intrinsics.a.c() ? objCollect : Unit.f48771a;
    }

    @Nullable
    public Object collect$$forInline(@NotNull kotlinx.coroutines.flow.f fVar, @NotNull Continuation continuation) {
        InlineMarker.c(4);
        new ContinuationImpl(continuation) { // from class: com.mapbox.navigation.core.replay.history.ReplayHistorySession$mapDistinct$$inlined$map$1.1
            int label;
            /* synthetic */ Object result;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return ReplayHistorySession$mapDistinct$$inlined$map$1.this.collect(null, this);
            }
        };
        InlineMarker.c(5);
        kotlinx.coroutines.flow.e eVar = this.$this_unsafeTransform$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(fVar, this.$transform$inlined$1);
        InlineMarker.c(0);
        eVar.collect(anonymousClass2, continuation);
        InlineMarker.c(1);
        return Unit.f48771a;
    }
}
