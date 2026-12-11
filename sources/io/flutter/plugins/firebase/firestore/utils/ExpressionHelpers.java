package io.flutter.plugins.firebase.firestore.utils;

import com.google.firebase.firestore.Blob;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.GeoPoint;
import com.google.firebase.firestore.VectorValue;
import com.google.firebase.firestore.pipeline.BooleanExpression;
import com.google.firebase.firestore.pipeline.Expression;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000.C0522cg;
import p000.gf4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
class ExpressionHelpers {
    public static BooleanExpression parseAndExpression(List<Map<String, Object>> list, ExpressionParsers expressionParsers) {
        if (list == null || list.isEmpty()) {
            C0522cg.m1952l("'and' requires at least one expression");
            return null;
        }
        BooleanExpression booleanExpression = expressionParsers.parseBooleanExpression(list.get(0));
        if (list.size() == 1) {
            return booleanExpression;
        }
        BooleanExpression[] booleanExpressionArr = new BooleanExpression[list.size() - 1];
        for (int i = 1; i < list.size(); i++) {
            booleanExpressionArr[i - 1] = expressionParsers.parseBooleanExpression(list.get(i));
        }
        return Expression.and(booleanExpression, booleanExpressionArr);
    }

    public static Expression parseCoalesceExpression(List<Map<String, Object>> list, ExpressionParsers expressionParsers) {
        if (list != null) {
            if (list.size() >= 2) {
                Expression expression = expressionParsers.parseExpression(list.get(0));
                Expression expression2 = expressionParsers.parseExpression(list.get(1));
                if (list.size() == 2) {
                    return Expression.coalesce(expression, expression2, new Object[0]);
                }
                Object[] objArr = new Object[list.size() - 2];
                for (int i = 2; i < list.size(); i++) {
                    objArr[i - 2] = expressionParsers.parseExpression(list.get(i));
                }
                return Expression.coalesce(expression, expression2, objArr);
            }
        }
        C0522cg.m1952l("'coalesce' requires at least two expressions");
        return null;
    }

    public static Expression parseConstantValue(Object obj) {
        if (obj == null) {
            return Expression.nullValue();
        }
        if (obj instanceof String) {
            return Expression.constant((String) obj);
        }
        if (obj instanceof Number) {
            return Expression.constant((Number) obj);
        }
        if (obj instanceof Boolean) {
            return Expression.constant(((Boolean) obj).booleanValue());
        }
        if (obj instanceof Date) {
            return Expression.constant((Date) obj);
        }
        if (obj instanceof gf4) {
            return Expression.constant((gf4) obj);
        }
        if (obj instanceof GeoPoint) {
            return Expression.constant((GeoPoint) obj);
        }
        if (obj instanceof byte[]) {
            return Expression.constant((byte[]) obj);
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (it.next() instanceof Number) {
                }
            }
            if (!list.isEmpty()) {
                byte[] bArr = new byte[list.size()];
                for (int i = 0; i < list.size(); i++) {
                    bArr[i] = ((Number) list.get(i)).byteValue();
                }
                return Expression.constant(bArr);
            }
        } else {
            if (obj instanceof Blob) {
                return Expression.constant((Blob) obj);
            }
            if (obj instanceof DocumentReference) {
                return Expression.constant((DocumentReference) obj);
            }
            if (obj instanceof VectorValue) {
                return Expression.constant((VectorValue) obj);
            }
        }
        C0522cg.m1952l("Constant value must be one of: String, Number, Boolean, Date, Timestamp, GeoPoint, byte[], Blob, DocumentReference, or VectorValue. Got: ".concat(obj.getClass().getName()));
        return null;
    }

    public static BooleanExpression parseNorExpression(List<Map<String, Object>> list, ExpressionParsers expressionParsers) {
        if (list == null || list.isEmpty()) {
            C0522cg.m1952l("'nor' requires at least one expression");
            return null;
        }
        BooleanExpression booleanExpression = expressionParsers.parseBooleanExpression(list.get(0));
        if (list.size() == 1) {
            return booleanExpression;
        }
        BooleanExpression[] booleanExpressionArr = new BooleanExpression[list.size() - 1];
        for (int i = 1; i < list.size(); i++) {
            booleanExpressionArr[i - 1] = expressionParsers.parseBooleanExpression(list.get(i));
        }
        return Expression.nor(booleanExpression, booleanExpressionArr);
    }

    public static BooleanExpression parseOrExpression(List<Map<String, Object>> list, ExpressionParsers expressionParsers) {
        if (list == null || list.isEmpty()) {
            C0522cg.m1952l("'or' requires at least one expression");
            return null;
        }
        BooleanExpression booleanExpression = expressionParsers.parseBooleanExpression(list.get(0));
        if (list.size() == 1) {
            return booleanExpression;
        }
        BooleanExpression[] booleanExpressionArr = new BooleanExpression[list.size() - 1];
        for (int i = 1; i < list.size(); i++) {
            booleanExpressionArr[i - 1] = expressionParsers.parseBooleanExpression(list.get(i));
        }
        return Expression.m2453or(booleanExpression, booleanExpressionArr);
    }

    public static Expression parseSwitchOnExpression(List<Map<String, Object>> list, ExpressionParsers expressionParsers) {
        int size = list.size();
        if (size < 2) {
            C0522cg.m1952l("'switch_on' requires at least two expressions");
            return null;
        }
        BooleanExpression booleanExpression = expressionParsers.parseBooleanExpression(list.get(0));
        Expression expression = expressionParsers.parseExpression(list.get(1));
        if (size == 2) {
            return Expression.switchOn(booleanExpression, expression, new Object[0]);
        }
        Object[] objArr = new Object[size - 2];
        for (int i = 2; i < size; i++) {
            if (size % 2 == 1 && i == size - 1) {
                objArr[i - 2] = expressionParsers.parseExpression(list.get(i));
            } else if (i % 2 == 0) {
                objArr[i - 2] = expressionParsers.parseBooleanExpression(list.get(i));
            } else {
                objArr[i - 2] = expressionParsers.parseExpression(list.get(i));
            }
        }
        return Expression.switchOn(booleanExpression, expression, objArr);
    }

    public static BooleanExpression parseXorExpression(List<Map<String, Object>> list, ExpressionParsers expressionParsers) {
        if (list == null || list.isEmpty()) {
            C0522cg.m1952l("'xor' requires at least one expression");
            return null;
        }
        BooleanExpression booleanExpression = expressionParsers.parseBooleanExpression(list.get(0));
        if (list.size() == 1) {
            return booleanExpression;
        }
        BooleanExpression[] booleanExpressionArr = new BooleanExpression[list.size() - 1];
        for (int i = 1; i < list.size(); i++) {
            booleanExpressionArr[i - 1] = expressionParsers.parseBooleanExpression(list.get(i));
        }
        return Expression.xor(booleanExpression, booleanExpressionArr);
    }
}
