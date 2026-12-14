package net.easyconn.carman.common.bluetoothpair;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import net.easyconn.carman.common.base.mirror.DialogContainer;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class BlueToothNoPairDialog extends MirrorDialog {
    public static final String TAG = "BlueToothNoPairDialog";
    private boolean isChecked;
    private ImageView iv_check;
    private LinearLayout ll_checkbox;
    private Context mContext;
    private TextView okText;
    private c onActionListener;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            BlueToothNoPairDialog blueToothNoPairDialog = BlueToothNoPairDialog.this;
            blueToothNoPairDialog.isChecked = !blueToothNoPairDialog.isChecked;
            BlueToothNoPairDialog blueToothNoPairDialog2 = BlueToothNoPairDialog.this;
            blueToothNoPairDialog2.initCheckedState(blueToothNoPairDialog2.isChecked);
            BlueToothNoPairDialog.access$200(BlueToothNoPairDialog.this);
        }
    }

    class b extends net.easyconn.carman.common.view.f {
        b() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (BlueToothNoPairDialog.this.isChecked) {
                SpUtil.put(BlueToothNoPairDialog.this.mContext, BlueToothNoPairDialog.TAG, Boolean.TRUE);
            } else {
                SpUtil.put(BlueToothNoPairDialog.this.mContext, BlueToothNoPairDialog.TAG, Boolean.FALSE);
            }
            BlueToothNoPairDialog.access$200(BlueToothNoPairDialog.this);
            BlueToothNoPairDialog.this.dismiss();
        }
    }

    public interface c {
    }

    public BlueToothNoPairDialog(@NonNull DialogContainer dialogContainer) {
        super(dialogContainer);
    }

    static /* synthetic */ c access$200(BlueToothNoPairDialog blueToothNoPairDialog) {
        blueToothNoPairDialog.getClass();
        return null;
    }

    public static boolean getCheckSatete(Context context) {
        return SpUtil.getBoolean(context, getSaveTag(), false);
    }

    @NonNull
    public static String getSaveTag() {
        return TAG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initCheckedState(boolean z6) {
        if (z6) {
            this.iv_check.setImageResource(R.drawable.cb_selected);
        } else {
            this.iv_check.setImageResource(R.drawable.cb_not_selected);
        }
    }

    private void initListener() {
        this.ll_checkbox.setOnClickListener(new a());
        this.okText.setOnClickListener(new b());
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogLayoutId() {
        return net.easyconn.carman.common.R.layout.dialog_bluetooth_not_pair;
    }

    public void initData(Context context) {
        this.mContext = context;
        boolean z6 = SpUtil.getBoolean(context, getSaveTag(), false);
        this.isChecked = z6;
        initCheckedState(z6);
        initListener();
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public void initView() {
        this.ll_checkbox = (LinearLayout) findViewById(net.easyconn.carman.common.R.id.ll_checkbox);
        this.iv_check = (ImageView) findViewById(net.easyconn.carman.common.R.id.iv_check);
        this.okText = (TextView) findViewById(net.easyconn.carman.common.R.id.tv_ok);
        setCanceledOnTouchOutside(false);
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public void onDismiss() {
        super.onDismiss();
    }

    public void setOnActionListener(c cVar) {
    }
}
