package net.easyconn.carman.view;

import android.content.Context;
import androidx.annotation.NonNull;
import net.easyconn.carman.common.base.mirror.LayerLargeTitleView;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.utils.TranslucentStatusUtil;

/* JADX INFO: loaded from: classes8.dex */
public class TwinSpacePalaceLauncherGridView extends TwinSpacePalaceGridView {
    private LayerLargeTitleView vTextTitleView;

    public TwinSpacePalaceLauncherGridView(@NonNull Context context) {
        super(context);
        TranslucentStatusUtil.applyStatusBarPadding(findViewById(R.id.cl_root));
        this.vTextTitleView = (LayerLargeTitleView) findViewById(R.id.title_view);
    }

    @Override // net.easyconn.carman.view.TwinSpacePalaceGridView
    public int getLayoutId() {
        return R.layout.view_twin_space_launcher_grid;
    }

    public void setOnTitleActionClickListener(net.easyconn.carman.common.base.mirror.b0 b0Var) {
        if (b0Var != null) {
            this.vTextTitleView.setOnTitleActionClickListener(b0Var);
        }
    }
}
