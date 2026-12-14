package com.google.android.libraries.navigation.internal.hf;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public static Map a(List list) {
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            for (String str : ((String) it.next()).trim().split("\\s*,\\s*", -1)) {
                HashMap map2 = new HashMap();
                String lowerCase = "";
                for (String str2 : str.split("\\s*;\\s*", -1)) {
                    if (str2.contains(ContainerUtils.KEY_VALUE_DELIMITER)) {
                        String[] strArrSplit = str2.split("\\s*=\\s*", 2);
                        String str3 = strArrSplit[0];
                        Locale locale = Locale.ROOT;
                        if (!map2.containsKey(str3.toLowerCase(locale))) {
                            map2.put(strArrSplit[0].toLowerCase(locale), strArrSplit[1].replaceAll("^\"|\"$", ""));
                        }
                    } else if (lowerCase.isEmpty()) {
                        lowerCase = str2.toLowerCase(Locale.ROOT);
                    }
                }
                if (!lowerCase.isEmpty()) {
                    if (map.containsKey(lowerCase)) {
                        HashMap map3 = new HashMap();
                        map3.putAll(map2);
                        map3.putAll((Map) map.get(lowerCase));
                        map.put(lowerCase, map3);
                    } else {
                        map.put(lowerCase, map2);
                    }
                }
            }
        }
        return map;
    }
}
