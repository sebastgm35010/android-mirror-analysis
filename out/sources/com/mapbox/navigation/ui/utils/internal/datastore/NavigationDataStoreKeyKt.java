package com.mapbox.navigation.ui.utils.internal.datastore;

import androidx.datastore.preferences.core.PreferencesKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0002¨\u0006\u0006"}, d2 = {"booleanDataStoreKey", "Lcom/mapbox/navigation/ui/utils/internal/datastore/NavigationDataStoreKey;", "", "name", "", "defaultValue", "libnavui-util_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class NavigationDataStoreKeyKt {
    @NotNull
    public static final NavigationDataStoreKey<Boolean> booleanDataStoreKey(@NotNull String name, boolean z6) {
        Intrinsics.j(name, "name");
        return new NavigationDataStoreKey<>(PreferencesKeys.booleanKey(name), Boolean.valueOf(z6));
    }
}
