package com.google.firebase.firestore;

import com.google.firebase.C0618a;
import com.google.firebase.firestore.model.DatabaseId;
import com.google.firebase.firestore.model.ResourcePath;
import com.google.firebase.firestore.pipeline.AliasedAggregate;
import com.google.firebase.firestore.pipeline.CollectionGroupOptions;
import com.google.firebase.firestore.pipeline.CollectionGroupSource;
import com.google.firebase.firestore.pipeline.CollectionSource;
import com.google.firebase.firestore.pipeline.CollectionSourceOptions;
import com.google.firebase.firestore.pipeline.DatabaseSource;
import com.google.firebase.firestore.pipeline.DocumentsSource;
import com.google.firebase.firestore.pipeline.InternalOptions;
import com.google.firebase.firestore.pipeline.SubcollectionSource;
import com.google.firebase.firestore.remote.RemoteSerializer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p000.C0522cg;
import p000.h10;
import p000.j10;
import p000.nz1;
import p000.si0;
import p000.x11;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class PipelineSource {
    public static final Companion Companion = new Companion(null);
    private final FirebaseFirestore firestore;

    public PipelineSource(FirebaseFirestore firebaseFirestore) {
        firebaseFirestore.getClass();
        this.firestore = firebaseFirestore;
    }

    public static final Pipeline subcollection(SubcollectionSource subcollectionSource) {
        return Companion.subcollection(subcollectionSource);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003e  */
    /* JADX WARN: Code duplicated, block: B:9:0x002b  */
    public final Pipeline collection(CollectionReference collectionReference, CollectionSourceOptions collectionSourceOptions) {
        String str;
        String str2;
        collectionReference.getClass();
        collectionSourceOptions.getClass();
        if (nz1.m7903b(collectionReference.firestore.getDatabaseId(), this.firestore.getDatabaseId())) {
            C0618a app = collectionReference.firestore.getApp();
            if (app != null) {
                app.m2200a();
                x11 x11Var = app.f2643c;
                if (x11Var != null) {
                    str = x11Var.f18667h;
                } else {
                    str = null;
                }
            } else {
                str = null;
            }
            C0618a app2 = this.firestore.getApp();
            if (app2 != null) {
                app2.m2200a();
                x11 x11Var2 = app2.f2643c;
                if (x11Var2 != null) {
                    str2 = x11Var2.f18667h;
                } else {
                    str2 = null;
                }
            } else {
                str2 = null;
            }
            if (nz1.m7903b(str, str2)) {
                FirebaseFirestore firebaseFirestore = this.firestore;
                UserDataReader userDataReader = firebaseFirestore.getUserDataReader();
                ResourcePath resourcePathFromString = ResourcePath.fromString(collectionReference.getPath());
                resourcePathFromString.getClass();
                return new Pipeline(firebaseFirestore, userDataReader, new CollectionSource(resourcePathFromString, new RemoteSerializer(this.firestore.getDatabaseId()), collectionSourceOptions));
            }
        }
        C0522cg.m1952l("Invalid CollectionReference. The Firestore instance of the CollectionReference must match the Firestore instance of the PipelineSource.");
        return null;
    }

    public final Pipeline collectionGroup(String str, CollectionGroupOptions collectionGroupOptions) {
        str.getClass();
        collectionGroupOptions.getClass();
        FirebaseFirestore firebaseFirestore = this.firestore;
        return new Pipeline(firebaseFirestore, firebaseFirestore.getUserDataReader(), new CollectionGroupSource(str, collectionGroupOptions));
    }

    public final Pipeline createFrom(AggregateQuery aggregateQuery) {
        aggregateQuery.getClass();
        List<AggregateField> aggregateFields = aggregateQuery.getAggregateFields();
        aggregateFields.getClass();
        Query query = aggregateQuery.getQuery();
        query.getClass();
        Pipeline pipelineCreateFrom = createFrom(query);
        AliasedAggregate pipeline = ((AggregateField) h10.m4361C0(aggregateFields)).toPipeline();
        pipeline.getClass();
        List listM4395y0 = h10.m4395y0(aggregateFields);
        ArrayList arrayList = new ArrayList(j10.m6215t0(listM4395y0, 10));
        Iterator it = listM4395y0.iterator();
        while (it.hasNext()) {
            arrayList.add(((AggregateField) it.next()).toPipeline());
        }
        AliasedAggregate[] aliasedAggregateArr = (AliasedAggregate[]) arrayList.toArray(new AliasedAggregate[0]);
        return pipelineCreateFrom.aggregate(pipeline, (AliasedAggregate[]) Arrays.copyOf(aliasedAggregateArr, aliasedAggregateArr.length));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pipeline database() {
        FirebaseFirestore firebaseFirestore = this.firestore;
        return new Pipeline(firebaseFirestore, firebaseFirestore.getUserDataReader(), new DatabaseSource(null, 1, 0 == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pipeline documents(DocumentReference... documentReferenceArr) {
        documentReferenceArr.getClass();
        DatabaseId databaseId = this.firestore.getDatabaseId();
        databaseId.getClass();
        int length = documentReferenceArr.length;
        int i = 0;
        while (true) {
            InternalOptions internalOptions = null;
            Object[] objArr = 0;
            if (i >= length) {
                FirebaseFirestore firebaseFirestore = this.firestore;
                UserDataReader userDataReader = firebaseFirestore.getUserDataReader();
                ArrayList arrayList = new ArrayList(documentReferenceArr.length);
                for (DocumentReference documentReference : documentReferenceArr) {
                    arrayList.add(ResourcePath.fromString(documentReference.getPath()));
                }
                return new Pipeline(firebaseFirestore, userDataReader, new DocumentsSource((ResourcePath[]) arrayList.toArray(new ResourcePath[0]), internalOptions, 2, objArr == true ? 1 : 0));
            }
            if (!nz1.m7903b(documentReferenceArr[i].getFirestore().getDatabaseId(), databaseId)) {
                C0522cg.m1952l("Provided document reference is from a different Firestore instance.");
                return null;
            }
            i++;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final Pipeline subcollection(String str) {
            str.getClass();
            return new Pipeline((FirebaseFirestore) null, (UserDataReader) null, SubcollectionSource.Companion.m2469of(str));
        }

        private Companion() {
        }

        public final Pipeline subcollection(SubcollectionSource subcollectionSource) {
            subcollectionSource.getClass();
            return new Pipeline((FirebaseFirestore) null, (UserDataReader) null, subcollectionSource);
        }
    }

    public static final Pipeline subcollection(String str) {
        return Companion.subcollection(str);
    }

    public final Pipeline collectionGroup(String str) {
        str.getClass();
        return collectionGroup(str, new CollectionGroupOptions());
    }

    public final Pipeline createFrom(Query query) {
        query.getClass();
        if (nz1.m7903b(query.firestore.getDatabaseId(), this.firestore.getDatabaseId())) {
            com.google.firebase.firestore.core.Query query2 = query.query;
            FirebaseFirestore firebaseFirestore = this.firestore;
            Pipeline pipeline = query2.toPipeline(firebaseFirestore, firebaseFirestore.getUserDataReader());
            pipeline.getClass();
            return pipeline;
        }
        C0522cg.m1952l("Provided query is from a different Firestore instance.");
        return null;
    }

    public final Pipeline documents(String... strArr) {
        strArr.getClass();
        FirebaseFirestore firebaseFirestore = this.firestore;
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(firebaseFirestore.document(str));
        }
        DocumentReference[] documentReferenceArr = (DocumentReference[]) arrayList.toArray(new DocumentReference[0]);
        return documents((DocumentReference[]) Arrays.copyOf(documentReferenceArr, documentReferenceArr.length));
    }

    public final Pipeline collection(CollectionReference collectionReference) {
        collectionReference.getClass();
        return collection(collectionReference, new CollectionSourceOptions());
    }

    public final Pipeline collection(String str) {
        str.getClass();
        CollectionReference collectionReferenceCollection = this.firestore.collection(str);
        collectionReferenceCollection.getClass();
        return collection(collectionReferenceCollection);
    }
}
