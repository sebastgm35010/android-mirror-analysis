package net.easyconn.carman.google.map.dialog;

import android.annotation.SuppressLint;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import net.easyconn.carman.common.base.mirror.DialogContainer;
import net.easyconn.carman.common.base.mirror.MirrorDialog;
import net.easyconn.carman.common.view.f;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.utils.ImageUtils;
import net.easyconn.carman.view.h;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public class GoogleMapsSatisfactionSurveyDialog extends MirrorDialog {
    public static String SHOW_MAPS_SATISFACTION_DIALOG = "SHOW_MAPS_SATISFACTION_DIALOG";
    public static String SUMBIT_HELP_DIALOG = "SUMBIT_HELP_DIALOG";
    private static String TAG = "GoogleMapsSatisfactionSurveyDialog";
    private b onBtnEventCallback;
    private TextView tv_enter_later;
    private TextView vCenterEnter;
    private TextView vContent;
    private TextView vContent2;

    class a extends f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            if (view.getId() == R.id.tv_center_enter) {
                if (GoogleMapsSatisfactionSurveyDialog.this.onBtnEventCallback != null) {
                    GoogleMapsSatisfactionSurveyDialog.this.onBtnEventCallback.onConfirm();
                }
            } else if ((view.getId() == R.id.tv_enter_later || view.getId() == R.id.view_space) && GoogleMapsSatisfactionSurveyDialog.this.onBtnEventCallback != null) {
                GoogleMapsSatisfactionSurveyDialog.this.onBtnEventCallback.onCancel();
            }
        }
    }

    public interface b {
        void onCancel();

        void onConfirm();
    }

    public GoogleMapsSatisfactionSurveyDialog(@NonNull DialogContainer dialogContainer) {
        super(dialogContainer);
        View viewInflate = LayoutInflater.from(getContext()).inflate(getDialogLayoutId(), (ViewGroup) null);
        addView(viewInflate, new FrameLayout.LayoutParams(getDialogWidth(), getDialogHeight()));
        viewInflate.setClickable(true);
        initView();
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogHeight() {
        return -1;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogLayoutId() {
        return R.layout.dialog_google_satisfaction_survey;
    }

    @Override // net.easyconn.carman.common.base.mirror.MirrorDialog
    public int getDialogWidth() {
        return -1;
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
    public void initView() {
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.fl_content);
        this.vContent = (TextView) findViewById(R.id.tv_content);
        this.vContent2 = (TextView) findViewById(R.id.tv_content_2);
        this.vCenterEnter = (TextView) findViewById(R.id.tv_center_enter);
        this.tv_enter_later = (TextView) findViewById(R.id.tv_enter_later);
        View viewFindViewById = findViewById(R.id.view_space);
        a aVar = new a();
        this.vCenterEnter.setOnClickListener(aVar);
        this.tv_enter_later.setOnClickListener(aVar);
        viewFindViewById.setOnClickListener(aVar);
        viewGroup.setBackground(new h(ImageUtils.drawableToBitmap(ContextCompat.getDrawable(getContext(), net.easyconn.carman.theme.dark.R.drawable.theme_ivi_question_img_popbg)), TypedValue.applyDimension(1, 24.0f, getResources().getDisplayMetrics())));
        this.vContent.setTextColor(ContextCompat.getColor(getContext(), net.easyconn.carman.theme.dark.R.color.P_Text_Main));
        this.vContent2.setTextColor(ContextCompat.getColor(getContext(), net.easyconn.carman.theme.dark.R.color.P_Text_Scend));
        this.tv_enter_later.setTextColor(ContextCompat.getColor(getContext(), net.easyconn.carman.theme.dark.R.color.P_Text_Scend));
        this.vCenterEnter.setBackground(ContextCompat.getDrawable(getContext(), net.easyconn.carman.theme.dark.R.drawable.vm2_help_button_bg));
        this.vCenterEnter.setTextColor(ContextCompat.getColor(getContext(), net.easyconn.carman.theme.dark.R.color.P_Button_Text));
    }

    public void setCancleText(String str) {
        this.tv_enter_later.setText(str);
    }

    public void setContent(String str, String str2) {
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(ContextCompat.getColor(getContext(), net.easyconn.carman.theme.dark.R.color.P_Space));
        ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(ContextCompat.getColor(getContext(), net.easyconn.carman.theme.dark.R.color.P_Text_Main));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        spannableStringBuilder.append((CharSequence) MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        int length = spannableStringBuilder.length();
        spannableStringBuilder.setSpan(foregroundColorSpan, 0, length, 33);
        spannableStringBuilder.append((CharSequence) str2);
        spannableStringBuilder.setSpan(foregroundColorSpan2, length, spannableStringBuilder.length(), 33);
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
