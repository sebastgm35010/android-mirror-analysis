package net.easyconn.carman.common.httpapi;

import androidx.annotation.Nullable;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.mirror.MirrorStandardDialog;
import net.easyconn.carman.common.base.mirror.d;
import net.easyconn.carman.common.base.x;
import net.easyconn.carman.j;
import net.easyconn.carman.utils.Accounts;
import net.easyconn.carman.utils.L;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes7.dex */
public abstract class HttpCommonApi<R, T> extends HttpApiBase<R, T> {

    /* JADX INFO: renamed from: net.easyconn.carman.common.httpapi.HttpCommonApi$1, reason: invalid class name */
    class AnonymousClass1 implements HttpErrorListener {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onResponseError$0() {
            HttpCommonApi.this.showTokenErrorDialog();
        }

        @Override // net.easyconn.carman.common.httpapi.HttpErrorListener
        public void onResponseError(String str, int i7, String str2) {
            if (i7 == 1015) {
                if (Accounts.isLogin(x.a())) {
                    EventBus.getDefault().post("http_token_error");
                    j.p(new Runnable() { // from class: net.easyconn.carman.common.httpapi.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f55026b.lambda$onResponseError$0();
                        }
                    });
                } else {
                    L.d("HttpApiBase", "not login");
                }
                Accounts.clearUserInfo();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTokenErrorDialog() {
        MirrorStandardDialog mirrorStandardDialog = (MirrorStandardDialog) d.f(MirrorStandardDialog.class);
        if (mirrorStandardDialog != null) {
            mirrorStandardDialog.setContent(R.string.dialog_token_error);
            mirrorStandardDialog.setCenterEnterText(R.string.dialog_sure);
            mirrorStandardDialog.show();
        }
    }

    @Override // net.easyconn.carman.common.httpapi.HttpApiBase
    @Nullable
    protected HttpErrorListener getHttpErrorListener() {
        return new AnonymousClass1();
    }
}
