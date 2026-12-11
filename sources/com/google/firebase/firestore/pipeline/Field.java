package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.GeoPoint;
import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.core.EventManager;
import com.google.firebase.firestore.model.FieldPath;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.model.ServerTimestamps;
import com.google.firebase.firestore.model.Values;
import com.google.firebase.firestore.pipeline.evaluation.EvaluateResult;
import com.google.firebase.firestore.pipeline.evaluation.EvaluateResultUnset;
import com.google.firebase.firestore.pipeline.evaluation.EvaluateResultValue;
import com.google.firebase.firestore.pipeline.evaluation.EvaluationContext;
import com.google.firestore.p005v1.Value;
import com.google.protobuf.Timestamp;
import p000.C0522cg;
import p000.C2845ts;
import p000.gf4;
import p000.n91;
import p000.nz1;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class Field extends Selectable {
    public static final Field CREATE_TIME;
    public static final Companion Companion = new Companion(null);
    public static final Field DOCUMENT_ID;
    public static final Field UPDATE_TIME;
    private final String alias;
    private final Expression expr;
    private final FieldPath fieldPath;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DocumentSnapshot.ServerTimestampBehavior.values().length];
            try {
                iArr[DocumentSnapshot.ServerTimestampBehavior.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DocumentSnapshot.ServerTimestampBehavior.ESTIMATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DocumentSnapshot.ServerTimestampBehavior.PREVIOUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        FieldPath fieldPath = FieldPath.KEY_PATH;
        fieldPath.getClass();
        DOCUMENT_ID = new Field(fieldPath);
        FieldPath fieldPath2 = FieldPath.UPDATE_TIME_PATH;
        fieldPath2.getClass();
        UPDATE_TIME = new Field(fieldPath2);
        FieldPath fieldPath3 = FieldPath.CREATE_TIME_PATH;
        fieldPath3.getClass();
        CREATE_TIME = new Field(fieldPath3);
    }

    public Field(FieldPath fieldPath) {
        fieldPath.getClass();
        this.fieldPath = fieldPath;
        String strCanonicalString = fieldPath.canonicalString();
        strCanonicalString.getClass();
        this.alias = strCanonicalString;
        this.expr = this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EvaluateResult evaluateFunction$lambda$1(Field field, EvaluationContext evaluationContext, MutableDocument mutableDocument) {
        mutableDocument.getClass();
        FieldPath fieldPath = field.fieldPath;
        if (nz1.m7903b(fieldPath, FieldPath.KEY_PATH)) {
            FirebaseFirestore firestore$com_google_firebase_firebase_firestore = evaluationContext.getPipeline().getFirestore$com_google_firebase_firebase_firestore();
            DocumentReference documentReferenceDocument = firestore$com_google_firebase_firebase_firestore != null ? firestore$com_google_firebase_firebase_firestore.document(mutableDocument.getKey().getPath().canonicalString()) : null;
            documentReferenceDocument.getClass();
            return new EvaluateResultValue(Values.encodeValue(documentReferenceDocument));
        }
        if (nz1.m7903b(fieldPath, FieldPath.CREATE_TIME_PATH)) {
            gf4 timestamp = mutableDocument.getCreateTime().getTimestamp();
            timestamp.getClass();
            return new EvaluateResultValue(Values.encodeValue(timestamp));
        }
        if (nz1.m7903b(fieldPath, FieldPath.UPDATE_TIME_PATH)) {
            gf4 timestamp2 = mutableDocument.getVersion().getTimestamp();
            timestamp2.getClass();
            return new EvaluateResultValue(Values.encodeValue(timestamp2));
        }
        Value field2 = mutableDocument.getField(field.fieldPath);
        if (field2 != null) {
            EvaluateResult serverTimestamp = ServerTimestamps.isServerTimestamp(field2) ? field.getServerTimestamp(field2, evaluationContext) : new EvaluateResultValue(field2);
            if (serverTimestamp != null) {
                return serverTimestamp;
            }
        }
        return EvaluateResultUnset.INSTANCE;
    }

    private final EvaluateResult getServerTimestamp(Value value, EvaluationContext evaluationContext) {
        DocumentSnapshot.ServerTimestampBehavior serverTimestampBehavior;
        EventManager.ListenOptions internalOptions$com_google_firebase_firebase_firestore = evaluationContext.getPipeline().getInternalOptions$com_google_firebase_firebase_firestore();
        if (internalOptions$com_google_firebase_firebase_firestore == null || (serverTimestampBehavior = internalOptions$com_google_firebase_firebase_firestore.serverTimestampBehavior) == null) {
            serverTimestampBehavior = DocumentSnapshot.ServerTimestampBehavior.NONE;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[serverTimestampBehavior.ordinal()];
        if (i == 1) {
            return EvaluateResult.Companion.getNULL();
        }
        if (i == 2) {
            EvaluateResult.Companion companion = EvaluateResult.Companion;
            Timestamp localWriteTime = ServerTimestamps.getLocalWriteTime(value);
            localWriteTime.getClass();
            return companion.timestamp(localWriteTime);
        }
        if (i == 3) {
            Value previousValue = ServerTimestamps.getPreviousValue(value);
            return previousValue == null ? EvaluateResult.Companion.getNULL() : new EvaluateResultValue(previousValue);
        }
        C0522cg.m1945e();
        return null;
    }

    @Override // com.google.firebase.firestore.pipeline.Expression
    public String canonicalId$com_google_firebase_firebase_firestore() {
        return "fld(" + this.fieldPath.canonicalString() + ')';
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Field) {
            return nz1.m7903b(this.fieldPath, ((Field) obj).fieldPath);
        }
        return false;
    }

    @Override // com.google.firebase.firestore.pipeline.Expression
    public n91 evaluateFunction$com_google_firebase_firebase_firestore(EvaluationContext evaluationContext) {
        evaluationContext.getClass();
        return new C2845ts(7, this, evaluationContext);
    }

    public final Expression geoDistance(GeoPoint geoPoint) {
        geoPoint.getClass();
        return Expression.Companion.geoDistance(this, geoPoint);
    }

    @Override // com.google.firebase.firestore.pipeline.Selectable
    public String getAlias$com_google_firebase_firebase_firestore() {
        return this.alias;
    }

    @Override // com.google.firebase.firestore.pipeline.Selectable
    public Expression getExpr$com_google_firebase_firebase_firestore() {
        return this.expr;
    }

    public final FieldPath getFieldPath$com_google_firebase_firebase_firestore() {
        return this.fieldPath;
    }

    public int hashCode() {
        return this.fieldPath.hashCode();
    }

    public final Value toProto$com_google_firebase_firebase_firestore() {
        Value valueBuild = Value.newBuilder().setFieldReferenceValue(this.fieldPath.canonicalString()).build();
        valueBuild.getClass();
        return valueBuild;
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        private Companion() {
        }
    }

    @Override // com.google.firebase.firestore.pipeline.Expression
    public Value toProto$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        return toProto$com_google_firebase_firebase_firestore();
    }
}
