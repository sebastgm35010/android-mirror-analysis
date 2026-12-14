package com.google.android.libraries.navigation.internal.kz;

import androidx.annotation.Nullable;
import com.huawei.hms.framework.common.ContainerUtils;
import com.mapbox.search.result.SearchAddress;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f28142a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f28143b;

    public ay(Object obj) {
        this.f28143b = obj;
    }

    public final void a(String str, @Nullable Object obj) {
        this.f28142a.add(str + ContainerUtils.KEY_VALUE_DELIMITER + String.valueOf(obj));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(100);
        sb.append(this.f28143b.getClass().getSimpleName());
        sb.append('{');
        int size = this.f28142a.size();
        for (int i7 = 0; i7 < size; i7++) {
            sb.append((String) this.f28142a.get(i7));
            if (i7 < size - 1) {
                sb.append(SearchAddress.SEPARATOR);
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
