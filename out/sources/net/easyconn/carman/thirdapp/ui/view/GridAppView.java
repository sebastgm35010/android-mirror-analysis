package net.easyconn.carman.thirdapp.ui.view;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.common.base.BaseProjectableActivity;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes8.dex */
public class GridAppView extends RelativeLayout {
    private static final String TAG = "GridAppView";
    private CheckBox cb_screen;
    private Context context;

    @Nullable
    private Boolean isLand;
    private ImageView iv_app_icon;
    private ImageView iv_delete_app;
    private int position;
    private RelativeLayout rl_center1;
    private RelativeLayout rl_center2;
    private RelativeLayout rl_main;
    private TextView tv_app_name;
    private TextView tv_desc;

    public GridAppView(Context context) {
        super(context);
        this.context = context;
        initView();
    }

    private void initView() {
        L.p(TAG, "inint view");
        this.rl_main = this;
        ImageView imageView = new ImageView(this.context);
        this.iv_app_icon = imageView;
        imageView.setId(R.id.thirdAppIcon);
        this.rl_main.addView(this.iv_app_icon);
        ImageView imageView2 = new ImageView(this.context);
        this.iv_delete_app = imageView2;
        this.rl_main.addView(imageView2);
        RelativeLayout relativeLayout = new RelativeLayout(this.context);
        this.rl_center1 = relativeLayout;
        this.rl_main.addView(relativeLayout);
        TextView textView = new TextView(this.context);
        this.tv_app_name = textView;
        textView.setSingleLine();
        this.tv_app_name.setEllipsize(TextUtils.TruncateAt.END);
        this.rl_center1.addView(this.tv_app_name);
        RelativeLayout relativeLayout2 = new RelativeLayout(this.context);
        this.rl_center2 = relativeLayout2;
        this.rl_main.addView(relativeLayout2);
        CheckBox checkBox = new CheckBox(this.context);
        this.cb_screen = checkBox;
        checkBox.setButtonDrawable(new ColorDrawable(0));
        this.cb_screen.setBackgroundResource(net.easyconn.carman.theme.dark.R.drawable.checkbox_normal);
        this.cb_screen.setClickable(false);
        this.cb_screen.setId(R.id.thirdAppCheck);
        this.rl_center2.addView(this.cb_screen);
        TextView textView2 = new TextView(this.context);
        this.tv_desc = textView2;
        textView2.setText(R.string.adaptation_to_horizontal_screen);
        this.rl_center2.addView(this.tv_desc);
        lambda$onAttachedToWindow$0();
    }

