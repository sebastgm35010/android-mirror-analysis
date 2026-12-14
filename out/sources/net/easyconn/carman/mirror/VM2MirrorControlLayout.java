package net.easyconn.carman.mirror;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.math.BigDecimal;
import net.easyconn.carman.common.base.mirror.MirrorCheckedDialog;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.DimenUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class VM2MirrorControlLayout extends LinearLayout {
    private static final String KEY_LAYOUT_POSITION = "VM2MirrorControlLayout-Position";
    private static final String KEY_SHOW_DIALOG = "KEY_SHOW_DIALOG";
    private static final String TAG = "VM2MirrorControlLayout";
    private BigDecimal DPI_STEP;
    private boolean interceptTouchEvent;
    private ImageView ivDpiConfirm;
    private ImageView ivDpiEnlarge;
    private ImageView ivDpiReduce;
    private ImageView iv_settings;
    private ImageView iv_upload;
    private BigDecimal mDpiRatio;
    private int mHeight;
    private long mLastClickTime;
    private int mLastX;
    private int mLastY;
    private b mListener;
    private int mParentHeight;
    private int mParentWidth;
    private net.easyconn.carman.mirror.vm.i.c mResolutionType;
    private int mWidth;
    private final int margin;
    private String packageName;
    private MirrorCheckedDialog sDialog;
    private TextView tvDpi;
    private TextView tvDpiFirst;
    private TextView tvResolution;
    private TextView tvResolution16x9;
    private TextView tvResolution2x1;
    private TextView tvResolution3x4;
    private TextView tvResolution4x3;
    private TextView tvResolutionFullscreen;
    private ImageView vBack;
    private ImageView vHome;
    private ImageView vRecent;
    private ViewGroup vgChild0;
    private ViewGroup vgChild1;
    private ViewGroup vgChild2;
    private v3.f0 vm2AppSettingsLayer;

    class a extends MirrorCheckedDialog.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f55743a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f55744b;

        a(int i7, int i8) {
            this.f55743a = i7;
            this.f55744b = i8;
        }

        @Override // net.easyconn.carman.common.base.mirror.MirrorCheckedDialog.e
        public void onEnterClick(boolean z6) {
            if (z6) {
                SpUtil.put(net.easyconn.carman.common.base.x.a(), VM2MirrorControlLayout.KEY_SHOW_DIALOG, Boolean.FALSE);
            }
            VM2MirrorControlLayout.this.sDialog = null;
            VM2MirrorControlLayout.this.changeDpiClick(this.f55743a, this.f55744b);
        }
    }

    public interface b {
        void a();

        void b();

        void c(BigDecimal bigDecimal);

        void d(net.easyconn.carman.mirror.vm.i.c cVar);

        void e();

        void f();

        void onBackClick();
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f55746a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f55747b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f55748c;

        public c(int i7, int i8, boolean z6) {
            this.f55746a = i7;
            this.f55747b = i8;
            this.f55748c = z6;
        }

        static c a(String str) {
            if (str == null || str.length() <= 0) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new c(jSONObject.optInt("left"), jSONObject.optInt("top"), jSONObject.optBoolean("onLeft"));
            } catch (JSONException e7) {
                e7.printStackTrace();
                return null;
            }
        }

        JSONObject b() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("left", this.f55746a);
                jSONObject.put("top", this.f55747b);
                jSONObject.put("onLeft", this.f55748c);
            } catch (JSONException e7) {
                e7.printStackTrace();
            }
            return jSONObject;
        }
    }

    public VM2MirrorControlLayout(Context context) {
        this(context, null);
    }

    private void _layout(boolean z6, int i7, int i8, int i9, int i10) {
        L.d(TAG, "_layout: l=" + i7 + " ,t=" + i8 + " ,r=" + i9 + " ,b=" + i10);
        super.layout(i7, i8, i9, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeDpiClick(int i7, int i8) {
        if (onTouchView(this.tvResolutionFullscreen, i7, i8)) {
            L.d(TAG, "tvResolutionFullscreen()");
            setDisplayedChild(0);
            b bVar = this.mListener;
            if (bVar != null) {
                bVar.d(net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_FULL_SCREEN);
                return;
            }
            return;
        }
        if (onTouchView(this.tvResolution4x3, i7, i8)) {
            L.d(TAG, "tvResolution4x3()");
            setDisplayedChild(0);
            b bVar2 = this.mListener;
            if (bVar2 != null) {
                bVar2.d(net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_4X3);
                return;
            }
            return;
        }
        if (onTouchView(this.tvResolution3x4, i7, i8)) {
            L.d(TAG, "tvResolution3x4()");
            setDisplayedChild(0);
            b bVar3 = this.mListener;
            if (bVar3 != null) {
                bVar3.d(net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_3X4);
                return;
            }
            return;
        }
        if (onTouchView(this.tvResolution16x9, i7, i8)) {
            L.d(TAG, "tvResolution16x9()");
            setDisplayedChild(0);
            b bVar4 = this.mListener;
            if (bVar4 != null) {
                bVar4.d(net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_16X9);
                return;
            }
            return;
        }
        if (onTouchView(this.tvResolution2x1, i7, i8)) {
            L.d(TAG, "tvResolution2x1()");
            setDisplayedChild(0);
            b bVar5 = this.mListener;
            if (bVar5 != null) {
                bVar5.d(net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_2X1);
            }
        }
    }

    @Nullable
    private static c getLayoutPosition(Context context) {
        return c.a(SpUtil.getString(context, KEY_LAYOUT_POSITION, ""));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$layoutDefault$0(Rect rect) {
        int i7 = this.mParentHeight;
        if (i7 > 0) {
            int i8 = (i7 / 2) - (this.mHeight / 2);
            c layoutPosition = getLayoutPosition(getContext());
            if (layoutPosition != null) {
                int i9 = layoutPosition.f55748c ? this.margin : (this.mParentWidth - this.mWidth) - this.margin;
                int i10 = layoutPosition.f55747b;
                Rect rect2 = new Rect(i9, i10, this.mWidth + i9, this.mHeight + i10);
                Rect rect3 = new Rect(rect);
                int i11 = this.margin;
                rect3.inset(i11, i11);
                L.d(TAG, "layoutDefault() parentSize:" + rect + ", _parentSize:" + rect3 + ", rect:" + rect2);
                if (rect3.contains(rect2)) {
                    int i12 = layoutPosition.f55747b;
                    _layout(false, i9, i12, i9 + this.mWidth, i12 + this.mHeight);
                } else {
                    int i13 = this.margin;
                    _layout(false, i13, i8, i13 + this.mWidth, i8 + this.mHeight);
                }
            } else {
                int i14 = this.margin;
                _layout(false, i14, i8, i14 + this.mWidth, i8 + this.mHeight);
            }
        }
        setVisibility(0);
    }

    private boolean onTouchView(View view, int i7, int i8) {
        if (view.getVisibility() != 0) {
            return false;
        }
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return rect.contains(i7, i8);
    }

    private void refreshDpiBtn() {
        if (this.mDpiRatio.compareTo(new BigDecimal("0.5")) <= 0) {
            this.ivDpiReduce.setImageResource(R.drawable.theme_ivi_float_ic_reduce_pressed);
            this.ivDpiEnlarge.setImageResource(R.drawable.theme_ivi_float_ic_enlarge_normal);
        } else if (this.mDpiRatio.compareTo(new BigDecimal("2")) >= 0) {
            this.ivDpiReduce.setImageResource(R.drawable.theme_ivi_float_ic_reduce_normal);
            this.ivDpiEnlarge.setImageResource(R.drawable.theme_ivi_float_ic_enlarge_pressed);
        } else {
            this.ivDpiEnlarge.setImageResource(R.drawable.theme_ivi_float_ic_enlarge_normal);
            this.ivDpiReduce.setImageResource(R.drawable.theme_ivi_float_ic_reduce_normal);
        }
    }

    private static void saveLayoutPosition(Context context, int i7, int i8, boolean z6) {
        L.d(TAG, "saveLayoutPosition: left=" + i7 + " ,top=" + i8 + ",onLeft=" + z6);
        SpUtil.put(context, KEY_LAYOUT_POSITION, new c(i7, i8, z6).b().toString());
    }

    private void setDisplayedChild(int i7) {
        L.d(TAG, "setDisplayedChild: " + i7);
        if (i7 == 0) {
            this.vgChild0.setVisibility(0);
            this.vgChild1.setVisibility(8);
            this.vgChild2.setVisibility(8);
        } else if (1 == i7) {
            this.vgChild0.setVisibility(8);
            this.vgChild2.setVisibility(8);
        } else if (2 == i7) {
            this.vgChild0.setVisibility(8);
            this.vgChild1.setVisibility(8);
        }
    }

    public void _performClick(int i7, int i8) {
        b bVar;
        L.d(TAG, "_performClick() x:" + i7 + ", y:" + i8);
        if (SystemClock.uptimeMillis() - this.mLastClickTime <= 600) {
            L.d(TAG, "skip fast click");
            return;
        }
        this.mLastClickTime = SystemClock.uptimeMillis();
        if (this.vgChild0.getVisibility() != 0) {
            if (this.vgChild1.getVisibility() != 0) {
                if (this.vgChild2.getVisibility() == 0) {
                    if (!SpUtil.getBoolean(getContext(), KEY_SHOW_DIALOG, true)) {
                        changeDpiClick(i7, i8);
                        return;
                    }
                    if (this.sDialog == null) {
                        this.sDialog = (MirrorCheckedDialog) net.easyconn.carman.common.base.mirror.d.d(MirrorCheckedDialog.class);
                    }
                    MirrorCheckedDialog mirrorCheckedDialog = this.sDialog;
                    if (mirrorCheckedDialog != null) {
                        mirrorCheckedDialog.setContent(net.easyconn.carman.common.R.string.change_app_notify);
                        this.sDialog.setChecked(false);
                        this.sDialog.setActionListener(new a(i7, i8));
                        this.sDialog.show();
                        return;
                    }
                    return;
                }
                return;
            }
            if (onTouchView(this.ivDpiEnlarge, i7, i8)) {
                L.d(TAG, "ivDpiEnlarge()");
                setDpiRatio(this.mDpiRatio.add(this.DPI_STEP));
                return;
            }
            if (onTouchView(this.ivDpiReduce, i7, i8)) {
                L.d(TAG, "ivDpiReduce()");
                setDpiRatio(this.mDpiRatio.subtract(this.DPI_STEP));
                return;
            } else {
                if (onTouchView(this.ivDpiConfirm, i7, i8)) {
                    L.d(TAG, "ivDpiConfirm()");
                    setDisplayedChild(0);
                    b bVar2 = this.mListener;
                    if (bVar2 != null) {
                        bVar2.c(this.mDpiRatio);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        if (onTouchView(this.vBack, i7, i8)) {
            L.d(TAG, "onBackClick()");
            b bVar3 = this.mListener;
            if (bVar3 != null) {
                bVar3.onBackClick();
                return;
            }
            return;
        }
        if (onTouchView(this.vHome, i7, i8)) {
            L.d(TAG, "onHomeClick()");
            b bVar4 = this.mListener;
            if (bVar4 != null) {
                bVar4.a();
                return;
            }
            return;
        }
        if (onTouchView(this.vRecent, i7, i8)) {
            L.d(TAG, "onRecentClick()");
            b bVar5 = this.mListener;
            if (bVar5 != null) {
                bVar5.b();
                return;
            }
            return;
        }
        if (onTouchView(this.tvDpiFirst, i7, i8)) {
            L.d(TAG, "tvDpiFirst()");
            setDisplayedChild(1);
            return;
        }
        if (onTouchView(this.tvResolution, i7, i8)) {
            L.d(TAG, "tvResolution()");
            setDisplayedChild(2);
            return;
        }
        if (!onTouchView(this.iv_settings, i7, i8)) {
            if (!onTouchView(this.iv_upload, i7, i8) || (bVar = this.mListener) == null) {
                return;
            }
            bVar.e();
            return;
        }
        v3.f0 f0Var = new v3.f0();
        this.vm2AppSettingsLayer = f0Var;
        f0Var.d0(this.packageName);
        this.vm2AppSettingsLayer.c0(this.mListener);
        net.easyconn.carman.common.base.mirror.h.f().a(this.vm2AppSettingsLayer);
    }

    public net.easyconn.carman.mirror.vm.i.c getResolutionType() {
        L.d(TAG, "getResolutionType: " + this.mResolutionType);
        return this.mResolutionType;
    }

    public void layoutDefault(@NonNull final Rect rect) {
        if (rect.isEmpty()) {
            return;
        }
        setVisibility(4);
        this.mParentWidth = rect.width();
        this.mParentHeight = rect.height();
        post(new Runnable() { // from class: net.easyconn.carman.mirror.q2
            @Override // java.lang.Runnable
            public final void run() {
                this.f55997b.lambda$layoutDefault$0(rect);
            }
        });
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        this.mWidth = i7;
        this.mHeight = i8;
        L.d(TAG, "onSizeChanged: mWidth:" + this.mWidth + ", mHeight:" + this.mHeight);
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    public void onThemeChanged() {
        this.vBack.setImageDrawable(getContext().getDrawable(R.drawable.theme_ivi_float_ic_back));
        this.vHome.setImageDrawable(getContext().getDrawable(R.drawable.theme_ivi_float_ic_home));
        this.vRecent.setImageDrawable(getContext().getDrawable(R.drawable.theme_ivi_float_ic_menu));
        this.tvDpiFirst.setTextColor(getContext().getColor(R.color.c_t14));
        this.tvResolution.setTextColor(getContext().getColor(R.color.c_t14));
        this.tvDpi.setTextColor(getContext().getColor(R.color.c_t14));
        this.tvResolutionFullscreen.setTextColor(getContext().getColor(R.color.c_t14));
        this.tvResolution4x3.setTextColor(getContext().getColor(R.color.c_t14));
        this.tvResolution3x4.setTextColor(getContext().getColor(R.color.c_t14));
        this.tvResolution16x9.setTextColor(getContext().getColor(R.color.c_t14));
        this.tvResolution2x1.setTextColor(getContext().getColor(R.color.c_t14));
    }

    /* JADX WARN: Code duplicated, block: B:38:0x009a  */
    /* JADX WARN: Code duplicated, block: B:40:0x009d  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a5  */
    @Override // android.view.View
    @SuppressLint({"UseCompatLoadingForDrawables"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int bottom;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        L.d(TAG, "onTouchEvent: " + motionEvent);
        if (this.mParentWidth > 0 && this.mParentHeight > 0) {
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            int action = motionEvent.getAction();
            if (action == 0) {
                this.interceptTouchEvent = false;
                this.mLastX = rawX;
                this.mLastY = rawY;
                if (this.vgChild0.getVisibility() == 0) {
                    if (onTouchView(this.vBack, rawX, rawY)) {
                        this.vBack.setImageDrawable(getContext().getDrawable(R.drawable.theme_ivi_float_ic_back_pressed));
                    } else if (onTouchView(this.vHome, rawX, rawY)) {
                        this.vHome.setImageDrawable(getContext().getDrawable(R.drawable.theme_ivi_float_ic_home_pressed));
                    } else if (onTouchView(this.vRecent, rawX, rawY)) {
                        this.vRecent.setImageResource(R.drawable.theme_ivi_float_ic_menu_pressed);
                    } else if (onTouchView(this.tvDpiFirst, rawX, rawY)) {
                        this.tvDpiFirst.setTextColor(getContext().getColor(R.color.c_t16));
                    } else if (onTouchView(this.tvResolution, rawX, rawY)) {
                        this.tvResolution.setTextColor(getContext().getColor(R.color.c_t16));
                    } else if (onTouchView(this.iv_settings, rawX, rawY)) {
                        this.iv_settings.setImageDrawable(getContext().getDrawable(R.drawable.theme_ivi_float_ic_set_pressed));
                    } else if (onTouchView(this.iv_upload, rawX, rawY)) {
                        this.iv_upload.setImageDrawable(getContext().getDrawable(R.drawable.theme_ivi_float_ic_report_pressed));
                    }
                } else if (this.vgChild1.getVisibility() == 0) {
                    if (onTouchView(this.ivDpiEnlarge, rawX, rawY)) {
                        this.ivDpiEnlarge.setImageResource(R.drawable.theme_ivi_float_ic_enlarge_pressed);
                        this.ivDpiEnlarge.setBackgroundResource(R.drawable.bg_vm_mirror_control_item_pressed);
                    } else if (onTouchView(this.ivDpiReduce, rawX, rawY)) {
                        this.ivDpiReduce.setImageResource(R.drawable.theme_ivi_float_ic_reduce_pressed);
                        this.ivDpiReduce.setBackgroundResource(R.drawable.bg_vm_mirror_control_item_pressed);
                    } else if (onTouchView(this.ivDpiConfirm, rawX, rawY)) {
                        this.ivDpiConfirm.setImageResource(R.drawable.theme_ivi_float_ic_confirm_pressed);
                        this.ivDpiConfirm.setBackgroundResource(R.drawable.bg_vm_mirror_control_item_pressed);
                    }
                }
            } else if (action == 1) {
                if (this.vgChild0.getVisibility() == 0) {
                    this.vBack.setImageDrawable(getContext().getDrawable(R.drawable.theme_ivi_float_ic_back));
                    this.vHome.setImageDrawable(getContext().getDrawable(R.drawable.theme_ivi_float_ic_home));
                    this.iv_settings.setImageDrawable(getContext().getDrawable(R.drawable.theme_ivi_float_ic_set));
                    this.iv_upload.setImageDrawable(getContext().getDrawable(R.drawable.theme_ivi_float_ic_report));
                    this.vRecent.setImageResource(R.drawable.theme_ivi_float_ic_menu);
                    this.tvDpiFirst.setTextColor(getContext().getColor(R.color.c_t14));
                    this.tvResolution.setTextColor(getContext().getColor(R.color.c_t14));
                } else if (this.vgChild1.getVisibility() == 0) {
                    this.ivDpiEnlarge.setImageResource(R.drawable.theme_ivi_float_ic_enlarge_normal);
                    this.ivDpiEnlarge.setBackgroundResource(R.drawable.bg_vm_mirror_control_item_normal);
                    this.ivDpiReduce.setImageResource(R.drawable.theme_ivi_float_ic_reduce_normal);
                    this.ivDpiReduce.setBackgroundResource(R.drawable.bg_vm_mirror_control_item_normal);
                    this.ivDpiConfirm.setImageResource(R.drawable.theme_ivi_float_ic_confirm_normal);
                    this.ivDpiConfirm.setBackgroundResource(R.drawable.bg_vm_mirror_control_item_normal);
                }
                if (this.interceptTouchEvent) {
                    boolean z6 = getLeft() <= this.mParentWidth - getRight();
                    int top2 = getTop();
                    int bottom2 = getBottom();
                    if (z6) {
                        i8 = this.margin;
                        i7 = this.mWidth + i8;
                    } else {
                        int i18 = this.mParentWidth;
                        int i19 = i18 - this.mWidth;
                        int i20 = this.margin;
                        i7 = i18 - i20;
                        i8 = i19 - i20;
                    }
                    _layout(true, i8, top2, i7, bottom2);
                    saveLayoutPosition(getContext(), i8, top2, z6);
                } else {
                    _performClick(rawX, rawY);
                }
            } else if (action == 2) {
                int i21 = rawX - this.mLastX;
                int i22 = rawY - this.mLastY;
                if (this.interceptTouchEvent) {
                    int left = getLeft() + i21;
                    int i23 = this.margin;
                    if (left < i23) {
                        i9 = i23;
                    } else {
                        int i24 = this.mParentWidth;
                        int i25 = this.mWidth;
                        if (left > (i24 - i25) - i23) {
                            left = (i24 - i25) - i23;
                        }
                        i9 = left;
                    }
                    int top3 = getTop() + i22;
                    int i26 = this.margin;
                    if (top3 < i26) {
                        i10 = i26;
                    } else {
                        int i27 = this.mParentHeight;
                        int i28 = this.mHeight;
                        i10 = top3 > (i27 - i28) - i26 ? (i27 - i28) - i26 : top3;
                    }
                    int right = getRight() + i21;
                    int i29 = this.mWidth;
                    int i30 = this.margin;
                    if (right < i29 + i30) {
                        i12 = i29 + i30;
                    } else {
                        int i31 = this.mParentWidth;
                        if (right > i31 - i30) {
                            i12 = i31 - i30;
                        } else {
                            i11 = right;
                        }
                        bottom = getBottom() + i22;
                        i13 = this.mHeight;
                        i14 = this.margin;
                        if (bottom < i13 + i14) {
                            i17 = i13 + i14;
                        } else {
                            i15 = this.mParentHeight;
                            if (bottom > i15 - i14) {
                                i17 = i15 - i14;
                            } else {
                                i16 = bottom;
                            }
                            _layout(false, i9, i10, i11, i16);
                            this.mLastX = rawX;
                            this.mLastY = rawY;
                        }
                        i16 = i17;
                        _layout(false, i9, i10, i11, i16);
                        this.mLastX = rawX;
                        this.mLastY = rawY;
                    }
                    i11 = i12;
                    bottom = getBottom() + i22;
                    i13 = this.mHeight;
                    i14 = this.margin;
                    if (bottom < i13 + i14) {
                        i17 = i13 + i14;
                    } else {
                        i15 = this.mParentHeight;
                        if (bottom > i15 - i14) {
                            i17 = i15 - i14;
                        } else {
                            i16 = bottom;
                        }
                        _layout(false, i9, i10, i11, i16);
                        this.mLastX = rawX;
                        this.mLastY = rawY;
                    }
                    i16 = i17;
                    _layout(false, i9, i10, i11, i16);
                    this.mLastX = rawX;
                    this.mLastY = rawY;
                } else if (Math.abs(i21) >= 10 || Math.abs(i22) >= 10) {
                    this.interceptTouchEvent = true;
                }
            }
        }
        return true;
    }

    public void setBtHomeVisible(boolean z6) {
        if (z6) {
            this.vHome.setVisibility(0);
        } else {
            this.vHome.setVisibility(8);
        }
    }

    public void setBtRecentVisible(boolean z6) {
        if (z6) {
            this.vRecent.setVisibility(8);
        } else {
            this.vRecent.setVisibility(8);
        }
    }

    public void setDpiRatio(BigDecimal bigDecimal) {
        String str;
        if (bigDecimal.compareTo(new BigDecimal("0.5")) >= 0 && bigDecimal.compareTo(new BigDecimal("2")) <= 0) {
            this.mDpiRatio = bigDecimal;
            L.d(TAG, "setDpiRatio: " + this.mDpiRatio);
            if (p2.a(bigDecimal).scale() <= 0) {
                str = bigDecimal.intValue() + "X";
            } else {
                str = this.mDpiRatio.toString() + "X";
            }
            this.tvDpiFirst.setText(str);
            this.tvDpi.setText(str);
        }
        refreshDpiBtn();
    }

    public void setOnActionListener(@Nullable b bVar) {
        this.mListener = bVar;
        L.d(TAG, "setOnActionListener: " + bVar);
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void setResolutionType(net.easyconn.carman.mirror.vm.i.c cVar) {
        this.mResolutionType = cVar;
        L.d(TAG, "setResolutionType: " + this.mResolutionType);
        this.tvResolution.setText(this.mResolutionType.k());
        this.tvResolutionFullscreen.setSelected(net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_FULL_SCREEN == cVar);
        this.tvResolution4x3.setSelected(net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_4X3 == cVar);
        this.tvResolution3x4.setSelected(net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_3X4 == cVar);
        this.tvResolution16x9.setSelected(net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_16X9 == cVar);
        this.tvResolution2x1.setSelected(net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_2X1 == cVar);
    }

    public void setVmDpiVisible(boolean z6) {
        L.d(TAG, "setVmDpiVisible: " + z6);
        if (z6) {
            this.tvDpiFirst.setVisibility(8);
        } else {
            this.tvDpiFirst.setVisibility(8);
        }
    }

    public void setVmResolutionVisible(boolean z6) {
        L.d(TAG, "setVmResolutionVisible: " + z6);
        if (z6) {
            this.tvResolution.setVisibility(8);
        } else {
            this.tvResolution.setVisibility(8);
        }
    }

    public VM2MirrorControlLayout(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VM2MirrorControlLayout(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.interceptTouchEvent = false;
        this.DPI_STEP = new BigDecimal("0.1");
        L.d(TAG, "VMMirrorControlLayout: constructor");
        View.inflate(context, net.easyconn.carman.ec.R.layout.layout_vm_mirror_control2, this);
        this.vgChild0 = (ViewGroup) findViewById(net.easyconn.carman.ec.R.id.layout_child0);
        this.vgChild1 = (ViewGroup) findViewById(net.easyconn.carman.ec.R.id.layout_child1);
        this.vgChild2 = (ViewGroup) findViewById(net.easyconn.carman.ec.R.id.layout_child2);
        this.vBack = (ImageView) findViewById(net.easyconn.carman.ec.R.id.iv_back);
        this.vHome = (ImageView) findViewById(net.easyconn.carman.ec.R.id.iv_home);
        this.vRecent = (ImageView) findViewById(net.easyconn.carman.ec.R.id.iv_recent);
        this.tvDpiFirst = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_dpi_first);
        this.tvResolution = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_resolution);
        this.iv_settings = (ImageView) findViewById(net.easyconn.carman.ec.R.id.iv_settings);
        this.iv_upload = (ImageView) findViewById(net.easyconn.carman.ec.R.id.iv_upload);
        this.ivDpiEnlarge = (ImageView) findViewById(net.easyconn.carman.ec.R.id.iv_dpi_enlarge);
        this.tvDpi = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_dpi);
        this.ivDpiReduce = (ImageView) findViewById(net.easyconn.carman.ec.R.id.iv_dpi_reduce);
        this.ivDpiConfirm = (ImageView) findViewById(net.easyconn.carman.ec.R.id.iv_dpi_confirm);
        this.tvResolutionFullscreen = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_resolution_fullscreen);
        this.tvResolution4x3 = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_resolution_4x3);
        this.tvResolution3x4 = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_resolution_3x4);
        this.tvResolution16x9 = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_resolution_16x9);
        this.tvResolution2x1 = (TextView) findViewById(net.easyconn.carman.ec.R.id.tv_resolution_2x1);
        setBackgroundResource(net.easyconn.carman.ec.R.drawable.bg_split_mirror_control);
        this.ivDpiEnlarge.setImageResource(R.drawable.theme_ivi_float_ic_enlarge_normal);
        this.ivDpiEnlarge.setBackgroundResource(R.drawable.bg_vm_mirror_control_item_normal);
        this.ivDpiReduce.setImageResource(R.drawable.theme_ivi_float_ic_reduce_normal);
        this.ivDpiReduce.setBackgroundResource(R.drawable.bg_vm_mirror_control_item_normal);
        this.ivDpiConfirm.setImageResource(R.drawable.theme_ivi_float_ic_confirm_normal);
        this.ivDpiConfirm.setBackgroundResource(R.drawable.bg_vm_mirror_control_item_normal);
        this.tvResolutionFullscreen.setBackgroundResource(R.drawable.bg_vm_mirror_control_item_selected);
        this.tvResolution4x3.setBackgroundResource(R.drawable.bg_vm_mirror_control_item_selected);
        this.tvResolution3x4.setBackgroundResource(R.drawable.bg_vm_mirror_control_item_selected);
        this.tvResolution16x9.setBackgroundResource(R.drawable.bg_vm_mirror_control_item_selected);
        this.tvResolution2x1.setBackgroundResource(R.drawable.bg_vm_mirror_control_item_selected);
        this.tvResolutionFullscreen.setText(net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_FULL_SCREEN.k());
        this.tvResolution4x3.setText(net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_4X3.k());
        this.tvResolution3x4.setText(net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_3X4.k());
        this.tvResolution16x9.setText(net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_16X9.k());
        this.tvResolution2x1.setText(net.easyconn.carman.mirror.vm.i.c.RESOLUTION_TYPE_2X1.k());
        this.margin = DimenUtil.dp2PixelSize(context, 6.0f);
        onThemeChanged();
        setBtHomeVisible(false);
        setBtRecentVisible(false);
        setDisplayedChild(0);
    }
}
