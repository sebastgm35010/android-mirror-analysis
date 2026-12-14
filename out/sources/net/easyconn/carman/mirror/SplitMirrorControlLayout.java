package net.easyconn.carman.mirror;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import net.easyconn.carman.theme.dark.R;
import net.easyconn.carman.utils.DimenUtil;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class SplitMirrorControlLayout extends LinearLayout {
    private static final String KEY_LAYOUT_POSITION = "SplitMirrorControlLayout-Position";
    private static final String TAG = "SplitMirrorControlLayout";
    private boolean interceptTouchEvent;
    private int mHeight;
    private int mLastX;
    private int mLastY;
    private a mListener;
    private int mParentHeight;
    private int mParentWidth;
    private int mWidth;
    private final int margin;
    private final ImageView vChangeOrientation;
    private final ImageView vHomeSplit;
    private final ImageView vSwitchPosition;
    private final ImageView vToHome;

    public interface a {
        void a(Rect rect);

        void b();

        void c();

        void d();

        void onSwitchPosition();
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f55667a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f55668b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f55669c;

        public b(int i7, int i8, boolean z6) {
            this.f55667a = i7;
            this.f55668b = i8;
            this.f55669c = z6;
        }

        static b a(String str) {
            if (str == null || str.length() <= 0) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new b(jSONObject.optInt("left"), jSONObject.optInt("top"), jSONObject.optBoolean("onLeft"));
            } catch (JSONException e7) {
                e7.printStackTrace();
                return null;
            }
        }

        JSONObject b() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("left", this.f55667a);
                jSONObject.put("top", this.f55668b);
                jSONObject.put("onLeft", this.f55669c);
            } catch (JSONException e7) {
                e7.printStackTrace();
            }
            return jSONObject;
        }

        public String toString() {
            return b().toString();
        }
    }

    public SplitMirrorControlLayout(Context context) {
        this(context, null);
    }

    private void _layout(boolean z6, int i7, int i8, int i9, int i10) {
        a aVar;
        super.layout(i7, i8, i9, i10);
        L.d(TAG, "layout() l:" + i7 + ", t:" + i8 + ", r:" + i9 + ", b:" + i10);
        if (!z6 || (aVar = this.mListener) == null) {
            return;
        }
        aVar.a(new Rect(i7, i8, i9, i10));
    }

    @Nullable
    private static b getLayoutPosition(Context context) {
        return b.a(SpUtil.getString(context, KEY_LAYOUT_POSITION, ""));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$layoutDefault$0(Rect rect) {
        boolean zC = net.easyconn.carman.common.base.z1.A().c();
        L.d(TAG, "layoutDefault() canTrueMirror:" + zC);
        if (!zC) {
            setVisibility(8);
            return;
        }
        int i7 = this.mParentHeight;
        if (i7 > 0) {
            int i8 = i7 / 3;
            b layoutPosition = getLayoutPosition(getContext());
            L.d(TAG, "position:" + layoutPosition);
            if (layoutPosition != null) {
                int i9 = layoutPosition.f55669c ? this.margin : (this.mParentWidth - this.mWidth) - this.margin;
                int i10 = layoutPosition.f55668b;
                Rect rect2 = new Rect(i9, i10, this.mWidth + i9, this.mHeight + i10);
                Rect rect3 = new Rect(rect);
                int i11 = this.margin;
                rect3.inset(i11, i11);
                L.d(TAG, "layoutDefault() parentSize:" + rect + ", _parentSize:" + rect3 + ", rect:" + rect2);
                if (rect3.contains(rect2)) {
                    int i12 = layoutPosition.f55668b;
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

    private static void saveLayoutPosition(Context context, int i7, int i8, boolean z6) {
        SpUtil.put(context, KEY_LAYOUT_POSITION, new b(i7, i8, z6).b().toString());
    }

    private boolean supportMirrorLandscape() {
        return m2.e.b().k();
    }

    public void _performClick(int i7, int i8) {
        L.d(TAG, "_performClick() x:" + i7 + ", y:" + i8);
        if (onTouchView(this.vChangeOrientation, i7, i8)) {
            L.d(TAG, "onChangeOrientationClick()");
            a aVar = this.mListener;
            if (aVar != null) {
                aVar.b();
                return;
            }
            return;
        }
        if (onTouchView(this.vToHome, i7, i8)) {
            L.d(TAG, "onMirrorHomeClick()");
            a aVar2 = this.mListener;
            if (aVar2 != null) {
                aVar2.d();
                return;
            }
            return;
        }
        if (onTouchView(this.vSwitchPosition, i7, i8)) {
            L.d(TAG, "onSwitchPosition()");
            a aVar3 = this.mListener;
            if (aVar3 != null) {
                aVar3.onSwitchPosition();
                return;
            }
            return;
        }
        if (onTouchView(this.vHomeSplit, i7, i8)) {
            L.d(TAG, "onSplitHomeClick()");
            a aVar4 = this.mListener;
            if (aVar4 != null) {
                aVar4.c();
            }
        }
    }

    public void initSettings() {
        if (supportMirrorLandscape()) {
            L.d(TAG, "supportMirrorLandscape()");
            this.vChangeOrientation.setVisibility(0);
        } else {
            L.d(TAG, "not supportMirrorLandscape()");
            this.vChangeOrientation.setVisibility(8);
        }
    }

    void layoutDefault(@NonNull final Rect rect, boolean z6) {
        if (rect.isEmpty()) {
            return;
        }
        this.vSwitchPosition.setVisibility(z6 ? 0 : 8);
        setVisibility(4);
        this.mParentWidth = rect.width();
        this.mParentHeight = rect.height();
        post(new Runnable() { // from class: net.easyconn.carman.mirror.d2
            @Override // java.lang.Runnable
            public final void run() {
                this.f55871b.lambda$layoutDefault$0(rect);
            }
        });
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        this.mWidth = i7;
        this.mHeight = i8;
        L.d(TAG, "mWidth:" + this.mWidth + ", mHeight:" + this.mHeight);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0084  */
    /* JADX WARN: Code duplicated, block: B:40:0x0087  */
    /* JADX WARN: Code duplicated, block: B:42:0x008d  */
    /* JADX WARN: Code duplicated, block: B:43:0x008f  */
    @Override // android.view.View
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
        if (this.mParentWidth > 0 && this.mParentHeight > 0) {
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            int action = motionEvent.getAction();
            if (action == 0) {
                this.interceptTouchEvent = false;
                this.mLastX = rawX;
                this.mLastY = rawY;
                if (onTouchView(this.vChangeOrientation, rawX, rawY)) {
                    this.vChangeOrientation.setImageResource(R.drawable.theme_ivi_float_ic_horver_pressed);
                } else if (onTouchView(this.vToHome, rawX, rawY)) {
                    this.vToHome.setImageResource(R.drawable.theme_ivi_float_ic_home_pressed);
                } else if (onTouchView(this.vSwitchPosition, rawX, rawY)) {
                    this.vSwitchPosition.setImageResource(net.easyconn.carman.ec.R.drawable.theme_ivi_float_ic_adjust_pressed);
                } else if (onTouchView(this.vHomeSplit, rawX, rawY)) {
                    this.vHomeSplit.setImageResource(R.drawable.theme_ivi_float_ic_homepage_pressed);
                }
            } else if (action == 1) {
                this.vChangeOrientation.setImageResource(R.drawable.theme_ivi_float_ic_horver);
                this.vToHome.setImageResource(R.drawable.theme_ivi_float_ic_home);
                this.vSwitchPosition.setImageResource(net.easyconn.carman.ec.R.drawable.theme_ivi_float_ic_adjust);
                this.vHomeSplit.setImageResource(R.drawable.theme_ivi_float_ic_homepage);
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

    public void setOnActionListener(@Nullable a aVar) {
        this.mListener = aVar;
    }

    public void setToHomeVisibility(int i7) {
        this.vToHome.setVisibility(i7);
        this.vHomeSplit.setVisibility(i7);
    }

    public SplitMirrorControlLayout(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SplitMirrorControlLayout(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.interceptTouchEvent = false;
        View.inflate(context, net.easyconn.carman.ec.R.layout.layout_split_mirror_control, this);
        setBackgroundResource(net.easyconn.carman.ec.R.drawable.bg_split_mirror_control);
        this.vChangeOrientation = (ImageView) findViewById(net.easyconn.carman.ec.R.id.iv_change_rotation);
        this.vToHome = (ImageView) findViewById(net.easyconn.carman.ec.R.id.iv_to_home);
        this.vSwitchPosition = (ImageView) findViewById(net.easyconn.carman.ec.R.id.iv_switch_position);
        this.vHomeSplit = (ImageView) findViewById(net.easyconn.carman.ec.R.id.iv_to_home_split);
        this.margin = DimenUtil.dp2PixelSize(context, 6.0f);
    }
}
