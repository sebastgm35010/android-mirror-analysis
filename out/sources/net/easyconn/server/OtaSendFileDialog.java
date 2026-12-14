package net.easyconn.server;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import net.easyconn.carman.common.base.mirror.DialogContainer;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.utils.GeneralUtil;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class OtaSendFileDialog extends MirrorDialog {
    private static final String TAG = "OtaSendFileDialog";
    private LinearLayout ll_show;
    private b mListener;
    private ProgressBar pbSend;
    private TextView tv_confirm;
    private TextView tv_per;
    private TextView tv_show;
    private TextView vVersionName;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (OtaSendFileDialog.this.mListener != null) {
                OtaSendFileDialog.this.mListener.a();
            }
        }
    }

    public interface b {
        void a();
    }

    public OtaSendFileDialog(@NonNull DialogContainer dialogContainer) {
        super(dialogContainer);
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public boolean cancelable() {
        return false;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public boolean canceledOnTouchOutside() {
        return false;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogHeight() {
        return -2;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogLayoutId() {
        return R.layout.dialog_ota_send_file;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogWidth() {
        return (int) getResources().getDimension(net.easyconn.carman.common.R.dimen.x850);
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public void initView() {
        this.pbSend = (ProgressBar) findViewById(R.id.progressBarSend);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.layout_show);
        this.ll_show = linearLayout;
        linearLayout.setVisibility(8);
        this.tv_show = (TextView) findViewById(R.id.text_show);
        this.tv_per = (TextView) findViewById(R.id.tv_per);
        this.vVersionName = (TextView) findViewById(R.id.tv_name);
        TextView textView = (TextView) findViewById(R.id.text_confirm);
        this.tv_confirm = textView;
        textView.setOnClickListener(new a());
        ((TextView) findViewById(R.id.update_title)).setText(GeneralUtil.getFormatString(getContext().getString(net.easyconn.carman.common.R.string.ec_send_title)));
    }

    void onDownloadFinish() {
        this.ll_show.setVisibility(0);
    }

    void onDownloadSuccess() {
        this.ll_show.setVisibility(0);
        try {
            ECP_C2P_CLIENT_INFO ecp_c2p_client_infoM = h0.k(getContext()).m().M();
            if (ecp_c2p_client_infoM == null || !ecp_c2p_client_infoM.J()) {
                this.tv_show.setText(GeneralUtil.getFormatString(getContext().getString(net.easyconn.carman.common.R.string.ec_send_ok2)));
            } else {
                this.tv_show.setText(net.easyconn.carman.common.R.string.ec_send_ok);
            }
        } catch (Exception e7) {
            L.e(TAG, e7);
            this.tv_show.setText(net.easyconn.carman.common.R.string.ec_send_ok);
        }
    }

    public void setActionListener(b bVar) {
        this.mListener = bVar;
    }

    void setProgress(int i7) {
        this.pbSend.setProgress(i7);
        this.tv_per.setText(i7 + "%");
    }

    public void setVersionName(String str) {
        this.vVersionName.setText(str);
    }
}
