package com.mapbox.search.utils.file;

import android.content.Context;
import androidx.annotation.WorkerThread;
import java.io.File;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\ba\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0006H&J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006H&¨\u0006\u000e"}, d2 = {"Lcom/mapbox/search/utils/file/FileSystem;", "", "createFile", "Ljava/io/File;", "parent", "child", "", "pathName", "getAbsoluteDir", "absoluteDir", "getAppRelativeDir", "context", "Landroid/content/Context;", "relativeDir", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@WorkerThread
public interface FileSystem {
    @NotNull
    File createFile(@NotNull File parent, @NotNull String child);

    @NotNull
    File createFile(@NotNull String pathName);

    @NotNull
    File getAbsoluteDir(@NotNull String absoluteDir);

    @NotNull
    File getAppRelativeDir(@NotNull Context context, @NotNull String relativeDir);
}
