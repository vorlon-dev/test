package com.google.firebase.firestore.pipeline.evaluation;

import android.os.Build;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.model.Values;
import com.google.firebase.firestore.util.Assert;
import com.google.firestore.p005v1.Value;
import java.util.List;
import p000.n91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class VectorKt {
    private static final n91 evaluateVectorLength = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.VectorKt$special$$inlined$unaryValueFunction$1
        @Override // p000.n91
        public final n91 invoke(List<? extends n91> list) {
            list.getClass();
            if (list.size() != 1) {
                throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
            }
            final n91 n91Var = list.get(0);
            return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.VectorKt$special$$inlined$unaryValueFunction$1.1
                @Override // p000.n91
                public final EvaluateResult invoke(MutableDocument mutableDocument) {
                    mutableDocument.getClass();
                    try {
                        EvaluateResult evaluateResult = (EvaluateResult) n91Var.invoke(mutableDocument);
                        if (evaluateResult.isError()) {
                            return EvaluateResultError.INSTANCE;
                        }
                        Value value = evaluateResult.getValue();
                        Value.ValueTypeCase valueTypeCase = value != null ? value.getValueTypeCase() : null;
                        int i = valueTypeCase == null ? -1 : UtilsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase.ordinal()];
                        if (i == -1 || i == 1) {
                            return EvaluateResult.Companion.getNULL();
                        }
                        Value value2 = evaluateResult.getValue();
                        value2.getClass();
                        return (value2.getValueTypeCase() == Value.ValueTypeCase.MAP_VALUE && Values.isVectorValue(value2)) ? EvaluateResult.Companion.m12141long(GenericsKt.vectorLengthImpl(value2)) : EvaluateResultError.INSTANCE;
                    } catch (Exception unused) {
                        return EvaluateResultError.INSTANCE;
                    }
                }
            };
        }
    };
    private static final n91 evaluateCosineDistance = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.VectorKt$special$$inlined$binaryVectorVectorFunction$1
        @Override // p000.n91
        public final n91 invoke(List<? extends n91> list) {
            list.getClass();
            if (list.size() != 2) {
                throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
            }
            final n91 n91Var = list.get(0);
            final n91 n91Var2 = list.get(1);
            return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.VectorKt$special$$inlined$binaryVectorVectorFunction$1.1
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
                            return VectorKt.cosineDistance(vectorValue, vectorValue2);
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
    private static final n91 evaluateDotProductDistance = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.VectorKt$special$$inlined$binaryVectorVectorFunction$2
        @Override // p000.n91
        public final n91 invoke(List<? extends n91> list) {
            list.getClass();
            if (list.size() != 2) {
                throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
            }
            final n91 n91Var = list.get(0);
            final n91 n91Var2 = list.get(1);
            return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.VectorKt$special$$inlined$binaryVectorVectorFunction$2.1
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
                            return VectorKt.dotProductDistance(vectorValue, vectorValue2);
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
    private static final n91 evaluateEuclideanDistance = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.VectorKt$special$$inlined$binaryVectorVectorFunction$3
        @Override // p000.n91
        public final n91 invoke(List<? extends n91> list) {
            list.getClass();
            if (list.size() != 2) {
                throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
            }
            final n91 n91Var = list.get(0);
            final n91 n91Var2 = list.get(1);
            return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.VectorKt$special$$inlined$binaryVectorVectorFunction$3.1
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
                            return VectorKt.euclideanDistance(vectorValue, vectorValue2);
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

    public static final EvaluateResult cosineDistance(double[] dArr, double[] dArr2) {
        dArr.getClass();
        dArr2.getClass();
        if (dArr.length != dArr2.length) {
            return EvaluateResultError.INSTANCE;
        }
        int length = dArr.length & (-4);
        double dFma = 0.0d;
        double dFma2 = 0.0d;
        double dFma3 = 0.0d;
        double dFma4 = 0.0d;
        double dFma5 = 0.0d;
        double dFma6 = 0.0d;
        double dFma7 = 0.0d;
        double dFma8 = 0.0d;
        double dFma9 = 0.0d;
        double dFma10 = 0.0d;
        double dFma11 = 0.0d;
        double dFma12 = 0.0d;
        int i = 0;
        while (i < length) {
            dFma2 = fma(dArr[i], dArr2[i], dFma2);
            int i2 = i + 1;
            dFma = fma(dArr[i2], dArr2[i2], dFma);
            int i3 = i + 2;
            int i4 = i;
            dFma3 = fma(dArr[i3], dArr2[i3], dFma3);
            int i5 = i4 + 3;
            dFma4 = fma(dArr[i5], dArr2[i5], dFma4);
            double d = dArr[i4];
            dFma5 = fma(d, d, dFma5);
            double d2 = dArr[i2];
            dFma6 = fma(d2, d2, dFma6);
            double d3 = dArr[i3];
            dFma7 = fma(d3, d3, dFma7);
            double d4 = dArr[i5];
            dFma8 = fma(d4, d4, dFma8);
            double d5 = dArr2[i4];
            dFma9 = fma(d5, d5, dFma9);
            double d6 = dArr2[i2];
            dFma10 = fma(d6, d6, dFma10);
            double d7 = dArr2[i3];
            dFma11 = fma(d7, d7, dFma11);
            double d8 = dArr2[i5];
            dFma12 = fma(d8, d8, dFma12);
            i = i4 + 4;
        }
        double d9 = dFma2 + dFma + dFma3 + dFma4;
        double d10 = dFma5 + dFma6 + dFma7 + dFma8;
        double d11 = dFma9 + dFma10 + dFma11 + dFma12;
        int length2 = dArr.length;
        while (length < length2) {
            double d12 = dArr[length];
            double d13 = dArr2[length];
            d9 += d12 * d13;
            d10 = (d12 * d12) + d10;
            d11 = (d13 * d13) + d11;
            length++;
        }
        double dSqrt = 1.0d - (d9 / Math.sqrt(d10 * d11));
        return Double.isNaN(dSqrt) ? EvaluateResultError.INSTANCE : EvaluateResult.Companion.m12139double(dSqrt);
    }

    public static final EvaluateResult dotProductDistance(double[] dArr, double[] dArr2) {
        dArr.getClass();
        dArr2.getClass();
        if (dArr.length != dArr2.length) {
            return EvaluateResultError.INSTANCE;
        }
        int length = dArr.length & (-4);
        double dFma = 0.0d;
        double dFma2 = 0.0d;
        double dFma3 = 0.0d;
        double dFma4 = 0.0d;
        int i = 0;
        while (i < length) {
            dFma2 = fma(dArr[i], dArr2[i], dFma2);
            int i2 = i + 1;
            dFma = fma(dArr[i2], dArr2[i2], dFma);
            int i3 = i + 2;
            double d = dArr[i3];
            double d2 = dArr2[i3];
            int i4 = i;
            dFma3 = fma(d, d2, dFma3);
            int i5 = i4 + 3;
            dFma4 = fma(dArr[i5], dArr2[i5], dFma4);
            i = i4 + 4;
        }
        double d3 = dFma2 + dFma + dFma3 + dFma4;
        int length2 = dArr.length;
        while (length < length2) {
            d3 += dArr[length] * dArr2[length];
            length++;
        }
        return EvaluateResult.Companion.m12139double(d3);
    }

    public static final EvaluateResult euclideanDistance(double[] dArr, double[] dArr2) {
        dArr.getClass();
        dArr2.getClass();
        if (dArr.length != dArr2.length) {
            return EvaluateResultError.INSTANCE;
        }
        int length = dArr.length & (-4);
        double dFma = 0.0d;
        double dFma2 = 0.0d;
        double dFma3 = 0.0d;
        double dFma4 = 0.0d;
        for (int i = 0; i < length; i += 4) {
            double d = dArr[i] - dArr2[i];
            int i2 = i + 1;
            double d2 = dArr[i2] - dArr2[i2];
            int i3 = i + 2;
            double d3 = dArr[i3] - dArr2[i3];
            int i4 = i + 3;
            double d4 = dArr[i4] - dArr2[i4];
            dFma2 = fma(d, d, dFma2);
            dFma = fma(d2, d2, dFma);
            dFma3 = fma(d3, d3, dFma3);
            dFma4 = fma(d4, d4, dFma4);
        }
        double d5 = dFma2 + dFma + dFma3 + dFma4;
        int length2 = dArr.length;
        double dFma5 = d5;
        while (length < length2) {
            double d6 = dArr[length] - dArr2[length];
            dFma5 = fma(d6, d6, dFma5);
            length++;
        }
        return EvaluateResult.Companion.m12139double(Math.sqrt(dFma5));
    }

    private static final double fma(double d, double d2, double d3) {
        return Build.VERSION.SDK_INT >= 33 ? nativeFma(d, d2, d3) : (d * d2) + d3;
    }

    public static final n91 getEvaluateCosineDistance() {
        return evaluateCosineDistance;
    }

    public static final n91 getEvaluateDotProductDistance() {
        return evaluateDotProductDistance;
    }

    public static final n91 getEvaluateEuclideanDistance() {
        return evaluateEuclideanDistance;
    }

    public static final n91 getEvaluateVectorLength() {
        return evaluateVectorLength;
    }

    private static final double nativeFma(double d, double d2, double d3) {
        return Math.fma(d, d2, d3);
    }
}
