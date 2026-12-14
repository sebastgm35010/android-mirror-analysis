package io.github.hyuwah.draggableviewlib;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.umeng.analytics.pro.bc;
import i0.a;
import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated(message = "Setup any view programmatically using DraggableView class instead")
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001&B\u0017\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\u0007J\u0015\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001b¨\u0006'"}, d2 = {"Lio/github/hyuwah/draggableviewlib/DraggableImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "", "draggableSetup", "()V", "", "performClick", "()Z", "", "axis", "setStickyAxis", "(I)V", "isAnimate", "animate", "setAnimate", "(Z)V", "Li0/a;", "draggableListener", "setListener", "(Li0/a;)V", "stickyAxis", "I", "mAnimate", "Z", "Li0/a;", "", "widgetInitialX", "F", "widgetDX", "widgetInitialY", "widgetDY", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Companion", bc.aB, "draggableviewlib_release"}, k = 1, mv = {1, 4, 1})
public final class DraggableImageView extends AppCompatImageView {
    public static final int NON_STICKY = 0;
    public static final int STICKY_AXIS_X = 1;
    public static final int STICKY_AXIS_XY = 3;
    public static final int STICKY_AXIS_Y = 2;
    private HashMap _$_findViewCache;
    private a draggableListener;
    private boolean mAnimate;
    private int stickyAxis;
    private float widgetDX;
    private float widgetDY;
    private float widgetInitialX;
    private float widgetInitialY;

    static final class b implements View.OnTouchListener {

        static final class a implements ValueAnimator.AnimatorUpdateListener {

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            final /* synthetic */ View f47973f0;

            a(View view) {
                this.f47973f0 = view;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                DraggableImageView.access$getDraggableListener$p(DraggableImageView.this);
            }
        }

        /* JADX INFO: renamed from: io.github.hyuwah.draggableviewlib.DraggableImageView$b$b, reason: collision with other inner class name */
        static final class C0217b implements ValueAnimator.AnimatorUpdateListener {

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            final /* synthetic */ View f47975f0;

            C0217b(View view) {
                this.f47975f0 = view;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                DraggableImageView.access$getDraggableListener$p(DraggableImageView.this);
            }
        }

        static final class c implements ValueAnimator.AnimatorUpdateListener {

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            final /* synthetic */ View f47977f0;

            c(View view) {
                this.f47977f0 = view;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                DraggableImageView.access$getDraggableListener$p(DraggableImageView.this);
            }
        }

        static final class d implements ValueAnimator.AnimatorUpdateListener {

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            final /* synthetic */ View f47979f0;

            d(View view) {
                this.f47979f0 = view;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                DraggableImageView.access$getDraggableListener$p(DraggableImageView.this);
            }
        }

        static final class e implements ValueAnimator.AnimatorUpdateListener {

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            final /* synthetic */ View f47981f0;

            e(View view) {
                this.f47981f0 = view;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                DraggableImageView.access$getDraggableListener$p(DraggableImageView.this);
            }
        }

        static final class f implements ValueAnimator.AnimatorUpdateListener {

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            final /* synthetic */ View f47983f0;

            f(View view) {
                this.f47983f0 = view;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                DraggableImageView.access$getDraggableListener$p(DraggableImageView.this);
            }
        }

        static final class g implements ValueAnimator.AnimatorUpdateListener {

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            final /* synthetic */ View f47985f0;

            g(View view) {
                this.f47985f0 = view;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                DraggableImageView.access$getDraggableListener$p(DraggableImageView.this);
            }
        }

        static final class h implements ValueAnimator.AnimatorUpdateListener {

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            final /* synthetic */ View f47987f0;

            h(View view) {
                this.f47987f0 = view;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                DraggableImageView.access$getDraggableListener$p(DraggableImageView.this);
            }
        }

        static final class i implements ValueAnimator.AnimatorUpdateListener {

            /* JADX INFO: renamed from: f0, reason: collision with root package name */
            final /* synthetic */ View f47989f0;

            i(View view) {
                this.f47989f0 = view;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                DraggableImageView.access$getDraggableListener$p(DraggableImageView.this);
            }
        }

