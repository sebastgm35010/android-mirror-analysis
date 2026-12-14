package e4;

import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String[] f47415a = {"+", ",", ";", "#", "*"};

    private static boolean a(String str, String str2, StringBuffer stringBuffer) {
        String[] strArrSplit = str.trim().split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        int i7 = 0;
        for (int i8 = 0; i8 < strArrSplit.length; i8++) {
            if (i7 < str2.length()) {
                try {
                    if (strArrSplit[i8].toLowerCase().charAt(0) == str2.toLowerCase().charAt(i7)) {
                        StringBuilder sb = new StringBuilder();
                        String str3 = strArrSplit[i8];
                        sb.append(str3.replaceFirst(String.valueOf(str3.charAt(0)), "<font color=#1da2fe >" + strArrSplit[i8].charAt(0) + "</font>"));
                        sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                        stringBuffer.append(sb.toString());
                        i7++;
                    } else {
                        stringBuffer.append(strArrSplit[i8] + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                    }
                } catch (Exception e7) {
                    L.e("ViewUtil", e7);
                    stringBuffer.append(strArrSplit[i8] + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                }
            } else {
                stringBuffer.append(strArrSplit[i8] + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            }
        }
        if (i7 == str2.length()) {
            return true;
        }
        stringBuffer.delete(0, stringBuffer.toString().length());
        return false;
    }

    private static boolean b(String str, String str2, StringBuffer stringBuffer) {
        try {
            Matcher matcher = Pattern.compile(str2, 2).matcher(str);
            if (!matcher.find()) {
                return false;
            }
            String strSubstring = str.substring(matcher.start(), matcher.end());
            try {
                stringBuffer.append(str.replaceFirst(strSubstring, "<font color=#1da2fe>" + strSubstring + "</font>"));
            } catch (Exception e7) {
                L.e("ViewUtil", e7);
            }
            return true;
        } catch (Exception e8) {
            L.e("ViewUtil", e8);
            return false;
        }
    }

    public static boolean c(TextView textView, String str, int i7, int i8) {
        boolean z6;
        String string = textView.getText().toString();
        if (i8 == 0) {
            return false;
        }
        if (h.f(string)) {
            StringBuffer stringBuffer = new StringBuffer();
            if (a(string, str, stringBuffer)) {
                string = stringBuffer.toString();
                z6 = true;
            } else {
                z6 = false;
            }
            if (b(string, str, stringBuffer) && !z6) {
                string = stringBuffer.toString();
                z6 = true;
            }
            textView.setText(Html.fromHtml(string));
            return z6;
        }
        if (!string.contains(str)) {
            return false;
        }
        String string2 = textView.getText().toString();
        int i9 = i8 + i7;
        if (i9 > string2.length()) {
            textView.setText(string2);
            return false;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string2);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(ContextCompat.getColor(x.a(), R.color.c_navy)), i7, i9, 33);
            textView.setText(spannableStringBuilder);
            return true;
        } catch (Exception unused) {
            textView.setText(string2);
            return false;
        }
    }
}
