package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.model.Values;
import com.google.firestore.p005v1.Value;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import p000.AbstractC2606oe;
import p000.C2440ky;
import p000.gr3;
import p000.nz1;
import p000.qw3;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class DefineStage extends Stage<DefineStage> {
    public static final Companion Companion = new Companion(null);
    private final AliasedExpression[] aliasedExpressions;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefineStage(AliasedExpression[] aliasedExpressionArr, InternalOptions internalOptions) {
        super("let", internalOptions, null);
        aliasedExpressionArr.getClass();
        internalOptions.getClass();
        this.aliasedExpressions = aliasedExpressionArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence canonicalId$lambda$0(AliasedExpression aliasedExpression) {
        aliasedExpression.getClass();
        return aliasedExpression.getAlias$com_google_firebase_firebase_firestore() + '=' + aliasedExpression.getExpr$com_google_firebase_firebase_firestore().canonicalId$com_google_firebase_firebase_firestore();
    }

    public static final DefineStage withVariables(AliasedExpression aliasedExpression, AliasedExpression... aliasedExpressionArr) {
        return Companion.withVariables(aliasedExpression, aliasedExpressionArr);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public qw3 args$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        return AbstractC2606oe.m8078d(new Value[]{Values.encodeValue((Map<String, Value>) StageKt.associateWithoutDuplications(this.aliasedExpressions, userDataReader))});
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public String canonicalId$com_google_firebase_firebase_firestore() {
        return getName$com_google_firebase_firebase_firestore() + '(' + AbstractC2606oe.m8058M(this.aliasedExpressions, ",", new C2440ky(19), 30) + ')';
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DefineStage)) {
            return false;
        }
        DefineStage defineStage = (DefineStage) obj;
        return Arrays.equals(this.aliasedExpressions, defineStage.aliasedExpressions) && nz1.m7903b(getOptions$com_google_firebase_firebase_firestore(), defineStage.getOptions$com_google_firebase_firebase_firestore());
    }

    public final AliasedExpression[] getAliasedExpressions$com_google_firebase_firebase_firestore() {
        return this.aliasedExpressions;
    }

    public int hashCode() {
        return getOptions$com_google_firebase_firebase_firestore().hashCode() + (Arrays.hashCode(this.aliasedExpressions) * 31);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public DefineStage self$com_google_firebase_firebase_firestore(InternalOptions internalOptions) {
        internalOptions.getClass();
        return new DefineStage(this.aliasedExpressions, internalOptions);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final DefineStage withVariables(AliasedExpression aliasedExpression, AliasedExpression... aliasedExpressionArr) {
            aliasedExpression.getClass();
            aliasedExpressionArr.getClass();
            gr3 gr3Var = new gr3(2);
            gr3Var.m4287m(aliasedExpression);
            gr3Var.m4288p(aliasedExpressionArr);
            ArrayList arrayList = (ArrayList) gr3Var.f6099b;
            return new DefineStage((AliasedExpression[]) arrayList.toArray(new AliasedExpression[arrayList.size()]), null, 2, 0 == true ? 1 : 0);
        }

        private Companion() {
        }
    }

    public /* synthetic */ DefineStage(AliasedExpression[] aliasedExpressionArr, InternalOptions internalOptions, int i, si0 si0Var) {
        this(aliasedExpressionArr, (i & 2) != 0 ? InternalOptions.EMPTY : internalOptions);
    }
}
