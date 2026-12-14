package com.mapbox.navigation.ui.base.formatter;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bæ\u0080\u0001\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0000*\u0006\b\u0001\u0010\u0002 \u00012\u00020\u0003J\u0015\u0010\u0004\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/ui/base/formatter/ValueFormatter;", ExifInterface.GPS_DIRECTION_TRUE, "R", "", "format", "update", "(Ljava/lang/Object;)Ljava/lang/Object;", "libnavui-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface ValueFormatter<T, R> {
    R format(T update);
}
