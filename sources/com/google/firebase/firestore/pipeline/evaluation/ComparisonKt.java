package com.google.firebase.firestore.pipeline.evaluation;

import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.model.Values;
import com.google.firebase.firestore.util.Assert;
import com.google.firestore.p005v1.Value;
import java.util.List;
import p000.n91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ComparisonKt {
    private static final n91 evaluateNot;
    private static final n91 evaluateEq = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ComparisonKt$special$$inlined$binaryValueValueFunction$1
        @Override // p000.n91
        public final n91 invoke(List<? extends n91> list) {
            list.getClass();
            if (list.size() != 2) {
                throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
            }
            final n91 n91Var = list.get(0);
            final n91 n91Var2 = list.get(1);
            return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ComparisonKt$special$$inlined$binaryValueValueFunction$1.1
                @Override // p000.n91
                public final EvaluateResult invoke(MutableDocument mutableDocument) {
                    mutableDocument.getClass();
                    EvaluateResult evaluateResult = (EvaluateResult) n91Var.invoke(mutableDocument);
                    if (evaluateResult.isError()) {
                        return EvaluateResultError.INSTANCE;
                    }
                    EvaluateResult evaluateResult2 = (EvaluateResult) n91Var2.invoke(mutableDocument);
                    if (evaluateResult2.isError()) {
                        return EvaluateResultError.INSTANCE;
                    }
                    try {
                        return EvaluateResult.Companion.m12138boolean(Values.Enterprise.INSTANCE.equals$com_google_firebase_firebase_firestore(evaluateResult.getValue(), evaluateResult2.getValue()));
                    } catch (Exception unused) {
                        return EvaluateResultError.INSTANCE;
                    }
                }
            };
        }
    };
    private static final n91 evaluateNeq = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ComparisonKt$special$$inlined$binaryValueValueFunction$2
        @Override // p000.n91
        public final n91 invoke(List<? extends n91> list) {
            list.getClass();
            if (list.size() != 2) {
                throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
            }
            final n91 n91Var = list.get(0);
            final n91 n91Var2 = list.get(1);
            return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ComparisonKt$special$$inlined$binaryValueValueFunction$2.1
                @Override // p000.n91
                public final EvaluateResult invoke(MutableDocument mutableDocument) {
                    mutableDocument.getClass();
                    EvaluateResult evaluateResult = (EvaluateResult) n91Var.invoke(mutableDocument);
                    if (evaluateResult.isError()) {
                        return EvaluateResultError.INSTANCE;
                    }
                    EvaluateResult evaluateResult2 = (EvaluateResult) n91Var2.invoke(mutableDocument);
                    if (evaluateResult2.isError()) {
                        return EvaluateResultError.INSTANCE;
                    }
                    try {
                        return EvaluateResult.Companion.m12137boolean(Boolean.valueOf(!Values.Enterprise.INSTANCE.equals$com_google_firebase_firebase_firestore(evaluateResult.getValue(), evaluateResult2.getValue())));
                    } catch (Exception unused) {
                        return EvaluateResultError.INSTANCE;
                    }
                }
            };
        }
    };
    private static final n91 evaluateGt = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ComparisonKt$special$$inlined$comparison$1
        @Override // p000.n91
        public final n91 invoke(List<? extends n91> list) {
            list.getClass();
            if (list.size() != 2) {
                throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
            }
            final n91 n91Var = list.get(0);
            final n91 n91Var2 = list.get(1);
            return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ComparisonKt$special$$inlined$comparison$1.1
                @Override // p000.n91
                public final EvaluateResult invoke(MutableDocument mutableDocument) {
                    mutableDocument.getClass();
                    EvaluateResult evaluateResult = (EvaluateResult) n91Var.invoke(mutableDocument);
                    if (evaluateResult.isError()) {
                        return EvaluateResultError.INSTANCE;
                    }
                    EvaluateResult evaluateResult2 = (EvaluateResult) n91Var2.invoke(mutableDocument);
                    if (evaluateResult2.isError()) {
                        return EvaluateResultError.INSTANCE;
                    }
                    try {
                        Value value = evaluateResult.getValue();
                        Value value2 = evaluateResult2.getValue();
                        EvaluateResult.Companion companion = EvaluateResult.Companion;
                        Values.Enterprise.CompareResult compareResultStrictCompare$com_google_firebase_firebase_firestore = Values.Enterprise.INSTANCE.strictCompare$com_google_firebase_firebase_firestore(value, value2);
                        boolean z = true;
                        if (ComparisonKt.WhenMappings.$EnumSwitchMapping$0[compareResultStrictCompare$com_google_firebase_firebase_firestore.ordinal()] != 1) {
                            z = false;
                        }
                        return companion.m12138boolean(z);
                    } catch (Exception unused) {
                        return EvaluateResultError.INSTANCE;
                    }
                }
            };
        }
    };
    private static final n91 evaluateGte = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ComparisonKt$special$$inlined$comparison$2
        @Override // p000.n91
        public final n91 invoke(List<? extends n91> list) {
            list.getClass();
            if (list.size() != 2) {
                throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
            }
            final n91 n91Var = list.get(0);
            final n91 n91Var2 = list.get(1);
            return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ComparisonKt$special$$inlined$comparison$2.1
                @Override // p000.n91
                public final EvaluateResult invoke(MutableDocument mutableDocument) {
                    mutableDocument.getClass();
                    EvaluateResult evaluateResult = (EvaluateResult) n91Var.invoke(mutableDocument);
                    if (evaluateResult.isError()) {
                        return EvaluateResultError.INSTANCE;
                    }
                    EvaluateResult evaluateResult2 = (EvaluateResult) n91Var2.invoke(mutableDocument);
                    if (evaluateResult2.isError()) {
                        return EvaluateResultError.INSTANCE;
                    }
                    try {
                        Value value = evaluateResult.getValue();
                        Value value2 = evaluateResult2.getValue();
                        EvaluateResult.Companion companion = EvaluateResult.Companion;
                        int i = ComparisonKt.WhenMappings.$EnumSwitchMapping$0[Values.Enterprise.INSTANCE.strictCompare$com_google_firebase_firebase_firestore(value, value2).ordinal()];
                        boolean z = true;
                        if (i != 1 && i != 2) {
                            z = false;
                        }
                        return companion.m12138boolean(z);
                    } catch (Exception unused) {
                        return EvaluateResultError.INSTANCE;
                    }
                }
            };
        }
    };
    private static final n91 evaluateLt = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ComparisonKt$special$$inlined$comparison$3
        @Override // p000.n91
        public final n91 invoke(List<? extends n91> list) {
            list.getClass();
            if (list.size() != 2) {
                throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
            }
            final n91 n91Var = list.get(0);
            final n91 n91Var2 = list.get(1);
            return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ComparisonKt$special$$inlined$comparison$3.1
                @Override // p000.n91
                public final EvaluateResult invoke(MutableDocument mutableDocument) {
                    mutableDocument.getClass();
                    EvaluateResult evaluateResult = (EvaluateResult) n91Var.invoke(mutableDocument);
                    if (evaluateResult.isError()) {
                        return EvaluateResultError.INSTANCE;
                    }
                    EvaluateResult evaluateResult2 = (EvaluateResult) n91Var2.invoke(mutableDocument);
                    if (evaluateResult2.isError()) {
                        return EvaluateResultError.INSTANCE;
                    }
                    try {
                        return EvaluateResult.Companion.m12138boolean(ComparisonKt.WhenMappings.$EnumSwitchMapping$0[Values.Enterprise.INSTANCE.strictCompare$com_google_firebase_firebase_firestore(evaluateResult.getValue(), evaluateResult2.getValue()).ordinal()] == 3);
                    } catch (Exception unused) {
                        return EvaluateResultError.INSTANCE;
                    }
                }
            };
        }
    };
    private static final n91 evaluateLte = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ComparisonKt$special$$inlined$comparison$4
        @Override // p000.n91
        public final n91 invoke(List<? extends n91> list) {
            list.getClass();
            if (list.size() != 2) {
                throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
            }
            final n91 n91Var = list.get(0);
            final n91 n91Var2 = list.get(1);
            return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ComparisonKt$special$$inlined$comparison$4.1
                @Override // p000.n91
                public final EvaluateResult invoke(MutableDocument mutableDocument) {
                    mutableDocument.getClass();
                    EvaluateResult evaluateResult = (EvaluateResult) n91Var.invoke(mutableDocument);
                    if (evaluateResult.isError()) {
                        return EvaluateResultError.INSTANCE;
                    }
                    EvaluateResult evaluateResult2 = (EvaluateResult) n91Var2.invoke(mutableDocument);
                    if (evaluateResult2.isError()) {
                        return EvaluateResultError.INSTANCE;
                    }
                    try {
                        Value value = evaluateResult.getValue();
                        Value value2 = evaluateResult2.getValue();
                        EvaluateResult.Companion companion = EvaluateResult.Companion;
                        int i = ComparisonKt.WhenMappings.$EnumSwitchMapping$0[Values.Enterprise.INSTANCE.strictCompare$com_google_firebase_firebase_firestore(value, value2).ordinal()];
                        boolean z = true;
                        if (i != 2 && i != 3) {
                            z = false;
                        }
                        return companion.m12138boolean(z);
                    } catch (Exception unused) {
                        return EvaluateResultError.INSTANCE;
                    }
                }
            };
        }
    };

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Values.Enterprise.CompareResult.values().length];
            try {
                iArr[Values.Enterprise.CompareResult.GREATER_THAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Values.Enterprise.CompareResult.EQUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Values.Enterprise.CompareResult.LESS_THAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        final Value.ValueTypeCase valueTypeCase = Value.ValueTypeCase.BOOLEAN_VALUE;
        evaluateNot = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ComparisonKt$special$$inlined$unaryBooleanFunction$1
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final Value.ValueTypeCase valueTypeCase2 = valueTypeCase;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ComparisonKt$special$$inlined$unaryBooleanFunction$1.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        try {
                            EvaluateResult evaluateResult = (EvaluateResult) n91Var.invoke(mutableDocument);
                            if (evaluateResult.isError()) {
                                return EvaluateResultError.INSTANCE;
                            }
                            Value value = evaluateResult.getValue();
                            Value.ValueTypeCase valueTypeCase3 = value != null ? value.getValueTypeCase() : null;
                            int i = valueTypeCase3 == null ? -1 : UtilsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase3.ordinal()];
                            if (i != -1 && i != 1) {
                                if (valueTypeCase3 != valueTypeCase2) {
                                    return EvaluateResultError.INSTANCE;
                                }
                                try {
                                    return EvaluateResult.Companion.m12138boolean(!value.getBooleanValue());
                                } catch (Exception unused) {
                                    return EvaluateResultError.INSTANCE;
                                }
                            }
                            return EvaluateResult.Companion.getNULL();
                        } catch (Exception unused2) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
    }

    public static final n91 getEvaluateEq() {
        return evaluateEq;
    }

    public static final n91 getEvaluateGt() {
        return evaluateGt;
    }

    public static final n91 getEvaluateGte() {
        return evaluateGte;
    }

    public static final n91 getEvaluateLt() {
        return evaluateLt;
    }

    public static final n91 getEvaluateLte() {
        return evaluateLte;
    }

    public static final n91 getEvaluateNeq() {
        return evaluateNeq;
    }

    public static final n91 getEvaluateNot() {
        return evaluateNot;
    }
}
