package com.huawei.hms.scankit.p;

import android.text.TextUtils;
import com.huawei.hms.ml.scan.HmsScan;
import j$.net.URLDecoder;
import java.io.UnsupportedEncodingException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.huawei.hms.scankit.p.yb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0656yb extends Fb {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f44616g = Pattern.compile("(?:MATMSG:TO:|mailto:|SMTP:)([\\s\\S]+)", 2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f44617h = Pattern.compile("mailto:([\\s\\S]+)\\?subject=([\\s\\S]+)&body=([\\s\\S]+)", 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Pattern f44618i = Pattern.compile("MATMSG:TO:([\\s\\S]+);SUB:([\\s\\S]+);BODY:([\\s\\S]+)", 2);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Pattern f44619j = Pattern.compile("SMTP:([\\s\\S]+):([\\s\\S]+):([\\s\\S]+)", 2);

    static String c(String str) {
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    @Override // com.huawei.hms.scankit.p.Fb
    public HmsScan b(com.huawei.hms.scankit.aiscan.common.x xVar) {
        String strGroup;
        String str;
        String strGroup2;
        String strA = Fb.a(xVar);
        if (TextUtils.isEmpty(strA) || !f44616g.matcher(strA).matches()) {
            return null;
        }
        try {
            Matcher matcher = f44617h.matcher(strA);
            Matcher matcher2 = f44618i.matcher(strA);
            Matcher matcher3 = f44619j.matcher(strA);
            if (matcher.matches()) {
                String strGroup3 = matcher.group(1);
                strGroup = matcher.group(2);
                strGroup2 = matcher.group(3);
                str = strGroup3;
            } else {
                if (!matcher2.matches()) {
                    if (matcher3.matches()) {
                        String strGroup4 = matcher3.group(1);
                        strGroup = matcher3.group(2);
                        str = strGroup4;
                        strGroup2 = matcher3.group(3);
                    }
                    return null;
                }
                String strGroup5 = matcher2.group(1);
                String strGroup6 = matcher2.group(2);
                String strGroup7 = matcher2.group(3);
                str = strGroup5;
                strGroup = strGroup6;
                strGroup2 = strGroup7;
            }
            return new HmsScan(xVar.i(), Fb.a(xVar.b()), str, HmsScan.EMAIL_CONTENT_FORM, xVar.g(), Fb.a(xVar.h()), null, new com.huawei.hms.scankit.F(new HmsScan.EmailContent(str, c(strGroup), c(strGroup2), HmsScan.EmailContent.OTHER_USE_TYPE)));
        } catch (RuntimeException | Exception unused) {
        }
    }
}
