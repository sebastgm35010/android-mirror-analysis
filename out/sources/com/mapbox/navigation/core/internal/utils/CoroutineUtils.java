package com.mapbox.navigation.core.internal.utils;

import androidx.exifinterface.media.ExifInterface;
import com.mapbox.api.geocoding.v6.models.V6FeatureType;
import com.spotify.android.appremote.api.ContentApi;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d2;
import kotlinx.coroutines.d3;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.x2;
import kotlinx.coroutines.z1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJV\u0010\u0014\u001a\u00028\u0000\"\b\b\u0000\u0010\f*\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00028\u00002'\u0010\u0013\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010¢\u0006\u0002\b\u0012H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"}, d2 = {"Lcom/mapbox/navigation/core/internal/utils/CoroutineUtils;", "", "Lkotlinx/coroutines/z1;", "parentJob", "Lkotlin/coroutines/CoroutineContext;", "additionalContext", "Lkotlinx/coroutines/n0;", "createScope", "(Lkotlinx/coroutines/z1;Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/n0;", "parentScope", "createChildScope", "(Lkotlinx/coroutines/n0;)Lkotlinx/coroutines/n0;", ExifInterface.GPS_DIRECTION_TRUE, "", "timeMillis", ContentApi.ContentType.DEFAULT, "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", V6FeatureType.BLOCK, "withTimeoutOrDefault", "(JLjava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<init>", "()V", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1})
public final class CoroutineUtils {

    @NotNull
    public static final CoroutineUtils INSTANCE = new CoroutineUtils();

    /* JADX INFO: renamed from: com.mapbox.navigation.core.internal.utils.CoroutineUtils$withTimeoutOrDefault$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.mapbox.navigation.core.internal.utils.CoroutineUtils", f = "CoroutineUtils.kt", i = {0}, l = {30}, m = "withTimeoutOrDefault", n = {ContentApi.ContentType.DEFAULT}, s = {"L$0"})
    static final class AnonymousClass1<T> extends ContinuationImpl {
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
            return CoroutineUtils.this.withTimeoutOrDefault(0L, null, null, this);
        }
    }

    private CoroutineUtils() {
    }

    @NotNull
    public final n0 createChildScope(@NotNull n0 parentScope) {
        Intrinsics.j(parentScope, "parentScope");
        return o0.a(x2.a(d2.k(parentScope.getCoroutineContext())).plus(parentScope.getCoroutineContext().minusKey(z1.f53241e0)));
    }

    @NotNull
    public final n0 createScope(@NotNull z1 parentJob, @NotNull CoroutineContext additionalContext) {
        Intrinsics.j(parentJob, "parentJob");
        Intrinsics.j(additionalContext, "additionalContext");
        return o0.a(x2.a(parentJob).plus(additionalContext));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final <T> Object withTimeoutOrDefault(long j7, @NotNull T t6, @NotNull Function2<? super n0, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) throws Throwable {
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
        Object objC = anonymousClass1.result;
        Object objC2 = a.c();
        int i8 = anonymousClass1.label;
        if (i8 == 0) {
            ResultKt.b(objC);
            anonymousClass1.L$0 = t6;
            anonymousClass1.label = 1;
            objC = d3.c(j7, function2, anonymousClass1);
            if (objC == objC2) {
                return objC2;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            t6 = (T) anonymousClass1.L$0;
            ResultKt.b(objC);
        }
        return objC == null ? t6 : objC;
    }
}
