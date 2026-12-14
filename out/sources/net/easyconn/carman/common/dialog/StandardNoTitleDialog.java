package net.easyconn.carman.common.dialog;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public class StandardNoTitleDialog extends StandardDialog {
    public StandardNoTitleDialog(@NonNull VirtualDialogLayer virtualDialogLayer) {
        super(virtualDialogLayer);
    }

    @Override // net.easyconn.carman.common.dialog.StandardDialog, net.easyconn.carman.common.dialog.VirtualBaseDialog
    public void initView() {
        super.initView();
        this.vTitle.setVisibility(8);
        this.vLineTitle.setVisibility(8);
    }
}
