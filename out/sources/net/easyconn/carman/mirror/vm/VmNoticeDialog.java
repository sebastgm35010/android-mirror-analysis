package net.easyconn.carman.mirror.vm;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import java.util.Iterator;
import net.easyconn.carman.bridge.VMBridge;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.mirror.DialogContainer;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.common.httpapi.HttpConstants;
import net.easyconn.carman.common.view.NormalWebView;
import net.easyconn.carman.mirror.PalaceGridItemLocal;
import net.easyconn.carman.utils.Config;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.OrientationManager;
import net.easyconn.carman.utils.OutlineProvider;

/* JADX INFO: loaded from: classes7.dex */
public class VmNoticeDialog extends MirrorDialog {
    private static final String TAG = "VmNoticeDialog";
    private CheckBox cbAgree;
    private View.OnClickListener onCloseClickListener;
    private View.OnClickListener onOkClickListener;
    private TextView tvAgree;
    private TextView tvClose;
    private TextView tvNotice;
    private TextView tvOk;
    private TextView tvTitle;
    private LinearLayout vLinearLayout;
    private ConstraintLayout vgDialog;

    class a implements NormalWebView.d {
        a() {
        }

        @Override // net.easyconn.carman.common.view.NormalWebView.d
        public void a(String str) {
            VmNoticeDialog.this.tvTitle.setText(str);
        }

        @Override // net.easyconn.carman.common.view.NormalWebView.d
        public void b() {
        }

        @Override // net.easyconn.carman.common.view.NormalWebView.d
        public boolean c(NormalWebView normalWebView, String str) {
            return false;
        }

        @Override // net.easyconn.carman.common.view.NormalWebView.d
        public void d(String str, String str2) {
            L.d(VmNoticeDialog.TAG, "onPageFinished: " + str2);
        }
    }

