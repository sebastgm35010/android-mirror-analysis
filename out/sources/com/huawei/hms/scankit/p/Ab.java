package com.huawei.hms.scankit.p;

import com.huawei.hms.ml.scan.HmsScan;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public final class Ab extends Fb {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f43962g = Pattern.compile("(?:http:|http//|https://)([\\s\\S]+)", 2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Pattern f43963h = Pattern.compile("(?:http:/?(?!/)|http//)([\\s\\S]+)", 2);

    @Override // com.huawei.hms.scankit.p.Fb
    public HmsScan b(com.huawei.hms.scankit.aiscan.common.x xVar) {
        String strA = Fb.a(xVar);
        if (!f43962g.matcher(strA).matches()) {
            return null;
        }
        Matcher matcher = f43963h.matcher(strA);
        if (matcher.matches()) {
            strA = strA.substring(0, 4) + "://" + matcher.group(1);
        }
        String strA2 = Fb.a(strA);
        if (strA2.length() == 7) {
            return null;
        }
        return new HmsScan(xVar.i(), Fb.a(xVar.b()), strA2, HmsScan.URL_FORM, xVar.g(), Fb.a(xVar.h()), null, new com.huawei.hms.scankit.F(new HmsScan.LinkUrl("", strA2)));
    }
}
