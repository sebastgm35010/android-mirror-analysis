package net.easyconn.carman.common.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import net.easyconn.carman.common.R;
import net.easyconn.carman.common.base.BaseActivity;
import net.easyconn.carman.utils.L;
import net.easyconn.carman.utils.SpUtil;

/* JADX INFO: loaded from: classes7.dex */
public class NiLockFloatLayout extends RelativeLayout {
    private static final String TAG = "NiLockFloatLayout";
    private boolean locked;
    private final NiLockFloatView vLock;
    private final LockLayout vScrollUnLockView;

    /* JADX INFO: Access modifiers changed from: private */
    public static class NiLockFloatView extends AppCompatImageView {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        private int f55135f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        private int f55136g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        private int f55137h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        private int f55138i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        private int f55139j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        private int f55140k0;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        private boolean f55141l0;

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        private boolean f55142m0;

        public NiLockFloatView(Context context) {
            this(context, null);
        }

        private Rect d() {
            String string = SpUtil.getString(getContext(), "KEY_LAYOUT_POSITION", "");
            if (string.length() <= 0) {
                return null;
            }
            String[] strArrSplit = string.split(",");
            if (strArrSplit.length != 4) {
                return null;
            }
            Rect rect = new Rect();
            rect.left = Integer.parseInt(strArrSplit[0]);
            rect.top = Integer.parseInt(strArrSplit[1]);
            rect.right = Integer.parseInt(strArrSplit[2]);
            rect.bottom = Integer.parseInt(strArrSplit[3]);
            return rect;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e() {
            int i7 = this.f55138i0;
            if (i7 > 0) {
                int i8 = i7 / 3;
                Rect rectD = d();
                if (rectD == null || rectD.isEmpty()) {
                    int i9 = this.f55137h0;
                    b(i9 - this.f55139j0, i8, i9, this.f55140k0 + i8);
                } else {
                    b(rectD.left, rectD.top, rectD.right, rectD.bottom);
                }
                this.f55142m0 = true;
                setVisibility(0);
            }
        }

        private void g(int i7, int i8, int i9, int i10) {
            SpUtil.put(getContext(), "KEY_LAYOUT_POSITION", String.format("%s,%s,%s,%s", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i10)));
        }

        public void b(int i7, int i8, int i9, int i10) {
            super.layout(i7, i8, i9, i10);
        }

        void f() {
            post(new Runnable() { // from class: net.easyconn.carman.common.view.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f55178b.e();
                }
            });
        }

