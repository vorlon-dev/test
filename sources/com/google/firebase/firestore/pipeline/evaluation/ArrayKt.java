package com.google.firebase.firestore.pipeline.evaluation;

import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.model.Values;
import com.google.firebase.firestore.util.Assert;
import com.google.firestore.p005v1.ArrayValue;
import com.google.firestore.p005v1.Value;
import com.google.protobuf.ByteString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000.C0522cg;
import p000.C2914vd;
import p000.C2954wd;
import p000.C2996xd;
import p000.C3042yd;
import p000.ba1;
import p000.h10;
import p000.j10;
import p000.n91;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ArrayKt {
    private static final n91 evaluateArray;
    private static final n91 evaluateArrayConcat;
    private static final n91 evaluateArrayContains;
    private static final n91 evaluateArrayContainsAll;
    private static final n91 evaluateArrayContainsAny;
    private static final n91 evaluateArrayFirst;
    private static final n91 evaluateArrayFirstN;
    private static final n91 evaluateArrayGet;
    private static final n91 evaluateArrayIndexOf;
    private static final n91 evaluateArrayIndexOfAll;
    private static final n91 evaluateArrayLast;
    private static final n91 evaluateArrayLastN;
    private static final n91 evaluateArrayLength;
    private static final n91 evaluateArrayMaximum;
    private static final n91 evaluateArrayMaximumN;
    private static final n91 evaluateArrayMinimum;
    private static final n91 evaluateArrayMinimumN;
    private static final n91 evaluateArrayReverse;
    private static final n91 evaluateEqAny;
    private static final n91 evaluateJoin;
    private static final n91 evaluateNotEqAny;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Values.Enterprise.CompareResult.values().length];
            try {
                iArr[Values.Enterprise.CompareResult.LESS_THAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Values.Enterprise.CompareResult.GREATER_THAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Value.ValueTypeCase.values().length];
            try {
                iArr2[Value.ValueTypeCase.STRING_VALUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[Value.ValueTypeCase.BYTES_VALUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[Value.ValueTypeCase.NULL_VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    static {
        final EvaluateResult.Companion companion = EvaluateResult.Companion;
        evaluateArray = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArrayKt$special$$inlined$variadicNullableValueFunction$1
            @Override // p000.n91
            public final n91 invoke(final List<? extends n91> list) {
                list.getClass();
                final EvaluateResult.Companion companion2 = companion;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArrayKt$special$$inlined$variadicNullableValueFunction$1.1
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
                            ArrayList arrayList2 = new ArrayList(j10.m6215t0(arrayList, 10));
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                Value value = ((EvaluateResult) it2.next()).getValue();
                                if (value == null) {
                                    return EvaluateResultError.INSTANCE;
                                }
                                arrayList2.add(value);
                            }
                            return companion2.list(arrayList2);
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluateEqAny = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArrayKt$special$$inlined$binaryValueArrayFunction$1
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final n91 n91Var2 = list.get(1);
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArrayKt$special$$inlined$binaryValueArrayFunction$1.1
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
                            List<Value> valuesList = value2.getArrayValue().getValuesList();
                            valuesList.getClass();
                            return value == null ? EvaluateResult.Companion.getFALSE() : ArrayKt.equalAny(value, valuesList);
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluateNotEqAny = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArrayKt$special$$inlined$binaryValueArrayFunction$2
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final n91 n91Var2 = list.get(1);
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArrayKt$special$$inlined$binaryValueArrayFunction$2.1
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
                            List<Value> valuesList = value2.getArrayValue().getValuesList();
                            valuesList.getClass();
                            return value == null ? EvaluateResult.Companion.getFALSE() : ArrayKt.notEqualAny(value, valuesList);
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluateArrayContains = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArrayKt$special$$inlined$binaryArrayValueFunction$1
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final n91 n91Var2 = list.get(1);
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArrayKt$special$$inlined$binaryArrayValueFunction$1.1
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
                            List<Value> valuesList = value.getArrayValue().getValuesList();
                            valuesList.getClass();
                            return value2 == null ? EvaluateResult.Companion.getFALSE() : ArrayKt.equalAny(value2, valuesList);
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluateArrayContainsAny = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArrayKt$special$$inlined$binaryArrayArrayFunction$1
            @Override // p000.n91
            public final n91 invoke(final List<? extends n91> list) {
                list.getClass();
                if (list.size() == 2) {
                    return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArrayKt$special$$inlined$binaryArrayArrayFunction$1.1
                        @Override // p000.n91
                        public final EvaluateResult invoke(MutableDocument mutableDocument) {
                            List<Value> valuesList;
                            List<Value> valuesList2;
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
                            Value.ValueTypeCase valueTypeCase = value != null ? value.getValueTypeCase() : null;
                            int i = valueTypeCase == null ? -1 : UtilsKt$binaryFunction$7.C07661.WhenMappings.$EnumSwitchMapping$0[valueTypeCase.ordinal()];
                            if (i == -1 || i == 1) {
                                valuesList = null;
                            } else {
                                if (i != 2) {
                                    return EvaluateResultError.INSTANCE;
                                }
                                valuesList = value.getArrayValue().getValuesList();
                            }
                            Value.ValueTypeCase valueTypeCase2 = value2 != null ? value2.getValueTypeCase() : null;
                            int i2 = valueTypeCase2 == null ? -1 : UtilsKt$binaryFunction$7.C07661.WhenMappings.$EnumSwitchMapping$0[valueTypeCase2.ordinal()];
                            if (i2 == -1 || i2 == 1) {
                                valuesList2 = null;
                            } else {
                                if (i2 != 2) {
                                    return EvaluateResultError.INSTANCE;
                                }
                                valuesList2 = value2.getArrayValue().getValuesList();
                            }
                            if (valuesList == null || valuesList2 == null) {
                                return EvaluateResult.Companion.getNULL();
                            }
                            for (Value value3 : valuesList) {
                                Iterator<Value> it = valuesList2.iterator();
                                while (it.hasNext()) {
                                    boolean zEquals$com_google_firebase_firebase_firestore = Values.Enterprise.INSTANCE.equals$com_google_firebase_firebase_firestore(value3, it.next());
                                    if (zEquals$com_google_firebase_firebase_firestore) {
                                        return EvaluateResult.Companion.getTRUE();
                                    }
                                    if (zEquals$com_google_firebase_firebase_firestore) {
                                        C0522cg.m1945e();
                                        return null;
                                    }
                                }
                            }
                            return EvaluateResult.Companion.getFALSE();
                        }
                    };
                }
                throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
            }
        };
        evaluateArrayContainsAll = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArrayKt$special$$inlined$binaryArrayArrayFunction$2
            @Override // p000.n91
            public final n91 invoke(final List<? extends n91> list) {
                list.getClass();
                if (list.size() == 2) {
                    return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArrayKt$special$$inlined$binaryArrayArrayFunction$2.1
                        @Override // p000.n91
                        public final EvaluateResult invoke(MutableDocument mutableDocument) {
                            List<Value> valuesList;
                            List<Value> valuesList2;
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
                            Value.ValueTypeCase valueTypeCase = value != null ? value.getValueTypeCase() : null;
                            int i = valueTypeCase == null ? -1 : UtilsKt$binaryFunction$7.C07661.WhenMappings.$EnumSwitchMapping$0[valueTypeCase.ordinal()];
                            if (i == -1 || i == 1) {
                                valuesList = null;
                            } else {
                                if (i != 2) {
                                    return EvaluateResultError.INSTANCE;
                                }
                                valuesList = value.getArrayValue().getValuesList();
                            }
                            Value.ValueTypeCase valueTypeCase2 = value2 != null ? value2.getValueTypeCase() : null;
                            int i2 = valueTypeCase2 == null ? -1 : UtilsKt$binaryFunction$7.C07661.WhenMappings.$EnumSwitchMapping$0[valueTypeCase2.ordinal()];
                            if (i2 == -1 || i2 == 1) {
                                valuesList2 = null;
                            } else {
                                if (i2 != 2) {
                                    return EvaluateResultError.INSTANCE;
                                }
                                valuesList2 = value2.getArrayValue().getValuesList();
                            }
                            if (valuesList == null || valuesList2 == null) {
                                return EvaluateResult.Companion.getNULL();
                            }
                            for (Value value3 : valuesList2) {
                                Iterator<Value> it = valuesList.iterator();
                                while (it.hasNext()) {
                                    boolean zEquals$com_google_firebase_firebase_firestore = Values.Enterprise.INSTANCE.equals$com_google_firebase_firebase_firestore(it.next(), value3);
                                    if (!zEquals$com_google_firebase_firebase_firestore) {
                                        if (zEquals$com_google_firebase_firebase_firestore) {
                                            C0522cg.m1945e();
                                            return null;
                                        }
                                    }
                                }
                                return EvaluateResult.Companion.getFALSE();
                            }
                            return EvaluateResult.Companion.getTRUE();
                        }
                    };
                }
                throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
            }
        };
        evaluateArrayLength = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArrayKt$special$$inlined$unaryArrayFunction$1
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArrayKt$special$$inlined$unaryArrayFunction$1.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        try {
                            Value value = ((EvaluateResult) n91Var.invoke(mutableDocument)).getValue();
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
                            List<Value> valuesList = value.getArrayValue().getValuesList();
                            valuesList.getClass();
                            return EvaluateResult.Companion.m12140long(valuesList.size());
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluateArrayReverse = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArrayKt$special$$inlined$unaryArrayFunction$2
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.ArrayKt$special$$inlined$unaryArrayFunction$2.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        try {
                            Value value = ((EvaluateResult) n91Var.invoke(mutableDocument)).getValue();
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
                            List<Value> valuesList = value.getArrayValue().getValuesList();
                            valuesList.getClass();
                            return EvaluateResult.Companion.value(Values.encodeValue(h10.m4376R0(valuesList)));
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluateArrayFirst = new C2954wd(0);
        evaluateArrayLast = new C2954wd(4);
        evaluateArrayFirstN = new C2954wd(5);
        evaluateArrayLastN = new C2954wd(6);
        evaluateArrayMinimum = new C2954wd(7);
        evaluateArrayMaximum = new C2954wd(8);
        evaluateArrayMinimumN = new C2954wd(9);
        evaluateArrayMaximumN = new C2954wd(10);
        evaluateJoin = new C2954wd(11);
        evaluateArrayGet = new C2954wd(12);
        evaluateArrayConcat = new C2954wd(1);
        evaluateArrayIndexOf = new C2954wd(2);
        evaluateArrayIndexOfAll = new C2954wd(3);
    }

    public static final EvaluateResultValue arrayConcatImpl(List<? extends List<Value>> list) {
        list.getClass();
        EvaluateResult.Companion companion = EvaluateResult.Companion;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            h10.m4392v0((Iterable) it.next(), arrayList);
        }
        return companion.value(Values.encodeValue(arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EvaluateResult equalAny(Value value, List<Value> list) {
        Iterator<Value> it = list.iterator();
        while (it.hasNext()) {
            boolean zEquals$com_google_firebase_firebase_firestore = Values.Enterprise.INSTANCE.equals$com_google_firebase_firebase_firestore(value, it.next());
            if (zEquals$com_google_firebase_firebase_firestore) {
                return EvaluateResult.Companion.getTRUE();
            }
            if (zEquals$com_google_firebase_firebase_firestore) {
                C0522cg.m1945e();
                return null;
            }
        }
        return EvaluateResult.Companion.getFALSE();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n91 evaluateArrayConcat$lambda$34(List list) {
        list.getClass();
        return new C2914vd(6, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EvaluateResult evaluateArrayConcat$lambda$34$lambda$33(List list, MutableDocument mutableDocument) {
        mutableDocument.getClass();
        if (list.size() < 2) {
            throw Assert.fail("Function should have at least 2 params, but %d were given.", Integer.valueOf(list.size()));
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        boolean z = false;
        while (it.hasNext()) {
            EvaluateResult evaluateResult = (EvaluateResult) ((n91) it.next()).invoke(mutableDocument);
            if (evaluateResult instanceof EvaluateResultValue) {
                EvaluateResultValue evaluateResultValue = (EvaluateResultValue) evaluateResult;
                Value value = evaluateResultValue.getValue();
                if (value == null || !value.hasArrayValue()) {
                    Value value2 = evaluateResultValue.getValue();
                    if (value2 == null || !value2.hasNullValue()) {
                        return EvaluateResultError.INSTANCE;
                    }
                } else {
                    List<Value> valuesList = evaluateResultValue.getValue().getArrayValue().getValuesList();
                    valuesList.getClass();
                    arrayList.add(valuesList);
                }
            } else if (!nz1.m7903b(evaluateResult, EvaluateResultUnset.INSTANCE)) {
                EvaluateResultError evaluateResultError = EvaluateResultError.INSTANCE;
                if (nz1.m7903b(evaluateResult, evaluateResultError)) {
                    return evaluateResultError;
                }
                C0522cg.m1945e();
                return null;
            }
            z = true;
        }
        return z ? EvaluateResult.Companion.getNULL() : arrayConcatImpl(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n91 evaluateArrayFirst$lambda$8(List list) {
        list.getClass();
        return new C2914vd(9, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EvaluateResult evaluateArrayFirst$lambda$8$lambda$7(List list, MutableDocument mutableDocument) {
        mutableDocument.getClass();
        if (list.size() != 1) {
            throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
        }
        EvaluateResult evaluateResult = (EvaluateResult) ((n91) list.get(0)).invoke(mutableDocument);
        if (evaluateResult.isError()) {
            return EvaluateResultError.INSTANCE;
        }
        if (evaluateResult.isUnset()) {
            return EvaluateResult.Companion.getNULL();
        }
        Value value = evaluateResult.getValue();
        value.getClass();
        if (value.hasNullValue()) {
            return EvaluateResult.Companion.getNULL();
        }
        if (!value.hasArrayValue()) {
            return EvaluateResultError.INSTANCE;
        }
        List<Value> valuesList = value.getArrayValue().getValuesList();
        if (valuesList.isEmpty()) {
            return EvaluateResultUnset.INSTANCE;
        }
        EvaluateResult.Companion companion = EvaluateResult.Companion;
        Object objM4361C0 = h10.m4361C0(valuesList);
        objM4361C0.getClass();
        return companion.value((Value) objM4361C0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n91 evaluateArrayFirstN$lambda$12(List list) {
        list.getClass();
        return new C2914vd(8, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EvaluateResult evaluateArrayFirstN$lambda$12$lambda$11(List list, MutableDocument mutableDocument) {
        mutableDocument.getClass();
        if (list.size() != 2) {
            throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
        }
        EvaluateResult evaluateResult = (EvaluateResult) ((n91) list.get(0)).invoke(mutableDocument);
        if (evaluateResult.isError()) {
            return EvaluateResultError.INSTANCE;
        }
        if (evaluateResult.isUnset()) {
            return EvaluateResult.Companion.getNULL();
        }
        Value value = evaluateResult.getValue();
        value.getClass();
        if (value.hasNullValue()) {
            return EvaluateResult.Companion.getNULL();
        }
        if (!value.hasArrayValue()) {
            return EvaluateResultError.INSTANCE;
        }
        List<Value> valuesList = value.getArrayValue().getValuesList();
        EvaluateResult evaluateResult2 = (EvaluateResult) ((n91) list.get(1)).invoke(mutableDocument);
        if (evaluateResult2.isError()) {
            return EvaluateResultError.INSTANCE;
        }
        Value value2 = evaluateResult2.getValue();
        if (value2 == null || !value2.hasIntegerValue()) {
            return EvaluateResultError.INSTANCE;
        }
        int integerValue = (int) value2.getIntegerValue();
        if (integerValue < 0) {
            return EvaluateResultError.INSTANCE;
        }
        int size = valuesList.size();
        if (integerValue > size) {
            integerValue = size;
        }
        return EvaluateResult.Companion.list(valuesList.subList(0, integerValue));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n91 evaluateArrayGet$lambda$32(List list) {
        list.getClass();
        return new C2914vd(5, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EvaluateResult evaluateArrayGet$lambda$32$lambda$31(List list, MutableDocument mutableDocument) {
        Value value;
        ArrayValue arrayValue;
        mutableDocument.getClass();
        if (list.size() != 2) {
            throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
        }
        EvaluateResult evaluateResult = (EvaluateResult) ((n91) list.get(0)).invoke(mutableDocument);
        Value value2 = evaluateResult.getValue();
        List<Value> valuesList = (value2 == null || !value2.hasArrayValue() || (value = evaluateResult.getValue()) == null || (arrayValue = value.getArrayValue()) == null) ? null : arrayValue.getValuesList();
        EvaluateResult evaluateResult2 = (EvaluateResult) ((n91) list.get(1)).invoke(mutableDocument);
        Value value3 = evaluateResult2.getValue();
        if (value3 == null || !value3.hasIntegerValue()) {
            return EvaluateResultError.INSTANCE;
        }
        Value value4 = evaluateResult2.getValue();
        Long lValueOf = value4 != null ? Long.valueOf(value4.getIntegerValue()) : null;
        if (valuesList == null) {
            return EvaluateResultUnset.INSTANCE;
        }
        lValueOf.getClass();
        long jLongValue = lValueOf.longValue();
        if (jLongValue >= valuesList.size() || jLongValue < (-valuesList.size())) {
            return EvaluateResultUnset.INSTANCE;
        }
        if (jLongValue < 0) {
            jLongValue += (long) valuesList.size();
        }
        EvaluateResult.Companion companion = EvaluateResult.Companion;
        Value value5 = valuesList.get((int) jLongValue);
        value5.getClass();
        return companion.value(value5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n91 evaluateArrayIndexOf$lambda$36(List list) {
        list.getClass();
        return new C2914vd(0, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EvaluateResult evaluateArrayIndexOf$lambda$36$lambda$35(List list, MutableDocument mutableDocument) {
        mutableDocument.getClass();
        if (list.size() != 3) {
            throw Assert.fail("Function should have exactly 3 params, but %d were given.", Integer.valueOf(list.size()));
        }
        EvaluateResult evaluateResult = (EvaluateResult) ((n91) list.get(0)).invoke(mutableDocument);
        EvaluateResult evaluateResult2 = (EvaluateResult) ((n91) list.get(1)).invoke(mutableDocument);
        EvaluateResult evaluateResult3 = (EvaluateResult) ((n91) list.get(2)).invoke(mutableDocument);
        if (evaluateResult.isError() || evaluateResult2.isError() || evaluateResult3.isError()) {
            return EvaluateResultError.INSTANCE;
        }
        Value value = evaluateResult3.getValue();
        if (value == null || !value.hasStringValue()) {
            return EvaluateResultError.INSTANCE;
        }
        Value value2 = evaluateResult3.getValue();
        String stringValue = value2 != null ? value2.getStringValue() : null;
        Value value3 = evaluateResult.getValue();
        if (value3 == null || Values.isNullValue(value3)) {
            return EvaluateResult.Companion.value(Values.NULL_VALUE);
        }
        if (!value3.hasArrayValue()) {
            return EvaluateResultError.INSTANCE;
        }
        Value value4 = evaluateResult2.getValue();
        if (value4 == null) {
            return EvaluateResult.Companion.value(Values.NULL_VALUE);
        }
        List<Value> valuesList = value3.getArrayValue().getValuesList();
        int i = -1;
        if (nz1.m7903b(stringValue, "last")) {
            int size = valuesList.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i2 = size - 1;
                    if (Values.Enterprise.INSTANCE.equals$com_google_firebase_firebase_firestore(valuesList.get(size), value4)) {
                        i = size;
                        break;
                    }
                    if (i2 < 0) {
                        break;
                    }
                    size = i2;
                }
            }
        } else {
            if (!nz1.m7903b(stringValue, "first")) {
                return EvaluateResultError.INSTANCE;
            }
            int size2 = valuesList.size();
            for (int i3 = 0; i3 < size2; i3++) {
                if (Values.Enterprise.INSTANCE.equals$com_google_firebase_firebase_firestore(valuesList.get(i3), value4)) {
                    i = i3;
                    break;
                }
            }
        }
        return EvaluateResult.Companion.value(Values.encodeValue(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n91 evaluateArrayIndexOfAll$lambda$38(List list) {
        list.getClass();
        return new C2914vd(11, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EvaluateResult evaluateArrayIndexOfAll$lambda$38$lambda$37(List list, MutableDocument mutableDocument) {
        mutableDocument.getClass();
        if (list.size() != 2) {
            throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
        }
        EvaluateResult evaluateResult = (EvaluateResult) ((n91) list.get(0)).invoke(mutableDocument);
        EvaluateResult evaluateResult2 = (EvaluateResult) ((n91) list.get(1)).invoke(mutableDocument);
        if (evaluateResult.isError() || evaluateResult2.isError()) {
            return EvaluateResultError.INSTANCE;
        }
        Value value = evaluateResult.getValue();
        if (value == null || Values.isNullValue(value)) {
            return EvaluateResult.Companion.value(Values.NULL_VALUE);
        }
        if (!value.hasArrayValue()) {
            return EvaluateResultError.INSTANCE;
        }
        Value value2 = evaluateResult2.getValue();
        if (value2 == null) {
            return EvaluateResult.Companion.value(Values.NULL_VALUE);
        }
        List<Value> valuesList = value.getArrayValue().getValuesList();
        ArrayList arrayList = new ArrayList();
        int size = valuesList.size();
        for (int i = 0; i < size; i++) {
            if (Values.Enterprise.INSTANCE.equals$com_google_firebase_firebase_firestore(valuesList.get(i), value2)) {
                arrayList.add(Values.encodeValue(i));
            }
        }
        return EvaluateResult.Companion.list(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n91 evaluateArrayLast$lambda$10(List list) {
        list.getClass();
        return new C2914vd(7, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EvaluateResult evaluateArrayLast$lambda$10$lambda$9(List list, MutableDocument mutableDocument) {
        mutableDocument.getClass();
        if (list.size() != 1) {
            throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
        }
        EvaluateResult evaluateResult = (EvaluateResult) ((n91) list.get(0)).invoke(mutableDocument);
        if (evaluateResult.isError()) {
            return EvaluateResultError.INSTANCE;
        }
        if (evaluateResult.isUnset()) {
            return EvaluateResult.Companion.getNULL();
        }
        Value value = evaluateResult.getValue();
        value.getClass();
        if (value.hasNullValue()) {
            return EvaluateResult.Companion.getNULL();
        }
        if (!value.hasArrayValue()) {
            return EvaluateResultError.INSTANCE;
        }
        List<Value> valuesList = value.getArrayValue().getValuesList();
        if (valuesList.isEmpty()) {
            return EvaluateResultUnset.INSTANCE;
        }
        EvaluateResult.Companion companion = EvaluateResult.Companion;
        Object objM4368J0 = h10.m4368J0(valuesList);
        objM4368J0.getClass();
        return companion.value((Value) objM4368J0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n91 evaluateArrayLastN$lambda$14(List list) {
        list.getClass();
        return new C2914vd(2, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EvaluateResult evaluateArrayLastN$lambda$14$lambda$13(List list, MutableDocument mutableDocument) {
        mutableDocument.getClass();
        if (list.size() != 2) {
            throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
        }
        EvaluateResult evaluateResult = (EvaluateResult) ((n91) list.get(0)).invoke(mutableDocument);
        if (evaluateResult.isError()) {
            return EvaluateResultError.INSTANCE;
        }
        if (evaluateResult.isUnset()) {
            return EvaluateResult.Companion.getNULL();
        }
        Value value = evaluateResult.getValue();
        value.getClass();
        if (value.hasNullValue()) {
            return EvaluateResult.Companion.getNULL();
        }
        if (!value.hasArrayValue()) {
            return EvaluateResultError.INSTANCE;
        }
        List<Value> valuesList = value.getArrayValue().getValuesList();
        EvaluateResult evaluateResult2 = (EvaluateResult) ((n91) list.get(1)).invoke(mutableDocument);
        if (evaluateResult2.isError()) {
            return EvaluateResultError.INSTANCE;
        }
        Value value2 = evaluateResult2.getValue();
        if (value2 == null || !value2.hasIntegerValue()) {
            return EvaluateResultError.INSTANCE;
        }
        int integerValue = (int) value2.getIntegerValue();
        if (integerValue < 0) {
            return EvaluateResultError.INSTANCE;
        }
        int size = valuesList.size();
        if (integerValue > size) {
            integerValue = size;
        }
        return EvaluateResult.Companion.list(valuesList.subList(valuesList.size() - integerValue, valuesList.size()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n91 evaluateArrayMaximum$lambda$18(List list) {
        list.getClass();
        return new C2914vd(4, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EvaluateResult evaluateArrayMaximum$lambda$18$lambda$17(List list, MutableDocument mutableDocument) {
        mutableDocument.getClass();
        if (list.size() != 1) {
            throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
        }
        EvaluateResult evaluateResult = (EvaluateResult) ((n91) list.get(0)).invoke(mutableDocument);
        if (evaluateResult.isError()) {
            return EvaluateResultError.INSTANCE;
        }
        if (evaluateResult.isUnset()) {
            return EvaluateResult.Companion.getNULL();
        }
        Value value = evaluateResult.getValue();
        value.getClass();
        if (value.hasNullValue()) {
            return EvaluateResult.Companion.getNULL();
        }
        if (!value.hasArrayValue()) {
            return EvaluateResultError.INSTANCE;
        }
        List<Value> valuesList = value.getArrayValue().getValuesList();
        if (valuesList.isEmpty()) {
            return EvaluateResult.Companion.getNULL();
        }
        Value value2 = valuesList.get(0);
        int size = valuesList.size();
        for (int i = 1; i < size; i++) {
            if (Values.Enterprise.INSTANCE.strictCompare$com_google_firebase_firebase_firestore(valuesList.get(i), value2) == Values.Enterprise.CompareResult.GREATER_THAN) {
                value2 = valuesList.get(i);
            }
        }
        EvaluateResult.Companion companion = EvaluateResult.Companion;
        value2.getClass();
        return companion.value(value2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n91 evaluateArrayMaximumN$lambda$26(List list) {
        list.getClass();
        return new C2914vd(12, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EvaluateResult evaluateArrayMaximumN$lambda$26$lambda$25(List list, MutableDocument mutableDocument) {
        Value value;
        ArrayValue arrayValue;
        mutableDocument.getClass();
        if (list.size() != 2) {
            throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
        }
        EvaluateResult evaluateResult = (EvaluateResult) ((n91) list.get(0)).invoke(mutableDocument);
        Value value2 = evaluateResult.getValue();
        int i = 1;
        List<Value> valuesList = (value2 == null || !value2.hasArrayValue() || (value = evaluateResult.getValue()) == null || (arrayValue = value.getArrayValue()) == null) ? null : arrayValue.getValuesList();
        EvaluateResult evaluateResult2 = (EvaluateResult) ((n91) list.get(1)).invoke(mutableDocument);
        Value value3 = evaluateResult2.getValue();
        if (value3 == null || !value3.hasIntegerValue()) {
            return EvaluateResultError.INSTANCE;
        }
        Value value4 = evaluateResult2.getValue();
        Integer numValueOf = value4 != null ? Integer.valueOf((int) value4.getIntegerValue()) : null;
        if (valuesList == null) {
            return EvaluateResultUnset.INSTANCE;
        }
        numValueOf.getClass();
        if (numValueOf.intValue() < 0) {
            return EvaluateResultError.INSTANCE;
        }
        List listM4381W0 = h10.m4381W0(valuesList, new C3042yd(new C2996xd(i), i));
        int iIntValue = numValueOf.intValue();
        int size = listM4381W0.size();
        if (iIntValue > size) {
            iIntValue = size;
        }
        return EvaluateResult.Companion.list(listM4381W0.subList(0, iIntValue));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int evaluateArrayMaximumN$lambda$26$lambda$25$lambda$23(Value value, Value value2) {
        int i = WhenMappings.$EnumSwitchMapping$0[Values.Enterprise.INSTANCE.strictCompare$com_google_firebase_firebase_firestore(value, value2).ordinal()];
        if (i != 1) {
            return i != 2 ? 0 : -1;
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int evaluateArrayMaximumN$lambda$26$lambda$25$lambda$24(ba1 ba1Var, Object obj, Object obj2) {
        return ((Number) ba1Var.invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n91 evaluateArrayMinimum$lambda$16(List list) {
        list.getClass();
        return new C2914vd(10, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EvaluateResult evaluateArrayMinimum$lambda$16$lambda$15(List list, MutableDocument mutableDocument) {
        mutableDocument.getClass();
        if (list.size() != 1) {
            throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
        }
        EvaluateResult evaluateResult = (EvaluateResult) ((n91) list.get(0)).invoke(mutableDocument);
        if (evaluateResult.isError()) {
            return EvaluateResultError.INSTANCE;
        }
        if (evaluateResult.isUnset()) {
            return EvaluateResult.Companion.getNULL();
        }
        Value value = evaluateResult.getValue();
        value.getClass();
        if (value.hasNullValue()) {
            return EvaluateResult.Companion.getNULL();
        }
        if (!value.hasArrayValue()) {
            return EvaluateResultError.INSTANCE;
        }
        List<Value> valuesList = value.getArrayValue().getValuesList();
        if (valuesList.isEmpty()) {
            return EvaluateResult.Companion.getNULL();
        }
        Value value2 = valuesList.get(0);
        int size = valuesList.size();
        for (int i = 1; i < size; i++) {
            if (Values.Enterprise.INSTANCE.strictCompare$com_google_firebase_firebase_firestore(valuesList.get(i), value2) == Values.Enterprise.CompareResult.LESS_THAN) {
                value2 = valuesList.get(i);
            }
        }
        EvaluateResult.Companion companion = EvaluateResult.Companion;
        value2.getClass();
        return companion.value(value2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n91 evaluateArrayMinimumN$lambda$22(List list) {
        list.getClass();
        return new C2914vd(1, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EvaluateResult evaluateArrayMinimumN$lambda$22$lambda$21(List list, MutableDocument mutableDocument) {
        Value value;
        ArrayValue arrayValue;
        mutableDocument.getClass();
        if (list.size() != 2) {
            throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
        }
        int i = 0;
        EvaluateResult evaluateResult = (EvaluateResult) ((n91) list.get(0)).invoke(mutableDocument);
        Value value2 = evaluateResult.getValue();
        List<Value> valuesList = (value2 == null || !value2.hasArrayValue() || (value = evaluateResult.getValue()) == null || (arrayValue = value.getArrayValue()) == null) ? null : arrayValue.getValuesList();
        EvaluateResult evaluateResult2 = (EvaluateResult) ((n91) list.get(1)).invoke(mutableDocument);
        Value value3 = evaluateResult2.getValue();
        if (value3 == null || !value3.hasIntegerValue()) {
            return EvaluateResultError.INSTANCE;
        }
        Value value4 = evaluateResult2.getValue();
        Integer numValueOf = value4 != null ? Integer.valueOf((int) value4.getIntegerValue()) : null;
        if (valuesList == null) {
            return EvaluateResultUnset.INSTANCE;
        }
        numValueOf.getClass();
        if (numValueOf.intValue() < 0) {
            return EvaluateResultError.INSTANCE;
        }
        List listM4381W0 = h10.m4381W0(valuesList, new C3042yd(new C2996xd(i), i));
        int iIntValue = numValueOf.intValue();
        int size = listM4381W0.size();
        if (iIntValue > size) {
            iIntValue = size;
        }
        return EvaluateResult.Companion.list(listM4381W0.subList(0, iIntValue));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int evaluateArrayMinimumN$lambda$22$lambda$21$lambda$19(Value value, Value value2) {
        int i = WhenMappings.$EnumSwitchMapping$0[Values.Enterprise.INSTANCE.strictCompare$com_google_firebase_firebase_firestore(value, value2).ordinal()];
        if (i != 1) {
            return i != 2 ? 0 : 1;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int evaluateArrayMinimumN$lambda$22$lambda$21$lambda$20(ba1 ba1Var, Object obj, Object obj2) {
        return ((Number) ba1Var.invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n91 evaluateJoin$lambda$28(List list) {
        list.getClass();
        return new C2914vd(3, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EvaluateResult evaluateJoin$lambda$28$lambda$27(List list, MutableDocument mutableDocument) {
        mutableDocument.getClass();
        if (list.size() != 2) {
            throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
        }
        boolean z = false;
        EvaluateResult evaluateResult = (EvaluateResult) ((n91) list.get(0)).invoke(mutableDocument);
        if (evaluateResult instanceof EvaluateResultError) {
            return EvaluateResultError.INSTANCE;
        }
        if (evaluateResult instanceof EvaluateResultUnset) {
            return EvaluateResultError.INSTANCE;
        }
        EvaluateResult.Companion companion = EvaluateResult.Companion;
        if (nz1.m7903b(evaluateResult, companion.getNULL())) {
            z = true;
        } else {
            Value value = evaluateResult.getValue();
            if ((value != null ? value.getValueTypeCase() : null) != Value.ValueTypeCase.ARRAY_VALUE) {
                return EvaluateResultError.INSTANCE;
            }
        }
        EvaluateResult evaluateResult2 = (EvaluateResult) ((n91) list.get(1)).invoke(mutableDocument);
        if (evaluateResult2 instanceof EvaluateResultError) {
            return EvaluateResultError.INSTANCE;
        }
        if (evaluateResult2 instanceof EvaluateResultUnset) {
            return EvaluateResultError.INSTANCE;
        }
        if (nz1.m7903b(evaluateResult2, companion.getNULL())) {
            return companion.getNULL();
        }
        Value value2 = evaluateResult2.getValue();
        Value.ValueTypeCase valueTypeCase = value2 != null ? value2.getValueTypeCase() : null;
        int i = valueTypeCase == null ? -1 : WhenMappings.$EnumSwitchMapping$1[valueTypeCase.ordinal()];
        if (i == 1) {
            if (z) {
                return companion.getNULL();
            }
            Value value3 = evaluateResult.getValue();
            ArrayValue arrayValue = value3 != null ? value3.getArrayValue() : null;
            arrayValue.getClass();
            List<Value> valuesList = arrayValue.getValuesList();
            valuesList.getClass();
            Value value4 = evaluateResult2.getValue();
            String stringValue = value4 != null ? value4.getStringValue() : null;
            stringValue.getClass();
            return joinStrings(valuesList, stringValue);
        }
        if (i != 2) {
            return EvaluateResultError.INSTANCE;
        }
        if (z) {
            return companion.getNULL();
        }
        Value value5 = evaluateResult.getValue();
        ArrayValue arrayValue2 = value5 != null ? value5.getArrayValue() : null;
        arrayValue2.getClass();
        List<Value> valuesList2 = arrayValue2.getValuesList();
        valuesList2.getClass();
        Value value6 = evaluateResult2.getValue();
        ByteString bytesValue = value6 != null ? value6.getBytesValue() : null;
        bytesValue.getClass();
        return joinBytes(valuesList2, bytesValue);
    }

    public static final n91 getEvaluateArray() {
        return evaluateArray;
    }

    public static final n91 getEvaluateArrayConcat() {
        return evaluateArrayConcat;
    }

    public static final n91 getEvaluateArrayContains() {
        return evaluateArrayContains;
    }

    public static final n91 getEvaluateArrayContainsAll() {
        return evaluateArrayContainsAll;
    }

    public static final n91 getEvaluateArrayContainsAny() {
        return evaluateArrayContainsAny;
    }

    public static final n91 getEvaluateArrayFirst() {
        return evaluateArrayFirst;
    }

    public static final n91 getEvaluateArrayFirstN() {
        return evaluateArrayFirstN;
    }

    public static final n91 getEvaluateArrayGet() {
        return evaluateArrayGet;
    }

    public static final n91 getEvaluateArrayIndexOf() {
        return evaluateArrayIndexOf;
    }

    public static final n91 getEvaluateArrayIndexOfAll() {
        return evaluateArrayIndexOfAll;
    }

    public static final n91 getEvaluateArrayLast() {
        return evaluateArrayLast;
    }

    public static final n91 getEvaluateArrayLastN() {
        return evaluateArrayLastN;
    }

    public static final n91 getEvaluateArrayLength() {
        return evaluateArrayLength;
    }

    public static final n91 getEvaluateArrayMaximum() {
        return evaluateArrayMaximum;
    }

    public static final n91 getEvaluateArrayMaximumN() {
        return evaluateArrayMaximumN;
    }

    public static final n91 getEvaluateArrayMinimum() {
        return evaluateArrayMinimum;
    }

    public static final n91 getEvaluateArrayMinimumN() {
        return evaluateArrayMinimumN;
    }

    public static final n91 getEvaluateArrayReverse() {
        return evaluateArrayReverse;
    }

    public static final n91 getEvaluateEqAny() {
        return evaluateEqAny;
    }

    public static final n91 getEvaluateJoin() {
        return evaluateJoin;
    }

    public static final n91 getEvaluateNotEqAny() {
        return evaluateNotEqAny;
    }

    private static final EvaluateResult joinBytes(List<Value> list, ByteString byteString) {
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        boolean z = true;
        for (int i = 0; i < size; i++) {
            Value.ValueTypeCase valueTypeCase = list.get(i).getValueTypeCase();
            int i2 = valueTypeCase == null ? -1 : WhenMappings.$EnumSwitchMapping$1[valueTypeCase.ordinal()];
            if (i2 == 2) {
                if (!z) {
                    for (Byte b : byteString) {
                        b.getClass();
                        arrayList.add(b);
                    }
                }
                ByteString bytesValue = list.get(i).getBytesValue();
                bytesValue.getClass();
                for (Byte b2 : bytesValue) {
                    b2.getClass();
                    arrayList.add(b2);
                }
                z = false;
            } else if (i2 != 3) {
                return EvaluateResultError.INSTANCE;
            }
        }
        return EvaluateResult.Companion.value(Values.encodeValue(h10.m4383Y0(arrayList)));
    }

    private static final EvaluateResult joinStrings(List<Value> list, String str) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        boolean z = true;
        for (int i = 0; i < size; i++) {
            Value value = list.get(i);
            Value.ValueTypeCase valueTypeCase = value.getValueTypeCase();
            int i2 = valueTypeCase == null ? -1 : WhenMappings.$EnumSwitchMapping$1[valueTypeCase.ordinal()];
            if (i2 == 1) {
                if (!z) {
                    sb.append(str);
                }
                sb.append(value.getStringValue());
                z = false;
            } else if (i2 != 3) {
                return EvaluateResultError.INSTANCE;
            }
        }
        return EvaluateResult.Companion.string(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EvaluateResult notEqualAny(Value value, List<Value> list) {
        Iterator<Value> it = list.iterator();
        while (it.hasNext()) {
            boolean zEquals$com_google_firebase_firebase_firestore = Values.Enterprise.INSTANCE.equals$com_google_firebase_firebase_firestore(value, it.next());
            if (zEquals$com_google_firebase_firebase_firestore) {
                return EvaluateResult.Companion.getFALSE();
            }
            if (zEquals$com_google_firebase_firebase_firestore) {
                C0522cg.m1945e();
                return null;
            }
        }
        return EvaluateResult.Companion.getTRUE();
    }
}
