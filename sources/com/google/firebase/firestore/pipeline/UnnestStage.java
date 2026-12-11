package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.UserDataReader;
import com.google.firestore.p005v1.Value;
import p000.AbstractC2606oe;
import p000.lu2;
import p000.nz1;
import p000.qw3;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class UnnestStage extends Stage<UnnestStage> {
    public static final Companion Companion = new Companion(null);
    private final Selectable selectable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnnestStage(Selectable selectable, InternalOptions internalOptions) {
        super("unnest", internalOptions, null);
        selectable.getClass();
        internalOptions.getClass();
        this.selectable = selectable;
    }

    public static final UnnestStage withField(Selectable selectable) {
        return Companion.withField(selectable);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public qw3 args$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        return AbstractC2606oe.m8078d(new Value[]{this.selectable.toProto$com_google_firebase_firebase_firestore(userDataReader), Expression.Companion.field(this.selectable.getAlias$com_google_firebase_firebase_firestore()).toProto$com_google_firebase_firebase_firestore()});
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public String canonicalId$com_google_firebase_firebase_firestore() {
        throw new lu2("An operation is not implemented: Not yet implemented");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnnestStage)) {
            return false;
        }
        UnnestStage unnestStage = (UnnestStage) obj;
        return nz1.m7903b(this.selectable, unnestStage.selectable) && nz1.m7903b(getOptions$com_google_firebase_firebase_firestore(), unnestStage.getOptions$com_google_firebase_firebase_firestore());
    }

    public int hashCode() {
        return getOptions$com_google_firebase_firebase_firestore().hashCode() + (this.selectable.hashCode() * 31);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public UnnestStage self$com_google_firebase_firebase_firestore(InternalOptions internalOptions) {
        internalOptions.getClass();
        return new UnnestStage(this.selectable, internalOptions);
    }

    public final UnnestStage withIndexField(String str) {
        str.getClass();
        return withOption("index_field", str);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final UnnestStage withField(String str, String str2) {
            str.getClass();
            str2.getClass();
            return new UnnestStage(Expression.Companion.field(str).alias(str2), null, 2, 0 == true ? 1 : 0);
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final UnnestStage withField(Selectable selectable) {
            selectable.getClass();
            return new UnnestStage(selectable, null, 2, 0 == true ? 1 : 0);
        }
    }

    public static final UnnestStage withField(String str, String str2) {
        return Companion.withField(str, str2);
    }

    public /* synthetic */ UnnestStage(Selectable selectable, InternalOptions internalOptions, int i, si0 si0Var) {
        this(selectable, (i & 2) != 0 ? InternalOptions.EMPTY : internalOptions);
    }
}
