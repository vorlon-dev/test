package com.google.firebase.firestore.pipeline.evaluation;

import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.model.Values;
import com.google.firebase.firestore.util.Assert;
import com.google.firestore.p005v1.Value;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p000.C2914vd;
import p000.n91;
import p000.rd2;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class MapsKt {
    private static final n91 evaluateMapGet = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.MapsKt$special$$inlined$binaryValueValueFunction$1
        @Override // p000.n91
        public final n91 invoke(List<? extends n91> list) {
            list.getClass();
            if (list.size() != 2) {
                throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
            }
            final n91 n91Var = list.get(0);
            final n91 n91Var2 = list.get(1);
            return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.MapsKt$special$$inlined$binaryValueValueFunction$1.1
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
                        Map<String, Value> fieldsMap = (value == null || !Values.isMapValue(value) || Values.isVectorValue(value)) ? null : value.getMapValue().getFieldsMap();
                        Value.ValueTypeCase valueTypeCase = value2 != null ? value2.getValueTypeCase() : null;
                        if ((valueTypeCase == null ? -1 : MapsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase.ordinal()]) != 1) {
                            return EvaluateResultError.INSTANCE;
                        }
                        Value value3 = fieldsMap != null ? fieldsMap.get(value2.getStringValue()) : null;
                        return value3 == null ? EvaluateResultUnset.INSTANCE : new EvaluateResultValue(value3);
                    } catch (Exception unused) {
                        return EvaluateResultError.INSTANCE;
                    }
                }
            };
        }
    };
    private static final n91 evaluateMap = new rd2(5);

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Value.ValueTypeCase.values().length];
            try {
                iArr[Value.ValueTypeCase.STRING_VALUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n91 evaluateMap$lambda$2(List list) {
        list.getClass();
        if (list.size() % 2 == 0) {
            return new C2914vd(16, list);
        }
        throw Assert.fail("Function should have even number of params, but %d were given.", Integer.valueOf(list.size()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EvaluateResult evaluateMap$lambda$2$lambda$1(List list, MutableDocument mutableDocument) {
        mutableDocument.getClass();
        HashMap map = new HashMap(list.size() / 2);
        int i = 0;
        int iM11701p = ym4.m11701p(0, list.size() - 1, 2);
        if (iM11701p >= 0) {
            while (true) {
                Value value = ((EvaluateResult) ((n91) list.get(i)).invoke(mutableDocument)).getValue();
                if (value == null) {
                    return EvaluateResultError.INSTANCE;
                }
                if (!value.hasStringValue()) {
                    return EvaluateResultError.INSTANCE;
                }
                Value value2 = ((EvaluateResult) ((n91) list.get(i + 1)).invoke(mutableDocument)).getValue();
                if (value2 == null) {
                    return EvaluateResultError.INSTANCE;
                }
                String stringValue = value.getStringValue();
                stringValue.getClass();
                if (map.put(stringValue, value2) != null) {
                    return EvaluateResultError.INSTANCE;
                }
                if (i != iM11701p) {
                    i += 2;
                }
            }
        }
        return new EvaluateResultValue(Values.encodeValue(map));
    }

    public static final n91 getEvaluateMap() {
        return evaluateMap;
    }

    public static final n91 getEvaluateMapGet() {
        return evaluateMapGet;
    }
}
