package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public interface Encoder<T> {
    boolean encode(@NonNull T t6, @NonNull File file, @NonNull Options options);
}
