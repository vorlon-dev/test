package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.model.Values;
import com.google.firebase.firestore.pipeline.evaluation.EvaluationContext;
import com.google.firestore.p005v1.Value;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p000.AbstractC2606oe;
import p000.C0522cg;
import p000.ba0;
import p000.h10;
import p000.jd1;
import p000.mr0;
import p000.nz1;
import p000.qw3;
import p000.si0;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class LimitStage extends Stage<LimitStage> {
    private final int limit;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LimitStage(int i, InternalOptions internalOptions) {
        super("limit", internalOptions, null);
        internalOptions.getClass();
        this.limit = i;
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public qw3 args$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        return AbstractC2606oe.m8078d(new Value[]{Values.encodeValue(this.limit)});
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public String canonicalId$com_google_firebase_firebase_firestore() {
        StringBuilder sb = new StringBuilder();
        sb.append(getName$com_google_firebase_firebase_firestore());
        sb.append('(');
        return ba0.m1378q(sb, this.limit, ')');
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LimitStage)) {
            return false;
        }
        LimitStage limitStage = (LimitStage) obj;
        return this.limit == limitStage.limit && nz1.m7903b(getOptions$com_google_firebase_firebase_firestore(), limitStage.getOptions$com_google_firebase_firebase_firestore());
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public List<MutableDocument> evaluate$com_google_firebase_firebase_firestore(EvaluationContext evaluationContext, List<MutableDocument> list) {
        evaluationContext.getClass();
        list.getClass();
        int i = this.limit;
        if (i > 0) {
            return h10.m4382X0(i, list);
        }
        if (i < 0) {
            if (i < 0) {
                C0522cg.m1951k(vc4.m10662o(i, "Requested element count ", " is less than zero."));
                return null;
            }
            if (i != 0) {
                int size = list.size();
                if (i >= size) {
                    return h10.m4386b1(list);
                }
                if (i == 1) {
                    return jd1.m6413S(h10.m4368J0(list));
                }
                ArrayList arrayList = new ArrayList(i);
                if (list instanceof RandomAccess) {
                    for (int i2 = size - i; i2 < size; i2++) {
                        arrayList.add(list.get(i2));
                    }
                } else {
                    ListIterator<MutableDocument> listIterator = list.listIterator(size - i);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        }
        return mr0.f10746a;
    }

    public final int getLimit() {
        return this.limit;
    }

    public int hashCode() {
        return getOptions$com_google_firebase_firebase_firestore().hashCode() + (this.limit * 31);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public LimitStage self$com_google_firebase_firebase_firestore(InternalOptions internalOptions) {
        internalOptions.getClass();
        return new LimitStage(this.limit, internalOptions);
    }

    public /* synthetic */ LimitStage(int i, InternalOptions internalOptions, int i2, si0 si0Var) {
        this(i, (i2 & 2) != 0 ? InternalOptions.EMPTY : internalOptions);
    }
}
