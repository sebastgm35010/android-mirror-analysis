package com.mapbox.search;

import android.app.Application;
import android.content.Context;
import androidx.startup.Initializer;
import com.mapbox.search.base.BaseSearchSdkInitializerImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\t0\bH\u0016¨\u0006\n"}, d2 = {"Lcom/mapbox/search/MapboxSearchSdkInitializerImpl;", "Landroidx/startup/Initializer;", "Lcom/mapbox/search/MapboxSearchSdk;", "()V", "create", "context", "Landroid/content/Context;", "dependencies", "", "Ljava/lang/Class;", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxSearchSdkInitializerImpl implements Initializer<MapboxSearchSdk> {
    @Override // androidx.startup.Initializer
    @NotNull
    public List<Class<? extends Initializer<?>>> dependencies() {
        return kotlin.collections.e.e(BaseSearchSdkInitializerImpl.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.startup.Initializer
    @NotNull
    public MapboxSearchSdk create(@NotNull Context context) {
        Intrinsics.j(context, "context");
        MapboxSearchSdk mapboxSearchSdk = MapboxSearchSdk.INSTANCE;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.app.Application");
        }
        MapboxSearchSdk.initialize$default(mapboxSearchSdk, (Application) applicationContext, null, null, null, null, null, null, 126, null);
        return mapboxSearchSdk;
    }
}
