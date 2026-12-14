package com.google.api.client.util.store;

import com.mapbox.search.result.SearchAddress;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class DataStoreUtils {
    private DataStoreUtils() {
    }

    public static String toString(DataStore<?> dataStore) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append('{');
            boolean z6 = true;
            for (String str : dataStore.keySet()) {
                if (z6) {
                    z6 = false;
                } else {
                    sb.append(SearchAddress.SEPARATOR);
                }
                sb.append(str);
                sb.append('=');
                sb.append(dataStore.get(str));
            }
            sb.append('}');
            return sb.toString();
        } catch (IOException e7) {
            throw new RuntimeException(e7);
        }
    }
}