        b() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View v6, MotionEvent event) {
            Intrinsics.i(v6, "v");
            Object parent = v6.getParent();
            if (parent == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.View");
            }
            View view = (View) parent;
            int height = view.getHeight();
            int width = view.getWidth();
            int width2 = width - v6.getWidth();
            int i7 = width / 2;
            int height2 = height - v6.getHeight();
            int i8 = height / 2;
            Intrinsics.i(event, "event");
            int actionMasked = event.getActionMasked();
            if (actionMasked == 0) {
                DraggableImageView.this.widgetDX = v6.getX() - event.getRawX();
                DraggableImageView.this.widgetDY = v6.getY() - event.getRawY();
                DraggableImageView.this.widgetInitialX = v6.getX();
                DraggableImageView.this.widgetInitialY = v6.getY();
            } else if (actionMasked == 1) {
                int i9 = DraggableImageView.this.stickyAxis;
                if (i9 != 1) {
                    if (i9 != 2) {
                        if (i9 == 3) {
                            if (event.getRawX() < i7) {
                                if (DraggableImageView.this.mAnimate) {
                                    v6.animate().x(0.0f).setDuration(250L).setUpdateListener(new g(v6)).start();
                                }
                                v6.setX(0.0f);
                            } else if (DraggableImageView.this.mAnimate) {
                                v6.animate().x(width2).setDuration(250L).setUpdateListener(new f(v6)).start();
                            } else {
                                v6.setX(width2);
                            }
                            if (event.getRawY() >= i8) {
                                if (DraggableImageView.this.mAnimate) {
                                    v6.animate().y(height2).setDuration(250L).setUpdateListener(new h(v6)).start();
                                } else {
                                    v6.setY(height2);
                                }
                            } else if (DraggableImageView.this.mAnimate) {
                                v6.animate().y(0.0f).setDuration(250L).setUpdateListener(new i(v6)).start();
                            } else {
                                v6.setY(0.0f);
                            }
                        }
                    } else if (event.getRawY() >= i8) {
                        if (DraggableImageView.this.mAnimate) {
                            v6.animate().y(height2).setDuration(250L).setUpdateListener(new c(v6)).start();
                        } else {
                            v6.setY(height2);
                        }
                    } else if (DraggableImageView.this.mAnimate) {
                        v6.animate().y(0.0f).setDuration(250L).setUpdateListener(new d(v6)).start();
                    } else if (DraggableImageView.this.mAnimate) {
                        v6.animate().y(0.0f).setDuration(250L).setUpdateListener(new e(v6)).start();
                    } else {
                        v6.setY(0.0f);
                    }
                } else if (event.getRawX() >= i7) {
                    if (DraggableImageView.this.mAnimate) {
                        v6.animate().x(width2).setDuration(250L).setUpdateListener(new a(v6)).start();
                    } else {
                        v6.setX(width2);
                    }
                } else if (DraggableImageView.this.mAnimate) {
                    v6.animate().x(0.0f).setDuration(250L).setUpdateListener(new C0217b(v6)).start();
                } else {
                    v6.setX(0.0f);
                }
                float f7 = 16;
                if (Math.abs(v6.getX() - DraggableImageView.this.widgetInitialX) <= f7 && Math.abs(v6.getY() - DraggableImageView.this.widgetInitialY) <= f7) {
                    DraggableImageView.this.performClick();
                }
            } else {
                if (actionMasked != 2) {
                    return false;
                }
                v6.setX(Math.min(width2, Math.max(0.0f, event.getRawX() + DraggableImageView.this.widgetDX)));
                v6.setY(Math.min(height2, Math.max(0.0f, event.getRawY() + DraggableImageView.this.widgetDY)));
                DraggableImageView.access$getDraggableListener$p(DraggableImageView.this);
            }
            return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraggableImageView(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.j(context, "context");
        Intrinsics.j(attrs, "attrs");
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attrs, R.styleable.DraggableImageView, 0, 0);
        try {
            this.stickyAxis = typedArrayObtainStyledAttributes.getInteger(R.styleable.DraggableImageView_sticky, 0);
            this.mAnimate = typedArrayObtainStyledAttributes.getBoolean(R.styleable.DraggableImageView_animate, false);
            typedArrayObtainStyledAttributes.recycle();
            draggableSetup();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static final /* synthetic */ a access$getDraggableListener$p(DraggableImageView draggableImageView) {
        draggableImageView.getClass();
        return null;
    }

    private final void draggableSetup() {
        setOnTouchListener(new b());
    }

    public void _$_clearFindViewByIdCache() {
        HashMap map = this._$_findViewCache;
        if (map != null) {
            map.clear();
        }
    }

    public View _$_findCachedViewById(int i7) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i7));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i7);
        this._$_findViewCache.put(Integer.valueOf(i7), viewFindViewById);
        return viewFindViewById;
    }

    /* JADX INFO: renamed from: isAnimate, reason: from getter */
    public final boolean getMAnimate() {
        return this.mAnimate;
    }

    @Override // android.view.View
    public boolean performClick() {
        return super.performClick();
    }

    public final void setAnimate(boolean animate) {
        this.mAnimate = animate;
        invalidate();
        requestLayout();
    }

    public final void setStickyAxis(int axis) {
        if (axis == 0 || axis == 1 || axis == 2 || axis == 3) {
            this.stickyAxis = axis;
            invalidate();
            requestLayout();
        }
    }

    public final void setListener(@Nullable a draggableListener) {
    }
}
