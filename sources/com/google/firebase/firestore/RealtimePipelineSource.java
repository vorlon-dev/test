package com.google.firebase.firestore;

import com.google.firebase.firestore.model.ResourcePath;
import com.google.firebase.firestore.pipeline.CollectionGroupOptions;
import com.google.firebase.firestore.pipeline.CollectionGroupSource;
import com.google.firebase.firestore.pipeline.CollectionSource;
import com.google.firebase.firestore.pipeline.CollectionSourceOptions;
import com.google.firebase.firestore.remote.RemoteSerializer;
import p000.C0522cg;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class RealtimePipelineSource {
    private final FirebaseFirestore firestore;

    public RealtimePipelineSource(FirebaseFirestore firebaseFirestore) {
        firebaseFirestore.getClass();
        this.firestore = firebaseFirestore;
    }

    public final RealtimePipeline collection(CollectionReference collectionReference) {
        collectionReference.getClass();
        ResourcePath resourcePathFromString = ResourcePath.fromString(collectionReference.getPath());
        resourcePathFromString.getClass();
        return collection$com_google_firebase_firebase_firestore(new CollectionSource(resourcePathFromString, new RemoteSerializer(this.firestore.getDatabaseId()), new CollectionSourceOptions()));
    }

    public final RealtimePipeline collection$com_google_firebase_firebase_firestore(CollectionSource collectionSource) {
        collectionSource.getClass();
        if (!nz1.m7903b(collectionSource.getSerializer$com_google_firebase_firebase_firestore().databaseId(), this.firestore.getDatabaseId())) {
            C0522cg.m1952l("Provided collection is from a different Firestore instance.");
            return null;
        }
        FirebaseFirestore firebaseFirestore = this.firestore;
        RemoteSerializer remoteSerializer = new RemoteSerializer(firebaseFirestore.getDatabaseId());
        UserDataReader userDataReader = this.firestore.getUserDataReader();
        userDataReader.getClass();
        return new RealtimePipeline(firebaseFirestore, remoteSerializer, userDataReader, collectionSource);
    }

    public final RealtimePipeline collectionGroup(String str) {
        str.getClass();
        return collectionGroup$com_google_firebase_firebase_firestore(new CollectionGroupSource(str, new CollectionGroupOptions()));
    }

    public final RealtimePipeline collectionGroup$com_google_firebase_firebase_firestore(CollectionGroupSource collectionGroupSource) {
        collectionGroupSource.getClass();
        FirebaseFirestore firebaseFirestore = this.firestore;
        RemoteSerializer remoteSerializer = new RemoteSerializer(firebaseFirestore.getDatabaseId());
        UserDataReader userDataReader = this.firestore.getUserDataReader();
        userDataReader.getClass();
        return new RealtimePipeline(firebaseFirestore, remoteSerializer, userDataReader, collectionGroupSource);
    }

    public final RealtimePipeline convertFrom(Query query) {
        query.getClass();
        if (!nz1.m7903b(query.firestore.getDatabaseId(), this.firestore.getDatabaseId())) {
            C0522cg.m1952l("Provided query is from a different Firestore instance.");
            return null;
        }
        com.google.firebase.firestore.core.Query query2 = query.query;
        FirebaseFirestore firebaseFirestore = this.firestore;
        RealtimePipeline realtimePipeline = query2.toRealtimePipeline(firebaseFirestore, firebaseFirestore.getUserDataReader());
        realtimePipeline.getClass();
        return realtimePipeline;
    }

    public final RealtimePipeline collection(String str) {
        str.getClass();
        CollectionReference collectionReferenceCollection = this.firestore.collection(str);
        collectionReferenceCollection.getClass();
        return collection(collectionReferenceCollection);
    }
}
