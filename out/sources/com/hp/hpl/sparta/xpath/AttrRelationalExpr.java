package com.hp.hpl.sparta.xpath;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AttrRelationalExpr extends AttrExpr {
    private final int attrValue_;

    AttrRelationalExpr(String str, int i7) {
        super(str);
        this.attrValue_ = i7;
    }

    public double getAttrValue() {
        return this.attrValue_;
    }

    protected String toString(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[");
        stringBuffer.append(super.toString());
        stringBuffer.append(str);
        stringBuffer.append("'");
        stringBuffer.append(this.attrValue_);
        stringBuffer.append("']");
        return stringBuffer.toString();
    }
}
