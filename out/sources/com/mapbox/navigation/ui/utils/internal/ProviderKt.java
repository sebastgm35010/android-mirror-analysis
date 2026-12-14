package com.mapbox.navigation.ui.utils.internal;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a4\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0086\u0002¢\u0006\u0002\u0010\u0007\u001a\u001e\u0010\b\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002H\u0086\u0002¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"getValue", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/mapbox/navigation/ui/utils/internal/Provider;", "thisRef", "", "property", "Lkotlin/reflect/KProperty;", "(Lcom/mapbox/navigation/ui/utils/internal/Provider;Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Object;", "invoke", "(Lcom/mapbox/navigation/ui/utils/internal/Provider;)Ljava/lang/Object;", "libnavui-util_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ProviderKt {
    public static final <T> T getValue(@NotNull Provider<T> provider, @Nullable Object obj, @NotNull KProperty<?> property) {
        Intrinsics.j(provider, "<this>");
        Intrinsics.j(property, "property");
        return provider.get();
    }

    public static final <T> T invoke(@NotNull Provider<T> provider) {
        Intrinsics.j(provider, "<this>");
        return provider.get();
    }
}
