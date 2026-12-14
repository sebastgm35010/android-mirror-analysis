package com.hp.hpl.sparta.xpath;

import com.huawei.hms.framework.common.ContainerUtils;

/* JADX INFO: loaded from: classes5.dex */
public class TextEqualsExpr extends TextCompareExpr {
    TextEqualsExpr(String str) {
        super(str);
    }

    @Override // com.hp.hpl.sparta.xpath.BooleanExpr
    public void accept(BooleanExprVisitor booleanExprVisitor) throws XPathException {
        booleanExprVisitor.visit(this);
    }

    public String toString() {
        return toString(ContainerUtils.KEY_VALUE_DELIMITER);
    }
}
