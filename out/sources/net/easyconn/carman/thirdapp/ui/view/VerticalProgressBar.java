package net.easyconn.carman.thirdapp.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import net.easyconn.carman.thirdapp.R;

/* JADX INFO: loaded from: classes8.dex */
public class VerticalProgressBar extends RelativeLayout {
    private ProgressBar pb_progress;
    private TextView tv_status;

    public VerticalProgressBar(Context context) {
        super(context);
        init(context);
    }

    private void init(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.view_thirdapp_progress, (ViewGroup) this, false);
        this.tv_status = (TextView) viewInflate.findViewById(R.id.tv_app_status);
        this.pb_progress = (ProgressBar) viewInflate.findViewById(R.id.pb_app_progress);
        addView(viewInflate);
    }

    public void fillData(String str, int i7) {
        this.tv_status.setText(str);
        if (i7 >= 0) {
            this.pb_progress.setProgress(i7);
        } else {
            this.pb_progress.setProgress(0);
        }
    }

    public VerticalProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }
}
