package com.mapbox.search.internal.bindgen;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.Expected;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public interface CategoriesCallback {
    void run(@NonNull Expected<Error, List<Category>> expected);
}
