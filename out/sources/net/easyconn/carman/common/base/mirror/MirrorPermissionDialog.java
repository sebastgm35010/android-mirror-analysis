package net.easyconn.carman.common.base.mirror;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.easyconn.carman.common.R;
import net.easyconn.carman.utils.OrientationManager;

/* JADX INFO: loaded from: classes7.dex */
public class MirrorPermissionDialog extends MirrorDialog {
    private ConstraintLayout ct_root;
    private ImageView im_content;
    private i2.h mActionListener;
    private TextView tv_title;
    private TextView tv_title_2;

    public MirrorPermissionDialog(@NonNull DialogContainer dialogContainer) {
        super(dialogContainer);
        initView();
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogHeight() {
        return -1;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogLayoutId() {
        return OrientationManager.get().isLand(getContext()) ? R.layout.dialog_mirror_permission : R.layout.dialog_mirror_permission_port;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogWidth() {
        return -1;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public void initView() {
        this.ct_root = (ConstraintLayout) findViewById(R.id.ct_root);
        this.tv_title = (TextView) findViewById(R.id.tv_title);
        this.tv_title_2 = (TextView) findViewById(R.id.tv_title_2);
        this.im_content = (ImageView) findViewById(R.id.im_content);
    }

    public void onThemeChanged() {
    }

    public void setActionListener(i2.h hVar) {
        this.mActionListener = hVar;
    }

    public void setCancelText(String str) {
    }

    public void setCenterEnterText(String str) {
    }

    public void setContent(String str) {
    }

    public void setEnterText(String str) {
    }

    public void setTitle(@StringRes int i7) {
        setTitle(getResources().getString(i7));
    }

    public void setTitle2(@StringRes int i7) {
        setTitle2(getResources().getString(i7));
    }

    public void setCancelText(@StringRes int i7) {
        setCancelText(getResources().getString(i7));
    }

    public void setCenterEnterText(@StringRes int i7) {
        setCenterEnterText(getResources().getString(i7));
    }

    public void setContent(@StringRes int i7) {
        setContent(getResources().getString(i7));
    }

    public void setEnterText(@StringRes int i7) {
        setEnterText(getResources().getString(i7));
    }

    public void setTitle(String str) {
        this.tv_title.setText(str);
    }

    public void setTitle2(String str) {
        this.tv_title_2.setText(str);
    }
}
