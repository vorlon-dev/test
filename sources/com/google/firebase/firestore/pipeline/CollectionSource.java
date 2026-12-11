package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.model.ResourcePath;
import com.google.firebase.firestore.pipeline.evaluation.EvaluationContext;
import com.google.firebase.firestore.remote.RemoteSerializer;
import com.google.firestore.p005v1.Value;
import java.util.ArrayList;
import java.util.List;
import p000.AbstractC2606oe;
import p000.nz1;
import p000.qw3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class CollectionSource extends Stage<CollectionSource> {
    private final ResourcePath path;
    private final RemoteSerializer serializer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionSource(ResourcePath resourcePath, RemoteSerializer remoteSerializer, InternalOptions internalOptions) {
        super("collection", internalOptions, null);
        resourcePath.getClass();
        remoteSerializer.getClass();
        internalOptions.getClass();
        this.path = resourcePath;
        this.serializer = remoteSerializer;
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public qw3 args$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        return AbstractC2606oe.m8078d(new Value[]{Value.newBuilder().setReferenceValue("/" + this.path.canonicalString()).build()});
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public String canonicalId$com_google_firebase_firebase_firestore() {
        return getName$com_google_firebase_firebase_firestore() + '(' + this.path.canonicalString() + ')';
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollectionSource)) {
            return false;
        }
        CollectionSource collectionSource = (CollectionSource) obj;
        return nz1.m7903b(this.path, collectionSource.path) && nz1.m7903b(this.serializer.databaseId(), collectionSource.serializer.databaseId()) && nz1.m7903b(getOptions$com_google_firebase_firebase_firestore(), collectionSource.getOptions$com_google_firebase_firebase_firestore());
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public List<MutableDocument> evaluate$com_google_firebase_firebase_firestore(EvaluationContext evaluationContext, List<MutableDocument> list) {
        evaluationContext.getClass();
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            MutableDocument mutableDocument = (MutableDocument) obj;
            if (mutableDocument.isFoundDocument() && nz1.m7903b(mutableDocument.getKey().getCollectionPath(), this.path)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final ResourcePath getPath$com_google_firebase_firebase_firestore() {
        return this.path;
    }

    public final RemoteSerializer getSerializer$com_google_firebase_firebase_firestore() {
        return this.serializer;
    }

    public int hashCode() {
        return getOptions$com_google_firebase_firebase_firestore().hashCode() + ((this.serializer.databaseId().hashCode() + (this.path.hashCode() * 31)) * 31);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public CollectionSource self$com_google_firebase_firebase_firestore(InternalOptions internalOptions) {
        internalOptions.getClass();
        return new CollectionSource(this.path, this.serializer, internalOptions);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CollectionSource(ResourcePath resourcePath, RemoteSerializer remoteSerializer, CollectionSourceOptions collectionSourceOptions) {
        this(resourcePath, remoteSerializer, collectionSourceOptions.getOptions$com_google_firebase_firebase_firestore());
        resourcePath.getClass();
        remoteSerializer.getClass();
        collectionSourceOptions.getClass();
    }
}
