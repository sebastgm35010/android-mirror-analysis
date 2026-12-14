package com.mapbox.search.base.utils.extension;

import androidx.exifinterface.media.ExifInterface;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aS\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00050\u00042\u0006\u0010\u0006\u001a\u0002H\u00022\u0006\u0010\u0007\u001a\u0002H\u00032\u0014\b\u0002\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00050\t¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"addValue", "", "K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "", "key", EasyDriveProp.VALUE, "setCreator", "Lkotlin/Function0;", "(Ljava/util/Map;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)V", "base-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class MapKt {
    public static final /* synthetic */ void addValue(Map map, Object obj, Object obj2, Function0 setCreator) {
        Intrinsics.j(map, "<this>");
        Intrinsics.j(setCreator, "setCreator");
        Set set = (Set) map.get(obj);
        if (set == null) {
            set = (Set) setCreator.invoke();
            map.put(obj, set);
        }
        set.add(obj2);
    }

    public static /* synthetic */ void addValue$default(Map map, Object obj, Object obj2, Function0 function0, int i7, Object obj3) {
        if ((i7 & 4) != 0) {
            function0 = new Function0() { // from class: com.mapbox.search.base.utils.extension.MapKt.addValue.1
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final Set invoke() {
                    return new LinkedHashSet();
                }
            };
        }
        addValue(map, obj, obj2, function0);
    }
}
