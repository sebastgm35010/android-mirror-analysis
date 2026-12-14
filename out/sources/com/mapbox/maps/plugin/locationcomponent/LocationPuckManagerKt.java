package com.mapbox.maps.plugin.locationcomponent;

import androidx.exifinterface.media.ExifInterface;
import com.mapbox.bindgen.Expected;
import com.mapbox.maps.MapboxLocationComponentException;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a&\u0010\u0000\u001a\u0002H\u0001\"\u0006\b\u0000\u0010\u0001\u0018\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u0002H\u00010\u0002H\u0082\b¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"take", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/mapbox/bindgen/Expected;", "", "(Lcom/mapbox/bindgen/Expected;)Ljava/lang/Object;", "plugin-locationcomponent_publicRelease"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class LocationPuckManagerKt {
    private static final /* synthetic */ <T> T take(Expected<String, T> expected) {
        String error = expected.getError();
        if (error != null) {
            throw new MapboxLocationComponentException(error);
        }
        T value = expected.getValue();
        if (value != null) {
            return value;
        }
        throw new MapboxLocationComponentException("Error in parsing expression.");
    }
}
