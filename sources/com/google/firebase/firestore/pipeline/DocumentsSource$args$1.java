package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.model.ResourcePath;
import com.google.firebase.firestore.model.Values;
import com.google.firestore.p005v1.Value;
import p000.n91;
import p000.oa1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public /* synthetic */ class DocumentsSource$args$1 extends oa1 implements n91 {
    public DocumentsSource$args$1(Object obj) {
        super(1, obj, Values.class, "encodeValue", "encodeValue(Lcom/google/firebase/firestore/model/ResourcePath;)Lcom/google/firestore/v1/Value;", 0);
    }

    @Override // p000.n91
    public final Value invoke(ResourcePath resourcePath) {
        resourcePath.getClass();
        return Values.encodeValue(resourcePath);
    }
}
