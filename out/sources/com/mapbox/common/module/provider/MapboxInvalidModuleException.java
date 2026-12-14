package com.mapbox.common.module.provider;

import com.mapbox.annotation.MapboxAnnotationConstants;
import com.mapbox.annotation.module.MapboxModule;
import com.mapbox.annotation.module.MapboxModuleType;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.f;
import kotlin.text.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0004HÂ\u0003J\u0013\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/mapbox/common/module/provider/MapboxInvalidModuleException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "type", "Lcom/mapbox/annotation/module/MapboxModuleType;", "(Lcom/mapbox/annotation/module/MapboxModuleType;)V", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "common-android"}, k = 1, mv = {1, 4, 0})
public final /* data */ class MapboxInvalidModuleException extends RuntimeException {
    private final MapboxModuleType type;

    public MapboxInvalidModuleException(@NotNull MapboxModuleType type) {
        Intrinsics.j(type, "type");
        StringBuilder sb = new StringBuilder();
        sb.append("\n    ");
        sb.append(type.name());
        sb.append(" has been excluded from build but a correct alternative was not provided.\n    Make sure that:\n    - Your custom module implements ");
        sb.append(type.getInterfacePackage());
        sb.append('.');
        sb.append(type.getInterfaceClassName());
        sb.append(".\n    - Your custom module class is annotated with @");
        sb.append(MapboxModule.class.getSimpleName());
        sb.append('(');
        sb.append(MapboxModuleType.class.getSimpleName());
        sb.append('.');
        sb.append(type.name());
        sb.append(").\n    - You've provided a `ModuleProvider` instance to ");
        StringCompanionObject stringCompanionObject = StringCompanionObject.f49125a;
        String str = String.format(MapboxAnnotationConstants.MODULE_CONFIGURATION_CLASS_NAME_FORMAT, Arrays.copyOf(new Object[]{type.getSimplifiedName()}, 1));
        Intrinsics.i(str, "java.lang.String.format(format, *args)");
        sb.append(str);
        sb.append("#set");
        sb.append(m.o(MapboxAnnotationConstants.MODULE_CONFIGURATION_PROVIDER_VARIABLE_NAME));
        sb.append(" before initializing the library,\n      unless `enableConfiguration` flag is set to false and your implementation has a public, non-arg constructor or is a Kotlin object.\n  ");
        super(f.f(sb.toString()));
        this.type = type;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final MapboxModuleType getType() {
        return this.type;
    }

    public static /* synthetic */ MapboxInvalidModuleException copy$default(MapboxInvalidModuleException mapboxInvalidModuleException, MapboxModuleType mapboxModuleType, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            mapboxModuleType = mapboxInvalidModuleException.type;
        }
        return mapboxInvalidModuleException.copy(mapboxModuleType);
    }

    @NotNull
    public final MapboxInvalidModuleException copy(@NotNull MapboxModuleType type) {
        Intrinsics.j(type, "type");
        return new MapboxInvalidModuleException(type);
    }

    public boolean equals(@Nullable Object other) {
        if (this != other) {
            return (other instanceof MapboxInvalidModuleException) && Intrinsics.e(this.type, ((MapboxInvalidModuleException) other).type);
        }
        return true;
    }

    public int hashCode() {
        MapboxModuleType mapboxModuleType = this.type;
        if (mapboxModuleType != null) {
            return mapboxModuleType.hashCode();
        }
        return 0;
    }

    @Override // java.lang.Throwable
    @NotNull
    public String toString() {
        return "MapboxInvalidModuleException(type=" + this.type + ")";
    }
}
