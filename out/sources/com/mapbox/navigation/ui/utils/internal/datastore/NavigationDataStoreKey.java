package com.mapbox.navigation.ui.utils.internal.datastore;

import androidx.datastore.preferences.core.Preferences;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0002\u0010\u0006R\u0013\u0010\u0005\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/mapbox/navigation/ui/utils/internal/datastore/NavigationDataStoreKey;", ExifInterface.GPS_DIRECTION_TRUE, "", "preferenceKey", "Landroidx/datastore/preferences/core/Preferences$Key;", "defaultValue", "(Landroidx/datastore/preferences/core/Preferences$Key;Ljava/lang/Object;)V", "getDefaultValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getPreferenceKey", "()Landroidx/datastore/preferences/core/Preferences$Key;", "libnavui-util_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NavigationDataStoreKey<T> {
    private final T defaultValue;

    @NotNull
    private final Preferences.Key<T> preferenceKey;

    public NavigationDataStoreKey(@NotNull Preferences.Key<T> preferenceKey, T t6) {
        Intrinsics.j(preferenceKey, "preferenceKey");
        this.preferenceKey = preferenceKey;
        this.defaultValue = t6;
    }

    public final T getDefaultValue() {
        return this.defaultValue;
    }

    @NotNull
    public final Preferences.Key<T> getPreferenceKey() {
        return this.preferenceKey;
    }
}
