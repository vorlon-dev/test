package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.VectorValue;
import com.google.firebase.firestore.model.Values;
import com.google.firestore.p005v1.Value;
import p000.AbstractC2606oe;
import p000.lu2;
import p000.nz1;
import p000.qw3;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class FindNearestStage extends Stage<FindNearestStage> {
    public static final Companion Companion = new Companion(null);
    private final DistanceMeasure distanceMeasure;
    private final Expression property;
    private final Expression vector;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FindNearestStage(Expression expression, Expression expression2, DistanceMeasure distanceMeasure, InternalOptions internalOptions) {
        super("find_nearest", internalOptions, null);
        expression.getClass();
        expression2.getClass();
        distanceMeasure.getClass();
        internalOptions.getClass();
        this.property = expression;
        this.vector = expression2;
        this.distanceMeasure = distanceMeasure;
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public qw3 args$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        return AbstractC2606oe.m8078d(new Value[]{this.property.toProto$com_google_firebase_firebase_firestore(userDataReader), this.vector.toProto$com_google_firebase_firebase_firestore(userDataReader), this.distanceMeasure.getProto$com_google_firebase_firebase_firestore()});
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public String canonicalId$com_google_firebase_firebase_firestore() {
        throw new lu2("An operation is not implemented: Not yet implemented");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FindNearestStage)) {
            return false;
        }
        FindNearestStage findNearestStage = (FindNearestStage) obj;
        return nz1.m7903b(this.property, findNearestStage.property) && nz1.m7903b(this.vector, findNearestStage.vector) && nz1.m7903b(this.distanceMeasure, findNearestStage.distanceMeasure) && nz1.m7903b(getOptions$com_google_firebase_firebase_firestore(), findNearestStage.getOptions$com_google_firebase_firebase_firestore());
    }

    public int hashCode() {
        return getOptions$com_google_firebase_firebase_firestore().hashCode() + ((this.distanceMeasure.hashCode() + ((this.vector.hashCode() + (this.property.hashCode() * 31)) * 31)) * 31);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public FindNearestStage self$com_google_firebase_firebase_firestore(InternalOptions internalOptions) {
        internalOptions.getClass();
        return new FindNearestStage(this.property, this.vector, this.distanceMeasure, internalOptions);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class DistanceMeasure {
        private final Value proto;
        public static final Companion Companion = new Companion(null);
        public static final DistanceMeasure EUCLIDEAN = new DistanceMeasure("euclidean");
        public static final DistanceMeasure COSINE = new DistanceMeasure("cosine");
        public static final DistanceMeasure DOT_PRODUCT = new DistanceMeasure("dot_product");

        private DistanceMeasure(String str) {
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

            private Companion() {
            }
        }

        private DistanceMeasure(Value value) {
            this.proto = value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public static /* synthetic */ FindNearestStage of$com_google_firebase_firebase_firestore$default(Companion companion, Field field, VectorValue vectorValue, DistanceMeasure distanceMeasure, FindNearestOptions findNearestOptions, int i, Object obj) {
            if ((i & 8) != 0) {
                findNearestOptions = new FindNearestOptions();
            }
            return companion.of$com_google_firebase_firebase_firestore(field, vectorValue, distanceMeasure, findNearestOptions);
        }

        public final FindNearestStage of$com_google_firebase_firebase_firestore(String str, VectorValue vectorValue, DistanceMeasure distanceMeasure, FindNearestOptions findNearestOptions) {
            str.getClass();
            vectorValue.getClass();
            distanceMeasure.getClass();
            findNearestOptions.getClass();
            Expression.Companion companion = Expression.Companion;
            return new FindNearestStage(companion.field(str), companion.constant(vectorValue), distanceMeasure, findNearestOptions, null);
        }

        private Companion() {
        }

        public static /* synthetic */ FindNearestStage of$com_google_firebase_firebase_firestore$default(Companion companion, Field field, double[] dArr, DistanceMeasure distanceMeasure, FindNearestOptions findNearestOptions, int i, Object obj) {
            if ((i & 8) != 0) {
                findNearestOptions = new FindNearestOptions();
            }
            return companion.of$com_google_firebase_firebase_firestore(field, dArr, distanceMeasure, findNearestOptions);
        }

        public static /* synthetic */ FindNearestStage of$com_google_firebase_firebase_firestore$default(Companion companion, String str, VectorValue vectorValue, DistanceMeasure distanceMeasure, FindNearestOptions findNearestOptions, int i, Object obj) {
            if ((i & 8) != 0) {
                findNearestOptions = new FindNearestOptions();
            }
            return companion.of$com_google_firebase_firebase_firestore(str, vectorValue, distanceMeasure, findNearestOptions);
        }

        public static /* synthetic */ FindNearestStage of$com_google_firebase_firebase_firestore$default(Companion companion, String str, double[] dArr, DistanceMeasure distanceMeasure, FindNearestOptions findNearestOptions, int i, Object obj) {
            if ((i & 8) != 0) {
                findNearestOptions = new FindNearestOptions();
            }
            return companion.of$com_google_firebase_firebase_firestore(str, dArr, distanceMeasure, findNearestOptions);
        }

        public static /* synthetic */ FindNearestStage of$com_google_firebase_firebase_firestore$default(Companion companion, String str, Expression expression, DistanceMeasure distanceMeasure, FindNearestOptions findNearestOptions, int i, Object obj) {
            if ((i & 8) != 0) {
                findNearestOptions = new FindNearestOptions();
            }
            return companion.of$com_google_firebase_firebase_firestore(str, expression, distanceMeasure, findNearestOptions);
        }

        public final FindNearestStage of$com_google_firebase_firebase_firestore(Field field, double[] dArr, DistanceMeasure distanceMeasure, FindNearestOptions findNearestOptions) {
            field.getClass();
            dArr.getClass();
            distanceMeasure.getClass();
            findNearestOptions.getClass();
            return new FindNearestStage(field, Expression.Companion.vector(dArr), distanceMeasure, findNearestOptions, null);
        }

        public final FindNearestStage of$com_google_firebase_firebase_firestore(Field field, VectorValue vectorValue, DistanceMeasure distanceMeasure, FindNearestOptions findNearestOptions) {
            field.getClass();
            vectorValue.getClass();
            distanceMeasure.getClass();
            findNearestOptions.getClass();
            return new FindNearestStage(field, Expression.Companion.constant(vectorValue), distanceMeasure, findNearestOptions, null);
        }

        public final FindNearestStage of$com_google_firebase_firebase_firestore(String str, double[] dArr, DistanceMeasure distanceMeasure, FindNearestOptions findNearestOptions) {
            str.getClass();
            dArr.getClass();
            distanceMeasure.getClass();
            findNearestOptions.getClass();
            Expression.Companion companion = Expression.Companion;
            return new FindNearestStage(companion.field(str), companion.vector(dArr), distanceMeasure, findNearestOptions, null);
        }

        public final FindNearestStage of$com_google_firebase_firebase_firestore(String str, Expression expression, DistanceMeasure distanceMeasure, FindNearestOptions findNearestOptions) {
            str.getClass();
            expression.getClass();
            distanceMeasure.getClass();
            findNearestOptions.getClass();
            return new FindNearestStage(Expression.Companion.field(str), expression, distanceMeasure, findNearestOptions, null);
        }
    }

    public /* synthetic */ FindNearestStage(Expression expression, Expression expression2, DistanceMeasure distanceMeasure, InternalOptions internalOptions, int i, si0 si0Var) {
        this(expression, expression2, distanceMeasure, (i & 8) != 0 ? InternalOptions.EMPTY : internalOptions);
    }

    public /* synthetic */ FindNearestStage(Expression expression, Expression expression2, DistanceMeasure distanceMeasure, FindNearestOptions findNearestOptions, si0 si0Var) {
        this(expression, expression2, distanceMeasure, findNearestOptions);
    }

    private FindNearestStage(Expression expression, Expression expression2, DistanceMeasure distanceMeasure, FindNearestOptions findNearestOptions) {
        this(expression, expression2, distanceMeasure, findNearestOptions.getOptions$com_google_firebase_firebase_firestore());
    }
}
