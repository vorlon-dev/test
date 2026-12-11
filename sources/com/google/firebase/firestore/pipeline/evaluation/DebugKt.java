package com.google.firebase.firestore.pipeline.evaluation;

import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.util.Assert;
import java.util.List;
import p000.C2440ky;
import p000.j40;
import p000.n91;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class DebugKt {
    private static final n91 evaluateIsError = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.DebugKt$special$$inlined$unaryFunction$1
        @Override // p000.n91
        public final n91 invoke(List<? extends n91> list) {
            list.getClass();
            if (list.size() != 1) {
                throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
            }
            final n91 n91Var = list.get(0);
            return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.DebugKt$special$$inlined$unaryFunction$1.1
                @Override // p000.n91
                public final EvaluateResult invoke(MutableDocument mutableDocument) {
                    mutableDocument.getClass();
                    try {
                        return EvaluateResult.Companion.m12138boolean(((EvaluateResult) n91Var.invoke(mutableDocument)).isError());
                    } catch (Exception unused) {
                        return EvaluateResultError.INSTANCE;
                    }
                }
            };
        }
    };
    private static final n91 evaluateError = new C2440ky(17);
    private static final n91 evaluateExists = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.DebugKt$special$$inlined$unaryFunction$2
        @Override // p000.n91
        public final n91 invoke(List<? extends n91> list) {
            list.getClass();
            if (list.size() != 1) {
                throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
            }
            final n91 n91Var = list.get(0);
            return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.DebugKt$special$$inlined$unaryFunction$2.1
                @Override // p000.n91
                public final EvaluateResult invoke(MutableDocument mutableDocument) {
                    mutableDocument.getClass();
                    try {
                        EvaluateResult evaluateResult = (EvaluateResult) n91Var.invoke(mutableDocument);
                        if (nz1.m7903b(evaluateResult, EvaluateResultError.INSTANCE)) {
                            return evaluateResult;
                        }
                        if (nz1.m7903b(evaluateResult, EvaluateResultUnset.INSTANCE)) {
                            return EvaluateResult.Companion.getFALSE();
                        }
                        if (evaluateResult instanceof EvaluateResultValue) {
                            return EvaluateResult.Companion.getTRUE();
                        }
                        throw new j40(5);
                    } catch (Exception unused) {
                        return EvaluateResultError.INSTANCE;
                    }
                }
            };
        }
    };
    private static final n91 evaluateIsAbsent = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.DebugKt$special$$inlined$unaryFunction$3
        @Override // p000.n91
        public final n91 invoke(List<? extends n91> list) {
            list.getClass();
            if (list.size() != 1) {
                throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
            }
            final n91 n91Var = list.get(0);
            return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.DebugKt$special$$inlined$unaryFunction$3.1
                @Override // p000.n91
                public final EvaluateResult invoke(MutableDocument mutableDocument) {
                    mutableDocument.getClass();
                    try {
                        EvaluateResult evaluateResult = (EvaluateResult) n91Var.invoke(mutableDocument);
                        if (nz1.m7903b(evaluateResult, EvaluateResultError.INSTANCE)) {
                            return evaluateResult;
                        }
                        if (nz1.m7903b(evaluateResult, EvaluateResultUnset.INSTANCE)) {
                            return EvaluateResult.Companion.getTRUE();
                        }
                        if (evaluateResult instanceof EvaluateResultValue) {
                            return EvaluateResult.Companion.getFALSE();
                        }
                        throw new j40(5);
                    } catch (Exception unused) {
                        return EvaluateResultError.INSTANCE;
                    }
                }
            };
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final n91 evaluateError$lambda$2(List list) {
        list.getClass();
        return new C2440ky(16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EvaluateResultError evaluateError$lambda$2$lambda$1(MutableDocument mutableDocument) {
        mutableDocument.getClass();
        return EvaluateResultError.INSTANCE;
    }

    public static final n91 getEvaluateError() {
        return evaluateError;
    }

    public static final n91 getEvaluateExists() {
        return evaluateExists;
    }

    public static final n91 getEvaluateIsAbsent() {
        return evaluateIsAbsent;
    }

    public static final n91 getEvaluateIsError() {
        return evaluateIsError;
    }
}
