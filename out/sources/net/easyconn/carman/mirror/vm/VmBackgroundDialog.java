package net.easyconn.carman.mirror.vm;

import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import net.easyconn.carman.common.base.mirror.DialogContainer;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.utils.OutlineProvider;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class VmBackgroundDialog extends MirrorDialog {
    private CheckBox cbRemind;
    private TextView tvContent;
    private TextView tvEnter;
    private TextView tvTitle;
    private View vRoot;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            VmBackgroundDialog.this.dismiss();
        }
    }

    public VmBackgroundDialog(@NonNull DialogContainer dialogContainer) {
        super(dialogContainer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(CompoundButton compoundButton, boolean z6) {
        SpUtil.put(getContext(), "sp_show_vm_background", Boolean.valueOf(z6));
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogLayoutId() {
        return R.layout.layer_vm_background;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public void initView() {
        this.vRoot = findViewById(R.id.csl_root);
        this.tvTitle = (TextView) findViewById(R.id.tv_title);
        this.tvContent = (TextView) findViewById(R.id.tv_content);
        this.tvEnter = (TextView) findViewById(R.id.tv_enter);
        this.cbRemind = (CheckBox) findViewById(R.id.cb_do_not_remind);
        this.tvContent.setText(getContext().getString(net.easyconn.carman.common.R.string.vm_background_show_text));
        this.cbRemind.setChecked(SpUtil.getBoolean(getContext(), "sp_show_vm_background", false));
        this.cbRemind.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.easyconn.carman.mirror.vm.n
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z6) {
                this.f56196a.lambda$initView$0(compoundButton, z6);
            }
        });
        this.tvEnter.setOnClickListener(new a());
        OutlineProvider.clipRoundRect(this.vRoot, net.easyconn.carman.theme.dark.R.dimen.r_2);
    }
}
