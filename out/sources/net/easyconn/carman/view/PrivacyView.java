package net.easyconn.carman.view;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import net.easyconn.carman.common.base.BaseMainActivity;
import net.easyconn.carman.common.view.NormalWebviewFragment;
import net.easyconn.carman.ec.R;
import net.easyconn.carman.system.view.fragment.StatementFragment;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class PrivacyView extends LinearLayout {
    private TextView btnAgree;
    private TextView btnDisagree;
    private final net.easyconn.carman.common.view.f listener;
    private c privacyPageListener;
    private TextView tvTitle;
    private TextView tvTitleSub;

    class a extends net.easyconn.carman.common.view.f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            int id = view.getId();
            if (id == R.id.btn_agree) {
                if (PrivacyView.this.privacyPageListener == null) {
                    L.w("PrivacyView", "agreeAndNextClick privacyPageListener is null");
                    return;
                } else {
                    PrivacyView.this.privacyPageListener.e();
                    L.d("PrivacyView", "agreeAndNextClick");
                    return;
                }
            }
            if (id == R.id.btn_disagree) {
                if (PrivacyView.this.privacyPageListener == null) {
                    L.w("PrivacyView", "disagreeClick privacyPageListener is null");
                } else {
                    PrivacyView.this.privacyPageListener.a();
                    L.d("PrivacyView", "disagreeClick");
                }
            }
        }
    }

    public class b extends ClickableSpan {
        public b() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            if (PrivacyView.this.getContext() instanceof BaseMainActivity) {
                Bundle bundle = new Bundle();
                bundle.putString("url", v4.a.w());
                NormalWebviewFragment normalWebviewFragment = new NormalWebviewFragment();
                normalWebviewFragment.setArguments(bundle);
                ((BaseMainActivity) PrivacyView.this.getContext()).p(normalWebviewFragment);
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(PrivacyView.this.getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_navy));
            textPaint.setUnderlineText(false);
        }
    }

    public interface c {
        void a();

        void e();
    }

    public class d extends ClickableSpan {
        public d() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            if (PrivacyView.this.getContext() instanceof BaseMainActivity) {
                ((BaseMainActivity) PrivacyView.this.getContext()).p(new StatementFragment());
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(PrivacyView.this.getContext().getResources().getColor(net.easyconn.carman.theme.dark.R.color.c_navy));
            textPaint.setUnderlineText(false);
        }
    }

    public PrivacyView(Context context) {
        super(context);
        this.listener = new a();
        initView(context);
        initListener();
    }

    private void initListener() {
        this.btnAgree.setOnClickListener(this.listener);
        this.btnDisagree.setOnClickListener(this.listener);
    }

    private void initView(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.layout_privacy, (ViewGroup) this, true);
        this.tvTitle = (TextView) viewInflate.findViewById(R.id.tv_title);
        this.tvTitleSub = (TextView) viewInflate.findViewById(R.id.tv_title_sub);
        this.btnAgree = (TextView) viewInflate.findViewById(R.id.btn_agree);
        this.btnDisagree = (TextView) viewInflate.findViewById(R.id.btn_disagree);
        String[] strArr = {context.getString(R.string.permission_title_sub_1), MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + context.getString(net.easyconn.carman.common.R.string.user_privacy_policy) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, context.getString(R.string.and), MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + context.getString(net.easyconn.carman.common.R.string.about_statement) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, context.getString(R.string.permission_title_sub_2)};
        this.tvTitleSub.setMovementMethod(LinkMovementMethod.getInstance());
        this.tvTitleSub.setText(spanTextColorClick(strArr));
        this.tvTitleSub.setHighlightColor(0);
    }

    private SpannableStringBuilder spanTextColorClick(String[] strArr) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = 0;
        for (int i7 = 0; i7 < strArr.length; i7++) {
            spannableStringBuilder.append((CharSequence) strArr[i7]);
            length += strArr[i7].length();
            if (i7 == 1) {
                spannableStringBuilder.setSpan(new b(), length - strArr[i7].length(), length, 33);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(ContextCompat.getColor(getContext(), net.easyconn.carman.theme.dark.R.color.c_navy)), length - strArr[i7].length(), length, 33);
            }
            if (i7 == 3) {
                spannableStringBuilder.setSpan(new d(), length - strArr[i7].length(), length, 33);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(ContextCompat.getColor(getContext(), net.easyconn.carman.theme.dark.R.color.c_navy)), length - strArr[i7].length(), length, 33);
            }
        }
        return spannableStringBuilder;
    }

    public PrivacyView(Context context, c cVar) {
        super(context);
        this.listener = new a();
        this.privacyPageListener = cVar;
        initView(context);
        initListener();
    }

    public PrivacyView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.listener = new a();
    }

    public PrivacyView(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.listener = new a();
    }
}
