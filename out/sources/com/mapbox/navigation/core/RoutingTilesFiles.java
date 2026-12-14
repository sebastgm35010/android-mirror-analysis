package com.mapbox.navigation.core;

import android.content.Context;
import com.mapbox.navigation.base.options.RoutingTilesOptions;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u000b\u001a\u00020\bH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/core/RoutingTilesFiles;", "", "applicationContext", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getApplicationContext", "()Landroid/content/Context;", "absolutePath", "", "options", "Lcom/mapbox/navigation/base/options/RoutingTilesOptions;", "defaultFilePath", "Companion", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RoutingTilesFiles {

    @NotNull
    private static final String LOG_CATEGORY = "RoutingTilesFiles";

    @NotNull
    public static final String TILES_PATH_SUB_DIR = "mbx_nav/tiles";

    @NotNull
    private final Context applicationContext;

    public RoutingTilesFiles(@NotNull Context applicationContext) {
        Intrinsics.j(applicationContext, "applicationContext");
        this.applicationContext = applicationContext;
    }

    private final String defaultFilePath() {
        String absolutePath = new File(this.applicationContext.getFilesDir(), TILES_PATH_SUB_DIR).getAbsolutePath();
        Intrinsics.i(absolutePath, "File(applicationContext.…ATH_SUB_DIR).absolutePath");
        return absolutePath;
    }

    @NotNull
    public final String absolutePath(@NotNull RoutingTilesOptions options) {
        Intrinsics.j(options, "options");
        String filePath = options.getFilePath();
        if (filePath == null) {
            filePath = defaultFilePath();
        }
        File file = new File(filePath);
        if (!file.exists()) {
            file.mkdirs();
        }
        if (!file.exists()) {
            LoggerProviderKt.logE(Intrinsics.s("Unable to create a file, check the RoutingTilesOptions ", file.getAbsolutePath()), LOG_CATEGORY);
            return "";
        }
        LoggerProviderKt.logI("Initial size is " + file.length() + " bytes", LOG_CATEGORY);
        String absolutePath = file.getAbsolutePath();
        Intrinsics.i(absolutePath, "{\n            logI(\"Init…ir.absolutePath\n        }");
        return absolutePath;
    }

    @NotNull
    public final Context getApplicationContext() {
        return this.applicationContext;
    }
}
