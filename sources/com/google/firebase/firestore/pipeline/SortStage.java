package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.model.Document;
import com.google.firebase.firestore.model.DocumentKey;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.pipeline.evaluation.EvaluationContext;
import com.google.firestore.p005v1.Value;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import p000.AbstractC2606oe;
import p000.h10;
import p000.nz1;
import p000.qw3;
import p000.rd2;
import p000.si0;
import p000.tw3;
import p000.wk3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class SortStage extends Stage<SortStage> {
    private final Ordering[] orders;
    public static final Companion Companion = new Companion(null);
    private static final SortStage BY_DOCUMENT_ID = new SortStage(new Ordering[]{Field.DOCUMENT_ID.ascending()}, 0 == true ? 1 : 0, 2, 0 == true ? 1 : 0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SortStage(Ordering[] orderingArr, InternalOptions internalOptions) {
        super("sort", internalOptions, null);
        orderingArr.getClass();
        internalOptions.getClass();
        this.orders = orderingArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Value args$lambda$1(UserDataReader userDataReader, Ordering ordering) {
        ordering.getClass();
        return ordering.toProto$com_google_firebase_firebase_firestore(userDataReader);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence canonicalId$lambda$0(Ordering ordering) {
        ordering.getClass();
        return ordering.canonicalId$com_google_firebase_firebase_firestore();
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public qw3 args$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        return tw3.m10161T(AbstractC2606oe.m8078d(this.orders), new wk3(userDataReader, 1));
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public String canonicalId$com_google_firebase_firebase_firestore() {
        return getName$com_google_firebase_firebase_firestore() + '(' + AbstractC2606oe.m8058M(this.orders, ",", new rd2(17), 30) + ')';
    }

    public final Comparator<Document> comparator$com_google_firebase_firebase_firestore(EvaluationContext evaluationContext) {
        evaluationContext.getClass();
        return StageKt.comparatorFromOrderings(evaluationContext, this.orders);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SortStage)) {
            return false;
        }
        SortStage sortStage = (SortStage) obj;
        return Arrays.equals(this.orders, sortStage.orders) && nz1.m7903b(getOptions$com_google_firebase_firebase_firestore(), sortStage.getOptions$com_google_firebase_firebase_firestore());
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public List<MutableDocument> evaluate$com_google_firebase_firebase_firestore(EvaluationContext evaluationContext, List<MutableDocument> list) {
        evaluationContext.getClass();
        list.getClass();
        return h10.m4381W0(list, comparator$com_google_firebase_firebase_firestore(evaluationContext));
    }

    public final Ordering[] getOrders() {
        return this.orders;
    }

    public int hashCode() {
        return getOptions$com_google_firebase_firebase_firestore().hashCode() + (Arrays.hashCode(this.orders) * 31);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public SortStage self$com_google_firebase_firebase_firestore(InternalOptions internalOptions) {
        internalOptions.getClass();
        return new SortStage(this.orders, internalOptions);
    }

    public final SortStage withStableOrdering$com_google_firebase_firebase_firestore() {
        Ordering[] orderingArr = this.orders;
        int length = orderingArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            Expression expr = orderingArr[i].getExpr();
            Field field = expr instanceof Field ? (Field) expr : null;
            if (nz1.m7903b(field != null ? field.getAlias$com_google_firebase_firebase_firestore() : null, DocumentKey.KEY_FIELD_NAME)) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            return this;
        }
        Ordering[] orderingArr2 = this.orders;
        orderingArr2.getClass();
        List listAsList = Arrays.asList(orderingArr2);
        listAsList.getClass();
        return new SortStage((Ordering[]) h10.m4373O0(listAsList, Field.DOCUMENT_ID.ascending()).toArray(new Ordering[0]), getOptions$com_google_firebase_firebase_firestore());
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final SortStage getBY_DOCUMENT_ID$com_google_firebase_firebase_firestore() {
            return SortStage.BY_DOCUMENT_ID;
        }

        private Companion() {
        }
    }

    public /* synthetic */ SortStage(Ordering[] orderingArr, InternalOptions internalOptions, int i, si0 si0Var) {
        this(orderingArr, (i & 2) != 0 ? InternalOptions.EMPTY : internalOptions);
    }
}
