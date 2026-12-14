package e4;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.Iterator;
import java.util.List;
import net.easyconn.carman.phone.model.PinyinBaseUnit;
import net.easyconn.carman.phone.model.PinyinUnit;
import net.easyconn.carman.utils.L;
import net.sourceforge.pinyin4j.PinyinHelper;
import net.sourceforge.pinyin4j.format.HanyuPinyinOutputFormat;
import net.sourceforge.pinyin4j.format.HanyuPinyinToneType;
import net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination;

/* JADX INFO: loaded from: classes7.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static HanyuPinyinOutputFormat f47414a = new HanyuPinyinOutputFormat();

    private static void a(List list, PinyinUnit pinyinUnit, boolean z6, String str, String[] strArr, int i7) {
        if (list == null || pinyinUnit == null || str == null || strArr == null) {
            return;
        }
        e(pinyinUnit, z6, str, strArr, i7);
        list.add(pinyinUnit);
    }

    public static void b(String str, List list) {
        String[] hanyuPinyinStringArray;
        boolean z6;
        if (str == null || list == null) {
            return;
        }
        String lowerCase = str.toLowerCase();
        if (f47414a == null) {
            f47414a = new HanyuPinyinOutputFormat();
        }
        f47414a.setToneType(HanyuPinyinToneType.WITHOUT_TONE);
        int length = lowerCase.length();
        StringBuffer stringBuffer = new StringBuffer();
        PinyinUnit pinyinUnit = null;
        int i7 = -1;
        boolean z7 = true;
        int i8 = 0;
        String[] strArr = null;
        while (i8 < length) {
            char cCharAt = lowerCase.charAt(i8);
            try {
                hanyuPinyinStringArray = PinyinHelper.toHanyuPinyinStringArray(cCharAt, f47414a);
            } catch (BadHanyuPinyinOutputFormatCombination e7) {
                L.e("PinyinUtil", e7);
                hanyuPinyinStringArray = strArr;
            }
            if (hanyuPinyinStringArray == null) {
                if (true == z7) {
                    pinyinUnit = new PinyinUnit();
                    stringBuffer.delete(0, stringBuffer.length());
                    z7 = false;
                    i7 = i8;
                }
                stringBuffer.append(cCharAt);
            } else {
                if (z7) {
                    z6 = z7;
                } else {
                    a(list, pinyinUnit, false, stringBuffer.toString(), new String[]{stringBuffer.toString()}, i7);
                    stringBuffer.delete(0, stringBuffer.length());
                    z6 = true;
                }
                pinyinUnit = new PinyinUnit();
                i7 = i8;
                a(list, pinyinUnit, true, String.valueOf(cCharAt), hanyuPinyinStringArray, i7);
                z7 = z6;
            }
            i8++;
            strArr = hanyuPinyinStringArray;
        }
        if (z7) {
            return;
        }
        a(list, pinyinUnit, false, stringBuffer.toString(), new String[]{stringBuffer.toString()}, i7);
        stringBuffer.delete(0, stringBuffer.length());
    }

    public static String c(List list) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.delete(0, stringBuffer.length());
        if (list == null || list.size() <= 0) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PinyinUnit pinyinUnit = (PinyinUnit) it.next();
            if (pinyinUnit.g()) {
                stringBuffer.append(((PinyinBaseUnit) pinyinUnit.f().get(0)).h());
                stringBuffer.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                stringBuffer.append(((PinyinBaseUnit) pinyinUnit.f().get(0)).g());
                stringBuffer.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            } else {
                stringBuffer.append(((PinyinBaseUnit) pinyinUnit.f().get(0)).g());
                stringBuffer.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            }
        }
        return stringBuffer.toString();
    }

    private static void d(PinyinBaseUnit pinyinBaseUnit, String str, String str2) {
        if (pinyinBaseUnit == null || str == null || str2 == null) {
            return;
        }
        pinyinBaseUnit.j(str);
        pinyinBaseUnit.k(str2);
        int length = str2.length();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.delete(0, stringBuffer.length());
        for (int i7 = 0; i7 < length; i7++) {
            stringBuffer.append(i.a(str2.charAt(i7)));
        }
        pinyinBaseUnit.i(stringBuffer.toString());
        stringBuffer.delete(0, stringBuffer.length());
    }

    private static void e(PinyinUnit pinyinUnit, boolean z6, String str, String[] strArr, int i7) {
        if (pinyinUnit == null || str == null || strArr == null) {
            return;
        }
        int length = strArr.length;
        pinyinUnit.h(z6);
        pinyinUnit.i(i7);
        if (z6) {
            if (length > 1) {
                PinyinBaseUnit pinyinBaseUnit = new PinyinBaseUnit();
                d(pinyinBaseUnit, str, strArr[0]);
                pinyinUnit.f().add(pinyinBaseUnit);
                for (int i8 = 1; i8 < length; i8++) {
                    int size = pinyinUnit.f().size();
                    int i9 = 0;
                    while (i9 < size && !((PinyinBaseUnit) pinyinUnit.f().get(i9)).h().equals(strArr[i8])) {
                        i9++;
                    }
                    if (i9 == size) {
                        PinyinBaseUnit pinyinBaseUnit2 = new PinyinBaseUnit();
                        d(pinyinBaseUnit2, str, strArr[i8]);
                        pinyinUnit.f().add(pinyinBaseUnit2);
                    }
                }
                return;
            }
        }
        for (String str2 : strArr) {
            PinyinBaseUnit pinyinBaseUnit3 = new PinyinBaseUnit();
            d(pinyinBaseUnit3, str, str2);
            pinyinUnit.f().add(pinyinBaseUnit3);
        }
    }

    public static boolean f(String str) {
        for (int i7 = 0; i7 < str.length(); i7++) {
            if (str.charAt(i7) != ' ' && ((str.charAt(i7) > 'z' || str.charAt(i7) < 'a') && (str.charAt(i7) > 'Z' || str.charAt(i7) < 'A'))) {
                return false;
            }
        }
        return true;
    }
}
