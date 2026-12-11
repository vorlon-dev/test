package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.UserDataReader;
import com.google.firestore.p005v1.Function;
import com.google.firestore.p005v1.Value;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class AggregateFunction {
    public static final Companion Companion = new Companion(null);
    private final String name;
    private final InternalOptions options;
    private final Expression[] params;

    private AggregateFunction(String str, Expression expression) {
        this(str, new Expression[]{expression}, null, 4, null);
    }

    public static final AggregateFunction arrayAgg(Expression expression) {
        return Companion.arrayAgg(expression);
    }

    public static final AggregateFunction arrayAggDistinct(Expression expression) {
        return Companion.arrayAggDistinct(expression);
    }

    public static final AggregateFunction average(Expression expression) {
        return Companion.average(expression);
    }

    public static final AggregateFunction count(Expression expression) {
        return Companion.count(expression);
    }

    public static final AggregateFunction countAll() {
        return Companion.countAll();
    }

    public static final AggregateFunction countDistinct(Expression expression) {
        return Companion.countDistinct(expression);
    }

    public static final AggregateFunction countIf(BooleanExpression booleanExpression) {
        return Companion.countIf(booleanExpression);
    }

    public static final AggregateFunction first(Expression expression) {
        return Companion.first(expression);
    }

    public static final AggregateFunction last(Expression expression) {
        return Companion.last(expression);
    }

    public static final AggregateFunction maximum(Expression expression) {
        return Companion.maximum(expression);
    }

    public static final AggregateFunction minimum(Expression expression) {
        return Companion.minimum(expression);
    }

    public static final AggregateFunction rawAggregate(String str, Expression... expressionArr) {
        return Companion.rawAggregate(str, expressionArr);
    }

    public static final AggregateFunction sum(Expression expression) {
        return Companion.sum(expression);
    }

    public final AliasedAggregate alias(String str) {
        str.getClass();
        return new AliasedAggregate(str, this);
    }

    public final Value toProto$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        Function.Builder builderNewBuilder = Function.newBuilder();
        builderNewBuilder.setName(this.name);
        for (Expression expression : this.params) {
            builderNewBuilder.addArgs(expression.toProto$com_google_firebase_firebase_firestore(userDataReader));
        }
        this.options.forEach$com_google_firebase_firebase_firestore(new AggregateFunction$toProto$1(builderNewBuilder));
        Value valueBuild = Value.newBuilder().setFunctionValue(builderNewBuilder).build();
        valueBuild.getClass();
        return valueBuild;
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final AggregateFunction arrayAgg(String str) {
            str.getClass();
            return new AggregateFunction("array_agg", str, (si0) null);
        }

        public final AggregateFunction arrayAggDistinct(String str) {
            str.getClass();
            return new AggregateFunction("array_agg_distinct", str, (si0) null);
        }

        public final AggregateFunction average(String str) {
            str.getClass();
            return new AggregateFunction("average", str, (si0) null);
        }

        public final AggregateFunction count(String str) {
            str.getClass();
            return new AggregateFunction("count", str, (si0) null);
        }

        public final AggregateFunction countAll() {
            return new AggregateFunction("count", (si0) null);
        }

        public final AggregateFunction countDistinct(String str) {
            str.getClass();
            return new AggregateFunction("count_distinct", str, (si0) null);
        }

        public final AggregateFunction countIf(BooleanExpression booleanExpression) {
            booleanExpression.getClass();
            return new AggregateFunction("count_if", booleanExpression, (si0) null);
        }

        public final AggregateFunction first(String str) {
            str.getClass();
            return new AggregateFunction("first", str, (si0) null);
        }

        public final AggregateFunction last(String str) {
            str.getClass();
            return new AggregateFunction("last", str, (si0) null);
        }

        public final AggregateFunction maximum(String str) {
            str.getClass();
            return new AggregateFunction("maximum", str, (si0) null);
        }

        public final AggregateFunction minimum(String str) {
            str.getClass();
            return new AggregateFunction("minimum", str, (si0) null);
        }

        public final AggregateFunction rawAggregate(String str, Expression... expressionArr) {
            str.getClass();
            expressionArr.getClass();
            return new AggregateFunction(str, expressionArr, null, 4, null);
        }

        public final AggregateFunction sum(String str) {
            str.getClass();
            return new AggregateFunction("sum", str, (si0) null);
        }

        private Companion() {
        }

        public final AggregateFunction arrayAgg(Expression expression) {
            expression.getClass();
            return new AggregateFunction("array_agg", expression, (si0) null);
        }

        public final AggregateFunction arrayAggDistinct(Expression expression) {
            expression.getClass();
            return new AggregateFunction("array_agg_distinct", expression, (si0) null);
        }

        public final AggregateFunction average(Expression expression) {
            expression.getClass();
            return new AggregateFunction("average", expression, (si0) null);
        }

        public final AggregateFunction count(Expression expression) {
            expression.getClass();
            return new AggregateFunction("count", expression, (si0) null);
        }

        public final AggregateFunction countDistinct(Expression expression) {
            expression.getClass();
            return new AggregateFunction("count_distinct", expression, (si0) null);
        }

        public final AggregateFunction first(Expression expression) {
            expression.getClass();
            return new AggregateFunction("first", expression, (si0) null);
        }

        public final AggregateFunction last(Expression expression) {
            expression.getClass();
            return new AggregateFunction("last", expression, (si0) null);
        }

        public final AggregateFunction maximum(Expression expression) {
            expression.getClass();
            return new AggregateFunction("maximum", expression, (si0) null);
        }

        public final AggregateFunction minimum(Expression expression) {
            expression.getClass();
            return new AggregateFunction("minimum", expression, (si0) null);
        }

        public final AggregateFunction sum(Expression expression) {
            expression.getClass();
            return new AggregateFunction("sum", expression, (si0) null);
        }
    }

    public static final AggregateFunction arrayAgg(String str) {
        return Companion.arrayAgg(str);
    }

    public static final AggregateFunction arrayAggDistinct(String str) {
        return Companion.arrayAggDistinct(str);
    }

    public static final AggregateFunction average(String str) {
        return Companion.average(str);
    }

    public static final AggregateFunction count(String str) {
        return Companion.count(str);
    }

    public static final AggregateFunction countDistinct(String str) {
        return Companion.countDistinct(str);
    }

    public static final AggregateFunction first(String str) {
        return Companion.first(str);
    }

    public static final AggregateFunction last(String str) {
        return Companion.last(str);
    }

    public static final AggregateFunction maximum(String str) {
        return Companion.maximum(str);
    }

    public static final AggregateFunction minimum(String str) {
        return Companion.minimum(str);
    }

    public static final AggregateFunction sum(String str) {
        return Companion.sum(str);
    }

    public /* synthetic */ AggregateFunction(String str, Expression expression, si0 si0Var) {
        this(str, expression);
    }

    public /* synthetic */ AggregateFunction(String str, String str2, si0 si0Var) {
        this(str, str2);
    }

    private AggregateFunction(String str, Expression[] expressionArr, InternalOptions internalOptions) {
        this.name = str;
        this.params = expressionArr;
        this.options = internalOptions;
    }

    public /* synthetic */ AggregateFunction(String str, Expression[] expressionArr, InternalOptions internalOptions, int i, si0 si0Var) {
        this(str, expressionArr, (i & 4) != 0 ? InternalOptions.EMPTY : internalOptions);
    }

    private AggregateFunction(String str) {
        this(str, new Expression[0], null, 4, null);
    }

    public /* synthetic */ AggregateFunction(String str, si0 si0Var) {
        this(str);
    }

    private AggregateFunction(String str, String str2) {
        this(str, Expression.Companion.field(str2));
    }
}