    class b extends ClickableSpan {
        b() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            VmNoticeDialog.this.cbAgree.setChecked(!VmNoticeDialog.this.cbAgree.isChecked());
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setUnderlineText(false);
        }
    }

    class c extends ClickableSpan {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ NormalWebView f56087b;

        c(NormalWebView normalWebView) {
            this.f56087b = normalWebView;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            this.f56087b.loadUrl(VmNoticeDialog.this.getInstructionUrl());
            VmNoticeDialog.this.tvOk.setVisibility(8);
            VmNoticeDialog.this.vLinearLayout.setVisibility(8);
            VmNoticeDialog.this.tvNotice.setVisibility(8);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setUnderlineText(false);
        }
    }

    private class d {
        private d() {
        }

        @JavascriptInterface
        public String getVmLimitWhiteList() {
            StringBuilder sb = new StringBuilder();
            Iterator it = o0.q().o().iterator();
            while (it.hasNext()) {
                sb.append(((VMBridge.VmAppLimitInfo) it.next()).appName);
            }
            L.d(VmNoticeDialog.TAG, "getVmLimitWhiteList :" + ((Object) sb));
            return sb.toString();
        }

        /* synthetic */ d(VmNoticeDialog vmNoticeDialog, a aVar) {
            this();
        }
    }

    public VmNoticeDialog(@NonNull DialogContainer dialogContainer) {
        super(dialogContainer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public String getInstructionUrl() {
        HttpConstants.getLanguageSuffix(net.easyconn.carman.common.base.x.a());
        return getUrlPrefix() + "/file/twinspace/ov/instruction_detail.html" + getUrlParams();
    }

    @NonNull
    private String getUrl() {
        return getUrlPrefix() + "/file/twinspace/ov/instruction_summary.html" + getUrlParams();
    }

    private String getUrlParams() {
        int i7 = getResources().getDisplayMetrics().densityDpi;
        String str = "?language=" + HttpConstants.getLanguageSuffix(net.easyconn.carman.common.base.x.a()) + "&dpi=" + i7;
        L.d(TAG, "url param is: " + str);
        return str;
    }

    private String getUrlPrefix() {
        return Config.get().isSandbox() ? "https://carbitpublicsandboxstoreh.carbit.cn" : "https://carbitpublicprodstoreh.carbit.cn";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        CheckBox checkBox = this.cbAgree;
        checkBox.setChecked(!checkBox.isChecked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(NormalWebView normalWebView, View view) {
        normalWebView.loadUrl(getInstructionUrl());
        this.tvOk.setVisibility(8);
        this.vLinearLayout.setVisibility(8);
        this.tvNotice.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$2(NormalWebView normalWebView, View view) {
        View.OnClickListener onClickListener = this.onCloseClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        if (!normalWebView.canGoBack()) {
            dismiss();
            return;
        }
        normalWebView.goBack();
        this.tvOk.setVisibility(0);
        this.vLinearLayout.setVisibility(0);
        this.tvNotice.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$3(CompoundButton compoundButton, boolean z6) {
        this.tvOk.setAlpha(z6 ? 1.0f : 0.2f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$4(View view) {
        if (!this.cbAgree.isChecked()) {
            net.easyconn.carman.common.base.mirror.v.e(R.string.vm_notice_attention);
            return;
        }
        View.OnClickListener onClickListener = this.onOkClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
            dismiss();
        }
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogHeight() {
        return -1;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogLayoutId() {
        return OrientationManager.get().isLand(getContext()) ? net.easyconn.carman.ec.R.layout.layer_vm_notice_new_land : net.easyconn.carman.ec.R.layout.layer_vm_notice_new;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogWidth() {
        return -1;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public void initView() {
        this.tvTitle = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_title);
        final NormalWebView normalWebView = (NormalWebView) findViewById(net.easyconn.carman.ec.R.id.web_view);
        normalWebView.setOnWebViewActionListener(new a());
        normalWebView.addJavascriptInterface(new d(this, null), PalaceGridItemLocal.KEY_PHONE);
        normalWebView.loadUrl(getUrl());
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(net.easyconn.carman.ec.R.id.vg_dialog);
        this.vgDialog = constraintLayout;
        OutlineProvider.clipRoundRect((View) constraintLayout, net.easyconn.carman.theme.dark.R.dimen.r_2);
        this.cbAgree = (CheckBox) findViewById(net.easyconn.carman.ec.R.id.cb_agree);
        this.tvAgree = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_agree);
        this.vLinearLayout = (LinearLayout) findViewById(net.easyconn.carman.ec.R.id.lineout_line);
        this.tvNotice = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_notice);
        this.tvClose = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_close);
        this.tvOk = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_ok);
        this.vLinearLayout.setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.mirror.vm.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f56179b.lambda$initView$0(view);
            }
        });
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String string = getContext().getString(R.string.vm_notice_know);
        String string2 = getContext().getString(R.string.vm_notice_for_use);
        int length = string.length();
        int length2 = string2.length() + length;
        spannableStringBuilder.append((CharSequence) string).append((CharSequence) string2);
        spannableStringBuilder.setSpan(new b(), 0, length, 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(ContextCompat.getColor(getContext(), net.easyconn.carman.theme.dark.R.color.c_t1)), 0, length, 34);
        spannableStringBuilder.setSpan(new c(normalWebView), length, length2, 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(ContextCompat.getColor(getContext(), net.easyconn.carman.theme.dark.R.color.c_navy)), length, length2, 34);
        this.tvAgree.setMovementMethod(LinkMovementMethod.getInstance());
        this.tvAgree.setHighlightColor(0);
        this.tvAgree.setText(spannableStringBuilder);
        this.tvNotice.setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.mirror.vm.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f56182b.lambda$initView$1(normalWebView, view);
            }
        });
        this.tvClose.setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.mirror.vm.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f56188b.lambda$initView$2(normalWebView, view);
            }
        });
        this.cbAgree.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.easyconn.carman.mirror.vm.l0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z6) {
                this.f56194a.lambda$initView$3(compoundButton, z6);
            }
        });
        this.tvOk.setOnClickListener(new View.OnClickListener() { // from class: net.easyconn.carman.mirror.vm.m0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f56195b.lambda$initView$4(view);
            }
        });
    }

    public void setOnCloseClickListener(View.OnClickListener onClickListener) {
        this.onCloseClickListener = onClickListener;
    }

    public void setOnOkClickListener(View.OnClickListener onClickListener) {
        this.onOkClickListener = onClickListener;
    }

    public void setPerformText(CharSequence charSequence) {
        this.tvOk.setText(charSequence);
    }
}
