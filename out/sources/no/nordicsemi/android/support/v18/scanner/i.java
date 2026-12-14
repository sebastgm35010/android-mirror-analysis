package no.nordicsemi.android.support.v18.scanner;

import android.util.SparseArray;
import com.google.maps.android.BuildConfig;
import com.huawei.hms.framework.common.ContainerUtils;
import com.mapbox.search.result.SearchAddress;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
abstract class i {
    static String a(SparseArray sparseArray) {
        if (sparseArray == null) {
            return BuildConfig.TRAVIS;
        }
        if (sparseArray.size() == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder();
        sb.append('{');
        for (int i7 = 0; i7 < sparseArray.size(); i7++) {
            sb.append(sparseArray.keyAt(i7));
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(Arrays.toString((byte[]) sparseArray.valueAt(i7)));
        }
        sb.append('}');
        return sb.toString();
    }

    static String b(Map map) {
        if (map == null) {
            return BuildConfig.TRAVIS;
        }
        if (map.isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder();
        sb.append('{');
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Object key = ((Map.Entry) it.next()).getKey();
            sb.append(key);
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(Arrays.toString((byte[]) map.get(key)));
            if (it.hasNext()) {
                sb.append(SearchAddress.SEPARATOR);
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
