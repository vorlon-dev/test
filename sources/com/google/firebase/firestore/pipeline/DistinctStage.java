package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.model.Values;
import com.google.firestore.p005v1.Value;
import java.util.Arrays;
import java.util.Map;
import p000.AbstractC2606oe;
import p000.lu2;
import p000.nz1;
import p000.qw3;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class DistinctStage extends Stage<DistinctStage> {
    private final Selectable[] groups;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DistinctStage(Selectable[] selectableArr, InternalOptions internalOptions) {
        super("distinct", internalOptions, null);
        selectableArr.getClass();
        internalOptions.getClass();
        this.groups = selectableArr;
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public qw3 args$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        return AbstractC2606oe.m8078d(new Value[]{Values.encodeValue((Map<String, Value>) StageKt.associateWithoutDuplications(this.groups, userDataReader))});
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public String canonicalId$com_google_firebase_firebase_firestore() {
        throw new lu2("An operation is not implemented: Not yet implemented");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DistinctStage)) {
            return false;
        }
        DistinctStage distinctStage = (DistinctStage) obj;
        return Arrays.equals(this.groups, distinctStage.groups) && nz1.m7903b(getOptions$com_google_firebase_firebase_firestore(), distinctStage.getOptions$com_google_firebase_firebase_firestore());
    }

    public int hashCode() {
        return getOptions$com_google_firebase_firebase_firestore().hashCode() + (Arrays.hashCode(this.groups) * 31);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public DistinctStage self$com_google_firebase_firebase_firestore(InternalOptions internalOptions) {
        internalOptions.getClass();
        return new DistinctStage(this.groups, internalOptions);
    }

    public /* synthetic */ DistinctStage(Selectable[] selectableArr, InternalOptions internalOptions, int i, si0 si0Var) {
        this(selectableArr, (i & 2) != 0 ? InternalOptions.EMPTY : internalOptions);
    }
}
