package com.google.firebase.firestore.pipeline.evaluation;

import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.model.Values;
import com.google.firebase.firestore.util.Assert;
import com.google.firestore.p005v1.Value;
import com.google.protobuf.ByteString;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p000.C0522cg;
import p000.C2440ky;
import p000.C2914vd;
import p000.a34;
import p000.j10;
import p000.n91;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class GenericsKt {
    private static final n91 evaluateLength = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.GenericsKt$special$$inlined$unaryValueFunction$1
        @Override // p000.n91
        public final n91 invoke(List<? extends n91> list) {
            list.getClass();
            if (list.size() != 1) {
                throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
            }
            final n91 n91Var = list.get(0);
            return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.GenericsKt$special$$inlined$unaryValueFunction$1.1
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
                        int i = -1;
                        int i2 = valueTypeCase == null ? -1 : UtilsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase.ordinal()];
                        if (i2 == -1 || i2 == 1) {
                            return EvaluateResult.Companion.getNULL();
                        }
                        Value value2 = evaluateResult.getValue();
                        value2.getClass();
                        Value.ValueTypeCase valueTypeCase2 = value2.getValueTypeCase();
                        if (valueTypeCase2 != null) {
                            i = GenericsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase2.ordinal()];
                        }
                        if (i == 1) {
                            EvaluateResult.Companion companion = EvaluateResult.Companion;
                            String stringValue = value2.getStringValue();
                            stringValue.getClass();
                            return companion.m12140long(stringValue.codePointCount(0, value2.getStringValue().length()));
                        }
                        if (i == 2) {
                            return EvaluateResult.Companion.m12140long(value2.getBytesValue().size());
                        }
                        if (i == 3) {
                            return EvaluateResult.Companion.m12140long(value2.getArrayValue().getValuesCount());
                        }
                        if (i != 4) {
                            return EvaluateResultError.INSTANCE;
                        }
                        return Values.isVectorValue(value2) ? EvaluateResult.Companion.m12141long(GenericsKt.vectorLengthImpl(value2)) : EvaluateResult.Companion.m12140long(value2.getMapValue().getFieldsMap().size());
                    } catch (Exception unused) {
                        return EvaluateResultError.INSTANCE;
                    }
                }
            };
        }
    };
    private static final n91 evaluateConcat = new C2440ky(27);

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Value.ValueTypeCase.values().length];
            try {
                iArr[Value.ValueTypeCase.STRING_VALUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Value.ValueTypeCase.BYTES_VALUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Value.ValueTypeCase.ARRAY_VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Value.ValueTypeCase.MAP_VALUE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final EvaluateResultValue bytesConcat(List<? extends ByteString> list) {
        EvaluateResult.Companion companion = EvaluateResult.Companion;
        ArrayList arrayList = new ArrayList(j10.m6215t0(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ByteString) it.next()).toByteArray());
        }
        Iterator it2 = arrayList.iterator();
        if (!it2.hasNext()) {
            a34.m138k("Empty collection can't be reduced.");
            return null;
        }
        Object next = it2.next();
        while (it2.hasNext()) {
            byte[] bArr = (byte[]) it2.next();
            byte[] bArr2 = (byte[]) next;
            bArr2.getClass();
            bArr.getClass();
            int length = bArr2.length;
            int length2 = bArr.length;
            next = Arrays.copyOf(bArr2, length + length2);
            System.arraycopy(bArr, 0, next, length, length2);
        }
        next.getClass();
        return companion.value(Values.encodeValue((byte[]) next));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n91 evaluateConcat$lambda$6(List list) {
        list.getClass();
        return new C2914vd(13, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EvaluateResult evaluateConcat$lambda$6$lambda$5(List list, MutableDocument mutableDocument) {
        int i;
        mutableDocument.getClass();
        if (list.size() < 2) {
            throw Assert.fail("Function should have at least 2 params, but %d were given.", Integer.valueOf(list.size()));
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        boolean z = false;
        Value value = null;
        while (true) {
            if (!it.hasNext()) {
                if (z) {
                    return EvaluateResult.Companion.getNULL();
                }
                Value.ValueTypeCase valueTypeCase = value != null ? value.getValueTypeCase() : null;
                i = valueTypeCase != null ? WhenMappings.$EnumSwitchMapping$0[valueTypeCase.ordinal()] : -1;
                if (i == 1) {
                    EvaluateResult.Companion companion = EvaluateResult.Companion;
                    StringBuilder sb = new StringBuilder();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        sb.append(((Value) it2.next()).getStringValue());
                    }
                    return companion.string(sb.toString());
                }
                if (i == 2) {
                    ArrayList arrayList2 = new ArrayList(j10.m6215t0(arrayList, 10));
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        arrayList2.add(((Value) it3.next()).getBytesValue());
                    }
                    return bytesConcat(arrayList2);
                }
                if (i != 3) {
                    C0522cg.m1953m("Unreachable");
                    return null;
                }
                ArrayList arrayList3 = new ArrayList(j10.m6215t0(arrayList, 10));
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    arrayList3.add(((Value) it4.next()).getArrayValue().getValuesList());
                }
                return ArrayKt.arrayConcatImpl(arrayList3);
            }
            EvaluateResult evaluateResult = (EvaluateResult) ((n91) it.next()).invoke(mutableDocument);
            if (evaluateResult instanceof EvaluateResultError) {
                return EvaluateResultError.INSTANCE;
            }
            if ((evaluateResult instanceof EvaluateResultUnset) || nz1.m7903b(evaluateResult, EvaluateResult.Companion.getNULL())) {
                z = true;
            } else {
                if (value == null) {
                    Value value2 = evaluateResult.getValue();
                    Value.ValueTypeCase valueTypeCase2 = value2 != null ? value2.getValueTypeCase() : null;
                    i = valueTypeCase2 != null ? WhenMappings.$EnumSwitchMapping$0[valueTypeCase2.ordinal()] : -1;
                    if (i != 1 && i != 2 && i != 3) {
                        return EvaluateResultError.INSTANCE;
                    }
                    value = evaluateResult.getValue();
                } else {
                    Value.ValueTypeCase valueTypeCase3 = value.getValueTypeCase();
                    Value value3 = evaluateResult.getValue();
                    if (valueTypeCase3 != (value3 != null ? value3.getValueTypeCase() : null)) {
                        return EvaluateResultError.INSTANCE;
                    }
                }
                Value value4 = evaluateResult.getValue();
                value4.getClass();
                arrayList.add(value4);
            }
        }
    }

    public static final n91 getEvaluateConcat() {
        return evaluateConcat;
    }

    public static final n91 getEvaluateLength() {
        return evaluateLength;
    }

    public static final long vectorLengthImpl(Value value) {
        value.getClass();
        Value value2 = value.getMapValue().getFieldsMap().get("value");
        value2.getClass();
        return value2.getArrayValue().getValuesCount();
    }
}
