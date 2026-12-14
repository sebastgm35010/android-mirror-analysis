package com.mapbox.maps;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface ObservableInterface {
    void subscribe(@NonNull Observer observer, @NonNull List<String> list);

    void unsubscribe(@NonNull Observer observer);

    void unsubscribe(@NonNull Observer observer, @NonNull List<String> list);
}
