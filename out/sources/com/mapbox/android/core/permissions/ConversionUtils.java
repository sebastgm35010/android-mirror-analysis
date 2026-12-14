package com.mapbox.android.core.permissions;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class ConversionUtils {

    /* JADX INFO: renamed from: com.mapbox.android.core.permissions.ConversionUtils$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$mapbox$common$location$compat$permissions$PermissionsManager$AccuracyAuthorization;

        static {
            int[] iArr = new int[com.mapbox.common.location.compat.permissions.PermissionsManager.AccuracyAuthorization.values().length];
            $SwitchMap$com$mapbox$common$location$compat$permissions$PermissionsManager$AccuracyAuthorization = iArr;
            try {
                iArr[com.mapbox.common.location.compat.permissions.PermissionsManager.AccuracyAuthorization.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$mapbox$common$location$compat$permissions$PermissionsManager$AccuracyAuthorization[com.mapbox.common.location.compat.permissions.PermissionsManager.AccuracyAuthorization.PRECISE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$mapbox$common$location$compat$permissions$PermissionsManager$AccuracyAuthorization[com.mapbox.common.location.compat.permissions.PermissionsManager.AccuracyAuthorization.APPROXIMATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private ConversionUtils() {
    }

    static com.mapbox.common.location.compat.permissions.PermissionsListener convertToCommonCompactPermissionsListener(@Nullable final PermissionsListener permissionsListener) {
        if (permissionsListener == null) {
            return null;
        }
        return new com.mapbox.common.location.compat.permissions.PermissionsListener() { // from class: com.mapbox.android.core.permissions.ConversionUtils.1
            @Override // com.mapbox.common.location.compat.permissions.PermissionsListener
            public void onExplanationNeeded(List<String> list) {
                permissionsListener.onExplanationNeeded(list);
            }

            @Override // com.mapbox.common.location.compat.permissions.PermissionsListener
            public void onPermissionResult(boolean z6) {
                permissionsListener.onPermissionResult(z6);
            }
        };
    }

    static PermissionsManager.AccuracyAuthorization convertToMMEAccuracyAuthorization(@Nullable com.mapbox.common.location.compat.permissions.PermissionsManager.AccuracyAuthorization accuracyAuthorization) {
        if (accuracyAuthorization == null) {
            return null;
        }
        int i7 = AnonymousClass2.$SwitchMap$com$mapbox$common$location$compat$permissions$PermissionsManager$AccuracyAuthorization[accuracyAuthorization.ordinal()];
        if (i7 == 1) {
            return PermissionsManager.AccuracyAuthorization.NONE;
        }
        if (i7 == 2) {
            return PermissionsManager.AccuracyAuthorization.PRECISE;
        }
        if (i7 != 3) {
            return null;
        }
        return PermissionsManager.AccuracyAuthorization.APPROXIMATE;
    }
}
