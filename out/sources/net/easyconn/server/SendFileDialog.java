package net.easyconn.server;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import net.easyconn.carman.common.dialog.VirtualBaseDialog;
import net.easyconn.carman.common.dialog.VirtualDialogLayer;
import net.easyconn.carman.sdk_communication.C2P.ECP_C2P_CLIENT_INFO;
import net.easyconn.carman.sdk_communication.h0;
import net.easyconn.carman.utils.GeneralUtil;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class SendFileDialog extends VirtualBaseDialog {
    static String TAG = "SendFileDialog";
    private ImageView btnCancel;
    private TextView btnSet;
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
            SendFileDialog.access$000(SendFileDialog.this);
        }
    }

    class b extends net.easyconn.carman.common.view.f {
        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            SendFileDialog.access$000(SendFileDialog.this);
        }
    }

    public interface c {
    }

    public SendFileDialog(@NonNull VirtualDialogLayer virtualDialogLayer) {
        super(virtualDialogLayer);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
    }

    static /* synthetic */ c access$000(SendFileDialog sendFileDialog) {
        sendFileDialog.getClass();
        return null;
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public int getDialogHeight() {
        return getContext().toString().contains("Home") ? (int) getContext().getResources().getDimension(net.easyconn.carman.common.R.dimen.x384) : (int) getContext().getResources().getDimension(net.easyconn.carman.common.R.dimen.x484);
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public int getDialogLayoutId() {
        return R.layout.dialog_sendfile_layout;
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public int getDialogWidth() {
        return (int) getResources().getDimension(net.easyconn.carman.common.R.dimen.x850);
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public boolean initBySelf() {
        return true;
    }

    public void initSize(int i7, int i8) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(getDialogLayoutId(), (ViewGroup) null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(Math.max(i7, i8), Math.min(i7, i8));
        layoutParams.gravity = 17;
        addView(viewInflate, layoutParams);
        initView();
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public void initView() {
        this.pbSend = (ProgressBar) findViewById(R.id.progressBarSend);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.layout_show);
        this.ll_show = linearLayout;
        linearLayout.setVisibility(8);
        this.tv_show = (TextView) findViewById(R.id.text_show);
        this.tv_per = (TextView) findViewById(R.id.tv_per);
        this.btnCancel = (ImageView) findViewById(R.id.update_cancel);
        TextView textView = (TextView) findViewById(R.id.update_enter);
        this.btnSet = textView;
        textView.setText(net.easyconn.carman.common.R.string.ec_update_done);
        this.tv_name = (TextView) findViewById(R.id.tv_name);
        TextView textView2 = (TextView) findViewById(R.id.text_confirm);
        this.tv_confirm = textView2;
        textView2.setOnClickListener(new a());
        this.btnSet.setOnClickListener(new b());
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

    public void setActionListener(c cVar) {
    }

    public void setName(String str) {
        this.tv_name.setText(str);
    }

    void setProgress(int i7) {
        this.pbSend.setProgress(i7);
        this.tv_per.setText(i7 + "%");
    }
}
