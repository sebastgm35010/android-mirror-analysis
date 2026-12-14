package net.easyconn.server.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import net.easyconn.server.R;

/* JADX INFO: loaded from: classes8.dex */
public class OtaDownloadView extends RelativeLayout {
    private ProgressBar pbProgress;
    private TextView tvStatus;

    public OtaDownloadView(Context context) {
        super(context);
        initView(context);
    }

    private void initView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.view_ota_download, (ViewGroup) null);
        addView(viewInflate);
        this.pbProgress = (ProgressBar) viewInflate.findViewById(R.id.pb_progress);
        this.tvStatus = (TextView) viewInflate.findViewById(R.id.tv_status);
    }

    public void setPbProgress(int i7) {
        this.pbProgress.setProgress(i7);
    }

    public void setStatusText(String str) {
        this.tvStatus.setText(str);
    }

    public OtaDownloadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    public OtaDownloadView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        initView(context);
    }
}
