package com.mapbox.common;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.startup.Initializer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000-\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u001a\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\u000e0\rH\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/mapbox/common/MapboxSDKCommonInitializerImpl;", "Landroidx/startup/Initializer;", "Lcom/mapbox/common/MapboxSDKCommon;", "()V", "lifecycleService", "Lcom/mapbox/common/LifecycleService;", "lifecycleServiceConnection", "com/mapbox/common/MapboxSDKCommonInitializerImpl$lifecycleServiceConnection$1", "Lcom/mapbox/common/MapboxSDKCommonInitializerImpl$lifecycleServiceConnection$1;", "create", "context", "Landroid/content/Context;", "dependencies", "", "Ljava/lang/Class;", "common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapboxSDKCommonInitializerImpl implements Initializer<MapboxSDKCommon> {

    @Nullable
    private LifecycleService lifecycleService;

    @NotNull
    private final MapboxSDKCommonInitializerImpl$lifecycleServiceConnection$1 lifecycleServiceConnection = new ServiceConnection() { // from class: com.mapbox.common.MapboxSDKCommonInitializerImpl$lifecycleServiceConnection$1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(@Nullable ComponentName name, @Nullable IBinder service) {
            if (service instanceof LifecycleService.Binder) {
                this.this$0.lifecycleService = ((LifecycleService.Binder) service).getThis$0();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(@Nullable ComponentName name) {
            this.this$0.lifecycleService = null;
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.startup.Initializer
    @NotNull
    public List<Class<? extends Initializer<?>>> dependencies() {
        List<Class<? extends Initializer<?>>> listQ = kotlin.collections.f.q(CoreInitializer.class);
        try {
            listQ.add(Class.forName("com.mapbox.common.tilestore.TileStoreServiceInitializer"));
        } catch (Exception unused) {
        }
        return listQ;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.startup.Initializer
    @NotNull
    public MapboxSDKCommon create(@NotNull Context context) {
        Intrinsics.j(context, "context");
        context.bindService(new Intent(context, (Class<?>) LifecycleService.class), this.lifecycleServiceConnection, 1);
        return MapboxSDKCommon.INSTANCE;
    }
}
