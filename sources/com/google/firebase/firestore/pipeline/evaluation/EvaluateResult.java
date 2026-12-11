package com.google.firebase.firestore.pipeline.evaluation;

import com.google.firebase.firestore.model.Values;
import com.google.firestore.p005v1.Value;
import com.google.protobuf.Timestamp;
import java.util.List;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class EvaluateResult {
    public static final Companion Companion;
    private static final EvaluateResultValue DOUBLE_ZERO;
    private static final EvaluateResultValue FALSE;
    private static final EvaluateResultValue LONG_ZERO;
    private static final EvaluateResultValue NULL;
    private static final EvaluateResultValue TRUE;

    static {
        Companion companion = new Companion(null);
        Companion = companion;
        TRUE = new EvaluateResultValue(Values.TRUE_VALUE);
        FALSE = new EvaluateResultValue(Values.FALSE_VALUE);
        NULL = new EvaluateResultValue(Values.NULL_VALUE);
        DOUBLE_ZERO = companion.m12139double(0.0d);
        LONG_ZERO = companion.m12140long(0);
    }

    public /* synthetic */ EvaluateResult(si0 si0Var) {
        this();
    }

    public abstract Value getValue();

    public abstract boolean isError();

    public abstract boolean isSuccess();

    public abstract boolean isUnset();

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        /* JADX INFO: renamed from: boolean, reason: not valid java name */
        public final EvaluateResultValue m12137boolean(Boolean bool) {
            return bool == null ? getNULL() : m12138boolean(bool.booleanValue());
        }

        /* JADX INFO: renamed from: double, reason: not valid java name */
        public final EvaluateResultValue m12139double(double d) {
            return new EvaluateResultValue(Values.encodeValue(d));
        }

        public final EvaluateResultValue getDOUBLE_ZERO() {
            return EvaluateResult.DOUBLE_ZERO;
        }

        public final EvaluateResultValue getFALSE() {
            return EvaluateResult.FALSE;
        }

        public final EvaluateResultValue getLONG_ZERO() {
            return EvaluateResult.LONG_ZERO;
        }

        public final EvaluateResultValue getNULL() {
            return EvaluateResult.NULL;
        }

        public final EvaluateResultValue getTRUE() {
            return EvaluateResult.TRUE;
        }

        public final EvaluateResultValue list(List<Value> list) {
            list.getClass();
            return new EvaluateResultValue(Values.encodeValue(list));
        }

        /* JADX INFO: renamed from: long, reason: not valid java name */
        public final EvaluateResultValue m12140long(int i) {
            return new EvaluateResultValue(Values.encodeValue(i));
        }

        public final EvaluateResultValue string(String str) {
            str.getClass();
            return new EvaluateResultValue(Values.encodeValue(str));
        }

        public final EvaluateResult timestamp(Timestamp timestamp) {
            timestamp.getClass();
            return new EvaluateResultValue(Values.encodeValue(timestamp));
        }

        public final EvaluateResultValue value(Value value) {
            value.getClass();
            return new EvaluateResultValue(value);
        }

        private Companion() {
        }

        /* JADX INFO: renamed from: long, reason: not valid java name */
        public final EvaluateResultValue m12141long(long j) {
            return new EvaluateResultValue(Values.encodeValue(j));
        }

        public final EvaluateResult timestamp(long j, int i) {
            try {
                return timestamp(Values.timestamp(j, i));
            } catch (IllegalArgumentException unused) {
                return EvaluateResultError.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: boolean, reason: not valid java name */
        public final EvaluateResultValue m12138boolean(boolean z) {
            return z ? getTRUE() : getFALSE();
        }
    }

    private EvaluateResult() {
    }
}
