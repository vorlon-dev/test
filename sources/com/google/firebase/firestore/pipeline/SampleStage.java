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
public final class SampleStage extends Stage<SampleStage> {
    public static final Companion Companion = new Companion(null);
    private final Mode mode;
    private final Number size;

    private SampleStage(Number number, Mode mode, InternalOptions internalOptions) {
        super("sample", internalOptions, null);
        this.size = number;
        this.mode = mode;
    }

    public static final SampleStage withDocLimit(int i) {
        return Companion.withDocLimit(i);
    }

    public static final SampleStage withPercentage(double d) {
        return Companion.withPercentage(d);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public qw3 args$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        return AbstractC2606oe.m8078d(new Value[]{Values.encodeValue(this.size), this.mode.getProto$com_google_firebase_firebase_firestore()});
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public String canonicalId$com_google_firebase_firebase_firestore() {
        throw new lu2("An operation is not implemented: Not yet implemented");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SampleStage)) {
            return false;
        }
        SampleStage sampleStage = (SampleStage) obj;
        return nz1.m7903b(this.size, sampleStage.size) && nz1.m7903b(this.mode, sampleStage.mode) && nz1.m7903b(getOptions$com_google_firebase_firebase_firestore(), sampleStage.getOptions$com_google_firebase_firebase_firestore());
    }

    public int hashCode() {
        return getOptions$com_google_firebase_firebase_firestore().hashCode() + ((this.mode.hashCode() + (this.size.hashCode() * 31)) * 31);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public SampleStage self$com_google_firebase_firebase_firestore(InternalOptions internalOptions) {
        internalOptions.getClass();
        return new SampleStage(this.size, this.mode, internalOptions);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Mode {
        public static final Companion Companion = new Companion(null);
        private static final Mode DOCUMENTS = new Mode("documents");
        private static final Mode PERCENT = new Mode("percent");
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

            public final Mode getDOCUMENTS() {
                return Mode.DOCUMENTS;
            }

            public final Mode getPERCENT() {
                return Mode.PERCENT;
            }

            private Companion() {
            }
        }

        private Mode(Value value) {
            this.proto = value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final SampleStage withDocLimit(int i) {
            return new SampleStage(Integer.valueOf(i), Mode.Companion.getDOCUMENTS(), null, 4, null);
        }

        public final SampleStage withPercentage(double d) {
            return new SampleStage(Double.valueOf(d), Mode.Companion.getPERCENT(), null, 4, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ SampleStage(Number number, Mode mode, InternalOptions internalOptions, int i, si0 si0Var) {
        this(number, mode, (i & 4) != 0 ? InternalOptions.EMPTY : internalOptions);
    }
}
