package com.google.firebase.firestore.model;

import com.google.firebase.firestore.Blob;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.GeoPoint;
import com.google.firebase.firestore.VectorValue;
import com.google.firebase.firestore.util.Assert;
import com.google.firebase.firestore.util.Util;
import com.google.firestore.p005v1.ArrayValue;
import com.google.firestore.p005v1.ArrayValueOrBuilder;
import com.google.firestore.p005v1.MapValue;
import com.google.firestore.p005v1.Value;
import com.google.protobuf.ByteString;
import com.google.protobuf.NullValue;
import com.google.protobuf.Timestamp;
import com.google.type.LatLng;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Unit;
import p000.AbstractC2606oe;
import p000.C0522cg;
import p000.a73;
import p000.ba0;
import p000.g42;
import p000.gf4;
import p000.gs0;
import p000.j10;
import p000.jd1;
import p000.l10;
import p000.n32;
import p000.nz1;
import p000.o74;
import p000.t93;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class Values {
    public static final Value FALSE_VALUE;
    public static final Values INSTANCE = new Values();
    public static final Value MAX_VALUE;
    public static final Value MAX_VALUE_TYPE;
    private static final Value MIN_ARRAY;
    private static final Value MIN_BOOLEAN;
    private static final Value MIN_BYTES;
    private static final Value MIN_GEO_POINT;
    private static final Value MIN_MAP;
    private static final Value MIN_NUMBER;
    private static final Value MIN_REFERENCE;
    private static final Value MIN_STRING;
    private static final Value MIN_TIMESTAMP;
    public static final Value MIN_VALUE;
    private static final Value MIN_VECTOR_VALUE;
    public static final Value NAN_VALUE;
    public static final Value NULL_VALUE;
    public static final Value TRUE_VALUE;
    public static final String TYPE_KEY = "__type__";
    public static final int TYPE_ORDER_ARRAY = 15;
    public static final int TYPE_ORDER_BLOB = 8;
    public static final int TYPE_ORDER_BOOLEAN = 2;
    public static final int TYPE_ORDER_GEOPOINT = 13;
    public static final int TYPE_ORDER_MAP = 17;
    public static final int TYPE_ORDER_MAX_VALUE = Integer.MAX_VALUE;
    public static final int TYPE_ORDER_NULL = 0;
    public static final int TYPE_ORDER_NUMBER = 4;
    public static final int TYPE_ORDER_NUMBER_NAN = 3;
    public static final int TYPE_ORDER_REFERENCE = 10;
    public static final int TYPE_ORDER_SERVER_TIMESTAMP = 6;
    public static final int TYPE_ORDER_STRING = 7;
    public static final int TYPE_ORDER_TIMESTAMP = 5;
    public static final int TYPE_ORDER_UNSET = 0;
    public static final int TYPE_ORDER_VECTOR = 16;
    public static final String VECTOR_MAP_VECTORS_KEY = "value";
    public static final Value VECTOR_VALUE_TYPE;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Enterprise {
        public static final Enterprise INSTANCE = new Enterprise();
        private static final g42 compare = new Values$Enterprise$compare$1(Values.INSTANCE);

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public enum CompareResult {
            LESS_THAN,
            EQUAL,
            GREATER_THAN,
            TYPE_MISMATCH;

            private static final /* synthetic */ gs0 $ENTRIES = AbstractC2606oe.m8104t(values());

            public static gs0 getEntries() {
                return $ENTRIES;
            }
        }

        private Enterprise() {
        }

        public final boolean equals$com_google_firebase_firebase_firestore(Value value, Value value2) {
            return Values.equals(value, value2);
        }

        public final g42 getCompare$com_google_firebase_firebase_firestore() {
            return compare;
        }

        public final CompareResult strictCompare$com_google_firebase_firebase_firestore(Value value, Value value2) {
            if (value == null && value2 == null) {
                return CompareResult.EQUAL;
            }
            if (value == null || value2 == null) {
                return CompareResult.TYPE_MISMATCH;
            }
            int iTypeOrder = Values.typeOrder(value);
            if (iTypeOrder != Values.typeOrder(value2)) {
                return CompareResult.TYPE_MISMATCH;
            }
            int iCompareInternal = Values.INSTANCE.compareInternal(iTypeOrder, value, value2);
            if (iCompareInternal < 0) {
                return CompareResult.LESS_THAN;
            }
            return iCompareInternal > 0 ? CompareResult.GREATER_THAN : CompareResult.EQUAL;
        }
    }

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
            try {
                iArr[Value.ValueTypeCase.INTEGER_VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Value.ValueTypeCase.DOUBLE_VALUE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Value.ValueTypeCase.TIMESTAMP_VALUE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Value.ValueTypeCase.STRING_VALUE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Value.ValueTypeCase.BYTES_VALUE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Value.ValueTypeCase.REFERENCE_VALUE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Value.ValueTypeCase.GEO_POINT_VALUE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[Value.ValueTypeCase.ARRAY_VALUE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[Value.ValueTypeCase.MAP_VALUE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        Value valueBuild = Value.newBuilder().setDoubleValue(Double.NaN).build();
        valueBuild.getClass();
        NAN_VALUE = valueBuild;
        Value valueBuild2 = Value.newBuilder().setNullValue(NullValue.NULL_VALUE).build();
        valueBuild2.getClass();
        Value value = valueBuild2;
        NULL_VALUE = value;
        MIN_VALUE = value;
        Value valueBuild3 = Value.newBuilder().setStringValue("__max__").build();
        valueBuild3.getClass();
        Value value2 = valueBuild3;
        MAX_VALUE_TYPE = value2;
        Value valueBuild4 = Value.newBuilder().setMapValue(MapValue.newBuilder().putFields(TYPE_KEY, value2)).build();
        valueBuild4.getClass();
        MAX_VALUE = valueBuild4;
        Value valueBuild5 = Value.newBuilder().setStringValue("__vector__").build();
        valueBuild5.getClass();
        Value value3 = valueBuild5;
        VECTOR_VALUE_TYPE = value3;
        Value valueBuild6 = Value.newBuilder().setMapValue(MapValue.newBuilder().putFields(TYPE_KEY, value3).putFields("value", Value.newBuilder().setArrayValue(ArrayValue.newBuilder()).build())).build();
        valueBuild6.getClass();
        MIN_VECTOR_VALUE = valueBuild6;
        Value valueBuild7 = Value.newBuilder().setBooleanValue(false).build();
        valueBuild7.getClass();
        MIN_BOOLEAN = valueBuild7;
        Value valueBuild8 = Value.newBuilder().setDoubleValue(Double.NaN).build();
        valueBuild8.getClass();
        MIN_NUMBER = valueBuild8;
        Value valueBuild9 = Value.newBuilder().setTimestampValue(Timestamp.newBuilder().setSeconds(Long.MIN_VALUE)).build();
        valueBuild9.getClass();
        MIN_TIMESTAMP = valueBuild9;
        Value valueBuild10 = Value.newBuilder().setStringValue("").build();
        valueBuild10.getClass();
        MIN_STRING = valueBuild10;
        Value valueBuild11 = Value.newBuilder().setBytesValue(ByteString.EMPTY).build();
        valueBuild11.getClass();
        MIN_BYTES = valueBuild11;
        DatabaseId databaseId = DatabaseId.EMPTY;
        databaseId.getClass();
        DocumentKey documentKeyEmpty = DocumentKey.empty();
        documentKeyEmpty.getClass();
        MIN_REFERENCE = refValue(databaseId, documentKeyEmpty);
        Value valueBuild12 = Value.newBuilder().setGeoPointValue(LatLng.newBuilder().setLatitude(-90.0d).setLongitude(-180.0d)).build();
        valueBuild12.getClass();
        MIN_GEO_POINT = valueBuild12;
        Value valueBuild13 = Value.newBuilder().setArrayValue(ArrayValue.getDefaultInstance()).build();
        valueBuild13.getClass();
        MIN_ARRAY = valueBuild13;
        Value valueBuild14 = Value.newBuilder().setMapValue(MapValue.getDefaultInstance()).build();
        valueBuild14.getClass();
        MIN_MAP = valueBuild14;
        Value valueBuild15 = Value.newBuilder().setBooleanValue(true).build();
        valueBuild15.getClass();
        TRUE_VALUE = valueBuild15;
        Value valueBuild16 = Value.newBuilder().setBooleanValue(false).build();
        valueBuild16.getClass();
        FALSE_VALUE = valueBuild16;
    }

    private Values() {
    }

    private final boolean arrayEquals(Value value, Value value2) {
        ArrayValue arrayValue = value.getArrayValue();
        ArrayValue arrayValue2 = value2.getArrayValue();
        if (arrayValue.getValuesCount() != arrayValue2.getValuesCount()) {
            return false;
        }
        int valuesCount = arrayValue.getValuesCount();
        for (int i = 0; i < valuesCount; i++) {
            if (!equals(arrayValue.getValues(i), arrayValue2.getValues(i))) {
                return false;
            }
        }
        return true;
    }

    public static final String canonicalId(Value value) {
        value.getClass();
        StringBuilder sb = new StringBuilder();
        INSTANCE.canonifyValue(sb, value);
        return sb.toString();
    }

    private final void canonifyArray(StringBuilder sb, ArrayValue arrayValue) {
        sb.append("[");
        if (arrayValue.getValuesCount() > 0) {
            Value values = arrayValue.getValues(0);
            values.getClass();
            canonifyValue(sb, values);
            int valuesCount = arrayValue.getValuesCount();
            for (int i = 1; i < valuesCount; i++) {
                sb.append(",");
                Value values2 = arrayValue.getValues(i);
                values2.getClass();
                canonifyValue(sb, values2);
            }
        }
        sb.append("]");
    }

    private final void canonifyGeoPoint(StringBuilder sb, LatLng latLng) {
        sb.append(String.format("geo(%s,%s)", Arrays.copyOf(new Object[]{Double.valueOf(latLng.getLatitude()), Double.valueOf(latLng.getLongitude())}, 2)));
    }

    private final void canonifyObject(StringBuilder sb, MapValue mapValue) {
        ArrayList arrayList = new ArrayList(mapValue.getFieldsMap().keySet());
        l10.m7024u0(arrayList);
        sb.append("{");
        Iterator it = arrayList.iterator();
        it.getClass();
        while (it.hasNext()) {
            String str = (String) it.next();
            sb.append(str);
            sb.append(ServerSentEventKt.COLON);
            Value fieldsOrThrow = mapValue.getFieldsOrThrow(str);
            fieldsOrThrow.getClass();
            canonifyValue(sb, fieldsOrThrow);
            if (it.hasNext()) {
                sb.append(",");
            }
        }
        sb.append("}");
    }

    private final void canonifyReference(StringBuilder sb, Value value) {
        Assert.hardAssert(isReferenceValue(value), "Value should be a ReferenceValue", new Object[0]);
        sb.append(DocumentKey.fromName(value.getReferenceValue()));
    }

    private final void canonifyTimestamp(StringBuilder sb, Timestamp timestamp) {
        sb.append(String.format("time(%s,%s)", Arrays.copyOf(new Object[]{Long.valueOf(timestamp.getSeconds()), Integer.valueOf(timestamp.getNanos())}, 2)));
    }

    private final void canonifyValue(StringBuilder sb, Value value) {
        Value.ValueTypeCase valueTypeCase = value.getValueTypeCase();
        switch (valueTypeCase == null ? -1 : WhenMappings.$EnumSwitchMapping$0[valueTypeCase.ordinal()]) {
            case 1:
                sb.append("null");
                return;
            case 2:
                sb.append(value.getBooleanValue());
                return;
            case 3:
                sb.append(value.getIntegerValue());
                return;
            case 4:
                sb.append(value.getDoubleValue());
                return;
            case 5:
                Timestamp timestampValue = value.getTimestampValue();
                timestampValue.getClass();
                canonifyTimestamp(sb, timestampValue);
                Unit unit = Unit.INSTANCE;
                return;
            case 6:
                sb.append(value.getStringValue());
                return;
            case 7:
                sb.append(Util.toDebugString(value.getBytesValue()));
                return;
            case 8:
                canonifyReference(sb, value);
                Unit unit2 = Unit.INSTANCE;
                return;
            case 9:
                LatLng geoPointValue = value.getGeoPointValue();
                geoPointValue.getClass();
                canonifyGeoPoint(sb, geoPointValue);
                Unit unit3 = Unit.INSTANCE;
                return;
            case 10:
                ArrayValue arrayValue = value.getArrayValue();
                arrayValue.getClass();
                canonifyArray(sb, arrayValue);
                Unit unit4 = Unit.INSTANCE;
                return;
            case 11:
                MapValue mapValue = value.getMapValue();
                mapValue.getClass();
                canonifyObject(sb, mapValue);
                Unit unit5 = Unit.INSTANCE;
                return;
            default:
                throw Assert.fail("Invalid value type: " + value.getValueTypeCase(), new Object[0]);
        }
    }

    public static final int compare(Value value, Value value2) {
        int iTypeOrder = typeOrder(value);
        int iTypeOrder2 = typeOrder(value2);
        if (iTypeOrder != iTypeOrder2) {
            return nz1.m7911j(iTypeOrder, iTypeOrder2);
        }
        Values values = INSTANCE;
        if (value == null) {
            value = NULL_VALUE;
        }
        if (value2 == null) {
            value2 = NULL_VALUE;
        }
        return values.compareInternal(iTypeOrder, value, value2);
    }

    private final int compareArrays(ArrayValue arrayValue, ArrayValue arrayValue2) {
        int iMin = (int) Math.min(arrayValue.getValuesCount(), arrayValue2.getValuesCount());
        for (int i = 0; i < iMin; i++) {
            int iCompare = compare(arrayValue.getValues(i), arrayValue2.getValues(i));
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return nz1.m7911j(arrayValue.getValuesCount(), arrayValue2.getValuesCount());
    }

    private final int compareGeoPoints(LatLng latLng, LatLng latLng2) {
        int iM9978m = t93.m9978m(latLng.getLatitude(), latLng2.getLatitude());
        return iM9978m == 0 ? t93.m9978m(latLng.getLongitude(), latLng2.getLongitude()) : iM9978m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int compareInternal(int i, Value value, Value value2) {
        if (i != 0) {
            if (i == 10) {
                String referenceValue = value.getReferenceValue();
                referenceValue.getClass();
                String referenceValue2 = value2.getReferenceValue();
                referenceValue2.getClass();
                return compareReferences(referenceValue, referenceValue2);
            }
            if (i == 13) {
                LatLng geoPointValue = value.getGeoPointValue();
                geoPointValue.getClass();
                LatLng geoPointValue2 = value2.getGeoPointValue();
                geoPointValue2.getClass();
                return compareGeoPoints(geoPointValue, geoPointValue2);
            }
            if (i != Integer.MAX_VALUE) {
                switch (i) {
                    case 2:
                        return Boolean.compare(value.getBooleanValue(), value2.getBooleanValue());
                    case 3:
                        break;
                    case 4:
                        return compareNumbers(value, value2);
                    case 5:
                        Timestamp timestampValue = value.getTimestampValue();
                        timestampValue.getClass();
                        Timestamp timestampValue2 = value2.getTimestampValue();
                        timestampValue2.getClass();
                        return compareTimestamps(timestampValue, timestampValue2);
                    case 6:
                        Timestamp localWriteTime = ServerTimestamps.getLocalWriteTime(value);
                        localWriteTime.getClass();
                        Timestamp localWriteTime2 = ServerTimestamps.getLocalWriteTime(value2);
                        localWriteTime2.getClass();
                        return compareTimestamps(localWriteTime, localWriteTime2);
                    case 7:
                        return Util.compareUtf8Strings(value.getStringValue(), value2.getStringValue());
                    case 8:
                        return Util.compareByteStrings(value.getBytesValue(), value2.getBytesValue());
                    default:
                        switch (i) {
                            case 15:
                                ArrayValue arrayValue = value.getArrayValue();
                                arrayValue.getClass();
                                ArrayValue arrayValue2 = value2.getArrayValue();
                                arrayValue2.getClass();
                                return compareArrays(arrayValue, arrayValue2);
                            case 16:
                                MapValue mapValue = value.getMapValue();
                                mapValue.getClass();
                                MapValue mapValue2 = value2.getMapValue();
                                mapValue2.getClass();
                                return compareVectors(mapValue, mapValue2);
                            case 17:
                                MapValue mapValue3 = value.getMapValue();
                                mapValue3.getClass();
                                MapValue mapValue4 = value2.getMapValue();
                                mapValue4.getClass();
                                return compareMaps(mapValue3, mapValue4);
                            default:
                                throw Assert.fail(n32.m7629e(i, "Invalid value type: "), new Object[0]);
                        }
                }
            }
        }
        return 0;
    }

    private final int compareMaps(MapValue mapValue, MapValue mapValue2) {
        Iterator it = new TreeMap(mapValue.getFieldsMap()).entrySet().iterator();
        Iterator it2 = new TreeMap(mapValue2.getFieldsMap()).entrySet().iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Map.Entry entry2 = (Map.Entry) it2.next();
            int iCompareUtf8Strings = Util.compareUtf8Strings((String) entry.getKey(), (String) entry2.getKey());
            if (iCompareUtf8Strings != 0) {
                return iCompareUtf8Strings;
            }
            int iCompare = compare((Value) entry.getValue(), (Value) entry2.getValue());
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return Boolean.compare(it.hasNext(), it2.hasNext());
    }

    private final int compareNumbers(Value value, Value value2) {
        if (value.hasDoubleValue()) {
            if (value2.hasDoubleValue()) {
                return t93.m9978m(value.getDoubleValue(), value2.getDoubleValue());
            }
            if (value2.hasIntegerValue()) {
                return t93.m9977l(value.getDoubleValue(), value2.getIntegerValue());
            }
        } else if (value.hasIntegerValue()) {
            if (value2.hasIntegerValue()) {
                return Long.compare(value.getIntegerValue(), value2.getIntegerValue());
            }
            if (value2.hasDoubleValue()) {
                return t93.m9977l(value2.getDoubleValue(), value.getIntegerValue()) * (-1);
            }
        }
        throw Assert.fail("Unexpected values: %s vs %s", value, value2);
    }

    private final int compareReferences(String str, String str2) {
        List listM6413S;
        List listM6413S2;
        Pattern patternCompile = Pattern.compile("/");
        patternCompile.getClass();
        str.getClass();
        o74.m7998s1(0);
        Matcher matcher = patternCompile.matcher(str);
        if (matcher.find()) {
            ArrayList arrayList = new ArrayList(10);
            int iEnd = 0;
            do {
                arrayList.add(str.subSequence(iEnd, matcher.start()).toString());
                iEnd = matcher.end();
            } while (matcher.find());
            arrayList.add(str.subSequence(iEnd, str.length()).toString());
            listM6413S = arrayList;
        } else {
            listM6413S = jd1.m6413S(str.toString());
        }
        String[] strArr = (String[]) listM6413S.toArray(new String[0]);
        Pattern patternCompile2 = Pattern.compile("/");
        patternCompile2.getClass();
        str2.getClass();
        o74.m7998s1(0);
        Matcher matcher2 = patternCompile2.matcher(str2);
        if (matcher2.find()) {
            ArrayList arrayList2 = new ArrayList(10);
            int iEnd2 = 0;
            do {
                arrayList2.add(str2.subSequence(iEnd2, matcher2.start()).toString());
                iEnd2 = matcher2.end();
            } while (matcher2.find());
            arrayList2.add(str2.subSequence(iEnd2, str2.length()).toString());
            listM6413S2 = arrayList2;
        } else {
            listM6413S2 = jd1.m6413S(str2.toString());
        }
        String[] strArr2 = (String[]) listM6413S2.toArray(new String[0]);
        int iMin = (int) Math.min(strArr.length, strArr2.length);
        for (int i = 0; i < iMin; i++) {
            int iCompareTo = strArr[i].compareTo(strArr2[i]);
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return nz1.m7911j(strArr.length, strArr2.length);
    }

    private final int compareTimestamps(Timestamp timestamp, Timestamp timestamp2) {
        int iM7912k = nz1.m7912k(timestamp.getSeconds(), timestamp2.getSeconds());
        return iM7912k != 0 ? iM7912k : nz1.m7911j(timestamp.getNanos(), timestamp2.getNanos());
    }

    private final int compareVectors(MapValue mapValue, MapValue mapValue2) {
        Map<String, Value> fieldsMap = mapValue.getFieldsMap();
        Map<String, Value> fieldsMap2 = mapValue2.getFieldsMap();
        Value value = fieldsMap.get("value");
        value.getClass();
        ArrayValue arrayValue = value.getArrayValue();
        Value value2 = fieldsMap2.get("value");
        value2.getClass();
        ArrayValue arrayValue2 = value2.getArrayValue();
        int iM7911j = nz1.m7911j(arrayValue.getValuesCount(), arrayValue2.getValuesCount());
        return iM7911j != 0 ? iM7911j : compareArrays(arrayValue, arrayValue2);
    }

    public static final boolean contains(ArrayValueOrBuilder arrayValueOrBuilder, Value value) {
        arrayValueOrBuilder.getClass();
        Iterator<Value> it = arrayValueOrBuilder.getValuesList().iterator();
        while (it.hasNext()) {
            if (equals(it.next(), value)) {
                return true;
            }
        }
        return false;
    }

    public static final Value encodeAnyValue(Object obj) {
        if (obj == null) {
            return NULL_VALUE;
        }
        if (obj instanceof String) {
            return encodeValue((String) obj);
        }
        if (obj instanceof Number) {
            return encodeValue((Number) obj);
        }
        if (obj instanceof Date) {
            return encodeValue((Date) obj);
        }
        if (obj instanceof gf4) {
            return encodeValue((gf4) obj);
        }
        if (obj instanceof Boolean) {
            return encodeValue(((Boolean) obj).booleanValue());
        }
        if (obj instanceof GeoPoint) {
            return encodeValue((GeoPoint) obj);
        }
        if (obj instanceof Blob) {
            return encodeValue((Blob) obj);
        }
        if (obj instanceof VectorValue) {
            return encodeValue((VectorValue) obj);
        }
        a73.m208s(obj, "Unexpected type: ");
        return null;
    }

    public static final Value encodeValue(Number number) {
        number.getClass();
        if (number instanceof Long) {
            return encodeValue(number.longValue());
        }
        if (number instanceof Integer) {
            return encodeValue(number.intValue());
        }
        if (number instanceof Double) {
            return encodeValue(number.doubleValue());
        }
        if (number instanceof Float) {
            return encodeValue(number.floatValue());
        }
        a73.m208s(number, "Unexpected number type: ");
        return null;
    }

    public static final Value encodeVectorValue(double[] dArr) {
        dArr.getClass();
        ArrayValue.Builder builderNewBuilder = ArrayValue.newBuilder();
        for (double d : dArr) {
            builderNewBuilder.addValues(encodeValue(d));
        }
        Value valueBuild = Value.newBuilder().setMapValue(MapValue.newBuilder().putFields(TYPE_KEY, VECTOR_VALUE_TYPE).putFields("value", Value.newBuilder().setArrayValue(builderNewBuilder).build())).build();
        valueBuild.getClass();
        return valueBuild;
    }

    public static final boolean equals(Value value, Value value2) {
        int iTypeOrder;
        if (value == value2) {
            return true;
        }
        if (value == null || value2 == null || (iTypeOrder = typeOrder(value)) != typeOrder(value2)) {
            return false;
        }
        if (iTypeOrder == 3 || iTypeOrder == 4) {
            return INSTANCE.numberEquals(value, value2);
        }
        if (iTypeOrder == 6) {
            return nz1.m7903b(ServerTimestamps.getLocalWriteTime(value), ServerTimestamps.getLocalWriteTime(value2));
        }
        if (iTypeOrder == Integer.MAX_VALUE) {
            return true;
        }
        switch (iTypeOrder) {
            case 15:
                return INSTANCE.arrayEquals(value, value2);
            case 16:
            case 17:
                return INSTANCE.objectEquals(value, value2);
            default:
                return value.equals(value2);
        }
    }

    public static final Value getLowerBound(Value value) {
        value.getClass();
        Value.ValueTypeCase valueTypeCase = value.getValueTypeCase();
        switch (valueTypeCase == null ? -1 : WhenMappings.$EnumSwitchMapping$0[valueTypeCase.ordinal()]) {
            case 1:
                return NULL_VALUE;
            case 2:
                return MIN_BOOLEAN;
            case 3:
            case 4:
                return MIN_NUMBER;
            case 5:
                return MIN_TIMESTAMP;
            case 6:
                return MIN_STRING;
            case 7:
                return MIN_BYTES;
            case 8:
                return MIN_REFERENCE;
            case 9:
                return MIN_GEO_POINT;
            case 10:
                return MIN_ARRAY;
            case 11:
                return isVectorValue(value) ? MIN_VECTOR_VALUE : MIN_MAP;
            default:
                a73.m205p(value.getValueTypeCase(), "Unknown value type: ");
                return null;
        }
    }

    public static final Value getUpperBound(Value value) {
        value.getClass();
        Value.ValueTypeCase valueTypeCase = value.getValueTypeCase();
        switch (valueTypeCase == null ? -1 : WhenMappings.$EnumSwitchMapping$0[valueTypeCase.ordinal()]) {
            case 1:
                return MIN_BOOLEAN;
            case 2:
                return MIN_NUMBER;
            case 3:
            case 4:
                return MIN_TIMESTAMP;
            case 5:
                return MIN_STRING;
            case 6:
                return MIN_BYTES;
            case 7:
                return MIN_REFERENCE;
            case 8:
                return MIN_GEO_POINT;
            case 9:
                return MIN_ARRAY;
            case 10:
                return MIN_VECTOR_VALUE;
            case 11:
                return isVectorValue(value) ? MIN_MAP : MAX_VALUE;
            default:
                a73.m205p(value.getValueTypeCase(), "Unknown value type: ");
                return null;
        }
    }

    public static final double[] getVectorValue(Value value) {
        Value value2;
        ArrayValue arrayValue;
        List<Value> valuesList;
        if ((value != null ? value.getValueTypeCase() : null) != Value.ValueTypeCase.MAP_VALUE || !isVectorValue(value) || (value2 = value.getMapValue().getFieldsMap().get("value")) == null || (arrayValue = value2.getArrayValue()) == null || (valuesList = arrayValue.getValuesList()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(j10.m6215t0(valuesList, 10));
        Iterator<T> it = valuesList.iterator();
        while (it.hasNext()) {
            arrayList.add(Double.valueOf(((Value) it.next()).getDoubleValue()));
        }
        double[] dArr = new double[arrayList.size()];
        Iterator it2 = arrayList.iterator();
        int i = 0;
        while (it2.hasNext()) {
            dArr[i] = ((Number) it2.next()).doubleValue();
            i++;
        }
        return dArr;
    }

    public static final boolean isArray(Value value) {
        return value != null && value.hasArrayValue();
    }

    public static final boolean isDouble(Value value) {
        return value != null && value.hasDoubleValue();
    }

    public static final boolean isInteger(Value value) {
        return value != null && value.hasIntegerValue();
    }

    public static final boolean isMapValue(Value value) {
        return value != null && value.hasMapValue();
    }

    public static final boolean isMaxValue(Value value) {
        value.getClass();
        return nz1.m7903b(MAX_VALUE_TYPE, value.getMapValue().getFieldsMap().get(TYPE_KEY));
    }

    public static final boolean isNanValue(Value value) {
        return value != null && Double.isNaN(value.getDoubleValue());
    }

    public static final boolean isNullValue(Value value) {
        return value != null && value.hasNullValue();
    }

    public static final boolean isNumber(Value value) {
        return isInteger(value) || isDouble(value);
    }

    public static final boolean isReferenceValue(Value value) {
        return value != null && value.hasReferenceValue();
    }

    public static final boolean isVectorValue(Value value) {
        value.getClass();
        return nz1.m7903b(VECTOR_VALUE_TYPE, value.getMapValue().getFieldsMap().get(TYPE_KEY));
    }

    public static final int lowerBoundCompare(Value value, boolean z, Value value2, boolean z2) {
        value.getClass();
        value2.getClass();
        int iCompare = compare(value, value2);
        if (iCompare != 0) {
            return iCompare;
        }
        if (!z || z2) {
            return (z || !z2) ? 0 : 1;
        }
        return -1;
    }

    private final boolean numberEquals(Value value, Value value2) {
        int i;
        Value.ValueTypeCase valueTypeCase = value.getValueTypeCase();
        int i2 = valueTypeCase == null ? -1 : WhenMappings.$EnumSwitchMapping$0[valueTypeCase.ordinal()];
        if (i2 == 3) {
            Value.ValueTypeCase valueTypeCase2 = value2.getValueTypeCase();
            i = valueTypeCase2 != null ? WhenMappings.$EnumSwitchMapping$0[valueTypeCase2.ordinal()] : -1;
            if (i != 3) {
                return i == 4 && t93.m9977l(value2.getDoubleValue(), value.getIntegerValue()) == 0;
            }
            return value.getIntegerValue() == value2.getIntegerValue();
        }
        if (i2 != 4) {
            return false;
        }
        Value.ValueTypeCase valueTypeCase3 = value2.getValueTypeCase();
        i = valueTypeCase3 != null ? WhenMappings.$EnumSwitchMapping$0[valueTypeCase3.ordinal()] : -1;
        if (i != 3) {
            return i == 4 && t93.m9978m(value.getDoubleValue(), value2.getDoubleValue()) == 0;
        }
        return t93.m9977l(value.getDoubleValue(), value2.getIntegerValue()) == 0;
    }

    private final boolean objectEquals(Value value, Value value2) {
        MapValue mapValue = value.getMapValue();
        MapValue mapValue2 = value2.getMapValue();
        if (mapValue.getFieldsCount() != mapValue2.getFieldsCount()) {
            return false;
        }
        Map<String, Value> fieldsMap = mapValue.getFieldsMap();
        fieldsMap.getClass();
        for (Map.Entry<String, Value> entry : fieldsMap.entrySet()) {
            String key = entry.getKey();
            Value value3 = entry.getValue();
            Value value4 = mapValue2.getFieldsMap().get(key);
            if (value4 == null || !equals(value3, value4)) {
                return false;
            }
        }
        return true;
    }

    public static final Value refValue(DatabaseId databaseId, DocumentKey documentKey) {
        databaseId.getClass();
        documentKey.getClass();
        Value valueBuild = Value.newBuilder().setReferenceValue(String.format("projects/%s/databases/%s/documents/%s", Arrays.copyOf(new Object[]{databaseId.getProjectId(), databaseId.getDatabaseId(), documentKey.toString()}, 3))).build();
        valueBuild.getClass();
        return valueBuild;
    }

    public static final Timestamp timestamp(long j, int i) {
        INSTANCE.validateRange(j, i);
        Timestamp timestampBuild = Timestamp.newBuilder().setSeconds(j).setNanos((i / 1000) * 1000).build();
        timestampBuild.getClass();
        return timestampBuild;
    }

    public static final int typeOrder(Value value) {
        Value.ValueTypeCase valueTypeCase = value != null ? value.getValueTypeCase() : null;
        switch (valueTypeCase == null ? -1 : WhenMappings.$EnumSwitchMapping$0[valueTypeCase.ordinal()]) {
            case -1:
            case 1:
                return 0;
            case 0:
            default:
                throw Assert.fail("Invalid value type: " + value.getValueTypeCase(), new Object[0]);
            case 2:
                return 2;
            case 4:
                if (Double.isNaN(value.getDoubleValue())) {
                    return 3;
                }
            case 3:
                return 4;
            case 5:
                return 5;
            case 6:
                return 7;
            case 7:
                return 8;
            case 8:
                return 10;
            case 9:
                return 13;
            case 10:
                return 15;
            case 11:
                if (ServerTimestamps.isServerTimestamp(value)) {
                    return 6;
                }
                if (isMaxValue(value)) {
                    return Integer.MAX_VALUE;
                }
                return isVectorValue(value) ? 16 : 17;
        }
    }

    public static final int upperBoundCompare(Value value, boolean z, Value value2, boolean z2) {
        value.getClass();
        value2.getClass();
        int iCompare = compare(value, value2);
        if (iCompare != 0) {
            return iCompare;
        }
        if (!z || z2) {
            return (z || !z2) ? 0 : -1;
        }
        return 1;
    }

    private final void validateRange(long j, int i) {
        if (i < 0 || i >= 1000000000) {
            C0522cg.m1951k(n32.m7629e(i, "Timestamp nanoseconds out of range: "));
        } else if (-62135596800L > j || j >= 253402300800L) {
            C0522cg.m1951k(ba0.m1372k(j, "Timestamp seconds out of range: "));
        }
    }

    public static final Value encodeValue(long j) {
        Value valueBuild = Value.newBuilder().setIntegerValue(j).build();
        valueBuild.getClass();
        return valueBuild;
    }

    public static final Value encodeValue(int i) {
        Value valueBuild = Value.newBuilder().setIntegerValue(i).build();
        valueBuild.getClass();
        return valueBuild;
    }

    public static final Value encodeValue(double d) {
        Value valueBuild = Value.newBuilder().setDoubleValue(d).build();
        valueBuild.getClass();
        return valueBuild;
    }

    public static final Value encodeValue(float f) {
        Value valueBuild = Value.newBuilder().setDoubleValue(f).build();
        valueBuild.getClass();
        return valueBuild;
    }

    public static final Value encodeValue(gf4 gf4Var) {
        gf4Var.getClass();
        return encodeValue(timestamp(gf4Var.f5846a, gf4Var.f5847b));
    }

    public static final Value encodeValue(String str) {
        str.getClass();
        Value valueBuild = Value.newBuilder().setStringValue(str).build();
        valueBuild.getClass();
        return valueBuild;
    }

    public static final Value encodeValue(ResourcePath resourcePath) {
        resourcePath.getClass();
        Value valueBuild = Value.newBuilder().setReferenceValue("/" + resourcePath.canonicalString()).build();
        valueBuild.getClass();
        return valueBuild;
    }

    public static final Value encodeValue(Date date) {
        date.getClass();
        return encodeValue(new gf4(date));
    }

    public static final Value encodeValue(Timestamp timestamp) {
        timestamp.getClass();
        Value valueBuild = Value.newBuilder().setTimestampValue(timestamp).build();
        valueBuild.getClass();
        return valueBuild;
    }

    public static final Value encodeValue(boolean z) {
        return z ? TRUE_VALUE : FALSE_VALUE;
    }

    public static final Value encodeValue(GeoPoint geoPoint) {
        geoPoint.getClass();
        Value valueBuild = Value.newBuilder().setGeoPointValue(LatLng.newBuilder().setLatitude(geoPoint.getLatitude()).setLongitude(geoPoint.getLongitude())).build();
        valueBuild.getClass();
        return valueBuild;
    }

    public static final Value encodeValue(byte[] bArr) {
        bArr.getClass();
        Value valueBuild = Value.newBuilder().setBytesValue(ByteString.copyFrom(bArr)).build();
        valueBuild.getClass();
        return valueBuild;
    }

    public static final Value encodeValue(Blob blob) {
        blob.getClass();
        Value valueBuild = Value.newBuilder().setBytesValue(blob.toByteString()).build();
        valueBuild.getClass();
        return valueBuild;
    }

    public static final Value encodeValue(DocumentReference documentReference) {
        documentReference.getClass();
        Value valueBuild = Value.newBuilder().setReferenceValue(documentReference.getFullPath()).build();
        valueBuild.getClass();
        return valueBuild;
    }

    public static final Value encodeValue(VectorValue vectorValue) {
        vectorValue.getClass();
        double[] array = vectorValue.toArray();
        array.getClass();
        return encodeVectorValue(array);
    }

    public static final Value encodeValue(Map<String, Value> map) {
        map.getClass();
        Value valueBuild = Value.newBuilder().setMapValue(MapValue.newBuilder().putAllFields(map)).build();
        valueBuild.getClass();
        return valueBuild;
    }

    public static final Value encodeValue(Iterable<Value> iterable) {
        iterable.getClass();
        Value valueBuild = Value.newBuilder().setArrayValue(ArrayValue.newBuilder().addAllValues(iterable)).build();
        valueBuild.getClass();
        return valueBuild;
    }
}
