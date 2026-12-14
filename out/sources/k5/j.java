package k5;

import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import java.util.Comparator;
import net.easyconn.carman.utils.L;
import net.sourceforge.pinyin4j.PinyinHelper;
import net.sourceforge.pinyin4j.format.HanyuPinyinCaseType;
import net.sourceforge.pinyin4j.format.HanyuPinyinOutputFormat;
import net.sourceforge.pinyin4j.format.HanyuPinyinToneType;
import net.sourceforge.pinyin4j.format.HanyuPinyinVCharType;
import net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination;

/* JADX INFO: loaded from: classes8.dex */
public class j implements Comparator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PackageManager f48720b;

    public j(PackageManager packageManager) {
        this.f48720b = packageManager;
    }

    private HanyuPinyinOutputFormat b() {
        HanyuPinyinOutputFormat hanyuPinyinOutputFormat = new HanyuPinyinOutputFormat();
        hanyuPinyinOutputFormat.setCaseType(HanyuPinyinCaseType.LOWERCASE);
        hanyuPinyinOutputFormat.setToneType(HanyuPinyinToneType.WITHOUT_TONE);
        hanyuPinyinOutputFormat.setVCharType(HanyuPinyinVCharType.WITH_U_AND_COLON);
        return hanyuPinyinOutputFormat;
    }

    private String c(String str) {
        return str.trim().substring(0, 1);
    }

    private String d(String str) throws BadHanyuPinyinOutputFormatCombination {
        char[] charArray = str.toCharArray();
        String str2 = "";
        for (int i7 = 0; i7 < charArray.length; i7++) {
            String[] hanyuPinyinStringArray = PinyinHelper.toHanyuPinyinStringArray(charArray[i7], b());
            str2 = hanyuPinyinStringArray != null ? str2 + hanyuPinyinStringArray[0] : str2 + charArray[i7];
        }
        return str2 + "-" + str;
    }

    private String e(String str) {
        return (TextUtils.isEmpty(str) ? "" : str.replaceAll("\\s", "").replaceAll("\\s", "")).trim();
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(ResolveInfo resolveInfo, ResolveInfo resolveInfo2) {
        try {
            return c(d(e(resolveInfo.loadLabel(this.f48720b).toString()))).compareTo(c(d(e(resolveInfo2.loadLabel(this.f48720b).toString()))));
        } catch (BadHanyuPinyinOutputFormatCombination e7) {
            L.e("HanziComparator", e7);
            return 0;
        }
    }
}
