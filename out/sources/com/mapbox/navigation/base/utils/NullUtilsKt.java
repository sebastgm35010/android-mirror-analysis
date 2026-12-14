package com.mapbox.navigation.base.utils;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a=\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00012\b\u0010\u0003\u001a\u0004\u0018\u0001H\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00010\u0005H\u0080\bø\u0001\u0000¢\u0006\u0002\u0010\u0006\u001aS\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0007\"\u0004\b\u0002\u0010\u00012\b\u0010\u0003\u001a\u0004\u0018\u0001H\u00022\b\u0010\b\u001a\u0004\u0018\u0001H\u00072\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u0002H\u00010\tH\u0080\bø\u0001\u0000¢\u0006\u0002\u0010\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000b"}, d2 = {"ifNonNull", ExifInterface.GPS_DIRECTION_TRUE, "R1", "r1", "func", "Lkotlin/Function1;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "R2", "r2", "Lkotlin/Function2;", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "libnavigation-base_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class NullUtilsKt {
    @Nullable
    public static final <R1, T> T ifNonNull(@Nullable R1 r6, @NotNull Function1<? super R1, ? extends T> func) {
        Intrinsics.j(func, "func");
        if (r6 != null) {
            return (T) func.invoke(r6);
        }
        return null;
    }

    @Nullable
    public static final <R1, R2, T> T ifNonNull(@Nullable R1 r6, @Nullable R2 r7, @NotNull Function2<? super R1, ? super R2, ? extends T> func) {
        Intrinsics.j(func, "func");
        if (r6 == null || r7 == null) {
            return null;
        }
        return (T) func.invoke(r6, r7);
    }
}
