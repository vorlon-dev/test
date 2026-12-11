package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.model.Values;
import com.google.firebase.firestore.pipeline.evaluation.EvaluationContext;
import com.google.firestore.p005v1.Value;
import java.util.ArrayList;
import java.util.List;
import p000.AbstractC2606oe;
import p000.ba0;
import p000.nz1;
import p000.qw3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class CollectionGroupSource extends Stage<CollectionGroupSource> {
    private final String collectionId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionGroupSource(String str, InternalOptions internalOptions) {
        super("collection_group", internalOptions, null);
        str.getClass();
        internalOptions.getClass();
        this.collectionId = str;
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public qw3 args$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        return AbstractC2606oe.m8078d(new Value[]{Value.newBuilder().setReferenceValue("").build(), Values.encodeValue(this.collectionId)});
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public String canonicalId$com_google_firebase_firebase_firestore() {
        StringBuilder sb = new StringBuilder();
        sb.append(getName$com_google_firebase_firebase_firestore());
        sb.append('(');
        return ba0.m1379r(sb, this.collectionId, ')');
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollectionGroupSource)) {
            return false;
        }
        CollectionGroupSource collectionGroupSource = (CollectionGroupSource) obj;
        return nz1.m7903b(this.collectionId, collectionGroupSource.collectionId) && nz1.m7903b(getOptions$com_google_firebase_firebase_firestore(), collectionGroupSource.getOptions$com_google_firebase_firebase_firestore());
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public List<MutableDocument> evaluate$com_google_firebase_firebase_firestore(EvaluationContext evaluationContext, List<MutableDocument> list) {
        evaluationContext.getClass();
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            MutableDocument mutableDocument = (MutableDocument) obj;
            if (mutableDocument.isFoundDocument() && nz1.m7903b(mutableDocument.getKey().getCollectionGroup(), this.collectionId)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final String getCollectionId() {
        return this.collectionId;
    }

    public int hashCode() {
        return getOptions$com_google_firebase_firebase_firestore().hashCode() + (this.collectionId.hashCode() * 31);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public CollectionGroupSource self$com_google_firebase_firebase_firestore(InternalOptions internalOptions) {
        internalOptions.getClass();
        return new CollectionGroupSource(this.collectionId, internalOptions);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CollectionGroupSource(String str, CollectionGroupOptions collectionGroupOptions) {
        this(str, collectionGroupOptions.getOptions$com_google_firebase_firebase_firestore());
        str.getClass();
        collectionGroupOptions.getClass();
    }
}
