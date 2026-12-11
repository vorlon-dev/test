package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.model.Document;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.model.Values;
import com.google.firebase.firestore.pipeline.StageKt;
import com.google.firebase.firestore.pipeline.evaluation.EvaluateResult;
import com.google.firebase.firestore.pipeline.evaluation.EvaluationContext;
import com.google.firestore.p005v1.Value;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import p000.n91;
import p000.qg1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class StageKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, Value> associateWithoutDuplications(Selectable[] selectableArr, UserDataReader userDataReader) {
        HashMap map = new HashMap();
        for (Selectable selectable : selectableArr) {
            if (map.containsKey(selectable.getAlias$com_google_firebase_firebase_firestore())) {
                qg1.m9211t(selectable.getAlias$com_google_firebase_firebase_firestore(), "Duplicate alias: '");
                return null;
            }
            map.put(selectable.getAlias$com_google_firebase_firebase_firestore(), selectable.toProto$com_google_firebase_firebase_firestore(userDataReader));
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparator<Document> comparatorFromOrderings(final EvaluationContext evaluationContext, final Ordering[] orderingArr) {
        return new Comparator() { // from class: l54
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return StageKt.comparatorFromOrderings$lambda$1(orderingArr, evaluationContext, (Document) obj, (Document) obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int comparatorFromOrderings$lambda$1(Ordering[] orderingArr, EvaluationContext evaluationContext, Document document, Document document2) {
        Value value;
        Value value2;
        for (Ordering ordering : orderingArr) {
            Expression expr = ordering.getExpr();
            n91 n91VarEvaluateFunction$com_google_firebase_firebase_firestore = expr.evaluateFunction$com_google_firebase_firebase_firestore(evaluationContext);
            document.getClass();
            EvaluateResult evaluateResult = (EvaluateResult) n91VarEvaluateFunction$com_google_firebase_firebase_firestore.invoke((MutableDocument) document);
            n91 n91VarEvaluateFunction$com_google_firebase_firebase_firestore2 = expr.evaluateFunction$com_google_firebase_firebase_firestore(evaluationContext);
            document2.getClass();
            EvaluateResult evaluateResult2 = (EvaluateResult) n91VarEvaluateFunction$com_google_firebase_firebase_firestore2.invoke((MutableDocument) document2);
            if (evaluateResult.isError() || evaluateResult.isUnset()) {
                value = Values.NULL_VALUE;
            } else {
                value = evaluateResult.getValue();
                value.getClass();
            }
            if (evaluateResult2.isError() || evaluateResult2.isUnset()) {
                value2 = Values.NULL_VALUE;
            } else {
                value2 = evaluateResult2.getValue();
                value2.getClass();
            }
            int iCompare = Values.compare(value, value2);
            if (iCompare != 0) {
                return ordering.getDir() == Ordering.Direction.ASCENDING ? iCompare : -iCompare;
            }
        }
        return 0;
    }
}
