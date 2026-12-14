package org.wlf.filedownloader.util;

import androidx.annotation.Nullable;
import java.util.Collection;

/* JADX INFO: loaded from: classes8.dex */
public class CollectionUtil {
    public static boolean isEmpty(@Nullable Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }
}
