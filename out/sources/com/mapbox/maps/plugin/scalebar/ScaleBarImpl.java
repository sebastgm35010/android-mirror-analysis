package com.mapbox.maps.plugin.scalebar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import com.mapbox.maps.plugin.scalebar.generated.ScaleBarSettings;
import java.lang.ref.WeakReference;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\u0018\u0000 d2\u00020\u00012\u00020\u0002:\u0002deB\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB\u001f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJW\u0010J\u001a\u00020\u00112\u0006\u0010K\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0018\u00100\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n02012\u0006\u0010?\u001a\u00020\r2\u0006\u0010L\u001a\u00020\u00152\u0006\u0010A\u001a\u00020B2\u0006\u0010M\u001a\u00020\nH\u0001¢\u0006\u0002\bNJJ\u0010O\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150P2\u0006\u0010Q\u001a\u00020B2\u0006\u0010R\u001a\u00020\u00152\u0006\u0010S\u001a\u00020T2\u0006\u0010?\u001a\u00020\r2\u0006\u0010L\u001a\u00020\u00152\u0006\u0010M\u001a\u00020\nH\u0002J\u0019\u0010U\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001502H\u0001¢\u0006\u0002\bVJ(\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020/2\u0006\u0010Q\u001a\u00020B2\u0006\u0010Z\u001a\u00020\u00152\u0006\u0010[\u001a\u00020\u0015H\u0002J\u001d\u0010\\\u001a\u00020B2\u0006\u0010]\u001a\u00020\u00152\u0006\u0010A\u001a\u00020BH\u0000¢\u0006\u0002\b^J\u0010\u0010_\u001a\u00020X2\u0006\u0010Y\u001a\u00020/H\u0014J\u0018\u0010`\u001a\u00020X2\u0006\u0010a\u001a\u00020\n2\u0006\u0010b\u001a\u00020\nH\u0014J\f\u0010c\u001a\u00020\u0015*\u00020\u0015H\u0002R\u0014\u0010\f\u001a\u00020\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0015@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u001b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\"\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0015@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0018\"\u0004\b$\u0010\u001aR\u001a\u0010%\u001a\u00020\u0015X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0018\"\u0004\b'\u0010\u001aR\u001c\u0010(\u001a\u00020)8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R,\u00100\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0201X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u00108\u001a\u0002072\u0006\u0010\u0014\u001a\u000207@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0014\u0010=\u001a\u00020\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\u000fR\u0014\u0010?\u001a\u00020\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010\u000fR\u001a\u0010A\u001a\u00020BX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR$\u0010G\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u001b@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\u001e\"\u0004\bI\u0010 ¨\u0006f"}, d2 = {"Lcom/mapbox/maps/plugin/scalebar/ScaleBarImpl;", "Lcom/mapbox/maps/plugin/scalebar/ScaleBar;", "Landroid/view/View;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "barPaint", "Landroid/graphics/Paint;", "getBarPaint$plugin_scalebar_publicRelease", "()Landroid/graphics/Paint;", "currentSegmentsConfiguration", "Lcom/mapbox/maps/plugin/scalebar/SegmentsConfiguration;", "decimalFormat", "Ljava/text/DecimalFormat;", EasyDriveProp.VALUE, "", "distancePerPixel", "getDistancePerPixel", "()F", "setDistancePerPixel", "(F)V", "", "enable", "getEnable", "()Z", "setEnable", "(Z)V", "isScaleBarVisible", "mapViewWidth", "getMapViewWidth", "setMapViewWidth", "pixelRatio", "getPixelRatio", "setPixelRatio", "refreshHandler", "Lcom/mapbox/maps/plugin/scalebar/ScaleBarImpl$RefreshHandler;", "getRefreshHandler$plugin_scalebar_publicRelease$annotations", "()V", "getRefreshHandler$plugin_scalebar_publicRelease", "()Lcom/mapbox/maps/plugin/scalebar/ScaleBarImpl$RefreshHandler;", "reusableCanvas", "Landroid/graphics/Canvas;", "scaleTable", "", "Landroid/util/Pair;", "getScaleTable$plugin_scalebar_publicRelease", "()Ljava/util/List;", "setScaleTable$plugin_scalebar_publicRelease", "(Ljava/util/List;)V", "Lcom/mapbox/maps/plugin/scalebar/generated/ScaleBarSettings;", "settings", "getSettings", "()Lcom/mapbox/maps/plugin/scalebar/generated/ScaleBarSettings;", "setSettings", "(Lcom/mapbox/maps/plugin/scalebar/generated/ScaleBarSettings;)V", "strokePaint", "getStrokePaint$plugin_scalebar_publicRelease", "textPaint", "getTextPaint$plugin_scalebar_publicRelease", "unit", "", "getUnit$plugin_scalebar_publicRelease", "()Ljava/lang/String;", "setUnit$plugin_scalebar_publicRelease", "(Ljava/lang/String;)V", "useContinuousRendering", "getUseContinuousRendering", "setUseContinuousRendering", "calculateSegmentsConfiguration", "maxDistance", "strokeWidth", "rightMarginPx", "calculateSegmentsConfiguration$plugin_scalebar_publicRelease", "calculateTextPositions", "Lkotlin/Triple;", "text", "anchorXPx", "alignment", "Landroid/graphics/Paint$Align;", "calculateWidthAndHeight", "calculateWidthAndHeight$plugin_scalebar_publicRelease", "drawText", "", "canvas", "x", "y", "getDistanceText", "distance", "getDistanceText$plugin_scalebar_publicRelease", "onDraw", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "toOneDecimal", "Companion", "RefreshHandler", "plugin-scalebar_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ScaleBarImpl extends View implements ScaleBar {
    public static final float DEFAULT_MAPVIEW_WIDTH = 0.0f;
    public static final float DEFAULT_PIXEL_RATIO = 1.0f;
    public static final int INTERNAL_PADDING_DP = 10;
    public static final int MSG_RENDER_CONTINUOUS = 1;
    public static final int MSG_RENDER_ON_DEMAND = 0;

    @NotNull
    private final Paint barPaint;

    @Nullable
    private SegmentsConfiguration currentSegmentsConfiguration;

    @NotNull
    private final DecimalFormat decimalFormat;
    private float distancePerPixel;
    private boolean isScaleBarVisible;
    private float mapViewWidth;
    private float pixelRatio;

    @NotNull
    private final RefreshHandler refreshHandler;

    @Nullable
    private Canvas reusableCanvas;

    @NotNull
    private List<? extends Pair<Integer, Integer>> scaleTable;

    @NotNull
    private ScaleBarSettings settings;

    @NotNull
    private final Paint strokePaint;

    @NotNull
    private final Paint textPaint;

    @NotNull
    private String unit;
    private boolean useContinuousRendering;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/mapbox/maps/plugin/scalebar/ScaleBarImpl$RefreshHandler;", "Landroid/os/Handler;", "scaleBarImpl", "Lcom/mapbox/maps/plugin/scalebar/ScaleBarImpl;", "(Lcom/mapbox/maps/plugin/scalebar/ScaleBarImpl;)V", "scaleBarWidgetWeakReference", "Ljava/lang/ref/WeakReference;", "handleMessage", "", NotificationCompat.CATEGORY_MESSAGE, "Landroid/os/Message;", "plugin-scalebar_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class RefreshHandler extends Handler {

        @NotNull
        private WeakReference<ScaleBarImpl> scaleBarWidgetWeakReference;

        public RefreshHandler(@NotNull ScaleBarImpl scaleBarImpl) {
            Intrinsics.j(scaleBarImpl, "scaleBarImpl");
            this.scaleBarWidgetWeakReference = new WeakReference<>(scaleBarImpl);
        }

        @Override // android.os.Handler
        public void handleMessage(@NotNull Message msg) {
            Intrinsics.j(msg, "msg");
            ScaleBarImpl scaleBarImpl = this.scaleBarWidgetWeakReference.get();
            if (scaleBarImpl == null) {
                return;
            }
            int i7 = msg.what;
            if (i7 == 0) {
                scaleBarImpl.invalidate();
            } else {
                if (i7 != 1) {
                    return;
                }
                if (scaleBarImpl.reusableCanvas == null) {
                    scaleBarImpl.invalidate();
                } else {
                    scaleBarImpl.draw(scaleBarImpl.reusableCanvas);
                }
                sendEmptyMessageDelayed(1, scaleBarImpl.getSettings().getRefreshInterval());
            }
        }
    }

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Paint.Align.values().length];
            iArr[Paint.Align.LEFT.ordinal()] = 1;
            iArr[Paint.Align.CENTER.ordinal()] = 2;
            iArr[Paint.Align.RIGHT.ordinal()] = 3;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScaleBarImpl(@NotNull Context context) {
        super(context);
        Intrinsics.j(context, "context");
        this.scaleTable = ScaleBarConstantKt.getMetricTable();
        Paint paint = new Paint();
        this.textPaint = paint;
        Paint paint2 = new Paint();
        this.barPaint = paint2;
        Paint paint3 = new Paint();
        this.strokePaint = paint3;
        this.unit = ScaleBarConstantKt.METER_UNIT;
        this.pixelRatio = 1.0f;
        this.decimalFormat = new DecimalFormat("0.#");
        this.settings = new ScaleBarSettings(false, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, false, 0L, false, 0.0f, false, 524287, null);
        paint.setAntiAlias(true);
        Paint.Align align = Paint.Align.CENTER;
        paint.setTextAlign(align);
        paint3.setAntiAlias(true);
        paint3.setTextAlign(align);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setColor(-1);
        paint2.setAntiAlias(true);
        RefreshHandler refreshHandler = new RefreshHandler(this);
        if (getUseContinuousRendering()) {
            refreshHandler.sendEmptyMessage(1);
        }
        Unit unit = Unit.f48771a;
        this.refreshHandler = refreshHandler;
    }

    private final Triple<Float, Float, Float> calculateTextPositions(String text, float anchorXPx, Paint.Align alignment, Paint textPaint, float strokeWidth, int rightMarginPx) {
        float f7;
        float fMeasureText = textPaint.measureText(text);
        float f8 = strokeWidth / 2.0f;
        float f9 = anchorXPx + f8;
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        int i7 = iArr[alignment.ordinal()];
        if (i7 == 1) {
            f7 = fMeasureText;
        } else if (i7 == 2) {
            f7 = fMeasureText / 2;
        } else {
            if (i7 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            f7 = 0.0f;
        }
        float f10 = f9 + f7;
        float f11 = rightMarginPx;
        if (f10 > f11) {
            anchorXPx -= f10 - f11;
        }
        float f12 = anchorXPx - f8;
        int i8 = iArr[alignment.ordinal()];
        if (i8 == 1) {
            fMeasureText = 0.0f;
        } else if (i8 == 2) {
            fMeasureText /= 2;
        } else if (i8 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        float f13 = f12 - fMeasureText;
        if (f13 < 0.0f) {
            float f14 = strokeWidth / 2;
            f13 += f14;
            anchorXPx += f14;
            f10 += f14;
        }
        return new Triple<>(Float.valueOf(toOneDecimal(f13)), Float.valueOf(toOneDecimal(f10)), Float.valueOf(toOneDecimal(anchorXPx)));
    }

    private final void drawText(Canvas canvas, String text, float x6, float y6) {
        if (getSettings().getShowTextBorder()) {
            canvas.drawText(text, x6, y6, this.strokePaint);
        }
        canvas.drawText(text, x6, y6, this.textPaint);
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getRefreshHandler$plugin_scalebar_publicRelease$annotations() {
    }

    private final float toOneDecimal(float f7) {
        return ((int) (f7 * 10)) / 10.0f;
    }

    @VisibleForTesting(otherwise = 2)
    @NotNull
    public final SegmentsConfiguration calculateSegmentsConfiguration$plugin_scalebar_publicRelease(float maxDistance, float distancePerPixel, @NotNull List<? extends Pair<Integer, Integer>> scaleTable, @NotNull Paint textPaint, float strokeWidth, @NotNull String unit, int rightMarginPx) {
        Pair<Integer, Integer> pairPrevious;
        float f7;
        Intrinsics.j(scaleTable, "scaleTable");
        Intrinsics.j(textPaint, "textPaint");
        Intrinsics.j(unit, "unit");
        ListIterator<? extends Pair<Integer, Integer>> listIterator = scaleTable.listIterator(scaleTable.size());
        do {
            if (!listIterator.hasPrevious()) {
                pairPrevious = null;
                break;
            }
            pairPrevious = listIterator.previous();
        } while (((Number) pairPrevious.first).intValue() > maxDistance);
        Pair<Integer, Integer> pair = pairPrevious;
        int i7 = 0;
        if (pair == null) {
            pair = scaleTable.get(0);
        }
        float fIntValue = ((Number) pair.first).intValue();
        Object obj = pair.second;
        Intrinsics.i(obj, "pair.second");
        int iIntValue = ((Number) obj).intValue();
        float oneDecimal = fIntValue / iIntValue;
        while (iIntValue * oneDecimal > maxDistance && iIntValue > 0) {
            iIntValue--;
            fIntValue = iIntValue * oneDecimal;
        }
        if (iIntValue == 0) {
            oneDecimal = toOneDecimal(maxDistance);
            f7 = oneDecimal;
            iIntValue = 1;
        } else {
            f7 = fIntValue;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        float f8 = 0.0f;
        int i8 = iIntValue;
        int i9 = 1;
        while (i9 != 0) {
            float f9 = f7 / i8;
            float oneDecimal2 = toOneDecimal(f9 / distancePerPixel);
            arrayList.clear();
            arrayList2.clear();
            if (i8 >= 0) {
                int i10 = i7;
                while (true) {
                    int i11 = i10 + 1;
                    float f10 = i10;
                    arrayList.add(i10, getDistanceText$plugin_scalebar_publicRelease(f9 * f10, unit));
                    int i12 = i10;
                    arrayList2.add(i12, calculateTextPositions((String) arrayList.get(i10), oneDecimal2 * f10, i10 == 0 ? Paint.Align.LEFT : Paint.Align.CENTER, textPaint, strokeWidth, rightMarginPx));
                    if (i12 == i8) {
                        break;
                    }
                    i10 = i11;
                }
            }
            int size = arrayList2.size() - 1;
            i9 = 0;
            if (size <= 0) {
                i7 = i9;
                break;
                break;
            }
            while (true) {
                int i13 = i9 + 1;
                if (((Number) ((Triple) arrayList2.get(i9)).j()).floatValue() < ((Number) ((Triple) arrayList2.get(i13)).i()).floatValue()) {
                    i9 = 0;
                    if (i13 < size) {
                        i9 = i13;
                    }
                } else {
                    if (i8 != 1) {
                        i8--;
                        i7 = 0;
                        i9 = 1;
                        break;
                    }
                    i9 = 0;
                    arrayList.set(0, "");
                }
                i7 = i9;
                break;
            }
            oneDecimal = f9;
            f8 = oneDecimal2;
        }
        return new SegmentsConfiguration(oneDecimal, f8, i8, CollectionsKt___CollectionsKt.S0(arrayList), CollectionsKt___CollectionsKt.S0(arrayList2));
    }

    @VisibleForTesting(otherwise = 2)
    @NotNull
    public final Pair<Float, Float> calculateWidthAndHeight$plugin_scalebar_publicRelease() {
        float mapViewWidth = (getMapViewWidth() * getSettings().getRatio()) + (10 * getPixelRatio());
        ScaleBarSettings settings = getSettings();
        return new Pair<>(Float.valueOf(mapViewWidth), Float.valueOf(settings.getTextBarMargin() + settings.getTextSize() + settings.getHeight() + (settings.getBorderWidth() * 2)));
    }

    @NotNull
    /* JADX INFO: renamed from: getBarPaint$plugin_scalebar_publicRelease, reason: from getter */
    public final Paint getBarPaint() {
        return this.barPaint;
    }

    @Override // com.mapbox.maps.plugin.scalebar.ScaleBar
    public float getDistancePerPixel() {
        return this.distancePerPixel;
    }

    @NotNull
    public final String getDistanceText$plugin_scalebar_publicRelease(float distance, @NotNull String unit) {
        Intrinsics.j(unit, "unit");
        if (distance == 0.0f) {
            return "0";
        }
        if (Intrinsics.e(ScaleBarConstantKt.METER_UNIT, unit)) {
            return distance < 1000.0f ? Intrinsics.s(this.decimalFormat.format(Float.valueOf(distance)), unit) : Intrinsics.s(this.decimalFormat.format((((double) distance) * 1.0d) / ((double) 1000)), ScaleBarConstantKt.KILOMETER_UNIT);
        }
        return distance < 5280.0f ? Intrinsics.s(this.decimalFormat.format(Float.valueOf(distance)), unit) : Intrinsics.s(this.decimalFormat.format((((double) distance) * 1.0d) / ((double) ScaleBarConstantKt.FEET_PER_MILE)), ScaleBarConstantKt.MILE_UNIT);
    }

    @Override // com.mapbox.maps.plugin.scalebar.ScaleBar
    /* JADX INFO: renamed from: getEnable, reason: from getter */
    public boolean getIsScaleBarVisible() {
        return this.isScaleBarVisible;
    }

    @Override // com.mapbox.maps.plugin.scalebar.ScaleBar
    public float getMapViewWidth() {
        return this.mapViewWidth;
    }

    @Override // com.mapbox.maps.plugin.scalebar.ScaleBar
    public float getPixelRatio() {
        return this.pixelRatio;
    }

    @NotNull
    /* JADX INFO: renamed from: getRefreshHandler$plugin_scalebar_publicRelease, reason: from getter */
    public final RefreshHandler getRefreshHandler() {
        return this.refreshHandler;
    }

    @NotNull
    public final List<Pair<Integer, Integer>> getScaleTable$plugin_scalebar_publicRelease() {
        return this.scaleTable;
    }

    @Override // com.mapbox.maps.plugin.scalebar.ScaleBar
    @NotNull
    public ScaleBarSettings getSettings() {
        return this.settings;
    }

    @NotNull
    /* JADX INFO: renamed from: getStrokePaint$plugin_scalebar_publicRelease, reason: from getter */
    public final Paint getStrokePaint() {
        return this.strokePaint;
    }

    @NotNull
    /* JADX INFO: renamed from: getTextPaint$plugin_scalebar_publicRelease, reason: from getter */
    public final Paint getTextPaint() {
        return this.textPaint;
    }

    @NotNull
    /* JADX INFO: renamed from: getUnit$plugin_scalebar_publicRelease, reason: from getter */
    public final String getUnit() {
        return this.unit;
    }

    @Override // com.mapbox.maps.plugin.scalebar.ScaleBar
    public boolean getUseContinuousRendering() {
        return this.useContinuousRendering;
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas canvas) {
        Intrinsics.j(canvas, "canvas");
        int i7 = 0;
        if (getUseContinuousRendering()) {
            if (!this.isScaleBarVisible) {
                canvas.drawARGB(0, 0, 0, 0);
                return;
            } else if (this.reusableCanvas != null) {
                return;
            }
        }
        if (getDistancePerPixel() <= 0.0f || getMapViewWidth() <= 0.0f || getWidth() <= 0) {
            return;
        }
        ScaleBarSettings settings = getSettings();
        float mapViewWidth = getMapViewWidth() * getDistancePerPixel() * settings.getRatio();
        if (mapViewWidth <= 0.1f) {
            canvas.drawARGB(0, 0, 0, 0);
            return;
        }
        SegmentsConfiguration segmentsConfigurationCalculateSegmentsConfiguration$plugin_scalebar_publicRelease = calculateSegmentsConfiguration$plugin_scalebar_publicRelease(mapViewWidth, getDistancePerPixel(), getScaleTable$plugin_scalebar_publicRelease(), getTextPaint(), getStrokePaint().getStrokeWidth(), getUnit(), getWidth());
        this.currentSegmentsConfiguration = segmentsConfigurationCalculateSegmentsConfiguration$plugin_scalebar_publicRelease;
        getBarPaint().setStyle(Paint.Style.FILL_AND_STROKE);
        getBarPaint().setColor(settings.getSecondaryColor());
        float unitBarWidth = segmentsConfigurationCalculateSegmentsConfiguration$plugin_scalebar_publicRelease.getUnitBarWidth() * segmentsConfigurationCalculateSegmentsConfiguration$plugin_scalebar_publicRelease.getRectCount();
        float f7 = 2;
        canvas.drawRect(0.0f, (settings.getTextBarMargin() + settings.getTextSize()) - (settings.getBorderWidth() * f7), unitBarWidth + (settings.getBorderWidth() * f7), settings.getTextBarMargin() + settings.getTextSize() + settings.getHeight() + (settings.getBorderWidth() * f7), getBarPaint());
        getBarPaint().setColor(settings.getPrimaryColor());
        canvas.drawRect(settings.getBorderWidth(), (settings.getTextBarMargin() + settings.getTextSize()) - settings.getBorderWidth(), unitBarWidth + settings.getBorderWidth(), settings.getTextBarMargin() + settings.getTextSize() + settings.getHeight() + settings.getBorderWidth(), getBarPaint());
        getBarPaint().setStyle(Paint.Style.FILL);
        int rectCount = segmentsConfigurationCalculateSegmentsConfiguration$plugin_scalebar_publicRelease.getRectCount();
        if (rectCount >= 0) {
            while (true) {
                int i8 = i7 + 1;
                getBarPaint().setColor(i7 % 2 == 0 ? settings.getPrimaryColor() : settings.getSecondaryColor());
                String str = segmentsConfigurationCalculateSegmentsConfiguration$plugin_scalebar_publicRelease.getLabelTexts().get(i7);
                if (i7 == 0) {
                    Paint textPaint = getTextPaint();
                    Paint.Align align = Paint.Align.LEFT;
                    textPaint.setTextAlign(align);
                    getStrokePaint().setTextAlign(align);
                } else {
                    Paint textPaint2 = getTextPaint();
                    Paint.Align align2 = Paint.Align.CENTER;
                    textPaint2.setTextAlign(align2);
                    getStrokePaint().setTextAlign(align2);
                }
                drawText(canvas, str, ((Number) segmentsConfigurationCalculateSegmentsConfiguration$plugin_scalebar_publicRelease.getLabelMarginsAndAnchor().get(i7).k()).floatValue(), settings.getTextSize());
                if (i7 != segmentsConfigurationCalculateSegmentsConfiguration$plugin_scalebar_publicRelease.getRectCount()) {
                    canvas.drawRect((settings.getBorderWidth() * f7) + (segmentsConfigurationCalculateSegmentsConfiguration$plugin_scalebar_publicRelease.getUnitBarWidth() * i7), settings.getTextBarMargin() + settings.getTextSize(), segmentsConfigurationCalculateSegmentsConfiguration$plugin_scalebar_publicRelease.getUnitBarWidth() * i8, settings.getTextBarMargin() + settings.getTextSize() + settings.getHeight(), getBarPaint());
                }
                if (i7 == rectCount) {
                    break;
                } else {
                    i7 = i8;
                }
            }
        }
        if (getUseContinuousRendering()) {
            this.reusableCanvas = canvas;
        }
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Pair<Float, Float> pairCalculateWidthAndHeight$plugin_scalebar_publicRelease = calculateWidthAndHeight$plugin_scalebar_publicRelease();
        setMeasuredDimension((int) ((Number) pairCalculateWidthAndHeight$plugin_scalebar_publicRelease.first).floatValue(), (int) ((Number) pairCalculateWidthAndHeight$plugin_scalebar_publicRelease.second).floatValue());
    }

    @Override // com.mapbox.maps.plugin.scalebar.ScaleBar
    public void setDistancePerPixel(float f7) {
        if (!getSettings().isMetricUnits()) {
            f7 *= 3.2808f;
        }
        if (this.distancePerPixel == f7) {
            return;
        }
        this.distancePerPixel = f7;
        if (getUseContinuousRendering()) {
            this.reusableCanvas = null;
        } else {
            if (Intrinsics.e(calculateSegmentsConfiguration$plugin_scalebar_publicRelease(getMapViewWidth() * getDistancePerPixel() * getSettings().getRatio(), this.distancePerPixel, this.scaleTable, this.textPaint, this.strokePaint.getStrokeWidth(), this.unit, getWidth()), this.currentSegmentsConfiguration) || this.refreshHandler.hasMessages(0)) {
                return;
            }
            this.refreshHandler.sendEmptyMessageDelayed(0, getSettings().getRefreshInterval());
        }
    }

    @Override // com.mapbox.maps.plugin.scalebar.ScaleBar
    public void setEnable(boolean z6) {
        this.isScaleBarVisible = z6;
        if (getUseContinuousRendering()) {
            return;
        }
        setVisibility(z6 ? 0 : 8);
    }

    @Override // com.mapbox.maps.plugin.scalebar.ScaleBar
    public void setMapViewWidth(float f7) {
        this.mapViewWidth = f7;
        post(new Runnable() { // from class: com.mapbox.maps.plugin.scalebar.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f45131b.requestLayout();
            }
        });
    }

    @Override // com.mapbox.maps.plugin.scalebar.ScaleBar
    public void setPixelRatio(float f7) {
        this.pixelRatio = f7;
    }

    public final void setScaleTable$plugin_scalebar_publicRelease(@NotNull List<? extends Pair<Integer, Integer>> list) {
        Intrinsics.j(list, "<set-?>");
        this.scaleTable = list;
    }

    @Override // com.mapbox.maps.plugin.scalebar.ScaleBar
    public void setSettings(@NotNull ScaleBarSettings value) {
        Intrinsics.j(value, "value");
        this.textPaint.setColor(value.getTextColor());
        this.textPaint.setTextSize(value.getTextSize());
        this.strokePaint.setTextSize(value.getTextSize());
        this.scaleTable = value.isMetricUnits() ? ScaleBarConstantKt.getMetricTable() : ScaleBarConstantKt.getImperialTable();
        this.unit = value.isMetricUnits() ? ScaleBarConstantKt.METER_UNIT : ScaleBarConstantKt.FEET_UNIT;
        this.strokePaint.setStrokeWidth(value.getShowTextBorder() ? value.getTextBorderWidth() : 0.0f);
        setEnable(value.getEnabled());
        if (getUseContinuousRendering()) {
            this.reusableCanvas = null;
        } else if (!this.refreshHandler.hasMessages(0)) {
            this.refreshHandler.sendEmptyMessageDelayed(0, value.getRefreshInterval());
        }
        this.settings = value;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.gravity = value.getPosition();
        layoutParams2.setMargins((int) value.getMarginLeft(), (int) value.getMarginTop(), (int) value.getMarginRight(), (int) value.getMarginBottom());
        setMapViewWidth(getMapViewWidth());
    }

    public final void setUnit$plugin_scalebar_publicRelease(@NotNull String str) {
        Intrinsics.j(str, "<set-?>");
        this.unit = str;
    }

    @Override // com.mapbox.maps.plugin.scalebar.ScaleBar
    public void setUseContinuousRendering(boolean z6) {
        if (z6) {
            if (!this.isScaleBarVisible) {
                setVisibility(0);
            }
            this.refreshHandler.removeMessages(0);
            this.refreshHandler.sendEmptyMessage(1);
        } else {
            if (!this.isScaleBarVisible) {
                setVisibility(8);
            }
            this.refreshHandler.removeMessages(1);
            this.reusableCanvas = null;
        }
        this.useContinuousRendering = z6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScaleBarImpl(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.j(context, "context");
        Intrinsics.j(attrs, "attrs");
        this.scaleTable = ScaleBarConstantKt.getMetricTable();
        Paint paint = new Paint();
        this.textPaint = paint;
        Paint paint2 = new Paint();
        this.barPaint = paint2;
        Paint paint3 = new Paint();
        this.strokePaint = paint3;
        this.unit = ScaleBarConstantKt.METER_UNIT;
        this.pixelRatio = 1.0f;
        this.decimalFormat = new DecimalFormat("0.#");
        this.settings = new ScaleBarSettings(false, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, false, 0L, false, 0.0f, false, 524287, null);
        paint.setAntiAlias(true);
        Paint.Align align = Paint.Align.CENTER;
        paint.setTextAlign(align);
        paint3.setAntiAlias(true);
        paint3.setTextAlign(align);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setColor(-1);
        paint2.setAntiAlias(true);
        RefreshHandler refreshHandler = new RefreshHandler(this);
        if (getUseContinuousRendering()) {
            refreshHandler.sendEmptyMessage(1);
        }
        Unit unit = Unit.f48771a;
        this.refreshHandler = refreshHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScaleBarImpl(@NotNull Context context, @NotNull AttributeSet attrs, int i7) {
        super(context, attrs, i7);
        Intrinsics.j(context, "context");
        Intrinsics.j(attrs, "attrs");
        this.scaleTable = ScaleBarConstantKt.getMetricTable();
        Paint paint = new Paint();
        this.textPaint = paint;
        Paint paint2 = new Paint();
        this.barPaint = paint2;
        Paint paint3 = new Paint();
        this.strokePaint = paint3;
        this.unit = ScaleBarConstantKt.METER_UNIT;
        this.pixelRatio = 1.0f;
        this.decimalFormat = new DecimalFormat("0.#");
        this.settings = new ScaleBarSettings(false, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, false, 0L, false, 0.0f, false, 524287, null);
        paint.setAntiAlias(true);
        Paint.Align align = Paint.Align.CENTER;
        paint.setTextAlign(align);
        paint3.setAntiAlias(true);
        paint3.setTextAlign(align);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setColor(-1);
        paint2.setAntiAlias(true);
        RefreshHandler refreshHandler = new RefreshHandler(this);
        if (getUseContinuousRendering()) {
            refreshHandler.sendEmptyMessage(1);
        }
        Unit unit = Unit.f48771a;
        this.refreshHandler = refreshHandler;
    }
}
