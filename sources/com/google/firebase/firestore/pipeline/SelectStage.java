package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.model.Values;
import com.google.firestore.p005v1.Value;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import p000.AbstractC2606oe;
import p000.gr3;
import p000.lu2;
import p000.nz1;
import p000.qw3;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class SelectStage extends Stage<SelectStage> {
    public static final Companion Companion = new Companion(null);
    private final Selectable[] fields;

    private SelectStage(Selectable[] selectableArr, InternalOptions internalOptions) {
        super("select", internalOptions, null);
        this.fields = selectableArr;
    }

    /* JADX INFO: renamed from: of */
    public static final SelectStage m2461of(Selectable selectable, Object... objArr) {
        return Companion.m2463of(selectable, objArr);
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
        if (!(obj instanceof SelectStage)) {
            return false;
        }
        SelectStage selectStage = (SelectStage) obj;
        return Arrays.equals(this.fields, selectStage.fields) && nz1.m7903b(getOptions$com_google_firebase_firebase_firestore(), selectStage.getOptions$com_google_firebase_firebase_firestore());
    }

    public final Selectable[] getFields$com_google_firebase_firebase_firestore() {
        return this.fields;
    }

    public int hashCode() {
        return getOptions$com_google_firebase_firebase_firestore().hashCode() + (Arrays.hashCode(this.fields) * 31);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public SelectStage self$com_google_firebase_firebase_firestore(InternalOptions internalOptions) {
        internalOptions.getClass();
        return new SelectStage(this.fields, internalOptions);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        /* JADX INFO: renamed from: of */
        public final SelectStage m2463of(Selectable selectable, Object... objArr) {
            selectable.getClass();
            objArr.getClass();
            gr3 gr3Var = new gr3(2);
            ArrayList arrayList = (ArrayList) gr3Var.f6099b;
            gr3Var.m4287m(selectable);
            Selectable.Companion companion = Selectable.Companion;
            ArrayList arrayList2 = new ArrayList(objArr.length);
            for (Object obj : objArr) {
                arrayList2.add(companion.toSelectable(obj));
            }
            gr3Var.m4288p(arrayList2.toArray(new Selectable[0]));
            return new SelectStage((Selectable[]) arrayList.toArray(new Selectable[arrayList.size()]), InternalOptions.EMPTY, null);
        }

        private Companion() {
        }

        /* JADX INFO: renamed from: of */
        public final SelectStage m2464of(String str, Object... objArr) {
            str.getClass();
            objArr.getClass();
            return m2463of(Expression.Companion.field(str), Arrays.copyOf(objArr, objArr.length));
        }
    }

    /* JADX INFO: renamed from: of */
    public static final SelectStage m2462of(String str, Object... objArr) {
        return Companion.m2464of(str, objArr);
    }

    public /* synthetic */ SelectStage(Selectable[] selectableArr, InternalOptions internalOptions, si0 si0Var) {
        this(selectableArr, internalOptions);
    }
}
