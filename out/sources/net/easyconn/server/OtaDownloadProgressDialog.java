package net.easyconn.server;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import net.easyconn.carman.common.base.mirror.DialogContainer;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.utils.GeneralUtil;

/* JADX INFO: loaded from: classes8.dex */
public class OtaDownloadProgressDialog extends MirrorDialog {
    private ImageView btnCancel;
    private LinearLayout ll_show;
    private c mListener;
    private ProgressBar pbSend;
    private TextView tv_confirm;
    private TextView tv_name;
    private TextView tv_per;
    private TextView tv_show;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (OtaDownloadProgressDialog.this.mListener != null) {
                OtaDownloadProgressDialog.this.mListener.a();
            }
        }
    }

    class b extends net.easyconn.carman.common.view.f {
        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (OtaDownloadProgressDialog.this.mListener != null) {
                OtaDownloadProgressDialog.this.mListener.a();
            }
        }
    }

    public interface c {
        void a();
    }

    public OtaDownloadProgressDialog(@NonNull DialogContainer dialogContainer) {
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
        return R.layout.dialog_ota_download_progress;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogWidth() {
        return (int) getResources().getDimension(net.easyconn.carman.common.R.dimen.x850);
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public void initView() {
        this.pbSend = (ProgressBar) findViewById(R.id.progressBarSend);
        this.ll_show = (LinearLayout) findViewById(R.id.layout_show);
        this.tv_show = (TextView) findViewById(R.id.text_show);
        this.tv_per = (TextView) findViewById(R.id.tv_per);
        this.btnCancel = (ImageView) findViewById(R.id.update_cancel);
        this.tv_name = (TextView) findViewById(R.id.tv_name);
        TextView textView = (TextView) findViewById(R.id.text_confirm);
        this.tv_confirm = textView;
        textView.setOnClickListener(new a());
        this.btnCancel.setOnClickListener(new b());
    }

    void onDownloadFinish() {
        this.ll_show.setVisibility(0);
    }

    void onDownloadSuccess() {
        this.ll_show.setVisibility(0);
        this.tv_show.setText(GeneralUtil.getFormatString(getContext().getString(net.easyconn.carman.common.R.string.ec_down_ok)));
    }

    public void setActionListener(c cVar) {
        this.mListener = cVar;
    }

    public void setName(String str) {
        this.tv_name.setText(str);
    }

    void setProgress(int i7) {
        this.pbSend.setProgress(i7);
        this.tv_per.setText(i7 + "%");
    }
}
