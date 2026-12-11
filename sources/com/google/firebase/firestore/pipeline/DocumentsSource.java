package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.model.ResourcePath;
import com.google.firebase.firestore.model.Values;
import com.google.firebase.firestore.pipeline.evaluation.EvaluationContext;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import p000.AbstractC2606oe;
import p000.C2465le;
import p000.ba0;
import p000.bb4;
import p000.h10;
import p000.j10;
import p000.jh2;
import p000.nz1;
import p000.qw3;
import p000.si0;
import p000.tw3;
import p000.w52;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class DocumentsSource extends Stage<DocumentsSource> {
    private final w52 docKeySet$delegate;
    private final ResourcePath[] documents;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DocumentsSource(ResourcePath[] resourcePathArr, InternalOptions internalOptions) {
        super("documents", internalOptions, null);
        resourcePathArr.getClass();
        internalOptions.getClass();
        this.documents = resourcePathArr;
        this.docKeySet$delegate = new bb4(new C2465le(this, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HashSet docKeySet_delegate$lambda$1(DocumentsSource documentsSource) {
        ResourcePath[] resourcePathArr = documentsSource.documents;
        ArrayList arrayList = new ArrayList(resourcePathArr.length);
        for (ResourcePath resourcePath : resourcePathArr) {
            arrayList.add(resourcePath.canonicalString());
        }
        HashSet hashSet = new HashSet(jh2.m6505K(j10.m6215t0(arrayList, 12)));
        h10.m4384Z0(arrayList, hashSet);
        return hashSet;
    }

    private final HashSet<String> getDocKeySet() {
        return (HashSet) this.docKeySet$delegate.getValue();
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public qw3 args$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        return tw3.m10161T(AbstractC2606oe.m8078d(this.documents), new DocumentsSource$args$1(Values.INSTANCE));
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public String canonicalId$com_google_firebase_firebase_firestore() {
        ResourcePath[] resourcePathArr = this.documents;
        resourcePathArr.getClass();
        if (resourcePathArr.length != 0) {
            resourcePathArr = (Comparable[]) Arrays.copyOf(resourcePathArr, resourcePathArr.length);
            if (resourcePathArr.length > 1) {
                Arrays.sort(resourcePathArr);
            }
        }
        List listAsList = Arrays.asList(resourcePathArr);
        listAsList.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(getName$com_google_firebase_firebase_firestore());
        sb.append('(');
        return ba0.m1379r(sb, h10.m4367I0(listAsList, ",", null, null, null, 62), ')');
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DocumentsSource)) {
            return false;
        }
        DocumentsSource documentsSource = (DocumentsSource) obj;
        return Arrays.equals(this.documents, documentsSource.documents) && nz1.m7903b(getOptions$com_google_firebase_firebase_firestore(), documentsSource.getOptions$com_google_firebase_firebase_firestore());
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public List<MutableDocument> evaluate$com_google_firebase_firebase_firestore(EvaluationContext evaluationContext, List<MutableDocument> list) {
        evaluationContext.getClass();
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            MutableDocument mutableDocument = (MutableDocument) obj;
            if (mutableDocument.isFoundDocument() && getDocKeySet().contains(mutableDocument.getKey().getPath().canonicalString())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final ResourcePath[] getDocuments() {
        return this.documents;
    }

    public int hashCode() {
        return getOptions$com_google_firebase_firebase_firestore().hashCode() + (Arrays.hashCode(this.documents) * 31);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public DocumentsSource self$com_google_firebase_firebase_firestore(InternalOptions internalOptions) {
        internalOptions.getClass();
        return new DocumentsSource(this.documents, internalOptions);
    }

    public /* synthetic */ DocumentsSource(ResourcePath[] resourcePathArr, InternalOptions internalOptions, int i, si0 si0Var) {
        this(resourcePathArr, (i & 2) != 0 ? InternalOptions.EMPTY : internalOptions);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DocumentsSource(ResourcePath[] resourcePathArr) {
        this(resourcePathArr, null, 2, 0 == true ? 1 : 0);
        resourcePathArr.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DocumentsSource(String str) {
        this(new ResourcePath[]{ResourcePath.fromString(str)}, null, 2, 0 == true ? 1 : 0);
        str.getClass();
    }
}
