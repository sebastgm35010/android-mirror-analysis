package com.mapbox.common.location.compat.permissions;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface PermissionsListener {
    void onExplanationNeeded(List<String> list);

    void onPermissionResult(boolean z6);
}
