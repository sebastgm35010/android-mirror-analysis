package net.easyconn.carman.common.base;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import net.easyconn.carman.common.R;
import net.easyconn.carman.utils.L;

/* JADX INFO: loaded from: classes7.dex */
public abstract class SinkView extends RelativeLayout {
    public static final float PERCENT_OF_WIDTH = 0.8f;
    public static final String TAG = "SinkView";
    public static long UPANIDURATION = 250;
    private static boolean mIsLongClick;
    private LayoutInflater layoutInflater;
    private Context mContext;
    private LinearLayout mDefaultLL;
    private ObjectAnimator mDownAnimator;
    private LinearLayout mLinearLayout;
    private float mScaleX;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SinkView sinkView = SinkView.this;
            sinkView.mScaleX = (sinkView.getMeasuredWidth() * 0.8f) / SinkView.this.mContext.getResources().getDimension(R.dimen.y96);
        }
    }

    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f54169b;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final /* synthetic */ ViewGroup f54170f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        final /* synthetic */ LinearLayout f54171g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        final /* synthetic */ LinearLayout f54172h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        final /* synthetic */ ObjectAnimator f54173i0;

        b(boolean z6, ViewGroup viewGroup, LinearLayout linearLayout, LinearLayout linearLayout2, ObjectAnimator objectAnimator) {
            this.f54169b = z6;
            this.f54170f0 = viewGroup;
            this.f54171g0 = linearLayout;
            this.f54172h0 = linearLayout2;
            this.f54173i0 = objectAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (this.f54169b && !SinkView.mIsLongClick) {
                this.f54170f0.performClick();
            } else if (this.f54169b && SinkView.mIsLongClick) {
                this.f54170f0.performLongClick();
            }
            boolean unused = SinkView.mIsLongClick = false;
            if (this.f54171g0 != null) {
                this.f54170f0.removeView(this.f54172h0);
                if (this.f54171g0.getParent() != null) {
                    ((ViewGroup) this.f54171g0.getParent()).removeView(this.f54171g0);
                }
                this.f54170f0.addView(this.f54171g0);
            }
            this.f54173i0.setTarget(null);
        }
    }

    public SinkView(Context context) {
        this(context, null);
    }

    private void init() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        this.layoutInflater = layoutInflaterFrom;
        LinearLayout linearLayout = (LinearLayout) layoutInflaterFrom.inflate(R.layout.view_home_alllight, (ViewGroup) this, false);
        this.mDefaultLL = linearLayout;
        addView(linearLayout);
        post(new a());
    }

    public static ObjectAnimator onActionDown(ViewGroup viewGroup, LinearLayout linearLayout, LinearLayout linearLayout2, float f7) {
        Context context = viewGroup.getContext();
        viewGroup.removeView(linearLayout);
        viewGroup.addView(linearLayout2);
        String str = TAG;
        L.v(str, "downAnimator onActionDown");
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "translationY", 20.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(linearLayout2.getChildAt(1), "scaleX", f7);
        float f8 = f7 - 1.0f;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(linearLayout2.getChildAt(0), "translationX", (((-context.getResources().getDimension(R.dimen.y84)) * f8) / 2.0f) + 1.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(linearLayout2.getChildAt(2), "translationX", ((context.getResources().getDimension(R.dimen.y84) * f8) / 2.0f) - 1.0f);
        animatorSet.setDuration(150L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat2);
        animatorSet.start();
        L.v(str, "downAnimator.start()");
        return objectAnimatorOfFloat;
    }

    public static void onActionUp(ViewGroup viewGroup, LinearLayout linearLayout, LinearLayout linearLayout2, ObjectAnimator objectAnimator, boolean z6, long j7) {
        String str = TAG;
        L.v(str, "downAnimator onActionUp");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "translationY", 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSet.Builder builderPlay = animatorSet.play(objectAnimatorOfFloat);
        StringBuilder sb = new StringBuilder();
        sb.append("downAnimator downAnimator != null -> ");
        sb.append(objectAnimator != null);
        L.v(str, sb.toString());
        if (objectAnimator == null || !objectAnimator.isRunning()) {
            mIsLongClick = true;
        } else {
            float translationY = viewGroup.getTranslationY();
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewGroup, "translationY", 20.0f);
            objectAnimatorOfFloat2.setDuration((long) (((20.0f - translationY) * 300.0f) / 20.0f));
            builderPlay.after(objectAnimatorOfFloat2);
        }
        if (linearLayout2 != null) {
            builderPlay.with(ObjectAnimator.ofFloat(linearLayout2.getChildAt(0), "translationX", 0.0f)).with(ObjectAnimator.ofFloat(linearLayout2.getChildAt(2), "translationX", 0.0f)).with(ObjectAnimator.ofFloat(linearLayout2.getChildAt(1), "scaleX", 1.0f));
        }
        animatorSet.setDuration(j7);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.addListener(new b(z6, viewGroup, linearLayout, linearLayout2, objectAnimator));
        animatorSet.start();
    }

    public void onBleClick() {
        ObjectAnimator objectAnimatorOnActionDown = onActionDown(this, this.mDefaultLL, this.mLinearLayout, this.mScaleX);
        this.mDownAnimator = objectAnimatorOnActionDown;
        onActionUp(this, this.mDefaultLL, this.mLinearLayout, objectAnimatorOnActionDown, true, UPANIDURATION);
    }

    @Override // android.view.View
    public synchronized boolean onTouchEvent(MotionEvent motionEvent) {
        try {
            int action = motionEvent.getAction();
            if (action == 0) {
                L.v(TAG, "downAnimator KEY_DOWN");
                ObjectAnimator objectAnimator = this.mDownAnimator;
                if (objectAnimator != null && objectAnimator.getTarget() != null) {
                    return false;
                }
                this.mDownAnimator = onActionDown(this, this.mDefaultLL, this.mLinearLayout, this.mScaleX);
            } else if (action == 1) {
                L.v(TAG, "downAnimator KEY_UP");
                onActionUp(this, this.mDefaultLL, this.mLinearLayout, this.mDownAnimator, true, UPANIDURATION);
            } else if (action == 3) {
                onActionUp(this, this.mDefaultLL, this.mLinearLayout, this.mDownAnimator, false, UPANIDURATION);
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    protected void setLightResource(int i7) {
        this.mLinearLayout = (LinearLayout) this.layoutInflater.inflate(i7, (ViewGroup) this, false);
    }

    public SinkView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SinkView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.mDownAnimator = null;
        this.mContext = context;
        init();
    }
}
