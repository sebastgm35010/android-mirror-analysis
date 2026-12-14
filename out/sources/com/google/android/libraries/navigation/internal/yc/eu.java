package com.google.android.libraries.navigation.internal.yc;

import com.huawei.hms.framework.common.ContainerUtils;

/* JADX INFO: loaded from: classes4.dex */
final class eu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f39869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f39870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f39871c;

    public eu(Object obj, Object obj2, Object obj3) {
        this.f39869a = obj;
        this.f39870b = obj2;
        this.f39871c = obj3;
    }

    final IllegalArgumentException a() {
        Object obj = this.f39871c;
        Object obj2 = this.f39870b;
        Object obj3 = this.f39869a;
        return new IllegalArgumentException("Multiple entries with same key: " + String.valueOf(obj3) + ContainerUtils.KEY_VALUE_DELIMITER + String.valueOf(obj2) + " and " + String.valueOf(obj3) + ContainerUtils.KEY_VALUE_DELIMITER + String.valueOf(obj));
    }
}
