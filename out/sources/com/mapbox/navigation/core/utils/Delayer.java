package com.mapbox.navigation.core.utils;

import com.mapbox.navigation.utils.internal.Time;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.x0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0011\u0010\b\u001a\u00020\tH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\nJ\u0019\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\rJ\u0011\u0010\u000e\u001a\u00020\tH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/core/utils/Delayer;", "", "interval", "", "timeProvider", "Lcom/mapbox/navigation/utils/internal/Time;", "(JLcom/mapbox/navigation/utils/internal/Time;)V", "delayRemaining", "delay", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delayInternal", "millis", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resumeDelay", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Delayer {
    private long delayRemaining;
    private final long interval;

    @NotNull
    private final Time timeProvider;

    /* JADX INFO: renamed from: com.mapbox.navigation.core.utils.Delayer$delayInternal$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.core.utils.Delayer", f = "Delayer.kt", i = {0, 0, 0}, l = {26}, m = "delayInternal", n = {"this", "millis", "startMillis"}, s = {"L$0", "J$0", "J$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Delayer.this.delayInternal(0L, this);
        }
    }

    public Delayer(long j7, @NotNull Time timeProvider) {
        Intrinsics.j(timeProvider, "timeProvider");
        this.interval = j7;
        this.timeProvider = timeProvider;
        this.delayRemaining = j7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object delayInternal(long j7, Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        long jMillis;
        Delayer delayer;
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
        Object obj = anonymousClass1.result;
        Object objC = a.c();
        int i8 = anonymousClass1.label;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j8 = anonymousClass1.J$1;
            long j9 = anonymousClass1.J$0;
            delayer = (Delayer) anonymousClass1.L$0;
            try {
                ResultKt.b(obj);
                jMillis = j8;
                j7 = j9;
                delayer.delayRemaining = j7 - (delayer.timeProvider.millis() - jMillis);
                return Unit.f48771a;
            } catch (Throwable th) {
                th = th;
                jMillis = j8;
                j7 = j9;
                delayer.delayRemaining = j7 - (delayer.timeProvider.millis() - jMillis);
                throw th;
            }
        }
        ResultKt.b(obj);
        jMillis = this.timeProvider.millis();
        try {
            anonymousClass1.L$0 = this;
            anonymousClass1.J$0 = j7;
            anonymousClass1.J$1 = jMillis;
            anonymousClass1.label = 1;
            if (x0.a(j7, anonymousClass1) == objC) {
                return objC;
            }
            delayer = this;
            delayer.delayRemaining = j7 - (delayer.timeProvider.millis() - jMillis);
            return Unit.f48771a;
        } catch (Throwable th2) {
            th = th2;
            delayer = this;
            delayer.delayRemaining = j7 - (delayer.timeProvider.millis() - jMillis);
            throw th;
        }
    }

    @Nullable
    public final Object delay(@NotNull Continuation<? super Unit> continuation) throws Throwable {
        long j7 = this.interval;
        this.delayRemaining = j7;
        Object objDelayInternal = delayInternal(j7, continuation);
        return objDelayInternal == a.c() ? objDelayInternal : Unit.f48771a;
    }

    @Nullable
    public final Object resumeDelay(@NotNull Continuation<? super Unit> continuation) throws Throwable {
        Object objDelayInternal = delayInternal(this.delayRemaining, continuation);
        return objDelayInternal == a.c() ? objDelayInternal : Unit.f48771a;
    }
}
