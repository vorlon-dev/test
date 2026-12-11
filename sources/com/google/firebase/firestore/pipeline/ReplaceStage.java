package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.model.Values;
import com.google.firestore.p005v1.Value;
import p000.AbstractC2606oe;
import p000.lu2;
import p000.nz1;
import p000.qw3;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ReplaceStage extends Stage<ReplaceStage> {
    private final Expression mapValue;
    private final Mode mode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplaceStage(Expression expression, Mode mode, InternalOptions internalOptions) {
        super("replace_with", internalOptions, null);
        expression.getClass();
        mode.getClass();
        internalOptions.getClass();
        this.mapValue = expression;
        this.mode = mode;
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public qw3 args$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        return AbstractC2606oe.m8078d(new Value[]{this.mapValue.toProto$com_google_firebase_firebase_firestore(userDataReader), this.mode.getProto$com_google_firebase_firebase_firestore()});
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public String canonicalId$com_google_firebase_firebase_firestore() {
        throw new lu2("An operation is not implemented: Not yet implemented");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReplaceStage)) {
            return false;
        }
        ReplaceStage replaceStage = (ReplaceStage) obj;
        return nz1.m7903b(this.mapValue, replaceStage.mapValue) && nz1.m7903b(this.mode, replaceStage.mode) && nz1.m7903b(getOptions$com_google_firebase_firebase_firestore(), replaceStage.getOptions$com_google_firebase_firebase_firestore());
    }

    public int hashCode() {
        return getOptions$com_google_firebase_firebase_firestore().hashCode() + ((this.mode.hashCode() + (this.mapValue.hashCode() * 31)) * 31);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public ReplaceStage self$com_google_firebase_firebase_firestore(InternalOptions internalOptions) {
        internalOptions.getClass();
        return new ReplaceStage(this.mapValue, this.mode, internalOptions);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Mode {
        public static final Companion Companion = new Companion(null);
        private static final Mode FULL_REPLACE = new Mode("full_replace");
        private static final Mode MERGE_PREFER_NEXT = new Mode("merge_prefer_nest");
        private static final Mode MERGE_PREFER_PARENT = new Mode("merge_prefer_parent");
        private final Value proto;

        private Mode(String str) {
            this(Values.encodeValue(str));
        }

        public final Value getProto$com_google_firebase_firebase_firestore() {
            return this.proto;
        }

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class Companion {
            public /* synthetic */ Companion(si0 si0Var) {
                this();
            }

            public final Mode getFULL_REPLACE() {
                return Mode.FULL_REPLACE;
            }

            public final Mode getMERGE_PREFER_NEXT() {
                return Mode.MERGE_PREFER_NEXT;
            }

            public final Mode getMERGE_PREFER_PARENT() {
                return Mode.MERGE_PREFER_PARENT;
            }

            private Companion() {
            }
        }

        private Mode(Value value) {
            this.proto = value;
        }
    }

    public /* synthetic */ ReplaceStage(Expression expression, Mode mode, InternalOptions internalOptions, int i, si0 si0Var) {
        this(expression, mode, (i & 4) != 0 ? InternalOptions.EMPTY : internalOptions);
    }
}
