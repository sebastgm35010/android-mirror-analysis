package net.easyconn.custom.home.base;

import android.content.Context;
import android.graphics.Point;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0012\u0010F\u001a\u00020\u00152\b\u0010G\u001a\u0004\u0018\u00010HH\u0016J\u0018\u0010I\u001a\u00020\u000f2\u0006\u00108\u001a\u0002092\u0006\u0010J\u001a\u000209H\u0002J\b\u0010K\u001a\u00020$H\u0014J\u0012\u0010L\u001a\u00020\u00152\b\u0010M\u001a\u0004\u0018\u00010HH\u0016R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR5\u0010\u001f\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020$0 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R5\u0010)\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020$0 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R&\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020$0 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010&\"\u0004\b.\u0010(R5\u0010/\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020$0 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010&\"\u0004\b1\u0010(R\u001a\u00102\u001a\u000203X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001a\u00108\u001a\u000209X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001a\u0010>\u001a\u00020?X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0014\u0010D\u001a\u00020\u000fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\bE\u0010\u0011¨\u0006N"}, d2 = {"Lnet/easyconn/custom/home/base/InterceptFrameLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "containerKey", "", "getContainerKey", "()Ljava/lang/String;", "setContainerKey", "(Ljava/lang/String;)V", "downEventState", "", "getDownEventState", "()I", "setDownEventState", "(I)V", "isAddList", "", "()Z", "setAddList", "(Z)V", "isEditMode", "setEditMode", "mHandler", "Landroid/os/Handler;", "getMHandler", "()Landroid/os/Handler;", "onClickAddListListener", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "view", "", "getOnClickAddListListener", "()Lkotlin/jvm/functions/Function1;", "setOnClickAddListListener", "(Lkotlin/jvm/functions/Function1;)V", "onClickListener", "getOnClickListener", "setOnClickListener", "onDeleteClick", "getOnDeleteClick", "setOnDeleteClick", "onLongClickListener", "getOnLongClickListener", "setOnLongClickListener", "runnable", "Ljava/lang/Runnable;", "getRunnable", "()Ljava/lang/Runnable;", "setRunnable", "(Ljava/lang/Runnable;)V", "starDownPoint", "Landroid/graphics/Point;", "getStarDownPoint", "()Landroid/graphics/Point;", "setStarDownPoint", "(Landroid/graphics/Point;)V", "time", "", "getTime", "()J", "setTime", "(J)V", "timeIsLong", "getTimeIsLong", "dispatchTouchEvent", "ev", "Landroid/view/MotionEvent;", "distance", "endDownPoint", "onDetachedFromWindow", "onTouchEvent", NotificationCompat.CATEGORY_EVENT, "module_custom_home_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class InterceptFrameLayout extends FrameLayout {

    @NotNull
    private String containerKey;
    private int downEventState;
    private boolean isAddList;
    private boolean isEditMode;

    @NotNull
    private final Handler mHandler;

    @NotNull
    private Function1<? super InterceptFrameLayout, Unit> onClickAddListListener;

    @NotNull
    private Function1<? super InterceptFrameLayout, Unit> onClickListener;

    @NotNull
    private Function1<? super InterceptFrameLayout, Unit> onDeleteClick;

    @NotNull
    private Function1<? super InterceptFrameLayout, Unit> onLongClickListener;

    @NotNull
    private Runnable runnable;

    @NotNull
    private Point starDownPoint;
    private long time;
    private final int timeIsLong;

    public static final class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            Intrinsics.j(msg, "msg");
            super.handleMessage(msg);
            if (msg.what == 100) {
                InterceptFrameLayout.this.getRunnable().run();
            }
        }
    }

    static final class b extends Lambda implements Function1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f58485b = new b();

        b() {
            super(1);
        }

        public final void a(InterceptFrameLayout it) {
            Intrinsics.j(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((InterceptFrameLayout) obj);
            return Unit.f48771a;
        }
    }

    static final class c extends Lambda implements Function1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f58486b = new c();

        c() {
            super(1);
        }

        public final void a(InterceptFrameLayout it) {
            Intrinsics.j(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((InterceptFrameLayout) obj);
            return Unit.f48771a;
        }
    }

    static final class d extends Lambda implements Function1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final d f58487b = new d();

        d() {
            super(1);
        }

        public final void a(InterceptFrameLayout it) {
            Intrinsics.j(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((InterceptFrameLayout) obj);
            return Unit.f48771a;
        }
    }

    static final class e extends Lambda implements Function1 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final e f58488b = new e();

        e() {
            super(1);
        }

        public final void a(InterceptFrameLayout it) {
            Intrinsics.j(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((InterceptFrameLayout) obj);
            return Unit.f48771a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterceptFrameLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.j(context, "context");
        this.timeIsLong = 1000;
        this.containerKey = "";
        this.starDownPoint = new Point();
        this.onDeleteClick = d.f58487b;
        this.onLongClickListener = e.f58488b;
        this.onClickListener = c.f58486b;
        this.onClickAddListListener = b.f58485b;
        this.mHandler = new a(Looper.getMainLooper());
        this.runnable = new Runnable() { // from class: net.easyconn.custom.home.base.c
            @Override // java.lang.Runnable
            public final void run() {
                InterceptFrameLayout.m2466runnable$lambda0(this.f58492b);
            }
        };
    }

    private final int distance(Point starDownPoint, Point endDownPoint) {
        int iAbs = Math.abs(endDownPoint.x - starDownPoint.x);
        int iAbs2 = Math.abs(endDownPoint.y - starDownPoint.y);
        return (int) Math.sqrt((iAbs * iAbs) + (iAbs2 * iAbs2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: runnable$lambda-0, reason: not valid java name */
    public static final void m2466runnable$lambda0(InterceptFrameLayout this$0) {
        Intrinsics.j(this$0, "this$0");
        Log.i("zmin", "普通模式runnable 检测到长按->进入编辑模式");
        this$0.setDownEventState(2);
        this$0.getOnLongClickListener().invoke(this$0);
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0189  */
    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@Nullable MotionEvent ev) {
        net.easyconn.custom.home.b bVar = net.easyconn.custom.home.b.f58460a;
        StringBuilder sb = new StringBuilder();
        sb.append("dispatchTouchEvent: ");
        sb.append(ev == null ? null : Integer.valueOf(ev.getAction()));
        sb.append("   isEditMode: ");
        sb.append(this.isEditMode);
        sb.append("  isAddList:");
        sb.append(this.isAddList);
        sb.append("   downEventState:");
        sb.append(this.downEventState);
        bVar.d("zmin", sb.toString());
        if (this.isEditMode) {
            Integer numValueOf = ev == null ? null : Integer.valueOf(ev.getAction());
            if (numValueOf != null && numValueOf.intValue() == 0) {
                this.starDownPoint.x = (int) (ev == null ? null : Float.valueOf(ev.getX())).floatValue();
                this.starDownPoint.y = (int) (ev == null ? null : Float.valueOf(ev.getY())).floatValue();
            }
        }
        if (this.isEditMode && this.downEventState == 2) {
            Integer numValueOf2 = ev == null ? null : Integer.valueOf(ev.getAction());
            if (numValueOf2 != null && numValueOf2.intValue() == 1) {
                this.downEventState = 0;
                return true;
            }
        }
        if (!this.isEditMode) {
            Integer numValueOf3 = ev != null ? Integer.valueOf(ev.getAction()) : null;
            if (numValueOf3 != null && numValueOf3.intValue() == 0) {
                this.downEventState = 1;
                this.mHandler.sendEmptyMessageDelayed(100, this.timeIsLong);
            } else if (numValueOf3 != null && numValueOf3.intValue() == 1) {
                if (this.downEventState == 1) {
                    this.downEventState = 3;
                }
                this.mHandler.removeMessages(100);
            } else if (numValueOf3 != null && numValueOf3.intValue() == 3) {
                this.downEventState = 0;
                this.mHandler.removeMessages(100);
            }
            int i7 = this.downEventState;
            if (i7 != 1 && i7 != 3) {
                return true;
            }
            bVar.d("zmin", Intrinsics.s("dispatchTouchEvent 分发  ", Integer.valueOf(i7)));
            return super.dispatchTouchEvent(ev);
        }
        if (this.isAddList) {
            Integer numValueOf4 = ev == null ? null : Integer.valueOf(ev.getAction());
            if (numValueOf4 != null && numValueOf4.intValue() == 1) {
                Point point = new Point();
                point.x = (int) (ev == null ? null : Float.valueOf(ev.getX())).floatValue();
                point.y = (int) (ev != null ? Float.valueOf(ev.getY()) : null).floatValue();
                int iDistance = distance(this.starDownPoint, point);
                int scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                bVar.d(" zmin ", "编辑模式  点击了待添加的控件  滑动距离  " + iDistance + "     边界 " + scaledTouchSlop);
                if (iDistance <= scaledTouchSlop) {
                    this.onClickAddListListener.invoke(this);
                }
            }
        } else {
            Integer numValueOf5 = ev == null ? null : Integer.valueOf(ev.getAction());
            if (numValueOf5 != null && numValueOf5.intValue() == 1) {
                if ((ev == null ? null : Double.valueOf(ev.getX())).doubleValue() < ((double) getWidth()) * 0.8d) {
                    bVar.d("zmin", "编辑模式  短按");
                    this.onClickListener.invoke(this);
                } else {
                    if ((ev != null ? Double.valueOf(ev.getY()) : null).doubleValue() <= ((double) getHeight()) * 0.2d) {
                        bVar.d(" zmin ", "编辑模式  点击了关闭");
                        this.onDeleteClick.invoke(this);
                    } else {
                        bVar.d("zmin", "编辑模式  短按");
                        this.onClickListener.invoke(this);
                    }
                }
            }
        }
        return true;
    }

    @NotNull
    public final String getContainerKey() {
        return this.containerKey;
    }

    public final int getDownEventState() {
        return this.downEventState;
    }

    @NotNull
    public final Handler getMHandler() {
        return this.mHandler;
    }

    @NotNull
    public final Function1<InterceptFrameLayout, Unit> getOnClickAddListListener() {
        return this.onClickAddListListener;
    }

    @NotNull
    public final Function1<InterceptFrameLayout, Unit> getOnClickListener() {
        return this.onClickListener;
    }

    @NotNull
    public final Function1<InterceptFrameLayout, Unit> getOnDeleteClick() {
        return this.onDeleteClick;
    }

    @NotNull
    public final Function1<InterceptFrameLayout, Unit> getOnLongClickListener() {
        return this.onLongClickListener;
    }

    @NotNull
    public final Runnable getRunnable() {
        return this.runnable;
    }

    @NotNull
    public final Point getStarDownPoint() {
        return this.starDownPoint;
    }

    public final long getTime() {
        return this.time;
    }

    public final int getTimeIsLong() {
        return this.timeIsLong;
    }

    /* JADX INFO: renamed from: isAddList, reason: from getter */
    public final boolean getIsAddList() {
        return this.isAddList;
    }

    /* JADX INFO: renamed from: isEditMode, reason: from getter */
    public final boolean getIsEditMode() {
        return this.isEditMode;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        net.easyconn.custom.home.b.f58460a.d("InterceptFrameLayout", "onDetachedFromWindow");
        this.mHandler.removeCallbacksAndMessages(null);
    }

    @Override // android.view.View
    public boolean onTouchEvent(@Nullable MotionEvent event) {
        return true;
    }

    public final void setAddList(boolean z6) {
        this.isAddList = z6;
    }

    public final void setContainerKey(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        this.containerKey = str;
    }

    public final void setDownEventState(int i7) {
        this.downEventState = i7;
    }

    public final void setEditMode(boolean z6) {
        this.isEditMode = z6;
    }

    public final void setOnClickAddListListener(@NotNull Function1<? super InterceptFrameLayout, Unit> function1) {
        Intrinsics.j(function1, "<set-?>");
        this.onClickAddListListener = function1;
    }

    public final void setOnClickListener(@NotNull Function1<? super InterceptFrameLayout, Unit> function1) {
        Intrinsics.j(function1, "<set-?>");
        this.onClickListener = function1;
    }

    public final void setOnDeleteClick(@NotNull Function1<? super InterceptFrameLayout, Unit> function1) {
        Intrinsics.j(function1, "<set-?>");
        this.onDeleteClick = function1;
    }

    public final void setOnLongClickListener(@NotNull Function1<? super InterceptFrameLayout, Unit> function1) {
        Intrinsics.j(function1, "<set-?>");
        this.onLongClickListener = function1;
    }

    public final void setRunnable(@NotNull Runnable runnable) {
        Intrinsics.j(runnable, "<set-?>");
        this.runnable = runnable;
    }

    public final void setStarDownPoint(@NotNull Point point) {
        Intrinsics.j(point, "<set-?>");
        this.starDownPoint = point;
    }

    public final void setTime(long j7) {
        this.time = j7;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InterceptFrameLayout(@NotNull Context context) {
        this(context, null);
        Intrinsics.j(context, "context");
    }
}
