package net.easyconn.carman.common.ftp;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.mirror.DialogContainer;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.common.httpapi.model.CheckUpdateOtaUpdateData;
import net.easyconn.carman.utils.OutlineProvider;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorOtaDownloadCompeteDialog extends MirrorDialog {
    private ListView lvSelect;
    private final MirrorOtaItemAdapter mAdapter;

    @Nullable
    private b mListener;
    private TextView tvEnter;
    private TextView tvTitle;
    private View vBottom;
    private View vRoot;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            MirrorOtaDownloadCompeteDialog.this.dismiss();
            MirrorOtaDownloadCompeteDialog.access$000(MirrorOtaDownloadCompeteDialog.this);
        }
    }

    public interface b {
    }

    public MirrorOtaDownloadCompeteDialog(@NonNull DialogContainer dialogContainer) {
        super(dialogContainer);
        this.mAdapter = new MirrorOtaItemAdapter();
    }

    static /* synthetic */ b access$000(MirrorOtaDownloadCompeteDialog mirrorOtaDownloadCompeteDialog) {
        mirrorOtaDownloadCompeteDialog.getClass();
        return null;
    }

    public void addDownloadCompleteData(@NonNull CheckUpdateOtaUpdateData checkUpdateOtaUpdateData) {
        this.mAdapter.addData(checkUpdateOtaUpdateData);
        int size = this.mAdapter.getDataList().size();
        if (size >= 3) {
            size = 3;
        }
        float fApplyDimension = (int) TypedValue.applyDimension(1, 54.0f, getResources().getDisplayMetrics());
        ViewGroup.LayoutParams layoutParams = this.lvSelect.getLayoutParams();
        layoutParams.height = (int) (fApplyDimension * size);
        this.lvSelect.setLayoutParams(layoutParams);
        this.lvSelect.setAdapter((ListAdapter) this.mAdapter);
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
    public int getDialogLayoutId() {
        return 0;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public void initView() {
        this.vRoot = findViewById(R.id.root_dialog_view);
        this.tvTitle = (TextView) findViewById(R.id.tv_title);
        this.lvSelect = (ListView) findViewById(R.id.lv_select);
        this.vBottom = findViewById(R.id.v_bottom);
        TextView textView = (TextView) findViewById(R.id.tv_enter);
        this.tvEnter = textView;
        textView.setOnClickListener(new a());
        OutlineProvider.clipRoundRect(this.vRoot, net.easyconn.carman.theme.dark.R.dimen.r_2);
    }

    public void setActionListener(b bVar) {
    }

    public void setTitle(@StringRes int i7) {
        this.tvTitle.setText(i7);
    }

    public void setTitle(String str) {
        this.tvTitle.setText(str);
    }
}
