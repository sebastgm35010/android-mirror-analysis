package net.easyconn.carman.common;

import android.content.Context;
import android.webkit.JavascriptInterface;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.common.httpapi.HttpApiUtil;
import net.easyconn.carman.common.stats.EasyDriveProp;
import net.easyconn.carman.utils.Accounts;
import net.easyconn.carman.utils.ChannelUtil;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f55047a = x.a();

    @JavascriptInterface
    public String getData(String str, String str2) {
        String token;
        if ("userId".equalsIgnoreCase(str)) {
            token = Accounts.getUserId(this.f55047a);
        } else if ("token".equalsIgnoreCase(str)) {
            token = Accounts.getToken(this.f55047a);
        } else {
            if (EasyDriveProp.DEVICE.equals(str)) {
                return HttpApiUtil.getEncodeXDeviceStr();
            }
            if ("biz".equals(str)) {
                return "android";
            }
            if ("project".equals(str)) {
                return this.f55047a.getPackageName() + "-" + ChannelUtil.getLinkChannel(this.f55047a);
            }
            if (EasyDriveProp.CLIENT.equals(str)) {
                return HttpApiUtil.getEncodeXClientStr();
            }
            if ("channel".equalsIgnoreCase(str)) {
                return ChannelUtil.getLinkChannel(x.a());
            }
            token = null;
        }
        L.d("PhoneObject", "getData: " + str + ", is: " + token);
        return token;
    }

    @JavascriptInterface
    public void setData(String str, String str2) {
        L.d("PhoneObject", "setData: " + str + ", is: " + str2);
    }
}
