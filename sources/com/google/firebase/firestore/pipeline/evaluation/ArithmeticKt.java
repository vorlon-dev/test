package com.google.firebase.firestore.pipeline.evaluation;

import androidx.media3.common.C0104C;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.util.Assert;
import com.google.firestore.p005v1.Value;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import p000.j40;
import p000.lh0;
import p000.n91;
import p000.oq4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ArithmeticKt {
    private static final n91 evaluateAbs;
    private static final n91 evaluateAdd = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmeticPrimitive$1
        @Override // p000.n91
        public final n91 invoke(List<? extends n91> list) {
            list.getClass();
            if (list.size() != 2) {
                throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
            }
            final n91 n91Var = list.get(0);
            final n91 n91Var2 = list.get(1);
            return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmeticPrimitive$1.1
                @Override // p000.n91
                public final EvaluateResult invoke(MutableDocument mutableDocument) {
                    Object longValue;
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
                        Object longValue2 = null;
                        Value.ValueTypeCase valueTypeCase = value != null ? value.getValueTypeCase() : null;
                        int i = valueTypeCase == null ? -1 : UtilsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase.ordinal()];
                        if (i == -1 || i == 1) {
                            longValue = null;
                        } else if (i == 5) {
                            longValue = new LongValue(value.getIntegerValue());
                        } else {
                            if (i != 6) {
                                return EvaluateResultError.INSTANCE;
                            }
                            longValue = new DoubleValue(value.getDoubleValue());
                        }
                        Value.ValueTypeCase valueTypeCase2 = value2 != null ? value2.getValueTypeCase() : null;
                        int i2 = valueTypeCase2 == null ? -1 : UtilsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase2.ordinal()];
                        if (i2 != -1 && i2 != 1) {
                            if (i2 == 5) {
                                longValue2 = new LongValue(value2.getIntegerValue());
                            } else {
                                if (i2 != 6) {
                                    return EvaluateResultError.INSTANCE;
                                }
                                longValue2 = new DoubleValue(value2.getDoubleValue());
                            }
                        }
                        if (longValue != null && longValue2 != null) {
                            if (longValue instanceof LongValue) {
                                if (longValue2 instanceof LongValue) {
                                    return EvaluateResult.Companion.m12141long(lh0.m7232o(((LongValue) longValue).getValue(), ((LongValue) longValue2).getValue()));
                                }
                                if (longValue2 instanceof DoubleValue) {
                                    return EvaluateResult.Companion.m12139double(((LongValue) longValue).getValue() + ((DoubleValue) longValue2).getValue());
                                }
                                throw new j40(5);
                            }
                            if (!(longValue instanceof DoubleValue)) {
                                throw new j40(5);
                            }
                            if (longValue2 instanceof DoubleValue) {
                                return EvaluateResult.Companion.m12139double(((DoubleValue) longValue).getValue() + ((DoubleValue) longValue2).getValue());
                            }
                            if (longValue2 instanceof LongValue) {
                                return EvaluateResult.Companion.m12139double(((DoubleValue) longValue).getValue() + ((LongValue) longValue2).getValue());
                            }
                            return EvaluateResultError.INSTANCE;
                        }
                        return EvaluateResult.Companion.getNULL();
                    } catch (Exception unused) {
                        return EvaluateResultError.INSTANCE;
                    }
                }
            };
        }
    };
    private static final n91 evaluateCeil;
    private static final n91 evaluateDivide;
    private static final n91 evaluateExp;
    private static final n91 evaluateFloor;
    private static final n91 evaluateLn;
    private static final n91 evaluateLog;
    private static final n91 evaluateLog10;
    private static final n91 evaluateMod;
    private static final n91 evaluateMultiply;
    private static final n91 evaluatePow;
    private static final n91 evaluateRound;
    private static final n91 evaluateRoundToPrecision;
    private static final n91 evaluateSqrt;
    private static final n91 evaluateSubtract;

    static {
        final Value.ValueTypeCase valueTypeCase = Value.ValueTypeCase.INTEGER_VALUE;
        final Value.ValueTypeCase valueTypeCase2 = Value.ValueTypeCase.DOUBLE_VALUE;
        evaluateCeil = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmeticPrimitive$2
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase;
                final Value.ValueTypeCase valueTypeCase4 = valueTypeCase2;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmeticPrimitive$2.1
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
                                return EvaluateResult.Companion.m12141long(value.getIntegerValue());
                            } catch (Exception unused) {
                                return EvaluateResultError.INSTANCE;
                            }
                        }
                        if (valueTypeCase5 != valueTypeCase4) {
                            return EvaluateResultError.INSTANCE;
                        }
                        try {
                            return EvaluateResult.Companion.m12139double(Math.ceil(value.getDoubleValue()));
                        } catch (Exception unused2) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluateDivide = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmeticPrimitive$3
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final n91 n91Var2 = list.get(1);
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmeticPrimitive$3.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        Object longValue;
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
                            Object longValue2 = null;
                            Value.ValueTypeCase valueTypeCase3 = value != null ? value.getValueTypeCase() : null;
                            int i = valueTypeCase3 == null ? -1 : UtilsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase3.ordinal()];
                            if (i == -1 || i == 1) {
                                longValue = null;
                            } else if (i == 5) {
                                longValue = new LongValue(value.getIntegerValue());
                            } else {
                                if (i != 6) {
                                    return EvaluateResultError.INSTANCE;
                                }
                                longValue = new DoubleValue(value.getDoubleValue());
                            }
                            Value.ValueTypeCase valueTypeCase4 = value2 != null ? value2.getValueTypeCase() : null;
                            int i2 = valueTypeCase4 == null ? -1 : UtilsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase4.ordinal()];
                            if (i2 != -1 && i2 != 1) {
                                if (i2 == 5) {
                                    longValue2 = new LongValue(value2.getIntegerValue());
                                } else {
                                    if (i2 != 6) {
                                        return EvaluateResultError.INSTANCE;
                                    }
                                    longValue2 = new DoubleValue(value2.getDoubleValue());
                                }
                            }
                            if (longValue != null && longValue2 != null) {
                                if (longValue instanceof LongValue) {
                                    if (longValue2 instanceof LongValue) {
                                        return EvaluateResult.Companion.m12141long(((LongValue) longValue).getValue() / ((LongValue) longValue2).getValue());
                                    }
                                    if (longValue2 instanceof DoubleValue) {
                                        return EvaluateResult.Companion.m12139double(((LongValue) longValue).getValue() / ((DoubleValue) longValue2).getValue());
                                    }
                                    throw new j40(5);
                                }
                                if (!(longValue instanceof DoubleValue)) {
                                    throw new j40(5);
                                }
                                if (longValue2 instanceof DoubleValue) {
                                    return EvaluateResult.Companion.m12139double(((DoubleValue) longValue).getValue() / ((DoubleValue) longValue2).getValue());
                                }
                                if (longValue2 instanceof LongValue) {
                                    return EvaluateResult.Companion.m12139double(((DoubleValue) longValue).getValue() / ((LongValue) longValue2).getValue());
                                }
                                return EvaluateResultError.INSTANCE;
                            }
                            return EvaluateResult.Companion.getNULL();
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluateFloor = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmeticPrimitive$4
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase;
                final Value.ValueTypeCase valueTypeCase4 = valueTypeCase2;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmeticPrimitive$4.1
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
                                return EvaluateResult.Companion.m12141long(value.getIntegerValue());
                            } catch (Exception unused) {
                                return EvaluateResultError.INSTANCE;
                            }
                        }
                        if (valueTypeCase5 != valueTypeCase4) {
                            return EvaluateResultError.INSTANCE;
                        }
                        try {
                            return EvaluateResult.Companion.m12139double(Math.floor(value.getDoubleValue()));
                        } catch (Exception unused2) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluateMod = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmeticPrimitive$5
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final n91 n91Var2 = list.get(1);
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmeticPrimitive$5.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        Object longValue;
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
                            Object longValue2 = null;
                            Value.ValueTypeCase valueTypeCase3 = value != null ? value.getValueTypeCase() : null;
                            int i = valueTypeCase3 == null ? -1 : UtilsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase3.ordinal()];
                            if (i == -1 || i == 1) {
                                longValue = null;
                            } else if (i == 5) {
                                longValue = new LongValue(value.getIntegerValue());
                            } else {
                                if (i != 6) {
                                    return EvaluateResultError.INSTANCE;
                                }
                                longValue = new DoubleValue(value.getDoubleValue());
                            }
                            Value.ValueTypeCase valueTypeCase4 = value2 != null ? value2.getValueTypeCase() : null;
                            int i2 = valueTypeCase4 == null ? -1 : UtilsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase4.ordinal()];
                            if (i2 != -1 && i2 != 1) {
                                if (i2 == 5) {
                                    longValue2 = new LongValue(value2.getIntegerValue());
                                } else {
                                    if (i2 != 6) {
                                        return EvaluateResultError.INSTANCE;
                                    }
                                    longValue2 = new DoubleValue(value2.getDoubleValue());
                                }
                            }
                            if (longValue != null && longValue2 != null) {
                                if (longValue instanceof LongValue) {
                                    if (longValue2 instanceof LongValue) {
                                        return EvaluateResult.Companion.m12141long(((LongValue) longValue).getValue() % ((LongValue) longValue2).getValue());
                                    }
                                    if (longValue2 instanceof DoubleValue) {
                                        return EvaluateResult.Companion.m12139double(((LongValue) longValue).getValue() % ((DoubleValue) longValue2).getValue());
                                    }
                                    throw new j40(5);
                                }
                                if (!(longValue instanceof DoubleValue)) {
                                    throw new j40(5);
                                }
                                if (longValue2 instanceof DoubleValue) {
                                    return EvaluateResult.Companion.m12139double(((DoubleValue) longValue).getValue() % ((DoubleValue) longValue2).getValue());
                                }
                                if (longValue2 instanceof LongValue) {
                                    return EvaluateResult.Companion.m12139double(((DoubleValue) longValue).getValue() % ((LongValue) longValue2).getValue());
                                }
                                return EvaluateResultError.INSTANCE;
                            }
                            return EvaluateResult.Companion.getNULL();
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluateMultiply = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmeticPrimitive$6
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final n91 n91Var2 = list.get(1);
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmeticPrimitive$6.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        Object longValue;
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
                            Object longValue2 = null;
                            Value.ValueTypeCase valueTypeCase3 = value != null ? value.getValueTypeCase() : null;
                            int i = valueTypeCase3 == null ? -1 : UtilsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase3.ordinal()];
                            if (i == -1 || i == 1) {
                                longValue = null;
                            } else if (i == 5) {
                                longValue = new LongValue(value.getIntegerValue());
                            } else {
                                if (i != 6) {
                                    return EvaluateResultError.INSTANCE;
                                }
                                longValue = new DoubleValue(value.getDoubleValue());
                            }
                            Value.ValueTypeCase valueTypeCase4 = value2 != null ? value2.getValueTypeCase() : null;
                            int i2 = valueTypeCase4 == null ? -1 : UtilsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase4.ordinal()];
                            if (i2 != -1 && i2 != 1) {
                                if (i2 == 5) {
                                    longValue2 = new LongValue(value2.getIntegerValue());
                                } else {
                                    if (i2 != 6) {
                                        return EvaluateResultError.INSTANCE;
                                    }
                                    longValue2 = new DoubleValue(value2.getDoubleValue());
                                }
                            }
                            if (longValue != null && longValue2 != null) {
                                if (longValue instanceof LongValue) {
                                    if (longValue2 instanceof LongValue) {
                                        return EvaluateResult.Companion.m12141long(lh0.m7233p(((LongValue) longValue).getValue(), ((LongValue) longValue2).getValue()));
                                    }
                                    if (longValue2 instanceof DoubleValue) {
                                        return EvaluateResult.Companion.m12139double(((LongValue) longValue).getValue() * ((DoubleValue) longValue2).getValue());
                                    }
                                    throw new j40(5);
                                }
                                if (!(longValue instanceof DoubleValue)) {
                                    throw new j40(5);
                                }
                                if (longValue2 instanceof DoubleValue) {
                                    return EvaluateResult.Companion.m12139double(((DoubleValue) longValue).getValue() * ((DoubleValue) longValue2).getValue());
                                }
                                if (longValue2 instanceof LongValue) {
                                    return EvaluateResult.Companion.m12139double(((DoubleValue) longValue).getValue() * ((LongValue) longValue2).getValue());
                                }
                                return EvaluateResultError.INSTANCE;
                            }
                            return EvaluateResult.Companion.getNULL();
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluatePow = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmetic$1
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final n91 n91Var2 = list.get(1);
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmetic$1.1
                    /* JADX WARN: Code restructure failed: missing block: B:187:0x0227, code lost:
                    
                        if (r0 < 0.0d) goto L188;
                     */
                    @Override // p000.n91
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final com.google.firebase.firestore.pipeline.evaluation.EvaluateResult invoke(com.google.firebase.firestore.model.MutableDocument r15) {
                        /*
                            Method dump skipped, instruction units count: 593
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmetic$1.C06871.invoke(com.google.firebase.firestore.model.MutableDocument):com.google.firebase.firestore.pipeline.evaluation.EvaluateResult");
                    }
                };
            }
        };
        evaluateRound = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmeticPrimitive$7
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase;
                final Value.ValueTypeCase valueTypeCase4 = valueTypeCase2;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmeticPrimitive$7.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        EvaluateResult evaluateResult = (EvaluateResult) n91Var.invoke(mutableDocument);
                        if (evaluateResult.isError()) {
                            return EvaluateResultError.INSTANCE;
                        }
                        Value value = evaluateResult.getValue();
                        Value.ValueTypeCase valueTypeCase5 = value != null ? value.getValueTypeCase() : null;
                        int i = -1;
                        int i2 = valueTypeCase5 == null ? -1 : UtilsKt.C07842.AnonymousClass1.WhenMappings.$EnumSwitchMapping$0[valueTypeCase5.ordinal()];
                        if (i2 == -1 || i2 == 1) {
                            return EvaluateResult.Companion.getNULL();
                        }
                        if (valueTypeCase5 == valueTypeCase3) {
                            try {
                                return EvaluateResult.Companion.m12141long(value.getIntegerValue());
                            } catch (Exception unused) {
                                return EvaluateResultError.INSTANCE;
                            }
                        }
                        if (valueTypeCase5 != valueTypeCase4) {
                            return EvaluateResultError.INSTANCE;
                        }
                        try {
                            double doubleValue = value.getDoubleValue();
                            EvaluateResult.Companion companion = EvaluateResult.Companion;
                            if (!Double.isInfinite(doubleValue) && !Double.isNaN(doubleValue)) {
                                double d = doubleValue % 1.0d;
                                double d2 = doubleValue - d;
                                if (Math.abs(d) >= 0.5d) {
                                    if (doubleValue >= 0.0d) {
                                        i = 1;
                                    }
                                    doubleValue = ((double) i) + d2;
                                } else {
                                    doubleValue = d2;
                                }
                            }
                            return companion.m12139double(doubleValue);
                        } catch (Exception unused2) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluateRoundToPrecision = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmeticNumberLong$1
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final n91 n91Var2 = list.get(1);
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmeticNumberLong$1.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        Object longValue;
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
                            Long lValueOf = null;
                            Value.ValueTypeCase valueTypeCase3 = value != null ? value.getValueTypeCase() : null;
                            int i = valueTypeCase3 == null ? -1 : UtilsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase3.ordinal()];
                            if (i == -1 || i == 1) {
                                longValue = null;
                            } else if (i == 5) {
                                longValue = new LongValue(value.getIntegerValue());
                            } else {
                                if (i != 6) {
                                    return EvaluateResultError.INSTANCE;
                                }
                                longValue = new DoubleValue(value.getDoubleValue());
                            }
                            Value.ValueTypeCase valueTypeCase4 = value2 != null ? value2.getValueTypeCase() : null;
                            int i2 = valueTypeCase4 == null ? -1 : UtilsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase4.ordinal()];
                            if (i2 != -1 && i2 != 1) {
                                if (i2 == 5) {
                                    lValueOf = Long.valueOf(value2.getIntegerValue());
                                } else {
                                    if (i2 != 6) {
                                        return EvaluateResultError.INSTANCE;
                                    }
                                    lValueOf = Long.valueOf((long) value2.getDoubleValue());
                                }
                            }
                            if (longValue != null && lValueOf != null) {
                                if (longValue instanceof LongValue) {
                                    long value3 = ((LongValue) longValue).getValue();
                                    long jLongValue = lValueOf.longValue();
                                    if (jLongValue >= 0) {
                                        return EvaluateResult.Companion.m12141long(value3);
                                    }
                                    if ((-jLongValue) >= ((long) Math.floor(Math.log10(Math.abs(value3)))) + 1) {
                                        return EvaluateResult.Companion.getLONG_ZERO();
                                    }
                                    long jPow = (long) Math.pow(10.0d, -jLongValue);
                                    long j = value3 - (value3 % jPow);
                                    if (Math.abs(j) < Math.abs(jPow / 2)) {
                                        return EvaluateResult.Companion.m12141long(j);
                                    }
                                    if (value3 < 0) {
                                        return value3 < C0104C.TIME_UNSET + jPow ? EvaluateResultError.INSTANCE : EvaluateResult.Companion.m12141long(j - jPow);
                                    }
                                    return value3 > Long.MAX_VALUE - jPow ? EvaluateResultError.INSTANCE : EvaluateResult.Companion.m12141long(j + jPow);
                                }
                                if (!(longValue instanceof DoubleValue)) {
                                    throw new j40(5);
                                }
                                double value4 = ((DoubleValue) longValue).getValue();
                                long jLongValue2 = lValueOf.longValue();
                                if (jLongValue2 >= 16 || Double.isInfinite(value4) || Double.isNaN(value4)) {
                                    return EvaluateResult.Companion.m12139double(value4);
                                }
                                if ((-jLongValue2) >= ((long) Math.floor(Math.log10(Math.abs(value4)))) + 1) {
                                    return EvaluateResult.Companion.getDOUBLE_ZERO();
                                }
                                BigDecimal scale = BigDecimal.valueOf(value4).setScale((int) jLongValue2, RoundingMode.HALF_UP);
                                scale.getClass();
                                double dDoubleValue = scale.doubleValue();
                                return (Double.isInfinite(dDoubleValue) || Double.isNaN(dDoubleValue)) ? EvaluateResultError.INSTANCE : EvaluateResult.Companion.m12139double(dDoubleValue);
                            }
                            return EvaluateResult.Companion.getNULL();
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluateAbs = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmeticPrimitive$8
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase;
                final Value.ValueTypeCase valueTypeCase4 = valueTypeCase2;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmeticPrimitive$8.1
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
                        if (valueTypeCase5 != valueTypeCase3) {
                            if (valueTypeCase5 != valueTypeCase4) {
                                return EvaluateResultError.INSTANCE;
                            }
                            try {
                                return EvaluateResult.Companion.m12139double(Math.abs(value.getDoubleValue()));
                            } catch (Exception unused) {
                                return EvaluateResultError.INSTANCE;
                            }
                        }
                        try {
                            long integerValue = value.getIntegerValue();
                            EvaluateResult.Companion companion = EvaluateResult.Companion;
                            if (integerValue != Long.MIN_VALUE) {
                                return companion.m12141long(Math.abs(integerValue));
                            }
                            throw new ArithmeticException("long overflow");
                        } catch (Exception unused2) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluateExp = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmetic$2
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase;
                final Value.ValueTypeCase valueTypeCase4 = valueTypeCase2;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmetic$2.1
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
                                double integerValue = value.getIntegerValue();
                                if (Math.exp(integerValue) == Double.POSITIVE_INFINITY && integerValue != Double.POSITIVE_INFINITY) {
                                    throw new Exception("exp(...) exponent overflow");
                                }
                                return EvaluateResult.Companion.m12139double(Math.exp(integerValue));
                            } catch (Exception unused) {
                                return EvaluateResultError.INSTANCE;
                            }
                        }
                        if (valueTypeCase5 != valueTypeCase4) {
                            return EvaluateResultError.INSTANCE;
                        }
                        try {
                            double doubleValue = value.getDoubleValue();
                            if (Math.exp(doubleValue) == Double.POSITIVE_INFINITY && doubleValue != Double.POSITIVE_INFINITY) {
                                throw new Exception("exp(...) exponent overflow");
                            }
                            return EvaluateResult.Companion.m12139double(Math.exp(doubleValue));
                        } catch (Exception unused2) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluateLn = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmetic$3
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase;
                final Value.ValueTypeCase valueTypeCase4 = valueTypeCase2;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmetic$3.1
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
                                double integerValue = value.getIntegerValue();
                                return integerValue <= 0.0d ? EvaluateResultError.INSTANCE : EvaluateResult.Companion.m12139double(Math.log(integerValue));
                            } catch (Exception unused) {
                                return EvaluateResultError.INSTANCE;
                            }
                        }
                        if (valueTypeCase5 != valueTypeCase4) {
                            return EvaluateResultError.INSTANCE;
                        }
                        try {
                            double doubleValue = value.getDoubleValue();
                            return doubleValue <= 0.0d ? EvaluateResultError.INSTANCE : EvaluateResult.Companion.m12139double(Math.log(doubleValue));
                        } catch (Exception unused2) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluateLog = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmetic$4
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final n91 n91Var2 = list.get(1);
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmetic$4.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        Object longValue;
                        double value;
                        double value2;
                        EvaluateResult.Companion companion;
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
                            Value value3 = evaluateResult.getValue();
                            Value value4 = evaluateResult2.getValue();
                            Object longValue2 = null;
                            Value.ValueTypeCase valueTypeCase3 = value3 != null ? value3.getValueTypeCase() : null;
                            int i = valueTypeCase3 == null ? -1 : UtilsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase3.ordinal()];
                            if (i == -1 || i == 1) {
                                longValue = null;
                            } else if (i == 5) {
                                longValue = new LongValue(value3.getIntegerValue());
                            } else {
                                if (i != 6) {
                                    return EvaluateResultError.INSTANCE;
                                }
                                longValue = new DoubleValue(value3.getDoubleValue());
                            }
                            Value.ValueTypeCase valueTypeCase4 = value4 != null ? value4.getValueTypeCase() : null;
                            int i2 = valueTypeCase4 == null ? -1 : UtilsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase4.ordinal()];
                            if (i2 != -1 && i2 != 1) {
                                if (i2 == 5) {
                                    longValue2 = new LongValue(value4.getIntegerValue());
                                } else {
                                    if (i2 != 6) {
                                        return EvaluateResultError.INSTANCE;
                                    }
                                    longValue2 = new DoubleValue(value4.getDoubleValue());
                                }
                            }
                            if (longValue != null && longValue2 != null) {
                                if (longValue instanceof LongValue) {
                                    if (longValue2 instanceof LongValue) {
                                        value = ((LongValue) longValue).getValue();
                                        value2 = ((LongValue) longValue2).getValue();
                                        if (value == Double.NEGATIVE_INFINITY) {
                                            return EvaluateResult.Companion.m12139double(Double.NaN);
                                        }
                                        if (value2 == Double.POSITIVE_INFINITY) {
                                            return EvaluateResult.Companion.m12139double(Double.NaN);
                                        }
                                        if (value2 > 0.0d && value > 0.0d && value2 != 1.0d) {
                                            companion = EvaluateResult.Companion;
                                            return companion.m12139double(oq4.m8616z(value, value2));
                                        }
                                        return EvaluateResultError.INSTANCE;
                                    }
                                    if (!(longValue2 instanceof DoubleValue)) {
                                        throw new j40(5);
                                    }
                                    value = ((LongValue) longValue).getValue();
                                    value2 = ((DoubleValue) longValue2).getValue();
                                    if (value == Double.NEGATIVE_INFINITY) {
                                        return EvaluateResult.Companion.m12139double(Double.NaN);
                                    }
                                    if (value2 == Double.POSITIVE_INFINITY) {
                                        return EvaluateResult.Companion.m12139double(Double.NaN);
                                    }
                                    if (value2 > 0.0d && value > 0.0d && value2 != 1.0d) {
                                        companion = EvaluateResult.Companion;
                                        return companion.m12139double(oq4.m8616z(value, value2));
                                    }
                                    return EvaluateResultError.INSTANCE;
                                }
                                if (!(longValue instanceof DoubleValue)) {
                                    throw new j40(5);
                                }
                                if (longValue2 instanceof DoubleValue) {
                                    value = ((DoubleValue) longValue).getValue();
                                    value2 = ((DoubleValue) longValue2).getValue();
                                    if (value == Double.NEGATIVE_INFINITY) {
                                        return EvaluateResult.Companion.m12139double(Double.NaN);
                                    }
                                    if (value2 == Double.POSITIVE_INFINITY) {
                                        return EvaluateResult.Companion.m12139double(Double.NaN);
                                    }
                                    if (value2 > 0.0d && value > 0.0d && value2 != 1.0d) {
                                        companion = EvaluateResult.Companion;
                                        return companion.m12139double(oq4.m8616z(value, value2));
                                    }
                                    return EvaluateResultError.INSTANCE;
                                }
                                if (!(longValue2 instanceof LongValue)) {
                                    return EvaluateResultError.INSTANCE;
                                }
                                value = ((DoubleValue) longValue).getValue();
                                value2 = ((LongValue) longValue2).getValue();
                                if (value != Double.NEGATIVE_INFINITY) {
                                    if (value2 != Double.POSITIVE_INFINITY) {
                                        if (value2 > 0.0d && value > 0.0d && value2 != 1.0d) {
                                            companion = EvaluateResult.Companion;
                                            return companion.m12139double(oq4.m8616z(value, value2));
                                        }
                                        return EvaluateResultError.INSTANCE;
                                    }
                                    return EvaluateResult.Companion.m12139double(Double.NaN);
                                }
                                return EvaluateResult.Companion.m12139double(Double.NaN);
                            }
                            return EvaluateResult.Companion.getNULL();
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluateLog10 = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmetic$5
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase;
                final Value.ValueTypeCase valueTypeCase4 = valueTypeCase2;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmetic$5.1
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
                                double integerValue = value.getIntegerValue();
                                return integerValue <= 0.0d ? EvaluateResultError.INSTANCE : EvaluateResult.Companion.m12139double(Math.log10(integerValue));
                            } catch (Exception unused) {
                                return EvaluateResultError.INSTANCE;
                            }
                        }
                        if (valueTypeCase5 != valueTypeCase4) {
                            return EvaluateResultError.INSTANCE;
                        }
                        try {
                            double doubleValue = value.getDoubleValue();
                            return doubleValue <= 0.0d ? EvaluateResultError.INSTANCE : EvaluateResult.Companion.m12139double(Math.log10(doubleValue));
                        } catch (Exception unused2) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluateSqrt = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmetic$6
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase;
                final Value.ValueTypeCase valueTypeCase4 = valueTypeCase2;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmetic$6.1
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
                                double integerValue = value.getIntegerValue();
                                return integerValue < 0.0d ? EvaluateResultError.INSTANCE : EvaluateResult.Companion.m12139double(Math.sqrt(integerValue));
                            } catch (Exception unused) {
                                return EvaluateResultError.INSTANCE;
                            }
                        }
                        if (valueTypeCase5 != valueTypeCase4) {
                            return EvaluateResultError.INSTANCE;
                        }
                        try {
                            double doubleValue = value.getDoubleValue();
                            return doubleValue < 0.0d ? EvaluateResultError.INSTANCE : EvaluateResult.Companion.m12139double(Math.sqrt(doubleValue));
                        } catch (Exception unused2) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluateSubtract = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmeticPrimitive$9
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final n91 n91Var2 = list.get(1);
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt$special$$inlined$arithmeticPrimitive$9.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        Object longValue;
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
                            Object longValue2 = null;
                            Value.ValueTypeCase valueTypeCase3 = value != null ? value.getValueTypeCase() : null;
                            int i = valueTypeCase3 == null ? -1 : UtilsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase3.ordinal()];
                            if (i == -1 || i == 1) {
                                longValue = null;
                            } else if (i == 5) {
                                longValue = new LongValue(value.getIntegerValue());
                            } else {
                                if (i != 6) {
                                    return EvaluateResultError.INSTANCE;
                                }
                                longValue = new DoubleValue(value.getDoubleValue());
                            }
                            Value.ValueTypeCase valueTypeCase4 = value2 != null ? value2.getValueTypeCase() : null;
                            int i2 = valueTypeCase4 == null ? -1 : UtilsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase4.ordinal()];
                            if (i2 != -1 && i2 != 1) {
                                if (i2 == 5) {
                                    longValue2 = new LongValue(value2.getIntegerValue());
                                } else {
                                    if (i2 != 6) {
                                        return EvaluateResultError.INSTANCE;
                                    }
                                    longValue2 = new DoubleValue(value2.getDoubleValue());
                                }
                            }
                            if (longValue != null && longValue2 != null) {
                                if (longValue instanceof LongValue) {
                                    if (longValue2 instanceof LongValue) {
                                        return EvaluateResult.Companion.m12141long(lh0.m7234q(((LongValue) longValue).getValue(), ((LongValue) longValue2).getValue()));
                                    }
                                    if (longValue2 instanceof DoubleValue) {
                                        return EvaluateResult.Companion.m12139double(((LongValue) longValue).getValue() - ((DoubleValue) longValue2).getValue());
                                    }
                                    throw new j40(5);
                                }
                                if (!(longValue instanceof DoubleValue)) {
                                    throw new j40(5);
                                }
                                if (longValue2 instanceof DoubleValue) {
                                    return EvaluateResult.Companion.m12139double(((DoubleValue) longValue).getValue() - ((DoubleValue) longValue2).getValue());
                                }
                                if (longValue2 instanceof LongValue) {
                                    return EvaluateResult.Companion.m12139double(((DoubleValue) longValue).getValue() - ((LongValue) longValue2).getValue());
                                }
                                return EvaluateResultError.INSTANCE;
                            }
                            return EvaluateResult.Companion.getNULL();
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
    }

    public static final n91 getEvaluateAbs() {
        return evaluateAbs;
    }

    public static final n91 getEvaluateAdd() {
        return evaluateAdd;
    }

    public static final n91 getEvaluateCeil() {
        return evaluateCeil;
    }

    public static final n91 getEvaluateDivide() {
        return evaluateDivide;
    }

    public static final n91 getEvaluateExp() {
        return evaluateExp;
    }

    public static final n91 getEvaluateFloor() {
        return evaluateFloor;
    }

    public static final n91 getEvaluateLn() {
        return evaluateLn;
    }

    public static final n91 getEvaluateLog() {
        return evaluateLog;
    }

    public static final n91 getEvaluateLog10() {
        return evaluateLog10;
    }

    public static final n91 getEvaluateMod() {
        return evaluateMod;
    }

    public static final n91 getEvaluateMultiply() {
        return evaluateMultiply;
    }

    public static final n91 getEvaluatePow() {
        return evaluatePow;
    }

    public static final n91 getEvaluateRound() {
        return evaluateRound;
    }

    public static final n91 getEvaluateRoundToPrecision() {
        return evaluateRoundToPrecision;
    }

    public static final n91 getEvaluateSqrt() {
        return evaluateSqrt;
    }

    public static final n91 getEvaluateSubtract() {
        return evaluateSubtract;
    }
}
