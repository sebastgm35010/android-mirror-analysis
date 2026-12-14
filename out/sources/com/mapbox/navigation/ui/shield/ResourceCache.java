package com.mapbox.navigation.ui.shield;

import android.util.LruCache;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p;
import kotlinx.coroutines.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b \u0018\u0000 \u0017*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u0001\u0017B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J%\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00028\u00010\r2\u0006\u0010\u0012\u001a\u00028\u0000H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0013J\b\u0010\u0014\u001a\u00020\u0015H\u0002J%\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00028\u00010\r2\u0006\u0010\u0012\u001a\u00028\u0000H¤@ø\u0001\u0000¢\u0006\u0002\u0010\u0013R\u001a\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00028\u00010\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"}, d2 = {"Lcom/mapbox/navigation/ui/shield/ResourceCache;", "Argument", "Value", "", "cacheSize", "", "(I)V", "awaitingCallbacks", "", "Lkotlin/Function0;", "", "cache", "Landroid/util/LruCache;", "Lcom/mapbox/bindgen/Expected;", "", "ongoingRequest", "", "getOrRequest", "argument", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invalidate", "", "obtainResource", "Companion", "libnavui-shield_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class ResourceCache<Argument, Value> {

    @NotNull
    public static final String CANCELED_MESSAGE = "canceled";

    @NotNull
    private final LruCache<Argument, Expected<String, Value>> cache;

    @NotNull
    private final Set<Argument> ongoingRequest = new LinkedHashSet();

    @NotNull
    private final List<Function0<Boolean>> awaitingCallbacks = new ArrayList();

    /* JADX INFO: renamed from: com.mapbox.navigation.ui.shield.ResourceCache$getOrRequest$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.ui.shield.ResourceCache", f = "ShieldsCache.kt", i = {0, 0, 0, 1, 1}, l = {250, 76}, m = "getOrRequest", n = {"argument", "$this$getOrRequest_u24lambda_u2d2", "$completion$iv", "argument", "$this$getOrRequest_u24lambda_u2d2"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ ResourceCache<Argument, Value> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ResourceCache<Argument, Value> resourceCache, Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
            this.this$0 = resourceCache;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.getOrRequest(null, this);
        }
    }

    public ResourceCache(int i7) {
        this.cache = new LruCache<>(i7);
    }

    private final void invalidate() {
        Iterator<Function0<Boolean>> it = this.awaitingCallbacks.iterator();
        while (it.hasNext()) {
            if (((Boolean) it.next().invoke()).booleanValue()) {
                it.remove();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getOrRequest(final Argument argument, @NotNull Continuation<? super Expected<String, Value>> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Object obj;
        ResourceCache resourceCache;
        Value value;
        Expected<String, Value> expectedCreateError;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i7 = anonymousClass1.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i7 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(this, continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(this, continuation);
        }
        Object objObtainResource = anonymousClass1.result;
        Object objC = kotlin.coroutines.intrinsics.a.c();
        int i8 = anonymousClass1.label;
        if (i8 == 0) {
            ResultKt.b(objObtainResource);
            Expected<String, Value> expected = this.cache.get(argument);
            Expected expectedCreateValue = null;
            if (expected != null && (value = expected.getValue()) != null) {
                expectedCreateValue = ExpectedFactory.createValue(value);
            }
            if (expectedCreateValue != null) {
                return expectedCreateValue;
            }
            if (this.ongoingRequest.contains(argument)) {
                anonymousClass1.L$0 = argument;
                anonymousClass1.L$1 = this;
                anonymousClass1.L$2 = anonymousClass1;
                anonymousClass1.label = 1;
                final q qVar = new q(IntrinsicsKt__IntrinsicsJvmKt.b(anonymousClass1), 1);
                qVar.z();
                final Function0<Boolean> function0 = new Function0<Boolean>(this) { // from class: com.mapbox.navigation.ui.shield.ResourceCache$getOrRequest$3$1$callback$1
                    final /* synthetic */ ResourceCache<Argument, Value> $this_run;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                        this.$this_run = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final Boolean invoke() {
                        Boolean bool;
                        Object obj2 = ((ResourceCache) this.$this_run).cache.get(argument);
                        p pVar = qVar;
                        if (obj2 != null) {
                            Expected expected2 = (Expected) obj2;
                            if (!pVar.isCancelled()) {
                                pVar.resumeWith(Result.b(expected2));
                            }
                            bool = Boolean.TRUE;
                        } else {
                            bool = null;
                        }
                        return Boolean.valueOf(bool == null ? false : bool.booleanValue());
                    }
                };
                if (!((Boolean) function0.invoke()).booleanValue()) {
                    this.awaitingCallbacks.add(function0);
                    qVar.w(new Function1<Throwable, Unit>(this) { // from class: com.mapbox.navigation.ui.shield.ResourceCache$getOrRequest$3$1$1
                        final /* synthetic */ ResourceCache<Argument, Value> $this_run;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                            this.$this_run = this;
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            invoke((Throwable) obj2);
                            return Unit.f48771a;
                        }

                        public final void invoke(@Nullable Throwable th) {
                            ((ResourceCache) this.$this_run).awaitingCallbacks.remove(function0);
                        }
                    });
                }
                objObtainResource = qVar.u();
                if (objObtainResource == kotlin.coroutines.intrinsics.a.c()) {
                    DebugProbesKt.c(anonymousClass1);
                }
                if (objObtainResource == objC) {
                    return objC;
                }
                expectedCreateError = (Expected) objObtainResource;
            } else {
                try {
                    this.ongoingRequest.add(argument);
                    anonymousClass1.L$0 = argument;
                    anonymousClass1.L$1 = this;
                    anonymousClass1.label = 2;
                    objObtainResource = obtainResource(argument, anonymousClass1);
                    if (objObtainResource == objC) {
                        return objC;
                    }
                    obj = argument;
                    resourceCache = this;
                    expectedCreateError = (Expected) objObtainResource;
                    resourceCache.cache.put((Argument) obj, expectedCreateError);
                    resourceCache.ongoingRequest.remove(obj);
                    resourceCache.invalidate();
                } catch (CancellationException unused) {
                    obj = argument;
                    resourceCache = this;
                    resourceCache.ongoingRequest.remove(obj);
                    expectedCreateError = ExpectedFactory.createError("canceled");
                    Intrinsics.i(expectedCreateError, "createError<String, Value>(CANCELED_MESSAGE)");
                    resourceCache.cache.put((Argument) obj, expectedCreateError);
                    resourceCache.invalidate();
                }
            }
        } else if (i8 == 1) {
            ResultKt.b(objObtainResource);
            expectedCreateError = (Expected) objObtainResource;
        } else {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            resourceCache = (ResourceCache) anonymousClass1.L$1;
            obj = anonymousClass1.L$0;
            try {
                ResultKt.b(objObtainResource);
                resourceCache = resourceCache;
                expectedCreateError = (Expected) objObtainResource;
                resourceCache.cache.put((Argument) obj, expectedCreateError);
                resourceCache.ongoingRequest.remove(obj);
                resourceCache.invalidate();
            } catch (CancellationException unused2) {
                resourceCache.ongoingRequest.remove(obj);
                expectedCreateError = ExpectedFactory.createError("canceled");
                Intrinsics.i(expectedCreateError, "createError<String, Value>(CANCELED_MESSAGE)");
                resourceCache.cache.put((Argument) obj, expectedCreateError);
                resourceCache.invalidate();
            }
        }
        return expectedCreateError;
    }

    @Nullable
    protected abstract Object obtainResource(Argument argument, @NotNull Continuation<? super Expected<String, Value>> continuation);
}