    private synchronized void showLayout(boolean z6) {
        try {
            if (z6) {
                ViewGroup.LayoutParams layoutParams = this.rl_main.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = new AbsListView.LayoutParams(((BaseActivity) this.context).c0(), ((BaseActivity) this.context).a0());
                } else {
                    layoutParams.width = ((BaseActivity) this.context).c0();
                    layoutParams.height = ((BaseActivity) this.context).a0();
                }
                this.rl_main.setLayoutParams(layoutParams);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) getResources().getDimension(R.dimen.x210), (int) getResources().getDimension(R.dimen.x210));
                layoutParams2.addRule(15);
                layoutParams2.leftMargin = (int) getResources().getDimension(R.dimen.x60);
                this.iv_app_icon.setLayoutParams(layoutParams2);
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((int) getResources().getDimension(R.dimen.x86), (int) getResources().getDimension(R.dimen.x86));
                layoutParams3.addRule(11);
                layoutParams3.addRule(10);
                this.iv_delete_app.setLayoutParams(layoutParams3);
                RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams((int) getResources().getDimension(R.dimen.x300), -1);
                layoutParams4.leftMargin = (int) getResources().getDimension(R.dimen.x300);
                layoutParams4.addRule(15);
                this.rl_center1.setLayoutParams(layoutParams4);
                RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams((int) getResources().getDimension(R.dimen.x270), (int) getResources().getDimension(R.dimen.x80));
                layoutParams5.addRule(15);
                this.tv_app_name.setLayoutParams(layoutParams5);
                this.tv_app_name.setGravity(3);
                this.tv_app_name.setTextColor(Color.parseColor("#ffffff"));
                this.tv_app_name.setTextSize(0, getResources().getDimension(R.dimen.x54));
                RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams6.addRule(15);
                layoutParams6.addRule(1, R.id.thirdAppIcon);
                this.rl_center2.setLayoutParams(layoutParams6);
                RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams((int) getResources().getDimension(R.dimen.x90), (int) getResources().getDimension(R.dimen.x90));
                layoutParams7.addRule(15);
                this.cb_screen.setLayoutParams(layoutParams7);
                RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams8.addRule(1, R.id.thirdAppCheck);
                layoutParams8.addRule(15);
                this.tv_desc.setLayoutParams(layoutParams8);
                this.tv_desc.setTextSize(0, getResources().getDimension(R.dimen.x48));
                L.p(TAG, "isLand" + this.position);
            } else {
                ViewGroup.LayoutParams layoutParams9 = this.rl_main.getLayoutParams();
                if (layoutParams9 == null) {
                    layoutParams9 = new AbsListView.LayoutParams(((BaseActivity) this.context).a0(), ((BaseActivity) this.context).c0());
                } else {
                    layoutParams9.width = ((BaseActivity) this.context).a0();
                    layoutParams9.height = ((BaseActivity) this.context).c0();
                }
                this.rl_main.setLayoutParams(layoutParams9);
                RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams((int) getResources().getDimension(R.dimen.x210), (int) getResources().getDimension(R.dimen.x210));
                layoutParams10.addRule(14);
                layoutParams10.topMargin = (int) getResources().getDimension(R.dimen.x120);
                this.iv_app_icon.setLayoutParams(layoutParams10);
                RelativeLayout.LayoutParams layoutParams11 = new RelativeLayout.LayoutParams((int) getResources().getDimension(R.dimen.x86), (int) getResources().getDimension(R.dimen.x86));
                layoutParams11.addRule(11);
                layoutParams11.addRule(10);
                this.iv_delete_app.setLayoutParams(layoutParams11);
                RelativeLayout.LayoutParams layoutParams12 = new RelativeLayout.LayoutParams(-1, (int) getResources().getDimension(R.dimen.x210));
                layoutParams12.topMargin = (int) getResources().getDimension(R.dimen.x390);
                layoutParams12.addRule(14);
                this.rl_center1.setLayoutParams(layoutParams12);
                RelativeLayout.LayoutParams layoutParams13 = new RelativeLayout.LayoutParams((int) getResources().getDimension(R.dimen.x382), (int) getResources().getDimension(R.dimen.x80));
                layoutParams13.addRule(14);
                this.tv_app_name.setLayoutParams(layoutParams13);
                this.tv_app_name.setGravity(49);
                this.tv_app_name.setTextColor(Color.parseColor("#ffffff"));
                this.tv_app_name.setTextSize(0, getResources().getDimension(R.dimen.x54));
                RelativeLayout.LayoutParams layoutParams14 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams14.addRule(3, R.id.thirdAppIcon);
                layoutParams14.addRule(14);
                layoutParams14.topMargin = (int) getResources().getDimension(R.dimen.x60);
                this.rl_center2.setLayoutParams(layoutParams14);
                RelativeLayout.LayoutParams layoutParams15 = new RelativeLayout.LayoutParams((int) getResources().getDimension(R.dimen.x90), (int) getResources().getDimension(R.dimen.x90));
                layoutParams15.addRule(15);
                this.cb_screen.setLayoutParams(layoutParams15);
                RelativeLayout.LayoutParams layoutParams16 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams16.addRule(1, R.id.thirdAppCheck);
                layoutParams16.addRule(15);
                this.tv_desc.setLayoutParams(layoutParams16);
                this.tv_desc.setTextSize(0, getResources().getDimension(R.dimen.x48));
                L.p(TAG, "is not Land" + this.position);
            }
            this.isLand = Boolean.valueOf(z6);
        } catch (Throwable th) {
            throw th;
        }
    }

    public CheckBox getCb_screen() {
        return this.cb_screen;
    }

    public ImageView getIv_app_icon() {
        return this.iv_app_icon;
    }

    public ImageView getIv_delete_app() {
        return this.iv_delete_app;
    }

    /* JADX INFO: renamed from: getOrientation, reason: merged with bridge method [inline-methods] */
    public synchronized void lambda$onAttachedToWindow$0() {
        showLayout(true);
    }

    public RelativeLayout getRl_center2() {
        return this.rl_center2;
    }

    public TextView getTv_app_name() {
        return this.tv_app_name;
    }

    public TextView getTv_desc() {
        return this.tv_desc;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        L.p(TAG, "onAttach");
        super.onAttachedToWindow();
        post(new Runnable() { // from class: net.easyconn.carman.thirdapp.ui.view.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f57696b.lambda$onAttachedToWindow$0();
            }
        });
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        lambda$onAttachedToWindow$0();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        if (BaseProjectableActivity.B0.get()) {
            return;
        }
        super.onDetachedFromWindow();
        this.isLand = null;
    }

    @Override // android.view.View
    protected void onDisplayHint(int i7) {
        L.p(TAG, "onDisplayHint");
        super.onDisplayHint(i7);
    }

    public void setPosition(int i7) {
        this.position = i7;
    }

    public GridAppView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.context = context;
        initView();
    }

    public GridAppView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.context = context;
        initView();
    }
}
