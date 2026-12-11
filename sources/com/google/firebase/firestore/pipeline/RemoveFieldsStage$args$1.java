package com.google.firebase.firestore.pipeline;

import com.google.firestore.p005v1.Value;
import p000.n91;
import p000.oa1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public /* synthetic */ class RemoveFieldsStage$args$1 extends oa1 implements n91 {
    public static final RemoveFieldsStage$args$1 INSTANCE = new RemoveFieldsStage$args$1();

    public RemoveFieldsStage$args$1() {
        super(1, Field.class, "toProto", "toProto$com_google_firebase_firebase_firestore()Lcom/google/firestore/v1/Value;", 0);
    }

    @Override // p000.n91
    public final Value invoke(Field field) {
        field.getClass();
        return field.toProto$com_google_firebase_firebase_firestore();
    }
}
