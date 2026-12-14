package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.ArrayRow;
import androidx.constraintlayout.core.Cache;
import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.Metrics;
import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.state.WidgetFrame;
import androidx.constraintlayout.core.widgets.analyzer.ChainRun;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun;
import androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;
import androidx.exifinterface.media.ExifInterface;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.mapbox.search.result.SearchAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintWidget {
    public static final int ANCHOR_BASELINE = 4;
    public static final int ANCHOR_BOTTOM = 3;
    public static final int ANCHOR_LEFT = 0;
    public static final int ANCHOR_RIGHT = 1;
    public static final int ANCHOR_TOP = 2;
    private static final boolean AUTOTAG_CENTER = false;
    public static final int BOTH = 2;
    public static final int CHAIN_PACKED = 2;
    public static final int CHAIN_SPREAD = 0;
    public static final int CHAIN_SPREAD_INSIDE = 1;
    public static float DEFAULT_BIAS = 0.5f;
    static final int DIMENSION_HORIZONTAL = 0;
    static final int DIMENSION_VERTICAL = 1;
    protected static final int DIRECT = 2;
    public static final int GONE = 8;
    public static final int HORIZONTAL = 0;
    public static final int INVISIBLE = 4;
    public static final int MATCH_CONSTRAINT_PERCENT = 2;
    public static final int MATCH_CONSTRAINT_RATIO = 3;
    public static final int MATCH_CONSTRAINT_RATIO_RESOLVED = 4;
    public static final int MATCH_CONSTRAINT_SPREAD = 0;
    public static final int MATCH_CONSTRAINT_WRAP = 1;
    protected static final int SOLVER = 1;
    public static final int UNKNOWN = -1;
    private static final boolean USE_WRAP_DIMENSION_FOR_SPREAD = false;
    public static final int VERTICAL = 1;
    public static final int VISIBLE = 0;
    private static final int WRAP = -2;
    public static final int WRAP_BEHAVIOR_HORIZONTAL_ONLY = 1;
    public static final int WRAP_BEHAVIOR_INCLUDED = 0;
    public static final int WRAP_BEHAVIOR_SKIPPED = 3;
    public static final int WRAP_BEHAVIOR_VERTICAL_ONLY = 2;
    private boolean OPTIMIZE_WRAP;
    private boolean OPTIMIZE_WRAP_ON_RESOLVED;
    public WidgetFrame frame;
    private boolean hasBaseline;
    public ChainRun horizontalChainRun;
    public int horizontalGroup;
    public HorizontalWidgetRun horizontalRun;
    private boolean horizontalSolvingPass;
    private boolean inPlaceholder;
    public boolean[] isTerminalWidget;
    protected ArrayList<ConstraintAnchor> mAnchors;
    public ConstraintAnchor mBaseline;
    int mBaselineDistance;
    public ConstraintAnchor mBottom;
    boolean mBottomHasCentered;
    public ConstraintAnchor mCenter;
    ConstraintAnchor mCenterX;
    ConstraintAnchor mCenterY;
    private float mCircleConstraintAngle;
    private Object mCompanionWidget;
    private int mContainerItemSkip;
    private String mDebugName;
    public float mDimensionRatio;
    protected int mDimensionRatioSide;
    int mDistToBottom;
    int mDistToLeft;
    int mDistToRight;
    int mDistToTop;
    boolean mGroupsToSolver;
    int mHeight;
    private int mHeightOverride;
    float mHorizontalBiasPercent;
    boolean mHorizontalChainFixedPosition;
    int mHorizontalChainStyle;
    ConstraintWidget mHorizontalNextWidget;
    public int mHorizontalResolution;
    boolean mHorizontalWrapVisited;
    private boolean mInVirtualLayout;
    public boolean mIsHeightWrapContent;
    private boolean[] mIsInBarrier;
    public boolean mIsWidthWrapContent;
    private int mLastHorizontalMeasureSpec;
    private int mLastVerticalMeasureSpec;
    public ConstraintAnchor mLeft;
    boolean mLeftHasCentered;
    public ConstraintAnchor[] mListAnchors;
    public DimensionBehaviour[] mListDimensionBehaviors;
    protected ConstraintWidget[] mListNextMatchConstraintsWidget;
    public int mMatchConstraintDefaultHeight;
    public int mMatchConstraintDefaultWidth;
    public int mMatchConstraintMaxHeight;
    public int mMatchConstraintMaxWidth;
    public int mMatchConstraintMinHeight;
    public int mMatchConstraintMinWidth;
    public float mMatchConstraintPercentHeight;
    public float mMatchConstraintPercentWidth;
    private int[] mMaxDimension;
    private boolean mMeasureRequested;
    protected int mMinHeight;
    protected int mMinWidth;
    protected ConstraintWidget[] mNextChainWidget;
    protected int mOffsetX;
    protected int mOffsetY;
    public ConstraintWidget mParent;
    int mRelX;
    int mRelY;
    float mResolvedDimensionRatio;
    int mResolvedDimensionRatioSide;
    boolean mResolvedHasRatio;
    public int[] mResolvedMatchConstraintDefault;
    public ConstraintAnchor mRight;
    boolean mRightHasCentered;
    public ConstraintAnchor mTop;
    boolean mTopHasCentered;
    private String mType;
    float mVerticalBiasPercent;
    boolean mVerticalChainFixedPosition;
    int mVerticalChainStyle;
    ConstraintWidget mVerticalNextWidget;
    public int mVerticalResolution;
    boolean mVerticalWrapVisited;
    private int mVisibility;
    public float[] mWeight;
    int mWidth;
    private int mWidthOverride;
    private int mWrapBehaviorInParent;
    protected int mX;
    protected int mY;
    public boolean measured;
    private boolean resolvedHorizontal;
    private boolean resolvedVertical;
    public WidgetRun[] run;
    public String stringId;
    public ChainRun verticalChainRun;
    public int verticalGroup;
    public VerticalWidgetRun verticalRun;
    private boolean verticalSolvingPass;

    /* JADX INFO: renamed from: androidx.constraintlayout.core.widgets.ConstraintWidget$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;
        static final /* synthetic */ int[] $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintWidget$DimensionBehaviour;

        static {
            int[] iArr = new int[DimensionBehaviour.values().length];
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintWidget$DimensionBehaviour = iArr;
            try {
                iArr[DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintWidget$DimensionBehaviour[DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintWidget$DimensionBehaviour[DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintWidget$DimensionBehaviour[DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ConstraintAnchor.Type.values().length];
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type = iArr2;
            try {
                iArr2[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public enum DimensionBehaviour {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public ConstraintWidget() {
        this.measured = false;
        this.run = new WidgetRun[2];
        this.horizontalRun = null;
        this.verticalRun = null;
        this.isTerminalWidget = new boolean[]{true, true};
        this.mResolvedHasRatio = false;
        this.mMeasureRequested = true;
        this.OPTIMIZE_WRAP = false;
        this.OPTIMIZE_WRAP_ON_RESOLVED = true;
        this.mWidthOverride = -1;
        this.mHeightOverride = -1;
        this.frame = new WidgetFrame(this);
        this.resolvedHorizontal = false;
        this.resolvedVertical = false;
        this.horizontalSolvingPass = false;
        this.verticalSolvingPass = false;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        this.mWrapBehaviorInParent = 0;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mResolvedMatchConstraintDefault = new int[2];
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMaxWidth = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintMinHeight = 0;
        this.mMatchConstraintMaxHeight = 0;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.mResolvedDimensionRatioSide = -1;
        this.mResolvedDimensionRatio = 1.0f;
        this.mMaxDimension = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.mCircleConstraintAngle = 0.0f;
        this.hasBaseline = false;
        this.mInVirtualLayout = false;
        this.mLastHorizontalMeasureSpec = 0;
        this.mLastVerticalMeasureSpec = 0;
        this.mLeft = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.mTop = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.mRight = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.mBottom = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.mBaseline = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.mCenterX = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.mCenterY = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.mCenter = constraintAnchor;
        this.mListAnchors = new ConstraintAnchor[]{this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, constraintAnchor};
        this.mAnchors = new ArrayList<>();
        this.mIsInBarrier = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.mListDimensionBehaviors = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.mParent = null;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mDimensionRatio = 0.0f;
        this.mDimensionRatioSide = -1;
        this.mX = 0;
        this.mY = 0;
        this.mRelX = 0;
        this.mRelY = 0;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mBaselineDistance = 0;
        float f7 = DEFAULT_BIAS;
        this.mHorizontalBiasPercent = f7;
        this.mVerticalBiasPercent = f7;
        this.mContainerItemSkip = 0;
        this.mVisibility = 0;
        this.mDebugName = null;
        this.mType = null;
        this.mGroupsToSolver = false;
        this.mHorizontalChainStyle = 0;
        this.mVerticalChainStyle = 0;
        this.mWeight = new float[]{-1.0f, -1.0f};
        this.mListNextMatchConstraintsWidget = new ConstraintWidget[]{null, null};
        this.mNextChainWidget = new ConstraintWidget[]{null, null};
        this.mHorizontalNextWidget = null;
        this.mVerticalNextWidget = null;
        this.horizontalGroup = -1;
        this.verticalGroup = -1;
        addAnchors();
    }

    private void addAnchors() {
        this.mAnchors.add(this.mLeft);
        this.mAnchors.add(this.mTop);
        this.mAnchors.add(this.mRight);
        this.mAnchors.add(this.mBottom);
        this.mAnchors.add(this.mCenterX);
        this.mAnchors.add(this.mCenterY);
        this.mAnchors.add(this.mCenter);
        this.mAnchors.add(this.mBaseline);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0197  */
    /* JADX WARN: Code duplicated, block: B:107:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:109:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:235:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:237:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:243:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:245:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:252:0x040d  */
    /* JADX WARN: Code duplicated, block: B:261:0x042f  */
    /* JADX WARN: Code duplicated, block: B:271:0x0447  */
    /* JADX WARN: Code duplicated, block: B:274:0x044d  */
    /* JADX WARN: Code duplicated, block: B:275:0x044f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:278:0x0455 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:281:0x045a  */
    /* JADX WARN: Code duplicated, block: B:284:0x0460  */
    /* JADX WARN: Code duplicated, block: B:286:0x0464  */
    /* JADX WARN: Code duplicated, block: B:289:0x0469  */
    /* JADX WARN: Code duplicated, block: B:291:0x046d  */
    /* JADX WARN: Code duplicated, block: B:293:0x0470  */
    /* JADX WARN: Code duplicated, block: B:296:0x0477  */
    /* JADX WARN: Code duplicated, block: B:298:0x047d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:302:0x0485  */
    /* JADX WARN: Code duplicated, block: B:305:0x0497  */
    /* JADX WARN: Code duplicated, block: B:307:0x049b  */
    /* JADX WARN: Code duplicated, block: B:308:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:310:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:312:0x04a9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:31:0x008c  */
    /* JADX WARN: Code duplicated, block: B:320:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:48:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:67:0x0113  */
    /* JADX WARN: Code duplicated, block: B:69:0x0116  */
    /* JADX WARN: Code duplicated, block: B:70:0x0118  */
    /* JADX WARN: Code duplicated, block: B:72:0x011b  */
    /* JADX WARN: Code duplicated, block: B:73:0x011d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0120  */
    /* JADX WARN: Code duplicated, block: B:80:0x0128  */
    /* JADX WARN: Code duplicated, block: B:83:0x0132  */
    /* JADX WARN: Code duplicated, block: B:84:0x0134 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:86:0x0137  */
    /* JADX WARN: Code duplicated, block: B:89:0x0140 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0142  */
    /* JADX WARN: Code duplicated, block: B:91:0x0147 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0149  */
    /* JADX WARN: Code duplicated, block: B:93:0x0151  */
    /* JADX WARN: Code duplicated, block: B:95:0x0166  */
    /* JADX WARN: Code duplicated, block: B:97:0x016a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0172  */
    private void applyConstraints(LinearSystem linearSystem, boolean z6, boolean z7, boolean z8, boolean z9, SolverVariable solverVariable, SolverVariable solverVariable2, DimensionBehaviour dimensionBehaviour, boolean z10, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i7, int i8, int i9, int i10, float f7, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, int i11, int i12, int i13, int i14, float f8, boolean z16) {
        int i15;
        boolean z17;
        int iMin;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        boolean z18;
        boolean z19;
        ConstraintAnchor.Type type;
        ConstraintAnchor.Type type2;
        SolverVariable solverVariableCreateObjectVariable;
        SolverVariable solverVariableCreateObjectVariable2;
        int i21;
        char c7;
        ConstraintAnchor constraintAnchor3;
        int i22;
        int i23;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        int i24;
        ConstraintWidget constraintWidget;
        boolean z24;
        ConstraintWidget constraintWidget2;
        int iMax;
        int i25;
        int i26;
        int margin;
        int iMin2;
        int i27;
        int i28;
        boolean z25;
        int i29;
        int i30;
        int i31;
        boolean z26;
        int i32;
        boolean z27;
        ConstraintWidget constraintWidget3;
        int i33;
        ConstraintWidget constraintWidget4;
        SolverVariable solverVariableCreateObjectVariable3 = linearSystem.createObjectVariable(constraintAnchor);
        SolverVariable solverVariableCreateObjectVariable4 = linearSystem.createObjectVariable(constraintAnchor2);
        SolverVariable solverVariableCreateObjectVariable5 = linearSystem.createObjectVariable(constraintAnchor.getTarget());
        SolverVariable solverVariableCreateObjectVariable6 = linearSystem.createObjectVariable(constraintAnchor2.getTarget());
        if (LinearSystem.getMetrics() != null) {
            LinearSystem.getMetrics().nonresolvedWidgets++;
        }
        boolean zIsConnected = constraintAnchor.isConnected();
        boolean zIsConnected2 = constraintAnchor2.isConnected();
        boolean zIsConnected3 = this.mCenter.isConnected();
        int i34 = zIsConnected2 ? (zIsConnected ? 1 : 0) + 1 : zIsConnected ? 1 : 0;
        if (zIsConnected3) {
            i34++;
        }
        int i35 = z11 ? 3 : i11;
        int i36 = AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintWidget$DimensionBehaviour[dimensionBehaviour.ordinal()];
        if (i36 != 1 && i36 != 2 && i36 != 3 && i36 == 4) {
            i15 = i35;
            z17 = i15 != 4;
            iMin = this.mWidthOverride;
            if (iMin == -1 && z6) {
                this.mWidthOverride = -1;
                z17 = false;
            } else {
                iMin = i8;
            }
            i16 = this.mHeightOverride;
            if (i16 != -1 && !z6) {
                this.mHeightOverride = -1;
                iMin = i16;
                z17 = false;
            }
            if (this.mVisibility == 8) {
                iMin = 0;
                z17 = false;
            }
            if (z16) {
                if (zIsConnected && !zIsConnected2 && !zIsConnected3) {
                    linearSystem.addEquality(solverVariableCreateObjectVariable3, i7);
                } else if (zIsConnected && !zIsConnected2) {
                    linearSystem.addEquality(solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, constraintAnchor.getMargin(), 8);
                }
            }
            if (!z17) {
                if (z10) {
                    linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, 0, 3);
                    if (i9 > 0) {
                        linearSystem.addGreaterThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i9, 8);
                    }
                    if (i10 < Integer.MAX_VALUE) {
                        linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i10, 8);
                    }
                } else {
                    linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
                }
                i18 = i14;
                i19 = i34;
                z18 = z17;
                z19 = z9;
                i20 = i13;
            } else if (i34 == 2 && !z11 && (i15 == 1 || i15 == 0)) {
                int iMax2 = Math.max(i13, iMin);
                if (i14 > 0) {
                    iMax2 = Math.min(i14, iMax2);
                }
                linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMax2, 8);
                z19 = z9;
                i18 = i14;
                i19 = i34;
                z18 = false;
                i20 = i13;
            } else {
                if (i13 == -2) {
                    i17 = iMin;
                } else {
                    i17 = i13;
                }
                if (i14 == -2) {
                    i18 = iMin;
                } else {
                    i18 = i14;
                }
                if (iMin > 0 && i15 != 1) {
                    iMin = 0;
                }
                if (i17 > 0) {
                    linearSystem.addGreaterThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i17, 8);
                    iMin = Math.max(iMin, i17);
                }
                if (i18 > 0) {
                    if (z7 || i15 != 1) {
                        linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i18, 8);
                    }
                    iMin = Math.min(iMin, i18);
                }
                if (i15 == 1) {
                    if (z7) {
                        linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
                    } else if (z13) {
                        linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 5);
                        linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
                    } else {
                        linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 5);
                        linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
                    }
                    i19 = i34;
                    z18 = z17;
                    z19 = z9;
                    i20 = i17;
                } else if (i15 == 2) {
                    type = constraintAnchor.getType();
                    type2 = ConstraintAnchor.Type.TOP;
                    if (type != type2 || constraintAnchor.getType() == ConstraintAnchor.Type.BOTTOM) {
                        solverVariableCreateObjectVariable = linearSystem.createObjectVariable(this.mParent.getAnchor(type2));
                        solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.BOTTOM));
                    } else {
                        solverVariableCreateObjectVariable = linearSystem.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.LEFT));
                        solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.RIGHT));
                    }
                    SolverVariable solverVariable3 = solverVariableCreateObjectVariable;
                    SolverVariable solverVariable4 = solverVariableCreateObjectVariable2;
                    ArrayRow arrayRowCreateRow = linearSystem.createRow();
                    i19 = i34 == true ? 1 : 0;
                    i20 = i17;
                    linearSystem.addConstraint(arrayRowCreateRow.createRowDimensionRatio(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, solverVariable4, solverVariable3, f8));
                    if (z7) {
                        z17 = false;
                    }
                    z18 = z17;
                    z19 = z9;
                } else {
                    i19 = i34;
                    i20 = i17;
                    z18 = z17;
                    z19 = true;
                }
            }
            if (z16 || z13) {
                i21 = 0;
                c7 = 2;
                if (i19 >= c7 && z7 && z19) {
                    linearSystem.addGreaterThan(solverVariableCreateObjectVariable3, solverVariable, i21, 8);
                    int i37 = (z6 || this.mBaseline.mTarget == null) ? 1 : i21;
                    if (!z6 && (constraintAnchor3 = this.mBaseline.mTarget) != null) {
                        ConstraintWidget constraintWidget5 = constraintAnchor3.mOwner;
                        if (constraintWidget5.mDimensionRatio == 0.0f) {
                            return;
                        }
                        DimensionBehaviour[] dimensionBehaviourArr = constraintWidget5.mListDimensionBehaviors;
                        DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[i21];
                        DimensionBehaviour dimensionBehaviour3 = DimensionBehaviour.MATCH_CONSTRAINT;
                        if (dimensionBehaviour2 != dimensionBehaviour3 || dimensionBehaviourArr[1] != dimensionBehaviour3) {
                            return;
                        }
                    } else if (i37 == 0) {
                        return;
                    }
                    linearSystem.addGreaterThan(solverVariable2, solverVariableCreateObjectVariable4, i21, 8);
                    return;
                }
                return;
            }
            if (zIsConnected || zIsConnected2 || zIsConnected3) {
                if (!zIsConnected || zIsConnected2) {
                    if (zIsConnected || !zIsConnected2) {
                        if (zIsConnected && zIsConnected2) {
                            ConstraintWidget constraintWidget6 = constraintAnchor.mTarget.mOwner;
                            ConstraintWidget constraintWidget7 = constraintAnchor2.mTarget.mOwner;
                            ConstraintWidget parent = getParent();
                            int i38 = 6;
                            if (z18) {
                                if (i15 == 0) {
                                    if (i18 != 0 || i20 != 0) {
                                        z26 = false;
                                        i30 = 5;
                                        i32 = 5;
                                        z27 = true;
                                        z20 = true;
                                    } else if (solverVariableCreateObjectVariable5.isFinalValue && solverVariableCreateObjectVariable6.isFinalValue) {
                                        linearSystem.addEquality(solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, constraintAnchor.getMargin(), 8);
                                        linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable6, -constraintAnchor2.getMargin(), 8);
                                        return;
                                    } else {
                                        z27 = false;
                                        z20 = false;
                                        i30 = 8;
                                        i32 = 8;
                                        z26 = true;
                                    }
                                    if ((constraintWidget6 instanceof Barrier) || (constraintWidget7 instanceof Barrier)) {
                                        solverVariable2 = solverVariable2;
                                        i22 = i30;
                                        i38 = 6;
                                        z22 = z26;
                                        z21 = z27;
                                        i23 = 4;
                                    } else {
                                        z22 = z26;
                                        z21 = z27;
                                        i23 = i32;
                                        i22 = i30;
                                        i38 = 6;
                                    }
                                } else if (i15 == 2) {
                                    if (!(constraintWidget6 instanceof Barrier) && !(constraintWidget7 instanceof Barrier)) {
                                        solverVariable2 = solverVariable2;
                                        i38 = 6;
                                        i22 = 5;
                                        i23 = 5;
                                    }
                                    z21 = true;
                                    z20 = true;
                                    z22 = false;
                                } else if (i15 == 1) {
                                    i22 = 8;
                                    i23 = 4;
                                    z21 = true;
                                    z20 = true;
                                    z22 = false;
                                } else if (i15 == 3) {
                                    if (this.mResolvedDimensionRatioSide == -1) {
                                        if (z14) {
                                            solverVariable2 = solverVariable2;
                                            i38 = z7 ? 5 : 4;
                                        } else {
                                            solverVariable2 = solverVariable2;
                                            i38 = 8;
                                        }
                                        i22 = 8;
                                    } else if (z11) {
                                        if (i12 == 2 || i12 == 1) {
                                            i30 = 5;
                                            i31 = 4;
                                        } else {
                                            i30 = 8;
                                            i31 = 5;
                                        }
                                        i23 = i31;
                                        z21 = true;
                                        z20 = true;
                                        z22 = true;
                                        i22 = i30;
                                        i38 = 6;
                                    } else {
                                        if (i18 > 0) {
                                            solverVariable2 = solverVariable2;
                                            i38 = 6;
                                            i22 = 5;
                                        } else {
                                            if (i18 != 0 || i20 != 0) {
                                                i22 = 5;
                                            } else if (z14) {
                                                i22 = (constraintWidget6 == parent || constraintWidget7 == parent) ? 5 : 4;
                                            } else {
                                                solverVariable2 = solverVariable2;
                                                i38 = 6;
                                                i22 = 5;
                                                i23 = 8;
                                            }
                                            i23 = 4;
                                        }
                                        z21 = true;
                                        z20 = true;
                                        z22 = true;
                                    }
                                    i23 = 5;
                                    z21 = true;
                                    z20 = true;
                                    z22 = true;
                                } else {
                                    solverVariable2 = solverVariable2;
                                    i38 = 6;
                                    i22 = 5;
                                    i23 = 4;
                                    z21 = false;
                                    z20 = false;
                                    z22 = false;
                                }
                                if (z20 || solverVariableCreateObjectVariable5 != solverVariableCreateObjectVariable6 || constraintWidget6 == parent) {
                                    z23 = true;
                                } else {
                                    z20 = false;
                                    z23 = false;
                                }
                                if (z21) {
                                    if (z18 && !z12 && !z14 && solverVariableCreateObjectVariable5 == solverVariable && solverVariableCreateObjectVariable6 == solverVariable2) {
                                        z24 = false;
                                        i29 = 8;
                                        i28 = 8;
                                        z25 = false;
                                    } else {
                                        z24 = z7;
                                        i28 = i38;
                                        z25 = z23;
                                        i29 = i22;
                                    }
                                    i24 = i15;
                                    constraintWidget = parent;
                                    linearSystem.addCentering(solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, constraintAnchor.getMargin(), f7, solverVariableCreateObjectVariable6, solverVariableCreateObjectVariable4, constraintAnchor2.getMargin(), i28);
                                    i22 = i29;
                                    z23 = z25;
                                } else {
                                    i24 = i15;
                                    constraintWidget = parent;
                                    z24 = z7;
                                }
                                if (this.mVisibility != 8 && !constraintAnchor2.hasDependents()) {
                                    return;
                                }
                                if (z20) {
                                    if (z24 && solverVariableCreateObjectVariable5 != solverVariableCreateObjectVariable6 && !z18 && ((constraintWidget6 instanceof Barrier) || (constraintWidget7 instanceof Barrier))) {
                                        i22 = 6;
                                    }
                                    linearSystem.addGreaterThan(solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, constraintAnchor.getMargin(), i22);
                                    solverVariableCreateObjectVariable4 = solverVariableCreateObjectVariable4;
                                    linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable6, -constraintAnchor2.getMargin(), i22);
                                } else {
                                    solverVariableCreateObjectVariable4 = solverVariableCreateObjectVariable4;
                                }
                                if (z24 || !z15 || (constraintWidget6 instanceof Barrier) || (constraintWidget7 instanceof Barrier)) {
                                    constraintWidget2 = constraintWidget;
                                } else {
                                    constraintWidget2 = constraintWidget;
                                    if (constraintWidget7 != constraintWidget2) {
                                        i22 = 6;
                                        iMax = 6;
                                        z23 = true;
                                    }
                                    if (z23) {
                                        if (z22 && (!z14 || z8)) {
                                            if (constraintWidget6 != constraintWidget2 || constraintWidget7 == constraintWidget2) {
                                                i27 = 6;
                                            } else {
                                                i27 = iMax;
                                            }
                                            if ((constraintWidget6 instanceof Guideline) || (constraintWidget7 instanceof Guideline)) {
                                                i27 = 5;
                                            }
                                            if ((constraintWidget6 instanceof Barrier) || (constraintWidget7 instanceof Barrier)) {
                                                i27 = 5;
                                            }
                                            if (z14) {
                                                i27 = 5;
                                            }
                                            iMax = Math.max(i27, iMax);
                                        }
                                        if (z24) {
                                            iMin2 = Math.min(i22, iMax);
                                            if (z11 || z14 || !(constraintWidget6 == constraintWidget2 || constraintWidget7 == constraintWidget2)) {
                                                iMax = iMin2;
                                            } else {
                                                iMax = 4;
                                            }
                                        }
                                        linearSystem.addEquality(solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, constraintAnchor.getMargin(), iMax);
                                        linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable6, -constraintAnchor2.getMargin(), iMax);
                                    }
                                    if (z24) {
                                        if (solverVariable == solverVariableCreateObjectVariable5) {
                                            margin = constraintAnchor.getMargin();
                                        } else {
                                            margin = 0;
                                        }
                                        if (solverVariableCreateObjectVariable5 != solverVariable) {
                                            linearSystem.addGreaterThan(solverVariableCreateObjectVariable3, solverVariable, margin, 5);
                                        }
                                    }
                                    if (z24 || !z18 || i9 != 0 || i20 != 0) {
                                        i25 = 5;
                                        i26 = 0;
                                    } else if (z18 && i24 == 3) {
                                        i26 = 0;
                                        linearSystem.addGreaterThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, 0, 8);
                                        i25 = 5;
                                    } else {
                                        i26 = 0;
                                        i25 = 5;
                                        linearSystem.addGreaterThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, 0, 5);
                                    }
                                }
                                iMax = i23;
                                if (z23) {
                                    if (z22) {
                                        if (constraintWidget6 != constraintWidget2) {
                                            i27 = 6;
                                        } else {
                                            i27 = 6;
                                        }
                                        if (constraintWidget6 instanceof Guideline) {
                                            i27 = 5;
                                        } else {
                                            i27 = 5;
                                        }
                                        if (constraintWidget6 instanceof Barrier) {
                                            i27 = 5;
                                        } else {
                                            i27 = 5;
                                        }
                                        if (z14) {
                                            i27 = 5;
                                        }
                                        iMax = Math.max(i27, iMax);
                                    }
                                    if (z24) {
                                        iMin2 = Math.min(i22, iMax);
                                        if (z11) {
                                            iMax = iMin2;
                                        } else {
                                            iMax = iMin2;
                                        }
                                    }
                                    linearSystem.addEquality(solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, constraintAnchor.getMargin(), iMax);
                                    linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable6, -constraintAnchor2.getMargin(), iMax);
                                }
                                if (z24) {
                                    if (solverVariable == solverVariableCreateObjectVariable5) {
                                        margin = constraintAnchor.getMargin();
                                    } else {
                                        margin = 0;
                                    }
                                    if (solverVariableCreateObjectVariable5 != solverVariable) {
                                        linearSystem.addGreaterThan(solverVariableCreateObjectVariable3, solverVariable, margin, 5);
                                    }
                                }
                                if (z24) {
                                    i25 = 5;
                                    i26 = 0;
                                } else {
                                    i25 = 5;
                                    i26 = 0;
                                }
                            } else if (solverVariableCreateObjectVariable5.isFinalValue && solverVariableCreateObjectVariable6.isFinalValue) {
                                linearSystem.addCentering(solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, constraintAnchor.getMargin(), f7, solverVariableCreateObjectVariable6, solverVariableCreateObjectVariable4, constraintAnchor2.getMargin(), 8);
                                if (z7 && z19) {
                                    int margin2 = constraintAnchor2.mTarget != null ? constraintAnchor2.getMargin() : 0;
                                    if (solverVariableCreateObjectVariable6 != solverVariable2) {
                                        linearSystem.addGreaterThan(solverVariable2, solverVariableCreateObjectVariable4, margin2, 5);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            i22 = 5;
                            i23 = 4;
                            z21 = true;
                            z20 = true;
                            z22 = false;
                            if (z20) {
                                z23 = true;
                            } else {
                                z23 = true;
                            }
                            if (z21) {
                                if (z18) {
                                    z24 = z7;
                                    i28 = i38;
                                    z25 = z23;
                                    i29 = i22;
                                } else {
                                    z24 = z7;
                                    i28 = i38;
                                    z25 = z23;
                                    i29 = i22;
                                }
                                i24 = i15;
                                constraintWidget = parent;
                                linearSystem.addCentering(solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, constraintAnchor.getMargin(), f7, solverVariableCreateObjectVariable6, solverVariableCreateObjectVariable4, constraintAnchor2.getMargin(), i28);
                                i22 = i29;
                                z23 = z25;
                            } else {
                                i24 = i15;
                                constraintWidget = parent;
                                z24 = z7;
                            }
                            if (this.mVisibility != 8) {
                            }
                            if (z20) {
                                if (z24) {
                                    i22 = 6;
                                }
                                linearSystem.addGreaterThan(solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, constraintAnchor.getMargin(), i22);
                                solverVariableCreateObjectVariable4 = solverVariableCreateObjectVariable4;
                                linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable6, -constraintAnchor2.getMargin(), i22);
                            } else {
                                solverVariableCreateObjectVariable4 = solverVariableCreateObjectVariable4;
                            }
                            if (z24) {
                                constraintWidget2 = constraintWidget;
                                iMax = i23;
                            } else {
                                constraintWidget2 = constraintWidget;
                                iMax = i23;
                            }
                            if (z23) {
                                if (z22) {
                                    if (constraintWidget6 != constraintWidget2) {
                                        i27 = 6;
                                    } else {
                                        i27 = 6;
                                    }
                                    if (constraintWidget6 instanceof Guideline) {
                                        i27 = 5;
                                    } else {
                                        i27 = 5;
                                    }
                                    if (constraintWidget6 instanceof Barrier) {
                                        i27 = 5;
                                    } else {
                                        i27 = 5;
                                    }
                                    if (z14) {
                                        i27 = 5;
                                    }
                                    iMax = Math.max(i27, iMax);
                                }
                                if (z24) {
                                    iMin2 = Math.min(i22, iMax);
                                    if (z11) {
                                        iMax = iMin2;
                                    } else {
                                        iMax = iMin2;
                                    }
                                }
                                linearSystem.addEquality(solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, constraintAnchor.getMargin(), iMax);
                                linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable6, -constraintAnchor2.getMargin(), iMax);
                            }
                            if (z24) {
                                if (solverVariable == solverVariableCreateObjectVariable5) {
                                    margin = constraintAnchor.getMargin();
                                } else {
                                    margin = 0;
                                }
                                if (solverVariableCreateObjectVariable5 != solverVariable) {
                                    linearSystem.addGreaterThan(solverVariableCreateObjectVariable3, solverVariable, margin, 5);
                                }
                            }
                            if (z24) {
                                i25 = 5;
                                i26 = 0;
                            } else {
                                i25 = 5;
                                i26 = 0;
                            }
                        }
                        i33 = i25;
                    } else {
                        linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable6, -constraintAnchor2.getMargin(), 8);
                        if (z7) {
                            if (this.OPTIMIZE_WRAP && solverVariableCreateObjectVariable3.isFinalValue && (constraintWidget3 = this.mParent) != null) {
                                ConstraintWidgetContainer constraintWidgetContainer = (ConstraintWidgetContainer) constraintWidget3;
                                if (z6) {
                                    constraintWidgetContainer.addHorizontalWrapMinVariable(constraintAnchor);
                                } else {
                                    constraintWidgetContainer.addVerticalWrapMinVariable(constraintAnchor);
                                }
                            } else {
                                i25 = 5;
                                linearSystem.addGreaterThan(solverVariableCreateObjectVariable3, solverVariable, 0, 5);
                                i26 = 0;
                            }
                        }
                    }
                    i26 = 0;
                    i25 = 5;
                } else {
                    z24 = z7;
                    i26 = 0;
                    i33 = (z7 && (constraintAnchor.mTarget.mOwner instanceof Barrier)) ? 8 : 5;
                    solverVariableCreateObjectVariable4 = solverVariableCreateObjectVariable4;
                }
                if (z24 || !z19) {
                    return;
                }
                int margin3 = constraintAnchor2.mTarget != null ? constraintAnchor2.getMargin() : i26;
                if (solverVariableCreateObjectVariable6 != solverVariable2) {
                    if (!this.OPTIMIZE_WRAP || !solverVariableCreateObjectVariable4.isFinalValue || (constraintWidget4 = this.mParent) == null) {
                        linearSystem.addGreaterThan(solverVariable2, solverVariableCreateObjectVariable4, margin3, i33);
                        return;
                    }
                    ConstraintWidgetContainer constraintWidgetContainer2 = (ConstraintWidgetContainer) constraintWidget4;
                    if (z6) {
                        constraintWidgetContainer2.addHorizontalWrapMaxVariable(constraintAnchor2);
                        return;
                    } else {
                        constraintWidgetContainer2.addVerticalWrapMaxVariable(constraintAnchor2);
                        return;
                    }
                }
                return;
            }
            i25 = 5;
            i26 = 0;
            z24 = z7;
            i33 = i25;
            if (z24) {
                return;
            } else {
                return;
            }
        }
        i15 = i35;
        iMin = this.mWidthOverride;
        if (iMin == -1) {
            iMin = i8;
        } else {
            iMin = i8;
        }
        i16 = this.mHeightOverride;
        if (i16 != -1) {
            this.mHeightOverride = -1;
            iMin = i16;
            z17 = false;
        }
        if (this.mVisibility == 8) {
            iMin = 0;
            z17 = false;
        }
        if (z16) {
            if (zIsConnected) {
                if (zIsConnected) {
                    linearSystem.addEquality(solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, constraintAnchor.getMargin(), 8);
                }
            } else if (zIsConnected) {
                linearSystem.addEquality(solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, constraintAnchor.getMargin(), 8);
            }
        }
        if (!z17) {
            if (z10) {
                linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, 0, 3);
                if (i9 > 0) {
                    linearSystem.addGreaterThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i9, 8);
                }
                if (i10 < Integer.MAX_VALUE) {
                    linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i10, 8);
                }
            } else {
                linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
            }
            i18 = i14;
            i19 = i34;
            z18 = z17;
            z19 = z9;
            i20 = i13;
        } else if (i34 == 2) {
            if (i13 == -2) {
                i17 = iMin;
            } else {
                i17 = i13;
            }
            if (i14 == -2) {
                i18 = iMin;
            } else {
                i18 = i14;
            }
            if (iMin > 0) {
                iMin = 0;
            }
            if (i17 > 0) {
                linearSystem.addGreaterThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i17, 8);
                iMin = Math.max(iMin, i17);
            }
            if (i18 > 0) {
                if (z7) {
                    linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i18, 8);
                } else {
                    linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i18, 8);
                }
                iMin = Math.min(iMin, i18);
            }
            if (i15 == 1) {
                if (z7) {
                    linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
                } else if (z13) {
                    linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 5);
                    linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
                } else {
                    linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 5);
                    linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
                }
                i19 = i34;
                z18 = z17;
                z19 = z9;
                i20 = i17;
            } else if (i15 == 2) {
                type = constraintAnchor.getType();
                type2 = ConstraintAnchor.Type.TOP;
                if (type != type2) {
                    solverVariableCreateObjectVariable = linearSystem.createObjectVariable(this.mParent.getAnchor(type2));
                    solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.BOTTOM));
                } else {
                    solverVariableCreateObjectVariable = linearSystem.createObjectVariable(this.mParent.getAnchor(type2));
                    solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.BOTTOM));
                }
                SolverVariable solverVariable5 = solverVariableCreateObjectVariable;
                SolverVariable solverVariable6 = solverVariableCreateObjectVariable2;
                ArrayRow arrayRowCreateRow2 = linearSystem.createRow();
                i19 = i34 == true ? 1 : 0;
                i20 = i17;
                linearSystem.addConstraint(arrayRowCreateRow2.createRowDimensionRatio(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, solverVariable6, solverVariable5, f8));
                if (z7) {
                    z17 = false;
                }
                z18 = z17;
                z19 = z9;
            } else {
                i19 = i34;
                i20 = i17;
                z18 = z17;
                z19 = true;
            }
        } else {
            if (i13 == -2) {
                i17 = iMin;
            } else {
                i17 = i13;
            }
            if (i14 == -2) {
                i18 = iMin;
            } else {
                i18 = i14;
            }
            if (iMin > 0) {
                iMin = 0;
            }
            if (i17 > 0) {
                linearSystem.addGreaterThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i17, 8);
                iMin = Math.max(iMin, i17);
            }
            if (i18 > 0) {
                if (z7) {
                    linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i18, 8);
                } else {
                    linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i18, 8);
                }
                iMin = Math.min(iMin, i18);
            }
            if (i15 == 1) {
                if (z7) {
                    linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
                } else if (z13) {
                    linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 5);
                    linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
                } else {
                    linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 5);
                    linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
                }
                i19 = i34;
                z18 = z17;
                z19 = z9;
                i20 = i17;
            } else if (i15 == 2) {
                type = constraintAnchor.getType();
                type2 = ConstraintAnchor.Type.TOP;
                if (type != type2) {
                    solverVariableCreateObjectVariable = linearSystem.createObjectVariable(this.mParent.getAnchor(type2));
                    solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.BOTTOM));
                } else {
                    solverVariableCreateObjectVariable = linearSystem.createObjectVariable(this.mParent.getAnchor(type2));
                    solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.BOTTOM));
                }
                SolverVariable solverVariable7 = solverVariableCreateObjectVariable;
                SolverVariable solverVariable8 = solverVariableCreateObjectVariable2;
                ArrayRow arrayRowCreateRow3 = linearSystem.createRow();
                i19 = i34 == true ? 1 : 0;
                i20 = i17;
                linearSystem.addConstraint(arrayRowCreateRow3.createRowDimensionRatio(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, solverVariable8, solverVariable7, f8));
                if (z7) {
                    z17 = false;
                }
                z18 = z17;
                z19 = z9;
            } else {
                i19 = i34;
                i20 = i17;
                z18 = z17;
                z19 = true;
            }
        }
        if (z16) {
            i21 = 0;
            c7 = 2;
        } else {
            i21 = 0;
            c7 = 2;
        }
        if (i19 >= c7) {
        }
    }

    private boolean isChainHead(int i7) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        int i8 = i7 * 2;
        ConstraintAnchor[] constraintAnchorArr = this.mListAnchors;
        ConstraintAnchor constraintAnchor3 = constraintAnchorArr[i8];
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
        return (constraintAnchor4 == null || constraintAnchor4.mTarget == constraintAnchor3 || (constraintAnchor2 = (constraintAnchor = constraintAnchorArr[i8 + 1]).mTarget) == null || constraintAnchor2.mTarget != constraintAnchor) ? false : true;
    }

    private void serializeAnchor(StringBuilder sb, String str, ConstraintAnchor constraintAnchor) {
        if (constraintAnchor.mTarget == null) {
            return;
        }
        sb.append(str);
        sb.append(" : [ '");
        sb.append(constraintAnchor.mTarget);
        sb.append("',");
        sb.append(constraintAnchor.mMargin);
        sb.append(",");
        sb.append(constraintAnchor.mGoneMargin);
        sb.append(",");
        sb.append(" ] ,\n");
    }

    private void serializeAttribute(StringBuilder sb, String str, float f7, float f8) {
        if (f7 == f8) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(f7);
        sb.append(",\n");
    }

    private void serializeCircle(StringBuilder sb, ConstraintAnchor constraintAnchor, float f7) {
        if (constraintAnchor.mTarget == null) {
            return;
        }
        sb.append("circle : [ '");
        sb.append(constraintAnchor.mTarget);
        sb.append("',");
        sb.append(constraintAnchor.mMargin);
        sb.append(",");
        sb.append(f7);
        sb.append(",");
        sb.append(" ] ,\n");
    }

    private void serializeDimensionRatio(StringBuilder sb, String str, float f7, int i7) {
        if (f7 == 0.0f) {
            return;
        }
        sb.append(str);
        sb.append(" :  [");
        sb.append(f7);
        sb.append(",");
        sb.append(i7);
        sb.append("");
        sb.append("],\n");
    }

    private void serializeSize(StringBuilder sb, String str, int i7, int i8, int i9, int i10, int i11, int i12, float f7, float f8) {
        sb.append(str);
        sb.append(" :  {\n");
        serializeAttribute(sb, "size", i7, Integer.MIN_VALUE);
        serializeAttribute(sb, "min", i8, 0);
        serializeAttribute(sb, "max", i9, Integer.MAX_VALUE);
        serializeAttribute(sb, "matchMin", i11, 0);
        serializeAttribute(sb, "matchDef", i12, 0);
        serializeAttribute(sb, "matchPercent", i12, 1);
        sb.append("},\n");
    }

    public void addChildrenToSolverByDependency(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, HashSet<ConstraintWidget> hashSet, int i7, boolean z6) {
        if (z6) {
            if (!hashSet.contains(this)) {
                return;
            }
            Optimizer.checkMatchParent(constraintWidgetContainer, linearSystem, this);
            hashSet.remove(this);
            addToSolver(linearSystem, constraintWidgetContainer.optimizeFor(64));
        }
        if (i7 == 0) {
            HashSet<ConstraintAnchor> dependents = this.mLeft.getDependents();
            if (dependents != null) {
                Iterator<ConstraintAnchor> it = dependents.iterator();
                while (it.hasNext()) {
                    it.next().mOwner.addChildrenToSolverByDependency(constraintWidgetContainer, linearSystem, hashSet, i7, true);
                }
            }
            HashSet<ConstraintAnchor> dependents2 = this.mRight.getDependents();
            if (dependents2 != null) {
                Iterator<ConstraintAnchor> it2 = dependents2.iterator();
                while (it2.hasNext()) {
                    it2.next().mOwner.addChildrenToSolverByDependency(constraintWidgetContainer, linearSystem, hashSet, i7, true);
                }
                return;
            }
            return;
        }
        HashSet<ConstraintAnchor> dependents3 = this.mTop.getDependents();
        if (dependents3 != null) {
            Iterator<ConstraintAnchor> it3 = dependents3.iterator();
            while (it3.hasNext()) {
                it3.next().mOwner.addChildrenToSolverByDependency(constraintWidgetContainer, linearSystem, hashSet, i7, true);
            }
        }
        HashSet<ConstraintAnchor> dependents4 = this.mBottom.getDependents();
        if (dependents4 != null) {
            Iterator<ConstraintAnchor> it4 = dependents4.iterator();
            while (it4.hasNext()) {
                it4.next().mOwner.addChildrenToSolverByDependency(constraintWidgetContainer, linearSystem, hashSet, i7, true);
            }
        }
        HashSet<ConstraintAnchor> dependents5 = this.mBaseline.getDependents();
        if (dependents5 != null) {
            Iterator<ConstraintAnchor> it5 = dependents5.iterator();
            while (it5.hasNext()) {
                it5.next().mOwner.addChildrenToSolverByDependency(constraintWidgetContainer, linearSystem, hashSet, i7, true);
            }
        }
    }

    boolean addFirst() {
        return (this instanceof VirtualLayout) || (this instanceof Guideline);
    }

    /* JADX WARN: Code duplicated, block: B:188:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:190:0x02dc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:192:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:195:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:199:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    /* JADX WARN: Code duplicated, block: B:202:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:205:0x0301  */
    /* JADX WARN: Code duplicated, block: B:207:0x0304  */
    /* JADX WARN: Code duplicated, block: B:208:0x0307  */
    /* JADX WARN: Code duplicated, block: B:211:0x0320  */
    /* JADX WARN: Code duplicated, block: B:220:0x0336  */
    /* JADX WARN: Code duplicated, block: B:232:0x038e  */
    /* JADX WARN: Code duplicated, block: B:235:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:236:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:239:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:240:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:243:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:244:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:247:0x0447  */
    /* JADX WARN: Code duplicated, block: B:249:0x044d  */
    /* JADX WARN: Code duplicated, block: B:251:0x0453  */
    /* JADX WARN: Code duplicated, block: B:264:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:269:0x04c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:274:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:277:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:279:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:282:0x04de  */
    /* JADX WARN: Code duplicated, block: B:283:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:286:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:287:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:290:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:292:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:294:0x0504  */
    /* JADX WARN: Code duplicated, block: B:296:0x051e  */
    /* JADX WARN: Code duplicated, block: B:298:0x052b  */
    /* JADX WARN: Code duplicated, block: B:300:0x052f  */
    /* JADX WARN: Code duplicated, block: B:301:0x0537  */
    /* JADX WARN: Code duplicated, block: B:305:0x055e  */
    /* JADX WARN: Code duplicated, block: B:306:0x0561  */
    /* JADX WARN: Code duplicated, block: B:308:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:311:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:313:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:314:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:317:0x05d8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [androidx.constraintlayout.core.widgets.ConstraintWidget] */
    /* JADX WARN: Type inference failed for: r15v5, types: [androidx.constraintlayout.core.widgets.ConstraintWidget] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r53v0, types: [androidx.constraintlayout.core.widgets.ConstraintWidget] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v6 */
    public void addToSolver(LinearSystem linearSystem, boolean z6) {
        boolean z7;
        boolean z8;
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2;
        boolean z9;
        boolean z10;
        int i7;
        boolean z11;
        int i8;
        boolean z12;
        DimensionBehaviour dimensionBehaviour;
        DimensionBehaviour dimensionBehaviour2;
        boolean z13;
        int i9;
        boolean z14;
        boolean z15;
        SolverVariable solverVariable;
        SolverVariable solverVariable2;
        int i10;
        int i11;
        int i12;
        ?? r15;
        int i13;
        ?? r16;
        ?? r9;
        ConstraintWidget constraintWidget3;
        SolverVariable solverVariableCreateObjectVariable;
        ConstraintWidget constraintWidget4;
        SolverVariable solverVariableCreateObjectVariable2;
        ConstraintAnchor constraintAnchor;
        ?? r27;
        DimensionBehaviour[] dimensionBehaviourArr;
        boolean z16;
        VerticalWidgetRun verticalWidgetRun;
        DependencyNode dependencyNode;
        ConstraintWidget constraintWidget5;
        SolverVariable solverVariableCreateObjectVariable3;
        ConstraintWidget constraintWidget6;
        SolverVariable solverVariableCreateObjectVariable4;
        DimensionBehaviour[] dimensionBehaviourArr2;
        boolean z17;
        HorizontalWidgetRun horizontalWidgetRun;
        int i14;
        int i15;
        boolean zIsInHorizontalChain;
        boolean zIsInVerticalChain;
        HorizontalWidgetRun horizontalWidgetRun2;
        VerticalWidgetRun verticalWidgetRun2;
        SolverVariable solverVariableCreateObjectVariable5 = linearSystem.createObjectVariable(this.mLeft);
        SolverVariable solverVariableCreateObjectVariable6 = linearSystem.createObjectVariable(this.mRight);
        SolverVariable solverVariableCreateObjectVariable7 = linearSystem.createObjectVariable(this.mTop);
        SolverVariable solverVariableCreateObjectVariable8 = linearSystem.createObjectVariable(this.mBottom);
        SolverVariable solverVariableCreateObjectVariable9 = linearSystem.createObjectVariable(this.mBaseline);
        ConstraintWidget constraintWidget7 = this.mParent;
        if (constraintWidget7 == null) {
            z7 = false;
            z8 = false;
        } else {
            boolean z18 = constraintWidget7 != null && constraintWidget7.mListDimensionBehaviors[0] == DimensionBehaviour.WRAP_CONTENT;
            boolean z19 = constraintWidget7 != null && constraintWidget7.mListDimensionBehaviors[1] == DimensionBehaviour.WRAP_CONTENT;
            int i16 = this.mWrapBehaviorInParent;
            if (i16 == 1) {
                z7 = z18;
                z8 = false;
            } else if (i16 == 2) {
                z8 = z19;
                z7 = false;
            } else if (i16 != 3) {
                z8 = z19;
                z7 = z18;
            } else {
                z7 = false;
                z8 = false;
            }
        }
        if (this.mVisibility == 8 && !hasDependencies()) {
            boolean[] zArr = this.mIsInBarrier;
            if (!zArr[0] && !zArr[1]) {
                return;
            }
        }
        boolean z20 = this.resolvedHorizontal;
        if (z20 || this.resolvedVertical) {
            if (z20) {
                linearSystem.addEquality(solverVariableCreateObjectVariable5, this.mX);
                linearSystem.addEquality(solverVariableCreateObjectVariable6, this.mX + this.mWidth);
                if (z7 && (constraintWidget2 = this.mParent) != null) {
                    if (this.OPTIMIZE_WRAP_ON_RESOLVED) {
                        ConstraintWidgetContainer constraintWidgetContainer = (ConstraintWidgetContainer) constraintWidget2;
                        constraintWidgetContainer.addHorizontalWrapMinVariable(this.mLeft);
                        constraintWidgetContainer.addHorizontalWrapMaxVariable(this.mRight);
                    } else {
                        linearSystem.addGreaterThan(linearSystem.createObjectVariable(constraintWidget2.mRight), solverVariableCreateObjectVariable6, 0, 5);
                    }
                }
            }
            if (this.resolvedVertical) {
                linearSystem.addEquality(solverVariableCreateObjectVariable7, this.mY);
                linearSystem.addEquality(solverVariableCreateObjectVariable8, this.mY + this.mHeight);
                if (this.mBaseline.hasDependents()) {
                    linearSystem.addEquality(solverVariableCreateObjectVariable9, this.mY + this.mBaselineDistance);
                }
                if (z8 && (constraintWidget = this.mParent) != null) {
                    if (this.OPTIMIZE_WRAP_ON_RESOLVED) {
                        ConstraintWidgetContainer constraintWidgetContainer2 = (ConstraintWidgetContainer) constraintWidget;
                        constraintWidgetContainer2.addVerticalWrapMinVariable(this.mTop);
                        constraintWidgetContainer2.addVerticalWrapMaxVariable(this.mBottom);
                    } else {
                        linearSystem.addGreaterThan(linearSystem.createObjectVariable(constraintWidget.mBottom), solverVariableCreateObjectVariable8, 0, 5);
                    }
                }
            }
            if (this.resolvedHorizontal && this.resolvedVertical) {
                this.resolvedHorizontal = false;
                this.resolvedVertical = false;
                return;
            }
        }
        Metrics metrics = LinearSystem.sMetrics;
        if (metrics != null) {
            metrics.widgets++;
        }
        if (z6 && (horizontalWidgetRun2 = this.horizontalRun) != null && (verticalWidgetRun2 = this.verticalRun) != null) {
            DependencyNode dependencyNode2 = horizontalWidgetRun2.start;
            if (dependencyNode2.resolved && horizontalWidgetRun2.end.resolved && verticalWidgetRun2.start.resolved && verticalWidgetRun2.end.resolved) {
                if (metrics != null) {
                    metrics.graphSolved++;
                }
                linearSystem.addEquality(solverVariableCreateObjectVariable5, dependencyNode2.value);
                linearSystem.addEquality(solverVariableCreateObjectVariable6, this.horizontalRun.end.value);
                linearSystem.addEquality(solverVariableCreateObjectVariable7, this.verticalRun.start.value);
                linearSystem.addEquality(solverVariableCreateObjectVariable8, this.verticalRun.end.value);
                linearSystem.addEquality(solverVariableCreateObjectVariable9, this.verticalRun.baseline.value);
                if (this.mParent != null) {
                    if (z7 && this.isTerminalWidget[0] && !isInHorizontalChain()) {
                        linearSystem.addGreaterThan(linearSystem.createObjectVariable(this.mParent.mRight), solverVariableCreateObjectVariable6, 0, 8);
                    }
                    if (z8 && this.isTerminalWidget[1] && !isInVerticalChain()) {
                        linearSystem.addGreaterThan(linearSystem.createObjectVariable(this.mParent.mBottom), solverVariableCreateObjectVariable8, 0, 8);
                    }
                }
                this.resolvedHorizontal = false;
                this.resolvedVertical = false;
                return;
            }
        }
        if (metrics != null) {
            metrics.linearSolved++;
        }
        if (this.mParent != null) {
            if (isChainHead(0)) {
                ((ConstraintWidgetContainer) this.mParent).addChain(this, 0);
                zIsInHorizontalChain = true;
            } else {
                zIsInHorizontalChain = isInHorizontalChain();
            }
            if (isChainHead(1)) {
                ((ConstraintWidgetContainer) this.mParent).addChain(this, 1);
                zIsInVerticalChain = true;
            } else {
                zIsInVerticalChain = isInVerticalChain();
            }
            if (!zIsInHorizontalChain && z7 && this.mVisibility != 8 && this.mLeft.mTarget == null && this.mRight.mTarget == null) {
                linearSystem.addGreaterThan(linearSystem.createObjectVariable(this.mParent.mRight), solverVariableCreateObjectVariable6, 0, 1);
            }
            if (!zIsInVerticalChain && z8 && this.mVisibility != 8 && this.mTop.mTarget == null && this.mBottom.mTarget == null && this.mBaseline == null) {
                linearSystem.addGreaterThan(linearSystem.createObjectVariable(this.mParent.mBottom), solverVariableCreateObjectVariable8, 0, 1);
            }
            z10 = zIsInHorizontalChain;
            z9 = zIsInVerticalChain;
        } else {
            z9 = false;
            z10 = false;
        }
        int i17 = this.mWidth;
        int i18 = this.mMinWidth;
        if (i17 >= i18) {
            i18 = i17;
        }
        int i19 = this.mHeight;
        int i20 = this.mMinHeight;
        if (i19 >= i20) {
            i20 = i19;
        }
        DimensionBehaviour[] dimensionBehaviourArr3 = this.mListDimensionBehaviors;
        DimensionBehaviour dimensionBehaviour3 = dimensionBehaviourArr3[0];
        DimensionBehaviour dimensionBehaviour4 = DimensionBehaviour.MATCH_CONSTRAINT;
        int i21 = i18;
        boolean z21 = dimensionBehaviour3 != dimensionBehaviour4;
        DimensionBehaviour dimensionBehaviour5 = dimensionBehaviourArr3[1];
        int i22 = i20;
        SolverVariable solverVariable3 = solverVariableCreateObjectVariable9;
        boolean z22 = dimensionBehaviour5 != dimensionBehaviour4;
        int i23 = this.mDimensionRatioSide;
        this.mResolvedDimensionRatioSide = i23;
        SolverVariable solverVariable4 = solverVariableCreateObjectVariable8;
        float f7 = this.mDimensionRatio;
        this.mResolvedDimensionRatio = f7;
        SolverVariable solverVariable5 = solverVariableCreateObjectVariable7;
        int i24 = this.mMatchConstraintDefaultWidth;
        int i25 = this.mMatchConstraintDefaultHeight;
        if (f7 > 0.0f && this.mVisibility != 8) {
            if (dimensionBehaviour3 == dimensionBehaviour4 && i24 == 0) {
                i24 = 3;
            }
            if (dimensionBehaviour5 == dimensionBehaviour4 && i25 == 0) {
                i25 = 3;
            }
            if (dimensionBehaviour3 == dimensionBehaviour4 && dimensionBehaviour5 == dimensionBehaviour4) {
                i15 = 3;
                if (i24 == 3 && i25 == 3) {
                    setupDimensionRatio(z7, z8, z21, z22);
                }
                i21 = i21;
                i7 = i22;
                z11 = true;
                int[] iArr = this.mResolvedMatchConstraintDefault;
                iArr[0] = i24;
                iArr[1] = i25;
                this.mResolvedHasRatio = z11;
                if (z11) {
                    int i26 = this.mResolvedDimensionRatioSide;
                    i8 = -1;
                    boolean z23 = i26 != 0 || i26 == -1;
                    if (z11 || !((i14 = this.mResolvedDimensionRatioSide) == 1 || i14 == i8)) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    dimensionBehaviour = this.mListDimensionBehaviors[0];
                    dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                    if (dimensionBehaviour == dimensionBehaviour2 || !(this instanceof ConstraintWidgetContainer)) {
                        z13 = false;
                    } else {
                        z13 = true;
                    }
                    if (z13) {
                        i9 = 0;
                    } else {
                        i9 = i21;
                    }
                    z14 = !this.mCenter.isConnected();
                    boolean[] zArr2 = this.mIsInBarrier;
                    boolean z24 = zArr2[0];
                    z15 = zArr2[1];
                    if (this.mHorizontalResolution != 2 || this.resolvedHorizontal) {
                        solverVariable = solverVariableCreateObjectVariable6;
                        solverVariable2 = solverVariableCreateObjectVariable5;
                    } else if (!z6 || (horizontalWidgetRun = this.horizontalRun) == null) {
                        constraintWidget5 = this.mParent;
                        if (constraintWidget5 != null) {
                            solverVariableCreateObjectVariable3 = linearSystem.createObjectVariable(constraintWidget5.mRight);
                        } else {
                            solverVariableCreateObjectVariable3 = null;
                        }
                        constraintWidget6 = this.mParent;
                        if (constraintWidget6 != null) {
                            solverVariableCreateObjectVariable4 = linearSystem.createObjectVariable(constraintWidget6.mLeft);
                        } else {
                            solverVariableCreateObjectVariable4 = null;
                        }
                        boolean z25 = this.isTerminalWidget[0];
                        dimensionBehaviourArr2 = this.mListDimensionBehaviors;
                        DimensionBehaviour dimensionBehaviour6 = dimensionBehaviourArr2[0];
                        ConstraintAnchor constraintAnchor2 = this.mLeft;
                        ConstraintAnchor constraintAnchor3 = this.mRight;
                        int i27 = this.mX;
                        int i28 = this.mMinWidth;
                        int i29 = this.mMaxDimension[0];
                        float f8 = this.mHorizontalBiasPercent;
                        if (dimensionBehaviourArr2[1] == dimensionBehaviour4) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        solverVariable = solverVariableCreateObjectVariable6;
                        solverVariable2 = solverVariableCreateObjectVariable5;
                        applyConstraints(linearSystem, true, z7, z8, z25, solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, dimensionBehaviour6, z13, constraintAnchor2, constraintAnchor3, i27, i9, i28, i29, f8, z23, z17, z10, z9, z24, i24, i25, this.mMatchConstraintMinWidth, this.mMatchConstraintMaxWidth, this.mMatchConstraintPercentWidth, z14);
                    } else {
                        DependencyNode dependencyNode3 = horizontalWidgetRun.start;
                        if (!dependencyNode3.resolved || !horizontalWidgetRun.end.resolved) {
                            constraintWidget5 = this.mParent;
                            if (constraintWidget5 != null) {
                                solverVariableCreateObjectVariable3 = linearSystem.createObjectVariable(constraintWidget5.mRight);
                            } else {
                                solverVariableCreateObjectVariable3 = null;
                            }
                            constraintWidget6 = this.mParent;
                            if (constraintWidget6 != null) {
                                solverVariableCreateObjectVariable4 = linearSystem.createObjectVariable(constraintWidget6.mLeft);
                            } else {
                                solverVariableCreateObjectVariable4 = null;
                            }
                            boolean z26 = this.isTerminalWidget[0];
                            dimensionBehaviourArr2 = this.mListDimensionBehaviors;
                            DimensionBehaviour dimensionBehaviour7 = dimensionBehaviourArr2[0];
                            ConstraintAnchor constraintAnchor4 = this.mLeft;
                            ConstraintAnchor constraintAnchor5 = this.mRight;
                            int i210 = this.mX;
                            int i211 = this.mMinWidth;
                            int i212 = this.mMaxDimension[0];
                            float f9 = this.mHorizontalBiasPercent;
                            if (dimensionBehaviourArr2[1] == dimensionBehaviour4) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            solverVariable = solverVariableCreateObjectVariable6;
                            solverVariable2 = solverVariableCreateObjectVariable5;
                            applyConstraints(linearSystem, true, z7, z8, z26, solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, dimensionBehaviour7, z13, constraintAnchor4, constraintAnchor5, i210, i9, i211, i212, f9, z23, z17, z10, z9, z24, i24, i25, this.mMatchConstraintMinWidth, this.mMatchConstraintMaxWidth, this.mMatchConstraintPercentWidth, z14);
                        } else if (z6) {
                            linearSystem.addEquality(solverVariableCreateObjectVariable5, dependencyNode3.value);
                            linearSystem.addEquality(solverVariableCreateObjectVariable6, this.horizontalRun.end.value);
                            if (this.mParent != null && z7 && this.isTerminalWidget[0] && !isInHorizontalChain()) {
                                linearSystem.addGreaterThan(linearSystem.createObjectVariable(this.mParent.mRight), solverVariableCreateObjectVariable6, 0, 8);
                            }
                            solverVariable = solverVariableCreateObjectVariable6;
                            solverVariable2 = solverVariableCreateObjectVariable5;
                        } else {
                            solverVariable = solverVariableCreateObjectVariable6;
                            solverVariable2 = solverVariableCreateObjectVariable5;
                        }
                    }
                    if (z6) {
                        ?? r17 = this;
                        verticalWidgetRun = r17.verticalRun;
                        if (verticalWidgetRun != null) {
                            dependencyNode = verticalWidgetRun.start;
                            if (!dependencyNode.resolved && verticalWidgetRun.end.resolved) {
                                linearSystem = linearSystem;
                                solverVariable5 = solverVariable5;
                                linearSystem.addEquality(solverVariable5, dependencyNode.value);
                                solverVariable4 = solverVariable4;
                                linearSystem.addEquality(solverVariable4, r17.verticalRun.end.value);
                                solverVariable3 = solverVariable3;
                                linearSystem.addEquality(solverVariable3, r17.verticalRun.baseline.value);
                                ConstraintWidget constraintWidget8 = r17.mParent;
                                if (constraintWidget8 == null || z9 || !z8) {
                                    i10 = 8;
                                    i11 = 0;
                                    i12 = 1;
                                } else {
                                    i12 = 1;
                                    if (r17.isTerminalWidget[1]) {
                                        i10 = 8;
                                        i11 = 0;
                                        linearSystem.addGreaterThan(linearSystem.createObjectVariable(constraintWidget8.mBottom), solverVariable4, 0, 8);
                                    } else {
                                        i10 = 8;
                                        i11 = 0;
                                    }
                                }
                                i13 = i11;
                                r16 = r17;
                            }
                            if (r16.mVerticalResolution == 2 && i13 != 0 && !r16.resolvedVertical) {
                                if (r16.mListDimensionBehaviors[i12] == dimensionBehaviour2 || !(r16 instanceof ConstraintWidgetContainer)) {
                                    r9 = i11;
                                } else {
                                    r9 = i12;
                                }
                                if (r9 != 0) {
                                    i7 = i11;
                                }
                                constraintWidget3 = r16.mParent;
                                if (constraintWidget3 != null) {
                                    solverVariableCreateObjectVariable = linearSystem.createObjectVariable(constraintWidget3.mBottom);
                                } else {
                                    solverVariableCreateObjectVariable = null;
                                }
                                constraintWidget4 = r16.mParent;
                                if (constraintWidget4 != null) {
                                    solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(constraintWidget4.mTop);
                                } else {
                                    solverVariableCreateObjectVariable2 = null;
                                }
                                if (r16.mBaselineDistance <= 0 || r16.mVisibility == i10) {
                                    constraintAnchor = r16.mBaseline;
                                    if (constraintAnchor.mTarget != null) {
                                        linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i10);
                                        linearSystem.addEquality(solverVariable3, linearSystem.createObjectVariable(r16.mBaseline.mTarget), r16.mBaseline.getMargin(), i10);
                                        if (z8 != 0) {
                                            linearSystem.addGreaterThan(solverVariableCreateObjectVariable, linearSystem.createObjectVariable(r16.mBottom), i11, 5);
                                        }
                                        r27 = i11;
                                    } else {
                                        if (r16.mVisibility == i10) {
                                            linearSystem.addEquality(solverVariable3, solverVariable5, constraintAnchor.getMargin(), i10);
                                        } else {
                                            linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i10);
                                        }
                                        r27 = z14;
                                    }
                                } else {
                                    r27 = z14;
                                }
                                boolean z27 = r16.isTerminalWidget[i12];
                                dimensionBehaviourArr = r16.mListDimensionBehaviors;
                                DimensionBehaviour dimensionBehaviour8 = dimensionBehaviourArr[i12];
                                ConstraintAnchor constraintAnchor6 = r16.mTop;
                                ConstraintAnchor constraintAnchor7 = r16.mBottom;
                                int i30 = r16.mY;
                                int i31 = r16.mMinHeight;
                                int i32 = r16.mMaxDimension[i12];
                                float f10 = r16.mVerticalBiasPercent;
                                if (dimensionBehaviourArr[0] == dimensionBehaviour4) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                applyConstraints(linearSystem, false, z8, z7, z27, solverVariableCreateObjectVariable2, solverVariableCreateObjectVariable, dimensionBehaviour8, r9, constraintAnchor6, constraintAnchor7, i30, i7, i31, i32, f10, z12, z16, z9, z10, z15, i25, i24, r16.mMatchConstraintMinHeight, r16.mMatchConstraintMaxHeight, r16.mMatchConstraintPercentHeight, r27);
                            }
                            if (z11) {
                                if (this.mResolvedDimensionRatioSide == 1) {
                                    linearSystem.addRatio(solverVariable4, solverVariable5, solverVariable, solverVariable2, this.mResolvedDimensionRatio, 8);
                                } else {
                                    linearSystem.addRatio(solverVariable, solverVariable2, solverVariable4, solverVariable5, this.mResolvedDimensionRatio, 8);
                                }
                            }
                            if (this.mCenter.isConnected()) {
                                linearSystem.addCenterPoint(this, this.mCenter.getTarget().getOwner(), (float) Math.toRadians(this.mCircleConstraintAngle + 90.0f), this.mCenter.getMargin());
                            }
                            this.resolvedHorizontal = false;
                            this.resolvedVertical = false;
                        }
                        i10 = 8;
                        i11 = 0;
                        i12 = 1;
                        r15 = r17;
                    } else {
                        i10 = 8;
                        i11 = 0;
                        i12 = 1;
                        r15 = this;
                    }
                    i13 = i12;
                    r16 = r15;
                    if (r16.mVerticalResolution == 2) {
                        if (r16.mListDimensionBehaviors[i12] == dimensionBehaviour2) {
                            r9 = i11;
                        } else {
                            r9 = i11;
                        }
                        if (r9 != 0) {
                            i7 = i11;
                        }
                        constraintWidget3 = r16.mParent;
                        if (constraintWidget3 != null) {
                            solverVariableCreateObjectVariable = linearSystem.createObjectVariable(constraintWidget3.mBottom);
                        } else {
                            solverVariableCreateObjectVariable = null;
                        }
                        constraintWidget4 = r16.mParent;
                        if (constraintWidget4 != null) {
                            solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(constraintWidget4.mTop);
                        } else {
                            solverVariableCreateObjectVariable2 = null;
                        }
                        if (r16.mBaselineDistance <= 0) {
                            constraintAnchor = r16.mBaseline;
                            if (constraintAnchor.mTarget != null) {
                                linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i10);
                                linearSystem.addEquality(solverVariable3, linearSystem.createObjectVariable(r16.mBaseline.mTarget), r16.mBaseline.getMargin(), i10);
                                if (z8 != 0) {
                                    linearSystem.addGreaterThan(solverVariableCreateObjectVariable, linearSystem.createObjectVariable(r16.mBottom), i11, 5);
                                }
                                r27 = i11;
                            } else {
                                if (r16.mVisibility == i10) {
                                    linearSystem.addEquality(solverVariable3, solverVariable5, constraintAnchor.getMargin(), i10);
                                } else {
                                    linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i10);
                                }
                                r27 = z14;
                            }
                        } else {
                            constraintAnchor = r16.mBaseline;
                            if (constraintAnchor.mTarget != null) {
                                linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i10);
                                linearSystem.addEquality(solverVariable3, linearSystem.createObjectVariable(r16.mBaseline.mTarget), r16.mBaseline.getMargin(), i10);
                                if (z8 != 0) {
                                    linearSystem.addGreaterThan(solverVariableCreateObjectVariable, linearSystem.createObjectVariable(r16.mBottom), i11, 5);
                                }
                                r27 = i11;
                            } else {
                                if (r16.mVisibility == i10) {
                                    linearSystem.addEquality(solverVariable3, solverVariable5, constraintAnchor.getMargin(), i10);
                                } else {
                                    linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i10);
                                }
                                r27 = z14;
                            }
                        }
                        boolean z28 = r16.isTerminalWidget[i12];
                        dimensionBehaviourArr = r16.mListDimensionBehaviors;
                        DimensionBehaviour dimensionBehaviour9 = dimensionBehaviourArr[i12];
                        ConstraintAnchor constraintAnchor8 = r16.mTop;
                        ConstraintAnchor constraintAnchor9 = r16.mBottom;
                        int i33 = r16.mY;
                        int i34 = r16.mMinHeight;
                        int i35 = r16.mMaxDimension[i12];
                        float f11 = r16.mVerticalBiasPercent;
                        if (dimensionBehaviourArr[0] == dimensionBehaviour4) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        applyConstraints(linearSystem, false, z8, z7, z28, solverVariableCreateObjectVariable2, solverVariableCreateObjectVariable, dimensionBehaviour9, r9, constraintAnchor8, constraintAnchor9, i33, i7, i34, i35, f11, z12, z16, z9, z10, z15, i25, i24, r16.mMatchConstraintMinHeight, r16.mMatchConstraintMaxHeight, r16.mMatchConstraintPercentHeight, r27);
                    }
                    if (z11) {
                        if (this.mResolvedDimensionRatioSide == 1) {
                            linearSystem.addRatio(solverVariable4, solverVariable5, solverVariable, solverVariable2, this.mResolvedDimensionRatio, 8);
                        } else {
                            linearSystem.addRatio(solverVariable, solverVariable2, solverVariable4, solverVariable5, this.mResolvedDimensionRatio, 8);
                        }
                    }
                    if (this.mCenter.isConnected()) {
                        linearSystem.addCenterPoint(this, this.mCenter.getTarget().getOwner(), (float) Math.toRadians(this.mCircleConstraintAngle + 90.0f), this.mCenter.getMargin());
                    }
                    this.resolvedHorizontal = false;
                    this.resolvedVertical = false;
                }
                i8 = -1;
                if (z11) {
                    z12 = false;
                } else {
                    z12 = false;
                }
                dimensionBehaviour = this.mListDimensionBehaviors[0];
                dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                if (dimensionBehaviour == dimensionBehaviour2) {
                    z13 = false;
                } else {
                    z13 = false;
                }
                if (z13) {
                    i9 = 0;
                } else {
                    i9 = i21;
                }
                z14 = !this.mCenter.isConnected();
                boolean[] zArr3 = this.mIsInBarrier;
                boolean z29 = zArr3[0];
                z15 = zArr3[1];
                if (this.mHorizontalResolution != 2) {
                    solverVariable = solverVariableCreateObjectVariable6;
                    solverVariable2 = solverVariableCreateObjectVariable5;
                } else {
                    solverVariable = solverVariableCreateObjectVariable6;
                    solverVariable2 = solverVariableCreateObjectVariable5;
                }
                if (z6) {
                    ?? r18 = this;
                    verticalWidgetRun = r18.verticalRun;
                    if (verticalWidgetRun != null) {
                        dependencyNode = verticalWidgetRun.start;
                        if (!dependencyNode.resolved) {
                        }
                    }
                    i10 = 8;
                    i11 = 0;
                    i12 = 1;
                    r15 = r18;
                } else {
                    i10 = 8;
                    i11 = 0;
                    i12 = 1;
                    r15 = this;
                }
                i13 = i12;
                r16 = r15;
                if (r16.mVerticalResolution == 2) {
                    if (r16.mListDimensionBehaviors[i12] == dimensionBehaviour2) {
                        r9 = i11;
                    } else {
                        r9 = i11;
                    }
                    if (r9 != 0) {
                        i7 = i11;
                    }
                    constraintWidget3 = r16.mParent;
                    if (constraintWidget3 != null) {
                        solverVariableCreateObjectVariable = linearSystem.createObjectVariable(constraintWidget3.mBottom);
                    } else {
                        solverVariableCreateObjectVariable = null;
                    }
                    constraintWidget4 = r16.mParent;
                    if (constraintWidget4 != null) {
                        solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(constraintWidget4.mTop);
                    } else {
                        solverVariableCreateObjectVariable2 = null;
                    }
                    if (r16.mBaselineDistance <= 0) {
                        constraintAnchor = r16.mBaseline;
                        if (constraintAnchor.mTarget != null) {
                            linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i10);
                            linearSystem.addEquality(solverVariable3, linearSystem.createObjectVariable(r16.mBaseline.mTarget), r16.mBaseline.getMargin(), i10);
                            if (z8 != 0) {
                                linearSystem.addGreaterThan(solverVariableCreateObjectVariable, linearSystem.createObjectVariable(r16.mBottom), i11, 5);
                            }
                            r27 = i11;
                        } else {
                            if (r16.mVisibility == i10) {
                                linearSystem.addEquality(solverVariable3, solverVariable5, constraintAnchor.getMargin(), i10);
                            } else {
                                linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i10);
                            }
                            r27 = z14;
                        }
                    } else {
                        constraintAnchor = r16.mBaseline;
                        if (constraintAnchor.mTarget != null) {
                            linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i10);
                            linearSystem.addEquality(solverVariable3, linearSystem.createObjectVariable(r16.mBaseline.mTarget), r16.mBaseline.getMargin(), i10);
                            if (z8 != 0) {
                                linearSystem.addGreaterThan(solverVariableCreateObjectVariable, linearSystem.createObjectVariable(r16.mBottom), i11, 5);
                            }
                            r27 = i11;
                        } else {
                            if (r16.mVisibility == i10) {
                                linearSystem.addEquality(solverVariable3, solverVariable5, constraintAnchor.getMargin(), i10);
                            } else {
                                linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i10);
                            }
                            r27 = z14;
                        }
                    }
                    boolean z210 = r16.isTerminalWidget[i12];
                    dimensionBehaviourArr = r16.mListDimensionBehaviors;
                    DimensionBehaviour dimensionBehaviour10 = dimensionBehaviourArr[i12];
                    ConstraintAnchor constraintAnchor10 = r16.mTop;
                    ConstraintAnchor constraintAnchor11 = r16.mBottom;
                    int i36 = r16.mY;
                    int i37 = r16.mMinHeight;
                    int i38 = r16.mMaxDimension[i12];
                    float f12 = r16.mVerticalBiasPercent;
                    if (dimensionBehaviourArr[0] == dimensionBehaviour4) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    applyConstraints(linearSystem, false, z8, z7, z210, solverVariableCreateObjectVariable2, solverVariableCreateObjectVariable, dimensionBehaviour10, r9, constraintAnchor10, constraintAnchor11, i36, i7, i37, i38, f12, z12, z16, z9, z10, z15, i25, i24, r16.mMatchConstraintMinHeight, r16.mMatchConstraintMaxHeight, r16.mMatchConstraintPercentHeight, r27);
                }
                if (z11) {
                    if (this.mResolvedDimensionRatioSide == 1) {
                        linearSystem.addRatio(solverVariable4, solverVariable5, solverVariable, solverVariable2, this.mResolvedDimensionRatio, 8);
                    } else {
                        linearSystem.addRatio(solverVariable, solverVariable2, solverVariable4, solverVariable5, this.mResolvedDimensionRatio, 8);
                    }
                }
                if (this.mCenter.isConnected()) {
                    linearSystem.addCenterPoint(this, this.mCenter.getTarget().getOwner(), (float) Math.toRadians(this.mCircleConstraintAngle + 90.0f), this.mCenter.getMargin());
                }
                this.resolvedHorizontal = false;
                this.resolvedVertical = false;
            }
            i15 = 3;
            if (dimensionBehaviour3 == dimensionBehaviour4 && i24 == i15) {
                this.mResolvedDimensionRatioSide = 0;
                int i39 = (int) (f7 * i19);
                if (dimensionBehaviour5 != dimensionBehaviour4) {
                    i24 = 4;
                    i25 = i25;
                    i7 = i22;
                    z11 = false;
                    i21 = i39;
                } else {
                    i21 = i39;
                    i7 = i22;
                    z11 = true;
                }
            } else {
                if (dimensionBehaviour5 == dimensionBehaviour4 && i25 == i15) {
                    this.mResolvedDimensionRatioSide = 1;
                    if (i23 == -1) {
                        this.mResolvedDimensionRatio = 1.0f / f7;
                    }
                    int i40 = (int) (this.mResolvedDimensionRatio * i17);
                    if (dimensionBehaviour3 != dimensionBehaviour4) {
                        i25 = 4;
                        i7 = i40;
                        i24 = i24;
                    } else {
                        i7 = i40;
                        i24 = i24;
                        i25 = i25;
                        i21 = i21;
                    }
                } else {
                    i21 = i21;
                    i7 = i22;
                }
                z11 = true;
            }
            int[] iArr2 = this.mResolvedMatchConstraintDefault;
            iArr2[0] = i24;
            iArr2[1] = i25;
            this.mResolvedHasRatio = z11;
            if (z11) {
                int i213 = this.mResolvedDimensionRatioSide;
                i8 = -1;
                if (i213 != 0) {
                }
                if (z11) {
                    z12 = false;
                } else {
                    z12 = false;
                }
                dimensionBehaviour = this.mListDimensionBehaviors[0];
                dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                if (dimensionBehaviour == dimensionBehaviour2) {
                    z13 = false;
                } else {
                    z13 = false;
                }
                if (z13) {
                    i9 = 0;
                } else {
                    i9 = i21;
                }
                z14 = !this.mCenter.isConnected();
                boolean[] zArr4 = this.mIsInBarrier;
                boolean z211 = zArr4[0];
                z15 = zArr4[1];
                if (this.mHorizontalResolution != 2) {
                    solverVariable = solverVariableCreateObjectVariable6;
                    solverVariable2 = solverVariableCreateObjectVariable5;
                } else {
                    solverVariable = solverVariableCreateObjectVariable6;
                    solverVariable2 = solverVariableCreateObjectVariable5;
                }
                if (z6) {
                    ?? r19 = this;
                    verticalWidgetRun = r19.verticalRun;
                    if (verticalWidgetRun != null) {
                        dependencyNode = verticalWidgetRun.start;
                        if (!dependencyNode.resolved) {
                        }
                    }
                    i10 = 8;
                    i11 = 0;
                    i12 = 1;
                    r15 = r19;
                } else {
                    i10 = 8;
                    i11 = 0;
                    i12 = 1;
                    r15 = this;
                }
                i13 = i12;
                r16 = r15;
                if (r16.mVerticalResolution == 2) {
                    if (r16.mListDimensionBehaviors[i12] == dimensionBehaviour2) {
                        r9 = i11;
                    } else {
                        r9 = i11;
                    }
                    if (r9 != 0) {
                        i7 = i11;
                    }
                    constraintWidget3 = r16.mParent;
                    if (constraintWidget3 != null) {
                        solverVariableCreateObjectVariable = linearSystem.createObjectVariable(constraintWidget3.mBottom);
                    } else {
                        solverVariableCreateObjectVariable = null;
                    }
                    constraintWidget4 = r16.mParent;
                    if (constraintWidget4 != null) {
                        solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(constraintWidget4.mTop);
                    } else {
                        solverVariableCreateObjectVariable2 = null;
                    }
                    if (r16.mBaselineDistance <= 0) {
                        constraintAnchor = r16.mBaseline;
                        if (constraintAnchor.mTarget != null) {
                            linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i10);
                            linearSystem.addEquality(solverVariable3, linearSystem.createObjectVariable(r16.mBaseline.mTarget), r16.mBaseline.getMargin(), i10);
                            if (z8 != 0) {
                                linearSystem.addGreaterThan(solverVariableCreateObjectVariable, linearSystem.createObjectVariable(r16.mBottom), i11, 5);
                            }
                            r27 = i11;
                        } else {
                            if (r16.mVisibility == i10) {
                                linearSystem.addEquality(solverVariable3, solverVariable5, constraintAnchor.getMargin(), i10);
                            } else {
                                linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i10);
                            }
                            r27 = z14;
                        }
                    } else {
                        constraintAnchor = r16.mBaseline;
                        if (constraintAnchor.mTarget != null) {
                            linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i10);
                            linearSystem.addEquality(solverVariable3, linearSystem.createObjectVariable(r16.mBaseline.mTarget), r16.mBaseline.getMargin(), i10);
                            if (z8 != 0) {
                                linearSystem.addGreaterThan(solverVariableCreateObjectVariable, linearSystem.createObjectVariable(r16.mBottom), i11, 5);
                            }
                            r27 = i11;
                        } else {
                            if (r16.mVisibility == i10) {
                                linearSystem.addEquality(solverVariable3, solverVariable5, constraintAnchor.getMargin(), i10);
                            } else {
                                linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i10);
                            }
                            r27 = z14;
                        }
                    }
                    boolean z212 = r16.isTerminalWidget[i12];
                    dimensionBehaviourArr = r16.mListDimensionBehaviors;
                    DimensionBehaviour dimensionBehaviour11 = dimensionBehaviourArr[i12];
                    ConstraintAnchor constraintAnchor12 = r16.mTop;
                    ConstraintAnchor constraintAnchor13 = r16.mBottom;
                    int i310 = r16.mY;
                    int i311 = r16.mMinHeight;
                    int i312 = r16.mMaxDimension[i12];
                    float f13 = r16.mVerticalBiasPercent;
                    if (dimensionBehaviourArr[0] == dimensionBehaviour4) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    applyConstraints(linearSystem, false, z8, z7, z212, solverVariableCreateObjectVariable2, solverVariableCreateObjectVariable, dimensionBehaviour11, r9, constraintAnchor12, constraintAnchor13, i310, i7, i311, i312, f13, z12, z16, z9, z10, z15, i25, i24, r16.mMatchConstraintMinHeight, r16.mMatchConstraintMaxHeight, r16.mMatchConstraintPercentHeight, r27);
                }
                if (z11) {
                    if (this.mResolvedDimensionRatioSide == 1) {
                        linearSystem.addRatio(solverVariable4, solverVariable5, solverVariable, solverVariable2, this.mResolvedDimensionRatio, 8);
                    } else {
                        linearSystem.addRatio(solverVariable, solverVariable2, solverVariable4, solverVariable5, this.mResolvedDimensionRatio, 8);
                    }
                }
                if (this.mCenter.isConnected()) {
                    linearSystem.addCenterPoint(this, this.mCenter.getTarget().getOwner(), (float) Math.toRadians(this.mCircleConstraintAngle + 90.0f), this.mCenter.getMargin());
                }
                this.resolvedHorizontal = false;
                this.resolvedVertical = false;
            }
            i8 = -1;
            if (z11) {
                z12 = false;
            } else {
                z12 = false;
            }
            dimensionBehaviour = this.mListDimensionBehaviors[0];
            dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
            if (dimensionBehaviour == dimensionBehaviour2) {
                z13 = false;
            } else {
                z13 = false;
            }
            if (z13) {
                i9 = 0;
            } else {
                i9 = i21;
            }
            z14 = !this.mCenter.isConnected();
            boolean[] zArr5 = this.mIsInBarrier;
            boolean z213 = zArr5[0];
            z15 = zArr5[1];
            if (this.mHorizontalResolution != 2) {
                solverVariable = solverVariableCreateObjectVariable6;
                solverVariable2 = solverVariableCreateObjectVariable5;
            } else {
                solverVariable = solverVariableCreateObjectVariable6;
                solverVariable2 = solverVariableCreateObjectVariable5;
            }
            if (z6) {
                ?? r110 = this;
                verticalWidgetRun = r110.verticalRun;
                if (verticalWidgetRun != null) {
                    dependencyNode = verticalWidgetRun.start;
                    if (!dependencyNode.resolved) {
                    }
                }
                i10 = 8;
                i11 = 0;
                i12 = 1;
                r15 = r110;
            } else {
                i10 = 8;
                i11 = 0;
                i12 = 1;
                r15 = this;
            }
            i13 = i12;
            r16 = r15;
            if (r16.mVerticalResolution == 2) {
                if (r16.mListDimensionBehaviors[i12] == dimensionBehaviour2) {
                    r9 = i11;
                } else {
                    r9 = i11;
                }
                if (r9 != 0) {
                    i7 = i11;
                }
                constraintWidget3 = r16.mParent;
                if (constraintWidget3 != null) {
                    solverVariableCreateObjectVariable = linearSystem.createObjectVariable(constraintWidget3.mBottom);
                } else {
                    solverVariableCreateObjectVariable = null;
                }
                constraintWidget4 = r16.mParent;
                if (constraintWidget4 != null) {
                    solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(constraintWidget4.mTop);
                } else {
                    solverVariableCreateObjectVariable2 = null;
                }
                if (r16.mBaselineDistance <= 0) {
                    constraintAnchor = r16.mBaseline;
                    if (constraintAnchor.mTarget != null) {
                        linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i10);
                        linearSystem.addEquality(solverVariable3, linearSystem.createObjectVariable(r16.mBaseline.mTarget), r16.mBaseline.getMargin(), i10);
                        if (z8 != 0) {
                            linearSystem.addGreaterThan(solverVariableCreateObjectVariable, linearSystem.createObjectVariable(r16.mBottom), i11, 5);
                        }
                        r27 = i11;
                    } else {
                        if (r16.mVisibility == i10) {
                            linearSystem.addEquality(solverVariable3, solverVariable5, constraintAnchor.getMargin(), i10);
                        } else {
                            linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i10);
                        }
                        r27 = z14;
                    }
                } else {
                    constraintAnchor = r16.mBaseline;
                    if (constraintAnchor.mTarget != null) {
                        linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i10);
                        linearSystem.addEquality(solverVariable3, linearSystem.createObjectVariable(r16.mBaseline.mTarget), r16.mBaseline.getMargin(), i10);
                        if (z8 != 0) {
                            linearSystem.addGreaterThan(solverVariableCreateObjectVariable, linearSystem.createObjectVariable(r16.mBottom), i11, 5);
                        }
                        r27 = i11;
                    } else {
                        if (r16.mVisibility == i10) {
                            linearSystem.addEquality(solverVariable3, solverVariable5, constraintAnchor.getMargin(), i10);
                        } else {
                            linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i10);
                        }
                        r27 = z14;
                    }
                }
                boolean z214 = r16.isTerminalWidget[i12];
                dimensionBehaviourArr = r16.mListDimensionBehaviors;
                DimensionBehaviour dimensionBehaviour12 = dimensionBehaviourArr[i12];
                ConstraintAnchor constraintAnchor14 = r16.mTop;
                ConstraintAnchor constraintAnchor15 = r16.mBottom;
                int i313 = r16.mY;
                int i314 = r16.mMinHeight;
                int i315 = r16.mMaxDimension[i12];
                float f14 = r16.mVerticalBiasPercent;
                if (dimensionBehaviourArr[0] == dimensionBehaviour4) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                applyConstraints(linearSystem, false, z8, z7, z214, solverVariableCreateObjectVariable2, solverVariableCreateObjectVariable, dimensionBehaviour12, r9, constraintAnchor14, constraintAnchor15, i313, i7, i314, i315, f14, z12, z16, z9, z10, z15, i25, i24, r16.mMatchConstraintMinHeight, r16.mMatchConstraintMaxHeight, r16.mMatchConstraintPercentHeight, r27);
            }
            if (z11) {
                if (this.mResolvedDimensionRatioSide == 1) {
                    linearSystem.addRatio(solverVariable4, solverVariable5, solverVariable, solverVariable2, this.mResolvedDimensionRatio, 8);
                } else {
                    linearSystem.addRatio(solverVariable, solverVariable2, solverVariable4, solverVariable5, this.mResolvedDimensionRatio, 8);
                }
            }
            if (this.mCenter.isConnected()) {
                linearSystem.addCenterPoint(this, this.mCenter.getTarget().getOwner(), (float) Math.toRadians(this.mCircleConstraintAngle + 90.0f), this.mCenter.getMargin());
            }
            this.resolvedHorizontal = false;
            this.resolvedVertical = false;
        }
        i24 = i24;
        i25 = i25;
        i7 = i22;
        z11 = false;
        int[] iArr3 = this.mResolvedMatchConstraintDefault;
        iArr3[0] = i24;
        iArr3[1] = i25;
        this.mResolvedHasRatio = z11;
        if (z11) {
            int i214 = this.mResolvedDimensionRatioSide;
            i8 = -1;
            if (i214 != 0) {
            }
            if (z11) {
                z12 = false;
            } else {
                z12 = false;
            }
            dimensionBehaviour = this.mListDimensionBehaviors[0];
            dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
            if (dimensionBehaviour == dimensionBehaviour2) {
                z13 = false;
            } else {
                z13 = false;
            }
            if (z13) {
                i9 = 0;
            } else {
                i9 = i21;
            }
            z14 = !this.mCenter.isConnected();
            boolean[] zArr6 = this.mIsInBarrier;
            boolean z215 = zArr6[0];
            z15 = zArr6[1];
            if (this.mHorizontalResolution != 2) {
                solverVariable = solverVariableCreateObjectVariable6;
                solverVariable2 = solverVariableCreateObjectVariable5;
            } else {
                solverVariable = solverVariableCreateObjectVariable6;
                solverVariable2 = solverVariableCreateObjectVariable5;
            }
            if (z6) {
                ?? r111 = this;
                verticalWidgetRun = r111.verticalRun;
                if (verticalWidgetRun != null) {
                    dependencyNode = verticalWidgetRun.start;
                    if (!dependencyNode.resolved) {
                    }
                }
                i10 = 8;
                i11 = 0;
                i12 = 1;
                r15 = r111;
            } else {
                i10 = 8;
                i11 = 0;
                i12 = 1;
                r15 = this;
            }
            i13 = i12;
            r16 = r15;
            if (r16.mVerticalResolution == 2) {
                if (r16.mListDimensionBehaviors[i12] == dimensionBehaviour2) {
                    r9 = i11;
                } else {
                    r9 = i11;
                }
                if (r9 != 0) {
                    i7 = i11;
                }
                constraintWidget3 = r16.mParent;
                if (constraintWidget3 != null) {
                    solverVariableCreateObjectVariable = linearSystem.createObjectVariable(constraintWidget3.mBottom);
                } else {
                    solverVariableCreateObjectVariable = null;
                }
                constraintWidget4 = r16.mParent;
                if (constraintWidget4 != null) {
                    solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(constraintWidget4.mTop);
                } else {
                    solverVariableCreateObjectVariable2 = null;
                }
                if (r16.mBaselineDistance <= 0) {
                    constraintAnchor = r16.mBaseline;
                    if (constraintAnchor.mTarget != null) {
                        linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i10);
                        linearSystem.addEquality(solverVariable3, linearSystem.createObjectVariable(r16.mBaseline.mTarget), r16.mBaseline.getMargin(), i10);
                        if (z8 != 0) {
                            linearSystem.addGreaterThan(solverVariableCreateObjectVariable, linearSystem.createObjectVariable(r16.mBottom), i11, 5);
                        }
                        r27 = i11;
                    } else {
                        if (r16.mVisibility == i10) {
                            linearSystem.addEquality(solverVariable3, solverVariable5, constraintAnchor.getMargin(), i10);
                        } else {
                            linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i10);
                        }
                        r27 = z14;
                    }
                } else {
                    constraintAnchor = r16.mBaseline;
                    if (constraintAnchor.mTarget != null) {
                        linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i10);
                        linearSystem.addEquality(solverVariable3, linearSystem.createObjectVariable(r16.mBaseline.mTarget), r16.mBaseline.getMargin(), i10);
                        if (z8 != 0) {
                            linearSystem.addGreaterThan(solverVariableCreateObjectVariable, linearSystem.createObjectVariable(r16.mBottom), i11, 5);
                        }
                        r27 = i11;
                    } else {
                        if (r16.mVisibility == i10) {
                            linearSystem.addEquality(solverVariable3, solverVariable5, constraintAnchor.getMargin(), i10);
                        } else {
                            linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i10);
                        }
                        r27 = z14;
                    }
                }
                boolean z216 = r16.isTerminalWidget[i12];
                dimensionBehaviourArr = r16.mListDimensionBehaviors;
                DimensionBehaviour dimensionBehaviour13 = dimensionBehaviourArr[i12];
                ConstraintAnchor constraintAnchor16 = r16.mTop;
                ConstraintAnchor constraintAnchor17 = r16.mBottom;
                int i316 = r16.mY;
                int i317 = r16.mMinHeight;
                int i318 = r16.mMaxDimension[i12];
                float f15 = r16.mVerticalBiasPercent;
                if (dimensionBehaviourArr[0] == dimensionBehaviour4) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                applyConstraints(linearSystem, false, z8, z7, z216, solverVariableCreateObjectVariable2, solverVariableCreateObjectVariable, dimensionBehaviour13, r9, constraintAnchor16, constraintAnchor17, i316, i7, i317, i318, f15, z12, z16, z9, z10, z15, i25, i24, r16.mMatchConstraintMinHeight, r16.mMatchConstraintMaxHeight, r16.mMatchConstraintPercentHeight, r27);
            }
            if (z11) {
                if (this.mResolvedDimensionRatioSide == 1) {
                    linearSystem.addRatio(solverVariable4, solverVariable5, solverVariable, solverVariable2, this.mResolvedDimensionRatio, 8);
                } else {
                    linearSystem.addRatio(solverVariable, solverVariable2, solverVariable4, solverVariable5, this.mResolvedDimensionRatio, 8);
                }
            }
            if (this.mCenter.isConnected()) {
                linearSystem.addCenterPoint(this, this.mCenter.getTarget().getOwner(), (float) Math.toRadians(this.mCircleConstraintAngle + 90.0f), this.mCenter.getMargin());
            }
            this.resolvedHorizontal = false;
            this.resolvedVertical = false;
        }
        i8 = -1;
        if (z11) {
            z12 = false;
        } else {
            z12 = false;
        }
        dimensionBehaviour = this.mListDimensionBehaviors[0];
        dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
        if (dimensionBehaviour == dimensionBehaviour2) {
            z13 = false;
        } else {
            z13 = false;
        }
        if (z13) {
            i9 = 0;
        } else {
            i9 = i21;
        }
        z14 = !this.mCenter.isConnected();
        boolean[] zArr7 = this.mIsInBarrier;
        boolean z217 = zArr7[0];
        z15 = zArr7[1];
        if (this.mHorizontalResolution != 2) {
            solverVariable = solverVariableCreateObjectVariable6;
            solverVariable2 = solverVariableCreateObjectVariable5;
        } else {
            solverVariable = solverVariableCreateObjectVariable6;
            solverVariable2 = solverVariableCreateObjectVariable5;
        }
        if (z6) {
            ?? r112 = this;
            verticalWidgetRun = r112.verticalRun;
            if (verticalWidgetRun != null) {
                dependencyNode = verticalWidgetRun.start;
                if (!dependencyNode.resolved) {
                }
            }
            i10 = 8;
            i11 = 0;
            i12 = 1;
            r15 = r112;
        } else {
            i10 = 8;
            i11 = 0;
            i12 = 1;
            r15 = this;
        }
        i13 = i12;
        r16 = r15;
        if (r16.mVerticalResolution == 2) {
            if (r16.mListDimensionBehaviors[i12] == dimensionBehaviour2) {
                r9 = i11;
            } else {
                r9 = i11;
            }
            if (r9 != 0) {
                i7 = i11;
            }
            constraintWidget3 = r16.mParent;
            if (constraintWidget3 != null) {
                solverVariableCreateObjectVariable = linearSystem.createObjectVariable(constraintWidget3.mBottom);
            } else {
                solverVariableCreateObjectVariable = null;
            }
            constraintWidget4 = r16.mParent;
            if (constraintWidget4 != null) {
                solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(constraintWidget4.mTop);
            } else {
                solverVariableCreateObjectVariable2 = null;
            }
            if (r16.mBaselineDistance <= 0) {
                constraintAnchor = r16.mBaseline;
                if (constraintAnchor.mTarget != null) {
                    linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i10);
                    linearSystem.addEquality(solverVariable3, linearSystem.createObjectVariable(r16.mBaseline.mTarget), r16.mBaseline.getMargin(), i10);
                    if (z8 != 0) {
                        linearSystem.addGreaterThan(solverVariableCreateObjectVariable, linearSystem.createObjectVariable(r16.mBottom), i11, 5);
                    }
                    r27 = i11;
                } else {
                    if (r16.mVisibility == i10) {
                        linearSystem.addEquality(solverVariable3, solverVariable5, constraintAnchor.getMargin(), i10);
                    } else {
                        linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i10);
                    }
                    r27 = z14;
                }
            } else {
                constraintAnchor = r16.mBaseline;
                if (constraintAnchor.mTarget != null) {
                    linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i10);
                    linearSystem.addEquality(solverVariable3, linearSystem.createObjectVariable(r16.mBaseline.mTarget), r16.mBaseline.getMargin(), i10);
                    if (z8 != 0) {
                        linearSystem.addGreaterThan(solverVariableCreateObjectVariable, linearSystem.createObjectVariable(r16.mBottom), i11, 5);
                    }
                    r27 = i11;
                } else {
                    if (r16.mVisibility == i10) {
                        linearSystem.addEquality(solverVariable3, solverVariable5, constraintAnchor.getMargin(), i10);
                    } else {
                        linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i10);
                    }
                    r27 = z14;
                }
            }
            boolean z218 = r16.isTerminalWidget[i12];
            dimensionBehaviourArr = r16.mListDimensionBehaviors;
            DimensionBehaviour dimensionBehaviour14 = dimensionBehaviourArr[i12];
            ConstraintAnchor constraintAnchor18 = r16.mTop;
            ConstraintAnchor constraintAnchor19 = r16.mBottom;
            int i319 = r16.mY;
            int i3110 = r16.mMinHeight;
            int i3111 = r16.mMaxDimension[i12];
            float f16 = r16.mVerticalBiasPercent;
            if (dimensionBehaviourArr[0] == dimensionBehaviour4) {
                z16 = true;
            } else {
                z16 = false;
            }
            applyConstraints(linearSystem, false, z8, z7, z218, solverVariableCreateObjectVariable2, solverVariableCreateObjectVariable, dimensionBehaviour14, r9, constraintAnchor18, constraintAnchor19, i319, i7, i3110, i3111, f16, z12, z16, z9, z10, z15, i25, i24, r16.mMatchConstraintMinHeight, r16.mMatchConstraintMaxHeight, r16.mMatchConstraintPercentHeight, r27);
        }
        if (z11) {
            if (this.mResolvedDimensionRatioSide == 1) {
                linearSystem.addRatio(solverVariable4, solverVariable5, solverVariable, solverVariable2, this.mResolvedDimensionRatio, 8);
            } else {
                linearSystem.addRatio(solverVariable, solverVariable2, solverVariable4, solverVariable5, this.mResolvedDimensionRatio, 8);
            }
        }
        if (this.mCenter.isConnected()) {
            linearSystem.addCenterPoint(this, this.mCenter.getTarget().getOwner(), (float) Math.toRadians(this.mCircleConstraintAngle + 90.0f), this.mCenter.getMargin());
        }
        this.resolvedHorizontal = false;
        this.resolvedVertical = false;
    }

    public boolean allowedInBarrier() {
        return this.mVisibility != 8;
    }

    public void connect(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i7) {
        if (constraintAnchor.getOwner() == this) {
            connect(constraintAnchor.getType(), constraintAnchor2.getOwner(), constraintAnchor2.getType(), i7);
        }
    }

    public void connectCircularConstraint(ConstraintWidget constraintWidget, float f7, int i7) {
        ConstraintAnchor.Type type = ConstraintAnchor.Type.CENTER;
        immediateConnect(type, constraintWidget, type, i7, 0);
        this.mCircleConstraintAngle = f7;
    }

    public void copy(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> map) {
        this.mHorizontalResolution = constraintWidget.mHorizontalResolution;
        this.mVerticalResolution = constraintWidget.mVerticalResolution;
        this.mMatchConstraintDefaultWidth = constraintWidget.mMatchConstraintDefaultWidth;
        this.mMatchConstraintDefaultHeight = constraintWidget.mMatchConstraintDefaultHeight;
        int[] iArr = this.mResolvedMatchConstraintDefault;
        int[] iArr2 = constraintWidget.mResolvedMatchConstraintDefault;
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
        this.mMatchConstraintMinWidth = constraintWidget.mMatchConstraintMinWidth;
        this.mMatchConstraintMaxWidth = constraintWidget.mMatchConstraintMaxWidth;
        this.mMatchConstraintMinHeight = constraintWidget.mMatchConstraintMinHeight;
        this.mMatchConstraintMaxHeight = constraintWidget.mMatchConstraintMaxHeight;
        this.mMatchConstraintPercentHeight = constraintWidget.mMatchConstraintPercentHeight;
        this.mIsWidthWrapContent = constraintWidget.mIsWidthWrapContent;
        this.mIsHeightWrapContent = constraintWidget.mIsHeightWrapContent;
        this.mResolvedDimensionRatioSide = constraintWidget.mResolvedDimensionRatioSide;
        this.mResolvedDimensionRatio = constraintWidget.mResolvedDimensionRatio;
        int[] iArr3 = constraintWidget.mMaxDimension;
        this.mMaxDimension = Arrays.copyOf(iArr3, iArr3.length);
        this.mCircleConstraintAngle = constraintWidget.mCircleConstraintAngle;
        this.hasBaseline = constraintWidget.hasBaseline;
        this.inPlaceholder = constraintWidget.inPlaceholder;
        this.mLeft.reset();
        this.mTop.reset();
        this.mRight.reset();
        this.mBottom.reset();
        this.mBaseline.reset();
        this.mCenterX.reset();
        this.mCenterY.reset();
        this.mCenter.reset();
        this.mListDimensionBehaviors = (DimensionBehaviour[]) Arrays.copyOf(this.mListDimensionBehaviors, 2);
        this.mParent = this.mParent == null ? null : map.get(constraintWidget.mParent);
        this.mWidth = constraintWidget.mWidth;
        this.mHeight = constraintWidget.mHeight;
        this.mDimensionRatio = constraintWidget.mDimensionRatio;
        this.mDimensionRatioSide = constraintWidget.mDimensionRatioSide;
        this.mX = constraintWidget.mX;
        this.mY = constraintWidget.mY;
        this.mRelX = constraintWidget.mRelX;
        this.mRelY = constraintWidget.mRelY;
        this.mOffsetX = constraintWidget.mOffsetX;
        this.mOffsetY = constraintWidget.mOffsetY;
        this.mBaselineDistance = constraintWidget.mBaselineDistance;
        this.mMinWidth = constraintWidget.mMinWidth;
        this.mMinHeight = constraintWidget.mMinHeight;
        this.mHorizontalBiasPercent = constraintWidget.mHorizontalBiasPercent;
        this.mVerticalBiasPercent = constraintWidget.mVerticalBiasPercent;
        this.mCompanionWidget = constraintWidget.mCompanionWidget;
        this.mContainerItemSkip = constraintWidget.mContainerItemSkip;
        this.mVisibility = constraintWidget.mVisibility;
        this.mDebugName = constraintWidget.mDebugName;
        this.mType = constraintWidget.mType;
        this.mDistToTop = constraintWidget.mDistToTop;
        this.mDistToLeft = constraintWidget.mDistToLeft;
        this.mDistToRight = constraintWidget.mDistToRight;
        this.mDistToBottom = constraintWidget.mDistToBottom;
        this.mLeftHasCentered = constraintWidget.mLeftHasCentered;
        this.mRightHasCentered = constraintWidget.mRightHasCentered;
        this.mTopHasCentered = constraintWidget.mTopHasCentered;
        this.mBottomHasCentered = constraintWidget.mBottomHasCentered;
        this.mHorizontalWrapVisited = constraintWidget.mHorizontalWrapVisited;
        this.mVerticalWrapVisited = constraintWidget.mVerticalWrapVisited;
        this.mHorizontalChainStyle = constraintWidget.mHorizontalChainStyle;
        this.mVerticalChainStyle = constraintWidget.mVerticalChainStyle;
        this.mHorizontalChainFixedPosition = constraintWidget.mHorizontalChainFixedPosition;
        this.mVerticalChainFixedPosition = constraintWidget.mVerticalChainFixedPosition;
        float[] fArr = this.mWeight;
        float[] fArr2 = constraintWidget.mWeight;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        ConstraintWidget[] constraintWidgetArr = this.mListNextMatchConstraintsWidget;
        ConstraintWidget[] constraintWidgetArr2 = constraintWidget.mListNextMatchConstraintsWidget;
        constraintWidgetArr[0] = constraintWidgetArr2[0];
        constraintWidgetArr[1] = constraintWidgetArr2[1];
        ConstraintWidget[] constraintWidgetArr3 = this.mNextChainWidget;
        ConstraintWidget[] constraintWidgetArr4 = constraintWidget.mNextChainWidget;
        constraintWidgetArr3[0] = constraintWidgetArr4[0];
        constraintWidgetArr3[1] = constraintWidgetArr4[1];
        ConstraintWidget constraintWidget2 = constraintWidget.mHorizontalNextWidget;
        this.mHorizontalNextWidget = constraintWidget2 == null ? null : map.get(constraintWidget2);
        ConstraintWidget constraintWidget3 = constraintWidget.mVerticalNextWidget;
        this.mVerticalNextWidget = constraintWidget3 != null ? map.get(constraintWidget3) : null;
    }

    public void createObjectVariables(LinearSystem linearSystem) {
        linearSystem.createObjectVariable(this.mLeft);
        linearSystem.createObjectVariable(this.mTop);
        linearSystem.createObjectVariable(this.mRight);
        linearSystem.createObjectVariable(this.mBottom);
        if (this.mBaselineDistance > 0) {
            linearSystem.createObjectVariable(this.mBaseline);
        }
    }

    public void ensureMeasureRequested() {
        this.mMeasureRequested = true;
    }

    public void ensureWidgetRuns() {
        if (this.horizontalRun == null) {
            this.horizontalRun = new HorizontalWidgetRun(this);
        }
        if (this.verticalRun == null) {
            this.verticalRun = new VerticalWidgetRun(this);
        }
    }

    public ConstraintAnchor getAnchor(ConstraintAnchor.Type type) {
        switch (AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[type.ordinal()]) {
            case 1:
                return this.mLeft;
            case 2:
                return this.mTop;
            case 3:
                return this.mRight;
            case 4:
                return this.mBottom;
            case 5:
                return this.mBaseline;
            case 6:
                return this.mCenter;
            case 7:
                return this.mCenterX;
            case 8:
                return this.mCenterY;
            case 9:
                return null;
            default:
                throw new AssertionError(type.name());
        }
    }

    public ArrayList<ConstraintAnchor> getAnchors() {
        return this.mAnchors;
    }

    public int getBaselineDistance() {
        return this.mBaselineDistance;
    }

    public float getBiasPercent(int i7) {
        if (i7 == 0) {
            return this.mHorizontalBiasPercent;
        }
        if (i7 == 1) {
            return this.mVerticalBiasPercent;
        }
        return -1.0f;
    }

    public int getBottom() {
        return getY() + this.mHeight;
    }

    public Object getCompanionWidget() {
        return this.mCompanionWidget;
    }

    public int getContainerItemSkip() {
        return this.mContainerItemSkip;
    }

    public String getDebugName() {
        return this.mDebugName;
    }

    public DimensionBehaviour getDimensionBehaviour(int i7) {
        if (i7 == 0) {
            return getHorizontalDimensionBehaviour();
        }
        if (i7 == 1) {
            return getVerticalDimensionBehaviour();
        }
        return null;
    }

    public float getDimensionRatio() {
        return this.mDimensionRatio;
    }

    public int getDimensionRatioSide() {
        return this.mDimensionRatioSide;
    }

    public boolean getHasBaseline() {
        return this.hasBaseline;
    }

    public int getHeight() {
        if (this.mVisibility == 8) {
            return 0;
        }
        return this.mHeight;
    }

    public float getHorizontalBiasPercent() {
        return this.mHorizontalBiasPercent;
    }

    public ConstraintWidget getHorizontalChainControlWidget() {
        if (!isInHorizontalChain()) {
            return null;
        }
        ConstraintWidget constraintWidget = this;
        ConstraintWidget constraintWidget2 = null;
        while (constraintWidget2 == null && constraintWidget != null) {
            ConstraintAnchor anchor = constraintWidget.getAnchor(ConstraintAnchor.Type.LEFT);
            ConstraintAnchor target = anchor == null ? null : anchor.getTarget();
            ConstraintWidget owner = target == null ? null : target.getOwner();
            if (owner == getParent()) {
                return constraintWidget;
            }
            ConstraintAnchor target2 = owner == null ? null : owner.getAnchor(ConstraintAnchor.Type.RIGHT).getTarget();
            if (target2 == null || target2.getOwner() == constraintWidget) {
                constraintWidget = owner;
            } else {
                constraintWidget2 = constraintWidget;
            }
        }
        return constraintWidget2;
    }

    public int getHorizontalChainStyle() {
        return this.mHorizontalChainStyle;
    }

    public DimensionBehaviour getHorizontalDimensionBehaviour() {
        return this.mListDimensionBehaviors[0];
    }

    public int getHorizontalMargin() {
        ConstraintAnchor constraintAnchor = this.mLeft;
        int i7 = constraintAnchor != null ? constraintAnchor.mMargin : 0;
        ConstraintAnchor constraintAnchor2 = this.mRight;
        return constraintAnchor2 != null ? i7 + constraintAnchor2.mMargin : i7;
    }

    public int getLastHorizontalMeasureSpec() {
        return this.mLastHorizontalMeasureSpec;
    }

    public int getLastVerticalMeasureSpec() {
        return this.mLastVerticalMeasureSpec;
    }

    public int getLeft() {
        return getX();
    }

    public int getLength(int i7) {
        if (i7 == 0) {
            return getWidth();
        }
        if (i7 == 1) {
            return getHeight();
        }
        return 0;
    }

    public int getMaxHeight() {
        return this.mMaxDimension[1];
    }

    public int getMaxWidth() {
        return this.mMaxDimension[0];
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public ConstraintWidget getNextChainMember(int i7) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i7 != 0) {
            if (i7 == 1 && (constraintAnchor2 = (constraintAnchor = this.mBottom).mTarget) != null && constraintAnchor2.mTarget == constraintAnchor) {
                return constraintAnchor2.mOwner;
            }
            return null;
        }
        ConstraintAnchor constraintAnchor3 = this.mRight;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
        if (constraintAnchor4 == null || constraintAnchor4.mTarget != constraintAnchor3) {
            return null;
        }
        return constraintAnchor4.mOwner;
    }

    public int getOptimizerWrapHeight() {
        int iMax;
        int i7 = this.mHeight;
        if (this.mListDimensionBehaviors[1] != DimensionBehaviour.MATCH_CONSTRAINT) {
            return i7;
        }
        if (this.mMatchConstraintDefaultHeight == 1) {
            iMax = Math.max(this.mMatchConstraintMinHeight, i7);
        } else {
            iMax = this.mMatchConstraintMinHeight;
            if (iMax > 0) {
                this.mHeight = iMax;
            } else {
                iMax = 0;
            }
        }
        int i8 = this.mMatchConstraintMaxHeight;
        return (i8 <= 0 || i8 >= iMax) ? iMax : i8;
    }

    public int getOptimizerWrapWidth() {
        int iMax;
        int i7 = this.mWidth;
        if (this.mListDimensionBehaviors[0] != DimensionBehaviour.MATCH_CONSTRAINT) {
            return i7;
        }
        if (this.mMatchConstraintDefaultWidth == 1) {
            iMax = Math.max(this.mMatchConstraintMinWidth, i7);
        } else {
            iMax = this.mMatchConstraintMinWidth;
            if (iMax > 0) {
                this.mWidth = iMax;
            } else {
                iMax = 0;
            }
        }
        int i8 = this.mMatchConstraintMaxWidth;
        return (i8 <= 0 || i8 >= iMax) ? iMax : i8;
    }

    public ConstraintWidget getParent() {
        return this.mParent;
    }

    public ConstraintWidget getPreviousChainMember(int i7) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i7 != 0) {
            if (i7 == 1 && (constraintAnchor2 = (constraintAnchor = this.mTop).mTarget) != null && constraintAnchor2.mTarget == constraintAnchor) {
                return constraintAnchor2.mOwner;
            }
            return null;
        }
        ConstraintAnchor constraintAnchor3 = this.mLeft;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
        if (constraintAnchor4 == null || constraintAnchor4.mTarget != constraintAnchor3) {
            return null;
        }
        return constraintAnchor4.mOwner;
    }

    int getRelativePositioning(int i7) {
        if (i7 == 0) {
            return this.mRelX;
        }
        if (i7 == 1) {
            return this.mRelY;
        }
        return 0;
    }

    public int getRight() {
        return getX() + this.mWidth;
    }

    protected int getRootX() {
        return this.mX + this.mOffsetX;
    }

    protected int getRootY() {
        return this.mY + this.mOffsetY;
    }

    public WidgetRun getRun(int i7) {
        if (i7 == 0) {
            return this.horizontalRun;
        }
        if (i7 == 1) {
            return this.verticalRun;
        }
        return null;
    }

    public void getSceneString(StringBuilder sb) {
        sb.append("  " + this.stringId + ":{\n");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("    actualWidth:");
        sb2.append(this.mWidth);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("    actualHeight:" + this.mHeight);
        sb.append("\n");
        sb.append("    actualLeft:" + this.mX);
        sb.append("\n");
        sb.append("    actualTop:" + this.mY);
        sb.append("\n");
        getSceneString(sb, "left", this.mLeft);
        getSceneString(sb, "top", this.mTop);
        getSceneString(sb, "right", this.mRight);
        getSceneString(sb, "bottom", this.mBottom);
        getSceneString(sb, "baseline", this.mBaseline);
        getSceneString(sb, "centerX", this.mCenterX);
        getSceneString(sb, "centerY", this.mCenterY);
        getSceneString(sb, "    width", this.mWidth, this.mMinWidth, this.mMaxDimension[0], this.mWidthOverride, this.mMatchConstraintMinWidth, this.mMatchConstraintDefaultWidth, this.mMatchConstraintPercentWidth, this.mWeight[0]);
        getSceneString(sb, "    height", this.mHeight, this.mMinHeight, this.mMaxDimension[1], this.mHeightOverride, this.mMatchConstraintMinHeight, this.mMatchConstraintDefaultHeight, this.mMatchConstraintPercentHeight, this.mWeight[1]);
        serializeDimensionRatio(sb, "    dimensionRatio", this.mDimensionRatio, this.mDimensionRatioSide);
        serializeAttribute(sb, "    horizontalBias", this.mHorizontalBiasPercent, DEFAULT_BIAS);
        serializeAttribute(sb, "    verticalBias", this.mVerticalBiasPercent, DEFAULT_BIAS);
        serializeAttribute(sb, "    horizontalChainStyle", this.mHorizontalChainStyle, 0);
        serializeAttribute(sb, "    verticalChainStyle", this.mVerticalChainStyle, 0);
        sb.append("  }");
    }

    public int getTop() {
        return getY();
    }

    public String getType() {
        return this.mType;
    }

    public float getVerticalBiasPercent() {
        return this.mVerticalBiasPercent;
    }

    public ConstraintWidget getVerticalChainControlWidget() {
        if (!isInVerticalChain()) {
            return null;
        }
        ConstraintWidget constraintWidget = this;
        ConstraintWidget constraintWidget2 = null;
        while (constraintWidget2 == null && constraintWidget != null) {
            ConstraintAnchor anchor = constraintWidget.getAnchor(ConstraintAnchor.Type.TOP);
            ConstraintAnchor target = anchor == null ? null : anchor.getTarget();
            ConstraintWidget owner = target == null ? null : target.getOwner();
            if (owner == getParent()) {
                return constraintWidget;
            }
            ConstraintAnchor target2 = owner == null ? null : owner.getAnchor(ConstraintAnchor.Type.BOTTOM).getTarget();
            if (target2 == null || target2.getOwner() == constraintWidget) {
                constraintWidget = owner;
            } else {
                constraintWidget2 = constraintWidget;
            }
        }
        return constraintWidget2;
    }

    public int getVerticalChainStyle() {
        return this.mVerticalChainStyle;
    }

    public DimensionBehaviour getVerticalDimensionBehaviour() {
        return this.mListDimensionBehaviors[1];
    }

    public int getVerticalMargin() {
        int i7 = this.mLeft != null ? this.mTop.mMargin : 0;
        return this.mRight != null ? i7 + this.mBottom.mMargin : i7;
    }

    public int getVisibility() {
        return this.mVisibility;
    }

    public int getWidth() {
        if (this.mVisibility == 8) {
            return 0;
        }
        return this.mWidth;
    }

    public int getWrapBehaviorInParent() {
        return this.mWrapBehaviorInParent;
    }

    public int getX() {
        ConstraintWidget constraintWidget = this.mParent;
        return (constraintWidget == null || !(constraintWidget instanceof ConstraintWidgetContainer)) ? this.mX : ((ConstraintWidgetContainer) constraintWidget).mPaddingLeft + this.mX;
    }

    public int getY() {
        ConstraintWidget constraintWidget = this.mParent;
        return (constraintWidget == null || !(constraintWidget instanceof ConstraintWidgetContainer)) ? this.mY : ((ConstraintWidgetContainer) constraintWidget).mPaddingTop + this.mY;
    }

    public boolean hasBaseline() {
        return this.hasBaseline;
    }

    public boolean hasDanglingDimension(int i7) {
        if (i7 == 0) {
            return (this.mLeft.mTarget != null ? 1 : 0) + (this.mRight.mTarget != null ? 1 : 0) < 2;
        }
        return ((this.mTop.mTarget != null ? 1 : 0) + (this.mBottom.mTarget != null ? 1 : 0)) + (this.mBaseline.mTarget != null ? 1 : 0) < 2;
    }

    public boolean hasDependencies() {
        int size = this.mAnchors.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (this.mAnchors.get(i7).hasDependents()) {
                return true;
            }
        }
        return false;
    }

    public boolean hasDimensionOverride() {
        return (this.mWidthOverride == -1 && this.mHeightOverride == -1) ? false : true;
    }

    public boolean hasResolvedTargets(int i7, int i8) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i7 == 0) {
            ConstraintAnchor constraintAnchor3 = this.mLeft.mTarget;
            return constraintAnchor3 != null && constraintAnchor3.hasFinalValue() && (constraintAnchor2 = this.mRight.mTarget) != null && constraintAnchor2.hasFinalValue() && (this.mRight.mTarget.getFinalValue() - this.mRight.getMargin()) - (this.mLeft.mTarget.getFinalValue() + this.mLeft.getMargin()) >= i8;
        }
        ConstraintAnchor constraintAnchor4 = this.mTop.mTarget;
        return constraintAnchor4 != null && constraintAnchor4.hasFinalValue() && (constraintAnchor = this.mBottom.mTarget) != null && constraintAnchor.hasFinalValue() && (this.mBottom.mTarget.getFinalValue() - this.mBottom.getMargin()) - (this.mTop.mTarget.getFinalValue() + this.mTop.getMargin()) >= i8;
        return false;
    }

    public void immediateConnect(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i7, int i8) {
        getAnchor(type).connect(constraintWidget.getAnchor(type2), i7, i8, true);
    }

    public boolean isHeightWrapContent() {
        return this.mIsHeightWrapContent;
    }

    public boolean isHorizontalSolvingPassDone() {
        return this.horizontalSolvingPass;
    }

    public boolean isInBarrier(int i7) {
        return this.mIsInBarrier[i7];
    }

    public boolean isInHorizontalChain() {
        ConstraintAnchor constraintAnchor = this.mLeft;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.mTarget;
        if (constraintAnchor2 != null && constraintAnchor2.mTarget == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.mRight;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
        return constraintAnchor4 != null && constraintAnchor4.mTarget == constraintAnchor3;
    }

    public boolean isInPlaceholder() {
        return this.inPlaceholder;
    }

    public boolean isInVerticalChain() {
        ConstraintAnchor constraintAnchor = this.mTop;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.mTarget;
        if (constraintAnchor2 != null && constraintAnchor2.mTarget == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.mBottom;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
        return constraintAnchor4 != null && constraintAnchor4.mTarget == constraintAnchor3;
    }

    public boolean isInVirtualLayout() {
        return this.mInVirtualLayout;
    }

    public boolean isMeasureRequested() {
        return this.mMeasureRequested && this.mVisibility != 8;
    }

    public boolean isResolvedHorizontally() {
        return this.resolvedHorizontal || (this.mLeft.hasFinalValue() && this.mRight.hasFinalValue());
    }

    public boolean isResolvedVertically() {
        return this.resolvedVertical || (this.mTop.hasFinalValue() && this.mBottom.hasFinalValue());
    }

    public boolean isRoot() {
        return this.mParent == null;
    }

    public boolean isSpreadHeight() {
        return this.mMatchConstraintDefaultHeight == 0 && this.mDimensionRatio == 0.0f && this.mMatchConstraintMinHeight == 0 && this.mMatchConstraintMaxHeight == 0 && this.mListDimensionBehaviors[1] == DimensionBehaviour.MATCH_CONSTRAINT;
    }

    public boolean isSpreadWidth() {
        return this.mMatchConstraintDefaultWidth == 0 && this.mDimensionRatio == 0.0f && this.mMatchConstraintMinWidth == 0 && this.mMatchConstraintMaxWidth == 0 && this.mListDimensionBehaviors[0] == DimensionBehaviour.MATCH_CONSTRAINT;
    }

    public boolean isVerticalSolvingPassDone() {
        return this.verticalSolvingPass;
    }

    public boolean isWidthWrapContent() {
        return this.mIsWidthWrapContent;
    }

    public void markHorizontalSolvingPassDone() {
        this.horizontalSolvingPass = true;
    }

    public void markVerticalSolvingPassDone() {
        this.verticalSolvingPass = true;
    }

    public boolean oppositeDimensionDependsOn(int i7) {
        char c7 = i7 == 0 ? (char) 1 : (char) 0;
        DimensionBehaviour[] dimensionBehaviourArr = this.mListDimensionBehaviors;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[i7];
        DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[c7];
        DimensionBehaviour dimensionBehaviour3 = DimensionBehaviour.MATCH_CONSTRAINT;
        return dimensionBehaviour == dimensionBehaviour3 && dimensionBehaviour2 == dimensionBehaviour3;
    }

    public boolean oppositeDimensionsTied() {
        DimensionBehaviour[] dimensionBehaviourArr = this.mListDimensionBehaviors;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.MATCH_CONSTRAINT;
        return dimensionBehaviour == dimensionBehaviour2 && dimensionBehaviourArr[1] == dimensionBehaviour2;
    }

    public void reset() {
        this.mLeft.reset();
        this.mTop.reset();
        this.mRight.reset();
        this.mBottom.reset();
        this.mBaseline.reset();
        this.mCenterX.reset();
        this.mCenterY.reset();
        this.mCenter.reset();
        this.mParent = null;
        this.mCircleConstraintAngle = 0.0f;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mDimensionRatio = 0.0f;
        this.mDimensionRatioSide = -1;
        this.mX = 0;
        this.mY = 0;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mBaselineDistance = 0;
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        float f7 = DEFAULT_BIAS;
        this.mHorizontalBiasPercent = f7;
        this.mVerticalBiasPercent = f7;
        DimensionBehaviour[] dimensionBehaviourArr = this.mListDimensionBehaviors;
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        dimensionBehaviourArr[0] = dimensionBehaviour;
        dimensionBehaviourArr[1] = dimensionBehaviour;
        this.mCompanionWidget = null;
        this.mContainerItemSkip = 0;
        this.mVisibility = 0;
        this.mType = null;
        this.mHorizontalWrapVisited = false;
        this.mVerticalWrapVisited = false;
        this.mHorizontalChainStyle = 0;
        this.mVerticalChainStyle = 0;
        this.mHorizontalChainFixedPosition = false;
        this.mVerticalChainFixedPosition = false;
        float[] fArr = this.mWeight;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        int[] iArr = this.mMaxDimension;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.mMatchConstraintMaxWidth = Integer.MAX_VALUE;
        this.mMatchConstraintMaxHeight = Integer.MAX_VALUE;
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMinHeight = 0;
        this.mResolvedHasRatio = false;
        this.mResolvedDimensionRatioSide = -1;
        this.mResolvedDimensionRatio = 1.0f;
        this.mGroupsToSolver = false;
        boolean[] zArr = this.isTerminalWidget;
        zArr[0] = true;
        zArr[1] = true;
        this.mInVirtualLayout = false;
        boolean[] zArr2 = this.mIsInBarrier;
        zArr2[0] = false;
        zArr2[1] = false;
        this.mMeasureRequested = true;
        int[] iArr2 = this.mResolvedMatchConstraintDefault;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.mWidthOverride = -1;
        this.mHeightOverride = -1;
    }

    public void resetAllConstraints() {
        resetAnchors();
        setVerticalBiasPercent(DEFAULT_BIAS);
        setHorizontalBiasPercent(DEFAULT_BIAS);
    }

    public void resetAnchor(ConstraintAnchor constraintAnchor) {
        if (getParent() != null && (getParent() instanceof ConstraintWidgetContainer) && ((ConstraintWidgetContainer) getParent()).handlesInternalConstraints()) {
            return;
        }
        ConstraintAnchor anchor = getAnchor(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor anchor2 = getAnchor(ConstraintAnchor.Type.RIGHT);
        ConstraintAnchor anchor3 = getAnchor(ConstraintAnchor.Type.TOP);
        ConstraintAnchor anchor4 = getAnchor(ConstraintAnchor.Type.BOTTOM);
        ConstraintAnchor anchor5 = getAnchor(ConstraintAnchor.Type.CENTER);
        ConstraintAnchor anchor6 = getAnchor(ConstraintAnchor.Type.CENTER_X);
        ConstraintAnchor anchor7 = getAnchor(ConstraintAnchor.Type.CENTER_Y);
        if (constraintAnchor == anchor5) {
            if (anchor.isConnected() && anchor2.isConnected() && anchor.getTarget() == anchor2.getTarget()) {
                anchor.reset();
                anchor2.reset();
            }
            if (anchor3.isConnected() && anchor4.isConnected() && anchor3.getTarget() == anchor4.getTarget()) {
                anchor3.reset();
                anchor4.reset();
            }
            this.mHorizontalBiasPercent = 0.5f;
            this.mVerticalBiasPercent = 0.5f;
        } else if (constraintAnchor == anchor6) {
            if (anchor.isConnected() && anchor2.isConnected() && anchor.getTarget().getOwner() == anchor2.getTarget().getOwner()) {
                anchor.reset();
                anchor2.reset();
            }
            this.mHorizontalBiasPercent = 0.5f;
        } else if (constraintAnchor == anchor7) {
            if (anchor3.isConnected() && anchor4.isConnected() && anchor3.getTarget().getOwner() == anchor4.getTarget().getOwner()) {
                anchor3.reset();
                anchor4.reset();
            }
            this.mVerticalBiasPercent = 0.5f;
        } else if (constraintAnchor == anchor || constraintAnchor == anchor2) {
            if (anchor.isConnected() && anchor.getTarget() == anchor2.getTarget()) {
                anchor5.reset();
            }
        } else if ((constraintAnchor == anchor3 || constraintAnchor == anchor4) && anchor3.isConnected() && anchor3.getTarget() == anchor4.getTarget()) {
            anchor5.reset();
        }
        constraintAnchor.reset();
    }

    public void resetAnchors() {
        ConstraintWidget parent = getParent();
        if (parent != null && (parent instanceof ConstraintWidgetContainer) && ((ConstraintWidgetContainer) getParent()).handlesInternalConstraints()) {
            return;
        }
        int size = this.mAnchors.size();
        for (int i7 = 0; i7 < size; i7++) {
            this.mAnchors.get(i7).reset();
        }
    }

    public void resetFinalResolution() {
        this.resolvedHorizontal = false;
        this.resolvedVertical = false;
        this.horizontalSolvingPass = false;
        this.verticalSolvingPass = false;
        int size = this.mAnchors.size();
        for (int i7 = 0; i7 < size; i7++) {
            this.mAnchors.get(i7).resetFinalResolution();
        }
    }

    public void resetSolverVariables(Cache cache) {
        this.mLeft.resetSolverVariable(cache);
        this.mTop.resetSolverVariable(cache);
        this.mRight.resetSolverVariable(cache);
        this.mBottom.resetSolverVariable(cache);
        this.mBaseline.resetSolverVariable(cache);
        this.mCenter.resetSolverVariable(cache);
        this.mCenterX.resetSolverVariable(cache);
        this.mCenterY.resetSolverVariable(cache);
    }

    public void resetSolvingPassFlag() {
        this.horizontalSolvingPass = false;
        this.verticalSolvingPass = false;
    }

    public StringBuilder serialize(StringBuilder sb) {
        sb.append("{\n");
        serializeAnchor(sb, "left", this.mLeft);
        serializeAnchor(sb, "top", this.mTop);
        serializeAnchor(sb, "right", this.mRight);
        serializeAnchor(sb, "bottom", this.mBottom);
        serializeAnchor(sb, "baseline", this.mBaseline);
        serializeAnchor(sb, "centerX", this.mCenterX);
        serializeAnchor(sb, "centerY", this.mCenterY);
        serializeCircle(sb, this.mCenter, this.mCircleConstraintAngle);
        serializeSize(sb, "width", this.mWidth, this.mMinWidth, this.mMaxDimension[0], this.mWidthOverride, this.mMatchConstraintMinWidth, this.mMatchConstraintDefaultWidth, this.mMatchConstraintPercentWidth, this.mWeight[0]);
        serializeSize(sb, "height", this.mHeight, this.mMinHeight, this.mMaxDimension[1], this.mHeightOverride, this.mMatchConstraintMinHeight, this.mMatchConstraintDefaultHeight, this.mMatchConstraintPercentHeight, this.mWeight[1]);
        serializeDimensionRatio(sb, "dimensionRatio", this.mDimensionRatio, this.mDimensionRatioSide);
        serializeAttribute(sb, "horizontalBias", this.mHorizontalBiasPercent, DEFAULT_BIAS);
        serializeAttribute(sb, "verticalBias", this.mVerticalBiasPercent, DEFAULT_BIAS);
        sb.append("}\n");
        return sb;
    }

    public void setBaselineDistance(int i7) {
        this.mBaselineDistance = i7;
        this.hasBaseline = i7 > 0;
    }

    public void setCompanionWidget(Object obj) {
        this.mCompanionWidget = obj;
    }

    public void setContainerItemSkip(int i7) {
        if (i7 >= 0) {
            this.mContainerItemSkip = i7;
        } else {
            this.mContainerItemSkip = 0;
        }
    }

    public void setDebugName(String str) {
        this.mDebugName = str;
    }

    public void setDebugSolverName(LinearSystem linearSystem, String str) {
        this.mDebugName = str;
        SolverVariable solverVariableCreateObjectVariable = linearSystem.createObjectVariable(this.mLeft);
        SolverVariable solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(this.mTop);
        SolverVariable solverVariableCreateObjectVariable3 = linearSystem.createObjectVariable(this.mRight);
        SolverVariable solverVariableCreateObjectVariable4 = linearSystem.createObjectVariable(this.mBottom);
        solverVariableCreateObjectVariable.setName(str + ".left");
        solverVariableCreateObjectVariable2.setName(str + ".top");
        solverVariableCreateObjectVariable3.setName(str + ".right");
        solverVariableCreateObjectVariable4.setName(str + ".bottom");
        linearSystem.createObjectVariable(this.mBaseline).setName(str + ".baseline");
    }

    public void setDimension(int i7, int i8) {
        this.mWidth = i7;
        int i9 = this.mMinWidth;
        if (i7 < i9) {
            this.mWidth = i9;
        }
        this.mHeight = i8;
        int i10 = this.mMinHeight;
        if (i8 < i10) {
            this.mHeight = i10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0086 A[PHI: r0
  0x0086: PHI (r0v2 int) = (r0v1 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int) binds: [B:46:0x0086, B:36:0x007f, B:24:0x0051, B:26:0x0057, B:28:0x0063, B:30:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0086 -> B:40:0x0087). Please report as a decompilation issue!!! */
    public void setDimensionRatio(String str) {
        float fAbs;
        int i7 = 0;
        if (str == null || str.length() == 0) {
            this.mDimensionRatio = 0.0f;
            return;
        }
        int length = str.length();
        int iIndexOf = str.indexOf(44);
        int i8 = 0;
        int i9 = -1;
        if (iIndexOf > 0 && iIndexOf < length - 1) {
            String strSubstring = str.substring(0, iIndexOf);
            if (!strSubstring.equalsIgnoreCase(ExifInterface.LONGITUDE_WEST)) {
                i8 = strSubstring.equalsIgnoreCase("H") ? 1 : -1;
            }
            i9 = i8;
            i8 = iIndexOf + 1;
        }
        int iIndexOf2 = str.indexOf(58);
        try {
            if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                String strSubstring2 = str.substring(i8);
                if (strSubstring2.length() > 0) {
                    fAbs = Float.parseFloat(strSubstring2);
                } else {
                    fAbs = i7;
                }
            } else {
                String strSubstring3 = str.substring(i8, iIndexOf2);
                String strSubstring4 = str.substring(iIndexOf2 + 1);
                if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                    fAbs = i7;
                } else {
                    float f7 = Float.parseFloat(strSubstring3);
                    float f8 = Float.parseFloat(strSubstring4);
                    if (f7 <= 0.0f || f8 <= 0.0f) {
                        fAbs = i7;
                    } else {
                        fAbs = i9 == 1 ? Math.abs(f8 / f7) : Math.abs(f7 / f8);
                    }
                }
            }
        } catch (NumberFormatException unused) {
        }
        i7 = (fAbs > i7 ? 1 : (fAbs == i7 ? 0 : -1));
        if (i7 > 0) {
            this.mDimensionRatio = fAbs;
            this.mDimensionRatioSide = i9;
        }
    }

    public void setFinalBaseline(int i7) {
        if (this.hasBaseline) {
            int i8 = i7 - this.mBaselineDistance;
            int i9 = this.mHeight + i8;
            this.mY = i8;
            this.mTop.setFinalValue(i8);
            this.mBottom.setFinalValue(i9);
            this.mBaseline.setFinalValue(i7);
            this.resolvedVertical = true;
        }
    }

    public void setFinalFrame(int i7, int i8, int i9, int i10, int i11, int i12) {
        setFrame(i7, i8, i9, i10);
        setBaselineDistance(i11);
        if (i12 == 0) {
            this.resolvedHorizontal = true;
            this.resolvedVertical = false;
        } else if (i12 == 1) {
            this.resolvedHorizontal = false;
            this.resolvedVertical = true;
        } else if (i12 == 2) {
            this.resolvedHorizontal = true;
            this.resolvedVertical = true;
        } else {
            this.resolvedHorizontal = false;
            this.resolvedVertical = false;
        }
    }

    public void setFinalHorizontal(int i7, int i8) {
        if (this.resolvedHorizontal) {
            return;
        }
        this.mLeft.setFinalValue(i7);
        this.mRight.setFinalValue(i8);
        this.mX = i7;
        this.mWidth = i8 - i7;
        this.resolvedHorizontal = true;
    }

    public void setFinalLeft(int i7) {
        this.mLeft.setFinalValue(i7);
        this.mX = i7;
    }

    public void setFinalTop(int i7) {
        this.mTop.setFinalValue(i7);
        this.mY = i7;
    }

    public void setFinalVertical(int i7, int i8) {
        if (this.resolvedVertical) {
            return;
        }
        this.mTop.setFinalValue(i7);
        this.mBottom.setFinalValue(i8);
        this.mY = i7;
        this.mHeight = i8 - i7;
        if (this.hasBaseline) {
            this.mBaseline.setFinalValue(i7 + this.mBaselineDistance);
        }
        this.resolvedVertical = true;
    }

    public void setFrame(int i7, int i8, int i9, int i10) {
        int i11;
        int i12;
        int i13 = i9 - i7;
        int i14 = i10 - i8;
        this.mX = i7;
        this.mY = i8;
        if (this.mVisibility == 8) {
            this.mWidth = 0;
            this.mHeight = 0;
            return;
        }
        DimensionBehaviour[] dimensionBehaviourArr = this.mListDimensionBehaviors;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.FIXED;
        if (dimensionBehaviour == dimensionBehaviour2 && i13 < (i12 = this.mWidth)) {
            i13 = i12;
        }
        if (dimensionBehaviourArr[1] == dimensionBehaviour2 && i14 < (i11 = this.mHeight)) {
            i14 = i11;
        }
        this.mWidth = i13;
        this.mHeight = i14;
        int i15 = this.mMinHeight;
        if (i14 < i15) {
            this.mHeight = i15;
        }
        int i16 = this.mMinWidth;
        if (i13 < i16) {
            this.mWidth = i16;
        }
        int i17 = this.mMatchConstraintMaxWidth;
        if (i17 > 0 && dimensionBehaviour == DimensionBehaviour.MATCH_CONSTRAINT) {
            this.mWidth = Math.min(this.mWidth, i17);
        }
        int i18 = this.mMatchConstraintMaxHeight;
        if (i18 > 0 && this.mListDimensionBehaviors[1] == DimensionBehaviour.MATCH_CONSTRAINT) {
            this.mHeight = Math.min(this.mHeight, i18);
        }
        int i19 = this.mWidth;
        if (i13 != i19) {
            this.mWidthOverride = i19;
        }
        int i20 = this.mHeight;
        if (i14 != i20) {
            this.mHeightOverride = i20;
        }
    }

    public void setGoneMargin(ConstraintAnchor.Type type, int i7) {
        int i8 = AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[type.ordinal()];
        if (i8 == 1) {
            this.mLeft.mGoneMargin = i7;
            return;
        }
        if (i8 == 2) {
            this.mTop.mGoneMargin = i7;
            return;
        }
        if (i8 == 3) {
            this.mRight.mGoneMargin = i7;
        } else if (i8 == 4) {
            this.mBottom.mGoneMargin = i7;
        } else {
            if (i8 != 5) {
                return;
            }
            this.mBaseline.mGoneMargin = i7;
        }
    }

    public void setHasBaseline(boolean z6) {
        this.hasBaseline = z6;
    }

    public void setHeight(int i7) {
        this.mHeight = i7;
        int i8 = this.mMinHeight;
        if (i7 < i8) {
            this.mHeight = i8;
        }
    }

    public void setHeightWrapContent(boolean z6) {
        this.mIsHeightWrapContent = z6;
    }

    public void setHorizontalBiasPercent(float f7) {
        this.mHorizontalBiasPercent = f7;
    }

    public void setHorizontalChainStyle(int i7) {
        this.mHorizontalChainStyle = i7;
    }

    public void setHorizontalDimension(int i7, int i8) {
        this.mX = i7;
        int i9 = i8 - i7;
        this.mWidth = i9;
        int i10 = this.mMinWidth;
        if (i9 < i10) {
            this.mWidth = i10;
        }
    }

    public void setHorizontalDimensionBehaviour(DimensionBehaviour dimensionBehaviour) {
        this.mListDimensionBehaviors[0] = dimensionBehaviour;
    }

    public void setHorizontalMatchStyle(int i7, int i8, int i9, float f7) {
        this.mMatchConstraintDefaultWidth = i7;
        this.mMatchConstraintMinWidth = i8;
        if (i9 == Integer.MAX_VALUE) {
            i9 = 0;
        }
        this.mMatchConstraintMaxWidth = i9;
        this.mMatchConstraintPercentWidth = f7;
        if (f7 <= 0.0f || f7 >= 1.0f || i7 != 0) {
            return;
        }
        this.mMatchConstraintDefaultWidth = 2;
    }

    public void setHorizontalWeight(float f7) {
        this.mWeight[0] = f7;
    }

    protected void setInBarrier(int i7, boolean z6) {
        this.mIsInBarrier[i7] = z6;
    }

    public void setInPlaceholder(boolean z6) {
        this.inPlaceholder = z6;
    }

    public void setInVirtualLayout(boolean z6) {
        this.mInVirtualLayout = z6;
    }

    public void setLastMeasureSpec(int i7, int i8) {
        this.mLastHorizontalMeasureSpec = i7;
        this.mLastVerticalMeasureSpec = i8;
        setMeasureRequested(false);
    }

    public void setLength(int i7, int i8) {
        if (i8 == 0) {
            setWidth(i7);
        } else if (i8 == 1) {
            setHeight(i7);
        }
    }

    public void setMaxHeight(int i7) {
        this.mMaxDimension[1] = i7;
    }

    public void setMaxWidth(int i7) {
        this.mMaxDimension[0] = i7;
    }

    public void setMeasureRequested(boolean z6) {
        this.mMeasureRequested = z6;
    }

    public void setMinHeight(int i7) {
        if (i7 < 0) {
            this.mMinHeight = 0;
        } else {
            this.mMinHeight = i7;
        }
    }

    public void setMinWidth(int i7) {
        if (i7 < 0) {
            this.mMinWidth = 0;
        } else {
            this.mMinWidth = i7;
        }
    }

    public void setOffset(int i7, int i8) {
        this.mOffsetX = i7;
        this.mOffsetY = i8;
    }

    public void setOrigin(int i7, int i8) {
        this.mX = i7;
        this.mY = i8;
    }

    public void setParent(ConstraintWidget constraintWidget) {
        this.mParent = constraintWidget;
    }

    void setRelativePositioning(int i7, int i8) {
        if (i8 == 0) {
            this.mRelX = i7;
        } else if (i8 == 1) {
            this.mRelY = i7;
        }
    }

    public void setType(String str) {
        this.mType = str;
    }

    public void setVerticalBiasPercent(float f7) {
        this.mVerticalBiasPercent = f7;
    }

    public void setVerticalChainStyle(int i7) {
        this.mVerticalChainStyle = i7;
    }

    public void setVerticalDimension(int i7, int i8) {
        this.mY = i7;
        int i9 = i8 - i7;
        this.mHeight = i9;
        int i10 = this.mMinHeight;
        if (i9 < i10) {
            this.mHeight = i10;
        }
    }

    public void setVerticalDimensionBehaviour(DimensionBehaviour dimensionBehaviour) {
        this.mListDimensionBehaviors[1] = dimensionBehaviour;
    }

    public void setVerticalMatchStyle(int i7, int i8, int i9, float f7) {
        this.mMatchConstraintDefaultHeight = i7;
        this.mMatchConstraintMinHeight = i8;
        if (i9 == Integer.MAX_VALUE) {
            i9 = 0;
        }
        this.mMatchConstraintMaxHeight = i9;
        this.mMatchConstraintPercentHeight = f7;
        if (f7 <= 0.0f || f7 >= 1.0f || i7 != 0) {
            return;
        }
        this.mMatchConstraintDefaultHeight = 2;
    }

    public void setVerticalWeight(float f7) {
        this.mWeight[1] = f7;
    }

    public void setVisibility(int i7) {
        this.mVisibility = i7;
    }

    public void setWidth(int i7) {
        this.mWidth = i7;
        int i8 = this.mMinWidth;
        if (i7 < i8) {
            this.mWidth = i8;
        }
    }

    public void setWidthWrapContent(boolean z6) {
        this.mIsWidthWrapContent = z6;
    }

    public void setWrapBehaviorInParent(int i7) {
        if (i7 < 0 || i7 > 3) {
            return;
        }
        this.mWrapBehaviorInParent = i7;
    }

    public void setX(int i7) {
        this.mX = i7;
    }

    public void setY(int i7) {
        this.mY = i7;
    }

    public void setupDimensionRatio(boolean z6, boolean z7, boolean z8, boolean z9) {
        if (this.mResolvedDimensionRatioSide == -1) {
            if (z8 && !z9) {
                this.mResolvedDimensionRatioSide = 0;
            } else if (!z8 && z9) {
                this.mResolvedDimensionRatioSide = 1;
                if (this.mDimensionRatioSide == -1) {
                    this.mResolvedDimensionRatio = 1.0f / this.mResolvedDimensionRatio;
                }
            }
        }
        if (this.mResolvedDimensionRatioSide == 0 && (!this.mTop.isConnected() || !this.mBottom.isConnected())) {
            this.mResolvedDimensionRatioSide = 1;
        } else if (this.mResolvedDimensionRatioSide == 1 && (!this.mLeft.isConnected() || !this.mRight.isConnected())) {
            this.mResolvedDimensionRatioSide = 0;
        }
        if (this.mResolvedDimensionRatioSide == -1 && (!this.mTop.isConnected() || !this.mBottom.isConnected() || !this.mLeft.isConnected() || !this.mRight.isConnected())) {
            if (this.mTop.isConnected() && this.mBottom.isConnected()) {
                this.mResolvedDimensionRatioSide = 0;
            } else if (this.mLeft.isConnected() && this.mRight.isConnected()) {
                this.mResolvedDimensionRatio = 1.0f / this.mResolvedDimensionRatio;
                this.mResolvedDimensionRatioSide = 1;
            }
        }
        if (this.mResolvedDimensionRatioSide == -1) {
            int i7 = this.mMatchConstraintMinWidth;
            if (i7 > 0 && this.mMatchConstraintMinHeight == 0) {
                this.mResolvedDimensionRatioSide = 0;
            } else {
                if (i7 != 0 || this.mMatchConstraintMinHeight <= 0) {
                    return;
                }
                this.mResolvedDimensionRatio = 1.0f / this.mResolvedDimensionRatio;
                this.mResolvedDimensionRatioSide = 1;
            }
        }
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (this.mType != null) {
            str = "type: " + this.mType + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        } else {
            str = "";
        }
        sb.append(str);
        if (this.mDebugName != null) {
            str2 = "id: " + this.mDebugName + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        }
        sb.append(str2);
        sb.append("(");
        sb.append(this.mX);
        sb.append(SearchAddress.SEPARATOR);
        sb.append(this.mY);
        sb.append(") - (");
        sb.append(this.mWidth);
        sb.append(" x ");
        sb.append(this.mHeight);
        sb.append(")");
        return sb.toString();
    }

    public void updateFromRuns(boolean z6, boolean z7) {
        int i7;
        int i8;
        boolean zIsResolved = z6 & this.horizontalRun.isResolved();
        boolean zIsResolved2 = z7 & this.verticalRun.isResolved();
        HorizontalWidgetRun horizontalWidgetRun = this.horizontalRun;
        int i9 = horizontalWidgetRun.start.value;
        VerticalWidgetRun verticalWidgetRun = this.verticalRun;
        int i10 = verticalWidgetRun.start.value;
        int i11 = horizontalWidgetRun.end.value;
        int i12 = verticalWidgetRun.end.value;
        int i13 = i12 - i10;
        if (i11 - i9 < 0 || i13 < 0 || i9 == Integer.MIN_VALUE || i9 == Integer.MAX_VALUE || i10 == Integer.MIN_VALUE || i10 == Integer.MAX_VALUE || i11 == Integer.MIN_VALUE || i11 == Integer.MAX_VALUE || i12 == Integer.MIN_VALUE || i12 == Integer.MAX_VALUE) {
            i11 = 0;
            i9 = 0;
            i12 = 0;
            i10 = 0;
        }
        int i14 = i11 - i9;
        int i15 = i12 - i10;
        if (zIsResolved) {
            this.mX = i9;
        }
        if (zIsResolved2) {
            this.mY = i10;
        }
        if (this.mVisibility == 8) {
            this.mWidth = 0;
            this.mHeight = 0;
            return;
        }
        if (zIsResolved) {
            if (this.mListDimensionBehaviors[0] == DimensionBehaviour.FIXED && i14 < (i8 = this.mWidth)) {
                i14 = i8;
            }
            this.mWidth = i14;
            int i16 = this.mMinWidth;
            if (i14 < i16) {
                this.mWidth = i16;
            }
        }
        if (zIsResolved2) {
            if (this.mListDimensionBehaviors[1] == DimensionBehaviour.FIXED && i15 < (i7 = this.mHeight)) {
                i15 = i7;
            }
            this.mHeight = i15;
            int i17 = this.mMinHeight;
            if (i15 < i17) {
                this.mHeight = i17;
            }
        }
    }

    public void updateFromSolver(LinearSystem linearSystem, boolean z6) {
        VerticalWidgetRun verticalWidgetRun;
        HorizontalWidgetRun horizontalWidgetRun;
        int objectVariableValue = linearSystem.getObjectVariableValue(this.mLeft);
        int objectVariableValue2 = linearSystem.getObjectVariableValue(this.mTop);
        int objectVariableValue3 = linearSystem.getObjectVariableValue(this.mRight);
        int objectVariableValue4 = linearSystem.getObjectVariableValue(this.mBottom);
        if (z6 && (horizontalWidgetRun = this.horizontalRun) != null) {
            DependencyNode dependencyNode = horizontalWidgetRun.start;
            if (dependencyNode.resolved) {
                DependencyNode dependencyNode2 = horizontalWidgetRun.end;
                if (dependencyNode2.resolved) {
                    objectVariableValue = dependencyNode.value;
                    objectVariableValue3 = dependencyNode2.value;
                }
            }
        }
        if (z6 && (verticalWidgetRun = this.verticalRun) != null) {
            DependencyNode dependencyNode3 = verticalWidgetRun.start;
            if (dependencyNode3.resolved) {
                DependencyNode dependencyNode4 = verticalWidgetRun.end;
                if (dependencyNode4.resolved) {
                    objectVariableValue2 = dependencyNode3.value;
                    objectVariableValue4 = dependencyNode4.value;
                }
            }
        }
        int i7 = objectVariableValue4 - objectVariableValue2;
        if (objectVariableValue3 - objectVariableValue < 0 || i7 < 0 || objectVariableValue == Integer.MIN_VALUE || objectVariableValue == Integer.MAX_VALUE || objectVariableValue2 == Integer.MIN_VALUE || objectVariableValue2 == Integer.MAX_VALUE || objectVariableValue3 == Integer.MIN_VALUE || objectVariableValue3 == Integer.MAX_VALUE || objectVariableValue4 == Integer.MIN_VALUE || objectVariableValue4 == Integer.MAX_VALUE) {
            objectVariableValue = 0;
            objectVariableValue4 = 0;
            objectVariableValue2 = 0;
            objectVariableValue3 = 0;
        }
        setFrame(objectVariableValue, objectVariableValue2, objectVariableValue3, objectVariableValue4);
    }

    public void connect(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2) {
        connect(type, constraintWidget, type2, 0);
    }

    public void connect(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i7) {
        ConstraintAnchor.Type type3;
        ConstraintAnchor.Type type4;
        boolean z6;
        ConstraintAnchor.Type type5 = ConstraintAnchor.Type.CENTER;
        if (type == type5) {
            if (type2 == type5) {
                ConstraintAnchor.Type type6 = ConstraintAnchor.Type.LEFT;
                ConstraintAnchor anchor = getAnchor(type6);
                ConstraintAnchor.Type type7 = ConstraintAnchor.Type.RIGHT;
                ConstraintAnchor anchor2 = getAnchor(type7);
                ConstraintAnchor.Type type8 = ConstraintAnchor.Type.TOP;
                ConstraintAnchor anchor3 = getAnchor(type8);
                ConstraintAnchor.Type type9 = ConstraintAnchor.Type.BOTTOM;
                ConstraintAnchor anchor4 = getAnchor(type9);
                boolean z7 = true;
                if ((anchor == null || !anchor.isConnected()) && (anchor2 == null || !anchor2.isConnected())) {
                    connect(type6, constraintWidget, type6, 0);
                    connect(type7, constraintWidget, type7, 0);
                    z6 = true;
                } else {
                    z6 = false;
                }
                if ((anchor3 == null || !anchor3.isConnected()) && (anchor4 == null || !anchor4.isConnected())) {
                    connect(type8, constraintWidget, type8, 0);
                    connect(type9, constraintWidget, type9, 0);
                } else {
                    z7 = false;
                }
                if (z6 && z7) {
                    getAnchor(type5).connect(constraintWidget.getAnchor(type5), 0);
                    return;
                }
                if (z6) {
                    ConstraintAnchor.Type type10 = ConstraintAnchor.Type.CENTER_X;
                    getAnchor(type10).connect(constraintWidget.getAnchor(type10), 0);
                    return;
                } else {
                    if (z7) {
                        ConstraintAnchor.Type type11 = ConstraintAnchor.Type.CENTER_Y;
                        getAnchor(type11).connect(constraintWidget.getAnchor(type11), 0);
                        return;
                    }
                    return;
                }
            }
            ConstraintAnchor.Type type12 = ConstraintAnchor.Type.LEFT;
            if (type2 != type12 && type2 != ConstraintAnchor.Type.RIGHT) {
                ConstraintAnchor.Type type13 = ConstraintAnchor.Type.TOP;
                if (type2 == type13 || type2 == ConstraintAnchor.Type.BOTTOM) {
                    connect(type13, constraintWidget, type2, 0);
                    connect(ConstraintAnchor.Type.BOTTOM, constraintWidget, type2, 0);
                    getAnchor(type5).connect(constraintWidget.getAnchor(type2), 0);
                    return;
                }
                return;
            }
            connect(type12, constraintWidget, type2, 0);
            connect(ConstraintAnchor.Type.RIGHT, constraintWidget, type2, 0);
            getAnchor(type5).connect(constraintWidget.getAnchor(type2), 0);
            return;
        }
        ConstraintAnchor.Type type14 = ConstraintAnchor.Type.CENTER_X;
        if (type == type14 && (type2 == (type4 = ConstraintAnchor.Type.LEFT) || type2 == ConstraintAnchor.Type.RIGHT)) {
            ConstraintAnchor anchor5 = getAnchor(type4);
            ConstraintAnchor anchor6 = constraintWidget.getAnchor(type2);
            ConstraintAnchor anchor7 = getAnchor(ConstraintAnchor.Type.RIGHT);
            anchor5.connect(anchor6, 0);
            anchor7.connect(anchor6, 0);
            getAnchor(type14).connect(anchor6, 0);
            return;
        }
        ConstraintAnchor.Type type15 = ConstraintAnchor.Type.CENTER_Y;
        if (type == type15 && (type2 == (type3 = ConstraintAnchor.Type.TOP) || type2 == ConstraintAnchor.Type.BOTTOM)) {
            ConstraintAnchor anchor8 = constraintWidget.getAnchor(type2);
            getAnchor(type3).connect(anchor8, 0);
            getAnchor(ConstraintAnchor.Type.BOTTOM).connect(anchor8, 0);
            getAnchor(type15).connect(anchor8, 0);
            return;
        }
        if (type == type14 && type2 == type14) {
            ConstraintAnchor.Type type16 = ConstraintAnchor.Type.LEFT;
            getAnchor(type16).connect(constraintWidget.getAnchor(type16), 0);
            ConstraintAnchor.Type type17 = ConstraintAnchor.Type.RIGHT;
            getAnchor(type17).connect(constraintWidget.getAnchor(type17), 0);
            getAnchor(type14).connect(constraintWidget.getAnchor(type2), 0);
            return;
        }
        if (type == type15 && type2 == type15) {
            ConstraintAnchor.Type type18 = ConstraintAnchor.Type.TOP;
            getAnchor(type18).connect(constraintWidget.getAnchor(type18), 0);
            ConstraintAnchor.Type type19 = ConstraintAnchor.Type.BOTTOM;
            getAnchor(type19).connect(constraintWidget.getAnchor(type19), 0);
            getAnchor(type15).connect(constraintWidget.getAnchor(type2), 0);
            return;
        }
        ConstraintAnchor anchor9 = getAnchor(type);
        ConstraintAnchor anchor10 = constraintWidget.getAnchor(type2);
        if (anchor9.isValidConnection(anchor10)) {
            ConstraintAnchor.Type type20 = ConstraintAnchor.Type.BASELINE;
            if (type == type20) {
                ConstraintAnchor anchor11 = getAnchor(ConstraintAnchor.Type.TOP);
                ConstraintAnchor anchor12 = getAnchor(ConstraintAnchor.Type.BOTTOM);
                if (anchor11 != null) {
                    anchor11.reset();
                }
                if (anchor12 != null) {
                    anchor12.reset();
                }
            } else if (type != ConstraintAnchor.Type.TOP && type != ConstraintAnchor.Type.BOTTOM) {
                if (type == ConstraintAnchor.Type.LEFT || type == ConstraintAnchor.Type.RIGHT) {
                    ConstraintAnchor anchor13 = getAnchor(type5);
                    if (anchor13.getTarget() != anchor10) {
                        anchor13.reset();
                    }
                    ConstraintAnchor opposite = getAnchor(type).getOpposite();
                    ConstraintAnchor anchor14 = getAnchor(type14);
                    if (anchor14.isConnected()) {
                        opposite.reset();
                        anchor14.reset();
                    }
                }
            } else {
                ConstraintAnchor anchor15 = getAnchor(type20);
                if (anchor15 != null) {
                    anchor15.reset();
                }
                ConstraintAnchor anchor16 = getAnchor(type5);
                if (anchor16.getTarget() != anchor10) {
                    anchor16.reset();
                }
                ConstraintAnchor opposite2 = getAnchor(type).getOpposite();
                ConstraintAnchor anchor17 = getAnchor(type15);
                if (anchor17.isConnected()) {
                    opposite2.reset();
                    anchor17.reset();
                }
            }
            anchor9.connect(anchor10, i7);
        }
    }

    private void serializeAttribute(StringBuilder sb, String str, int i7, int i8) {
        if (i7 == i8) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(i7);
        sb.append(",\n");
    }

    public void setDimensionRatio(float f7, int i7) {
        this.mDimensionRatio = f7;
        this.mDimensionRatioSide = i7;
    }

    public void setFrame(int i7, int i8, int i9) {
        if (i9 == 0) {
            setHorizontalDimension(i7, i8);
        } else if (i9 == 1) {
            setVerticalDimension(i7, i8);
        }
    }

    private void getSceneString(StringBuilder sb, String str, int i7, int i8, int i9, int i10, int i11, int i12, float f7, float f8) {
        sb.append(str);
        sb.append(" :  {\n");
        serializeAttribute(sb, "      size", i7, 0);
        serializeAttribute(sb, "      min", i8, 0);
        serializeAttribute(sb, "      max", i9, Integer.MAX_VALUE);
        serializeAttribute(sb, "      matchMin", i11, 0);
        serializeAttribute(sb, "      matchDef", i12, 0);
        serializeAttribute(sb, "      matchPercent", f7, 1.0f);
        sb.append("    },\n");
    }

    private void getSceneString(StringBuilder sb, String str, ConstraintAnchor constraintAnchor) {
        if (constraintAnchor.mTarget == null) {
            return;
        }
        sb.append("    ");
        sb.append(str);
        sb.append(" : [ '");
        sb.append(constraintAnchor.mTarget);
        sb.append("'");
        if (constraintAnchor.mGoneMargin != Integer.MIN_VALUE || constraintAnchor.mMargin != 0) {
            sb.append(",");
            sb.append(constraintAnchor.mMargin);
            if (constraintAnchor.mGoneMargin != Integer.MIN_VALUE) {
                sb.append(",");
                sb.append(constraintAnchor.mGoneMargin);
                sb.append(",");
            }
        }
        sb.append(" ] ,\n");
    }

    public ConstraintWidget(String str) {
        this.measured = false;
        this.run = new WidgetRun[2];
        this.horizontalRun = null;
        this.verticalRun = null;
        this.isTerminalWidget = new boolean[]{true, true};
        this.mResolvedHasRatio = false;
        this.mMeasureRequested = true;
        this.OPTIMIZE_WRAP = false;
        this.OPTIMIZE_WRAP_ON_RESOLVED = true;
        this.mWidthOverride = -1;
        this.mHeightOverride = -1;
        this.frame = new WidgetFrame(this);
        this.resolvedHorizontal = false;
        this.resolvedVertical = false;
        this.horizontalSolvingPass = false;
        this.verticalSolvingPass = false;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        this.mWrapBehaviorInParent = 0;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mResolvedMatchConstraintDefault = new int[2];
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMaxWidth = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintMinHeight = 0;
        this.mMatchConstraintMaxHeight = 0;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.mResolvedDimensionRatioSide = -1;
        this.mResolvedDimensionRatio = 1.0f;
        this.mMaxDimension = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.mCircleConstraintAngle = 0.0f;
        this.hasBaseline = false;
        this.mInVirtualLayout = false;
        this.mLastHorizontalMeasureSpec = 0;
        this.mLastVerticalMeasureSpec = 0;
        this.mLeft = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.mTop = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.mRight = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.mBottom = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.mBaseline = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.mCenterX = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.mCenterY = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.mCenter = constraintAnchor;
        this.mListAnchors = new ConstraintAnchor[]{this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, constraintAnchor};
        this.mAnchors = new ArrayList<>();
        this.mIsInBarrier = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.mListDimensionBehaviors = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.mParent = null;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mDimensionRatio = 0.0f;
        this.mDimensionRatioSide = -1;
        this.mX = 0;
        this.mY = 0;
        this.mRelX = 0;
        this.mRelY = 0;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mBaselineDistance = 0;
        float f7 = DEFAULT_BIAS;
        this.mHorizontalBiasPercent = f7;
        this.mVerticalBiasPercent = f7;
        this.mContainerItemSkip = 0;
        this.mVisibility = 0;
        this.mDebugName = null;
        this.mType = null;
        this.mGroupsToSolver = false;
        this.mHorizontalChainStyle = 0;
        this.mVerticalChainStyle = 0;
        this.mWeight = new float[]{-1.0f, -1.0f};
        this.mListNextMatchConstraintsWidget = new ConstraintWidget[]{null, null};
        this.mNextChainWidget = new ConstraintWidget[]{null, null};
        this.mHorizontalNextWidget = null;
        this.mVerticalNextWidget = null;
        this.horizontalGroup = -1;
        this.verticalGroup = -1;
        addAnchors();
        setDebugName(str);
    }

    public ConstraintWidget(int i7, int i8, int i9, int i10) {
        this.measured = false;
        this.run = new WidgetRun[2];
        this.horizontalRun = null;
        this.verticalRun = null;
        this.isTerminalWidget = new boolean[]{true, true};
        this.mResolvedHasRatio = false;
        this.mMeasureRequested = true;
        this.OPTIMIZE_WRAP = false;
        this.OPTIMIZE_WRAP_ON_RESOLVED = true;
        this.mWidthOverride = -1;
        this.mHeightOverride = -1;
        this.frame = new WidgetFrame(this);
        this.resolvedHorizontal = false;
        this.resolvedVertical = false;
        this.horizontalSolvingPass = false;
        this.verticalSolvingPass = false;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        this.mWrapBehaviorInParent = 0;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mResolvedMatchConstraintDefault = new int[2];
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMaxWidth = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintMinHeight = 0;
        this.mMatchConstraintMaxHeight = 0;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.mResolvedDimensionRatioSide = -1;
        this.mResolvedDimensionRatio = 1.0f;
        this.mMaxDimension = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.mCircleConstraintAngle = 0.0f;
        this.hasBaseline = false;
        this.mInVirtualLayout = false;
        this.mLastHorizontalMeasureSpec = 0;
        this.mLastVerticalMeasureSpec = 0;
        this.mLeft = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.mTop = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.mRight = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.mBottom = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.mBaseline = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.mCenterX = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.mCenterY = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.mCenter = constraintAnchor;
        this.mListAnchors = new ConstraintAnchor[]{this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, constraintAnchor};
        this.mAnchors = new ArrayList<>();
        this.mIsInBarrier = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.mListDimensionBehaviors = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.mParent = null;
        this.mDimensionRatio = 0.0f;
        this.mDimensionRatioSide = -1;
        this.mRelX = 0;
        this.mRelY = 0;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mBaselineDistance = 0;
        float f7 = DEFAULT_BIAS;
        this.mHorizontalBiasPercent = f7;
        this.mVerticalBiasPercent = f7;
        this.mContainerItemSkip = 0;
        this.mVisibility = 0;
        this.mDebugName = null;
        this.mType = null;
        this.mGroupsToSolver = false;
        this.mHorizontalChainStyle = 0;
        this.mVerticalChainStyle = 0;
        this.mWeight = new float[]{-1.0f, -1.0f};
        this.mListNextMatchConstraintsWidget = new ConstraintWidget[]{null, null};
        this.mNextChainWidget = new ConstraintWidget[]{null, null};
        this.mHorizontalNextWidget = null;
        this.mVerticalNextWidget = null;
        this.horizontalGroup = -1;
        this.verticalGroup = -1;
        this.mX = i7;
        this.mY = i8;
        this.mWidth = i9;
        this.mHeight = i10;
        addAnchors();
    }

    public ConstraintWidget(String str, int i7, int i8, int i9, int i10) {
        this(i7, i8, i9, i10);
        setDebugName(str);
    }

    public ConstraintWidget(int i7, int i8) {
        this(0, 0, i7, i8);
    }

    public ConstraintWidget(String str, int i7, int i8) {
        this(i7, i8);
        setDebugName(str);
    }
}
