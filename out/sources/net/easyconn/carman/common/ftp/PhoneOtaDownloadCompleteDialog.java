package net.easyconn.carman.common.ftp;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.dialog.VirtualBaseDialog;
import net.easyconn.carman.common.dialog.VirtualDialogLayer;
import net.easyconn.carman.common.httpapi.model.CheckUpdateOtaUpdateData;

/* JADX INFO: loaded from: classes7.dex */
public class PhoneOtaDownloadCompleteDialog extends VirtualBaseDialog {
    private final z mAdapter;
    private b mListener;
    private TextView vEnter;
    private ListView vListView;
    private View vRoot;
    private TextView vTitle;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            PhoneOtaDownloadCompleteDialog.this.dismiss();
            PhoneOtaDownloadCompleteDialog.access$000(PhoneOtaDownloadCompleteDialog.this);
        }
    }

    public interface b {
    }

    public PhoneOtaDownloadCompleteDialog(@NonNull VirtualDialogLayer virtualDialogLayer) {
        super(virtualDialogLayer);
        this.mAdapter = new z();
    }

    static /* synthetic */ b access$000(PhoneOtaDownloadCompleteDialog phoneOtaDownloadCompleteDialog) {
        phoneOtaDownloadCompleteDialog.getClass();
        return null;
    }

    public void addDownloadCompleteData(@NonNull CheckUpdateOtaUpdateData checkUpdateOtaUpdateData) {
        this.mAdapter.a(checkUpdateOtaUpdateData);
        int size = this.mAdapter.b().size();
        if (size >= 2) {
            size = 2;
        }
        float fApplyDimension = (int) TypedValue.applyDimension(1, 80.0f, getResources().getDisplayMetrics());
        ViewGroup.LayoutParams layoutParams = this.vListView.getLayoutParams();
        layoutParams.height = (int) (fApplyDimension * size);
        this.vListView.setLayoutParams(layoutParams);
        this.vListView.setAdapter((ListAdapter) this.mAdapter);
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public boolean cancelable() {
        return false;
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public boolean canceledOnTouchOutside() {
        return false;
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public int getDialogHeight() {
        return -2;
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public int getDialogLayoutId() {
        return 0;
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public int getDialogWidth() {
        return -1;
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public void initView() {
        this.vRoot = findViewById(R.id.root_dialog_view);
        this.vTitle = (TextView) findViewById(R.id.tv_title);
        this.vListView = (ListView) findViewById(R.id.lv_select);
        TextView textView = (TextView) findViewById(R.id.tv_enter);
        this.vEnter = textView;
        textView.setOnClickListener(new a());
    }

    @Override // net.easyconn.carman.common.dialog.VirtualBaseDialog
    public void onDismiss() {
        super.onDismiss();
    }

    public void runDismissAnimator(@NonNull Runnable runnable) {
        runnable.run();
    }

    public void runShowAnimator() {
    }

    public void setActionListener(b bVar) {
    }

    public void setTitle(@StringRes int i7) {
        this.vTitle.setText(i7);
    }

    public void setTitle(String str) {
        this.vTitle.setText(str);
    }
}
