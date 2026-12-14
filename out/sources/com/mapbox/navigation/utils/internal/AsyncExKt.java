package com.mapbox.navigation.utils.internal;

import androidx.exifinterface.media.ExifInterface;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.k;
import kotlinx.coroutines.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aE\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "", "Lkotlin/Function1;", "f", "Lkotlinx/coroutines/n0;", "scope", "parallelMap", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlinx/coroutines/n0;)Ljava/util/List;", "libnavigation-util_release"}, k = 2, mv = {1, 5, 1})
public final class AsyncExKt {

    /* JADX INFO: Add missing generic type declarations: [B] */
    /* JADX INFO: renamed from: com.mapbox.navigation.utils.internal.AsyncExKt$parallelMap$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/util/List;"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.utils.internal.AsyncExKt$parallelMap$1", f = "AsyncEx.kt", i = {0}, l = {16}, m = "invokeSuspend", n = {"destination$iv$iv"}, s = {"L$0"})
    static final class AnonymousClass1<B> extends SuspendLambda implements Function2<n0, Continuation<? super List<? extends B>>, Object> {
        final /* synthetic */ Function1<A, B> $f;
        final /* synthetic */ n0 $scope;
        final /* synthetic */ List<A> $this_parallelMap;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(List<? extends A> list, n0 n0Var, Function1<? super A, ? extends B> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_parallelMap = list;
            this.$scope = n0Var;
            this.$f = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_parallelMap, this.$scope, this.$f, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0071  */
        /* JADX WARN: Code duplicated, block: B:17:0x0085 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:18:0x0086  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0086 -> B:19:0x0087). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.c()
                int r1 = r12.label
                r2 = 1
                if (r1 == 0) goto L23
                if (r1 != r2) goto L1b
                java.lang.Object r1 = r12.L$2
                java.util.Collection r1 = (java.util.Collection) r1
                java.lang.Object r3 = r12.L$1
                java.util.Iterator r3 = (java.util.Iterator) r3
                java.lang.Object r4 = r12.L$0
                java.util.Collection r4 = (java.util.Collection) r4
                kotlin.ResultKt.b(r13)
                goto L87
            L1b:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L23:
                kotlin.ResultKt.b(r13)
                java.util.List<A> r13 = r12.$this_parallelMap
                java.lang.Iterable r13 = (java.lang.Iterable) r13
                kotlinx.coroutines.n0 r1 = r12.$scope
                kotlin.jvm.functions.Function1<A, B> r9 = r12.$f
                java.util.ArrayList r10 = new java.util.ArrayList
                r11 = 10
                int r3 = kotlin.collections.CollectionsKt.v(r13, r11)
                r10.<init>(r3)
                java.util.Iterator r13 = r13.iterator()
            L3d:
                boolean r3 = r13.hasNext()
                if (r3 == 0) goto L5c
                java.lang.Object r3 = r13.next()
                kotlinx.coroutines.j0 r4 = kotlinx.coroutines.d1.a()
                com.mapbox.navigation.utils.internal.AsyncExKt$parallelMap$1$1$1 r6 = new com.mapbox.navigation.utils.internal.AsyncExKt$parallelMap$1$1$1
                r5 = 0
                r6.<init>(r9, r3, r5)
                r7 = 2
                r8 = 0
                r3 = r1
                kotlinx.coroutines.u0 r3 = kotlinx.coroutines.j.b(r3, r4, r5, r6, r7, r8)
                r10.add(r3)
                goto L3d
            L5c:
                java.util.ArrayList r13 = new java.util.ArrayList
                int r1 = kotlin.collections.CollectionsKt.v(r10, r11)
                r13.<init>(r1)
                java.util.Iterator r1 = r10.iterator()
                r3 = r1
                r1 = r13
            L6b:
                boolean r13 = r3.hasNext()
                if (r13 == 0) goto L8c
                java.lang.Object r13 = r3.next()
                kotlinx.coroutines.u0 r13 = (kotlinx.coroutines.u0) r13
                r12.L$0 = r1
                r12.L$1 = r3
                r12.L$2 = r1
                r12.label = r2
                java.lang.Object r13 = r13.c(r12)
                if (r13 != r0) goto L86
                return r0
            L86:
                r4 = r1
            L87:
                r1.add(r13)
                r1 = r4
                goto L6b
            L8c:
                java.util.List r1 = (java.util.List) r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mapbox.navigation.utils.internal.AsyncExKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super List<? extends B>> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    @NotNull
    public static final <A, B> List<B> parallelMap(@NotNull List<? extends A> list, @NotNull Function1<? super A, ? extends B> f7, @NotNull n0 scope) {
        Intrinsics.j(list, "<this>");
        Intrinsics.j(f7, "f");
        Intrinsics.j(scope, "scope");
        return (List) k.b(null, new AnonymousClass1(list, scope, f7, null), 1, null);
    }
}
