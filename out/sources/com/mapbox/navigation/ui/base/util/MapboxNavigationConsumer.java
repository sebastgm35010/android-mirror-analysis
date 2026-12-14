package com.mapbox.navigation.ui.base.util;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import net.easyconn.carman.common.stats.EasyDriveProp;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/ui/base/util/MapboxNavigationConsumer;", ExifInterface.GPS_DIRECTION_TRUE, "", "accept", "", EasyDriveProp.VALUE, "(Ljava/lang/Object;)V", "libnavui-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface MapboxNavigationConsumer<T> {
    void accept(T value);
}
