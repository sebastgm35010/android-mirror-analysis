package com.mapbox.navigation.utils.internal;

import androidx.exifinterface.media.ExifInterface;
import c1.n;
import c1.o;
import c1.v;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.l;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\\\u0010\f\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00042\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\tø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u0011\u001a\u00020\u0006*\u00060\u000ej\u0002`\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\u0011\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/n0;", "Lc1/v;", "channel", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "predicate", "Lkotlin/Function0;", "onCancellation", "Lkotlinx/coroutines/z1;", "monitorChannelWithException", "(Lkotlinx/coroutines/n0;Lc1/v;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/z1;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "action", "ifChannelException", "(Ljava/lang/Exception;Lkotlin/jvm/functions/Function0;)V", "libnavigation-util_release"}, k = 2, mv = {1, 5, 1})
public final class ThreadControllerKt {

    /* JADX INFO: renamed from: com.mapbox.navigation.utils.internal.ThreadControllerKt$monitorChannelWithException$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.utils.internal.ThreadControllerKt$monitorChannelWithException$2", f = "ThreadController.kt", i = {0, 1}, l = {25, 25}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ v $channel;
        final /* synthetic */ Ref.BooleanRef $isChannelValid;
        final /* synthetic */ Function0<Unit> $onCancellation;
        final /* synthetic */ Function2<T, Continuation<? super Unit>, Object> $predicate;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Ref.BooleanRef booleanRef, Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2, v vVar, Function0<Unit> function0, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$isChannelValid = booleanRef;
            this.$predicate = function2;
            this.$channel = vVar;
            this.$onCancellation = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$isChannelValid, this.$predicate, this.$channel, this.$onCancellation, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Code duplicated, block: B:21:0x003d  */
        /* JADX WARN: Code duplicated, block: B:29:0x0065 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:30:0x0066  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0066 -> B:19:0x0037). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Exception {
            n0 n0Var;
            n0 n0Var2;
            Function2 function2;
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                n0Var = (n0) this.L$0;
            } else if (i7 == 1) {
                function2 = (Function2) this.L$1;
                n0Var2 = (n0) this.L$0;
                try {
                    ResultKt.b(obj);
                } catch (Exception e7) {
                    n0Var = n0Var2;
                    final Ref.BooleanRef booleanRef = this.$isChannelValid;
                    final Function0<Unit> function0 = this.$onCancellation;
                    ThreadControllerKt.ifChannelException(e7, new Function0<Unit>() { // from class: com.mapbox.navigation.utils.internal.ThreadControllerKt.monitorChannelWithException.2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m2302invoke();
                            return Unit.f48771a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m2302invoke() {
                            booleanRef.f49112b = false;
                            function0.invoke();
                        }
                    });
                    if (o0.g(n0Var)) {
                    }
                    return Unit.f48771a;
                }
                this.L$0 = n0Var2;
                this.L$1 = null;
                this.label = 2;
                if (function2.invoke(obj, this) == objC) {
                    return objC;
                }
                n0Var = n0Var2;
            } else {
                if (i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n0Var = (n0) this.L$0;
                try {
                    ResultKt.b(obj);
                } catch (Exception e8) {
                    final Ref.BooleanRef booleanRef2 = this.$isChannelValid;
                    final Function0<Unit> function1 = this.$onCancellation;
                    ThreadControllerKt.ifChannelException(e8, new Function0<Unit>() { // from class: com.mapbox.navigation.utils.internal.ThreadControllerKt.monitorChannelWithException.2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m2302invoke();
                            return Unit.f48771a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m2302invoke() {
                            booleanRef2.f49112b = false;
                            function1.invoke();
                        }
                    });
                }
            }
            if (o0.g(n0Var) || !this.$isChannelValid.f49112b) {
                return Unit.f48771a;
            }
            Function2 function3 = this.$predicate;
            v vVar = this.$channel;
            this.L$0 = n0Var;
            this.L$1 = function3;
            this.label = 1;
            Object objC2 = vVar.C(this);
            if (objC2 == objC) {
                return objC;
            }
            n0 n0Var3 = n0Var;
            function2 = function3;
            obj = objC2;
            n0Var2 = n0Var3;
            this.L$0 = n0Var2;
            this.L$1 = null;
            this.label = 2;
            if (function2.invoke(obj, this) == objC) {
                return objC;
            }
            n0Var = n0Var2;
            if (o0.g(n0Var)) {
            }
            return Unit.f48771a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    public static final void ifChannelException(@NotNull Exception exc, @NotNull Function0<Unit> action) throws Exception {
        Intrinsics.j(exc, "<this>");
        Intrinsics.j(action, "action");
        if (!(exc instanceof CancellationException) && !(exc instanceof o) && !(exc instanceof n)) {
            throw exc;
        }
        action.invoke();
    }

    @NotNull
    public static final <T> z1 monitorChannelWithException(@NotNull n0 n0Var, @NotNull v channel, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> predicate, @NotNull Function0<Unit> onCancellation) {
        Intrinsics.j(n0Var, "<this>");
        Intrinsics.j(channel, "channel");
        Intrinsics.j(predicate, "predicate");
        Intrinsics.j(onCancellation, "onCancellation");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.f49112b = true;
        return l.d(n0Var, null, null, new AnonymousClass2(booleanRef, predicate, channel, onCancellation, null), 3, null);
    }

    public static /* synthetic */ z1 monitorChannelWithException$default(n0 n0Var, v vVar, Function2 function2, Function0 function0, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            function0 = new Function0<Unit>() { // from class: com.mapbox.navigation.utils.internal.ThreadControllerKt.monitorChannelWithException.1
                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m2301invoke() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m2301invoke();
                    return Unit.f48771a;
                }
            };
        }
        return monitorChannelWithException(n0Var, vVar, function2, function0);
    }
}
