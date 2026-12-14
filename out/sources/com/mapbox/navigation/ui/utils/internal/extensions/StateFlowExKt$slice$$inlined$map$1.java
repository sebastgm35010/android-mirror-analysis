package com.mapbox.navigation.ui.utils.internal.extensions;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.f;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/e;", "Lkotlinx/coroutines/flow/f;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1})
public final class StateFlowExKt$slice$$inlined$map$1 implements e {
    final /* synthetic */ Function1 $selector$inlined;
    final /* synthetic */ e $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.utils.internal.extensions.StateFlowExKt$slice$$inlined$map$1$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/f;", EasyDriveProp.VALUE, "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 5, 1})
    public static final class AnonymousClass2 implements f {
        final /* synthetic */ Function1 $selector$inlined;
        final /* synthetic */ f $this_unsafeFlow$inlined;

        /* JADX INFO: renamed from: com.mapbox.navigation.ui.utils.internal.extensions.StateFlowExKt$slice$$inlined$map$1$2$1, reason: invalid class name */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        @DebugMetadata(c = "com.mapbox.navigation.ui.utils.internal.extensions.StateFlowExKt$slice$$inlined$map$1$2", f = "StateFlowEx.kt", i = {}, l = {137}, m = "emit", n = {}, s = {})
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

        public AnonymousClass2(f fVar, Function1 function1) {
            this.$this_unsafeFlow$inlined = fVar;
            this.$selector$inlined = function1;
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
                Object objInvoke = this.$selector$inlined.invoke(obj);
                anonymousClass1.label = 1;
                if (fVar.emit(objInvoke, anonymousClass1) == objC) {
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

        @Nullable
        public Object emit$$forInline(Object obj, @NotNull Continuation continuation) {
            InlineMarker.c(4);
            new AnonymousClass1(continuation);
            InlineMarker.c(5);
            f fVar = this.$this_unsafeFlow$inlined;
            Object objInvoke = this.$selector$inlined.invoke(obj);
            InlineMarker.c(0);
            fVar.emit(objInvoke, continuation);
            InlineMarker.c(1);
            return Unit.f48771a;
        }
    }

    public StateFlowExKt$slice$$inlined$map$1(e eVar, Function1 function1) {
        this.$this_unsafeTransform$inlined = eVar;
        this.$selector$inlined = function1;
    }

    @Override // kotlinx.coroutines.flow.e
    @Nullable
    public Object collect(@NotNull f fVar, @NotNull Continuation continuation) {
        Object objCollect = this.$this_unsafeTransform$inlined.collect(new AnonymousClass2(fVar, this.$selector$inlined), continuation);
        return objCollect == kotlin.coroutines.intrinsics.a.c() ? objCollect : Unit.f48771a;
    }

    @Nullable
    public Object collect$$forInline(@NotNull f fVar, @NotNull Continuation continuation) {
        InlineMarker.c(4);
        new ContinuationImpl(continuation) { // from class: com.mapbox.navigation.ui.utils.internal.extensions.StateFlowExKt$slice$$inlined$map$1.1
            int label;
            /* synthetic */ Object result;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return StateFlowExKt$slice$$inlined$map$1.this.collect(null, this);
            }
        };
        InlineMarker.c(5);
        e eVar = this.$this_unsafeTransform$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(fVar, this.$selector$inlined);
        InlineMarker.c(0);
        eVar.collect(anonymousClass2, continuation);
        InlineMarker.c(1);
        return Unit.f48771a;
    }
}
