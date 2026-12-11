package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.pipeline.evaluation.UtilsKt;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class BooleanExpression extends Expression {
    public static final Companion Companion = new Companion(null);

    public static final BooleanExpression rawFunction(String str, Expression... expressionArr) {
        return Companion.rawFunction(str, expressionArr);
    }

    public final Expression conditional(Expression expression, Expression expression2) {
        expression.getClass();
        expression2.getClass();
        return Expression.Companion.conditional(this, expression, expression2);
    }

    public final AggregateFunction countIf() {
        return AggregateFunction.Companion.countIf(this);
    }

    public final BooleanExpression ifError$com_google_firebase_firebase_firestore(BooleanExpression booleanExpression) {
        booleanExpression.getClass();
        return Expression.Companion.ifError(this, booleanExpression);
    }

    public final BooleanExpression not() {
        return Expression.Companion.not(this);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final BooleanExpression rawFunction(String str, Expression... expressionArr) {
            str.getClass();
            expressionArr.getClass();
            return new BooleanFunctionExpression(str, UtilsKt.getNotImplemented(), expressionArr);
        }

        private Companion() {
        }
    }

    public final Expression conditional(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        return Expression.Companion.conditional(this, obj, obj2);
    }
}
