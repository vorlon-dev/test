package com.google.firebase.firestore.pipeline.evaluation;

import android.os.Build;
import androidx.media3.common.C0104C;
import androidx.media3.common.PlaybackException;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.model.Values;
import com.google.firebase.firestore.util.Assert;
import com.google.firestore.p005v1.Value;
import com.google.protobuf.Timestamp;
import java.util.List;
import p000.C0522cg;
import p000.l91;
import p000.lh0;
import p000.n91;
import p008j$.time.Instant;
import p008j$.time.temporal.ChronoUnit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class TimestampKt {
    private static final int I_MICROS_PER_SECOND = 1000000;
    private static final int I_MILLIS_PER_SECOND = 1000;
    private static final int I_NANOS_PER_SECOND = 1000000000;
    private static final long L_MICROS_PER_SECOND = 1000000;
    private static final long L_MILLIS_PER_SECOND = 1000;
    private static final long L_NANOS_PER_SECOND = 1000000000;
    private static final long TIMESTAMP_MAX_MICROSECONDS = 253402300799999999L;
    private static final long TIMESTAMP_MAX_MILLISECONDS = 253402300799999L;
    private static final long TIMESTAMP_MAX_SECONDS = 253402300799L;
    private static final long TIMESTAMP_MIN_MICROSECONDS = -62135596800000000L;
    private static final long TIMESTAMP_MIN_MILLISECONDS = -62135596800000L;
    private static final long TIMESTAMP_MIN_SECONDS = -62135596800L;
    private static final n91 evaluateTimestampToUnixMicros;
    private static final n91 evaluateTimestampToUnixMillis;
    private static final n91 evaluateTimestampToUnixSeconds;
    private static final n91 evaluateUnixMicrosToTimestamp;
    private static final n91 evaluateUnixMillisToTimestamp;
    private static final n91 evaluateUnixSecondsToTimestamp;
    private static final n91 evaluateTimestampAdd = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.TimestampKt$special$$inlined$ternaryTimestampFunction$1
        @Override // p000.n91
        public final n91 invoke(List<? extends n91> list) {
            list.getClass();
            if (list.size() != 3) {
                throw Assert.fail("Function should have exactly 3 params, but %d were given.", Integer.valueOf(list.size()));
            }
            final n91 n91Var = list.get(0);
            final n91 n91Var2 = list.get(1);
            final n91 n91Var3 = list.get(2);
            return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.TimestampKt$special$$inlined$ternaryTimestampFunction$1.1
                /* JADX WARN: Code duplicated, block: B:95:0x019f A[Catch: Exception -> 0x01b3, TryCatch #0 {Exception -> 0x01b3, blocks: (B:3:0x0009, B:5:0x0024, B:7:0x0027, B:9:0x003d, B:11:0x0040, B:13:0x0056, B:15:0x0059, B:17:0x0066, B:28:0x0081, B:30:0x0084, B:33:0x008c, B:40:0x00a1, B:42:0x00aa, B:51:0x00c3, B:53:0x00c6, B:57:0x00d4, B:59:0x00de, B:61:0x0101, B:63:0x0104, B:65:0x0113, B:66:0x011c, B:90:0x0184, B:68:0x0121, B:71:0x012a, B:93:0x0191, B:95:0x019f, B:97:0x01a2, B:72:0x0133, B:75:0x013c, B:76:0x0147, B:79:0x0150, B:80:0x015c, B:83:0x0165, B:84:0x016e, B:87:0x0177, B:88:0x017c, B:92:0x0187, B:99:0x01a9, B:46:0x00b4, B:101:0x01b0, B:37:0x0096, B:22:0x0071), top: B:105:0x0009 }] */
                /* JADX WARN: Code duplicated, block: B:97:0x01a2 A[Catch: Exception -> 0x01b3, TryCatch #0 {Exception -> 0x01b3, blocks: (B:3:0x0009, B:5:0x0024, B:7:0x0027, B:9:0x003d, B:11:0x0040, B:13:0x0056, B:15:0x0059, B:17:0x0066, B:28:0x0081, B:30:0x0084, B:33:0x008c, B:40:0x00a1, B:42:0x00aa, B:51:0x00c3, B:53:0x00c6, B:57:0x00d4, B:59:0x00de, B:61:0x0101, B:63:0x0104, B:65:0x0113, B:66:0x011c, B:90:0x0184, B:68:0x0121, B:71:0x012a, B:93:0x0191, B:95:0x019f, B:97:0x01a2, B:72:0x0133, B:75:0x013c, B:76:0x0147, B:79:0x0150, B:80:0x015c, B:83:0x0165, B:84:0x016e, B:87:0x0177, B:88:0x017c, B:92:0x0187, B:99:0x01a9, B:46:0x00b4, B:101:0x01b0, B:37:0x0096, B:22:0x0071), top: B:105:0x0009 }] */
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                @Override // p000.n91
                public final EvaluateResult invoke(final MutableDocument mutableDocument) {
                    Timestamp timestampValue;
                    Timestamp timestampPlus;
                    mutableDocument.getClass();
                    final n91 n91Var4 = n91Var;
                    final n91 n91Var5 = n91Var2;
                    final n91 n91Var6 = n91Var3;
                    try {
                        l91 l91Var = new l91() { // from class: com.google.firebase.firestore.pipeline.evaluation.TimestampKt$special$.inlined.ternaryTimestampFunction.1.1.1
                            @Override // p000.l91
                            public final EvaluateResult invoke() {
                                return (EvaluateResult) n91Var4.invoke(mutableDocument);
                            }
                        };
                        l91 l91Var2 = new l91() { // from class: com.google.firebase.firestore.pipeline.evaluation.TimestampKt$special$.inlined.ternaryTimestampFunction.1.1.2
                            @Override // p000.l91
                            public final EvaluateResult invoke() {
                                return (EvaluateResult) n91Var5.invoke(mutableDocument);
                            }
                        };
                        l91 l91Var3 = new l91() { // from class: com.google.firebase.firestore.pipeline.evaluation.TimestampKt$special$.inlined.ternaryTimestampFunction.1.1.3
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
                            long jLongValue = lValueOf.longValue();
                            if (Build.VERSION.SDK_INT >= 26) {
                                Instant instantMo5949d = Instant.ofEpochSecond(timestampValue.getSeconds(), timestampValue.getNanos()).mo5949d(jLongValue, TimestampKt.convertUnit(stringValue));
                                return !TimestampKt.isTimestampInBounds(instantMo5949d.getEpochSecond(), instantMo5949d.getNano()) ? EvaluateResultError.INSTANCE : EvaluateResult.Companion.timestamp(instantMo5949d.getEpochSecond(), instantMo5949d.getNano());
                            }
                            switch (stringValue.hashCode()) {
                                case -1074026988:
                                    if (stringValue.equals("minute")) {
                                        timestampPlus = TimestampKt.plus(timestampValue, lh0.m7233p(jLongValue, 60L));
                                        return !TimestampKt.isTimestampInBounds(timestampPlus.getSeconds(), timestampPlus.getNanos()) ? EvaluateResultError.INSTANCE : EvaluateResult.Companion.timestamp(timestampPlus);
                                    }
                                    return EvaluateResultError.INSTANCE;
                                case -906279820:
                                    if (!stringValue.equals("second")) {
                                        return EvaluateResultError.INSTANCE;
                                    }
                                    timestampPlus = TimestampKt.plus(timestampValue, jLongValue);
                                    if (!TimestampKt.isTimestampInBounds(timestampPlus.getSeconds(), timestampPlus.getNanos())) {
                                    }
                                case -368353224:
                                    if (!stringValue.equals("microsecond")) {
                                        return EvaluateResultError.INSTANCE;
                                    }
                                    timestampPlus = TimestampKt.plus(timestampValue, jLongValue / 1000000, (jLongValue % 1000000) * 1000);
                                    if (!TimestampKt.isTimestampInBounds(timestampPlus.getSeconds(), timestampPlus.getNanos())) {
                                    }
                                case 99228:
                                    if (!stringValue.equals("day")) {
                                        return EvaluateResultError.INSTANCE;
                                    }
                                    timestampPlus = TimestampKt.plus(timestampValue, lh0.m7233p(jLongValue, 86400L));
                                    if (!TimestampKt.isTimestampInBounds(timestampPlus.getSeconds(), timestampPlus.getNanos())) {
                                    }
                                case 3208676:
                                    if (!stringValue.equals("hour")) {
                                        return EvaluateResultError.INSTANCE;
                                    }
                                    timestampPlus = TimestampKt.plus(timestampValue, lh0.m7233p(jLongValue, 3600L));
                                    if (!TimestampKt.isTimestampInBounds(timestampPlus.getSeconds(), timestampPlus.getNanos())) {
                                    }
                                case 1942410881:
                                    if (!stringValue.equals("millisecond")) {
                                        return EvaluateResultError.INSTANCE;
                                    }
                                    timestampPlus = TimestampKt.plus(timestampValue, jLongValue / 1000, (jLongValue % 1000) * 1000000);
                                    if (!TimestampKt.isTimestampInBounds(timestampPlus.getSeconds(), timestampPlus.getNanos())) {
                                    }
                                default:
                                    return EvaluateResultError.INSTANCE;
                            }
                        }
                        return EvaluateResult.Companion.getNULL();
                    } catch (Exception unused) {
                        return EvaluateResultError.INSTANCE;
                    }
                }
            };
        }
    };
    private static final n91 evaluateTimestampSub = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.TimestampKt$special$$inlined$ternaryTimestampFunction$2
        @Override // p000.n91
        public final n91 invoke(List<? extends n91> list) {
            list.getClass();
            if (list.size() != 3) {
                throw Assert.fail("Function should have exactly 3 params, but %d were given.", Integer.valueOf(list.size()));
            }
            final n91 n91Var = list.get(0);
            final n91 n91Var2 = list.get(1);
            final n91 n91Var3 = list.get(2);
            return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.TimestampKt$special$$inlined$ternaryTimestampFunction$2.1
                /* JADX WARN: Code duplicated, block: B:95:0x019f A[Catch: Exception -> 0x01b3, TryCatch #0 {Exception -> 0x01b3, blocks: (B:3:0x0009, B:5:0x0024, B:7:0x0027, B:9:0x003d, B:11:0x0040, B:13:0x0056, B:15:0x0059, B:17:0x0066, B:28:0x0081, B:30:0x0084, B:33:0x008c, B:40:0x00a1, B:42:0x00aa, B:51:0x00c3, B:53:0x00c6, B:57:0x00d4, B:59:0x00de, B:61:0x0101, B:63:0x0104, B:65:0x0113, B:66:0x011c, B:90:0x0184, B:68:0x0121, B:71:0x012a, B:93:0x0191, B:95:0x019f, B:97:0x01a2, B:72:0x0133, B:75:0x013c, B:76:0x0147, B:79:0x0150, B:80:0x015c, B:83:0x0165, B:84:0x016e, B:87:0x0177, B:88:0x017c, B:92:0x0187, B:99:0x01a9, B:46:0x00b4, B:101:0x01b0, B:37:0x0096, B:22:0x0071), top: B:105:0x0009 }] */
                /* JADX WARN: Code duplicated, block: B:97:0x01a2 A[Catch: Exception -> 0x01b3, TryCatch #0 {Exception -> 0x01b3, blocks: (B:3:0x0009, B:5:0x0024, B:7:0x0027, B:9:0x003d, B:11:0x0040, B:13:0x0056, B:15:0x0059, B:17:0x0066, B:28:0x0081, B:30:0x0084, B:33:0x008c, B:40:0x00a1, B:42:0x00aa, B:51:0x00c3, B:53:0x00c6, B:57:0x00d4, B:59:0x00de, B:61:0x0101, B:63:0x0104, B:65:0x0113, B:66:0x011c, B:90:0x0184, B:68:0x0121, B:71:0x012a, B:93:0x0191, B:95:0x019f, B:97:0x01a2, B:72:0x0133, B:75:0x013c, B:76:0x0147, B:79:0x0150, B:80:0x015c, B:83:0x0165, B:84:0x016e, B:87:0x0177, B:88:0x017c, B:92:0x0187, B:99:0x01a9, B:46:0x00b4, B:101:0x01b0, B:37:0x0096, B:22:0x0071), top: B:105:0x0009 }] */
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                @Override // p000.n91
                public final EvaluateResult invoke(final MutableDocument mutableDocument) {
                    Timestamp timestampValue;
                    Timestamp timestampMinus;
                    mutableDocument.getClass();
                    final n91 n91Var4 = n91Var;
                    final n91 n91Var5 = n91Var2;
                    final n91 n91Var6 = n91Var3;
                    try {
                        l91 l91Var = new l91() { // from class: com.google.firebase.firestore.pipeline.evaluation.TimestampKt$special$.inlined.ternaryTimestampFunction.2.1.1
                            @Override // p000.l91
                            public final EvaluateResult invoke() {
                                return (EvaluateResult) n91Var4.invoke(mutableDocument);
                            }
                        };
                        l91 l91Var2 = new l91() { // from class: com.google.firebase.firestore.pipeline.evaluation.TimestampKt$special$.inlined.ternaryTimestampFunction.2.1.2
                            @Override // p000.l91
                            public final EvaluateResult invoke() {
                                return (EvaluateResult) n91Var5.invoke(mutableDocument);
                            }
                        };
                        l91 l91Var3 = new l91() { // from class: com.google.firebase.firestore.pipeline.evaluation.TimestampKt$special$.inlined.ternaryTimestampFunction.2.1.3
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
                            long jLongValue = lValueOf.longValue();
                            if (Build.VERSION.SDK_INT >= 26) {
                                Instant instantMo5946a = Instant.ofEpochSecond(timestampValue.getSeconds(), timestampValue.getNanos()).mo5946a(jLongValue, TimestampKt.convertUnit(stringValue));
                                return !TimestampKt.isTimestampInBounds(instantMo5946a.getEpochSecond(), instantMo5946a.getNano()) ? EvaluateResultError.INSTANCE : EvaluateResult.Companion.timestamp(instantMo5946a.getEpochSecond(), instantMo5946a.getNano());
                            }
                            switch (stringValue.hashCode()) {
                                case -1074026988:
                                    if (stringValue.equals("minute")) {
                                        timestampMinus = TimestampKt.minus(timestampValue, lh0.m7233p(jLongValue, 60L));
                                        return !TimestampKt.isTimestampInBounds(timestampMinus.getSeconds(), timestampMinus.getNanos()) ? EvaluateResultError.INSTANCE : EvaluateResult.Companion.timestamp(timestampMinus);
                                    }
                                    return EvaluateResultError.INSTANCE;
                                case -906279820:
                                    if (!stringValue.equals("second")) {
                                        return EvaluateResultError.INSTANCE;
                                    }
                                    timestampMinus = TimestampKt.minus(timestampValue, jLongValue);
                                    if (!TimestampKt.isTimestampInBounds(timestampMinus.getSeconds(), timestampMinus.getNanos())) {
                                    }
                                case -368353224:
                                    if (!stringValue.equals("microsecond")) {
                                        return EvaluateResultError.INSTANCE;
                                    }
                                    timestampMinus = TimestampKt.minus(timestampValue, jLongValue / 1000000, (jLongValue % 1000000) * 1000);
                                    if (!TimestampKt.isTimestampInBounds(timestampMinus.getSeconds(), timestampMinus.getNanos())) {
                                    }
                                case 99228:
                                    if (!stringValue.equals("day")) {
                                        return EvaluateResultError.INSTANCE;
                                    }
                                    timestampMinus = TimestampKt.minus(timestampValue, lh0.m7233p(jLongValue, 86400L));
                                    if (!TimestampKt.isTimestampInBounds(timestampMinus.getSeconds(), timestampMinus.getNanos())) {
                                    }
                                case 3208676:
                                    if (!stringValue.equals("hour")) {
                                        return EvaluateResultError.INSTANCE;
                                    }
                                    timestampMinus = TimestampKt.minus(timestampValue, lh0.m7233p(jLongValue, 3600L));
                                    if (!TimestampKt.isTimestampInBounds(timestampMinus.getSeconds(), timestampMinus.getNanos())) {
                                    }
                                case 1942410881:
                                    if (!stringValue.equals("millisecond")) {
                                        return EvaluateResultError.INSTANCE;
                                    }
                                    timestampMinus = TimestampKt.minus(timestampValue, jLongValue / 1000, (jLongValue % 1000) * 1000000);
                                    if (!TimestampKt.isTimestampInBounds(timestampMinus.getSeconds(), timestampMinus.getNanos())) {
                                    }
                                default:
                                    return EvaluateResultError.INSTANCE;
                            }
                        }
                        return EvaluateResult.Companion.getNULL();
                    } catch (Exception unused) {
                        return EvaluateResultError.INSTANCE;
                    }
                }
            };
        }
    };
    private static final n91 evaluateTimestampTrunc = UtilsKt.getNotImplemented();

    static {
        final Value.ValueTypeCase valueTypeCase = Value.ValueTypeCase.TIMESTAMP_VALUE;
        evaluateTimestampToUnixMicros = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.TimestampKt$special$$inlined$unaryTimestampFunction$1
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final Value.ValueTypeCase valueTypeCase2 = valueTypeCase;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.TimestampKt$special$$inlined$unaryTimestampFunction$1.1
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
                                    Timestamp timestampValue = value.getTimestampValue();
                                    if (TimestampKt.isTimestampInBounds(timestampValue.getSeconds(), timestampValue.getNanos())) {
                                        return EvaluateResult.Companion.m12141long(timestampValue.getSeconds() < -9223372036854L ? lh0.m7232o(lh0.m7233p(timestampValue.getSeconds() + 1, 1000000L), (((long) timestampValue.getNanos()) / 1000) - 1000000) : lh0.m7232o(lh0.m7233p(timestampValue.getSeconds(), 1000000L), ((long) timestampValue.getNanos()) / 1000));
                                    }
                                    return EvaluateResultError.INSTANCE;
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
        evaluateTimestampToUnixMillis = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.TimestampKt$special$$inlined$unaryTimestampFunction$2
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final Value.ValueTypeCase valueTypeCase2 = valueTypeCase;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.TimestampKt$special$$inlined$unaryTimestampFunction$2.1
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
                                    Timestamp timestampValue = value.getTimestampValue();
                                    if (TimestampKt.isTimestampInBounds(timestampValue.getSeconds(), timestampValue.getNanos())) {
                                        return EvaluateResult.Companion.m12141long((timestampValue.getSeconds() >= 0 || timestampValue.getNanos() <= 0) ? lh0.m7232o(lh0.m7233p(timestampValue.getSeconds(), 1000L), ((long) timestampValue.getNanos()) / 1000000) : lh0.m7232o(lh0.m7233p(timestampValue.getSeconds() + 1, 1000L), (((long) timestampValue.getNanos()) / 1000000) - 1000));
                                    }
                                    return EvaluateResultError.INSTANCE;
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
        evaluateTimestampToUnixSeconds = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.TimestampKt$special$$inlined$unaryTimestampFunction$3
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final Value.ValueTypeCase valueTypeCase2 = valueTypeCase;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.TimestampKt$special$$inlined$unaryTimestampFunction$3.1
                    @Override // p000.n91
                    public final EvaluateResult invoke(MutableDocument mutableDocument) {
                        EvaluateResult evaluateResultM12141long;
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
                                    Timestamp timestampValue = value.getTimestampValue();
                                    if (TimestampKt.isTimestampInBounds(timestampValue.getSeconds(), timestampValue.getNanos())) {
                                        long nanos = timestampValue.getNanos();
                                        evaluateResultM12141long = (0 > nanos || nanos >= C0104C.NANOS_PER_SECOND) ? EvaluateResultError.INSTANCE : EvaluateResult.Companion.m12141long(timestampValue.getSeconds());
                                    } else {
                                        evaluateResultM12141long = EvaluateResultError.INSTANCE;
                                    }
                                    return evaluateResultM12141long;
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
        final Value.ValueTypeCase valueTypeCase2 = Value.ValueTypeCase.INTEGER_VALUE;
        evaluateUnixMicrosToTimestamp = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.TimestampKt$special$$inlined$unaryLongFunction$1
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase2;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.TimestampKt$special$$inlined$unaryLongFunction$1.1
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
                                    long integerValue = value.getIntegerValue();
                                    return !TimestampKt.isMicrosecondsInTimestampBounds(integerValue) ? EvaluateResultError.INSTANCE : EvaluateResult.Companion.timestamp(Math.floorDiv(integerValue, 1000000L), ((int) Math.floorMod(integerValue, 1000000L)) * 1000);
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
        evaluateUnixMillisToTimestamp = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.TimestampKt$special$$inlined$unaryLongFunction$2
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase2;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.TimestampKt$special$$inlined$unaryLongFunction$2.1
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
                                    long integerValue = value.getIntegerValue();
                                    return !TimestampKt.isMillisecondsInTimestampBounds(integerValue) ? EvaluateResultError.INSTANCE : EvaluateResult.Companion.timestamp(Math.floorDiv(integerValue, 1000L), ((int) Math.floorMod(integerValue, 1000L)) * PlaybackException.CUSTOM_ERROR_CODE_BASE);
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
        evaluateUnixSecondsToTimestamp = new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.TimestampKt$special$$inlined$unaryLongFunction$3
            @Override // p000.n91
            public final n91 invoke(List<? extends n91> list) {
                list.getClass();
                if (list.size() != 1) {
                    throw Assert.fail("Function should have exactly 1 params, but %d were given.", Integer.valueOf(list.size()));
                }
                final n91 n91Var = list.get(0);
                final Value.ValueTypeCase valueTypeCase3 = valueTypeCase2;
                return new n91() { // from class: com.google.firebase.firestore.pipeline.evaluation.TimestampKt$special$$inlined$unaryLongFunction$3.1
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
                                    long integerValue = value.getIntegerValue();
                                    return !TimestampKt.isSecondsInTimestampBounds(integerValue) ? EvaluateResultError.INSTANCE : EvaluateResult.Companion.timestamp(integerValue, 0);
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

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final ChronoUnit convertUnit(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -1074026988:
                if (str.equals("minute")) {
                    return ChronoUnit.MINUTES;
                }
                break;
            case -906279820:
                if (str.equals("second")) {
                    return ChronoUnit.SECONDS;
                }
                break;
            case -368353224:
                if (str.equals("microsecond")) {
                    return ChronoUnit.MICROS;
                }
                break;
            case 99228:
                if (str.equals("day")) {
                    return ChronoUnit.DAYS;
                }
                break;
            case 3208676:
                if (str.equals("hour")) {
                    return ChronoUnit.HOURS;
                }
                break;
            case 1942410881:
                if (str.equals("millisecond")) {
                    return ChronoUnit.MILLIS;
                }
                break;
        }
        C0522cg.m1952l("Unexpected timestamp unit: ".concat(str));
        return null;
    }

    public static final n91 getEvaluateTimestampAdd() {
        return evaluateTimestampAdd;
    }

    public static final n91 getEvaluateTimestampSub() {
        return evaluateTimestampSub;
    }

    public static final n91 getEvaluateTimestampToUnixMicros() {
        return evaluateTimestampToUnixMicros;
    }

    public static final n91 getEvaluateTimestampToUnixMillis() {
        return evaluateTimestampToUnixMillis;
    }

    public static final n91 getEvaluateTimestampToUnixSeconds() {
        return evaluateTimestampToUnixSeconds;
    }

    public static final n91 getEvaluateTimestampTrunc() {
        return evaluateTimestampTrunc;
    }

    public static final n91 getEvaluateUnixMicrosToTimestamp() {
        return evaluateUnixMicrosToTimestamp;
    }

    public static final n91 getEvaluateUnixMillisToTimestamp() {
        return evaluateUnixMillisToTimestamp;
    }

    public static final n91 getEvaluateUnixSecondsToTimestamp() {
        return evaluateUnixSecondsToTimestamp;
    }

    public static final boolean isMicrosecondsInTimestampBounds(long j) {
        return j >= TIMESTAMP_MIN_MICROSECONDS && j <= TIMESTAMP_MAX_MICROSECONDS;
    }

    public static final boolean isMillisecondsInTimestampBounds(long j) {
        return j >= TIMESTAMP_MIN_MILLISECONDS && j <= TIMESTAMP_MAX_MILLISECONDS;
    }

    public static final boolean isSecondsInTimestampBounds(long j) {
        return j >= TIMESTAMP_MIN_SECONDS && j <= TIMESTAMP_MAX_SECONDS;
    }

    public static final boolean isTimestampInBounds(long j, int i) {
        return j >= TIMESTAMP_MIN_SECONDS && j <= TIMESTAMP_MAX_SECONDS && i >= 0 && ((long) i) < 1000000000;
    }

    public static final Timestamp minus(Timestamp timestamp, long j, long j2) {
        timestamp.getClass();
        if (j2 == 0) {
            return minus(timestamp, j);
        }
        long nanos = ((long) timestamp.getNanos()) - j2;
        return Values.timestamp(lh0.m7234q(timestamp.getSeconds(), lh0.m7234q(j, nanos / 1000000000)), (int) (nanos % 1000000000));
    }

    public static final Timestamp plus(Timestamp timestamp, long j, long j2) {
        timestamp.getClass();
        if (j2 == 0) {
            return plus(timestamp, j);
        }
        long nanos = ((long) timestamp.getNanos()) + j2;
        return Values.timestamp(lh0.m7232o(lh0.m7232o(timestamp.getSeconds(), j), nanos / 1000000000), (int) (nanos % 1000000000));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Timestamp minus(Timestamp timestamp, long j) {
        return j == 0 ? timestamp : Values.timestamp(lh0.m7234q(timestamp.getSeconds(), j), timestamp.getNanos());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Timestamp plus(Timestamp timestamp, long j) {
        return j == 0 ? timestamp : Values.timestamp(lh0.m7232o(timestamp.getSeconds(), j), timestamp.getNanos());
    }
}
