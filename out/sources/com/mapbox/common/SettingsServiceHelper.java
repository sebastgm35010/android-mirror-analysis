package com.mapbox.common;

import android.content.SharedPreferences;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/mapbox/common/SettingsServiceHelper;", "", "()V", "Companion", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SettingsServiceHelper {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String MAPBOX_PREFERENCES_NAME = "mapbox_settings";
    private static final SharedPreferences preferences = MapboxSDKCommon.INSTANCE.getContext().getSharedPreferences(MAPBOX_PREFERENCES_NAME, 0);

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\nJ\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0004H\u0007J\u001c\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000e2\u0006\u0010\f\u001a\u00020\u0004H\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u0004H\u0007J,\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00120\u000e2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/mapbox/common/SettingsServiceHelper$Companion;", "", "()V", "MAPBOX_PREFERENCES_NAME", "", "preferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "clear", "", "clear$common_release", "erase", "key", "get", "Lcom/mapbox/bindgen/Expected;", "has", "", "set", "", EasyDriveProp.VALUE, "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void clear$common_release() {
            SharedPreferences.Editor editorEdit = SettingsServiceHelper.preferences.edit();
            editorEdit.clear();
            editorEdit.apply();
        }

        @JvmStatic
        public final void erase(@NotNull String key) {
            Intrinsics.j(key, "key");
            SharedPreferences.Editor editorEdit = SettingsServiceHelper.preferences.edit();
            editorEdit.remove(key);
            editorEdit.apply();
        }

        @JvmStatic
        @NotNull
        public final Expected<String, String> get(@NotNull String key) {
            Intrinsics.j(key, "key");
            try {
                String string = SettingsServiceHelper.preferences.getString(key, null);
                Expected<String, String> expectedCreateValue = string != null ? ExpectedFactory.createValue(string) : null;
                if (expectedCreateValue != null) {
                    return expectedCreateValue;
                }
                Expected<String, String> expectedCreateError = ExpectedFactory.createError("Key is not found");
                Intrinsics.i(expectedCreateError, "createError(\"Key is not found\")");
                return expectedCreateError;
            } catch (ClassCastException e7) {
                String str = "Unable to get a value for " + key + ": " + ((Object) e7.getMessage());
                Log.error(str, "settings");
                Expected<String, String> expectedCreateError2 = ExpectedFactory.createError(str);
                Intrinsics.i(expectedCreateError2, "createError(errorMessage)");
                return expectedCreateError2;
            }
        }

        @JvmStatic
        public final boolean has(@NotNull String key) {
            Intrinsics.j(key, "key");
            return SettingsServiceHelper.preferences.contains(key);
        }

        @JvmStatic
        @NotNull
        public final Expected<String, List<String>> set(@NotNull String key, @NotNull String value) {
            Intrinsics.j(key, "key");
            Intrinsics.j(value, "value");
            Expected<String, String> expected = get(key);
            if (expected.isError() && !Intrinsics.e(expected.getError(), "Key is not found")) {
                String error = expected.getError();
                Intrinsics.g(error);
                Expected<String, List<String>> expectedCreateError = ExpectedFactory.createError(error);
                Intrinsics.i(expectedCreateError, "createError(existingValue.error!!)");
                return expectedCreateError;
            }
            if (expected.isValue() && Intrinsics.e(expected.getValue(), value)) {
                Expected<String, List<String>> expectedCreateValue = ExpectedFactory.createValue(kotlin.collections.e.e(value));
                Intrinsics.i(expectedCreateValue, "createValue(listOf(value))");
                return expectedCreateValue;
            }
            String value2 = expected.isValue() ? expected.getValue() : null;
            SharedPreferences.Editor editorEdit = SettingsServiceHelper.preferences.edit();
            editorEdit.putString(key, value);
            editorEdit.apply();
            Expected<String, List<String>> expectedCreateValue2 = ExpectedFactory.createValue(kotlin.collections.e.e(value2));
            Intrinsics.i(expectedCreateValue2, "createValue(listOf(oldValue))");
            return expectedCreateValue2;
        }

        private Companion() {
        }
    }

    @JvmStatic
    public static final void erase(@NotNull String str) {
        INSTANCE.erase(str);
    }

    @JvmStatic
    @NotNull
    public static final Expected<String, String> get(@NotNull String str) {
        return INSTANCE.get(str);
    }

    @JvmStatic
    public static final boolean has(@NotNull String str) {
        return INSTANCE.has(str);
    }

    @JvmStatic
    @NotNull
    public static final Expected<String, List<String>> set(@NotNull String str, @NotNull String str2) {
        return INSTANCE.set(str, str2);
    }
}