        @Override // android.view.View
        public void layout(int i7, int i8, int i9, int i10) {
            if (this.f55142m0) {
                L.v(NiLockFloatLayout.TAG, String.format("layout() skip because layoutDefaultComplete l:%s,t:%s,r:%s,b:%s", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i10)));
            } else {
                super.layout(i7, i8, i9, i10);
            }
        }

        @Override // android.view.View
        protected void onSizeChanged(int i7, int i8, int i9, int i10) {
            super.onSizeChanged(i7, i8, i9, i10);
            this.f55139j0 = i7;
            this.f55140k0 = i8;
            ViewParent parent = getParent();
            if (parent instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent;
                this.f55137h0 = viewGroup.getWidth();
                this.f55138i0 = viewGroup.getHeight();
            }
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            int i7;
            if (this.f55137h0 > 0 && this.f55138i0 > 0) {
                int rawX = (int) motionEvent.getRawX();
                int rawY = (int) motionEvent.getRawY();
                int action = motionEvent.getAction();
                int i8 = 0;
                if (action == 0) {
                    this.f55135f0 = rawX;
                    this.f55136g0 = rawY;
                    this.f55141l0 = false;
                } else if (action != 1) {
                    if (action == 2) {
                        int i9 = rawX - this.f55135f0;
                        int i10 = rawY - this.f55136g0;
                        if (this.f55141l0) {
                            int left = getLeft() + i9;
                            if (left < 0) {
                                left = 0;
                            } else {
                                int i11 = this.f55137h0;
                                int i12 = this.f55139j0;
                                if (left > i11 - i12) {
                                    left = i11 - i12;
                                }
                            }
                            int top2 = getTop() + i10;
                            if (top2 >= 0) {
                                int i13 = this.f55138i0;
                                int i14 = this.f55140k0;
                                i8 = top2 > i13 - i14 ? i13 - i14 : top2;
                            }
                            int right = getRight() + i9;
                            int i15 = this.f55139j0;
                            if (right < i15 || right > (i15 = this.f55137h0)) {
                                right = i15;
                            }
                            int bottom = getBottom() + i10;
                            int i16 = this.f55140k0;
                            if (bottom < i16 || bottom > (i16 = this.f55138i0)) {
                                bottom = i16;
                            }
                            b(left, i8, right, bottom);
                            this.f55135f0 = rawX;
                            this.f55136g0 = rawY;
                        } else if (Math.abs(i9) >= 10 || Math.abs(i10) >= 10) {
                            this.f55141l0 = true;
                        }
                    }
                } else if (this.f55141l0) {
                    int left2 = getLeft();
                    int right2 = this.f55137h0 - getRight();
                    int top3 = getTop();
                    int bottom2 = getBottom();
                    if (left2 > right2) {
                        i7 = this.f55137h0;
                        i8 = i7 - this.f55139j0;
                    } else {
                        i7 = this.f55139j0;
                    }
                    b(i8, top3, i7, bottom2);
                    g(i8, top3, i7, bottom2);
                } else {
                    performClick();
                }
            }
            return true;
        }

        @Override // android.view.View
        public boolean performClick() {
            return super.performClick();
        }

        public NiLockFloatView(Context context, @Nullable AttributeSet attributeSet) {
            this(context, attributeSet, 0);
        }

        public NiLockFloatView(Context context, @Nullable AttributeSet attributeSet, int i7) {
            super(context, attributeSet, i7);
            this.f55141l0 = false;
            this.f55142m0 = false;
        }
    }

    class a extends f {
        a() {
        }

        @Override // net.easyconn.carman.common.view.f
        public void onSingleClick(View view) {
            NiLockFloatLayout.this.showLockView();
        }
    }

    class b implements LockLayout.b {
        b() {
        }

        @Override // net.easyconn.carman.common.view.LockLayout.b
        public void a() {
            NiLockFloatLayout.this.hideLockView();
        }

        @Override // net.easyconn.carman.common.view.LockLayout.b
        public void b() {
            NiLockFloatLayout.this.lightScreenAndDarkLater();
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Calendar f55145b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ TextView f55146f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        final /* synthetic */ SimpleDateFormat f55147g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        final /* synthetic */ TextView f55148h0;

        c(Calendar calendar, TextView textView, SimpleDateFormat simpleDateFormat, TextView textView2) {
            this.f55145b = calendar;
            this.f55146f0 = textView;
            this.f55147g0 = simpleDateFormat;
            this.f55148h0 = textView2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f55145b.setTimeInMillis(System.currentTimeMillis());
            this.f55146f0.setText(this.f55147g0.format(this.f55145b.getTime()));
            this.f55148h0.setText(new SimpleDateFormat("yyyy/MM/dd    EEEE", Locale.getDefault()).format(new Date()));
            this.f55146f0.postDelayed(this, 60000 - ((this.f55145b.get(13) * 1000) + this.f55145b.get(14)));
        }
    }

    public NiLockFloatLayout(@NonNull Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideLockView() {
        if (this.vScrollUnLockView.getParent() instanceof ViewGroup) {
            ((ViewGroup) this.vScrollUnLockView.getParent()).removeView(this.vScrollUnLockView);
        }
        this.vScrollUnLockView.reset();
        this.locked = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lightScreenAndDarkLater() {
        if (getContext() instanceof BaseActivity) {
            ((BaseActivity) getContext()).B();
        }
    }

    private void lightScreenAndDarkNow() {
        if (getContext() instanceof BaseActivity) {
            ((BaseActivity) getContext()).C();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showLockView() {
        if (this.vScrollUnLockView.getParent() instanceof ViewGroup) {
            ((ViewGroup) this.vScrollUnLockView.getParent()).removeView(this.vScrollUnLockView);
        }
        addView(this.vScrollUnLockView);
        updateTime();
        lightScreenAndDarkNow();
        this.vScrollUnLockView.startAnim();
        this.locked = true;
    }

    private void updateTime() {
        new c(Calendar.getInstance(), (TextView) findViewById(R.id.tv_time), new SimpleDateFormat("HH:mm", Locale.getDefault()), (TextView) findViewById(R.id.tv_date)).run();
    }

    public NiLockFloatView getFloatView() {
        return this.vLock;
    }

    public boolean isLocked() {
        return this.locked;
    }

    public void setLocked(boolean z6) {
        this.locked = z6;
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
        super.setVisibility(i7);
        if (i7 == 0) {
            this.vLock.f();
        } else {
            this.vLock.setVisibility(4);
            hideLockView();
        }
    }

    public NiLockFloatLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NiLockFloatLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.locked = false;
        NiLockFloatView niLockFloatView = new NiLockFloatView(context);
        this.vLock = niLockFloatView;
        niLockFloatView.setImageResource(net.easyconn.carman.theme.dark.R.drawable.ic_ni_float_button);
        niLockFloatView.setVisibility(4);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 60.0f, getResources().getDisplayMetrics());
        addView(niLockFloatView, new RelativeLayout.LayoutParams(iApplyDimension, iApplyDimension));
        niLockFloatView.setOnClickListener(new a());
        LockLayout lockLayout = (LockLayout) LayoutInflater.from(context).inflate(R.layout.activity_screen_lock_layout, (ViewGroup) this, false);
        this.vScrollUnLockView = lockLayout;
        lockLayout.setLockListener(new b());
    }
}
