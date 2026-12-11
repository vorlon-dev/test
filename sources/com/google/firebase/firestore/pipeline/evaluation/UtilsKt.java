package com.google.firebase.firestore.pipeline.evaluation;

import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.model.Values;
import com.google.firebase.firestore.util.Assert;
import com.google.firestore.p005v1.Value;
import com.google.protobuf.Timestamp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000.ba1;
import p000.bm3;
import p000.c93;
import p000.da1;
import p000.i10;
import p000.j10;
import p000.j40;
import p000.l91;
import p000.lu2;
import p000.n91;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class UtilsKt {
    private static final n91 notImplemented = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$notImplemented$1
        @Override // p000.n91
        public final Void invoke(List<? extends n91> list) {
            list.getClass();
            throw new lu2("An operation is not implemented.");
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
                iArr[Value.ValueTypeCase.ARRAY_VALUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Value.ValueTypeCase.TIMESTAMP_VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Value.ValueTypeCase.STRING_VALUE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Value.ValueTypeCase.INTEGER_VALUE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Value.ValueTypeCase.DOUBLE_VALUE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final n91 arithmetic(final n91 n91Var, final n91 n91Var2) {
        n91Var.getClass();
        n91Var2.getClass();
        final Value.ValueTypeCase valueTypeCase = Value.ValueTypeCase.INTEGER_VALUE;
        final Value.ValueTypeCase valueTypeCase2 = Value.ValueTypeCase.DOUBLE_VALUE;
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$arithmetic$$inlined$unaryFunctionType$1
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var3 = list.get(0);
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase;
                final Value.ValueTypeCase valueTypeCase4 = valueTypeCase2;
                final n91 n91Var4 = n91Var;
                final n91 n91Var5 = n91Var2;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$arithmetic$$inlined$unaryFunctionType$1.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        EvaluateResult evaluateResult = (EvaluateResult) n91Var3.invoke(mutableDocument);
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
                                return (EvaluateResult) n91Var4.invoke(Long.valueOf(value.getIntegerValue()));
                            } catch (Exception unused) {
                                return EvaluateResultError.INSTANCE;
                            }
                        }
                        if (valueTypeCase5 != valueTypeCase4) {
                            return EvaluateResultError.INSTANCE;
                        }
                        try {
                            return (EvaluateResult) n91Var5.invoke(Double.valueOf(value.getDoubleValue()));
                        } catch (Exception unused2) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
    }

    public static final n91 arithmeticNumberLong(final ba1 ba1Var, final ba1 ba1Var2) {
        ba1Var.getClass();
        ba1Var2.getClass();
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$arithmetic$$inlined$binaryValueValueFunction$2
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final n91 n91Var2 = list.get(1);
                final ba1 ba1Var3 = ba1Var;
                final ba1 ba1Var4 = ba1Var2;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$arithmetic$$inlined$binaryValueValueFunction$2.1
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
                                    return (EvaluateResult) ba1Var3.invoke(Long.valueOf(((LongValue) longValue).getValue()), lValueOf);
                                }
                                if (longValue instanceof DoubleValue) {
                                    return (EvaluateResult) ba1Var4.invoke(Double.valueOf(((DoubleValue) longValue).getValue()), lValueOf);
                                }
                                throw new j40(5);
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

    public static final n91 arithmeticPrimitive(final n91 n91Var, final n91 n91Var2) {
        n91Var.getClass();
        n91Var2.getClass();
        final Value.ValueTypeCase valueTypeCase = Value.ValueTypeCase.INTEGER_VALUE;
        final Value.ValueTypeCase valueTypeCase2 = Value.ValueTypeCase.DOUBLE_VALUE;
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$arithmeticPrimitive$$inlined$arithmetic$2
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var3 = list.get(0);
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase;
                final Value.ValueTypeCase valueTypeCase4 = valueTypeCase2;
                final n91 n91Var4 = n91Var;
                final n91 n91Var5 = n91Var2;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$arithmeticPrimitive$$inlined$arithmetic$2.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        EvaluateResult evaluateResult = (EvaluateResult) n91Var3.invoke(mutableDocument);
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
                                return EvaluateResult.Companion.m12141long(((Number) n91Var4.invoke(Long.valueOf(value.getIntegerValue()))).longValue());
                            } catch (Exception unused) {
                                return EvaluateResultError.INSTANCE;
                            }
                        }
                        if (valueTypeCase5 != valueTypeCase4) {
                            return EvaluateResultError.INSTANCE;
                        }
                        try {
                            return EvaluateResult.Companion.m12139double(((Number) n91Var5.invoke(Double.valueOf(value.getDoubleValue()))).doubleValue());
                        } catch (Exception unused2) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
    }

    public static final n91 binaryArrayArrayFunction(final ba1 ba1Var) {
        ba1Var.getClass();
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$binaryFunction$7
            @Override // p000.n91
            public final n91 invoke(final List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final ba1 ba1Var2 = ba1Var;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$binaryFunction$7.1

                    /* JADX INFO: renamed from: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$binaryFunction$7$1$WhenMappings */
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
                                iArr[Value.ValueTypeCase.ARRAY_VALUE.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        List<Value> valuesList;
                        mutableDocument.getClass();
                        EvaluateResult evaluateResult = (EvaluateResult) list.get(0).invoke(mutableDocument);
                        if (evaluateResult.isError()) {
                            return EvaluateResultError.INSTANCE;
                        }
                        Value value = evaluateResult.getValue();
                        EvaluateResult evaluateResult2 = (EvaluateResult) list.get(1).invoke(mutableDocument);
                        if (evaluateResult2.isError()) {
                            return EvaluateResultError.INSTANCE;
                        }
                        Value value2 = evaluateResult2.getValue();
                        List<Value> valuesList2 = null;
                        Value.ValueTypeCase valueTypeCase = value != null ? value.getValueTypeCase() : null;
                        int i = valueTypeCase == null ? -1 : WhenMappings.$EnumSwitchMapping$0[valueTypeCase.ordinal()];
                        if (i == -1 || i == 1) {
                            valuesList = null;
                        } else {
                            if (i != 2) {
                                return EvaluateResultError.INSTANCE;
                            }
                            valuesList = value.getArrayValue().getValuesList();
                        }
                        Value.ValueTypeCase valueTypeCase2 = value2 != null ? value2.getValueTypeCase() : null;
                        int i2 = valueTypeCase2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[valueTypeCase2.ordinal()];
                        if (i2 != -1 && i2 != 1) {
                            if (i2 != 2) {
                                return EvaluateResultError.INSTANCE;
                            }
                            valuesList2 = value2.getArrayValue().getValuesList();
                        }
                        return (valuesList == null || valuesList2 == null) ? EvaluateResult.Companion.getNULL() : (EvaluateResult) ba1Var2.invoke(valuesList, valuesList2);
                    }
                };
            }
        };
    }

    public static final n91 binaryArrayValueFunction(final ba1 ba1Var) {
        ba1Var.getClass();
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$binaryFunction$$inlined$binaryValueValueFunction$2
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final n91 n91Var2 = list.get(1);
                final ba1 ba1Var2 = ba1Var;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$binaryFunction$$inlined$binaryValueValueFunction$2.1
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
                            Value.ValueTypeCase valueTypeCase = value != null ? value.getValueTypeCase() : null;
                            int i = valueTypeCase == null ? -1 : UtilsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase.ordinal()];
                            if (i == -1 || i == 1) {
                                return EvaluateResult.Companion.getNULL();
                            }
                            if (i != 2) {
                                return EvaluateResultError.INSTANCE;
                            }
                            ba1 ba1Var3 = ba1Var2;
                            List<Value> valuesList = value.getArrayValue().getValuesList();
                            valuesList.getClass();
                            return (EvaluateResult) ba1Var3.invoke(valuesList, value2);
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
    }

    public static final <T1, T2> n91 binaryFunctionConstructorType(final Value.ValueTypeCase valueTypeCase, final n91 n91Var, final Value.ValueTypeCase valueTypeCase2, final n91 n91Var2, final l91 l91Var) {
        valueTypeCase.getClass();
        n91Var.getClass();
        valueTypeCase2.getClass();
        n91Var2.getClass();
        l91Var.getClass();
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt.binaryFunctionConstructorType.1
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var3 = list.get(0);
                final n91 n91Var4 = list.get(1);
                final ba1 ba1Var = (ba1) l91Var.invoke();
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase;
                final Value.ValueTypeCase valueTypeCase4 = valueTypeCase2;
                final n91 n91Var5 = n91Var;
                final n91 n91Var6 = n91Var2;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt.binaryFunctionConstructorType.1.1

                    /* JADX INFO: renamed from: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$binaryFunctionConstructorType$1$1$WhenMappings */
                    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
                    public /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[Value.ValueTypeCase.values().length];
                            try {
                                iArr[Value.ValueTypeCase.NULL_VALUE.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        Value value;
                        mutableDocument.getClass();
                        EvaluateResult evaluateResult = (EvaluateResult) n91Var3.invoke(mutableDocument);
                        if (evaluateResult.isError()) {
                            return EvaluateResultError.INSTANCE;
                        }
                        EvaluateResult evaluateResult2 = (EvaluateResult) n91Var4.invoke(mutableDocument);
                        if (evaluateResult2.isError()) {
                            return EvaluateResultError.INSTANCE;
                        }
                        Value value2 = evaluateResult.getValue();
                        Value value3 = null;
                        Value.ValueTypeCase valueTypeCase5 = value2 != null ? value2.getValueTypeCase() : null;
                        int i = valueTypeCase5 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[valueTypeCase5.ordinal()];
                        if (i == -1 || i == 1) {
                            value = null;
                        } else {
                            if (valueTypeCase5 != valueTypeCase3) {
                                return EvaluateResultError.INSTANCE;
                            }
                            value = evaluateResult.getValue();
                        }
                        Value value4 = evaluateResult2.getValue();
                        Value.ValueTypeCase valueTypeCase6 = value4 != null ? value4.getValueTypeCase() : null;
                        int i2 = valueTypeCase6 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[valueTypeCase6.ordinal()];
                        if (i2 != -1 && i2 != 1) {
                            if (valueTypeCase6 != valueTypeCase4) {
                                return EvaluateResultError.INSTANCE;
                            }
                            value3 = evaluateResult2.getValue();
                        }
                        return (value == null || value3 == null) ? EvaluateResult.Companion.getNULL() : (EvaluateResult) ba1Var.invoke(n91Var5.invoke(value), n91Var6.invoke(value3));
                    }
                };
            }
        };
    }

    public static final <T1, T2> n91 binaryFunctionType(final Value.ValueTypeCase valueTypeCase, final n91 n91Var, final Value.ValueTypeCase valueTypeCase2, final n91 n91Var2, final ba1 ba1Var) {
        valueTypeCase.getClass();
        n91Var.getClass();
        valueTypeCase2.getClass();
        n91Var2.getClass();
        ba1Var.getClass();
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt.binaryFunctionType.1
            @Override // p000.n91
            public final n91 invoke(final List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase;
                final Value.ValueTypeCase valueTypeCase4 = valueTypeCase2;
                final ba1 ba1Var2 = ba1Var;
                final n91 n91Var3 = n91Var;
                final n91 n91Var4 = n91Var2;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt.binaryFunctionType.1.1

                    /* JADX INFO: renamed from: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$binaryFunctionType$1$1$WhenMappings */
                    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
                    public /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[Value.ValueTypeCase.values().length];
                            try {
                                iArr[Value.ValueTypeCase.NULL_VALUE.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        EvaluateResult evaluateResult = (EvaluateResult) list.get(0).invoke(mutableDocument);
                        if (evaluateResult.isError()) {
                            return EvaluateResultError.INSTANCE;
                        }
                        Value value = evaluateResult.getValue();
                        EvaluateResult evaluateResult2 = (EvaluateResult) list.get(1).invoke(mutableDocument);
                        if (evaluateResult2.isError()) {
                            return EvaluateResultError.INSTANCE;
                        }
                        Value value2 = evaluateResult2.getValue();
                        Value.ValueTypeCase valueTypeCase5 = value != null ? value.getValueTypeCase() : null;
                        int i = valueTypeCase5 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[valueTypeCase5.ordinal()];
                        if (i == -1 || i == 1) {
                            return EvaluateResult.Companion.getNULL();
                        }
                        if (valueTypeCase5 != valueTypeCase3) {
                            return EvaluateResultError.INSTANCE;
                        }
                        Value.ValueTypeCase valueTypeCase6 = value2 != null ? value2.getValueTypeCase() : null;
                        int i2 = valueTypeCase6 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[valueTypeCase6.ordinal()];
                        if (i2 == -1 || i2 == 1) {
                            return EvaluateResult.Companion.getNULL();
                        }
                        if (valueTypeCase6 != valueTypeCase4) {
                            return EvaluateResultError.INSTANCE;
                        }
                        try {
                            return (EvaluateResult) ba1Var2.invoke(n91Var3.invoke(value), n91Var4.invoke(value2));
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
    }

    public static final n91 binaryStringStringFunction(final ba1 ba1Var) {
        ba1Var.getClass();
        final Value.ValueTypeCase valueTypeCase = Value.ValueTypeCase.STRING_VALUE;
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$binaryFunction$$inlined$binaryFunctionType$1
            @Override // p000.n91
            public final n91 invoke(final List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final Value.ValueTypeCase valueTypeCase2 = valueTypeCase;
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase;
                final ba1 ba1Var2 = ba1Var;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$binaryFunction$$inlined$binaryFunctionType$1.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        EvaluateResult evaluateResult = (EvaluateResult) ((n91) list.get(0)).invoke(mutableDocument);
                        if (evaluateResult.isError()) {
                            return EvaluateResultError.INSTANCE;
                        }
                        Value value = evaluateResult.getValue();
                        EvaluateResult evaluateResult2 = (EvaluateResult) ((n91) list.get(1)).invoke(mutableDocument);
                        if (evaluateResult2.isError()) {
                            return EvaluateResultError.INSTANCE;
                        }
                        Value value2 = evaluateResult2.getValue();
                        Value.ValueTypeCase valueTypeCase4 = value != null ? value.getValueTypeCase() : null;
                        int i = valueTypeCase4 == null ? -1 : UtilsKt.C07681.AnonymousClass1.WhenMappings.$EnumSwitchMapping$0[valueTypeCase4.ordinal()];
                        if (i == -1 || i == 1) {
                            return EvaluateResult.Companion.getNULL();
                        }
                        if (valueTypeCase4 != valueTypeCase2) {
                            return EvaluateResultError.INSTANCE;
                        }
                        Value.ValueTypeCase valueTypeCase5 = value2 != null ? value2.getValueTypeCase() : null;
                        int i2 = valueTypeCase5 == null ? -1 : UtilsKt.C07681.AnonymousClass1.WhenMappings.$EnumSwitchMapping$0[valueTypeCase5.ordinal()];
                        if (i2 == -1 || i2 == 1) {
                            return EvaluateResult.Companion.getNULL();
                        }
                        if (valueTypeCase5 != valueTypeCase3) {
                            return EvaluateResultError.INSTANCE;
                        }
                        try {
                            return (EvaluateResult) ba1Var2.invoke(value.getStringValue(), value2.getStringValue());
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
    }

    public static final n91 binaryValueArrayFunction(final ba1 ba1Var) {
        ba1Var.getClass();
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$binaryFunction$$inlined$binaryValueValueFunction$1
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final n91 n91Var2 = list.get(1);
                final ba1 ba1Var2 = ba1Var;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$binaryFunction$$inlined$binaryValueValueFunction$1.1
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
                            Value.ValueTypeCase valueTypeCase = value2 != null ? value2.getValueTypeCase() : null;
                            int i = valueTypeCase == null ? -1 : UtilsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase.ordinal()];
                            if (i == -1 || i == 1) {
                                return EvaluateResult.Companion.getNULL();
                            }
                            if (i != 2) {
                                return EvaluateResultError.INSTANCE;
                            }
                            ba1 ba1Var3 = ba1Var2;
                            List<Value> valuesList = value2.getArrayValue().getValuesList();
                            valuesList.getClass();
                            return (EvaluateResult) ba1Var3.invoke(value, valuesList);
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
    }

    public static final n91 binaryValueValueFunction(final ba1 ba1Var) {
        ba1Var.getClass();
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$binaryFunction$1
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final n91 n91Var2 = list.get(1);
                final ba1 ba1Var2 = ba1Var;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$binaryFunction$1.1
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
                            return (EvaluateResult) ba1Var2.invoke(evaluateResult.getValue(), evaluateResult2.getValue());
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
    }

    public static final n91 binaryVectorVectorFunction(final ba1 ba1Var) {
        ba1Var.getClass();
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$binaryFunction$$inlined$binaryValueValueFunction$3
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final n91 n91Var2 = list.get(1);
                final ba1 ba1Var2 = ba1Var;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$binaryFunction$$inlined$binaryValueValueFunction$3.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        double[] vectorValue;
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
                            double[] vectorValue2 = null;
                            if (value == null || Values.isNullValue(value)) {
                                vectorValue = null;
                            } else {
                                if (!Values.isVectorValue(value)) {
                                    return EvaluateResultError.INSTANCE;
                                }
                                vectorValue = Values.getVectorValue(value);
                            }
                            if (value2 != null && !Values.isNullValue(value2)) {
                                if (!Values.isVectorValue(value2)) {
                                    return EvaluateResultError.INSTANCE;
                                }
                                vectorValue2 = Values.getVectorValue(value2);
                            }
                            if (vectorValue == null || vectorValue2 == null) {
                                return EvaluateResult.Companion.getNULL();
                            }
                            try {
                                return (EvaluateResult) ba1Var2.invoke(vectorValue, vectorValue2);
                            } catch (Exception unused) {
                                return EvaluateResultError.INSTANCE;
                            }
                        } catch (Exception unused2) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
    }

    public static final <T> n91 cache(final n91 n91Var) {
        n91Var.getClass();
        final bm3 bm3Var = new bm3();
        bm3Var.f1638a = new c93(null, null);
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt.cache.1
            /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Object] */
            @Override // p000.n91
            public final T invoke(String str) {
                str.getClass();
                c93 c93Var = (c93) bm3Var.f1638a;
                String str2 = (String) c93Var.f2126a;
                ?? r0 = c93Var.f2127b;
                if (nz1.m7903b(str2, str)) {
                    return r0;
                }
                ?? Invoke = n91Var.invoke(str);
                bm3Var.f1638a = new c93(str, Invoke);
                return Invoke;
            }
        };
    }

    /* JADX INFO: renamed from: catch, reason: not valid java name */
    public static final EvaluateResult m12142catch(l91 l91Var) {
        l91Var.getClass();
        try {
            return (EvaluateResult) l91Var.invoke();
        } catch (Exception unused) {
            return EvaluateResultError.INSTANCE;
        }
    }

    public static final n91 comparison(final ba1 ba1Var) {
        ba1Var.getClass();
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$comparison$$inlined$binaryValueValueFunction$1
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final n91 n91Var2 = list.get(1);
                final ba1 ba1Var2 = ba1Var;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$comparison$$inlined$binaryValueValueFunction$1.1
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
                            return EvaluateResult.Companion.m12138boolean(((Boolean) ba1Var2.invoke(evaluateResult.getValue(), evaluateResult2.getValue())).booleanValue());
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
    }

    public static final n91 getNotImplemented() {
        return notImplemented;
    }

    public static final n91 ternaryLazyFunction(final da1 da1Var) {
        da1Var.getClass();
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt.ternaryLazyFunction.1
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 3) {
                    throw Assert.fail("Function should have exactly 3 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final n91 n91Var2 = list.get(1);
                final n91 n91Var3 = list.get(2);
                final da1 da1Var2 = da1Var;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt.ternaryLazyFunction.1.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(final MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        da1 da1Var3 = da1Var2;
                        final n91 n91Var4 = n91Var;
                        final n91 n91Var5 = n91Var2;
                        final n91 n91Var6 = n91Var3;
                        try {
                            return (EvaluateResult) da1Var3.invoke(new l91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$ternaryLazyFunction$1$1$1$1
                                @Override // p000.l91
                                public final EvaluateResult invoke() {
                                    return (EvaluateResult) n91Var4.invoke(mutableDocument);
                                }
                            }, new l91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$ternaryLazyFunction$1$1$1$2
                                @Override // p000.l91
                                public final EvaluateResult invoke() {
                                    return (EvaluateResult) n91Var5.invoke(mutableDocument);
                                }
                            }, new l91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$ternaryLazyFunction$1$1$1$3
                                @Override // p000.l91
                                public final EvaluateResult invoke() {
                                    return (EvaluateResult) n91Var6.invoke(mutableDocument);
                                }
                            });
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
    }

    public static final n91 ternaryNullableValueFunction(final da1 da1Var) {
        da1Var.getClass();
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$ternaryNullableValueFunction$$inlined$ternaryLazyFunction$1
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 3) {
                    throw Assert.fail("Function should have exactly 3 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final n91 n91Var2 = list.get(1);
                final n91 n91Var3 = list.get(2);
                final da1 da1Var2 = da1Var;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$ternaryNullableValueFunction$$inlined$ternaryLazyFunction$1.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(final MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        final n91 n91Var4 = n91Var;
                        final n91 n91Var5 = n91Var2;
                        final n91 n91Var6 = n91Var3;
                        try {
                            l91 l91Var = new l91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$ternaryNullableValueFunction$.inlined.ternaryLazyFunction.1.1.1
                                @Override // p000.l91
                                public final EvaluateResult invoke() {
                                    return (EvaluateResult) n91Var4.invoke(mutableDocument);
                                }
                            };
                            l91 l91Var2 = new l91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$ternaryNullableValueFunction$.inlined.ternaryLazyFunction.1.1.2
                                @Override // p000.l91
                                public final EvaluateResult invoke() {
                                    return (EvaluateResult) n91Var5.invoke(mutableDocument);
                                }
                            };
                            l91 l91Var3 = new l91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$ternaryNullableValueFunction$.inlined.ternaryLazyFunction.1.1.3
                                @Override // p000.l91
                                public final EvaluateResult invoke() {
                                    return (EvaluateResult) n91Var6.invoke(mutableDocument);
                                }
                            };
                            if (((EvaluateResult) l91Var.invoke()).isError()) {
                                return EvaluateResultError.INSTANCE;
                            }
                            Value value = ((EvaluateResult) l91Var.invoke()).getValue();
                            if (((EvaluateResult) l91Var2.invoke()).isError()) {
                                return EvaluateResultError.INSTANCE;
                            }
                            Value value2 = ((EvaluateResult) l91Var2.invoke()).getValue();
                            if (((EvaluateResult) l91Var3.invoke()).isError()) {
                                return EvaluateResultError.INSTANCE;
                            }
                            return (EvaluateResult) da1Var2.invoke(value, value2, ((EvaluateResult) l91Var3.invoke()).getValue());
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
    }

    public static final n91 ternaryTimestampFunction(final da1 da1Var) {
        da1Var.getClass();
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$ternaryTimestampFunction$$inlined$ternaryNullableValueFunction$1
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 3) {
                    throw Assert.fail("Function should have exactly 3 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final n91 n91Var2 = list.get(1);
                final n91 n91Var3 = list.get(2);
                final da1 da1Var2 = da1Var;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$ternaryTimestampFunction$$inlined$ternaryNullableValueFunction$1.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(final MutableDocument mutableDocument) {
                        Timestamp timestampValue;
                        mutableDocument.getClass();
                        final n91 n91Var4 = n91Var;
                        final n91 n91Var5 = n91Var2;
                        final n91 n91Var6 = n91Var3;
                        try {
                            l91 l91Var = new l91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$ternaryTimestampFunction$.inlined.ternaryNullableValueFunction.1.1.1
                                @Override // p000.l91
                                public final EvaluateResult invoke() {
                                    return (EvaluateResult) n91Var4.invoke(mutableDocument);
                                }
                            };
                            l91 l91Var2 = new l91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$ternaryTimestampFunction$.inlined.ternaryNullableValueFunction.1.1.2
                                @Override // p000.l91
                                public final EvaluateResult invoke() {
                                    return (EvaluateResult) n91Var5.invoke(mutableDocument);
                                }
                            };
                            l91 l91Var3 = new l91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$ternaryTimestampFunction$.inlined.ternaryNullableValueFunction.1.1.3
                                @Override // p000.l91
                                public final EvaluateResult invoke() {
                                    return (EvaluateResult) n91Var6.invoke(mutableDocument);
                                }
                            };
                            if (((EvaluateResult) l91Var.invoke()).isError()) {
                                return EvaluateResultError.INSTANCE;
                            }
                            Value value = ((EvaluateResult) l91Var.invoke()).getValue();
                            if (((EvaluateResult) l91Var2.invoke()).isError()) {
                                return EvaluateResultError.INSTANCE;
                            }
                            Value value2 = ((EvaluateResult) l91Var2.invoke()).getValue();
                            if (((EvaluateResult) l91Var3.invoke()).isError()) {
                                return EvaluateResultError.INSTANCE;
                            }
                            Value value3 = ((EvaluateResult) l91Var3.invoke()).getValue();
                            Long lValueOf = null;
                            Value.ValueTypeCase valueTypeCase = value != null ? value.getValueTypeCase() : null;
                            int i = valueTypeCase == null ? -1 : UtilsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase.ordinal()];
                            if (i == -1 || i == 1) {
                                timestampValue = null;
                            } else {
                                if (i != 3) {
                                    return EvaluateResultError.INSTANCE;
                                }
                                timestampValue = value.getTimestampValue();
                            }
                            Value.ValueTypeCase valueTypeCase2 = value2 != null ? value2.getValueTypeCase() : null;
                            if ((valueTypeCase2 == null ? -1 : UtilsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase2.ordinal()]) != 4) {
                                return EvaluateResultError.INSTANCE;
                            }
                            String stringValue = value2.getStringValue();
                            stringValue.getClass();
                            Value.ValueTypeCase valueTypeCase3 = value3 != null ? value3.getValueTypeCase() : null;
                            int i2 = valueTypeCase3 == null ? -1 : UtilsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase3.ordinal()];
                            if (i2 != -1 && i2 != 1) {
                                if (i2 != 5) {
                                    return EvaluateResultError.INSTANCE;
                                }
                                lValueOf = Long.valueOf(value3.getIntegerValue());
                            }
                            if (timestampValue != null && lValueOf != null) {
                                return (EvaluateResult) da1Var2.invoke(timestampValue, stringValue, lValueOf);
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

    public static final n91 unaryArrayFunction(final n91 n91Var) {
        n91Var.getClass();
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$unaryFunction$$inlined$unaryFunction$1
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var2 = list.get(0);
                final n91 n91Var3 = n91Var;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$unaryFunction$$inlined$unaryFunction$1.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        try {
                            Value value = ((EvaluateResult) n91Var2.invoke(mutableDocument)).getValue();
                            if (value == null) {
                                return EvaluateResult.Companion.getNULL();
                            }
                            Value.ValueTypeCase valueTypeCase = value.getValueTypeCase();
                            int i = valueTypeCase == null ? -1 : UtilsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase.ordinal()];
                            if (i == 1) {
                                return EvaluateResult.Companion.getNULL();
                            }
                            if (i != 2) {
                                return EvaluateResultError.INSTANCE;
                            }
                            n91 n91Var4 = n91Var3;
                            List<Value> valuesList = value.getArrayValue().getValuesList();
                            valuesList.getClass();
                            return (EvaluateResult) n91Var4.invoke(valuesList);
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
    }

    public static final n91 unaryBooleanFunction(final n91 n91Var) {
        n91Var.getClass();
        final Value.ValueTypeCase valueTypeCase = Value.ValueTypeCase.BOOLEAN_VALUE;
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$unaryFunction$$inlined$unaryFunctionType$1
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var2 = list.get(0);
                final Value.ValueTypeCase valueTypeCase2 = valueTypeCase;
                final n91 n91Var3 = n91Var;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$unaryFunction$$inlined$unaryFunctionType$1.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        try {
                            EvaluateResult evaluateResult = (EvaluateResult) n91Var2.invoke(mutableDocument);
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
                                    return (EvaluateResult) n91Var3.invoke(Boolean.valueOf(value.getBooleanValue()));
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

    public static final n91 unaryFunction(final n91 n91Var, final n91 n91Var2) {
        n91Var.getClass();
        n91Var2.getClass();
        final Value.ValueTypeCase valueTypeCase = Value.ValueTypeCase.BYTES_VALUE;
        final Value.ValueTypeCase valueTypeCase2 = Value.ValueTypeCase.STRING_VALUE;
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$unaryFunction$$inlined$unaryFunctionType$2
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var3 = list.get(0);
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase;
                final Value.ValueTypeCase valueTypeCase4 = valueTypeCase2;
                final n91 n91Var4 = n91Var;
                final n91 n91Var5 = n91Var2;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$unaryFunction$$inlined$unaryFunctionType$2.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        EvaluateResult evaluateResult = (EvaluateResult) n91Var3.invoke(mutableDocument);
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
                                return (EvaluateResult) n91Var4.invoke(value.getBytesValue());
                            } catch (Exception unused) {
                                return EvaluateResultError.INSTANCE;
                            }
                        }
                        if (valueTypeCase5 != valueTypeCase4) {
                            return EvaluateResultError.INSTANCE;
                        }
                        try {
                            return (EvaluateResult) n91Var5.invoke(value.getStringValue());
                        } catch (Exception unused2) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
    }

    public static final <T1, T2> n91 unaryFunctionType(final Value.ValueTypeCase valueTypeCase, final n91 n91Var, final n91 n91Var2, final Value.ValueTypeCase valueTypeCase2, final n91 n91Var3, final n91 n91Var4) {
        valueTypeCase.getClass();
        n91Var.getClass();
        n91Var2.getClass();
        valueTypeCase2.getClass();
        n91Var3.getClass();
        n91Var4.getClass();
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt.unaryFunctionType.2
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var5 = list.get(0);
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase;
                final Value.ValueTypeCase valueTypeCase4 = valueTypeCase2;
                final n91 n91Var6 = n91Var2;
                final n91 n91Var7 = n91Var;
                final n91 n91Var8 = n91Var4;
                final n91 n91Var9 = n91Var3;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt.unaryFunctionType.2.1

                    /* JADX INFO: renamed from: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$unaryFunctionType$2$1$WhenMappings */
                    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
                    public /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[Value.ValueTypeCase.values().length];
                            try {
                                iArr[Value.ValueTypeCase.NULL_VALUE.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        EvaluateResult evaluateResult = (EvaluateResult) n91Var5.invoke(mutableDocument);
                        if (evaluateResult.isError()) {
                            return EvaluateResultError.INSTANCE;
                        }
                        Value value = evaluateResult.getValue();
                        Value.ValueTypeCase valueTypeCase5 = value != null ? value.getValueTypeCase() : null;
                        int i = valueTypeCase5 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[valueTypeCase5.ordinal()];
                        if (i == -1 || i == 1) {
                            return EvaluateResult.Companion.getNULL();
                        }
                        if (valueTypeCase5 == valueTypeCase3) {
                            try {
                                return (EvaluateResult) n91Var6.invoke(n91Var7.invoke(value));
                            } catch (Exception unused) {
                                return EvaluateResultError.INSTANCE;
                            }
                        }
                        if (valueTypeCase5 != valueTypeCase4) {
                            return EvaluateResultError.INSTANCE;
                        }
                        try {
                            return (EvaluateResult) n91Var8.invoke(n91Var9.invoke(value));
                        } catch (Exception unused2) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
    }

    public static final n91 unaryLongFunction(final n91 n91Var) {
        n91Var.getClass();
        final Value.ValueTypeCase valueTypeCase = Value.ValueTypeCase.INTEGER_VALUE;
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$unaryFunction$$inlined$unaryFunctionType$5
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var2 = list.get(0);
                final Value.ValueTypeCase valueTypeCase2 = valueTypeCase;
                final n91 n91Var3 = n91Var;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$unaryFunction$$inlined$unaryFunctionType$5.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        try {
                            EvaluateResult evaluateResult = (EvaluateResult) n91Var2.invoke(mutableDocument);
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
                                    return (EvaluateResult) n91Var3.invoke(Long.valueOf(value.getIntegerValue()));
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

    public static final n91 unaryStringFunction(final n91 n91Var) {
        n91Var.getClass();
        final Value.ValueTypeCase valueTypeCase = Value.ValueTypeCase.STRING_VALUE;
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$unaryFunction$$inlined$unaryFunctionType$3
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var2 = list.get(0);
                final Value.ValueTypeCase valueTypeCase2 = valueTypeCase;
                final n91 n91Var3 = n91Var;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$unaryFunction$$inlined$unaryFunctionType$3.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        try {
                            EvaluateResult evaluateResult = (EvaluateResult) n91Var2.invoke(mutableDocument);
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
                                    return (EvaluateResult) n91Var3.invoke(value.getStringValue());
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

    public static final n91 unaryStringFunctionPrimitive(final n91 n91Var) {
        n91Var.getClass();
        final Value.ValueTypeCase valueTypeCase = Value.ValueTypeCase.STRING_VALUE;
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$unaryFunctionPrimitive$$inlined$unaryStringFunction$1
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var2 = list.get(0);
                final Value.ValueTypeCase valueTypeCase2 = valueTypeCase;
                final n91 n91Var3 = n91Var;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$unaryFunctionPrimitive$$inlined$unaryStringFunction$1.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        try {
                            EvaluateResult evaluateResult = (EvaluateResult) n91Var2.invoke(mutableDocument);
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
                                    return EvaluateResult.Companion.string((String) n91Var3.invoke(value.getStringValue()));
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

    public static final n91 unaryTimestampFunction(final n91 n91Var) {
        n91Var.getClass();
        final Value.ValueTypeCase valueTypeCase = Value.ValueTypeCase.TIMESTAMP_VALUE;
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$unaryFunction$$inlined$unaryFunctionType$4
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var2 = list.get(0);
                final Value.ValueTypeCase valueTypeCase2 = valueTypeCase;
                final n91 n91Var3 = n91Var;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$unaryFunction$$inlined$unaryFunctionType$4.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        try {
                            EvaluateResult evaluateResult = (EvaluateResult) n91Var2.invoke(mutableDocument);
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
                                    return (EvaluateResult) n91Var3.invoke(value.getTimestampValue());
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

    public static final n91 unaryValueFunction(final n91 n91Var) {
        n91Var.getClass();
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$unaryFunction$$inlined$unaryFunction$2
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var2 = list.get(0);
                final n91 n91Var3 = n91Var;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$unaryFunction$$inlined$unaryFunction$2.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        try {
                            EvaluateResult evaluateResult = (EvaluateResult) n91Var2.invoke(mutableDocument);
                            if (evaluateResult.isError()) {
                                return EvaluateResultError.INSTANCE;
                            }
                            Value value = evaluateResult.getValue();
                            Value.ValueTypeCase valueTypeCase = value != null ? value.getValueTypeCase() : null;
                            int i = valueTypeCase == null ? -1 : UtilsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase.ordinal()];
                            if (i == -1 || i == 1) {
                                return EvaluateResult.Companion.getNULL();
                            }
                            n91 n91Var4 = n91Var3;
                            Value value2 = evaluateResult.getValue();
                            value2.getClass();
                            return (EvaluateResult) n91Var4.invoke(value2);
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
    }

    public static final n91 variadicBooleanFunction(final n91 n91Var) {
        n91Var.getClass();
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$variadicFunction$2
            @Override // p000.n91
            public final n91 invoke(final List<? extends n91> list) {
                list.getClass();
                final n91 n91Var2 = n91Var;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$variadicFunction$2.1

                    /* JADX INFO: renamed from: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$variadicFunction$2$1$WhenMappings */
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

                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        boolean[] zArr = new boolean[list.size()];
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
                            int i3 = valueTypeCase == null ? -1 : WhenMappings.$EnumSwitchMapping$0[valueTypeCase.ordinal()];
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
                            return (EvaluateResult) n91Var2.invoke(zArr);
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
    }

    public static final <T> n91 variadicFunctionType(final Value.ValueTypeCase valueTypeCase, final n91 n91Var, final n91 n91Var2) {
        valueTypeCase.getClass();
        n91Var.getClass();
        n91Var2.getClass();
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt.variadicFunctionType.1
            @Override // p000.n91
            public final n91 invoke(final List<? extends n91> list) {
                list.getClass();
                final Value.ValueTypeCase valueTypeCase2 = valueTypeCase;
                final n91 n91Var3 = n91Var;
                final n91 n91Var4 = n91Var2;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt.variadicFunctionType.1.1

                    /* JADX INFO: renamed from: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$variadicFunctionType$1$1$WhenMappings */
                    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
                    public /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[Value.ValueTypeCase.values().length];
                            try {
                                iArr[Value.ValueTypeCase.NULL_VALUE.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        ArrayList arrayList = new ArrayList(list.size());
                        Iterator<n91> it = list.iterator();
                        boolean z = false;
                        while (it.hasNext()) {
                            EvaluateResult evaluateResult = (EvaluateResult) it.next().invoke(mutableDocument);
                            if (evaluateResult.isError()) {
                                return EvaluateResultError.INSTANCE;
                            }
                            Value value = evaluateResult.getValue();
                            Value.ValueTypeCase valueTypeCase3 = value != null ? value.getValueTypeCase() : null;
                            int i = valueTypeCase3 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[valueTypeCase3.ordinal()];
                            if (i == -1 || i == 1) {
                                z = true;
                            } else {
                                if (valueTypeCase3 != valueTypeCase2) {
                                    return EvaluateResultError.INSTANCE;
                                }
                                n91 n91Var5 = n91Var3;
                                Value value2 = evaluateResult.getValue();
                                value2.getClass();
                                arrayList.add(n91Var5.invoke(value2));
                            }
                        }
                        if (z) {
                            return EvaluateResult.Companion.getNULL();
                        }
                        try {
                            return (EvaluateResult) n91Var4.invoke(arrayList);
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
    }

    public static final n91 variadicNullableValueFunction(final n91 n91Var) {
        n91Var.getClass();
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$variadicNullableValueFunction$$inlined$variadicResultFunction$1
            @Override // p000.n91
            public final n91 invoke(final List<? extends n91> list) {
                list.getClass();
                final n91 n91Var2 = n91Var;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$variadicNullableValueFunction$$inlined$variadicResultFunction$1.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        List list2 = list;
                        ArrayList arrayList = new ArrayList(j10.m6215t0(list2, 10));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList.add((EvaluateResult) ((n91) it.next()).invoke(mutableDocument));
                        }
                        try {
                            n91 n91Var3 = n91Var2;
                            ArrayList arrayList2 = new ArrayList(j10.m6215t0(arrayList, 10));
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                Value value = ((EvaluateResult) it2.next()).getValue();
                                if (value == null) {
                                    return EvaluateResultError.INSTANCE;
                                }
                                arrayList2.add(value);
                            }
                            return (EvaluateResult) n91Var3.invoke(arrayList2);
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
    }

    public static final n91 variadicResultFunction(final n91 n91Var) {
        n91Var.getClass();
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt.variadicResultFunction.1
            @Override // p000.n91
            public final n91 invoke(final List<? extends n91> list) {
                list.getClass();
                final n91 n91Var2 = n91Var;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt.variadicResultFunction.1.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        List<n91> list2 = list;
                        ArrayList arrayList = new ArrayList(j10.m6215t0(list2, 10));
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList.add((EvaluateResult) ((n91) it.next()).invoke(mutableDocument));
                        }
                        try {
                            return (EvaluateResult) n91Var2.invoke(arrayList);
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
    }

    public static final n91 variadicStringFunction(final n91 n91Var) {
        n91Var.getClass();
        final Value.ValueTypeCase valueTypeCase = Value.ValueTypeCase.STRING_VALUE;
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$variadicFunction$$inlined$variadicFunctionType$1
            @Override // p000.n91
            public final n91 invoke(final List<? extends n91> list) {
                list.getClass();
                final Value.ValueTypeCase valueTypeCase2 = valueTypeCase;
                final n91 n91Var2 = n91Var;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$variadicFunction$$inlined$variadicFunctionType$1.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        ArrayList arrayList = new ArrayList(list.size());
                        Iterator it = list.iterator();
                        boolean z = false;
                        while (it.hasNext()) {
                            EvaluateResult evaluateResult = (EvaluateResult) ((n91) it.next()).invoke(mutableDocument);
                            if (evaluateResult.isError()) {
                                return EvaluateResultError.INSTANCE;
                            }
                            Value value = evaluateResult.getValue();
                            Value.ValueTypeCase valueTypeCase3 = value != null ? value.getValueTypeCase() : null;
                            int i = valueTypeCase3 == null ? -1 : UtilsKt.C07871.AnonymousClass1.WhenMappings.$EnumSwitchMapping$0[valueTypeCase3.ordinal()];
                            if (i == -1 || i == 1) {
                                z = true;
                            } else {
                                if (valueTypeCase3 != valueTypeCase2) {
                                    return EvaluateResultError.INSTANCE;
                                }
                                Value value2 = evaluateResult.getValue();
                                value2.getClass();
                                arrayList.add(value2.getStringValue());
                            }
                        }
                        if (z) {
                            return EvaluateResult.Companion.getNULL();
                        }
                        try {
                            return (EvaluateResult) n91Var2.invoke(arrayList);
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
    }

    public static final n91 arithmetic(final n91 n91Var) {
        n91Var.getClass();
        final Value.ValueTypeCase valueTypeCase = Value.ValueTypeCase.INTEGER_VALUE;
        final Value.ValueTypeCase valueTypeCase2 = Value.ValueTypeCase.DOUBLE_VALUE;
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$arithmetic$$inlined$arithmetic$2
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var2 = list.get(0);
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase;
                final Value.ValueTypeCase valueTypeCase4 = valueTypeCase2;
                final n91 n91Var3 = n91Var;
                final n91 n91Var4 = n91Var;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$arithmetic$$inlined$arithmetic$2.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        EvaluateResult evaluateResult = (EvaluateResult) n91Var2.invoke(mutableDocument);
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
                                return (EvaluateResult) n91Var4.invoke(Double.valueOf(value.getIntegerValue()));
                            } catch (Exception unused) {
                                return EvaluateResultError.INSTANCE;
                            }
                        }
                        if (valueTypeCase5 != valueTypeCase4) {
                            return EvaluateResultError.INSTANCE;
                        }
                        try {
                            return (EvaluateResult) n91Var3.invoke(Double.valueOf(value.getDoubleValue()));
                        } catch (Exception unused2) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
    }

    public static final n91 arithmeticPrimitive(final ba1 ba1Var, final ba1 ba1Var2) {
        ba1Var.getClass();
        ba1Var2.getClass();
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$arithmeticPrimitive$$inlined$arithmetic$1
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final n91 n91Var2 = list.get(1);
                final ba1 ba1Var3 = ba1Var;
                final ba1 ba1Var4 = ba1Var2;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$arithmeticPrimitive$$inlined$arithmetic$1.1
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
                                        return EvaluateResult.Companion.m12141long(((Number) ba1Var3.invoke(Long.valueOf(((LongValue) longValue).getValue()), Long.valueOf(((LongValue) longValue2).getValue()))).longValue());
                                    }
                                    if (longValue2 instanceof DoubleValue) {
                                        return EvaluateResult.Companion.m12139double(((Number) ba1Var4.invoke(Double.valueOf(((LongValue) longValue).getValue()), Double.valueOf(((DoubleValue) longValue2).getValue()))).doubleValue());
                                    }
                                    throw new j40(5);
                                }
                                if (!(longValue instanceof DoubleValue)) {
                                    throw new j40(5);
                                }
                                if (longValue2 instanceof DoubleValue) {
                                    return EvaluateResult.Companion.m12139double(((Number) ba1Var4.invoke(Double.valueOf(((DoubleValue) longValue).getValue()), Double.valueOf(((DoubleValue) longValue2).getValue()))).doubleValue());
                                }
                                if (longValue2 instanceof LongValue) {
                                    return EvaluateResult.Companion.m12139double(((Number) ba1Var4.invoke(Double.valueOf(((DoubleValue) longValue).getValue()), Double.valueOf(((LongValue) longValue2).getValue()))).doubleValue());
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

    public static final n91 unaryFunction(final n91 n91Var) {
        n91Var.getClass();
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt.unaryFunction.1
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var2 = list.get(0);
                final n91 n91Var3 = n91Var;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt.unaryFunction.1.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        try {
                            return (EvaluateResult) n91Var3.invoke(n91Var2.invoke(mutableDocument));
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
    }

    public static final n91 arithmetic(final ba1 ba1Var, final ba1 ba1Var2) {
        ba1Var.getClass();
        ba1Var2.getClass();
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$arithmetic$$inlined$binaryValueValueFunction$1
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final n91 n91Var2 = list.get(1);
                final ba1 ba1Var3 = ba1Var;
                final ba1 ba1Var4 = ba1Var2;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$arithmetic$$inlined$binaryValueValueFunction$1.1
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
                                        return (EvaluateResult) ba1Var3.invoke(Long.valueOf(((LongValue) longValue).getValue()), Long.valueOf(((LongValue) longValue2).getValue()));
                                    }
                                    if (longValue2 instanceof DoubleValue) {
                                        return (EvaluateResult) ba1Var4.invoke(Double.valueOf(((LongValue) longValue).getValue()), Double.valueOf(((DoubleValue) longValue2).getValue()));
                                    }
                                    throw new j40(5);
                                }
                                if (!(longValue instanceof DoubleValue)) {
                                    throw new j40(5);
                                }
                                if (longValue2 instanceof DoubleValue) {
                                    return (EvaluateResult) ba1Var4.invoke(Double.valueOf(((DoubleValue) longValue).getValue()), Double.valueOf(((DoubleValue) longValue2).getValue()));
                                }
                                return longValue2 instanceof LongValue ? (EvaluateResult) ba1Var4.invoke(Double.valueOf(((DoubleValue) longValue).getValue()), Double.valueOf(((LongValue) longValue2).getValue())) : EvaluateResultError.INSTANCE;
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

    public static final n91 arithmetic(final ba1 ba1Var) {
        ba1Var.getClass();
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$arithmetic$$inlined$arithmetic$1
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final n91 n91Var2 = list.get(1);
                final ba1 ba1Var2 = ba1Var;
                final ba1 ba1Var3 = ba1Var;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$arithmetic$$inlined$arithmetic$1.1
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
                                        return (EvaluateResult) ba1Var3.invoke(Double.valueOf(((LongValue) longValue).getValue()), Double.valueOf(((LongValue) longValue2).getValue()));
                                    }
                                    if (longValue2 instanceof DoubleValue) {
                                        return (EvaluateResult) ba1Var2.invoke(Double.valueOf(((LongValue) longValue).getValue()), Double.valueOf(((DoubleValue) longValue2).getValue()));
                                    }
                                    throw new j40(5);
                                }
                                if (!(longValue instanceof DoubleValue)) {
                                    throw new j40(5);
                                }
                                if (longValue2 instanceof DoubleValue) {
                                    return (EvaluateResult) ba1Var2.invoke(Double.valueOf(((DoubleValue) longValue).getValue()), Double.valueOf(((DoubleValue) longValue2).getValue()));
                                }
                                return longValue2 instanceof LongValue ? (EvaluateResult) ba1Var2.invoke(Double.valueOf(((DoubleValue) longValue).getValue()), Double.valueOf(((LongValue) longValue2).getValue())) : EvaluateResultError.INSTANCE;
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

    public static final <T> n91 unaryFunctionType(final Value.ValueTypeCase valueTypeCase, final n91 n91Var, final n91 n91Var2) {
        valueTypeCase.getClass();
        n91Var.getClass();
        n91Var2.getClass();
        return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$unaryFunctionType$$inlined$unaryFunction$1
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var3 = list.get(0);
                final Value.ValueTypeCase valueTypeCase2 = valueTypeCase;
                final n91 n91Var4 = n91Var2;
                final n91 n91Var5 = n91Var;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.UtilsKt$unaryFunctionType$$inlined$unaryFunction$1.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        try {
                            EvaluateResult evaluateResult = (EvaluateResult) n91Var3.invoke(mutableDocument);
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
                                    return (EvaluateResult) n91Var4.invoke(n91Var5.invoke(value));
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
}
