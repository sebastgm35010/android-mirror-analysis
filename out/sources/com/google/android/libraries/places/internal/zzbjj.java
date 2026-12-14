package com.google.android.libraries.places.internal;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbjj {
    private final ArrayList zza = new ArrayList();

    public final String toString() {
        return this.zza.toString();
    }

    public final zzbjj zza(@Nullable Object obj) {
        this.zza.add(obj.toString());
        return this;
    }

    public final zzbjj zzb(String str, @Nullable Object obj) {
        this.zza.add(str + ContainerUtils.KEY_VALUE_DELIMITER + String.valueOf(obj));
        return this;
    }
}
