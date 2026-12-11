package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.model.Values;
import com.google.firebase.firestore.pipeline.Stage;
import com.google.firebase.firestore.pipeline.evaluation.EvaluationContext;
import com.google.firestore.p005v1.Pipeline;
import com.google.firestore.p005v1.Value;
import java.util.Iterator;
import java.util.List;
import p000.lu2;
import p000.qw3;
import p000.si0;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Stage<T extends Stage<T>> {
    public static final Companion Companion = new Companion(null);
    private final String name;
    private final InternalOptions options;

    private Stage(String str, InternalOptions internalOptions) {
        this.name = str;
        this.options = internalOptions;
    }

    public abstract qw3 args$com_google_firebase_firebase_firestore(UserDataReader userDataReader);

    public abstract String canonicalId$com_google_firebase_firebase_firestore();

    public List<MutableDocument> evaluate$com_google_firebase_firebase_firestore(EvaluationContext evaluationContext, List<MutableDocument> list) {
        evaluationContext.getClass();
        list.getClass();
        throw new lu2(vc4.m10665r(new StringBuilder("Stage "), this.name, " does not support offline evaluation"));
    }

    public final String getName$com_google_firebase_firebase_firestore() {
        return this.name;
    }

    public final InternalOptions getOptions$com_google_firebase_firebase_firestore() {
        return this.options;
    }

    public abstract T self$com_google_firebase_firebase_firestore(InternalOptions internalOptions);

    public Pipeline.Stage toProtoStage$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        return Companion.toProtoStage$com_google_firebase_firebase_firestore(this.name, args$com_google_firebase_firebase_firestore(userDataReader), this.options, userDataReader);
    }

    public final T withOption(String str, Value value) {
        str.getClass();
        value.getClass();
        return (T) self$com_google_firebase_firebase_firestore(this.options.with$com_google_firebase_firebase_firestore(str, value));
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final Pipeline.Stage toProtoStage$com_google_firebase_firebase_firestore(String str, qw3 qw3Var, InternalOptions internalOptions, UserDataReader userDataReader) {
            str.getClass();
            qw3Var.getClass();
            internalOptions.getClass();
            userDataReader.getClass();
            Pipeline.Stage.Builder builderNewBuilder = Pipeline.Stage.newBuilder();
            builderNewBuilder.setName(str);
            Iterator it = qw3Var.iterator();
            while (it.hasNext()) {
                builderNewBuilder.addArgs((Value) it.next());
            }
            internalOptions.forEach$com_google_firebase_firebase_firestore(new Stage$Companion$toProtoStage$2(builderNewBuilder));
            Pipeline.Stage stageBuild = builderNewBuilder.build();
            stageBuild.getClass();
            return stageBuild;
        }

        private Companion() {
        }
    }

    public /* synthetic */ Stage(String str, InternalOptions internalOptions, si0 si0Var) {
        this(str, internalOptions);
    }

    public final T withOption(String str, String str2) {
        str.getClass();
        str2.getClass();
        return (T) withOption(str, Values.encodeValue(str2));
    }

    public final T withOption(String str, boolean z) {
        str.getClass();
        return (T) withOption(str, Values.encodeValue(z));
    }

    public final T withOption(String str, long j) {
        str.getClass();
        return (T) withOption(str, Values.encodeValue(j));
    }

    public final T withOption(String str, double d) {
        str.getClass();
        return (T) withOption(str, Values.encodeValue(d));
    }

    public final T withOption(String str, Field field) {
        str.getClass();
        field.getClass();
        return (T) withOption(str, field.toProto$com_google_firebase_firebase_firestore());
    }
}
