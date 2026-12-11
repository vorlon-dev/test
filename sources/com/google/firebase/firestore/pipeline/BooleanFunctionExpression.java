package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.pipeline.evaluation.EvaluationContext;
import com.google.firestore.p005v1.Value;
import java.util.ArrayList;
import p000.gr3;
import p000.n91;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class BooleanFunctionExpression extends BooleanExpression {
    private final Expression expr;

    public BooleanFunctionExpression(String str, n91 n91Var, String str2, Object... objArr) {
        str.getClass();
        n91Var.getClass();
        str2.getClass();
        objArr.getClass();
        gr3 gr3Var = new gr3(2);
        Expression.Companion companion = Expression.Companion;
        gr3Var.m4287m(companion.field(str2));
        gr3Var.m4288p(companion.toArrayOfExprOrConstant$com_google_firebase_firebase_firestore(objArr));
        ArrayList arrayList = (ArrayList) gr3Var.f6099b;
        this(str, n91Var, (Expression[]) arrayList.toArray(new Expression[arrayList.size()]));
    }

    @Override // com.google.firebase.firestore.pipeline.Expression
    public String canonicalId$com_google_firebase_firebase_firestore() {
        return this.expr.canonicalId$com_google_firebase_firebase_firestore();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BooleanFunctionExpression) {
            return nz1.m7903b(this.expr, ((BooleanFunctionExpression) obj).expr);
        }
        if (obj instanceof FunctionExpression) {
            return nz1.m7903b(this.expr, obj);
        }
        return false;
    }

    @Override // com.google.firebase.firestore.pipeline.Expression
    public n91 evaluateFunction$com_google_firebase_firebase_firestore(EvaluationContext evaluationContext) {
        evaluationContext.getClass();
        return this.expr.evaluateFunction$com_google_firebase_firebase_firestore(evaluationContext);
    }

    public final Expression getExpr() {
        return this.expr;
    }

    public int hashCode() {
        return this.expr.hashCode();
    }

    @Override // com.google.firebase.firestore.pipeline.Expression
    public Value toProto$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        return this.expr.toProto$com_google_firebase_firebase_firestore(userDataReader);
    }

    public String toString() {
        return this.expr.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BooleanFunctionExpression(String str, n91 n91Var, Expression[] expressionArr) {
        this(new FunctionExpression(str, n91Var, expressionArr, null, 8, null));
        str.getClass();
        n91Var.getClass();
        expressionArr.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BooleanFunctionExpression(String str, n91 n91Var, Expression expression) {
        this(str, n91Var, new Expression[]{expression});
        str.getClass();
        n91Var.getClass();
        expression.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BooleanFunctionExpression(String str, n91 n91Var, Expression expression, Object obj) {
        this(str, n91Var, new Expression[]{expression, Expression.Companion.toExprOrConstant$com_google_firebase_firebase_firestore(obj)});
        str.getClass();
        n91Var.getClass();
        expression.getClass();
        obj.getClass();
    }

    public BooleanFunctionExpression(String str, n91 n91Var, Expression expression, Object... objArr) {
        str.getClass();
        n91Var.getClass();
        expression.getClass();
        objArr.getClass();
        gr3 gr3Var = new gr3(2);
        gr3Var.m4287m(expression);
        gr3Var.m4288p(Expression.Companion.toArrayOfExprOrConstant$com_google_firebase_firebase_firestore(objArr));
        ArrayList arrayList = (ArrayList) gr3Var.f6099b;
        this(str, n91Var, (Expression[]) arrayList.toArray(new Expression[arrayList.size()]));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BooleanFunctionExpression(String str, n91 n91Var, Expression expression, Expression expression2) {
        this(str, n91Var, new Expression[]{expression, expression2});
        str.getClass();
        n91Var.getClass();
        expression.getClass();
        expression2.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BooleanFunctionExpression(String str, n91 n91Var, String str2) {
        this(str, n91Var, new Field[]{Expression.Companion.field(str2)});
        str.getClass();
        n91Var.getClass();
        str2.getClass();
    }

    public BooleanFunctionExpression(Expression expression) {
        expression.getClass();
        this.expr = expression;
    }
}
