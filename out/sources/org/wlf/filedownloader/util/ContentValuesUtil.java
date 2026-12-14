package org.wlf.filedownloader.util;

import android.content.ContentValues;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class ContentValuesUtil {
    public static boolean isEmpty(@Nullable ContentValues contentValues) {
        return contentValues == null || contentValues.size() == 0;
    }
}
