package net.sourceforge.pinyin4j;

import net.sourceforge.pinyin4j.format.HanyuPinyinOutputFormat;
import net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination;

/* JADX INFO: loaded from: classes8.dex */
public class PinyinHelper {
    private PinyinHelper() {
    }

    private static String[] convertToGwoyeuRomatzyhStringArray(char c7) {
        String[] unformattedHanyuPinyinStringArray = getUnformattedHanyuPinyinStringArray(c7);
        if (unformattedHanyuPinyinStringArray == null) {
            return null;
        }
        String[] strArr = new String[unformattedHanyuPinyinStringArray.length];
        for (int i7 = 0; i7 < unformattedHanyuPinyinStringArray.length; i7++) {
            strArr[i7] = GwoyeuRomatzyhTranslator.convertHanyuPinyinToGwoyeuRomatzyh(unformattedHanyuPinyinStringArray[i7]);
        }
        return strArr;
    }

    private static String[] convertToTargetPinyinStringArray(char c7, PinyinRomanizationType pinyinRomanizationType) {
        String[] unformattedHanyuPinyinStringArray = getUnformattedHanyuPinyinStringArray(c7);
        if (unformattedHanyuPinyinStringArray == null) {
            return null;
        }
        String[] strArr = new String[unformattedHanyuPinyinStringArray.length];
        for (int i7 = 0; i7 < unformattedHanyuPinyinStringArray.length; i7++) {
            strArr[i7] = PinyinRomanizationTranslator.convertRomanizationSystem(unformattedHanyuPinyinStringArray[i7], PinyinRomanizationType.HANYU_PINYIN, pinyinRomanizationType);
        }
        return strArr;
    }

    private static String getFirstHanyuPinyinString(char c7, HanyuPinyinOutputFormat hanyuPinyinOutputFormat) throws BadHanyuPinyinOutputFormatCombination {
        String[] formattedHanyuPinyinStringArray = getFormattedHanyuPinyinStringArray(c7, hanyuPinyinOutputFormat);
        if (formattedHanyuPinyinStringArray == null || formattedHanyuPinyinStringArray.length <= 0) {
            return null;
        }
        return formattedHanyuPinyinStringArray[0];
    }

    private static String[] getFormattedHanyuPinyinStringArray(char c7, HanyuPinyinOutputFormat hanyuPinyinOutputFormat) throws BadHanyuPinyinOutputFormatCombination {
        String[] unformattedHanyuPinyinStringArray = getUnformattedHanyuPinyinStringArray(c7);
        if (unformattedHanyuPinyinStringArray == null) {
            return null;
        }
        for (int i7 = 0; i7 < unformattedHanyuPinyinStringArray.length; i7++) {
            unformattedHanyuPinyinStringArray[i7] = PinyinFormatter.formatHanyuPinyin(unformattedHanyuPinyinStringArray[i7], hanyuPinyinOutputFormat);
        }
        return unformattedHanyuPinyinStringArray;
    }

    private static String[] getUnformattedHanyuPinyinStringArray(char c7) {
        return ChineseToPinyinResource.getInstance().getHanyuPinyinStringArray(c7);
    }

    public static String[] toGwoyeuRomatzyhStringArray(char c7) {
        return convertToGwoyeuRomatzyhStringArray(c7);
    }

    public static String toHanyuPinyinString(String str, HanyuPinyinOutputFormat hanyuPinyinOutputFormat, String str2) throws BadHanyuPinyinOutputFormatCombination {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i7 = 0; i7 < str.length(); i7++) {
            String firstHanyuPinyinString = getFirstHanyuPinyinString(str.charAt(i7), hanyuPinyinOutputFormat);
            if (firstHanyuPinyinString != null) {
                stringBuffer.append(firstHanyuPinyinString);
                if (i7 != str.length() - 1) {
                    stringBuffer.append(str2);
                }
            } else {
                stringBuffer.append(str.charAt(i7));
            }
        }
        return stringBuffer.toString();
    }

    public static String[] toHanyuPinyinStringArray(char c7) {
        return getUnformattedHanyuPinyinStringArray(c7);
    }

    public static String[] toMPS2PinyinStringArray(char c7) {
        return convertToTargetPinyinStringArray(c7, PinyinRomanizationType.MPS2_PINYIN);
    }

    public static String[] toTongyongPinyinStringArray(char c7) {
        return convertToTargetPinyinStringArray(c7, PinyinRomanizationType.TONGYONG_PINYIN);
    }

    public static String[] toWadeGilesPinyinStringArray(char c7) {
        return convertToTargetPinyinStringArray(c7, PinyinRomanizationType.WADEGILES_PINYIN);
    }

    public static String[] toYalePinyinStringArray(char c7) {
        return convertToTargetPinyinStringArray(c7, PinyinRomanizationType.YALE_PINYIN);
    }

    public static String[] toHanyuPinyinStringArray(char c7, HanyuPinyinOutputFormat hanyuPinyinOutputFormat) throws BadHanyuPinyinOutputFormatCombination {
        return getFormattedHanyuPinyinStringArray(c7, hanyuPinyinOutputFormat);
    }
}
