package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.model.Values;
import com.google.firestore.p005v1.Value;
import java.util.Arrays;
import java.util.Map;
import p000.AbstractC2606oe;
import p000.a34;
import p000.lu2;
import p000.nz1;
import p000.qw3;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class AddFieldsStage extends Stage<AddFieldsStage> {
    private final Selectable[] fields;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddFieldsStage(Selectable[] selectableArr, InternalOptions internalOptions) {
        super("add_fields", internalOptions, null);
        selectableArr.getClass();
        internalOptions.getClass();
        this.fields = selectableArr;
        for (Selectable selectable : selectableArr) {
            String alias$com_google_firebase_firebase_firestore = selectable.getAlias$com_google_firebase_firebase_firestore();
            Field field = Field.DOCUMENT_ID;
            if (nz1.m7903b(alias$com_google_firebase_firebase_firestore, field.getAlias$com_google_firebase_firebase_firestore())) {
                a34.m136i(field.getAlias$com_google_firebase_firebase_firestore(), " is reserved", "Alias ");
                throw null;
            }
            Field field2 = Field.CREATE_TIME;
            if (nz1.m7903b(alias$com_google_firebase_firebase_firestore, field2.getAlias$com_google_firebase_firebase_firestore())) {
                a34.m136i(field2.getAlias$com_google_firebase_firebase_firestore(), " is reserved", "Alias ");
                throw null;
            }
            Field field3 = Field.UPDATE_TIME;
            if (nz1.m7903b(alias$com_google_firebase_firebase_firestore, field3.getAlias$com_google_firebase_firebase_firestore())) {
                a34.m136i(field3.getAlias$com_google_firebase_firebase_firestore(), " is reserved", "Alias ");
                throw null;
            }
        }
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public qw3 args$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        return AbstractC2606oe.m8078d(new Value[]{Values.encodeValue((Map<String, Value>) StageKt.associateWithoutDuplications(this.fields, userDataReader))});
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public String canonicalId$com_google_firebase_firebase_firestore() {
        throw new lu2("An operation is not implemented: Not yet implemented");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddFieldsStage)) {
            return false;
        }
        AddFieldsStage addFieldsStage = (AddFieldsStage) obj;
        return Arrays.equals(this.fields, addFieldsStage.fields) && nz1.m7903b(getOptions$com_google_firebase_firebase_firestore(), addFieldsStage.getOptions$com_google_firebase_firebase_firestore());
    }

    public int hashCode() {
        return getOptions$com_google_firebase_firebase_firestore().hashCode() + (Arrays.hashCode(this.fields) * 31);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public AddFieldsStage self$com_google_firebase_firebase_firestore(InternalOptions internalOptions) {
        internalOptions.getClass();
        return new AddFieldsStage(this.fields, internalOptions);
    }

    public /* synthetic */ AddFieldsStage(Selectable[] selectableArr, InternalOptions internalOptions, int i, si0 si0Var) {
        this(selectableArr, (i & 2) != 0 ? InternalOptions.EMPTY : internalOptions);
    }
}
