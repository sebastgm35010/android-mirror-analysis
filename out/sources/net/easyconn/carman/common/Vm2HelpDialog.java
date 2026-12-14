package net.easyconn.carman.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import net.easyconn.carman.common.base.mirror.DialogContainer;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.utils.ImageUtils;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.view.cover.H5PersonalNormalWebCover;

/* JADX INFO: loaded from: classes7.dex */
public class Vm2HelpDialog extends MirrorDialog {
    public static final int MAX_CONNECT_COUNT = 3;
    public static final String OPEN_VM2_CONNECT_COUNT = "OPEN_VM2_CONNECT_COUNT";
    public static final String SHOW_VM2_HELP_DIALOG = "SHOW_VM2_HELP_DIALOG";
    public static final String SUMBIT_HELP_DIALOG = "SUMBIT_HELP_DIALOG";
    private static final String TAG = "Vm2HelpDialog";
    private Context mContext;
    private b onBtnEventCallback;
    private TextView tv_enter_later;
    private TextView vCenterEnter;
    private TextView vContent;
    private TextView vContent2;

    class a extends net.easyconn.carman.common.view.f {

        /* JADX INFO: renamed from: net.easyconn.carman.common.Vm2HelpDialog$a$a, reason: collision with other inner class name */
        class C0278a implements b {
            C0278a() {
            }

            @Override // net.easyconn.carman.common.Vm2HelpDialog.b
            public void onConfirm() {
                Vm2HelpDialog.this.dismiss();
                Vm2HelpDialog.this.mContext = null;
            }
        }

        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            Vm2HelpDialog.this.dismiss();
            Vm2HelpDialog.this.mContext = null;
            if (view.getId() == R.id.tv_center_enter) {
                Bundle bundle = new Bundle();
                bundle.putString("url", HttpConstants.getVm2HelpPageUrl());
                bundle.putString(H5PersonalNormalWebCover.KEY_TITLE, Vm2HelpDialog.this.getContext().getString(R.string.questionnaire));
                bundle.putBoolean("KEY_IS_CENTER", true);
                bundle.putBoolean("key_use_keyboard", true);
                bundle.putBoolean("key_show_close_button", false);
                L.d(Vm2HelpDialog.TAG, "getVm2HelpPageUrl:" + HttpConstants.getVm2HelpPageUrl());
                v3.j jVar = new v3.j();
                jVar.E(new C0278a());
                net.easyconn.carman.common.base.mirror.h.f().j().l(jVar, bundle);
            }
        }
    }

    public interface b {
        void onConfirm();
    }

    public Vm2HelpDialog(@NonNull DialogContainer dialogContainer) {
        super(dialogContainer);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 80;
        View viewInflate = LayoutInflater.from(getContext()).inflate(getDialogLayoutId(), (ViewGroup) null);
        addView(viewInflate, layoutParams);
        viewInflate.setClickable(true);
        initView();
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogLayoutId() {
        return R.layout.dialog_vm2_help_dialog;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getShadeColor() {
        return net.easyconn.carman.theme.dark.R.color.C_Pop_Mask;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public boolean initBySelf() {
        return true;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    @SuppressLint({"UseCompatLoadingForDrawables"})
    public void initView() {
        findViewById(R.id.view_space);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.fl_content);
        findViewById(R.id.cl_root);
        this.vContent = (TextView) findViewById(R.id.tv_content);
        this.vContent2 = (TextView) findViewById(R.id.tv_content_2);
        this.vCenterEnter = (TextView) findViewById(R.id.tv_center_enter);
        this.tv_enter_later = (TextView) findViewById(R.id.tv_enter_later);
        a aVar = new a();
        this.vCenterEnter.setOnClickListener(aVar);
        this.tv_enter_later.setOnClickListener(aVar);
        viewGroup.setBackground(new net.easyconn.carman.view.h(ImageUtils.drawableToBitmap(getContext().getDrawable(net.easyconn.carman.theme.dark.R.drawable.bg_phone_vm2_help)), TypedValue.applyDimension(1, 24.0f, getResources().getDisplayMetrics())));
        this.vContent.setTextColor(getContext().getColor(net.easyconn.carman.theme.dark.R.color.P_Text_Main));
        this.vContent2.setTextColor(getContext().getColor(net.easyconn.carman.theme.dark.R.color.P_Text_Scend));
        this.tv_enter_later.setTextColor(getContext().getColor(net.easyconn.carman.theme.dark.R.color.P_Text_Scend));
        this.vCenterEnter.setBackground(getContext().getDrawable(net.easyconn.carman.theme.dark.R.drawable.vm2_help_button_bg));
        this.vCenterEnter.setTextColor(getContext().getColor(net.easyconn.carman.theme.dark.R.color.P_Button_Text));
    }

    public void setCancleText(String str) {
        this.tv_enter_later.setText(str);
    }

    public void setContent(String str) {
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(getContext().getColor(net.easyconn.carman.theme.dark.R.color.P_Space));
        ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(getContext().getColor(net.easyconn.carman.theme.dark.R.color.P_Text_Main));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(foregroundColorSpan, 0, 4, 33);
        spannableStringBuilder.setSpan(foregroundColorSpan2, 4, this.vContent.getText().length(), 33);
        this.vContent.setText(spannableStringBuilder);
    }

    public void setContent2(String str) {
        this.vContent2.setText(str);
    }

    public void setEnterText(String str) {
        this.vCenterEnter.setText(str);
    }

    public void setOnBtnEventCallback(b bVar) {
        this.onBtnEventCallback = bVar;
    }
}
