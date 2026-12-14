package com.mapbox.android.core.permissions;

/* JADX INFO: loaded from: classes5.dex */
class CommonCompatPermissionsManagerProvider {
    private CommonCompatPermissionsManagerProvider() {
    }

    static com.mapbox.common.location.compat.permissions.PermissionsManager create(com.mapbox.common.location.compat.permissions.PermissionsListener permissionsListener) {
        return new com.mapbox.common.location.compat.permissions.PermissionsManager(permissionsListener);
    }
}
