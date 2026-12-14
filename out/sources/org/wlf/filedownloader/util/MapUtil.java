package org.wlf.filedownloader.util;

import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class MapUtil {
    public static boolean isEmpty(@Nullable Map<?, ?> map) {
        return map == null || map.isEmpty() || map.size() == 0;
    }
}
