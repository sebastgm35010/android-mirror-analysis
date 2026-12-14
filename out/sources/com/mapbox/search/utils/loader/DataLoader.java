package com.mapbox.search.utils.loader;

import androidx.annotation.WorkerThread;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\ba\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u001d\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0002\u0010\u0007J%\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/mapbox/search/utils/loader/DataLoader;", ExifInterface.GPS_DIRECTION_TRUE, "", "load", "relativeDir", "", "fileName", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "save", "", "data", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "mapbox-search-android-ndk27_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@WorkerThread
public interface DataLoader<T> {
    T load(@NotNull String relativeDir, @NotNull String fileName);

    void save(@NotNull String relativeDir, @NotNull String fileName, T data);
}
