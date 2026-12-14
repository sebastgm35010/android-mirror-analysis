package net.easyconn.carman.sdk_communication;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.a3;
import net.easyconn.carman.common.base.c2;
import net.easyconn.carman.utils.ClientVerify;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes8.dex */
public class h extends c2 {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private String f56964n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private String f56965o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f56966p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private boolean f56967q0;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            ClientVerify.agree(h.this.getContext(), h.this.f56964n0, h.this.f56965o0);
        }
    }

    class b extends net.easyconn.carman.common.view.f {
        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            ClientVerify.refuse(h.this.getContext(), h.this.f56964n0, h.this.f56965o0);
            if (a3.f54188b) {
                a3.e(h.this.getContext());
            }
        }
    }

    public h(Context context) {
        super(context);
        l(new a());
        k(new b());
    }

    public static String p() {
        return SpUtil.getString(net.easyconn.carman.common.base.x.a(), ClientVerify.SP_KEY_HUID, null);
    }

    public static String q() {
        return SpUtil.getString(net.easyconn.carman.common.base.x.a(), "SP_KEY_HU_NAME", null);
    }

    public static boolean r(int i7) {
        return true;
    }

    @Override // net.easyconn.carman.common.base.c2
    protected String d() {
        String string = getContext().getString(R.string.wifi_connect_confirm);
        if (!r(this.f56966p0)) {
            return getContext().getString(R.string.wifi_connect_not_support);
        }
        if (!TextUtils.isEmpty(this.f56964n0) && string.contains("%s")) {
            return String.format(string, this.f56964n0);
        }
        try {
            return string.replace("%s", "");
        } catch (Exception unused) {
            return string;
        }
    }

    @Override // net.easyconn.carman.common.base.c2
    protected String f() {
        return r(this.f56966p0) ? getContext().getString(R.string.wifi_connect_confirm_title) : getContext().getString(R.string.wifi_connect_not_support_title);
    }

    public void s(int i7) {
        this.f56966p0 = i7;
    }

    @Override // net.easyconn.carman.common.base.c2, net.easyconn.carman.common.base.d, android.app.Dialog
    public void show() {
        if (r(this.f56966p0)) {
            m();
        } else {
            g();
        }
        super.show();
    }

    public void t(String str) {
        this.f56965o0 = str;
    }

    public void u(String str) {
        this.f56964n0 = str;
    }

    public void v(boolean z6) {
        this.f56967q0 = z6;
    }
}
