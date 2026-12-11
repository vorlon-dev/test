package io.flutter.plugins.firebase.firestore.utils;

import com.google.firebase.firestore.pipeline.Expression;

/* JADX INFO: renamed from: io.flutter.plugins.firebase.firestore.utils.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1700a implements ExpressionParsers.BinaryExpressionOp {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7379a;

    public /* synthetic */ C1700a(int i) {
        this.f7379a = i;
    }

    @Override // io.flutter.plugins.firebase.firestore.utils.ExpressionParsers.BinaryExpressionOp
    public final Object apply(Expression expression, Expression expression2) {
        switch (this.f7379a) {
            case 0:
                return expression.equal(expression2);
            case 1:
                return expression.mod(expression2);
            case 2:
                return expression.bitAnd(expression2);
            case 3:
                return expression.bitOr(expression2);
            case 4:
                return expression.bitXor(expression2);
            case 5:
                return expression.notEqual(expression2);
            case 6:
                return expression.greaterThan(expression2);
            case 7:
                return expression.greaterThanOrEqual(expression2);
            case 8:
                return expression.lessThan(expression2);
            case 9:
                return expression.lessThanOrEqual(expression2);
            case 10:
                return expression.add(expression2);
            case 11:
                return expression.subtract(expression2);
            case 12:
                return expression.multiply(expression2);
            default:
                return expression.divide(expression2);
        }
    }
}
