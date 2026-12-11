package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.pipeline.evaluation.EvaluationContext;
import com.google.firebase.firestore.pipeline.evaluation.UtilsKt;
import com.google.firestore.p005v1.Function;
import com.google.firestore.p005v1.Value;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p000.gr3;
import p000.h10;
import p000.n91;
import p000.nz1;
import p000.si0;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class FunctionExpression extends Expression {
    private final n91 function;
    private final String name;
    private final InternalOptions options;
    private final Expression[] params;

    public FunctionExpression(String str, n91 n91Var, Expression expression, Expression expression2, Object... objArr) {
        str.getClass();
        n91Var.getClass();
        expression.getClass();
        expression2.getClass();
        objArr.getClass();
        gr3 gr3Var = new gr3(3);
        gr3Var.m4287m(expression);
        gr3Var.m4287m(expression2);
        gr3Var.m4288p(Expression.Companion.toArrayOfExprOrConstant$com_google_firebase_firebase_firestore(objArr));
        ArrayList arrayList = (ArrayList) gr3Var.f6099b;
        this(str, n91Var, (Expression[]) arrayList.toArray(new Expression[arrayList.size()]), null, 8, null);
    }

    @Override // com.google.firebase.firestore.pipeline.Expression
    public String canonicalId$com_google_firebase_firebase_firestore() {
        Expression[] expressionArr = this.params;
        ArrayList arrayList = new ArrayList(expressionArr.length);
        for (Expression expression : expressionArr) {
            arrayList.add(expression.canonicalId$com_google_firebase_firebase_firestore());
        }
        StringBuilder sb = new StringBuilder("fn(");
        sb.append(this.name);
        sb.append('[');
        return vc4.m10665r(sb, h10.m4367I0(arrayList, ",", null, null, null, 62), "])");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FunctionExpression)) {
            return false;
        }
        FunctionExpression functionExpression = (FunctionExpression) obj;
        return nz1.m7903b(this.name, functionExpression.name) && Arrays.equals(this.params, functionExpression.params) && nz1.m7903b(this.options, functionExpression.options);
    }

    @Override // com.google.firebase.firestore.pipeline.Expression
    public final n91 evaluateFunction$com_google_firebase_firebase_firestore(EvaluationContext evaluationContext) {
        evaluationContext.getClass();
        n91 n91Var = this.function;
        Expression[] expressionArr = this.params;
        ArrayList arrayList = new ArrayList(expressionArr.length);
        for (Expression expression : expressionArr) {
            arrayList.add(expression.evaluateFunction$com_google_firebase_firebase_firestore(evaluationContext));
        }
        return (n91) n91Var.invoke(arrayList);
    }

    public final String getName$com_google_firebase_firebase_firestore() {
        return this.name;
    }

    public final Expression[] getParams$com_google_firebase_firebase_firestore() {
        return this.params;
    }

    public int hashCode() {
        return this.options.hashCode() + ((Arrays.hashCode(this.params) + (this.name.hashCode() * 31)) * 31);
    }

    @Override // com.google.firebase.firestore.pipeline.Expression
    public Value toProto$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        Function.Builder builderNewBuilder = Function.newBuilder();
        builderNewBuilder.setName(this.name);
        for (Expression expression : this.params) {
            builderNewBuilder.addArgs(expression.toProto$com_google_firebase_firebase_firestore(userDataReader));
        }
        this.options.forEach$com_google_firebase_firebase_firestore(new FunctionExpression$toProto$1(builderNewBuilder));
        Value valueBuild = Value.newBuilder().setFunctionValue(builderNewBuilder).build();
        valueBuild.getClass();
        return valueBuild;
    }

    public FunctionExpression(String str, n91 n91Var, Expression[] expressionArr, InternalOptions internalOptions) {
        str.getClass();
        n91Var.getClass();
        expressionArr.getClass();
        internalOptions.getClass();
        this.name = str;
        this.function = n91Var;
        this.params = expressionArr;
        this.options = internalOptions;
    }

    public /* synthetic */ FunctionExpression(String str, List list, InternalOptions internalOptions, int i, si0 si0Var) {
        this(str, (List<? extends Expression>) list, (i & 4) != 0 ? InternalOptions.EMPTY : internalOptions);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FunctionExpression(String str, List<? extends Expression> list, InternalOptions internalOptions) {
        str.getClass();
        list.getClass();
        internalOptions.getClass();
        n91 n91Var = FunctionRegistry.INSTANCE.getFunctions().get(str);
        this(str, n91Var == null ? UtilsKt.getNotImplemented() : n91Var, (Expression[]) list.toArray(new Expression[0]), internalOptions);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FunctionExpression(String str, n91 n91Var) {
        this(str, n91Var, new Expression[0], null, 8, null);
        str.getClass();
        n91Var.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FunctionExpression(String str, n91 n91Var, Expression expression) {
        this(str, n91Var, new Expression[]{expression}, null, 8, null);
        str.getClass();
        n91Var.getClass();
        expression.getClass();
    }

    public FunctionExpression(String str, n91 n91Var, Expression expression, Object... objArr) {
        str.getClass();
        n91Var.getClass();
        expression.getClass();
        objArr.getClass();
        gr3 gr3Var = new gr3(2);
        gr3Var.m4287m(expression);
        gr3Var.m4288p(Expression.Companion.toArrayOfExprOrConstant$com_google_firebase_firebase_firestore(objArr));
        ArrayList arrayList = (ArrayList) gr3Var.f6099b;
        this(str, n91Var, (Expression[]) arrayList.toArray(new Expression[arrayList.size()]), null, 8, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FunctionExpression(String str, n91 n91Var, Expression expression, Expression expression2) {
        this(str, n91Var, new Expression[]{expression, expression2}, null, 8, null);
        str.getClass();
        n91Var.getClass();
        expression.getClass();
        expression2.getClass();
    }

    public /* synthetic */ FunctionExpression(String str, n91 n91Var, Expression[] expressionArr, InternalOptions internalOptions, int i, si0 si0Var) {
        this(str, n91Var, expressionArr, (i & 8) != 0 ? InternalOptions.EMPTY : internalOptions);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FunctionExpression(String str, n91 n91Var, String str2) {
        this(str, n91Var, new Field[]{Expression.Companion.field(str2)}, null, 8, null);
        str.getClass();
        n91Var.getClass();
        str2.getClass();
    }

    public FunctionExpression(String str, n91 n91Var, String str2, Object... objArr) {
        str.getClass();
        n91Var.getClass();
        str2.getClass();
        objArr.getClass();
        gr3 gr3Var = new gr3(2);
        Expression.Companion companion = Expression.Companion;
        gr3Var.m4287m(companion.field(str2));
        gr3Var.m4288p(companion.toArrayOfExprOrConstant$com_google_firebase_firebase_firestore(objArr));
        ArrayList arrayList = (ArrayList) gr3Var.f6099b;
        this(str, n91Var, (Expression[]) arrayList.toArray(new Expression[arrayList.size()]), null, 8, null);
    }
}
