package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.ArrayRow;
import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.SolverVariable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class Chain {
    private static final boolean DEBUG = false;
    public static final boolean USE_CHAIN_OPTIMIZATION = false;

    public static void applyChainConstraints(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, ArrayList<ConstraintWidget> arrayList, int i7) {
        int i8;
        ChainHead[] chainHeadArr;
        int i9;
        if (i7 == 0) {
            i8 = constraintWidgetContainer.mHorizontalChainsSize;
            chainHeadArr = constraintWidgetContainer.mHorizontalChainsArray;
            i9 = 0;
        } else {
            i8 = constraintWidgetContainer.mVerticalChainsSize;
            chainHeadArr = constraintWidgetContainer.mVerticalChainsArray;
            i9 = 2;
        }
        for (int i10 = 0; i10 < i8; i10++) {
            ChainHead chainHead = chainHeadArr[i10];
            chainHead.define();
            if (arrayList == null || arrayList.contains(chainHead.mFirst)) {
                applyChainConstraints(constraintWidgetContainer, linearSystem, i7, i9, chainHead);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x016d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0173  */
    /* JADX WARN: Code duplicated, block: B:104:0x0194  */
    /* JADX WARN: Code duplicated, block: B:16:0x0033 A[PHI: r8 r16
  0x0033: PHI (r8v39 boolean) = (r8v1 boolean), (r8v41 boolean) binds: [B:26:0x004b, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x0033: PHI (r16v6 boolean) = (r16v1 boolean), (r16v8 boolean) binds: [B:26:0x004b, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[PHI: r8 r16
  0x0035: PHI (r8v3 boolean) = (r8v1 boolean), (r8v41 boolean) binds: [B:26:0x004b, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
  0x0035: PHI (r16v3 boolean) = (r16v1 boolean), (r16v8 boolean) binds: [B:26:0x004b, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:202:0x034e  */
    /* JADX WARN: Code duplicated, block: B:222:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:323:0x03a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x016a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r38v0, types: [androidx.constraintlayout.core.LinearSystem] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28, types: [androidx.constraintlayout.core.SolverVariable] */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v43 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [androidx.constraintlayout.core.widgets.ConstraintWidget] */
    static void applyChainConstraints(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, int i7, int i8, ChainHead chainHead) {
        boolean z6;
        boolean z7;
        boolean z8;
        int i9;
        ConstraintAnchor constraintAnchor;
        SolverVariable solverVariable;
        SolverVariable solverVariable2;
        ConstraintAnchor constraintAnchor2;
        SolverVariable solverVariable3;
        float f7;
        int size;
        ConstraintAnchor constraintAnchor3;
        int i10;
        int i11 = i7;
        ConstraintWidget constraintWidget = chainHead.mFirst;
        ConstraintWidget constraintWidget2 = chainHead.mLast;
        ConstraintWidget constraintWidget3 = chainHead.mFirstVisibleWidget;
        ConstraintWidget constraintWidget4 = chainHead.mLastVisibleWidget;
        ConstraintWidget constraintWidget5 = chainHead.mHead;
        float f8 = chainHead.mTotalWeight;
        boolean z9 = constraintWidgetContainer.mListDimensionBehaviors[i11] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (i11 == 0) {
            int i12 = constraintWidget5.mHorizontalChainStyle;
            z6 = i12 == 0;
            z7 = i12 == 1;
            if (i12 == 2) {
                z8 = true;
            } else {
                z8 = false;
            }
        } else {
            int i13 = constraintWidget5.mVerticalChainStyle;
            z6 = i13 == 0;
            z7 = i13 == 1;
            if (i13 == 2) {
                z8 = true;
            } else {
                z8 = false;
            }
        }
        boolean z10 = z7;
        boolean z11 = false;
        boolean z12 = z6;
        ?? r8 = constraintWidget;
        while (true) {
            Object obj = null;
            if (z11) {
                break;
            }
            ConstraintAnchor constraintAnchor4 = r8.mListAnchors[i8];
            int i14 = z8 ? 1 : 4;
            int margin = constraintAnchor4.getMargin();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = r8.mListDimensionBehaviors[i11];
            float f9 = f8;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            boolean z13 = dimensionBehaviour == dimensionBehaviour2 && r8.mResolvedMatchConstraintDefault[i11] == 0;
            ConstraintAnchor constraintAnchor5 = constraintAnchor4.mTarget;
            if (constraintAnchor5 != null && r8 != constraintWidget) {
                margin += constraintAnchor5.getMargin();
            }
            int i15 = margin;
            if (z8 && r8 != constraintWidget && r8 != constraintWidget3) {
                i14 = 8;
            }
            ConstraintAnchor constraintAnchor6 = constraintAnchor4.mTarget;
            if (constraintAnchor6 != null) {
                if (r8 == constraintWidget3) {
                    linearSystem.addGreaterThan(constraintAnchor4.mSolverVariable, constraintAnchor6.mSolverVariable, i15, 6);
                } else {
                    linearSystem.addGreaterThan(constraintAnchor4.mSolverVariable, constraintAnchor6.mSolverVariable, i15, 8);
                }
                if (z13 && !z8) {
                    i14 = 5;
                }
                linearSystem.addEquality(constraintAnchor4.mSolverVariable, constraintAnchor4.mTarget.mSolverVariable, i15, (r8 == constraintWidget3 && z8 && r8.isInBarrier(i11)) ? 5 : i14);
            } else {
                constraintWidget = constraintWidget;
            }
            if (z9) {
                if (r8.getVisibility() == 8 || r8.mListDimensionBehaviors[i11] != dimensionBehaviour2) {
                    i10 = 0;
                } else {
                    ConstraintAnchor[] constraintAnchorArr = r8.mListAnchors;
                    i10 = 0;
                    linearSystem.addGreaterThan(constraintAnchorArr[i8 + 1].mSolverVariable, constraintAnchorArr[i8].mSolverVariable, 0, 5);
                }
                linearSystem.addGreaterThan(r8.mListAnchors[i8].mSolverVariable, constraintWidgetContainer.mListAnchors[i8].mSolverVariable, i10, 8);
            }
            ConstraintAnchor constraintAnchor7 = r8.mListAnchors[i8 + 1].mTarget;
            if (constraintAnchor7 != null) {
                ConstraintWidget constraintWidget6 = constraintAnchor7.mOwner;
                ConstraintAnchor constraintAnchor8 = constraintWidget6.mListAnchors[i8].mTarget;
                if (constraintAnchor8 != null && constraintAnchor8.mOwner == r8) {
                    obj = constraintWidget6;
                }
            }
            if (obj != null) {
                r8 = obj;
                z11 = z11;
            } else {
                z11 = true;
            }
            constraintWidget5 = constraintWidget5;
            f8 = f9;
            constraintWidget = constraintWidget;
            r8 = r8;
        }
        ConstraintWidget constraintWidget7 = constraintWidget5;
        float f10 = f8;
        ConstraintWidget constraintWidget8 = constraintWidget;
        if (constraintWidget4 != null) {
            int i16 = i8 + 1;
            if (constraintWidget2.mListAnchors[i16].mTarget != null) {
                ConstraintAnchor constraintAnchor9 = constraintWidget4.mListAnchors[i16];
                if (constraintWidget4.mListDimensionBehaviors[i11] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget4.mResolvedMatchConstraintDefault[i11] == 0 && !z8) {
                    ConstraintAnchor constraintAnchor10 = constraintAnchor9.mTarget;
                    if (constraintAnchor10.mOwner == constraintWidgetContainer) {
                        linearSystem.addEquality(constraintAnchor9.mSolverVariable, constraintAnchor10.mSolverVariable, -constraintAnchor9.getMargin(), 5);
                    } else if (z8) {
                        constraintAnchor3 = constraintAnchor9.mTarget;
                        if (constraintAnchor3.mOwner == constraintWidgetContainer) {
                            linearSystem.addEquality(constraintAnchor9.mSolverVariable, constraintAnchor3.mSolverVariable, -constraintAnchor9.getMargin(), 4);
                        }
                    }
                } else if (z8) {
                    constraintAnchor3 = constraintAnchor9.mTarget;
                    if (constraintAnchor3.mOwner == constraintWidgetContainer) {
                        linearSystem.addEquality(constraintAnchor9.mSolverVariable, constraintAnchor3.mSolverVariable, -constraintAnchor9.getMargin(), 4);
                    }
                }
                linearSystem.addLowerThan(constraintAnchor9.mSolverVariable, constraintWidget2.mListAnchors[i16].mTarget.mSolverVariable, -constraintAnchor9.getMargin(), 6);
            }
        }
        if (z9) {
            int i17 = i8 + 1;
            SolverVariable solverVariable4 = constraintWidgetContainer.mListAnchors[i17].mSolverVariable;
            ConstraintAnchor constraintAnchor11 = constraintWidget2.mListAnchors[i17];
            linearSystem.addGreaterThan(solverVariable4, constraintAnchor11.mSolverVariable, constraintAnchor11.getMargin(), 8);
        }
        ArrayList<ConstraintWidget> arrayList = chainHead.mWeightedMatchConstraintsWidgets;
        if (arrayList != null && (size = arrayList.size()) > 1) {
            float f11 = (!chainHead.mHasUndefinedWeights || chainHead.mHasComplexMatchWeights) ? f10 : chainHead.mWidgetsMatchCount;
            float f12 = 0.0f;
            float f13 = 0.0f;
            ConstraintWidget constraintWidget9 = null;
            int i18 = 0;
            while (i18 < size) {
                ConstraintWidget constraintWidget10 = arrayList.get(i18);
                float f14 = constraintWidget10.mWeight[i11];
                if (f14 < f12) {
                    if (chainHead.mHasComplexMatchWeights) {
                        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget10.mListAnchors;
                        linearSystem.addEquality(constraintAnchorArr2[i8 + 1].mSolverVariable, constraintAnchorArr2[i8].mSolverVariable, 0, 4);
                    } else {
                        f14 = 1.0f;
                    }
                    arrayList = arrayList;
                    size = size;
                    i18++;
                    size = size;
                    arrayList = arrayList;
                    f12 = 0.0f;
                }
                if (f14 == 0.0f) {
                    ConstraintAnchor[] constraintAnchorArr3 = constraintWidget10.mListAnchors;
                    linearSystem.addEquality(constraintAnchorArr3[i8 + 1].mSolverVariable, constraintAnchorArr3[i8].mSolverVariable, 0, 8);
                    arrayList = arrayList;
                    size = size;
                } else {
                    if (constraintWidget9 != null) {
                        ConstraintAnchor[] constraintAnchorArr4 = constraintWidget9.mListAnchors;
                        SolverVariable solverVariable5 = constraintAnchorArr4[i8].mSolverVariable;
                        int i19 = i8 + 1;
                        SolverVariable solverVariable6 = constraintAnchorArr4[i19].mSolverVariable;
                        ConstraintAnchor[] constraintAnchorArr5 = constraintWidget10.mListAnchors;
                        SolverVariable solverVariable7 = constraintAnchorArr5[i8].mSolverVariable;
                        SolverVariable solverVariable8 = constraintAnchorArr5[i19].mSolverVariable;
                        ArrayRow arrayRowCreateRow = linearSystem.createRow();
                        arrayRowCreateRow.createRowEqualMatchDimensions(f13, f11, f14, solverVariable5, solverVariable6, solverVariable7, solverVariable8);
                        linearSystem.addConstraint(arrayRowCreateRow);
                    }
                    constraintWidget9 = constraintWidget10;
                    f13 = f14;
                }
                i18++;
                size = size;
                arrayList = arrayList;
                f12 = 0.0f;
            }
        }
        if (constraintWidget3 != null && (constraintWidget3 == constraintWidget4 || z8)) {
            ConstraintAnchor constraintAnchor12 = constraintWidget8.mListAnchors[i8];
            int i20 = i8 + 1;
            ConstraintAnchor constraintAnchor13 = constraintWidget2.mListAnchors[i20];
            ConstraintAnchor constraintAnchor14 = constraintAnchor12.mTarget;
            SolverVariable solverVariable9 = constraintAnchor14 != null ? constraintAnchor14.mSolverVariable : null;
            ConstraintAnchor constraintAnchor15 = constraintAnchor13.mTarget;
            SolverVariable solverVariable10 = constraintAnchor15 != null ? constraintAnchor15.mSolverVariable : null;
            ConstraintAnchor constraintAnchor16 = constraintWidget3.mListAnchors[i8];
            if (constraintWidget4 != null) {
                constraintAnchor13 = constraintWidget4.mListAnchors[i20];
            }
            if (solverVariable9 != null && solverVariable10 != null) {
                if (i11 == 0) {
                    f7 = constraintWidget7.mHorizontalBiasPercent;
                } else {
                    f7 = constraintWidget7.mVerticalBiasPercent;
                }
                linearSystem.addCentering(constraintAnchor16.mSolverVariable, solverVariable9, constraintAnchor16.getMargin(), f7, solverVariable10, constraintAnchor13.mSolverVariable, constraintAnchor13.getMargin(), 7);
            }
        } else if (!z12 || constraintWidget3 == null) {
            int i21 = 8;
            if (z10 && constraintWidget3 != null) {
                int i22 = chainHead.mWidgetsMatchCount;
                boolean z14 = i22 > 0 && chainHead.mWidgetsCount == i22;
                ConstraintWidget constraintWidget11 = constraintWidget3;
                ConstraintWidget constraintWidget12 = constraintWidget11;
                while (constraintWidget12 != null) {
                    ConstraintWidget constraintWidget13 = constraintWidget12.mNextChainWidget[i11];
                    while (constraintWidget13 != null && constraintWidget13.getVisibility() == i21) {
                        constraintWidget13 = constraintWidget13.mNextChainWidget[i11];
                    }
                    if (constraintWidget12 == constraintWidget3 || constraintWidget12 == constraintWidget4 || constraintWidget13 == null) {
                        constraintWidget11 = constraintWidget11;
                        i9 = i21;
                    } else {
                        ConstraintWidget constraintWidget14 = constraintWidget13 == constraintWidget4 ? null : constraintWidget13;
                        ConstraintAnchor constraintAnchor17 = constraintWidget12.mListAnchors[i8];
                        SolverVariable solverVariable11 = constraintAnchor17.mSolverVariable;
                        ConstraintAnchor constraintAnchor18 = constraintAnchor17.mTarget;
                        if (constraintAnchor18 != null) {
                            SolverVariable solverVariable12 = constraintAnchor18.mSolverVariable;
                        }
                        int i23 = i8 + 1;
                        SolverVariable solverVariable13 = constraintWidget11.mListAnchors[i23].mSolverVariable;
                        int margin2 = constraintAnchor17.getMargin();
                        int margin3 = constraintWidget12.mListAnchors[i23].getMargin();
                        if (constraintWidget14 != null) {
                            constraintAnchor = constraintWidget14.mListAnchors[i8];
                            SolverVariable solverVariable14 = constraintAnchor.mSolverVariable;
                            ConstraintAnchor constraintAnchor19 = constraintAnchor.mTarget;
                            solverVariable2 = constraintAnchor19 != null ? constraintAnchor19.mSolverVariable : null;
                            solverVariable = solverVariable14;
                        } else {
                            constraintAnchor = constraintWidget4.mListAnchors[i8];
                            solverVariable = constraintAnchor != null ? constraintAnchor.mSolverVariable : null;
                            solverVariable2 = constraintWidget12.mListAnchors[i23].mSolverVariable;
                        }
                        if (constraintAnchor != null) {
                            margin3 += constraintAnchor.getMargin();
                        }
                        int i24 = margin3;
                        int margin4 = constraintWidget11.mListAnchors[i23].getMargin() + margin2;
                        int i25 = z14 ? 8 : 4;
                        if (solverVariable11 == null || solverVariable13 == null || solverVariable == null || solverVariable2 == null) {
                            i9 = 8;
                        } else {
                            i9 = 8;
                            linearSystem.addCentering(solverVariable11, solverVariable13, margin4, 0.5f, solverVariable, solverVariable2, i24, i25);
                        }
                        constraintWidget13 = constraintWidget14;
                    }
                    constraintWidget11 = constraintWidget12.getVisibility() != i9 ? constraintWidget12 : constraintWidget11;
                    constraintWidget12 = constraintWidget13;
                    i21 = i9;
                    i11 = i7;
                }
                ConstraintAnchor constraintAnchor20 = constraintWidget3.mListAnchors[i8];
                ConstraintAnchor constraintAnchor21 = constraintWidget8.mListAnchors[i8].mTarget;
                int i26 = i8 + 1;
                ConstraintAnchor constraintAnchor22 = constraintWidget4.mListAnchors[i26];
                ConstraintAnchor constraintAnchor23 = constraintWidget2.mListAnchors[i26].mTarget;
                if (constraintAnchor21 != null) {
                    if (constraintWidget3 != constraintWidget4) {
                        linearSystem.addEquality(constraintAnchor20.mSolverVariable, constraintAnchor21.mSolverVariable, constraintAnchor20.getMargin(), 5);
                    } else if (constraintAnchor23 != null) {
                        linearSystem.addCentering(constraintAnchor20.mSolverVariable, constraintAnchor21.mSolverVariable, constraintAnchor20.getMargin(), 0.5f, constraintAnchor22.mSolverVariable, constraintAnchor23.mSolverVariable, constraintAnchor22.getMargin(), 5);
                    }
                }
                if (constraintAnchor23 != null && constraintWidget3 != constraintWidget4) {
                    linearSystem.addEquality(constraintAnchor22.mSolverVariable, constraintAnchor23.mSolverVariable, -constraintAnchor22.getMargin(), 5);
                }
            }
        } else {
            int i27 = chainHead.mWidgetsMatchCount;
            boolean z15 = i27 > 0 && chainHead.mWidgetsCount == i27;
            ConstraintWidget constraintWidget15 = constraintWidget3;
            ConstraintWidget constraintWidget16 = constraintWidget15;
            while (constraintWidget16 != null) {
                ConstraintWidget constraintWidget17 = constraintWidget16.mNextChainWidget[i11];
                while (constraintWidget17 != null && constraintWidget17.getVisibility() == 8) {
                    constraintWidget17 = constraintWidget17.mNextChainWidget[i11];
                }
                if (constraintWidget17 != null || constraintWidget16 == constraintWidget4) {
                    ConstraintAnchor constraintAnchor24 = constraintWidget16.mListAnchors[i8];
                    SolverVariable solverVariable15 = constraintAnchor24.mSolverVariable;
                    ConstraintAnchor constraintAnchor25 = constraintAnchor24.mTarget;
                    SolverVariable solverVariable16 = constraintAnchor25 != null ? constraintAnchor25.mSolverVariable : null;
                    if (constraintWidget15 != constraintWidget16) {
                        solverVariable16 = constraintWidget15.mListAnchors[i8 + 1].mSolverVariable;
                    } else if (constraintWidget16 == constraintWidget3) {
                        ConstraintAnchor constraintAnchor26 = constraintWidget8.mListAnchors[i8].mTarget;
                        solverVariable16 = constraintAnchor26 != null ? constraintAnchor26.mSolverVariable : null;
                    }
                    int margin5 = constraintAnchor24.getMargin();
                    int i28 = i8 + 1;
                    int margin6 = constraintWidget16.mListAnchors[i28].getMargin();
                    if (constraintWidget17 != null) {
                        constraintAnchor2 = constraintWidget17.mListAnchors[i8];
                        solverVariable3 = constraintAnchor2.mSolverVariable;
                    } else {
                        constraintAnchor2 = constraintWidget2.mListAnchors[i28].mTarget;
                        if (constraintAnchor2 != null) {
                            solverVariable3 = constraintAnchor2.mSolverVariable;
                        } else {
                            solverVariable3 = null;
                        }
                        SolverVariable solverVariable17 = constraintWidget16.mListAnchors[i28].mSolverVariable;
                        if (constraintAnchor2 != null) {
                            margin6 += constraintAnchor2.getMargin();
                        }
                        int margin7 = margin5 + constraintWidget15.mListAnchors[i28].getMargin();
                        if (solverVariable15 == null && solverVariable16 != null && solverVariable3 != null && solverVariable17 != null) {
                            if (constraintWidget16 == constraintWidget3) {
                                margin7 = constraintWidget3.mListAnchors[i8].getMargin();
                            }
                            constraintWidget17 = constraintWidget17;
                            linearSystem.addCentering(solverVariable15, solverVariable16, margin7, 0.5f, solverVariable3, solverVariable17, constraintWidget16 == constraintWidget4 ? constraintWidget4.mListAnchors[i28].getMargin() : margin6, z15 ? 8 : 5);
                        }
                        if (constraintWidget16.getVisibility() != 8) {
                            constraintWidget16 = constraintWidget15;
                        }
                        constraintWidget15 = constraintWidget16;
                        constraintWidget16 = constraintWidget17;
                    }
                    SolverVariable solverVariable18 = constraintWidget16.mListAnchors[i28].mSolverVariable;
                    if (constraintAnchor2 != null) {
                        margin6 += constraintAnchor2.getMargin();
                    }
                    int margin8 = margin5 + constraintWidget15.mListAnchors[i28].getMargin();
                    if (solverVariable15 == null) {
                    }
                }
                if (constraintWidget16.getVisibility() != 8) {
                    constraintWidget16 = constraintWidget15;
                }
                constraintWidget15 = constraintWidget16;
                constraintWidget16 = constraintWidget17;
            }
        }
        if ((!z12 && !z10) || constraintWidget3 == null || constraintWidget3 == constraintWidget4) {
            return;
        }
        ConstraintAnchor[] constraintAnchorArr6 = constraintWidget3.mListAnchors;
        ConstraintAnchor constraintAnchor27 = constraintAnchorArr6[i8];
        if (constraintWidget4 == null) {
            constraintWidget4 = constraintWidget3;
        }
        int i29 = i8 + 1;
        ConstraintAnchor constraintAnchor28 = constraintWidget4.mListAnchors[i29];
        ConstraintAnchor constraintAnchor29 = constraintAnchor27.mTarget;
        SolverVariable solverVariable19 = constraintAnchor29 != null ? constraintAnchor29.mSolverVariable : null;
        ConstraintAnchor constraintAnchor30 = constraintAnchor28.mTarget;
        ?? r6 = constraintAnchor30 != null ? constraintAnchor30.mSolverVariable : 0;
        if (constraintWidget2 != constraintWidget4) {
            ConstraintAnchor constraintAnchor31 = constraintWidget2.mListAnchors[i29].mTarget;
            r6 = constraintAnchor31 != null ? constraintAnchor31.mSolverVariable : null;
        }
        if (constraintWidget3 == constraintWidget4) {
            constraintAnchor28 = constraintAnchorArr6[i29];
        }
        if (solverVariable19 == null || r6 == 0) {
            return;
        }
        linearSystem.addCentering(constraintAnchor27.mSolverVariable, solverVariable19, constraintAnchor27.getMargin(), 0.5f, r6, constraintAnchor28.mSolverVariable, constraintWidget4.mListAnchors[i29].getMargin(), 5);
    }
}
