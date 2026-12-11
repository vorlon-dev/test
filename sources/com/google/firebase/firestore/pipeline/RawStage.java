package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.UserDataReader;
import com.google.firestore.p005v1.Value;
import java.util.ArrayList;
import java.util.List;
import p000.C2561ne;
import p000.lu2;
import p000.mr0;
import p000.qw3;
import p000.si0;
import p000.tw3;
import p000.wk3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class RawStage extends Stage<RawStage> {
    public static final Companion Companion = new Companion(null);
    private final List<GenericArg> arguments;

    public /* synthetic */ RawStage(String str, List list, InternalOptions internalOptions, int i, si0 si0Var) {
        this(str, list, (i & 4) != 0 ? InternalOptions.EMPTY : internalOptions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Value args$lambda$0(UserDataReader userDataReader, GenericArg genericArg) {
        genericArg.getClass();
        return genericArg.toProto(userDataReader);
    }

    public static final RawStage ofName(String str) {
        return Companion.ofName(str);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public qw3 args$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        List<GenericArg> list = this.arguments;
        list.getClass();
        return tw3.m10161T(new C2561ne(list, 1), new wk3(userDataReader, 0));
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public String canonicalId$com_google_firebase_firebase_firestore() {
        throw new lu2("An operation is not implemented: Not yet implemented");
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public RawStage self$com_google_firebase_firebase_firestore(InternalOptions internalOptions) {
        internalOptions.getClass();
        return new RawStage(getName$com_google_firebase_firebase_firestore(), this.arguments, internalOptions);
    }

    public final RawStage withArguments(Object... objArr) {
        objArr.getClass();
        String name$com_google_firebase_firebase_firestore = getName$com_google_firebase_firebase_firestore();
        GenericArg.Companion companion = GenericArg.Companion;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList.add(companion.from(obj));
        }
        return new RawStage(name$com_google_firebase_firebase_firestore, arrayList, getOptions$com_google_firebase_firebase_firestore());
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final RawStage ofName(String str) {
            str.getClass();
            return new RawStage(str, mr0.f10746a, InternalOptions.EMPTY, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ RawStage(String str, List list, InternalOptions internalOptions, si0 si0Var) {
        this(str, list, internalOptions);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private RawStage(String str, List<? extends GenericArg> list, InternalOptions internalOptions) {
        super(str, internalOptions, null);
        this.arguments = list;
    }
}
