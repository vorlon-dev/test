package com.google.firebase.firestore.pipeline.evaluation;

import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.model.Values;
import com.google.firebase.firestore.util.Assert;
import com.google.firestore.p005v1.Value;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000.C2381jt;
import p000.C2914vd;
import p000.ba1;
import p000.i10;
import p000.j10;
import p000.l91;
import p000.n91;
import p000.rd2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class LogicalKt {
    private static final n91 evaluateIsNaN;
    private static final n91 evaluateIsNotNaN;
    private static final n91 evaluateIsNotNull;
    private static final n91 evaluateIsNull;
    private static final n91 evaluateAnd = new rd2(0);
    private static final n91 evaluateOr = new rd2(1);
    private static final n91 evaluateXor = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.LogicalKt$special$$inlined$variadicBooleanFunction$1
        @Override // p000.n91
        public final n91 invoke(final List<? extends n91> list) {
            list.getClass();
            return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.LogicalKt$special$$inlined$variadicBooleanFunction$1.1
                @Override // p000.n91
                public final EvaluateResult invoke(MutableDocument mutableDocument) {
                    mutableDocument.getClass();
                    int size = list.size();
                    boolean[] zArr = new boolean[size];
                    boolean z = false;
                    int i = 0;
                    for (Object obj : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            i10.m4766s0();
                            throw null;
                        }
                        EvaluateResult evaluateResult = (EvaluateResult) ((n91) obj).invoke(mutableDocument);
                        if (evaluateResult.isError()) {
                            return EvaluateResultError.INSTANCE;
                        }
                        Value value = evaluateResult.getValue();
                        Value.ValueTypeCase valueTypeCase = value != null ? value.getValueTypeCase() : null;
                        int i3 = valueTypeCase == null ? -1 : UtilsKt$variadicFunction$2.C07861.WhenMappings.$EnumSwitchMapping$0[valueTypeCase.ordinal()];
                        if (i3 == -1 || i3 == 1) {
                            z = true;
                        } else {
                            if (i3 != 2) {
                                return EvaluateResultError.INSTANCE;
                            }
                            zArr[i] = value.getBooleanValue();
                        }
                        i = i2;
                    }
                    if (z) {
                        return EvaluateResult.Companion.getNULL();
                    }
                    try {
                        EvaluateResult.Companion companion = EvaluateResult.Companion;
                        Boolean boolValueOf = Boolean.FALSE;
                        for (int i4 = 0; i4 < size; i4++) {
                            boolValueOf = Boolean.valueOf(boolValueOf.booleanValue() ^ zArr[i4]);
                        }
                        return companion.m12138boolean(boolValueOf.booleanValue());
                    } catch (Exception unused) {
                        return EvaluateResultError.INSTANCE;
                    }
                }
            };
        }
    };
    private static final n91 evaluateCond = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.LogicalKt$special$$inlined$ternaryLazyFunction$1
        @Override // p000.n91
        public final n91 invoke(List<? extends n91> list) {
            list.getClass();
            if (list.size() != 3) {
                throw Assert.fail("Function should have exactly 3 params, but %d were given.", Integer.valueOf(list.size()));
            }
            final n91 n91Var = list.get(0);
            final n91 n91Var2 = list.get(1);
            final n91 n91Var3 = list.get(2);
            return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.LogicalKt$special$$inlined$ternaryLazyFunction$1.1
                @Override // p000.n91
                public final EvaluateResult invoke(final MutableDocument mutableDocument) {
                    mutableDocument.getClass();
                    final n91 n91Var4 = n91Var;
                    final n91 n91Var5 = n91Var2;
                    final n91 n91Var6 = n91Var3;
                    try {
                        l91 l91Var = new l91() { // from class: com.google.firebase.firestore.pipeline.evaluation.LogicalKt$special$.inlined.ternaryLazyFunction.1.1.1
                            @Override // p000.l91
                            public final EvaluateResult invoke() {
                                return (EvaluateResult) n91Var4.invoke(mutableDocument);
                            }
                        };
                        l91 l91Var2 = new l91() { // from class: com.google.firebase.firestore.pipeline.evaluation.LogicalKt$special$.inlined.ternaryLazyFunction.1.1.2
                            @Override // p000.l91
                            public final EvaluateResult invoke() {
                                return (EvaluateResult) n91Var5.invoke(mutableDocument);
                            }
                        };
                        l91 l91Var3 = new l91() { // from class: com.google.firebase.firestore.pipeline.evaluation.LogicalKt$special$.inlined.ternaryLazyFunction.1.1.3
                            @Override // p000.l91
                            public final EvaluateResult invoke() {
                                return (EvaluateResult) n91Var6.invoke(mutableDocument);
                            }
                        };
                        EvaluateResult evaluateResult = (EvaluateResult) l91Var.invoke();
                        if (evaluateResult.isError()) {
                            return EvaluateResultError.INSTANCE;
                        }
                        Value value = evaluateResult.getValue();
                        Value.ValueTypeCase valueTypeCase = value != null ? value.getValueTypeCase() : null;
                        int i = valueTypeCase == null ? -1 : LogicalKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase.ordinal()];
                        if (i == -1 || i == 1) {
                            return (EvaluateResult) l91Var3.invoke();
                        }
                        if (i != 2) {
                            return EvaluateResultError.INSTANCE;
                        }
                        return (EvaluateResult) (value.getBooleanValue() ? l91Var2.invoke() : l91Var3.invoke());
                    } catch (Exception unused) {
                        return EvaluateResultError.INSTANCE;
                    }
                }
            };
        }
    };
    private static final n91 evaluateLogicalMaximum = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.LogicalKt$special$$inlined$variadicResultFunction$1
        @Override // p000.n91
        public final n91 invoke(final List<? extends n91> list) {
            list.getClass();
            return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.LogicalKt$special$$inlined$variadicResultFunction$1.1
                @Override // p000.n91
                public final EvaluateResult invoke(MutableDocument mutableDocument) {
                    mutableDocument.getClass();
                    List list2 = list;
                    ArrayList<EvaluateResult> arrayList = new ArrayList(j10.m6215t0(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add((EvaluateResult) ((n91) it.next()).invoke(mutableDocument));
                    }
                    try {
                        if (arrayList.size() < 2) {
                            return EvaluateResultError.INSTANCE;
                        }
                        LogicalKt$evaluateLogicalMaximum$1$maximum$1 logicalKt$evaluateLogicalMaximum$1$maximum$1 = new ba1() { // from class: com.google.firebase.firestore.pipeline.evaluation.LogicalKt$evaluateLogicalMaximum$1$maximum$1
                            @Override // p000.ba1
                            public final Value invoke(Value value, Value value2) {
                                int iIntValue;
                                value2.getClass();
                                return (value != null && ((iIntValue = ((Number) ((ba1) Values.Enterprise.INSTANCE.getCompare$com_google_firebase_firebase_firestore()).invoke(value, value2)).intValue()) == 0 || iIntValue > 0)) ? value : value2;
                            }
                        };
                        Value value = null;
                        for (EvaluateResult evaluateResult : arrayList) {
                            if (evaluateResult.isError()) {
                                return EvaluateResultError.INSTANCE;
                            }
                            Value value2 = evaluateResult.getValue();
                            Value.ValueTypeCase valueTypeCase = value2 != null ? value2.getValueTypeCase() : null;
                            int i = valueTypeCase == null ? -1 : LogicalKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase.ordinal()];
                            if (i != -1 && i != 1) {
                                value = (Value) logicalKt$evaluateLogicalMaximum$1$maximum$1.invoke((Object) value, (Object) value2);
                            }
                        }
                        return value == null ? EvaluateResult.Companion.getNULL() : EvaluateResult.Companion.value(value);
                    } catch (Exception unused) {
                        return EvaluateResultError.INSTANCE;
                    }
                }
            };
        }
    };
    private static final n91 evaluateLogicalMinimum = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.LogicalKt$special$$inlined$variadicResultFunction$2
        @Override // p000.n91
        public final n91 invoke(final List<? extends n91> list) {
            list.getClass();
            return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.LogicalKt$special$$inlined$variadicResultFunction$2.1
                @Override // p000.n91
                public final EvaluateResult invoke(MutableDocument mutableDocument) {
                    mutableDocument.getClass();
                    List list2 = list;
                    ArrayList<EvaluateResult> arrayList = new ArrayList(j10.m6215t0(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add((EvaluateResult) ((n91) it.next()).invoke(mutableDocument));
                    }
                    try {
                        if (arrayList.size() < 2) {
                            return EvaluateResultError.INSTANCE;
                        }
                        LogicalKt$evaluateLogicalMinimum$1$minimum$1 logicalKt$evaluateLogicalMinimum$1$minimum$1 = new ba1() { // from class: com.google.firebase.firestore.pipeline.evaluation.LogicalKt$evaluateLogicalMinimum$1$minimum$1
                            @Override // p000.ba1
                            public final Value invoke(Value value, Value value2) {
                                int iIntValue;
                                value2.getClass();
                                return (value != null && ((iIntValue = ((Number) ((ba1) Values.Enterprise.INSTANCE.getCompare$com_google_firebase_firebase_firestore()).invoke(value, value2)).intValue()) == 0 || iIntValue <= 0)) ? value : value2;
                            }
                        };
                        Value value = null;
                        for (EvaluateResult evaluateResult : arrayList) {
                            if (evaluateResult.isError()) {
                                return EvaluateResultError.INSTANCE;
                            }
                            Value value2 = evaluateResult.getValue();
                            Value.ValueTypeCase valueTypeCase = value2 != null ? value2.getValueTypeCase() : null;
                            int i = valueTypeCase == null ? -1 : LogicalKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase.ordinal()];
                            if (i != -1 && i != 1) {
                                value = (Value) logicalKt$evaluateLogicalMinimum$1$minimum$1.invoke((Object) value, (Object) value2);
                            }
                        }
                        return value == null ? EvaluateResult.Companion.getNULL() : EvaluateResult.Companion.value(value);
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
            int[] iArr = new int[Value.ValueTypeCase.values().length];
            try {
                iArr[Value.ValueTypeCase.NULL_VALUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Value.ValueTypeCase.BOOLEAN_VALUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        final Value.ValueTypeCase valueTypeCase = Value.ValueTypeCase.INTEGER_VALUE;
        final Value.ValueTypeCase valueTypeCase2 = Value.ValueTypeCase.DOUBLE_VALUE;
        evaluateIsNaN = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.LogicalKt$special$$inlined$arithmetic$1
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase;
                final Value.ValueTypeCase valueTypeCase4 = valueTypeCase2;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.LogicalKt$special$$inlined$arithmetic$1.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        EvaluateResult evaluateResult = (EvaluateResult) n91Var.invoke(mutableDocument);
                        if (evaluateResult.isError()) {
                            return EvaluateResultError.INSTANCE;
                        }
                        Value value = evaluateResult.getValue();
                        Value.ValueTypeCase valueTypeCase5 = value != null ? value.getValueTypeCase() : null;
                        int i = valueTypeCase5 == null ? -1 : UtilsKt.C07842.AnonymousClass1.WhenMappings.$EnumSwitchMapping$0[valueTypeCase5.ordinal()];
                        if (i == -1 || i == 1) {
                            return EvaluateResult.Companion.getNULL();
                        }
                        if (valueTypeCase5 == valueTypeCase3) {
                            try {
                                value.getIntegerValue();
                                return EvaluateResult.Companion.getFALSE();
                            } catch (Exception unused) {
                                return EvaluateResultError.INSTANCE;
                            }
                        }
                        if (valueTypeCase5 != valueTypeCase4) {
                            return EvaluateResultError.INSTANCE;
                        }
                        try {
                            return EvaluateResult.Companion.m12138boolean(Double.isNaN(value.getDoubleValue()));
                        } catch (Exception unused2) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluateIsNotNaN = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.LogicalKt$special$$inlined$arithmetic$2
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase;
                final Value.ValueTypeCase valueTypeCase4 = valueTypeCase2;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.LogicalKt$special$$inlined$arithmetic$2.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        EvaluateResult evaluateResult = (EvaluateResult) n91Var.invoke(mutableDocument);
                        if (evaluateResult.isError()) {
                            return EvaluateResultError.INSTANCE;
                        }
                        Value value = evaluateResult.getValue();
                        Value.ValueTypeCase valueTypeCase5 = value != null ? value.getValueTypeCase() : null;
                        int i = valueTypeCase5 == null ? -1 : UtilsKt.C07842.AnonymousClass1.WhenMappings.$EnumSwitchMapping$0[valueTypeCase5.ordinal()];
                        if (i == -1 || i == 1) {
                            return EvaluateResult.Companion.getNULL();
                        }
                        if (valueTypeCase5 == valueTypeCase3) {
                            try {
                                value.getIntegerValue();
                                return EvaluateResult.Companion.getTRUE();
                            } catch (Exception unused) {
                                return EvaluateResultError.INSTANCE;
                            }
                        }
                        if (valueTypeCase5 != valueTypeCase4) {
                            return EvaluateResultError.INSTANCE;
                        }
                        try {
                            return EvaluateResult.Companion.m12138boolean(!Double.isNaN(value.getDoubleValue()));
                        } catch (Exception unused2) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluateIsNull = new rd2(2);
        evaluateIsNotNull = new rd2(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n91 evaluateAnd$lambda$1(List list) {
        list.getClass();
        return new C2914vd(15, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EvaluateResult evaluateAnd$lambda$1$lambda$0(List<? extends n91> list, MutableDocument mutableDocument) {
        Iterator<? extends n91> it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            EvaluateResult evaluateResult = (EvaluateResult) it.next().invoke(mutableDocument);
            if (evaluateResult.isError()) {
                return EvaluateResultError.INSTANCE;
            }
            Value value = evaluateResult.getValue();
            Value.ValueTypeCase valueTypeCase = value != null ? value.getValueTypeCase() : null;
            int i = valueTypeCase == null ? -1 : WhenMappings.$EnumSwitchMapping$0[valueTypeCase.ordinal()];
            if (i == -1 || i == 1) {
                z = true;
            } else {
                if (i != 2) {
                    return EvaluateResultError.INSTANCE;
                }
                if (!value.getBooleanValue()) {
                    return EvaluateResult.Companion.getFALSE();
                }
            }
        }
        EvaluateResult.Companion companion = EvaluateResult.Companion;
        return z ? companion.getNULL() : companion.getTRUE();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n91 evaluateIsNotNull$lambda$15(List list) {
        list.getClass();
        if (list.size() != 1) {
            throw Assert.fail("IsNotNull function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
        }
        return new C2381jt(5, (n91) list.get(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EvaluateResult evaluateIsNotNull$lambda$15$lambda$14(n91 n91Var, MutableDocument mutableDocument) {
        Value value = ((EvaluateResult) n91Var.invoke(mutableDocument)).getValue();
        return value == null ? EvaluateResultError.INSTANCE : EvaluateResult.Companion.m12138boolean(!value.hasNullValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n91 evaluateIsNull$lambda$13(List list) {
        list.getClass();
        if (list.size() != 1) {
            throw Assert.fail("IsNull function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
        }
        return new C2381jt(6, (n91) list.get(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EvaluateResult evaluateIsNull$lambda$13$lambda$12(n91 n91Var, MutableDocument mutableDocument) {
        Value value = ((EvaluateResult) n91Var.invoke(mutableDocument)).getValue();
        return value == null ? EvaluateResultError.INSTANCE : EvaluateResult.Companion.m12138boolean(value.hasNullValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n91 evaluateOr$lambda$3(List list) {
        list.getClass();
        return new C2914vd(14, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EvaluateResult evaluateOr$lambda$3$lambda$2(List<? extends n91> list, MutableDocument mutableDocument) {
        Iterator<? extends n91> it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            EvaluateResult evaluateResult = (EvaluateResult) it.next().invoke(mutableDocument);
            if (evaluateResult.isError()) {
                return EvaluateResultError.INSTANCE;
            }
            Value value = evaluateResult.getValue();
            Value.ValueTypeCase valueTypeCase = value != null ? value.getValueTypeCase() : null;
            int i = valueTypeCase == null ? -1 : WhenMappings.$EnumSwitchMapping$0[valueTypeCase.ordinal()];
            if (i == -1 || i == 1) {
                z = true;
            } else {
                if (i != 2) {
                    return EvaluateResultError.INSTANCE;
                }
                if (value.getBooleanValue()) {
                    return EvaluateResult.Companion.getTRUE();
                }
            }
        }
        EvaluateResult.Companion companion = EvaluateResult.Companion;
        return z ? companion.getNULL() : companion.getFALSE();
    }

    public static final n91 getEvaluateAnd() {
        return evaluateAnd;
    }

    public static final n91 getEvaluateCond() {
        return evaluateCond;
    }

    public static final n91 getEvaluateIsNaN() {
        return evaluateIsNaN;
    }

    public static final n91 getEvaluateIsNotNaN() {
        return evaluateIsNotNaN;
    }

    public static final n91 getEvaluateIsNotNull() {
        return evaluateIsNotNull;
    }

    public static final n91 getEvaluateIsNull() {
        return evaluateIsNull;
    }

    public static final n91 getEvaluateLogicalMaximum() {
        return evaluateLogicalMaximum;
    }

    public static final n91 getEvaluateLogicalMinimum() {
        return evaluateLogicalMinimum;
    }

    public static final n91 getEvaluateOr() {
        return evaluateOr;
    }

    public static final n91 getEvaluateXor() {
        return evaluateXor;
    }
}
