package com.hp.hpl.sparta.xpath;

import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes5.dex */
public class ThisNodeTest extends NodeTest {
    static final ThisNodeTest INSTANCE = new ThisNodeTest();

    private ThisNodeTest() {
    }

    @Override // com.hp.hpl.sparta.xpath.NodeTest
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override // com.hp.hpl.sparta.xpath.NodeTest
    public boolean isStringValue() {
        return false;
    }

    public String toString() {
        return FileUtils.FILE_EXTENSION_SEPARATOR;
    }
}
