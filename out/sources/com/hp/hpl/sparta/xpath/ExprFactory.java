package com.hp.hpl.sparta.xpath;

import com.huawei.hms.framework.common.ContainerUtils;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class ExprFactory {
    static BooleanExpr createExpr(XPath xPath, SimpleStreamTokenizer simpleStreamTokenizer) throws XPathException, IOException {
        int i7;
        int i8;
        int i9 = simpleStreamTokenizer.ttype;
        if (i9 == -3) {
            if (!simpleStreamTokenizer.sval.equals("text")) {
                throw new XPathException(xPath, "at beginning of expression", simpleStreamTokenizer, "text()");
            }
            if (simpleStreamTokenizer.nextToken() != 40) {
                throw new XPathException(xPath, "after text", simpleStreamTokenizer, "(");
            }
            if (simpleStreamTokenizer.nextToken() != 41) {
                throw new XPathException(xPath, "after text(", simpleStreamTokenizer, ")");
            }
            int iNextToken = simpleStreamTokenizer.nextToken();
            if (iNextToken != 33) {
                if (iNextToken != 61) {
                    return TextExistsExpr.INSTANCE;
                }
                simpleStreamTokenizer.nextToken();
                int i10 = simpleStreamTokenizer.ttype;
                if (i10 != 34 && i10 != 39) {
                    throw new XPathException(xPath, "right hand side of equals", simpleStreamTokenizer, "quoted string");
                }
                String str = simpleStreamTokenizer.sval;
                simpleStreamTokenizer.nextToken();
                return new TextEqualsExpr(str);
            }
            simpleStreamTokenizer.nextToken();
            if (simpleStreamTokenizer.ttype != 61) {
                throw new XPathException(xPath, "after !", simpleStreamTokenizer, ContainerUtils.KEY_VALUE_DELIMITER);
            }
            simpleStreamTokenizer.nextToken();
            int i11 = simpleStreamTokenizer.ttype;
            if (i11 != 34 && i11 != 39) {
                throw new XPathException(xPath, "right hand side of !=", simpleStreamTokenizer, "quoted string");
            }
            String str2 = simpleStreamTokenizer.sval;
            simpleStreamTokenizer.nextToken();
            return new TextNotEqualsExpr(str2);
        }
        if (i9 == -2) {
            int i12 = simpleStreamTokenizer.nval;
            simpleStreamTokenizer.nextToken();
            return new PositionEqualsExpr(i12);
        }
        if (i9 != 64) {
            throw new XPathException(xPath, "at beginning of expression", simpleStreamTokenizer, "@, number, or text()");
        }
        if (simpleStreamTokenizer.nextToken() != -3) {
            throw new XPathException(xPath, "after @", simpleStreamTokenizer, "name");
        }
        String str3 = simpleStreamTokenizer.sval;
        int iNextToken2 = simpleStreamTokenizer.nextToken();
        if (iNextToken2 == 33) {
            simpleStreamTokenizer.nextToken();
            if (simpleStreamTokenizer.ttype != 61) {
                throw new XPathException(xPath, "after !", simpleStreamTokenizer, ContainerUtils.KEY_VALUE_DELIMITER);
            }
            simpleStreamTokenizer.nextToken();
            int i13 = simpleStreamTokenizer.ttype;
            if (i13 != 34 && i13 != 39) {
                throw new XPathException(xPath, "right hand side of !=", simpleStreamTokenizer, "quoted string");
            }
            String str4 = simpleStreamTokenizer.sval;
            simpleStreamTokenizer.nextToken();
            return new AttrNotEqualsExpr(str3, str4);
        }
        switch (iNextToken2) {
            case 60:
                simpleStreamTokenizer.nextToken();
                int i14 = simpleStreamTokenizer.ttype;
                if (i14 == 34 || i14 == 39) {
                    i7 = Integer.parseInt(simpleStreamTokenizer.sval);
                } else {
                    if (i14 != -2) {
                        throw new XPathException(xPath, "right hand side of less-than", simpleStreamTokenizer, "quoted string or number");
                    }
                    i7 = simpleStreamTokenizer.nval;
                }
                simpleStreamTokenizer.nextToken();
                return new AttrLessExpr(str3, i7);
            case 61:
                simpleStreamTokenizer.nextToken();
                int i15 = simpleStreamTokenizer.ttype;
                if (i15 != 34 && i15 != 39) {
                    throw new XPathException(xPath, "right hand side of equals", simpleStreamTokenizer, "quoted string");
                }
                String str5 = simpleStreamTokenizer.sval;
                simpleStreamTokenizer.nextToken();
                return new AttrEqualsExpr(str3, str5);
            case 62:
                simpleStreamTokenizer.nextToken();
                int i16 = simpleStreamTokenizer.ttype;
                if (i16 == 34 || i16 == 39) {
                    i8 = Integer.parseInt(simpleStreamTokenizer.sval);
                } else {
                    if (i16 != -2) {
                        throw new XPathException(xPath, "right hand side of greater-than", simpleStreamTokenizer, "quoted string or number");
                    }
                    i8 = simpleStreamTokenizer.nval;
                }
                simpleStreamTokenizer.nextToken();
                return new AttrGreaterExpr(str3, i8);
            default:
                return new AttrExistsExpr(str3);
        }
    }
}
