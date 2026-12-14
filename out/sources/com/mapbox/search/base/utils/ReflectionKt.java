package com.mapbox.search.base.utils;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"&\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"printableName", "", ExifInterface.GPS_DIRECTION_TRUE, "", "Ljava/lang/Class;", "getPrintableName", "(Ljava/lang/Class;)Ljava/lang/String;", "base-ndk27_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class ReflectionKt {
    public static final /* synthetic */ <T> String getPrintableName(Class<T> cls) {
        Intrinsics.j(cls, "<this>");
        if (cls.isAnonymousClass()) {
            String name = cls.getName();
            Intrinsics.i(name, "{\n        name\n    }");
            return name;
        }
        String simpleName = cls.getSimpleName();
        Intrinsics.i(simpleName, "{\n        simpleName\n    }");
        return simpleName;
    }
}
