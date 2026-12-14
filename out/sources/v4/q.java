package v4;

import android.view.View;
import android.webkit.WebView;
import net.easyconn.carman.common.R;

/* JADX INFO: loaded from: classes8.dex */
public class q extends net.easyconn.carman.common.base.mirror.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WebView f60756b;

    @Override // net.easyconn.carman.common.base.mirror.f
    public String TAG() {
        return "StatementPageLayer";
    }

    @Override // net.easyconn.carman.common.base.mirror.b, net.easyconn.carman.common.base.mirror.f
    public int containerId() {
        return R.id.mirror_full_container;
    }

    @Override // net.easyconn.carman.common.base.mirror.f
    public int getLayoutId() {
        return net.easyconn.carman.system.R.layout.layer_statement_page;
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onCreate(View view) {
        super.onCreate(view);
        WebView webView = (WebView) view.findViewById(net.easyconn.carman.system.R.id.statement_webview);
        this.f60756b = webView;
        webView.setBackgroundColor(0);
        this.f60756b.loadUrl(c5.c.a(getContext()));
    }

    @Override // net.easyconn.carman.common.base.mirror.b
    public void onDestroy() {
        super.onDestroy();
        this.f60756b.destroy();
    }
}
