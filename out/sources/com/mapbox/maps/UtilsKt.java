package com.mapbox.maps;

import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a<\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00010\u0005¢\u0006\u0002\b\u0006H\u0000¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {NotificationCompat.CATEGORY_CALL, "R", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/lang/ref/WeakReference;", "method", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/ref/WeakReference;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "sdk_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class UtilsKt {
    public static final <T, R> R call(@NotNull WeakReference<T> weakReference, @NotNull Function1<? super T, ? extends R> method) {
        Intrinsics.j(weakReference, "<this>");
        Intrinsics.j(method, "method");
        T t6 = weakReference.get();
        if (t6 != null) {
            return (R) method.invoke(t6);
        }
        throw new IllegalStateException();
    }
}
