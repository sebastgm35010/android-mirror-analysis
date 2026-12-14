package com.carbit.map.server;

import android.content.Context;
import android.os.Environment;
import android.util.Log;
import com.carbit.map.sdk.utils.MapExtensionsKt;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.comparisons.b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0004J\u000e\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020)J\u001e\u0010*\u001a\u00020%2\u0006\u0010(\u001a\u00020)2\u0006\u0010+\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u0004J\u0012\u0010-\u001a\u00020\u00042\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)J\u0012\u0010.\u001a\u00020\u00042\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)J\u001c\u0010/\u001a\u00020\u00042\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)2\u0006\u00100\u001a\u00020\u0004H\u0002J\u0012\u00101\u001a\u00020\u00042\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)J\u0012\u00102\u001a\u00020\u00042\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)J\u0012\u00103\u001a\u00020\u00042\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)J\u0010\u00104\u001a\u0004\u0018\u00010\u00062\u0006\u00105\u001a\u00020\u0004J\u0012\u00106\u001a\u00020\u00042\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)J\u000e\u00107\u001a\u00020\u00042\u0006\u0010(\u001a\u00020)J\u0012\u00108\u001a\u00020\u00042\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)J\u0012\u00109\u001a\u00020\u00042\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)J\u0012\u0010:\u001a\u00020\u00042\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)J\u0012\u0010;\u001a\u00020\u00042\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)J\u000e\u0010<\u001a\u00020%2\u0006\u0010(\u001a\u00020)J\u0018\u0010=\u001a\u00020%2\u0006\u0010>\u001a\u00020\u00042\b\b\u0002\u0010?\u001a\u00020@R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00068FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u00068FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\b\"\u0004\b\u0017\u0010\nR*\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0019j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u000fR\u001e\u0010\u001e\u001a\u0004\u0018\u00010\u00068FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\b\"\u0004\b \u0010\nR\u001e\u0010!\u001a\u0004\u0018\u00010\u00068FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\b\"\u0004\b#\u0010\n¨\u0006A"}, d2 = {"Lcom/carbit/map/server/MapResourceUtil;", "", "()V", "TAG", "", "contoursFile", "Ljava/io/File;", "getContoursFile", "()Ljava/io/File;", "setContoursFile", "(Ljava/io/File;)V", "dataFolder", "getDataFolder", "()Ljava/lang/String;", "setDataFolder", "(Ljava/lang/String;)V", "isHideOSM", "", "()Z", "setHideOSM", "(Z)V", "landcoverFile", "getLandcoverFile", "setLandcoverFile", "mDirCache", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "navigationRecorderFolder", "getNavigationRecorderFolder", "setNavigationRecorderFolder", "osmFile", "getOsmFile", "setOsmFile", "routesFile", "getRoutesFile", "setRoutesFile", "clearDirectory", "", "directoryPath", "clearRecorderFolder", "context", "Landroid/content/Context;", "copyAssetToFile", "assetPath", "targetPath", "getBasicFolder", "getContoursFolder", "getDir", "type", "getGeojsonFolder", "getHillshadingFolder", "getLandcoverFolder", "getMbtilesFile", "folder", "getOsmFolder", "getRecorderFolder", "getRoutesFolder", "getSatelliteFolder", "getShareFolder", "getSnapshotFolder", "init", "optimizeRecorderFolder", "dir", "size", "", "module_map_data_server_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MapResourceUtil {

    @NotNull
    public static final String TAG = "MapResourceUtil";

    @Nullable
    private static File contoursFile;
    private static boolean isHideOSM;

    @Nullable
    private static File landcoverFile;

    @Nullable
    private static String navigationRecorderFolder;

    @Nullable
    private static File osmFile;

    @Nullable
    private static File routesFile;

    @NotNull
    public static final MapResourceUtil INSTANCE = new MapResourceUtil();

    @NotNull
    private static String dataFolder = "/sdcard/CarbitMap/";

    @NotNull
    private static final HashMap<String, String> mDirCache = new HashMap<>();

    private MapResourceUtil() {
    }

    public static /* synthetic */ String getBasicFolder$default(MapResourceUtil mapResourceUtil, Context context, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            context = null;
        }
        return mapResourceUtil.getBasicFolder(context);
    }

    public static /* synthetic */ String getContoursFolder$default(MapResourceUtil mapResourceUtil, Context context, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            context = null;
        }
        return mapResourceUtil.getContoursFolder(context);
    }

    private final String getDir(Context context, String type) {
        File file;
        HashMap<String, String> map = mDirCache;
        String str = map.get(type);
        if (str != null && new File(str).exists()) {
            return str;
        }
        if (context == null) {
            map.put(type, dataFolder + type + '/');
            return dataFolder + type + '/';
        }
        if (Intrinsics.e(Environment.getExternalStorageState(), "mounted")) {
            file = context.getExternalFilesDir(type);
            if (file == null) {
                file = new File(Intrinsics.s(INSTANCE.getDataFolder(), type));
            }
        } else {
            file = new File(context.getFilesDir(), type);
        }
        if (!file.exists() && file.mkdir()) {
            Log.v(TAG, Intrinsics.s("getDir() mkdir ", file.getAbsolutePath()));
        }
        map.put(type, Intrinsics.s(file.getAbsolutePath(), "/"));
        return Intrinsics.s(file.getAbsolutePath(), "/");
    }

    static /* synthetic */ String getDir$default(MapResourceUtil mapResourceUtil, Context context, String str, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            context = null;
        }
        return mapResourceUtil.getDir(context, str);
    }

    public static /* synthetic */ String getGeojsonFolder$default(MapResourceUtil mapResourceUtil, Context context, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            context = null;
        }
        return mapResourceUtil.getGeojsonFolder(context);
    }

    public static /* synthetic */ String getHillshadingFolder$default(MapResourceUtil mapResourceUtil, Context context, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            context = null;
        }
        return mapResourceUtil.getHillshadingFolder(context);
    }

    public static /* synthetic */ String getLandcoverFolder$default(MapResourceUtil mapResourceUtil, Context context, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            context = null;
        }
        return mapResourceUtil.getLandcoverFolder(context);
    }

    public static /* synthetic */ String getOsmFolder$default(MapResourceUtil mapResourceUtil, Context context, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            context = null;
        }
        return mapResourceUtil.getOsmFolder(context);
    }

    public static /* synthetic */ String getRoutesFolder$default(MapResourceUtil mapResourceUtil, Context context, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            context = null;
        }
        return mapResourceUtil.getRoutesFolder(context);
    }

    public static /* synthetic */ String getSatelliteFolder$default(MapResourceUtil mapResourceUtil, Context context, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            context = null;
        }
        return mapResourceUtil.getSatelliteFolder(context);
    }

    public static /* synthetic */ String getShareFolder$default(MapResourceUtil mapResourceUtil, Context context, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            context = null;
        }
        return mapResourceUtil.getShareFolder(context);
    }

    public static /* synthetic */ String getSnapshotFolder$default(MapResourceUtil mapResourceUtil, Context context, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            context = null;
        }
        return mapResourceUtil.getSnapshotFolder(context);
    }

    public static /* synthetic */ void optimizeRecorderFolder$default(MapResourceUtil mapResourceUtil, String str, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i7 = 20;
        }
        mapResourceUtil.optimizeRecorderFolder(str, i7);
    }

    public final void clearDirectory(@NotNull String directoryPath) {
        File[] fileArrListFiles;
        Intrinsics.j(directoryPath, "directoryPath");
        File file = new File(directoryPath);
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            int length = fileArrListFiles.length;
            int i7 = 0;
            while (i7 < length) {
                File file2 = fileArrListFiles[i7];
                i7++;
                if (file2.isDirectory()) {
                    String absolutePath = file2.getAbsolutePath();
                    Intrinsics.i(absolutePath, "file.absolutePath");
                    clearDirectory(absolutePath);
                } else {
                    file2.delete();
                }
            }
        }
    }

    public final void clearRecorderFolder(@NotNull Context context) {
        Intrinsics.j(context, "context");
        clearDirectory(getRecorderFolder(context));
    }

    public final void copyAssetToFile(@NotNull Context context, @NotNull String assetPath, @NotNull String targetPath) throws IOException {
        Intrinsics.j(context, "context");
        Intrinsics.j(assetPath, "assetPath");
        Intrinsics.j(targetPath, "targetPath");
        InputStream inputStreamOpen = context.getAssets().open(assetPath);
        Intrinsics.i(inputStreamOpen, "context.assets.open(assetPath)");
        FileOutputStream fileOutputStream = new FileOutputStream(targetPath);
        byte[] bArr = new byte[1024];
        while (true) {
            try {
                try {
                    int i7 = inputStreamOpen.read(bArr);
                    if (i7 == -1) {
                        break;
                    } else {
                        fileOutputStream.write(bArr, 0, i7);
                    }
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            } catch (Throwable th) {
                inputStreamOpen.close();
                fileOutputStream.close();
                throw th;
            }
        }
        inputStreamOpen.close();
        fileOutputStream.close();
    }

    @NotNull
    public final String getBasicFolder(@Nullable Context context) {
        return getDir(context, "basic");
    }

    @Nullable
    public final File getContoursFile() {
        return getMbtilesFile(getContoursFolder$default(this, null, 1, null));
    }

    @NotNull
    public final String getContoursFolder(@Nullable Context context) {
        return getDir(context, "contours");
    }

    @NotNull
    public final String getDataFolder() {
        return dataFolder;
    }

    @NotNull
    public final String getGeojsonFolder(@Nullable Context context) {
        return getDir(context, "geojson");
    }

    @NotNull
    public final String getHillshadingFolder(@Nullable Context context) {
        return getDir(context, "hillshading");
    }

    @Nullable
    public final File getLandcoverFile() {
        return getMbtilesFile(getLandcoverFolder$default(this, null, 1, null));
    }

    @NotNull
    public final String getLandcoverFolder(@Nullable Context context) {
        return getDir(context, "landcover");
    }

    @Nullable
    public final File getMbtilesFile(@NotNull String folder) {
        Intrinsics.j(folder, "folder");
        File file = new File(folder);
        File file2 = null;
        Object next = null;
        file2 = null;
        file2 = null;
        file2 = null;
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                File[] fileArrListFiles2 = file.listFiles();
                if (fileArrListFiles2 != null) {
                    ArrayList arrayList = new ArrayList();
                    for (File file3 : fileArrListFiles2) {
                        String name = file3.getName();
                        Intrinsics.i(name, "it.name");
                        if (m.u(name, ".mbtiles", false, 2, null)) {
                            arrayList.add(file3);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    if (it.hasNext()) {
                        next = it.next();
                        if (it.hasNext()) {
                            long length = ((File) next).length();
                            do {
                                Object next2 = it.next();
                                long length2 = ((File) next2).length();
                                if (length < length2) {
                                    next = next2;
                                    length = length2;
                                }
                            } while (it.hasNext());
                        }
                    }
                    file2 = (File) next;
                }
                Log.d(TAG, folder + "'s mbtiles is " + file2);
            }
        } else {
            Log.d(TAG, Intrinsics.s(folder, " is not exist"));
        }
        return file2;
    }

    @Nullable
    public final String getNavigationRecorderFolder() {
        return navigationRecorderFolder;
    }

    @Nullable
    public final File getOsmFile() {
        File mbtilesFile = getMbtilesFile(getBasicFolder$default(this, null, 1, null));
        return mbtilesFile == null ? getMbtilesFile(getOsmFolder$default(this, null, 1, null)) : mbtilesFile;
    }

    @NotNull
    public final String getOsmFolder(@Nullable Context context) {
        return getDir(context, "osm");
    }

    @NotNull
    public final String getRecorderFolder(@NotNull Context context) {
        Intrinsics.j(context, "context");
        if (navigationRecorderFolder == null) {
            return getDir(context, "history");
        }
        File file = new File(INSTANCE.getNavigationRecorderFolder());
        if (!file.exists()) {
            file.mkdirs();
        }
        String path = file.getPath();
        Intrinsics.i(path, "file.path");
        return path;
    }

    @Nullable
    public final File getRoutesFile() {
        return getMbtilesFile(getRoutesFolder$default(this, null, 1, null));
    }

    @NotNull
    public final String getRoutesFolder(@Nullable Context context) {
        return getDir(context, MapExtensionsKt.ROUTES_SOURCE);
    }

    @NotNull
    public final String getSatelliteFolder(@Nullable Context context) {
        return getDir(context, "satellite");
    }

    @NotNull
    public final String getShareFolder(@Nullable Context context) {
        return getDir(context, "share");
    }

    @NotNull
    public final String getSnapshotFolder(@Nullable Context context) {
        return getDir(context, "snapshot");
    }

    public final void init(@NotNull Context context) {
        Intrinsics.j(context, "context");
        File file = new File(getBasicFolder$default(this, null, 1, null));
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(getLandcoverFolder$default(this, null, 1, null));
        if (!file2.exists()) {
            file2.mkdirs();
        }
        try {
            File file3 = new File(Intrinsics.s(getLandcoverFolder$default(this, null, 1, null), "/landcover.mbtiles"));
            if (!file3.exists()) {
                String absolutePath = file3.getAbsolutePath();
                Intrinsics.i(absolutePath, "landcoverFile.absolutePath");
                copyAssetToFile(context, "landcover.mbtiles", absolutePath);
            }
        } catch (Exception e7) {
            Log.e(TAG, Intrinsics.s("Permission denied error: ", e7.getMessage()));
        }
        File file4 = new File(getContoursFolder$default(this, null, 1, null));
        if (!file4.exists()) {
            file4.mkdirs();
        }
        File file5 = new File(getHillshadingFolder$default(this, null, 1, null));
        if (!file5.exists()) {
            file5.mkdirs();
        }
        File file6 = new File(getGeojsonFolder$default(this, null, 1, null));
        if (!file6.exists()) {
            file6.mkdirs();
        }
        File file7 = new File(getRoutesFolder$default(this, null, 1, null));
        if (!file7.exists()) {
            file7.mkdirs();
        }
        File file8 = new File(getSatelliteFolder$default(this, null, 1, null));
        if (!file8.exists()) {
            file8.mkdirs();
        }
        File file9 = new File(getSnapshotFolder(context));
        if (!file9.exists()) {
            file9.mkdirs();
        }
        File file10 = new File(getShareFolder(context));
        if (file10.exists()) {
            return;
        }
        file10.mkdirs();
    }

    public final boolean isHideOSM() {
        return isHideOSM;
    }

    public final void optimizeRecorderFolder(@NotNull String dir, int size) {
        File[] fileArrListFiles;
        Intrinsics.j(dir, "dir");
        File file = new File(dir);
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (File it : fileArrListFiles) {
            Intrinsics.i(it, "it");
            arrayList.add(it);
        }
        if (arrayList.size() > size) {
            if (arrayList.size() > 1) {
                j.z(arrayList, new Comparator() { // from class: com.carbit.map.server.MapResourceUtil$optimizeRecorderFolder$$inlined$sortBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t6, T t7) {
                        return b.d(Long.valueOf(((File) t6).lastModified()), Long.valueOf(((File) t7).lastModified()));
                    }
                });
            }
            Iterator it2 = arrayList.subList(0, arrayList.size() - size).iterator();
            while (it2.hasNext()) {
                ((File) it2.next()).delete();
            }
        }
    }

    public final void setContoursFile(@Nullable File file) {
        contoursFile = file;
    }

    public final void setDataFolder(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        dataFolder = str;
    }

    public final void setHideOSM(boolean z6) {
        isHideOSM = z6;
    }

    public final void setLandcoverFile(@Nullable File file) {
        landcoverFile = file;
    }

    public final void setNavigationRecorderFolder(@Nullable String str) {
        navigationRecorderFolder = str;
    }

    public final void setOsmFile(@Nullable File file) {
        osmFile = file;
    }

    public final void setRoutesFile(@Nullable File file) {
        routesFile = file;
    }
}
