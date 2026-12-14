package com.google.android.libraries.places.internal;

import com.huawei.hms.framework.common.ContainerUtils;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzmf {
    public static final Appendable zza(Appendable appendable, Iterator it, zzmh zzmhVar, String str) throws IOException {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            appendable.append(zzmh.zzh(entry.getKey()));
            appendable.append(ContainerUtils.KEY_VALUE_DELIMITER);
            appendable.append(zzmh.zzh(entry.getValue()));
            while (it.hasNext()) {
                appendable.append(zzmhVar.zza);
                Map.Entry entry2 = (Map.Entry) it.next();
                appendable.append(zzmh.zzh(entry2.getKey()));
                appendable.append(ContainerUtils.KEY_VALUE_DELIMITER);
                appendable.append(zzmh.zzh(entry2.getValue()));
            }
        }
        return appendable;
    }
}
