package com.google.android.libraries.navigation.internal.aaf;

import android.graphics.Path;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class fd {
    static final Path a(String str, float f7) {
        Path path = new Path();
        ArrayList<List> arrayList = new ArrayList();
        Iterable iterableG = com.google.android.libraries.navigation.internal.ya.bj.b(' ').g(str.replaceAll("([A-Za-z])", "\n$1").replaceAll("[\\t\\n\\r]+", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR));
        ArrayList arrayList2 = new ArrayList();
        Iterator it = iterableG.iterator();
        while (it.hasNext()) {
            String strTrim = ((String) it.next()).trim();
            if (!strTrim.isEmpty()) {
                arrayList2.add(strTrim);
            }
        }
        int size = arrayList2.size();
        for (int i7 = 0; i7 < size; i7++) {
            String str2 = (String) arrayList2.get(i7);
            if (Character.isLetter(str2.charAt(0))) {
                arrayList.add(new ArrayList());
            }
            ((List) com.google.android.libraries.navigation.internal.yc.go.d(arrayList)).add(str2);
        }
        for (List<String> list : arrayList) {
            for (String str3 : list) {
                ArrayList arrayList3 = new ArrayList();
                int i8 = 0;
                while (i8 < list.size()) {
                    String strReplaceAll = (String) list.get(i8);
                    if (i8 == 0) {
                        strReplaceAll = strReplaceAll.replaceAll("[A-Za-z]+", "");
                        i8 = 0;
                    }
                    if (!strReplaceAll.isEmpty()) {
                        arrayList3.add(Float.valueOf(Float.parseFloat(strReplaceAll) * f7));
                    }
                    i8++;
                }
                if (str3.startsWith("M") || str3.startsWith("m")) {
                    path.moveTo(((Float) arrayList3.get(0)).floatValue(), ((Float) arrayList3.get(1)).floatValue());
                } else if (str3.startsWith("C") || str3.startsWith(com.umeng.analytics.pro.bc.aL)) {
                    path.cubicTo(((Float) arrayList3.get(0)).floatValue(), ((Float) arrayList3.get(1)).floatValue(), ((Float) arrayList3.get(2)).floatValue(), ((Float) arrayList3.get(3)).floatValue(), ((Float) arrayList3.get(4)).floatValue(), ((Float) arrayList3.get(5)).floatValue());
                }
            }
        }
        path.close();
        return path;
    }
}
