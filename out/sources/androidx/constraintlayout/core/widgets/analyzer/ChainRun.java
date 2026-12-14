package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ChainRun extends WidgetRun {
    private int chainStyle;
    ArrayList<WidgetRun> widgets;

    public ChainRun(ConstraintWidget constraintWidget, int i7) {
        super(constraintWidget);
        this.widgets = new ArrayList<>();
        this.orientation = i7;
        build();
    }

    private void build() {
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2 = this.widget;
        ConstraintWidget previousChainMember = constraintWidget2.getPreviousChainMember(this.orientation);
        while (true) {
            ConstraintWidget constraintWidget3 = previousChainMember;
            constraintWidget = constraintWidget2;
            constraintWidget2 = constraintWidget3;
            if (constraintWidget2 == null) {
                break;
            } else {
                previousChainMember = constraintWidget2.getPreviousChainMember(this.orientation);
            }
        }
        this.widget = constraintWidget;
        this.widgets.add(constraintWidget.getRun(this.orientation));
        ConstraintWidget nextChainMember = constraintWidget.getNextChainMember(this.orientation);
        while (nextChainMember != null) {
            this.widgets.add(nextChainMember.getRun(this.orientation));
            nextChainMember = nextChainMember.getNextChainMember(this.orientation);
        }
        for (WidgetRun widgetRun : this.widgets) {
            int i7 = this.orientation;
            if (i7 == 0) {
                widgetRun.widget.horizontalChainRun = this;
            } else if (i7 == 1) {
                widgetRun.widget.verticalChainRun = this;
            }
        }
        if (this.orientation == 0 && ((ConstraintWidgetContainer) this.widget.getParent()).isRtl() && this.widgets.size() > 1) {
            ArrayList<WidgetRun> arrayList = this.widgets;
            this.widget = arrayList.get(arrayList.size() - 1).widget;
        }
        this.chainStyle = this.orientation == 0 ? this.widget.getHorizontalChainStyle() : this.widget.getVerticalChainStyle();
    }

    private ConstraintWidget getFirstVisibleWidget() {
        for (int i7 = 0; i7 < this.widgets.size(); i7++) {
            WidgetRun widgetRun = this.widgets.get(i7);
            if (widgetRun.widget.getVisibility() != 8) {
                return widgetRun.widget;
            }
        }
        return null;
    }

    private ConstraintWidget getLastVisibleWidget() {
        for (int size = this.widgets.size() - 1; size >= 0; size--) {
            WidgetRun widgetRun = this.widgets.get(size);
            if (widgetRun.widget.getVisibility() != 8) {
                return widgetRun.widget;
            }
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    void apply() {
        Iterator<WidgetRun> it = this.widgets.iterator();
        while (it.hasNext()) {
            it.next().apply();
        }
        int size = this.widgets.size();
        if (size < 1) {
            return;
        }
        ConstraintWidget constraintWidget = this.widgets.get(0).widget;
        ConstraintWidget constraintWidget2 = this.widgets.get(size - 1).widget;
        if (this.orientation == 0) {
            ConstraintAnchor constraintAnchor = constraintWidget.mLeft;
            ConstraintAnchor constraintAnchor2 = constraintWidget2.mRight;
            DependencyNode target = getTarget(constraintAnchor, 0);
            int margin = constraintAnchor.getMargin();
            ConstraintWidget firstVisibleWidget = getFirstVisibleWidget();
            if (firstVisibleWidget != null) {
                margin = firstVisibleWidget.mLeft.getMargin();
            }
            if (target != null) {
                addTarget(this.start, target, margin);
            }
            DependencyNode target2 = getTarget(constraintAnchor2, 0);
            int margin2 = constraintAnchor2.getMargin();
            ConstraintWidget lastVisibleWidget = getLastVisibleWidget();
            if (lastVisibleWidget != null) {
                margin2 = lastVisibleWidget.mRight.getMargin();
            }
            if (target2 != null) {
                addTarget(this.end, target2, -margin2);
            }
        } else {
            ConstraintAnchor constraintAnchor3 = constraintWidget.mTop;
            ConstraintAnchor constraintAnchor4 = constraintWidget2.mBottom;
            DependencyNode target3 = getTarget(constraintAnchor3, 1);
            int margin3 = constraintAnchor3.getMargin();
            ConstraintWidget firstVisibleWidget2 = getFirstVisibleWidget();
            if (firstVisibleWidget2 != null) {
                margin3 = firstVisibleWidget2.mTop.getMargin();
            }
            if (target3 != null) {
                addTarget(this.start, target3, margin3);
            }
            DependencyNode target4 = getTarget(constraintAnchor4, 1);
            int margin4 = constraintAnchor4.getMargin();
            ConstraintWidget lastVisibleWidget2 = getLastVisibleWidget();
            if (lastVisibleWidget2 != null) {
                margin4 = lastVisibleWidget2.mBottom.getMargin();
            }
            if (target4 != null) {
                addTarget(this.end, target4, -margin4);
            }
        }
        this.start.updateDelegate = this;
        this.end.updateDelegate = this;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void applyToWidget() {
        for (int i7 = 0; i7 < this.widgets.size(); i7++) {
            this.widgets.get(i7).applyToWidget();
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    void clear() {
        this.runGroup = null;
        Iterator<WidgetRun> it = this.widgets.iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public long getWrapDimension() {
        int size = this.widgets.size();
        long wrapDimension = 0;
        for (int i7 = 0; i7 < size; i7++) {
            WidgetRun widgetRun = this.widgets.get(i7);
            wrapDimension = wrapDimension + ((long) widgetRun.start.margin) + widgetRun.getWrapDimension() + ((long) widgetRun.end.margin);
        }
        return wrapDimension;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    void reset() {
        this.start.resolved = false;
        this.end.resolved = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    boolean supportsWrapComputation() {
        int size = this.widgets.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (!this.widgets.get(i7).supportsWrapComputation()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.orientation == 0 ? "horizontal : " : "vertical : ");
        for (WidgetRun widgetRun : this.widgets) {
            sb.append("<");
            sb.append(widgetRun);
            sb.append("> ");
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:293:0x00f4 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ec A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:90:0x0153  */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, androidx.constraintlayout.core.widgets.analyzer.Dependency
    public void update(Dependency dependency) {
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        float f7;
        boolean z6;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        float f8;
        if (this.start.resolved && this.end.resolved) {
            ConstraintWidget parent = this.widget.getParent();
            boolean zIsRtl = parent instanceof ConstraintWidgetContainer ? ((ConstraintWidgetContainer) parent).isRtl() : false;
            int i20 = this.end.value - this.start.value;
            int size = this.widgets.size();
            int i21 = 0;
            while (true) {
                i7 = -1;
                i8 = 8;
                if (i21 >= size) {
                    i21 = -1;
                    break;
                } else if (this.widgets.get(i21).widget.getVisibility() != 8) {
                    break;
                } else {
                    i21++;
                }
            }
            int i22 = size - 1;
            for (int i23 = i22; i23 >= 0; i23--) {
                if (this.widgets.get(i23).widget.getVisibility() != 8) {
                    i7 = i23;
                    break;
                }
            }
            int i24 = 0;
            while (true) {
                if (i24 >= 2) {
                    i9 = 0;
                    i10 = 0;
                    i11 = 0;
                    f7 = 0.0f;
                    break;
                }
                int i25 = 0;
                i10 = 0;
                i11 = 0;
                int i26 = 0;
                f7 = 0.0f;
                while (i25 < size) {
                    WidgetRun widgetRun = this.widgets.get(i25);
                    if (widgetRun.widget.getVisibility() != i8) {
                        i26++;
                        if (i25 > 0 && i25 >= i21) {
                            i10 += widgetRun.start.margin;
                        }
                        DimensionDependency dimensionDependency = widgetRun.dimension;
                        int i27 = dimensionDependency.value;
                        boolean z7 = widgetRun.dimensionBehavior != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                        if (z7) {
                            int i28 = this.orientation;
                            if (i28 == 0 && !widgetRun.widget.horizontalRun.dimension.resolved) {
                                return;
                            }
                            if (i28 == 1 && !widgetRun.widget.verticalRun.dimension.resolved) {
                                return;
                            } else {
                                i18 = i27;
                            }
                        } else {
                            i18 = i27;
                            if (widgetRun.matchConstraintsType == 1 && i24 == 0) {
                                i19 = dimensionDependency.wrapValue;
                                i11++;
                            } else {
                                if (dimensionDependency.resolved) {
                                    i19 = i18;
                                }
                                if (z7) {
                                    i10 += i19;
                                } else {
                                    i11++;
                                    f8 = widgetRun.widget.mWeight[this.orientation];
                                    if (f8 >= 0.0f) {
                                        f7 += f8;
                                    }
                                }
                                if (i25 >= i22 && i25 < i7) {
                                    i10 += -widgetRun.end.margin;
                                }
                            }
                            z7 = true;
                            if (z7) {
                                i11++;
                                f8 = widgetRun.widget.mWeight[this.orientation];
                                if (f8 >= 0.0f) {
                                    f7 += f8;
                                }
                            } else {
                                i10 += i19;
                            }
                            if (i25 >= i22) {
                            }
                        }
                        i19 = i18;
                        if (z7) {
                            i11++;
                            f8 = widgetRun.widget.mWeight[this.orientation];
                            if (f8 >= 0.0f) {
                                f7 += f8;
                            }
                        } else {
                            i10 += i19;
                        }
                        if (i25 >= i22) {
                        }
                    }
                    i25++;
                    i8 = 8;
                }
                if (i10 < i20 || i11 == 0) {
                    i9 = i26;
                    break;
                } else {
                    i24++;
                    i8 = 8;
                }
            }
            int i29 = this.start.value;
            if (zIsRtl) {
                i29 = this.end.value;
            }
            if (i10 > i20) {
                i29 = zIsRtl ? i29 + ((int) (((i10 - i20) / 2.0f) + 0.5f)) : i29 - ((int) (((i10 - i20) / 2.0f) + 0.5f));
            }
            if (i11 > 0) {
                float f9 = i20 - i10;
                int i30 = (int) ((f9 / i11) + 0.5f);
                int i31 = 0;
                int i32 = 0;
                while (i31 < size) {
                    WidgetRun widgetRun2 = this.widgets.get(i31);
                    int i33 = i30;
                    int i34 = i10;
                    if (widgetRun2.widget.getVisibility() != 8 && widgetRun2.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        DimensionDependency dimensionDependency2 = widgetRun2.dimension;
                        if (dimensionDependency2.resolved) {
                            zIsRtl = zIsRtl;
                            i29 = i29;
                            f9 = f9;
                        } else {
                            int i35 = f7 > 0.0f ? (int) (((widgetRun2.widget.mWeight[this.orientation] * f9) / f7) + 0.5f) : i33;
                            if (this.orientation == 0) {
                                ConstraintWidget constraintWidget = widgetRun2.widget;
                                i17 = constraintWidget.mMatchConstraintMaxWidth;
                                i16 = constraintWidget.mMatchConstraintMinWidth;
                            } else {
                                ConstraintWidget constraintWidget2 = widgetRun2.widget;
                                int i36 = constraintWidget2.mMatchConstraintMaxHeight;
                                i16 = constraintWidget2.mMatchConstraintMinHeight;
                                i17 = i36;
                            }
                            int iMax = Math.max(i16, widgetRun2.matchConstraintsType == 1 ? Math.min(i35, dimensionDependency2.wrapValue) : i35);
                            if (i17 > 0) {
                                iMax = Math.min(i17, iMax);
                            }
                            if (iMax != i35) {
                                i32++;
                                i35 = iMax;
                            }
                            widgetRun2.dimension.resolve(i35);
                        }
                    } else {
                        zIsRtl = zIsRtl;
                        i29 = i29;
                        f9 = f9;
                    }
                    i31++;
                    i30 = i33;
                    i10 = i34;
                    i29 = i29;
                    f9 = f9;
                    zIsRtl = zIsRtl;
                    i9 = i9;
                }
                z6 = zIsRtl;
                i12 = i9;
                i13 = i29;
                int i37 = i10;
                if (i32 > 0) {
                    i11 -= i32;
                    i10 = 0;
                    for (int i38 = 0; i38 < size; i38++) {
                        WidgetRun widgetRun3 = this.widgets.get(i38);
                        if (widgetRun3.widget.getVisibility() != 8) {
                            if (i38 > 0 && i38 >= i21) {
                                i10 += widgetRun3.start.margin;
                            }
                            i10 += widgetRun3.dimension.value;
                            if (i38 < i22 && i38 < i7) {
                                i10 += -widgetRun3.end.margin;
                            }
                        }
                    }
                } else {
                    i10 = i37;
                }
                i15 = 2;
                if (this.chainStyle == 2 && i32 == 0) {
                    i14 = 0;
                    this.chainStyle = 0;
                } else {
                    i14 = 0;
                }
            } else {
                z6 = zIsRtl;
                i12 = i9;
                i13 = i29;
                i14 = 0;
                i15 = 2;
            }
            if (i10 > i20) {
                this.chainStyle = i15;
            }
            if (i12 > 0 && i11 == 0 && i21 == i7) {
                this.chainStyle = i15;
            }
            int i39 = this.chainStyle;
            if (i39 == 1) {
                int i40 = i12;
                int i41 = i40 > 1 ? (i20 - i10) / (i40 - 1) : i40 == 1 ? (i20 - i10) / 2 : i14;
                if (i11 > 0) {
                    i41 = i14;
                }
                int i42 = i13;
                for (int i43 = i14; i43 < size; i43++) {
                    WidgetRun widgetRun4 = this.widgets.get(z6 ? size - (i43 + 1) : i43);
                    if (widgetRun4.widget.getVisibility() == 8) {
                        widgetRun4.start.resolve(i42);
                        widgetRun4.end.resolve(i42);
                    } else {
                        if (i43 > 0) {
                            i42 = z6 ? i42 - i41 : i42 + i41;
                        }
                        if (i43 > 0 && i43 >= i21) {
                            i42 = z6 ? i42 - widgetRun4.start.margin : i42 + widgetRun4.start.margin;
                        }
                        if (z6) {
                            widgetRun4.end.resolve(i42);
                        } else {
                            widgetRun4.start.resolve(i42);
                        }
                        DimensionDependency dimensionDependency3 = widgetRun4.dimension;
                        int i44 = dimensionDependency3.value;
                        if (widgetRun4.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun4.matchConstraintsType == 1) {
                            i44 = dimensionDependency3.wrapValue;
                        }
                        i42 = z6 ? i42 - i44 : i42 + i44;
                        if (z6) {
                            widgetRun4.start.resolve(i42);
                        } else {
                            widgetRun4.end.resolve(i42);
                        }
                        widgetRun4.resolved = true;
                        if (i43 < i22 && i43 < i7) {
                            i42 = z6 ? i42 - (-widgetRun4.end.margin) : i42 + (-widgetRun4.end.margin);
                        }
                    }
                }
                return;
            }
            int i45 = i12;
            if (i39 == 0) {
                int i46 = (i20 - i10) / (i45 + 1);
                if (i11 > 0) {
                    i46 = i14;
                }
                int i47 = i13;
                for (int i48 = i14; i48 < size; i48++) {
                    WidgetRun widgetRun5 = this.widgets.get(z6 ? size - (i48 + 1) : i48);
                    if (widgetRun5.widget.getVisibility() == 8) {
                        widgetRun5.start.resolve(i47);
                        widgetRun5.end.resolve(i47);
                    } else {
                        int i49 = z6 ? i47 - i46 : i47 + i46;
                        if (i48 > 0 && i48 >= i21) {
                            i49 = z6 ? i49 - widgetRun5.start.margin : i49 + widgetRun5.start.margin;
                        }
                        if (z6) {
                            widgetRun5.end.resolve(i49);
                        } else {
                            widgetRun5.start.resolve(i49);
                        }
                        DimensionDependency dimensionDependency4 = widgetRun5.dimension;
                        int iMin = dimensionDependency4.value;
                        if (widgetRun5.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun5.matchConstraintsType == 1) {
                            iMin = Math.min(iMin, dimensionDependency4.wrapValue);
                        }
                        i47 = z6 ? i49 - iMin : i49 + iMin;
                        if (z6) {
                            widgetRun5.start.resolve(i47);
                        } else {
                            widgetRun5.end.resolve(i47);
                        }
                        if (i48 < i22 && i48 < i7) {
                            i47 = z6 ? i47 - (-widgetRun5.end.margin) : i47 + (-widgetRun5.end.margin);
                        }
                    }
                }
                return;
            }
            if (i39 == 2) {
                float horizontalBiasPercent = this.orientation == 0 ? this.widget.getHorizontalBiasPercent() : this.widget.getVerticalBiasPercent();
                if (z6) {
                    horizontalBiasPercent = 1.0f - horizontalBiasPercent;
                }
                int i50 = (int) (((i20 - i10) * horizontalBiasPercent) + 0.5f);
                if (i50 < 0 || i11 > 0) {
                    i50 = i14;
                }
                int i51 = z6 ? i13 - i50 : i13 + i50;
                for (int i52 = i14; i52 < size; i52++) {
                    WidgetRun widgetRun6 = this.widgets.get(z6 ? size - (i52 + 1) : i52);
                    if (widgetRun6.widget.getVisibility() == 8) {
                        widgetRun6.start.resolve(i51);
                        widgetRun6.end.resolve(i51);
                    } else {
                        if (i52 > 0 && i52 >= i21) {
                            i51 = z6 ? i51 - widgetRun6.start.margin : i51 + widgetRun6.start.margin;
                        }
                        if (z6) {
                            widgetRun6.end.resolve(i51);
                        } else {
                            widgetRun6.start.resolve(i51);
                        }
                        DimensionDependency dimensionDependency5 = widgetRun6.dimension;
                        int i53 = dimensionDependency5.value;
                        if (widgetRun6.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun6.matchConstraintsType == 1) {
                            i53 = dimensionDependency5.wrapValue;
                        }
                        i51 = z6 ? i51 - i53 : i51 + i53;
                        if (z6) {
                            widgetRun6.start.resolve(i51);
                        } else {
                            widgetRun6.end.resolve(i51);
                        }
                        if (i52 < i22 && i52 < i7) {
                            i51 = z6 ? i51 - (-widgetRun6.end.margin) : i51 + (-widgetRun6.end.margin);
                        }
                    }
                }
            }
        }
    }
}
