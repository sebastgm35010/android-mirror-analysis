package com.google.android.libraries.navigation.internal.aat;

import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: classes4.dex */
final class c implements FileFilter {
    @Override // java.io.FileFilter
    public final boolean accept(@NonNull File file) {
        return file.isFile() && file.getName().startsWith("config");
    }

    public final String toString() {
        return "PANO_FILE_FILTER";
    }
}
