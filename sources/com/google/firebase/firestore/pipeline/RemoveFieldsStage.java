package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.UserDataReader;
import java.util.Arrays;
import p000.AbstractC2606oe;
import p000.a34;
import p000.lu2;
import p000.nz1;
import p000.qw3;
import p000.si0;
import p000.tw3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class RemoveFieldsStage extends Stage<RemoveFieldsStage> {
    private final Field[] fields;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoveFieldsStage(Field[] fieldArr, InternalOptions internalOptions) {
        super("remove_fields", internalOptions, null);
        fieldArr.getClass();
        internalOptions.getClass();
        this.fields = fieldArr;
        for (Field field : fieldArr) {
            String alias$com_google_firebase_firebase_firestore = field.getAlias$com_google_firebase_firebase_firestore();
            Field field2 = Field.DOCUMENT_ID;
            if (nz1.m7903b(alias$com_google_firebase_firebase_firestore, field2.getAlias$com_google_firebase_firebase_firestore())) {
                a34.m136i(field2.getAlias$com_google_firebase_firebase_firestore(), " is required", "Alias ");
                throw null;
            }
            Field field3 = Field.CREATE_TIME;
            if (nz1.m7903b(alias$com_google_firebase_firebase_firestore, field3.getAlias$com_google_firebase_firebase_firestore())) {
                a34.m136i(field3.getAlias$com_google_firebase_firebase_firestore(), " is required", "Alias ");
                throw null;
            }
            Field field4 = Field.UPDATE_TIME;
            if (nz1.m7903b(alias$com_google_firebase_firebase_firestore, field4.getAlias$com_google_firebase_firebase_firestore())) {
                a34.m136i(field4.getAlias$com_google_firebase_firebase_firestore(), " is required", "Alias ");
                throw null;
            }
        }
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public qw3 args$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        return tw3.m10161T(AbstractC2606oe.m8078d(this.fields), RemoveFieldsStage$args$1.INSTANCE);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public String canonicalId$com_google_firebase_firebase_firestore() {
        throw new lu2("An operation is not implemented: Not yet implemented");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RemoveFieldsStage)) {
            return false;
        }
        RemoveFieldsStage removeFieldsStage = (RemoveFieldsStage) obj;
        return Arrays.equals(this.fields, removeFieldsStage.fields) && nz1.m7903b(getOptions$com_google_firebase_firebase_firestore(), removeFieldsStage.getOptions$com_google_firebase_firebase_firestore());
    }

    public int hashCode() {
        return getOptions$com_google_firebase_firebase_firestore().hashCode() + (Arrays.hashCode(this.fields) * 31);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public RemoveFieldsStage self$com_google_firebase_firebase_firestore(InternalOptions internalOptions) {
        internalOptions.getClass();
        return new RemoveFieldsStage(this.fields, internalOptions);
    }

    public /* synthetic */ RemoveFieldsStage(Field[] fieldArr, InternalOptions internalOptions, int i, si0 si0Var) {
        this(fieldArr, (i & 2) != 0 ? InternalOptions.EMPTY : internalOptions);
    }
}
