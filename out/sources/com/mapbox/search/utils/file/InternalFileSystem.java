package com.mapbox.search.utils.file;

import android.content.Context;
import android.os.Build;
import androidx.annotation.WorkerThread;
import j$.io.FileRetargetClass;
import j$.nio.file.Files;
import j$.nio.file.attribute.FileAttribute;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\fH\u0016J\u0018\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\fH\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/mapbox/search/utils/file/InternalFileSystem;", "Lcom/mapbox/search/utils/file/FileSystem;", "sdkVersionProvider", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;)V", "getSdkVersionProvider", "()Lkotlin/jvm/functions/Function0;", "createFile", "Ljava/io/File;", "parent", "child", "", "pathName", "getAbsoluteDir", "absoluteDir", "getAppRelativeDir", "context", "Landroid/content/Context;", "relativeDir", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@WorkerThread
public final class InternalFileSystem implements FileSystem {

    @NotNull
    private final Function0<Integer> sdkVersionProvider;

    /* JADX WARN: Multi-variable type inference failed */
    public InternalFileSystem() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.mapbox.search.utils.file.FileSystem
    @NotNull
    public File createFile(@NotNull String pathName) {
        Intrinsics.j(pathName, "pathName");
        return new File(pathName);
    }

    @Override // com.mapbox.search.utils.file.FileSystem
    @NotNull
    public synchronized File getAbsoluteDir(@NotNull String absoluteDir) {
        File fileCreateFile;
        try {
            Intrinsics.j(absoluteDir, "absoluteDir");
            fileCreateFile = createFile(absoluteDir);
            if (((Number) this.sdkVersionProvider.invoke()).intValue() >= 26) {
                if (!fileCreateFile.exists()) {
                    Files.createDirectory(FileRetargetClass.toPath(fileCreateFile), new FileAttribute[0]);
                }
            } else if (!fileCreateFile.exists() && !fileCreateFile.mkdirs()) {
                throw new IllegalStateException(Intrinsics.s("Can not create dir at ", fileCreateFile.getPath()));
            }
        } catch (Throwable th) {
            throw th;
        }
        return fileCreateFile;
    }

    @Override // com.mapbox.search.utils.file.FileSystem
    @NotNull
    public File getAppRelativeDir(@NotNull Context context, @NotNull String relativeDir) {
        Intrinsics.j(context, "context");
        Intrinsics.j(relativeDir, "relativeDir");
        File filesDir = context.getFilesDir();
        Intrinsics.i(filesDir, "context.filesDir");
        String absolutePath = createFile(filesDir, relativeDir).getAbsolutePath();
        Intrinsics.i(absolutePath, "dir.absolutePath");
        return getAbsoluteDir(absolutePath);
    }

    @NotNull
    public final Function0<Integer> getSdkVersionProvider() {
        return this.sdkVersionProvider;
    }

    public InternalFileSystem(@NotNull Function0<Integer> sdkVersionProvider) {
        Intrinsics.j(sdkVersionProvider, "sdkVersionProvider");
        this.sdkVersionProvider = sdkVersionProvider;
    }

    @Override // com.mapbox.search.utils.file.FileSystem
    @NotNull
    public File createFile(@NotNull File parent, @NotNull String child) {
        Intrinsics.j(parent, "parent");
        Intrinsics.j(child, "child");
        return new File(parent, child);
    }

    public /* synthetic */ InternalFileSystem(Function0 function0, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? new Function0<Integer>() { // from class: com.mapbox.search.utils.file.InternalFileSystem.1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Integer invoke() {
                return Integer.valueOf(Build.VERSION.SDK_INT);
            }
        } : function0);
    }
}
