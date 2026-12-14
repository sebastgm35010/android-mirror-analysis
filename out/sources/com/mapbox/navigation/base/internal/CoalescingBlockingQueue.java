package com.mapbox.navigation.base.internal;

import com.mapbox.api.geocoding.v6.models.V6FeatureType;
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
import kotlinx.coroutines.l;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.sync.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/mapbox/navigation/base/internal/CoalescingBlockingQueue;", "", "", "startExecuting", "()V", "Lcom/mapbox/navigation/base/internal/CoalescingBlockingQueue$Item;", "item", "addJob", "(Lcom/mapbox/navigation/base/internal/CoalescingBlockingQueue$Item;)V", "Lkotlinx/coroutines/n0;", "scope", "Lkotlinx/coroutines/n0;", "Lkotlinx/coroutines/sync/b;", "mutex", "Lkotlinx/coroutines/sync/b;", "currentItem", "Lcom/mapbox/navigation/base/internal/CoalescingBlockingQueue$Item;", "<init>", "(Lkotlinx/coroutines/n0;Lkotlinx/coroutines/sync/b;)V", "Item", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1})
public final class CoalescingBlockingQueue {

    @Nullable
    private Item currentItem;

    @NotNull
    private final b mutex;

    @NotNull
    private final n0 scope;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0006J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/mapbox/navigation/base/internal/CoalescingBlockingQueue$Item;", "", V6FeatureType.BLOCK, "Lkotlin/Function0;", "", "cancellation", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getBlock", "()Lkotlin/jvm/functions/Function0;", "getCancellation", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class Item {

        @NotNull
        private final Function0<Unit> block;

        @NotNull
        private final Function0<Unit> cancellation;

        public Item(@NotNull Function0<Unit> block, @NotNull Function0<Unit> cancellation) {
            Intrinsics.j(block, "block");
            Intrinsics.j(cancellation, "cancellation");
            this.block = block;
            this.cancellation = cancellation;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Item copy$default(Item item, Function0 function0, Function0 function1, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                function0 = item.block;
            }
            if ((i7 & 2) != 0) {
                function1 = item.cancellation;
            }
            return item.copy(function0, function1);
        }

        @NotNull
        public final Function0<Unit> component1() {
            return this.block;
        }

        @NotNull
        public final Function0<Unit> component2() {
            return this.cancellation;
        }

        @NotNull
        public final Item copy(@NotNull Function0<Unit> block, @NotNull Function0<Unit> cancellation) {
            Intrinsics.j(block, "block");
            Intrinsics.j(cancellation, "cancellation");
            return new Item(block, cancellation);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.e(this.block, item.block) && Intrinsics.e(this.cancellation, item.cancellation);
        }

        @NotNull
        public final Function0<Unit> getBlock() {
            return this.block;
        }

        @NotNull
        public final Function0<Unit> getCancellation() {
            return this.cancellation;
        }

        public int hashCode() {
            return (this.block.hashCode() * 31) + this.cancellation.hashCode();
        }

        @NotNull
        public String toString() {
            return "Item(block=" + this.block + ", cancellation=" + this.cancellation + ')';
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.base.internal.CoalescingBlockingQueue$startExecuting$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "com.mapbox.navigation.base.internal.CoalescingBlockingQueue$startExecuting$1", f = "CoalescingBlockingQueue.kt", i = {0}, l = {52}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CoalescingBlockingQueue.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            b bVar;
            CoalescingBlockingQueue coalescingBlockingQueue;
            Object objC = a.c();
            int i7 = this.label;
            if (i7 == 0) {
                ResultKt.b(obj);
                bVar = CoalescingBlockingQueue.this.mutex;
                CoalescingBlockingQueue coalescingBlockingQueue2 = CoalescingBlockingQueue.this;
                this.L$0 = bVar;
                this.L$1 = coalescingBlockingQueue2;
                this.label = 1;
                if (bVar.b(null, this) == objC) {
                    return objC;
                }
                coalescingBlockingQueue = coalescingBlockingQueue2;
            } else {
                if (i7 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coalescingBlockingQueue = (CoalescingBlockingQueue) this.L$1;
                bVar = (b) this.L$0;
                ResultKt.b(obj);
            }
            try {
                Item item = coalescingBlockingQueue.currentItem;
                coalescingBlockingQueue.currentItem = null;
                if (item != null) {
                    item.getBlock().invoke();
                }
                Unit unit = Unit.f48771a;
                return Unit.f48771a;
            } finally {
                bVar.c(null);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull n0 n0Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f48771a);
        }
    }

    public CoalescingBlockingQueue(@NotNull n0 scope, @NotNull b mutex) {
        Intrinsics.j(scope, "scope");
        Intrinsics.j(mutex, "mutex");
        this.scope = scope;
        this.mutex = mutex;
    }

    private final void startExecuting() {
        l.d(this.scope, null, null, new AnonymousClass1(null), 3, null);
    }

    public final void addJob(@NotNull Item item) {
        Intrinsics.j(item, "item");
        Item item2 = this.currentItem;
        if (item2 != null) {
            item2.getCancellation().invoke();
        }
        this.currentItem = item;
        startExecuting();
    }
}
