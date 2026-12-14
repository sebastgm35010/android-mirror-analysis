package net.easyconn.carman.system.ota;

import android.R;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import net.easyconn.carman.common.httpapi.model.CheckUpdateOtaUpdateData;
import net.easyconn.carman.utils.OutlineProvider;

/* JADX INFO: loaded from: classes8.dex */
public class LayerOtaDownloadView extends FrameLayout {
    private ProgressBar vProgress;
    private TextView vStatus;

    public LayerOtaDownloadView(Context context) {
        this(context, null);
    }

    private Drawable createStandardBackground() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, new ColorDrawable(getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_navy_p, getContext().getTheme())));
        stateListDrawable.addState(new int[0], new ColorDrawable(getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_navy, getContext().getTheme())));
        return stateListDrawable;
    }

    public void setData(CheckUpdateOtaUpdateData checkUpdateOtaUpdateData) {
        int status = checkUpdateOtaUpdateData.getStatus();
        if (status == 1) {
            this.vProgress.setVisibility(8);
            this.vStatus.setVisibility(0);
            this.vStatus.setText(net.easyconn.carman.common.R.string.applist_update);
            this.vStatus.setTextColor(getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t1, getContext().getTheme()));
            this.vStatus.setBackground(createStandardBackground());
            return;
        }
        if (status == 2) {
            this.vProgress.setVisibility(8);
            this.vStatus.setVisibility(0);
            this.vStatus.setText(net.easyconn.carman.common.R.string.ota_status_waiting);
            this.vStatus.setTextColor(getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t1, getContext().getTheme()));
            this.vStatus.setBackground(createStandardBackground());
            return;
        }
        if (status == 3) {
            this.vProgress.setVisibility(0);
            this.vProgress.setProgress((int) checkUpdateOtaUpdateData.getProgress());
            this.vStatus.setVisibility(0);
            this.vStatus.setText(checkUpdateOtaUpdateData.getShowProgress());
            this.vStatus.setTextColor(getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t1, getContext().getTheme()));
            this.vStatus.setBackgroundColor(0);
            return;
        }
        if (status == 4) {
            this.vProgress.setVisibility(0);
            this.vProgress.setProgress((int) checkUpdateOtaUpdateData.getProgress());
            this.vStatus.setVisibility(0);
            this.vStatus.setText(net.easyconn.carman.common.R.string.ota_status_continue);
            this.vStatus.setTextColor(getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t1, getContext().getTheme()));
            this.vStatus.setBackgroundColor(0);
            return;
        }
        if (status != 5) {
            return;
        }
        this.vProgress.setVisibility(8);
        this.vStatus.setVisibility(0);
        this.vStatus.setText(net.easyconn.carman.common.R.string.ota_status_completed);
        this.vStatus.setTextColor(getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_t2, getContext().getTheme()));
        this.vStatus.setBackgroundColor(getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_b3_p, getContext().getTheme()));
    }

    public LayerOtaDownloadView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LayerOtaDownloadView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        View.inflate(context, net.easyconn.carman.system.R.layout.layer_view_ota_download, this);
        this.vProgress = (ProgressBar) findViewById(net.easyconn.carman.system.R.id.pb_progress);
        TextView textView = (TextView) findViewById(net.easyconn.carman.system.R.id.tv_status);
        this.vStatus = textView;
        OutlineProvider.clipRoundRect((View) textView, net.easyconn.carman.theme.dark.R.dimen.r_3);
    }
}
