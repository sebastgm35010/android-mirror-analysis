package com.mapbox.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.x;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated(message = "This class is going to be removed in the next version of Common SDK")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00032\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/mapbox/common/MmeTelemetryProperties;", "", "()V", "Companion", "State", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MmeTelemetryProperties {

    @NotNull
    private static final String MAPBOX_SHARED_PREFERENCES = "MapboxSharedPreferences";

    @NotNull
    private static final String MAPBOX_SHARED_PREFERENCE_KEY_TELEMETRY_STATE = "mapboxTelemetryState";

    @NotNull
    private static final String MAPBOX_TELEMETRY_PREFERENCES_NAME = "mapboxTelemetryPreferences";

    @NotNull
    private static final String MAPBOX_TELEMETRY_PREFERENCES_VERSION_KEY = "mapboxTelemetryPreferencesVersion";
    private static final int MAPBOX_TELEMETRY_PREFERENCES_VERSION_ONE = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String KEY_META_DATA_ENABLED = "com.mapbox.EnableEvents";

    @NotNull
    private static final String KEY_META_DATA_COM_SERVER = "com.mapbox.ComEventsServer";

    @NotNull
    private static final String KEY_META_DATA_WAKE_UP = "com.mapbox.AdjustWakeUp";

    @NotNull
    private static final String KEY_META_DATA_STAGING_SERVER = "com.mapbox.TestEventsServer";

    @NotNull
    private static final String KEY_META_DATA_STAGING_ACCESS_TOKEN = "com.mapbox.TestEventsAccessToken";

    @NotNull
    private static final String KEY_META_DATA_CN_SERVER = "com.mapbox.CnEventsServer";

    @NotNull
    private static final Set<String> unsupportedProperties = x.h(KEY_META_DATA_ENABLED, KEY_META_DATA_COM_SERVER, KEY_META_DATA_WAKE_UP, KEY_META_DATA_STAGING_SERVER, KEY_META_DATA_STAGING_ACCESS_TOKEN, KEY_META_DATA_CN_SERVER);

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0013H\u0007J\b\u0010\u0014\u001a\u00020\u0015H\u0007J\b\u0010\u0016\u001a\u00020\u0017H\u0007J\b\u0010\u0018\u001a\u00020\u0017H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/mapbox/common/MmeTelemetryProperties$Companion;", "", "()V", "KEY_META_DATA_CN_SERVER", "", "KEY_META_DATA_COM_SERVER", "KEY_META_DATA_ENABLED", "KEY_META_DATA_STAGING_ACCESS_TOKEN", "KEY_META_DATA_STAGING_SERVER", "KEY_META_DATA_WAKE_UP", "MAPBOX_SHARED_PREFERENCES", "MAPBOX_SHARED_PREFERENCE_KEY_TELEMETRY_STATE", "MAPBOX_TELEMETRY_PREFERENCES_NAME", "MAPBOX_TELEMETRY_PREFERENCES_VERSION_KEY", "MAPBOX_TELEMETRY_PREFERENCES_VERSION_ONE", "", "unsupportedProperties", "", "getUnsupported", "", "migrateLegacyProperties", "", "shouldDisableEventsCollection", "", "shouldDisableEventsCollectionPermanently", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: migrateLegacyProperties$lambda-2, reason: not valid java name */
        public static final void m1783migrateLegacyProperties$lambda2(Function1 setTelemetryPreferencesVersion, EventsServiceError eventsServiceError) {
            Intrinsics.j(setTelemetryPreferencesVersion, "$setTelemetryPreferencesVersion");
            if (eventsServiceError != null) {
                Log.error(Intrinsics.s("Failed to disable events collection based on Mapbox Mobile Event legacy settings. Caused by: ", eventsServiceError.getMessage()), "telemetry");
            } else {
                Log.info("Disable events collection based on Mapbox Mobile Event legacy settings", "telemetry");
                setTelemetryPreferencesVersion.invoke(1);
            }
        }

        @JvmStatic
        @NotNull
        public final List<String> getUnsupported() {
            Context context = MapboxSDKCommon.INSTANCE.getContext();
            ArrayList arrayList = new ArrayList();
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle != null) {
                for (String str : bundle.keySet()) {
                    if (MmeTelemetryProperties.unsupportedProperties.contains(str)) {
                        arrayList.add(str);
                    }
                }
            }
            return arrayList;
        }

        @JvmStatic
        public final void migrateLegacyProperties() {
            Context context = MapboxSDKCommon.INSTANCE.getContext();
            final SharedPreferences sharedPreferences = context.getSharedPreferences(MmeTelemetryProperties.MAPBOX_TELEMETRY_PREFERENCES_NAME, 0);
            final Ref.IntRef intRef = new Ref.IntRef();
            int i7 = sharedPreferences.getInt(MmeTelemetryProperties.MAPBOX_TELEMETRY_PREFERENCES_VERSION_KEY, 0);
            intRef.f49117b = i7;
            if (i7 == 0) {
                String string = context.getSharedPreferences(MmeTelemetryProperties.MAPBOX_SHARED_PREFERENCES, 0).getString(MmeTelemetryProperties.MAPBOX_SHARED_PREFERENCE_KEY_TELEMETRY_STATE, State.ENABLED.name());
                final Function1<Integer, Boolean> function1 = new Function1<Integer, Boolean>() { // from class: com.mapbox.common.MmeTelemetryProperties$Companion$migrateLegacyProperties$setTelemetryPreferencesVersion$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return invoke(((Number) obj).intValue());
                    }

                    @NotNull
                    public final Boolean invoke(int i8) {
                        intRef.f49117b = i8;
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putInt("mapboxTelemetryPreferencesVersion", i8);
                        return Boolean.valueOf(editorEdit.commit());
                    }
                };
                if (Intrinsics.e(State.DISABLED.name(), string)) {
                    TelemetryUtils.setEventsCollectionState(false, new TelemetryUtilsResponseCallback() { // from class: com.mapbox.common.m
                        @Override // com.mapbox.common.TelemetryUtilsResponseCallback
                        public final void run(EventsServiceError eventsServiceError) {
                            MmeTelemetryProperties.Companion.m1783migrateLegacyProperties$lambda2(function1, eventsServiceError);
                        }
                    });
                } else {
                    function1.invoke(1);
                }
            }
        }

        @Deprecated(message = "Do not use this method. Legacy MME preferences are now migrated. Please use shouldDisableEventsCollectionPermanently instead.")
        @JvmStatic
        public final boolean shouldDisableEventsCollection() {
            if (shouldDisableEventsCollectionPermanently()) {
                return true;
            }
            return Intrinsics.e(State.DISABLED.name(), MapboxSDKCommon.INSTANCE.getContext().getSharedPreferences(MmeTelemetryProperties.MAPBOX_SHARED_PREFERENCES, 0).getString(MmeTelemetryProperties.MAPBOX_SHARED_PREFERENCE_KEY_TELEMETRY_STATE, State.ENABLED.name()));
        }

        @JvmStatic
        public final boolean shouldDisableEventsCollectionPermanently() {
            Context context = MapboxSDKCommon.INSTANCE.getContext();
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            return (bundle == null || !bundle.keySet().contains(MmeTelemetryProperties.KEY_META_DATA_ENABLED) || bundle.getBoolean(MmeTelemetryProperties.KEY_META_DATA_ENABLED)) ? false : true;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/mapbox/common/MmeTelemetryProperties$State;", "", "(Ljava/lang/String;I)V", "ENABLED", "DISABLED", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    private enum State {
        ENABLED,
        DISABLED
    }

    @JvmStatic
    @NotNull
    public static final List<String> getUnsupported() {
        return INSTANCE.getUnsupported();
    }

    @JvmStatic
    public static final void migrateLegacyProperties() {
        INSTANCE.migrateLegacyProperties();
    }

    @Deprecated(message = "Do not use this method. Legacy MME preferences are now migrated. Please use shouldDisableEventsCollectionPermanently instead.")
    @JvmStatic
    public static final boolean shouldDisableEventsCollection() {
        return INSTANCE.shouldDisableEventsCollection();
    }

    @JvmStatic
    public static final boolean shouldDisableEventsCollectionPermanently() {
        return INSTANCE.shouldDisableEventsCollectionPermanently();
    }
}
