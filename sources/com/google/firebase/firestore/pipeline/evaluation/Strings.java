package com.google.firebase.firestore.pipeline.evaluation;

import android.icu.lang.UCharacter;
import com.google.firebase.firestore.Blob;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.model.Values;
import com.google.firebase.firestore.util.Assert;
import com.google.firebase.firestore.util.RegexUtils;
import com.google.firestore.p005v1.Value;
import com.google.protobuf.ByteString;
import com.google.protobuf.DescriptorProtos;
import com.ryanheise.audioservice.AudioService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import p000.C2542my;
import p000.C3113zx;
import p000.ba1;
import p000.er1;
import p000.fa3;
import p000.gr3;
import p000.h10;
import p000.ir1;
import p000.kk3;
import p000.l91;
import p000.mh2;
import p000.n91;
import p000.o74;
import p000.oq4;
import p000.um3;
import p000.v74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class Strings {
    private static final n91 evaluateByteLength;
    private static final n91 evaluateCharLength;
    private static final n91 evaluateEndsWith;
    private static final n91 evaluateLike;
    private static final n91 evaluateRegexContains;
    private static final n91 evaluateRegexFind;
    private static final n91 evaluateRegexFindAll;
    private static final n91 evaluateRegexMatch;
    private static final n91 evaluateReverse;
    private static final n91 evaluateSplit;
    private static final n91 evaluateStartsWith;
    private static final n91 evaluateStrConcat;
    private static final n91 evaluateStrContains;
    private static final n91 evaluateStringReverse;
    private static final n91 evaluateSubstring;
    private static final n91 evaluateToLowercase;
    private static final n91 evaluateToUppercase;
    private static final n91 evaluateTrim;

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
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        final Value.ValueTypeCase valueTypeCase = Value.ValueTypeCase.STRING_VALUE;
        evaluateStrConcat = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$variadicStringFunction$1
            @Override // p000.n91
            public final n91 invoke(final List<? extends n91> list) {
                list.getClass();
                final Value.ValueTypeCase valueTypeCase2 = valueTypeCase;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$variadicStringFunction$1.1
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
                            EvaluateResult.Companion companion = EvaluateResult.Companion;
                            StringBuilder sb = new StringBuilder();
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                sb.append((String) it2.next());
                            }
                            return companion.string(sb.toString());
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluateStrContains = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$binaryStringStringFunction$1
            @Override // p000.n91
            public final n91 invoke(final List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final Value.ValueTypeCase valueTypeCase2 = valueTypeCase;
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$binaryStringStringFunction$1.1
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
                            return EvaluateResult.Companion.m12138boolean(o74.m7975V0(value.getStringValue(), value2.getStringValue(), false));
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluateStartsWith = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$binaryStringStringFunction$2
            @Override // p000.n91
            public final n91 invoke(final List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final Value.ValueTypeCase valueTypeCase2 = valueTypeCase;
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$binaryStringStringFunction$2.1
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
                            return EvaluateResult.Companion.m12138boolean(v74.m10604R0(value.getStringValue(), value2.getStringValue(), false));
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluateEndsWith = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$binaryStringStringFunction$3
            @Override // p000.n91
            public final n91 invoke(final List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final Value.ValueTypeCase valueTypeCase2 = valueTypeCase;
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$binaryStringStringFunction$3.1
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
                            return EvaluateResult.Companion.m12138boolean(v74.m10598L0(value.getStringValue(), value2.getStringValue(), false));
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        final Value.ValueTypeCase valueTypeCase2 = Value.ValueTypeCase.BYTES_VALUE;
        evaluateByteLength = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$unaryFunction$1
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase2;
                final Value.ValueTypeCase valueTypeCase4 = valueTypeCase;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$unaryFunction$1.1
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
                                return EvaluateResult.Companion.m12140long(value.getBytesValue().size());
                            } catch (Exception unused) {
                                return EvaluateResultError.INSTANCE;
                            }
                        }
                        if (valueTypeCase5 != valueTypeCase4) {
                            return EvaluateResultError.INSTANCE;
                        }
                        try {
                            String stringValue = value.getStringValue();
                            EvaluateResult.Companion companion = EvaluateResult.Companion;
                            byte[] bytes = stringValue.getBytes(C2542my.f10865b);
                            bytes.getClass();
                            return companion.m12140long(bytes.length);
                        } catch (Exception unused2) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluateCharLength = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$unaryStringFunction$1
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$unaryStringFunction$1.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        try {
                            EvaluateResult evaluateResult = (EvaluateResult) n91Var.invoke(mutableDocument);
                            if (evaluateResult.isError()) {
                                return EvaluateResultError.INSTANCE;
                            }
                            Value value = evaluateResult.getValue();
                            Value.ValueTypeCase valueTypeCase4 = value != null ? value.getValueTypeCase() : null;
                            int i = valueTypeCase4 == null ? -1 : UtilsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase4.ordinal()];
                            if (i != -1 && i != 1) {
                                if (valueTypeCase4 != valueTypeCase3) {
                                    return EvaluateResultError.INSTANCE;
                                }
                                try {
                                    String stringValue = value.getStringValue();
                                    return EvaluateResult.Companion.m12140long(stringValue.codePointCount(0, stringValue.length()));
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
        evaluateToLowercase = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$unaryValueFunction$1
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$unaryValueFunction$1.1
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
                            int i = -1;
                            int i2 = valueTypeCase3 == null ? -1 : UtilsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase3.ordinal()];
                            if (i2 == -1 || i2 == 1) {
                                return EvaluateResult.Companion.getNULL();
                            }
                            Value value2 = evaluateResult.getValue();
                            value2.getClass();
                            Value.ValueTypeCase valueTypeCase4 = value2.getValueTypeCase();
                            if (valueTypeCase4 != null) {
                                i = Strings.WhenMappings.$EnumSwitchMapping$0[valueTypeCase4.ordinal()];
                            }
                            if (i == 1) {
                                EvaluateResult.Companion companion = EvaluateResult.Companion;
                                String stringValue = value2.getStringValue();
                                stringValue.getClass();
                                String lowerCase = stringValue.toLowerCase(Locale.ROOT);
                                lowerCase.getClass();
                                return companion.string(lowerCase);
                            }
                            if (i != 2) {
                                return EvaluateResultError.INSTANCE;
                            }
                            byte[] byteArray = value2.getBytesValue().toByteArray();
                            byteArray.getClass();
                            int length = byteArray.length;
                            for (int i3 = 0; i3 < length; i3++) {
                                byteArray[i3] = Strings.isUpperCaseImpl(byteArray[i3]) ? (byte) Strings.toLowerCaseImpl(byteArray[i3]) : byteArray[i3];
                            }
                            return EvaluateResult.Companion.value(Values.encodeValue(byteArray));
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluateToUppercase = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$unaryValueFunction$2
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$unaryValueFunction$2.1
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
                            int i = -1;
                            int i2 = valueTypeCase3 == null ? -1 : UtilsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase3.ordinal()];
                            if (i2 == -1 || i2 == 1) {
                                return EvaluateResult.Companion.getNULL();
                            }
                            Value value2 = evaluateResult.getValue();
                            value2.getClass();
                            Value.ValueTypeCase valueTypeCase4 = value2.getValueTypeCase();
                            if (valueTypeCase4 != null) {
                                i = Strings.WhenMappings.$EnumSwitchMapping$0[valueTypeCase4.ordinal()];
                            }
                            if (i == 1) {
                                EvaluateResult.Companion companion = EvaluateResult.Companion;
                                String stringValue = value2.getStringValue();
                                stringValue.getClass();
                                String upperCase = stringValue.toUpperCase(Locale.ROOT);
                                upperCase.getClass();
                                return companion.string(upperCase);
                            }
                            if (i != 2) {
                                return EvaluateResultError.INSTANCE;
                            }
                            byte[] byteArray = value2.getBytesValue().toByteArray();
                            byteArray.getClass();
                            int length = byteArray.length;
                            for (int i3 = 0; i3 < length; i3++) {
                                byteArray[i3] = Strings.isLowerCaseImpl(byteArray[i3]) ? (byte) Strings.toUpperCaseImpl(byteArray[i3]) : byteArray[i3];
                            }
                            return EvaluateResult.Companion.value(Values.encodeValue(byteArray));
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluateReverse = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$unaryValueFunction$3
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$unaryValueFunction$3.1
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
                            int i = -1;
                            int i2 = valueTypeCase3 == null ? -1 : UtilsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase3.ordinal()];
                            if (i2 == -1 || i2 == 1) {
                                return EvaluateResult.Companion.getNULL();
                            }
                            Value value2 = evaluateResult.getValue();
                            value2.getClass();
                            Value.ValueTypeCase valueTypeCase4 = value2.getValueTypeCase();
                            if (valueTypeCase4 != null) {
                                i = Strings.WhenMappings.$EnumSwitchMapping$0[valueTypeCase4.ordinal()];
                            }
                            if (i == 1) {
                                EvaluateResult.Companion companion = EvaluateResult.Companion;
                                String stringValue = value2.getStringValue();
                                stringValue.getClass();
                                return companion.string(Strings.stringReverse(stringValue));
                            }
                            if (i != 2) {
                                if (i != 3) {
                                    return EvaluateResultError.INSTANCE;
                                }
                                EvaluateResult.Companion companion2 = EvaluateResult.Companion;
                                List<Value> valuesList = value2.getArrayValue().getValuesList();
                                valuesList.getClass();
                                return companion2.value(Values.encodeValue(h10.m4376R0(valuesList)));
                            }
                            EvaluateResult.Companion companion3 = EvaluateResult.Companion;
                            ByteString bytesValue = value2.getBytesValue();
                            bytesValue.getClass();
                            Blob blobFromBytes = Blob.fromBytes(Strings.bytesReverse(bytesValue));
                            blobFromBytes.getClass();
                            return companion3.value(Values.encodeValue(blobFromBytes));
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluateStringReverse = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$unaryValueFunction$4
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$unaryValueFunction$4.1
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
                            int i = -1;
                            int i2 = valueTypeCase3 == null ? -1 : UtilsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase3.ordinal()];
                            if (i2 == -1 || i2 == 1) {
                                return EvaluateResult.Companion.getNULL();
                            }
                            Value value2 = evaluateResult.getValue();
                            value2.getClass();
                            Value.ValueTypeCase valueTypeCase4 = value2.getValueTypeCase();
                            if (valueTypeCase4 != null) {
                                i = Strings.WhenMappings.$EnumSwitchMapping$0[valueTypeCase4.ordinal()];
                            }
                            if (i == 1) {
                                EvaluateResult.Companion companion = EvaluateResult.Companion;
                                String stringValue = value2.getStringValue();
                                stringValue.getClass();
                                return companion.string(Strings.stringReverse(stringValue));
                            }
                            if (i != 2) {
                                return EvaluateResultError.INSTANCE;
                            }
                            EvaluateResult.Companion companion2 = EvaluateResult.Companion;
                            ByteString bytesValue = value2.getBytesValue();
                            bytesValue.getClass();
                            Blob blobFromBytes = Blob.fromBytes(Strings.bytesReverse(bytesValue));
                            blobFromBytes.getClass();
                            return companion2.value(Values.encodeValue(blobFromBytes));
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluateSplit = UtilsKt.getNotImplemented();
        evaluateSubstring = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$ternaryLazyFunction$1
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 3) {
                    throw Assert.fail("Function should have exactly 3 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final n91 n91Var2 = list.get(1);
                final n91 n91Var3 = list.get(2);
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$ternaryLazyFunction$1.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(final MutableDocument mutableDocument) {
                        mutableDocument.getClass();
                        final n91 n91Var4 = n91Var;
                        final n91 n91Var5 = n91Var2;
                        final n91 n91Var6 = n91Var3;
                        try {
                            l91 l91Var = new l91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$.inlined.ternaryLazyFunction.1.1.1
                                @Override // p000.l91
                                public final EvaluateResult invoke() {
                                    return (EvaluateResult) n91Var4.invoke(mutableDocument);
                                }
                            };
                            l91 l91Var2 = new l91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$.inlined.ternaryLazyFunction.1.1.2
                                @Override // p000.l91
                                public final EvaluateResult invoke() {
                                    return (EvaluateResult) n91Var5.invoke(mutableDocument);
                                }
                            };
                            l91 l91Var3 = new l91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$.inlined.ternaryLazyFunction.1.1.3
                                @Override // p000.l91
                                public final EvaluateResult invoke() {
                                    return (EvaluateResult) n91Var6.invoke(mutableDocument);
                                }
                            };
                            Long integerOrElse = Strings.getIntegerOrElse((EvaluateResult) l91Var2.invoke());
                            if (integerOrElse == null) {
                                return EvaluateResultError.INSTANCE;
                            }
                            long jLongValue = integerOrElse.longValue();
                            Long integerOrElse2 = Strings.getIntegerOrElse((EvaluateResult) l91Var3.invoke());
                            if (integerOrElse2 == null) {
                                return EvaluateResultError.INSTANCE;
                            }
                            long jLongValue2 = integerOrElse2.longValue();
                            if (jLongValue2 < 0) {
                                return EvaluateResultError.INSTANCE;
                            }
                            Value value = ((EvaluateResult) l91Var.invoke()).getValue();
                            Value.ValueTypeCase valueTypeCase3 = value != null ? value.getValueTypeCase() : null;
                            int i = valueTypeCase3 == null ? -1 : Strings.WhenMappings.$EnumSwitchMapping$0[valueTypeCase3.ordinal()];
                            if (i != 1) {
                                if (i != 2) {
                                    return EvaluateResultError.INSTANCE;
                                }
                                ByteString bytesValue = value.getBytesValue();
                                int size = bytesValue.size();
                                int i2 = size - 1;
                                if (jLongValue < 0) {
                                    jLongValue = Math.max(0L, ((long) i2) + jLongValue + 1);
                                }
                                if (i2 < jLongValue) {
                                    return EvaluateResult.Companion.value(Values.encodeValue(new byte[0]));
                                }
                                int iMin = Math.min(Integer.MAX_VALUE, Math.min(oq4.m8575O(((long) oq4.m8575O(jLongValue)) + ((long) oq4.m8575O(jLongValue2))), size));
                                EvaluateResult.Companion companion = EvaluateResult.Companion;
                                Blob blobFromByteString = Blob.fromByteString(bytesValue.substring((int) jLongValue, iMin));
                                blobFromByteString.getClass();
                                return companion.value(Values.encodeValue(blobFromByteString));
                            }
                            String stringValue = value.getStringValue();
                            if (jLongValue < 0) {
                                stringValue.getClass();
                                jLongValue = Math.max(0L, ((long) stringValue.codePointCount(0, stringValue.length())) + jLongValue);
                            }
                            stringValue.getClass();
                            if (jLongValue >= stringValue.codePointCount(0, stringValue.length())) {
                                return EvaluateResult.Companion.string("");
                            }
                            StringBuilder sb = new StringBuilder();
                            int iOffsetByCodePoints = stringValue.offsetByCodePoints(0, (int) Math.min(jLongValue, 2147483647L));
                            for (long j = 0; j < jLongValue2; j++) {
                                if (iOffsetByCodePoints >= stringValue.length()) {
                                    return EvaluateResult.Companion.string(sb.toString());
                                }
                                sb.append(Character.toChars(stringValue.codePointAt(iOffsetByCodePoints)));
                                iOffsetByCodePoints = stringValue.offsetByCodePoints(iOffsetByCodePoints, 1);
                            }
                            return EvaluateResult.Companion.string(sb.toString());
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluateTrim = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$unaryValueFunction$5
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$unaryValueFunction$5.1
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
                            int i = -1;
                            int i2 = valueTypeCase3 == null ? -1 : UtilsKt.WhenMappings.$EnumSwitchMapping$0[valueTypeCase3.ordinal()];
                            if (i2 == -1 || i2 == 1) {
                                return EvaluateResult.Companion.getNULL();
                            }
                            Value value2 = evaluateResult.getValue();
                            value2.getClass();
                            Value.ValueTypeCase valueTypeCase4 = value2.getValueTypeCase();
                            if (valueTypeCase4 != null) {
                                i = Strings.WhenMappings.$EnumSwitchMapping$0[valueTypeCase4.ordinal()];
                            }
                            int i3 = 0;
                            if (i == 1) {
                                EvaluateResult.Companion companion = EvaluateResult.Companion;
                                C3113zx c3113zx = C3113zx.f20802c;
                                String stringValue = value2.getStringValue();
                                c3113zx.getClass();
                                int length = stringValue.length();
                                while (i3 < length && c3113zx.mo1288c(stringValue.charAt(i3))) {
                                    i3++;
                                }
                                int i4 = length - 1;
                                while (i4 > i3 && c3113zx.mo1288c(stringValue.charAt(i4))) {
                                    i4--;
                                }
                                String string = stringValue.subSequence(i3, i4 + 1).toString();
                                string.getClass();
                                return companion.string(string);
                            }
                            if (i != 2) {
                                return EvaluateResultError.INSTANCE;
                            }
                            ByteString bytesValue = value2.getBytesValue();
                            while (i3 < bytesValue.size() && Character.isWhitespace(bytesValue.byteAt(i3))) {
                                i3++;
                            }
                            int size = bytesValue.size() - 1;
                            while (size >= i3 && Character.isWhitespace(bytesValue.byteAt(size))) {
                                size--;
                            }
                            if (i3 > size) {
                                EvaluateResult.Companion companion2 = EvaluateResult.Companion;
                                byte[] byteArray = ByteString.EMPTY.toByteArray();
                                byteArray.getClass();
                                return companion2.value(Values.encodeValue(byteArray));
                            }
                            EvaluateResult.Companion companion3 = EvaluateResult.Companion;
                            byte[] byteArray2 = bytesValue.substring(i3, size + 1).toByteArray();
                            byteArray2.getClass();
                            return companion3.value(Values.encodeValue(byteArray2));
                        } catch (Exception unused) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
            }
        };
        evaluateRegexContains = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$binaryFunctionConstructorType$1
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final n91 n91Var2 = list.get(1);
                final Strings$evaluateRegexContains$3$1 strings$evaluateRegexContains$3$1 = new ba1() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$evaluateRegexContains$3$1
                    @Override // p000.ba1
                    public final EvaluateResult invoke(String str, String str2) {
                        fa3 fa3VarM3584a;
                        str.getClass();
                        str2.getClass();
                        try {
                            fa3VarM3584a = fa3.m3584a(str2);
                        } catch (Exception unused) {
                            fa3VarM3584a = null;
                        }
                        if (fa3VarM3584a == null) {
                            return EvaluateResultError.INSTANCE;
                        }
                        kk3 kk3Var = fa3VarM3584a.f4910b;
                        EvaluateResult.Companion companion = EvaluateResult.Companion;
                        int[] iArr = new int[(kk3Var.f9311d * 2) + 2];
                        gr3 gr3Var = new gr3((char) 0, 16);
                        gr3Var.f6099b = str;
                        return companion.m12138boolean(kk3Var.m6854a(gr3Var, 0, str.length(), 0, iArr, 1));
                    }
                };
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase;
                final Value.ValueTypeCase valueTypeCase4 = valueTypeCase;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$binaryFunctionConstructorType$1.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        Value value;
                        mutableDocument.getClass();
                        EvaluateResult evaluateResult = (EvaluateResult) n91Var.invoke(mutableDocument);
                        if (evaluateResult.isError()) {
                            return EvaluateResultError.INSTANCE;
                        }
                        EvaluateResult evaluateResult2 = (EvaluateResult) n91Var2.invoke(mutableDocument);
                        if (evaluateResult2.isError()) {
                            return EvaluateResultError.INSTANCE;
                        }
                        Value value2 = evaluateResult.getValue();
                        Value value3 = null;
                        Value.ValueTypeCase valueTypeCase5 = value2 != null ? value2.getValueTypeCase() : null;
                        int i = valueTypeCase5 == null ? -1 : UtilsKt.C07671.AnonymousClass1.WhenMappings.$EnumSwitchMapping$0[valueTypeCase5.ordinal()];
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
                        int i2 = valueTypeCase6 == null ? -1 : UtilsKt.C07671.AnonymousClass1.WhenMappings.$EnumSwitchMapping$0[valueTypeCase6.ordinal()];
                        if (i2 != -1 && i2 != 1) {
                            if (valueTypeCase6 != valueTypeCase4) {
                                return EvaluateResultError.INSTANCE;
                            }
                            value3 = evaluateResult2.getValue();
                        }
                        return (value == null || value3 == null) ? EvaluateResult.Companion.getNULL() : (EvaluateResult) strings$evaluateRegexContains$3$1.invoke(value.getStringValue(), value3.getStringValue());
                    }
                };
            }
        };
        evaluateRegexMatch = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$binaryFunctionConstructorType$2
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final n91 n91Var2 = list.get(1);
                final Strings$evaluateRegexMatch$3$1 strings$evaluateRegexMatch$3$1 = new ba1() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$evaluateRegexMatch$3$1
                    @Override // p000.ba1
                    public final EvaluateResult invoke(String str, String str2) {
                        fa3 fa3VarM3584a;
                        str.getClass();
                        str2.getClass();
                        try {
                            fa3VarM3584a = fa3.m3584a(str2);
                        } catch (Exception unused) {
                            fa3VarM3584a = null;
                        }
                        return fa3VarM3584a == null ? EvaluateResultError.INSTANCE : EvaluateResult.Companion.m12138boolean(fa3VarM3584a.m3585b(str));
                    }
                };
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase;
                final Value.ValueTypeCase valueTypeCase4 = valueTypeCase;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$binaryFunctionConstructorType$2.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        Value value;
                        mutableDocument.getClass();
                        EvaluateResult evaluateResult = (EvaluateResult) n91Var.invoke(mutableDocument);
                        if (evaluateResult.isError()) {
                            return EvaluateResultError.INSTANCE;
                        }
                        EvaluateResult evaluateResult2 = (EvaluateResult) n91Var2.invoke(mutableDocument);
                        if (evaluateResult2.isError()) {
                            return EvaluateResultError.INSTANCE;
                        }
                        Value value2 = evaluateResult.getValue();
                        Value value3 = null;
                        Value.ValueTypeCase valueTypeCase5 = value2 != null ? value2.getValueTypeCase() : null;
                        int i = valueTypeCase5 == null ? -1 : UtilsKt.C07671.AnonymousClass1.WhenMappings.$EnumSwitchMapping$0[valueTypeCase5.ordinal()];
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
                        int i2 = valueTypeCase6 == null ? -1 : UtilsKt.C07671.AnonymousClass1.WhenMappings.$EnumSwitchMapping$0[valueTypeCase6.ordinal()];
                        if (i2 != -1 && i2 != 1) {
                            if (valueTypeCase6 != valueTypeCase4) {
                                return EvaluateResultError.INSTANCE;
                            }
                            value3 = evaluateResult2.getValue();
                        }
                        return (value == null || value3 == null) ? EvaluateResult.Companion.getNULL() : (EvaluateResult) strings$evaluateRegexMatch$3$1.invoke(value.getStringValue(), value3.getStringValue());
                    }
                };
            }
        };
        evaluateRegexFind = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$binaryFunctionConstructorType$3
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final n91 n91Var2 = list.get(1);
                final Strings$evaluateRegexFind$3$1 strings$evaluateRegexFind$3$1 = new ba1() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$evaluateRegexFind$3$1
                    @Override // p000.ba1
                    public final EvaluateResult invoke(String str, String str2) {
                        fa3 fa3VarM3584a;
                        str.getClass();
                        str2.getClass();
                        try {
                            fa3VarM3584a = fa3.m3584a(str2);
                        } catch (Exception unused) {
                            fa3VarM3584a = null;
                        }
                        if (fa3VarM3584a == null) {
                            return EvaluateResultError.INSTANCE;
                        }
                        mh2 mh2Var = new mh2(fa3VarM3584a, str);
                        if (!mh2Var.m7479a()) {
                            return EvaluateResult.Companion.getNULL();
                        }
                        try {
                            return EvaluateResult.Companion.value(RegexUtils.Companion.handleMatch(mh2Var));
                        } catch (IllegalArgumentException unused2) {
                            return EvaluateResultError.INSTANCE;
                        }
                    }
                };
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase;
                final Value.ValueTypeCase valueTypeCase4 = valueTypeCase;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$binaryFunctionConstructorType$3.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        Value value;
                        mutableDocument.getClass();
                        EvaluateResult evaluateResult = (EvaluateResult) n91Var.invoke(mutableDocument);
                        if (evaluateResult.isError()) {
                            return EvaluateResultError.INSTANCE;
                        }
                        EvaluateResult evaluateResult2 = (EvaluateResult) n91Var2.invoke(mutableDocument);
                        if (evaluateResult2.isError()) {
                            return EvaluateResultError.INSTANCE;
                        }
                        Value value2 = evaluateResult.getValue();
                        Value value3 = null;
                        Value.ValueTypeCase valueTypeCase5 = value2 != null ? value2.getValueTypeCase() : null;
                        int i = valueTypeCase5 == null ? -1 : UtilsKt.C07671.AnonymousClass1.WhenMappings.$EnumSwitchMapping$0[valueTypeCase5.ordinal()];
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
                        int i2 = valueTypeCase6 == null ? -1 : UtilsKt.C07671.AnonymousClass1.WhenMappings.$EnumSwitchMapping$0[valueTypeCase6.ordinal()];
                        if (i2 != -1 && i2 != 1) {
                            if (valueTypeCase6 != valueTypeCase4) {
                                return EvaluateResultError.INSTANCE;
                            }
                            value3 = evaluateResult2.getValue();
                        }
                        return (value == null || value3 == null) ? EvaluateResult.Companion.getNULL() : (EvaluateResult) strings$evaluateRegexFind$3$1.invoke(value.getStringValue(), value3.getStringValue());
                    }
                };
            }
        };
        evaluateRegexFindAll = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$binaryFunctionConstructorType$4
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final n91 n91Var2 = list.get(1);
                final Strings$evaluateRegexFindAll$3$1 strings$evaluateRegexFindAll$3$1 = new ba1() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$evaluateRegexFindAll$3$1
                    @Override // p000.ba1
                    public final EvaluateResult invoke(String str, String str2) {
                        fa3 fa3VarM3584a;
                        str.getClass();
                        str2.getClass();
                        try {
                            fa3VarM3584a = fa3.m3584a(str2);
                        } catch (Exception unused) {
                            fa3VarM3584a = null;
                        }
                        if (fa3VarM3584a == null) {
                            return EvaluateResultError.INSTANCE;
                        }
                        er1 er1VarM5732i = ir1.m5732i();
                        mh2 mh2Var = new mh2(fa3VarM3584a, str);
                        while (mh2Var.m7479a()) {
                            try {
                                er1VarM5732i.m12027c(RegexUtils.Companion.handleMatch(mh2Var));
                            } catch (IllegalArgumentException unused2) {
                                return EvaluateResultError.INSTANCE;
                            }
                        }
                        EvaluateResult.Companion companion = EvaluateResult.Companion;
                        um3 um3VarM3438g = er1VarM5732i.m3438g();
                        um3VarM3438g.getClass();
                        return companion.list(um3VarM3438g);
                    }
                };
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase;
                final Value.ValueTypeCase valueTypeCase4 = valueTypeCase;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$binaryFunctionConstructorType$4.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        Value value;
                        mutableDocument.getClass();
                        EvaluateResult evaluateResult = (EvaluateResult) n91Var.invoke(mutableDocument);
                        if (evaluateResult.isError()) {
                            return EvaluateResultError.INSTANCE;
                        }
                        EvaluateResult evaluateResult2 = (EvaluateResult) n91Var2.invoke(mutableDocument);
                        if (evaluateResult2.isError()) {
                            return EvaluateResultError.INSTANCE;
                        }
                        Value value2 = evaluateResult.getValue();
                        Value value3 = null;
                        Value.ValueTypeCase valueTypeCase5 = value2 != null ? value2.getValueTypeCase() : null;
                        int i = valueTypeCase5 == null ? -1 : UtilsKt.C07671.AnonymousClass1.WhenMappings.$EnumSwitchMapping$0[valueTypeCase5.ordinal()];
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
                        int i2 = valueTypeCase6 == null ? -1 : UtilsKt.C07671.AnonymousClass1.WhenMappings.$EnumSwitchMapping$0[valueTypeCase6.ordinal()];
                        if (i2 != -1 && i2 != 1) {
                            if (valueTypeCase6 != valueTypeCase4) {
                                return EvaluateResultError.INSTANCE;
                            }
                            value3 = evaluateResult2.getValue();
                        }
                        return (value == null || value3 == null) ? EvaluateResult.Companion.getNULL() : (EvaluateResult) strings$evaluateRegexFindAll$3$1.invoke(value.getStringValue(), value3.getStringValue());
                    }
                };
            }
        };
        evaluateLike = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$binaryFunctionConstructorType$5
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 2) {
                    throw Assert.fail("Function should have exactly 2 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final n91 n91Var2 = list.get(1);
                final Strings$evaluateLike$3$1 strings$evaluateLike$3$1 = new ba1() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$evaluateLike$3$1
                    @Override // p000.ba1
                    public final EvaluateResult invoke(String str, String str2) {
                        fa3 fa3VarM3584a;
                        str.getClass();
                        str2.getClass();
                        try {
                            fa3VarM3584a = fa3.m3584a(Strings.likeToRegex(str2));
                        } catch (Exception unused) {
                            fa3VarM3584a = null;
                        }
                        return fa3VarM3584a == null ? EvaluateResultError.INSTANCE : EvaluateResult.Companion.m12138boolean(fa3VarM3584a.m3585b(str));
                    }
                };
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase;
                final Value.ValueTypeCase valueTypeCase4 = valueTypeCase;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.Strings$special$$inlined$binaryFunctionConstructorType$5.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        Value value;
                        mutableDocument.getClass();
                        EvaluateResult evaluateResult = (EvaluateResult) n91Var.invoke(mutableDocument);
                        if (evaluateResult.isError()) {
                            return EvaluateResultError.INSTANCE;
                        }
                        EvaluateResult evaluateResult2 = (EvaluateResult) n91Var2.invoke(mutableDocument);
                        if (evaluateResult2.isError()) {
                            return EvaluateResultError.INSTANCE;
                        }
                        Value value2 = evaluateResult.getValue();
                        Value value3 = null;
                        Value.ValueTypeCase valueTypeCase5 = value2 != null ? value2.getValueTypeCase() : null;
                        int i = valueTypeCase5 == null ? -1 : UtilsKt.C07671.AnonymousClass1.WhenMappings.$EnumSwitchMapping$0[valueTypeCase5.ordinal()];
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
                        int i2 = valueTypeCase6 == null ? -1 : UtilsKt.C07671.AnonymousClass1.WhenMappings.$EnumSwitchMapping$0[valueTypeCase6.ordinal()];
                        if (i2 != -1 && i2 != 1) {
                            if (valueTypeCase6 != valueTypeCase4) {
                                return EvaluateResultError.INSTANCE;
                            }
                            value3 = evaluateResult2.getValue();
                        }
                        return (value == null || value3 == null) ? EvaluateResult.Companion.getNULL() : (EvaluateResult) strings$evaluateLike$3$1.invoke(value.getStringValue(), value3.getStringValue());
                    }
                };
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] bytesReverse(ByteString byteString) {
        byte[] byteArray = byteString.toByteArray();
        int length = byteArray.length / 2;
        for (int i = 0; i < length; i++) {
            byte b = byteArray[i];
            byteArray[i] = byteArray[(byteArray.length - i) - 1];
            byteArray[(byteArray.length - i) - 1] = b;
        }
        return byteArray;
    }

    public static final n91 getEvaluateByteLength() {
        return evaluateByteLength;
    }

    public static final n91 getEvaluateCharLength() {
        return evaluateCharLength;
    }

    public static final n91 getEvaluateEndsWith() {
        return evaluateEndsWith;
    }

    public static final n91 getEvaluateLike() {
        return evaluateLike;
    }

    public static final n91 getEvaluateRegexContains() {
        return evaluateRegexContains;
    }

    public static final n91 getEvaluateRegexFind() {
        return evaluateRegexFind;
    }

    public static final n91 getEvaluateRegexFindAll() {
        return evaluateRegexFindAll;
    }

    public static final n91 getEvaluateRegexMatch() {
        return evaluateRegexMatch;
    }

    public static final n91 getEvaluateReverse() {
        return evaluateReverse;
    }

    public static final n91 getEvaluateSplit() {
        return evaluateSplit;
    }

    public static final n91 getEvaluateStartsWith() {
        return evaluateStartsWith;
    }

    public static final n91 getEvaluateStrConcat() {
        return evaluateStrConcat;
    }

    public static final n91 getEvaluateStrContains() {
        return evaluateStrContains;
    }

    public static final n91 getEvaluateStringReverse() {
        return evaluateStringReverse;
    }

    public static final n91 getEvaluateSubstring() {
        return evaluateSubstring;
    }

    public static final n91 getEvaluateToLowercase() {
        return evaluateToLowercase;
    }

    public static final n91 getEvaluateToUppercase() {
        return evaluateToUppercase;
    }

    public static final n91 getEvaluateTrim() {
        return evaluateTrim;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long getIntegerOrElse(EvaluateResult evaluateResult) {
        Value value;
        if (!evaluateResult.isSuccess()) {
            return null;
        }
        Value value2 = evaluateResult.getValue();
        if ((value2 != null ? value2.getValueTypeCase() : null) == Value.ValueTypeCase.INTEGER_VALUE && (value = evaluateResult.getValue()) != null) {
            return Long.valueOf(value.getIntegerValue());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isLowerCaseImpl(int i) {
        return UCharacter.isLowerCase(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isUpperCaseImpl(int i) {
        return UCharacter.isUpperCase(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String likeToRegex(String str) throws Exception {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (z) {
                if (cCharAt == '\\') {
                    sb.append("\\");
                } else {
                    sb.append(cCharAt);
                }
                z = false;
            } else if (cCharAt == '$') {
                sb.append("\\$");
            } else if (cCharAt == '%') {
                sb.append(".*");
            } else if (cCharAt == '.') {
                sb.append("\\.");
            } else if (cCharAt != '?') {
                switch (cCharAt) {
                    case '(':
                        sb.append("\\(");
                        break;
                    case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                        sb.append("\\)");
                        break;
                    case '*':
                        sb.append("\\*");
                        break;
                    case '+':
                        sb.append("\\+");
                        break;
                    default:
                        switch (cCharAt) {
                            case AudioService.KEYCODE_BYPASS_PLAY /* 91 */:
                                sb.append("\\[");
                                break;
                            case '\\':
                                Unit unit = Unit.INSTANCE;
                                z = true;
                                break;
                            case ']':
                                sb.append("\\]");
                                break;
                            case '^':
                                sb.append("\\^");
                                break;
                            case '_':
                                sb.append('.');
                                break;
                            default:
                                switch (cCharAt) {
                                    case '{':
                                        sb.append("\\{");
                                        break;
                                    case '|':
                                        sb.append("\\|");
                                        break;
                                    case '}':
                                        sb.append("\\}");
                                        break;
                                    default:
                                        sb.append(cCharAt);
                                        break;
                                }
                                break;
                        }
                        break;
                }
            } else {
                sb.append("\\?");
            }
        }
        if (z) {
            throw new Exception("LIKE pattern ends in backslash");
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String stringReverse(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        while (length > 0) {
            length = str.offsetByCodePoints(length, -1);
            sb.append(Character.toChars(str.codePointAt(length)));
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int toLowerCaseImpl(int i) {
        return UCharacter.toLowerCase(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int toUpperCaseImpl(int i) {
        return UCharacter.toUpperCase(i);
    }
}
