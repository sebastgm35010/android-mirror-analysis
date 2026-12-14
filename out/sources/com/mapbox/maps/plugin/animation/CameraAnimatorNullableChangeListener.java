package com.mapbox.maps.plugin.animation;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0017\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/maps/plugin/animation/CameraAnimatorNullableChangeListener;", ExifInterface.GPS_DIRECTION_TRUE, "", "onChanged", "", "updatedValue", "(Ljava/lang/Object;)V", "sdk-base_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public interface CameraAnimatorNullableChangeListener<T> {
    void onChanged(@Nullable T updatedValue);
}
