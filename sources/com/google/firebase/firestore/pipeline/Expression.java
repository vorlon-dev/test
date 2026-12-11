package com.google.firebase.firestore.pipeline;

import androidx.media3.exoplayer.rtsp.SessionDescription;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import com.google.firebase.firestore.Blob;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FieldPath;
import com.google.firebase.firestore.GeoPoint;
import com.google.firebase.firestore.Pipeline;
import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.VectorValue;
import com.google.firebase.firestore.model.DocumentKey;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.model.Values;
import com.google.firebase.firestore.pipeline.evaluation.ArithmeticKt;
import com.google.firebase.firestore.pipeline.evaluation.ArrayKt;
import com.google.firebase.firestore.pipeline.evaluation.ComparisonKt;
import com.google.firebase.firestore.pipeline.evaluation.DebugKt;
import com.google.firebase.firestore.pipeline.evaluation.EvaluateResultValue;
import com.google.firebase.firestore.pipeline.evaluation.EvaluationContext;
import com.google.firebase.firestore.pipeline.evaluation.GenericsKt;
import com.google.firebase.firestore.pipeline.evaluation.LogicalKt;
import com.google.firebase.firestore.pipeline.evaluation.MapsKt;
import com.google.firebase.firestore.pipeline.evaluation.Strings;
import com.google.firebase.firestore.pipeline.evaluation.TimestampKt;
import com.google.firebase.firestore.pipeline.evaluation.UtilsKt;
import com.google.firebase.firestore.pipeline.evaluation.VectorKt;
import com.google.firebase.firestore.util.CustomClassMapper;
import com.google.firestore.p005v1.Value;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000.C0522cg;
import p000.C2771s;
import p000.a73;
import p000.gf4;
import p000.gr3;
import p000.h10;
import p000.i10;
import p000.j10;
import p000.n91;
import p000.nz1;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Expression {
    public static final Companion Companion = new Companion(null);
    private static final Expression NULL = new Constant(Values.NULL_VALUE);

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Constant extends Expression {
        private final Value value;

        public Constant(Value value) {
            value.getClass();
            this.value = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final EvaluateResultValue evaluateFunction$lambda$0(Constant constant, MutableDocument mutableDocument) {
            mutableDocument.getClass();
            return new EvaluateResultValue(constant.value);
        }

        @Override // com.google.firebase.firestore.pipeline.Expression
        public String canonicalId$com_google_firebase_firebase_firestore() {
            return "cst(" + Values.canonicalId(this.value) + ')';
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Constant) {
                return nz1.m7903b(this.value, ((Constant) obj).value);
            }
            return false;
        }

        @Override // com.google.firebase.firestore.pipeline.Expression
        public n91 evaluateFunction$com_google_firebase_firebase_firestore(EvaluationContext evaluationContext) {
            evaluationContext.getClass();
            return new C2771s(this, 7);
        }

        public final Value getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @Override // com.google.firebase.firestore.pipeline.Expression
        public Value toProto$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
            userDataReader.getClass();
            return this.value;
        }

        public String toString() {
            return canonicalId$com_google_firebase_firebase_firestore();
        }
    }

    public static final Expression abs(Expression expression) {
        return Companion.abs(expression);
    }

    public static final BooleanExpression and(BooleanExpression booleanExpression, BooleanExpression... booleanExpressionArr) {
        return Companion.and(booleanExpression, booleanExpressionArr);
    }

    public static final Expression array(List<? extends Object> list) {
        return Companion.array(list);
    }

    public static final Expression arrayFirst(Expression expression) {
        return Companion.arrayFirst(expression);
    }

    public static final Expression arrayIndexOf(Expression expression, Object obj) {
        return Companion.arrayIndexOf(expression, obj);
    }

    public static final Expression arrayIndexOfAll(Expression expression, Object obj) {
        return Companion.arrayIndexOfAll(expression, obj);
    }

    public static final Expression arrayLast(Expression expression) {
        return Companion.arrayLast(expression);
    }

    public static final Expression arrayLastIndexOf(Expression expression, Object obj) {
        return Companion.arrayLastIndexOf(expression, obj);
    }

    public static final Expression arrayLength(Expression expression) {
        return Companion.arrayLength(expression);
    }

    public static final Expression arrayMaximum(Expression expression) {
        return Companion.arrayMaximum(expression);
    }

    public static final Expression arrayMinimum(Expression expression) {
        return Companion.arrayMinimum(expression);
    }

    public static final Expression arrayReverse(Expression expression) {
        return Companion.arrayReverse(expression);
    }

    public static final Expression arraySum(Expression expression) {
        return Companion.arraySum(expression);
    }

    public static final Expression bitNot(Expression expression) {
        return Companion.bitNot(expression);
    }

    public static final Expression byteLength(Expression expression) {
        return Companion.byteLength(expression);
    }

    public static final Expression ceil(Expression expression) {
        return Companion.ceil(expression);
    }

    public static final Expression charLength(Expression expression) {
        return Companion.charLength(expression);
    }

    public static final Expression collectionId(Expression expression) {
        return Companion.collectionId(expression);
    }

    public static final Expression conditional(BooleanExpression booleanExpression, Expression expression, Expression expression2) {
        return Companion.conditional(booleanExpression, expression, expression2);
    }

    public static final BooleanExpression constant(boolean z) {
        return Companion.constant(z);
    }

    public static final Expression currentDocument() {
        return Companion.currentDocument();
    }

    public static final Expression currentTimestamp() {
        return Companion.currentTimestamp();
    }

    public static final Expression documentId(DocumentReference documentReference) {
        return Companion.documentId(documentReference);
    }

    public static final BooleanExpression documentMatches(String str) {
        return Companion.documentMatches(str);
    }

    public static final BooleanExpression exists(Expression expression) {
        return Companion.exists(expression);
    }

    public static final Expression exp(Expression expression) {
        return Companion.exp(expression);
    }

    public static final Field field(FieldPath fieldPath) {
        return Companion.field(fieldPath);
    }

    public static final Expression floor(Expression expression) {
        return Companion.floor(expression);
    }

    public static final Expression geoDistance(Field field, GeoPoint geoPoint) {
        return Companion.geoDistance(field, geoPoint);
    }

    public static final BooleanExpression isAbsent(Expression expression) {
        return Companion.isAbsent(expression);
    }

    public static final BooleanExpression isError(Expression expression) {
        return Companion.isError(expression);
    }

    public static final Expression length(Expression expression) {
        return Companion.length(expression);
    }

    /* JADX INFO: renamed from: ln */
    public static final Expression m2451ln(Expression expression) {
        return Companion.m2455ln(expression);
    }

    public static final Expression log(Expression expression, Expression expression2) {
        return Companion.log(expression, expression2);
    }

    public static final Expression log10(Expression expression) {
        return Companion.log10(expression);
    }

    public static final Expression ltrim(Expression expression) {
        return Companion.ltrim(expression);
    }

    public static final Expression map(Map<String, ? extends Object> map) {
        return Companion.map(map);
    }

    public static final Expression mapEntries(Expression expression) {
        return Companion.mapEntries(expression);
    }

    public static final Expression mapKeys(Expression expression) {
        return Companion.mapKeys(expression);
    }

    public static final Expression mapValues(Expression expression) {
        return Companion.mapValues(expression);
    }

    public static final BooleanExpression nor(BooleanExpression booleanExpression, BooleanExpression... booleanExpressionArr) {
        return Companion.nor(booleanExpression, booleanExpressionArr);
    }

    public static final BooleanExpression not(BooleanExpression booleanExpression) {
        return Companion.not(booleanExpression);
    }

    public static final Expression nullValue() {
        return Companion.nullValue();
    }

    /* JADX INFO: renamed from: or */
    public static final BooleanExpression m2453or(BooleanExpression booleanExpression, BooleanExpression... booleanExpressionArr) {
        return Companion.m2457or(booleanExpression, booleanExpressionArr);
    }

    public static final Expression parent(DocumentReference documentReference) {
        return Companion.parent(documentReference);
    }

    public static final Expression rand() {
        return Companion.rand();
    }

    public static final Expression rawFunction(String str, Expression... expressionArr) {
        return Companion.rawFunction(str, expressionArr);
    }

    public static final Expression regexFind(Expression expression, Expression expression2) {
        return Companion.regexFind(expression, expression2);
    }

    public static final Expression regexFindAll(Expression expression, Expression expression2) {
        return Companion.regexFindAll(expression, expression2);
    }

    public static final Expression reverse(Expression expression) {
        return Companion.reverse(expression);
    }

    public static final Expression round(Expression expression) {
        return Companion.round(expression);
    }

    public static final Expression rtrim(Expression expression) {
        return Companion.rtrim(expression);
    }

    public static final Expression score() {
        return Companion.score();
    }

    public static final Expression sqrt(Expression expression) {
        return Companion.sqrt(expression);
    }

    public static final Expression stringReverse(Expression expression) {
        return Companion.stringReverse(expression);
    }

    public static final Expression switchOn(BooleanExpression booleanExpression, Object obj, Object... objArr) {
        return Companion.switchOn(booleanExpression, obj, objArr);
    }

    public static final Expression timestampToUnixMicros(Expression expression) {
        return Companion.timestampToUnixMicros(expression);
    }

    public static final Expression timestampToUnixMillis(Expression expression) {
        return Companion.timestampToUnixMillis(expression);
    }

    public static final Expression timestampToUnixSeconds(Expression expression) {
        return Companion.timestampToUnixSeconds(expression);
    }

    public static final Expression toLower(Expression expression) {
        return Companion.toLower(expression);
    }

    public static final Expression toUpper(Expression expression) {
        return Companion.toUpper(expression);
    }

    public static final Expression trim(Expression expression) {
        return Companion.trim(expression);
    }

    public static final Expression trunc(Expression expression) {
        return Companion.trunc(expression);
    }

    public static final Expression type(Expression expression) {
        return Companion.type(expression);
    }

    public static final Expression unixMicrosToTimestamp(Expression expression) {
        return Companion.unixMicrosToTimestamp(expression);
    }

    public static final Expression unixMillisToTimestamp(Expression expression) {
        return Companion.unixMillisToTimestamp(expression);
    }

    public static final Expression unixSecondsToTimestamp(Expression expression) {
        return Companion.unixSecondsToTimestamp(expression);
    }

    public static final Expression variable(String str) {
        return Companion.variable(str);
    }

    public static final Expression vector(VectorValue vectorValue) {
        return Companion.vector(vectorValue);
    }

    public static final Expression vectorLength(Expression expression) {
        return Companion.vectorLength(expression);
    }

    public static final BooleanExpression xor(BooleanExpression booleanExpression, BooleanExpression... booleanExpressionArr) {
        return Companion.xor(booleanExpression, booleanExpressionArr);
    }

    public final Expression add(Expression expression) {
        expression.getClass();
        return Companion.add(this, expression);
    }

    public AliasedExpression alias(String str) {
        str.getClass();
        return new AliasedExpression(str, this);
    }

    public final AggregateFunction arrayAgg() {
        return AggregateFunction.Companion.arrayAgg(this);
    }

    public final AggregateFunction arrayAggDistinct() {
        return AggregateFunction.Companion.arrayAggDistinct(this);
    }

    public final Expression arrayConcat(Expression expression, Object... objArr) {
        expression.getClass();
        objArr.getClass();
        return Companion.arrayConcat(this, expression, Arrays.copyOf(objArr, objArr.length));
    }

    public final BooleanExpression arrayContains(Expression expression) {
        expression.getClass();
        return Companion.arrayContains(this, expression);
    }

    public final BooleanExpression arrayContainsAll(List<? extends Object> list) {
        list.getClass();
        return Companion.arrayContainsAll(this, list);
    }

    public final BooleanExpression arrayContainsAny(List<? extends Object> list) {
        list.getClass();
        return Companion.arrayContainsAny(this, list);
    }

    public final Expression arrayFilter(String str, BooleanExpression booleanExpression) {
        str.getClass();
        booleanExpression.getClass();
        return Companion.arrayFilter(this, str, booleanExpression);
    }

    public final Expression arrayFirstN(Expression expression) {
        expression.getClass();
        return Companion.arrayFirstN(this, expression);
    }

    public final Expression arrayGet(Expression expression) {
        expression.getClass();
        return Companion.arrayGet(this, expression);
    }

    public final Expression arrayLastN(Expression expression) {
        expression.getClass();
        return Companion.arrayLastN(this, expression);
    }

    public final Expression arrayMaximumN(Expression expression) {
        expression.getClass();
        return Companion.arrayMaximumN(this, expression);
    }

    public final Expression arrayMinimumN(Expression expression) {
        expression.getClass();
        return Companion.arrayMinimumN(this, expression);
    }

    public final Expression arraySlice(Expression expression, Expression expression2) {
        expression.getClass();
        expression2.getClass();
        return Companion.arraySlice(this, expression, expression2);
    }

    public final Expression arraySliceToEnd(Expression expression) {
        expression.getClass();
        return Companion.arraySliceToEnd(this, expression);
    }

    public final Expression arrayTransform(String str, Expression expression) {
        str.getClass();
        expression.getClass();
        return Companion.arrayTransform(this, str, expression);
    }

    public final Expression arrayTransformWithIndex(String str, String str2, Expression expression) {
        str.getClass();
        str2.getClass();
        expression.getClass();
        return Companion.arrayTransformWithIndex(this, str, str2, expression);
    }

    public final BooleanExpression asBoolean() {
        if (this instanceof BooleanExpression) {
            return (BooleanExpression) this;
        }
        if (this instanceof Constant) {
            return new BooleanConstant((Constant) this);
        }
        return this instanceof Field ? new BooleanField((Field) this) : new BooleanFunctionExpression((FunctionExpression) this);
    }

    public final Ordering ascending() {
        return Ordering.Companion.ascending(this);
    }

    public final AggregateFunction average() {
        return AggregateFunction.Companion.average(this);
    }

    public final Expression bitAnd(Expression expression) {
        expression.getClass();
        return Companion.bitAnd(this, expression);
    }

    public final Expression bitLeftShift(Expression expression) {
        expression.getClass();
        return Companion.bitLeftShift(this, expression);
    }

    public final Expression bitOr(Expression expression) {
        expression.getClass();
        return Companion.bitOr(this, expression);
    }

    public final Expression bitRightShift(Expression expression) {
        expression.getClass();
        return Companion.bitRightShift(this, expression);
    }

    public final Expression bitXor(Expression expression) {
        expression.getClass();
        return Companion.bitXor(this, expression);
    }

    public abstract String canonicalId$com_google_firebase_firebase_firestore();

    public final Expression coalesce(Object obj, Object... objArr) {
        obj.getClass();
        objArr.getClass();
        return Companion.coalesce(this, obj, Arrays.copyOf(objArr, objArr.length));
    }

    public final Expression concat(Expression expression, Object... objArr) {
        expression.getClass();
        objArr.getClass();
        return Companion.concat(this, expression, Arrays.copyOf(objArr, objArr.length));
    }

    public final Expression cosineDistance(Expression expression) {
        expression.getClass();
        return Companion.cosineDistance(this, expression);
    }

    public final AggregateFunction count() {
        return AggregateFunction.Companion.count(this);
    }

    public final AggregateFunction countDistinct() {
        return AggregateFunction.Companion.countDistinct(this);
    }

    public final Ordering descending() {
        return Ordering.Companion.descending(this);
    }

    public final Expression divide(Expression expression) {
        expression.getClass();
        return Companion.divide(this, expression);
    }

    public final Expression dotProduct(Expression expression) {
        expression.getClass();
        return Companion.dotProduct(this, expression);
    }

    public final BooleanExpression endsWith(Expression expression) {
        expression.getClass();
        return Companion.endsWith(this, expression);
    }

    public final BooleanExpression equal(Expression expression) {
        expression.getClass();
        return Companion.equal(this, expression);
    }

    public final BooleanExpression equalAny(List<? extends Object> list) {
        list.getClass();
        return Companion.equalAny(this, list);
    }

    public final Expression euclideanDistance(Expression expression) {
        expression.getClass();
        return Companion.euclideanDistance(this, expression);
    }

    public abstract n91 evaluateFunction$com_google_firebase_firebase_firestore(EvaluationContext evaluationContext);

    public final AggregateFunction first() {
        return AggregateFunction.Companion.first(this);
    }

    public final Expression getField(String str) {
        str.getClass();
        return Companion.getField(this, str);
    }

    public final BooleanExpression greaterThan(Expression expression) {
        expression.getClass();
        return Companion.greaterThan(this, expression);
    }

    public final BooleanExpression greaterThanOrEqual(Expression expression) {
        expression.getClass();
        return Companion.greaterThanOrEqual(this, expression);
    }

    public final Expression ifAbsent(Expression expression) {
        expression.getClass();
        return Companion.ifAbsent(this, expression);
    }

    public final Expression ifError(Expression expression) {
        expression.getClass();
        return Companion.ifError(this, expression);
    }

    public final Expression ifNull(Expression expression) {
        expression.getClass();
        return Companion.ifNull(this, expression);
    }

    public final BooleanExpression isType(String str) {
        str.getClass();
        return Companion.isType(this, str);
    }

    public final Expression join(String str) {
        str.getClass();
        return Companion.join(this, str);
    }

    public final AggregateFunction last() {
        return AggregateFunction.Companion.last(this);
    }

    public final BooleanExpression lessThan(Expression expression) {
        expression.getClass();
        return Companion.lessThan(this, expression);
    }

    public final BooleanExpression lessThanOrEqual(Expression expression) {
        expression.getClass();
        return Companion.lessThanOrEqual(this, expression);
    }

    public final BooleanExpression like(Expression expression) {
        expression.getClass();
        return Companion.like(this, expression);
    }

    public final Expression logicalMaximum(Expression... expressionArr) {
        expressionArr.getClass();
        return Companion.logicalMaximum(this, Arrays.copyOf(expressionArr, expressionArr.length));
    }

    public final Expression logicalMinimum(Expression... expressionArr) {
        expressionArr.getClass();
        return Companion.logicalMinimum(this, Arrays.copyOf(expressionArr, expressionArr.length));
    }

    public final Expression ltrimValue(String str) {
        str.getClass();
        return Companion.ltrimValue(this, str);
    }

    public final Expression mapGet(Expression expression) {
        expression.getClass();
        return Companion.mapGet(this, expression);
    }

    public final Expression mapMerge(Expression expression, Expression... expressionArr) {
        expression.getClass();
        expressionArr.getClass();
        return Companion.mapMerge(this, expression, (Expression[]) Arrays.copyOf(expressionArr, expressionArr.length));
    }

    public final Expression mapRemove(Expression expression) {
        expression.getClass();
        return Companion.mapRemove(this, expression);
    }

    public final Expression mapSet(Expression expression, Expression expression2, Expression... expressionArr) {
        expression.getClass();
        expression2.getClass();
        expressionArr.getClass();
        return Companion.mapSet(this, expression, expression2, (Expression[]) Arrays.copyOf(expressionArr, expressionArr.length));
    }

    public final AggregateFunction maximum() {
        return AggregateFunction.Companion.maximum(this);
    }

    public final AggregateFunction minimum() {
        return AggregateFunction.Companion.minimum(this);
    }

    public final Expression mod(Expression expression) {
        expression.getClass();
        return Companion.mod(this, expression);
    }

    public final Expression multiply(Expression expression) {
        expression.getClass();
        return Companion.multiply(this, expression);
    }

    public final BooleanExpression notEqual(Expression expression) {
        expression.getClass();
        return Companion.notEqual(this, expression);
    }

    public final BooleanExpression notEqualAny(List<? extends Object> list) {
        list.getClass();
        return Companion.notEqualAny(this, list);
    }

    public final Expression pow(Number number) {
        number.getClass();
        return Companion.pow(this, number);
    }

    public final BooleanExpression regexContains(Expression expression) {
        expression.getClass();
        return Companion.regexContains(this, expression);
    }

    public final BooleanExpression regexMatch(Expression expression) {
        expression.getClass();
        return Companion.regexMatch(this, expression);
    }

    public final Expression roundToPrecision(Expression expression) {
        expression.getClass();
        return Companion.roundToPrecision(this, expression);
    }

    public final Expression rtrimValue(String str) {
        str.getClass();
        return Companion.rtrimValue(this, str);
    }

    public final Expression split(Expression expression) {
        expression.getClass();
        return Companion.split(this, expression);
    }

    public final BooleanExpression startsWith(Expression expression) {
        expression.getClass();
        return Companion.startsWith(this, expression);
    }

    public final Expression stringConcat(Expression... expressionArr) {
        expressionArr.getClass();
        return Companion.stringConcat(this, (Expression[]) Arrays.copyOf(expressionArr, expressionArr.length));
    }

    public final BooleanExpression stringContains(Expression expression) {
        expression.getClass();
        return Companion.stringContains(this, expression);
    }

    public final Expression stringIndexOf(String str) {
        str.getClass();
        return Companion.stringIndexOf(this, str);
    }

    public final Expression stringRepeat(Expression expression) {
        expression.getClass();
        return Companion.stringRepeat(this, expression);
    }

    public final Expression stringReplaceAll(String str, String str2) {
        str.getClass();
        str2.getClass();
        return Companion.stringReplaceAll(this, str, str2);
    }

    public final Expression stringReplaceOne(String str, String str2) {
        str.getClass();
        str2.getClass();
        return Companion.stringReplaceOne(this, str, str2);
    }

    public final Expression substring(int i, int i2) {
        Companion companion = Companion;
        return companion.substring(this, companion.constant(Integer.valueOf(i)), companion.constant(Integer.valueOf(i2)));
    }

    public final Expression subtract(Expression expression) {
        expression.getClass();
        return Companion.subtract(this, expression);
    }

    public final AggregateFunction sum() {
        return AggregateFunction.Companion.sum(this);
    }

    public final Expression timestampAdd(Expression expression, Expression expression2) {
        expression.getClass();
        expression2.getClass();
        return Companion.timestampAdd(this, expression, expression2);
    }

    public final Expression timestampDiff(Expression expression, Expression expression2) {
        expression.getClass();
        expression2.getClass();
        return Companion.timestampDiff(this, expression, expression2);
    }

    public final Expression timestampExtract(Expression expression) {
        expression.getClass();
        return Companion.timestampExtract(this, expression);
    }

    public final Expression timestampExtractWithTimezone(Expression expression, String str) {
        expression.getClass();
        str.getClass();
        return Companion.timestampExtractWithTimezone(this, expression, str);
    }

    public final Expression timestampSubtract(Expression expression, Expression expression2) {
        expression.getClass();
        expression2.getClass();
        return Companion.timestampSubtract(this, expression, expression2);
    }

    public final Expression timestampTruncate(String str) {
        str.getClass();
        return Companion.timestampTruncate(this, str);
    }

    public final Expression timestampTruncateWithTimezone(String str, String str2) {
        str.getClass();
        str2.getClass();
        return Companion.timestampTruncateWithTimezone(this, str, str2);
    }

    public abstract Value toProto$com_google_firebase_firebase_firestore(UserDataReader userDataReader);

    public final Expression trimValue(String str) {
        str.getClass();
        Companion companion = Companion;
        return companion.trimValue(this, companion.constant(str));
    }

    public final Expression truncToPrecision(Expression expression) {
        expression.getClass();
        return Companion.truncToPrecision(this, expression);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        private final Expression pojoToExprOrConstant(Object obj) {
            Expression pipelineValueExpression;
            if (obj == null) {
                pipelineValueExpression = Expression.NULL;
            } else if (obj instanceof Expression) {
                pipelineValueExpression = (Expression) obj;
            } else if (obj instanceof String) {
                pipelineValueExpression = constant((String) obj);
            } else if (obj instanceof Number) {
                pipelineValueExpression = constant((Number) obj);
            } else if (obj instanceof Date) {
                pipelineValueExpression = constant((Date) obj);
            } else if (obj instanceof gf4) {
                pipelineValueExpression = constant((gf4) obj);
            } else if (obj instanceof Boolean) {
                pipelineValueExpression = constant(((Boolean) obj).booleanValue());
            } else if (obj instanceof GeoPoint) {
                pipelineValueExpression = constant((GeoPoint) obj);
            } else if (obj instanceof Blob) {
                pipelineValueExpression = constant((Blob) obj);
            } else if (obj instanceof DocumentReference) {
                pipelineValueExpression = constant((DocumentReference) obj);
            } else if (obj instanceof byte[]) {
                pipelineValueExpression = constant((byte[]) obj);
            } else if (obj instanceof VectorValue) {
                pipelineValueExpression = constant((VectorValue) obj);
            } else if (obj instanceof Value) {
                pipelineValueExpression = new Constant((Value) obj);
            } else if (obj instanceof Map) {
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    if (!(key instanceof String)) {
                        C0522cg.m1952l("Maps with non-string keys are not supported");
                        return null;
                    }
                    h10.m4392v0(i10.m4763p0(Expression.Companion.constant((String) key), pojoToExprOrConstant(entry.getValue())), arrayList);
                }
                pipelineValueExpression = map$com_google_firebase_firebase_firestore((Expression[]) arrayList.toArray(new Expression[0]));
            } else if (obj instanceof List) {
                pipelineValueExpression = array((List<? extends Object>) obj);
            } else {
                pipelineValueExpression = obj instanceof Pipeline ? new PipelineValueExpression((Pipeline) obj) : null;
            }
            if (pipelineValueExpression != null) {
                return pipelineValueExpression;
            }
            a73.m208s(obj, "Unknown type: ");
            return null;
        }

        private final Expression[] toArrayOfExprOrConstant(Iterable<? extends Object> iterable) {
            ArrayList arrayList = new ArrayList(j10.m6215t0(iterable, 10));
            Iterator<? extends Object> it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(toExprOrConstant$com_google_firebase_firebase_firestore(it.next()));
            }
            return (Expression[]) arrayList.toArray(new Expression[0]);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final Expression toExpr(Object obj, n91 n91Var) {
            if (obj == null) {
                return Expression.NULL;
            }
            if (obj instanceof Expression) {
                return (Expression) obj;
            }
            if (obj instanceof String) {
                return constant((String) obj);
            }
            if (obj instanceof Number) {
                return constant((Number) obj);
            }
            if (obj instanceof Date) {
                return constant((Date) obj);
            }
            if (obj instanceof gf4) {
                return constant((gf4) obj);
            }
            if (obj instanceof Boolean) {
                return constant(((Boolean) obj).booleanValue());
            }
            if (obj instanceof GeoPoint) {
                return constant((GeoPoint) obj);
            }
            if (obj instanceof Blob) {
                return constant((Blob) obj);
            }
            if (obj instanceof DocumentReference) {
                return constant((DocumentReference) obj);
            }
            if (obj instanceof byte[]) {
                return constant((byte[]) obj);
            }
            if (obj instanceof VectorValue) {
                return constant((VectorValue) obj);
            }
            if (obj instanceof Value) {
                return new Constant((Value) obj);
            }
            if (!(obj instanceof Map)) {
                if (obj instanceof List) {
                    return array((List<? extends Object>) obj);
                }
                if (obj instanceof Pipeline) {
                    return new PipelineValueExpression((Pipeline) obj);
                }
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                if (!(key instanceof String)) {
                    C0522cg.m1952l("Maps with non-string keys are not supported");
                    return null;
                }
                h10.m4392v0(i10.m4763p0(Expression.Companion.constant((String) key), n91Var.invoke(entry.getValue())), arrayList);
            }
            return map$com_google_firebase_firebase_firestore((Expression[]) arrayList.toArray(new Expression[0]));
        }

        public final Expression abs(Expression expression) {
            expression.getClass();
            return new FunctionExpression("abs", ArithmeticKt.getEvaluateAbs(), expression);
        }

        public final Expression add(Expression expression, Number number) {
            expression.getClass();
            number.getClass();
            return new FunctionExpression("add", ArithmeticKt.getEvaluateAdd(), expression, number);
        }

        public final BooleanExpression and(BooleanExpression booleanExpression, BooleanExpression... booleanExpressionArr) {
            booleanExpression.getClass();
            booleanExpressionArr.getClass();
            return new BooleanFunctionExpression("and", LogicalKt.getEvaluateAnd(), (Expression) booleanExpression, Arrays.copyOf(booleanExpressionArr, booleanExpressionArr.length));
        }

        public final Expression array(List<? extends Object> list) {
            list.getClass();
            n91 evaluateArray = ArrayKt.getEvaluateArray();
            ArrayList arrayList = new ArrayList(j10.m6215t0(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(toExprOrConstant$com_google_firebase_firebase_firestore(it.next()));
            }
            return new FunctionExpression("array", evaluateArray, (Expression[]) arrayList.toArray(new Expression[0]), null, 8, null);
        }

        public final Expression arrayConcat(Expression expression, Object obj, Object... objArr) {
            expression.getClass();
            obj.getClass();
            objArr.getClass();
            n91 evaluateArrayConcat = ArrayKt.getEvaluateArrayConcat();
            gr3 gr3Var = new gr3(2);
            gr3Var.m4287m(obj);
            gr3Var.m4288p(objArr);
            ArrayList arrayList = (ArrayList) gr3Var.f6099b;
            return new FunctionExpression("array_concat", evaluateArrayConcat, expression, arrayList.toArray(new Object[arrayList.size()]));
        }

        public final BooleanExpression arrayContains(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new BooleanFunctionExpression("array_contains", ArrayKt.getEvaluateArrayContains(), str, expression);
        }

        public final BooleanExpression arrayContainsAll(String str, List<? extends Object> list) {
            str.getClass();
            list.getClass();
            return new BooleanFunctionExpression("array_contains_all", ArrayKt.getEvaluateArrayContainsAll(), str, array(list));
        }

        public final BooleanExpression arrayContainsAny(String str, List<? extends Object> list) {
            str.getClass();
            list.getClass();
            return new BooleanFunctionExpression("array_contains_any", ArrayKt.getEvaluateArrayContainsAny(), str, array(list));
        }

        public final Expression arrayFilter(Expression expression, String str, BooleanExpression booleanExpression) {
            expression.getClass();
            str.getClass();
            booleanExpression.getClass();
            return new FunctionExpression("array_filter", UtilsKt.getNotImplemented(), expression, constant(str), booleanExpression);
        }

        public final Expression arrayFirst(Expression expression) {
            expression.getClass();
            return new FunctionExpression("array_first", ArrayKt.getEvaluateArrayFirst(), expression);
        }

        public final Expression arrayFirstN(String str, int i) {
            str.getClass();
            return new FunctionExpression("array_first_n", ArrayKt.getEvaluateArrayFirstN(), str, constant(Integer.valueOf(i)));
        }

        public final Expression arrayGet(String str, int i) {
            str.getClass();
            return new FunctionExpression("array_get", ArrayKt.getEvaluateArrayGet(), str, constant(Integer.valueOf(i)));
        }

        public final Expression arrayIndexOf(Expression expression, Object obj) {
            expression.getClass();
            return new FunctionExpression("array_index_of", ArrayKt.getEvaluateArrayIndexOf(), expression, toExprOrConstant$com_google_firebase_firebase_firestore(obj), constant("first"));
        }

        public final Expression arrayIndexOfAll(String str, Object obj) {
            str.getClass();
            return new FunctionExpression("array_index_of_all", ArrayKt.getEvaluateArrayIndexOfAll(), str, toExprOrConstant$com_google_firebase_firebase_firestore(obj));
        }

        public final Expression arrayLast(Expression expression) {
            expression.getClass();
            return new FunctionExpression("array_last", ArrayKt.getEvaluateArrayLast(), expression);
        }

        public final Expression arrayLastIndexOf(Expression expression, Object obj) {
            expression.getClass();
            return new FunctionExpression("array_index_of", ArrayKt.getEvaluateArrayIndexOf(), expression, toExprOrConstant$com_google_firebase_firebase_firestore(obj), constant("last"));
        }

        public final Expression arrayLastN(String str, int i) {
            str.getClass();
            return new FunctionExpression("array_last_n", ArrayKt.getEvaluateArrayLastN(), str, constant(Integer.valueOf(i)));
        }

        public final Expression arrayLength(Expression expression) {
            expression.getClass();
            return new FunctionExpression("array_length", ArrayKt.getEvaluateArrayLength(), expression);
        }

        public final Expression arrayMaximum(Expression expression) {
            expression.getClass();
            return new FunctionExpression("maximum", ArrayKt.getEvaluateArrayMaximum(), expression);
        }

        public final Expression arrayMaximumN(String str, int i) {
            str.getClass();
            return new FunctionExpression("maximum_n", ArrayKt.getEvaluateArrayMaximumN(), str, constant(Integer.valueOf(i)));
        }

        public final Expression arrayMinimum(Expression expression) {
            expression.getClass();
            return new FunctionExpression("minimum", ArrayKt.getEvaluateArrayMinimum(), expression);
        }

        public final Expression arrayMinimumN(String str, int i) {
            str.getClass();
            return new FunctionExpression("minimum_n", ArrayKt.getEvaluateArrayMinimumN(), str, constant(Integer.valueOf(i)));
        }

        public final Expression arrayReverse(Expression expression) {
            expression.getClass();
            return new FunctionExpression("array_reverse", ArrayKt.getEvaluateArrayReverse(), expression);
        }

        public final Expression arraySlice(Expression expression, int i, int i2) {
            expression.getClass();
            return new FunctionExpression("array_slice", UtilsKt.getNotImplemented(), expression, toExprOrConstant$com_google_firebase_firebase_firestore(Integer.valueOf(i)), toExprOrConstant$com_google_firebase_firebase_firestore(Integer.valueOf(i2)));
        }

        public final Expression arraySliceToEnd(String str, int i) {
            str.getClass();
            return new FunctionExpression("array_slice", UtilsKt.getNotImplemented(), str, toExprOrConstant$com_google_firebase_firebase_firestore(Integer.valueOf(i)));
        }

        public final Expression arraySum(Expression expression) {
            expression.getClass();
            return new FunctionExpression("sum", UtilsKt.getNotImplemented(), expression);
        }

        public final Expression arrayTransform(Expression expression, String str, Expression expression2) {
            expression.getClass();
            str.getClass();
            expression2.getClass();
            return new FunctionExpression("array_transform", UtilsKt.getNotImplemented(), expression, constant(str), expression2);
        }

        public final Expression arrayTransformWithIndex(Expression expression, String str, String str2, Expression expression2) {
            expression.getClass();
            str.getClass();
            str2.getClass();
            expression2.getClass();
            return new FunctionExpression("array_transform", UtilsKt.getNotImplemented(), expression, constant(str), constant(str2), expression2);
        }

        public final Expression bitAnd(String str, byte[] bArr) {
            str.getClass();
            bArr.getClass();
            return new FunctionExpression("bit_and", UtilsKt.getNotImplemented(), str, constant(bArr));
        }

        public final Expression bitLeftShift(Expression expression, int i) {
            expression.getClass();
            return new FunctionExpression("bit_left_shift", UtilsKt.getNotImplemented(), expression, Integer.valueOf(i));
        }

        public final Expression bitNot(Expression expression) {
            expression.getClass();
            return new FunctionExpression("bit_not", UtilsKt.getNotImplemented(), expression);
        }

        public final Expression bitOr(String str, byte[] bArr) {
            str.getClass();
            bArr.getClass();
            return new FunctionExpression("bit_or", UtilsKt.getNotImplemented(), str, constant(bArr));
        }

        public final Expression bitRightShift(Expression expression, int i) {
            expression.getClass();
            return new FunctionExpression("bit_right_shift", UtilsKt.getNotImplemented(), expression, Integer.valueOf(i));
        }

        public final Expression bitXor(String str, byte[] bArr) {
            str.getClass();
            bArr.getClass();
            return new FunctionExpression("bit_xor", UtilsKt.getNotImplemented(), str, constant(bArr));
        }

        public final Expression byteLength(Expression expression) {
            expression.getClass();
            return new FunctionExpression("byte_length", Strings.getEvaluateByteLength(), expression);
        }

        public final Expression ceil(Expression expression) {
            expression.getClass();
            return new FunctionExpression("ceil", ArithmeticKt.getEvaluateCeil(), expression);
        }

        public final Expression charLength(Expression expression) {
            expression.getClass();
            return new FunctionExpression("char_length", Strings.getEvaluateCharLength(), expression);
        }

        public final Expression coalesce(Expression expression, Object obj, Object... objArr) {
            expression.getClass();
            obj.getClass();
            objArr.getClass();
            n91 notImplemented = UtilsKt.getNotImplemented();
            gr3 gr3Var = new gr3(2);
            gr3Var.m4287m(obj);
            gr3Var.m4288p(objArr);
            ArrayList arrayList = (ArrayList) gr3Var.f6099b;
            return new FunctionExpression("coalesce", notImplemented, expression, arrayList.toArray(new Object[arrayList.size()]));
        }

        public final Expression collectionId(Expression expression) {
            expression.getClass();
            return new FunctionExpression("collection_id", UtilsKt.getNotImplemented(), expression);
        }

        public final Expression concat(Expression expression, Object obj, Object... objArr) {
            expression.getClass();
            obj.getClass();
            objArr.getClass();
            n91 evaluateConcat = GenericsKt.getEvaluateConcat();
            gr3 gr3Var = new gr3(2);
            gr3Var.m4287m(obj);
            gr3Var.m4288p(objArr);
            ArrayList arrayList = (ArrayList) gr3Var.f6099b;
            return new FunctionExpression("concat", evaluateConcat, expression, arrayList.toArray(new Object[arrayList.size()]));
        }

        public final Expression conditional(BooleanExpression booleanExpression, Expression expression, Expression expression2) {
            booleanExpression.getClass();
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("conditional", LogicalKt.getEvaluateCond(), booleanExpression, expression, expression2);
        }

        public final BooleanExpression constant(boolean z) {
            return new BooleanConstant(new Constant(Values.encodeValue(z)));
        }

        public final Expression cosineDistance(String str, double[] dArr) {
            str.getClass();
            dArr.getClass();
            return new FunctionExpression("cosine_distance", VectorKt.getEvaluateCosineDistance(), str, vector(dArr));
        }

        public final Expression currentDocument() {
            return new FunctionExpression("current_document", UtilsKt.getNotImplemented());
        }

        public final Expression currentTimestamp() {
            return new FunctionExpression("current_timestamp", UtilsKt.getNotImplemented());
        }

        public final Expression divide(Expression expression, Number number) {
            expression.getClass();
            number.getClass();
            return new FunctionExpression("divide", ArithmeticKt.getEvaluateDivide(), expression, number);
        }

        public final Expression documentId(Expression expression) {
            expression.getClass();
            return new FunctionExpression("document_id", UtilsKt.getNotImplemented(), expression);
        }

        public final BooleanExpression documentMatches(String str) {
            str.getClass();
            return new BooleanFunctionExpression("document_matches", UtilsKt.getNotImplemented(), constant(str));
        }

        public final Expression dotProduct(String str, double[] dArr) {
            str.getClass();
            dArr.getClass();
            return new FunctionExpression("dot_product", VectorKt.getEvaluateDotProductDistance(), str, vector(dArr));
        }

        public final BooleanExpression endsWith(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new BooleanFunctionExpression("ends_with", Strings.getEvaluateEndsWith(), str, expression);
        }

        public final BooleanExpression equal(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new BooleanFunctionExpression("equal", ComparisonKt.getEvaluateEq(), str, expression);
        }

        public final BooleanExpression equalAny(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new BooleanFunctionExpression("equal_any", ArrayKt.getEvaluateEqAny(), str, expression);
        }

        public final Expression error$com_google_firebase_firebase_firestore(String str) {
            str.getClass();
            return new FunctionExpression("error", DebugKt.getEvaluateError(), constant(str));
        }

        public final Expression euclideanDistance(String str, double[] dArr) {
            str.getClass();
            dArr.getClass();
            return new FunctionExpression("euclidean_distance", VectorKt.getEvaluateEuclideanDistance(), str, vector(dArr));
        }

        public final BooleanExpression exists(Expression expression) {
            expression.getClass();
            return new BooleanFunctionExpression("exists", DebugKt.getEvaluateExists(), expression);
        }

        public final Expression exp(Expression expression) {
            expression.getClass();
            return new FunctionExpression("exp", ArithmeticKt.getEvaluateExp(), expression);
        }

        public final Field field(String str) {
            str.getClass();
            int iHashCode = str.hashCode();
            if (iHashCode != -1178228688) {
                if (iHashCode != -625729597) {
                    if (iHashCode == -281103477 && str.equals(DocumentKey.KEY_FIELD_NAME)) {
                        com.google.firebase.firestore.model.FieldPath fieldPath = com.google.firebase.firestore.model.FieldPath.KEY_PATH;
                        fieldPath.getClass();
                        return new Field(fieldPath);
                    }
                } else if (str.equals(com.google.firebase.firestore.model.FieldPath.UPDATE_TIME_NAME)) {
                    com.google.firebase.firestore.model.FieldPath fieldPath2 = com.google.firebase.firestore.model.FieldPath.UPDATE_TIME_PATH;
                    fieldPath2.getClass();
                    return new Field(fieldPath2);
                }
            } else if (str.equals(com.google.firebase.firestore.model.FieldPath.CREATE_TIME_NAME)) {
                com.google.firebase.firestore.model.FieldPath fieldPath3 = com.google.firebase.firestore.model.FieldPath.CREATE_TIME_PATH;
                fieldPath3.getClass();
                return new Field(fieldPath3);
            }
            com.google.firebase.firestore.model.FieldPath internalPath = FieldPath.fromDotSeparatedPath(str).getInternalPath();
            internalPath.getClass();
            return new Field(internalPath);
        }

        public final Expression floor(Expression expression) {
            expression.getClass();
            return new FunctionExpression("floor", ArithmeticKt.getEvaluateFloor(), expression);
        }

        public final Expression geoDistance(Field field, GeoPoint geoPoint) {
            field.getClass();
            geoPoint.getClass();
            return new FunctionExpression("geo_distance", UtilsKt.getNotImplemented(), field, constant(geoPoint));
        }

        public final Expression getField(Expression expression, String str) {
            expression.getClass();
            str.getClass();
            return new FunctionExpression("get_field", UtilsKt.getNotImplemented(), expression, str);
        }

        public final BooleanExpression greaterThan(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new BooleanFunctionExpression("greater_than", ComparisonKt.getEvaluateGt(), str, expression);
        }

        public final BooleanExpression greaterThanOrEqual(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new BooleanFunctionExpression("greater_than_or_equal", ComparisonKt.getEvaluateGte(), str, expression);
        }

        public final Expression ifAbsent(Expression expression, Object obj) {
            expression.getClass();
            obj.getClass();
            return new FunctionExpression("if_absent", UtilsKt.getNotImplemented(), expression, obj);
        }

        public final Expression ifError(Expression expression, Object obj) {
            expression.getClass();
            obj.getClass();
            return new FunctionExpression("if_error", UtilsKt.getNotImplemented(), expression, obj);
        }

        public final Expression ifNull(Expression expression, Object obj) {
            expression.getClass();
            obj.getClass();
            return new FunctionExpression("if_null", UtilsKt.getNotImplemented(), expression, obj);
        }

        public final BooleanExpression isAbsent(Expression expression) {
            expression.getClass();
            return new BooleanFunctionExpression("is_absent", DebugKt.getEvaluateIsAbsent(), expression);
        }

        public final BooleanExpression isError(Expression expression) {
            expression.getClass();
            return new BooleanFunctionExpression("is_error", DebugKt.getEvaluateIsError(), expression);
        }

        public final BooleanExpression isType(String str, String str2) {
            str.getClass();
            str2.getClass();
            return new BooleanFunctionExpression("is_type", UtilsKt.getNotImplemented(), str, constant(str2));
        }

        public final Expression join(String str, String str2) {
            str.getClass();
            str2.getClass();
            return new FunctionExpression("join", ArrayKt.getEvaluateJoin(), str, constant(str2));
        }

        public final Expression length(Expression expression) {
            expression.getClass();
            return new FunctionExpression(SessionDescription.ATTR_LENGTH, GenericsKt.getEvaluateLength(), expression);
        }

        public final BooleanExpression lessThan(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new BooleanFunctionExpression("less_than", ComparisonKt.getEvaluateLt(), str, expression);
        }

        public final BooleanExpression lessThanOrEqual(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new BooleanFunctionExpression("less_than_or_equal", ComparisonKt.getEvaluateLte(), str, expression);
        }

        public final BooleanExpression like(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new BooleanFunctionExpression("like", Strings.getEvaluateLike(), str, expression);
        }

        /* JADX INFO: renamed from: ln */
        public final Expression m2455ln(Expression expression) {
            expression.getClass();
            return new FunctionExpression("ln", ArithmeticKt.getEvaluateLn(), expression);
        }

        public final Expression log(String str, Number number) {
            str.getClass();
            number.getClass();
            return new FunctionExpression("log", ArithmeticKt.getEvaluateLog(), str, constant(number));
        }

        public final Expression log10(Expression expression) {
            expression.getClass();
            return new FunctionExpression("log10", ArithmeticKt.getEvaluateLog10(), expression);
        }

        public final Expression logicalMaximum(Expression expression, Object... objArr) {
            expression.getClass();
            objArr.getClass();
            return new FunctionExpression("maximum", LogicalKt.getEvaluateLogicalMaximum(), expression, Arrays.copyOf(objArr, objArr.length));
        }

        public final Expression logicalMinimum(Expression expression, Object... objArr) {
            expression.getClass();
            objArr.getClass();
            return new FunctionExpression("minimum", LogicalKt.getEvaluateLogicalMinimum(), expression, Arrays.copyOf(objArr, objArr.length));
        }

        public final Expression ltrim(String str) {
            str.getClass();
            return new FunctionExpression("ltrim", UtilsKt.getNotImplemented(), field(str));
        }

        public final Expression ltrimValue(String str, String str2) {
            str.getClass();
            str2.getClass();
            return new FunctionExpression("ltrim", UtilsKt.getNotImplemented(), field(str), constant(str2));
        }

        public final Expression map(Map<String, ? extends Object> map) {
            map.getClass();
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                Companion companion = Expression.Companion;
                h10.m4392v0(i10.m4763p0(companion.constant(entry.getKey()), companion.toExprOrConstant$com_google_firebase_firebase_firestore(entry.getValue())), arrayList);
            }
            return map$com_google_firebase_firebase_firestore((Expression[]) arrayList.toArray(new Expression[0]));
        }

        public final Expression map$com_google_firebase_firebase_firestore(Expression[] expressionArr) {
            expressionArr.getClass();
            return new FunctionExpression("map", MapsKt.getEvaluateMap(), expressionArr, null, 8, null);
        }

        public final Expression mapEntries(String str) {
            str.getClass();
            return new FunctionExpression("map_entries", UtilsKt.getNotImplemented(), field(str));
        }

        public final Expression mapGet(Expression expression, String str) {
            expression.getClass();
            str.getClass();
            return new FunctionExpression("map_get", MapsKt.getEvaluateMapGet(), expression, str);
        }

        public final Expression mapKeys(String str) {
            str.getClass();
            return new FunctionExpression("map_keys", UtilsKt.getNotImplemented(), field(str));
        }

        public final Expression mapMerge(String str, Expression expression, Expression... expressionArr) {
            str.getClass();
            expression.getClass();
            expressionArr.getClass();
            n91 notImplemented = UtilsKt.getNotImplemented();
            gr3 gr3Var = new gr3(2);
            gr3Var.m4287m(expression);
            gr3Var.m4288p(expressionArr);
            ArrayList arrayList = (ArrayList) gr3Var.f6099b;
            return new FunctionExpression("map_merge", notImplemented, str, arrayList.toArray(new Object[arrayList.size()]));
        }

        public final Expression mapRemove(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("map_remove", UtilsKt.getNotImplemented(), str, expression);
        }

        public final Expression mapSet(String str, String str2, Object obj, Object... objArr) {
            str.getClass();
            str2.getClass();
            objArr.getClass();
            n91 notImplemented = UtilsKt.getNotImplemented();
            Field field = field(str);
            Expression expressionConstant = constant(str2);
            gr3 gr3Var = new gr3(2);
            gr3Var.m4287m(toExprOrConstant$com_google_firebase_firebase_firestore(obj));
            gr3Var.m4288p(toArrayOfExprOrConstant$com_google_firebase_firebase_firestore(objArr));
            ArrayList arrayList = (ArrayList) gr3Var.f6099b;
            return new FunctionExpression("map_set", notImplemented, field, expressionConstant, arrayList.toArray(new Object[arrayList.size()]));
        }

        public final Expression mapValues(String str) {
            str.getClass();
            return new FunctionExpression("map_values", UtilsKt.getNotImplemented(), field(str));
        }

        public final Expression mod(Expression expression, Number number) {
            expression.getClass();
            number.getClass();
            return new FunctionExpression("mod", ArithmeticKt.getEvaluateMod(), expression, number);
        }

        public final Expression multiply(Expression expression, Number number) {
            expression.getClass();
            number.getClass();
            return new FunctionExpression("multiply", ArithmeticKt.getEvaluateMultiply(), expression, number);
        }

        public final BooleanExpression nor(BooleanExpression booleanExpression, BooleanExpression... booleanExpressionArr) {
            booleanExpression.getClass();
            booleanExpressionArr.getClass();
            return new BooleanFunctionExpression(CmcdConfiguration.KEY_NEXT_OBJECT_REQUEST, UtilsKt.getNotImplemented(), (Expression) booleanExpression, Arrays.copyOf(booleanExpressionArr, booleanExpressionArr.length));
        }

        public final BooleanExpression not(BooleanExpression booleanExpression) {
            booleanExpression.getClass();
            return new BooleanFunctionExpression("not", ComparisonKt.getEvaluateNot(), booleanExpression);
        }

        public final BooleanExpression notEqual(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new BooleanFunctionExpression("not_equal", ComparisonKt.getEvaluateNeq(), str, expression);
        }

        public final BooleanExpression notEqualAny(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new BooleanFunctionExpression("not_equal_any", ArrayKt.getEvaluateNotEqAny(), str, expression);
        }

        public final Expression nullValue() {
            return Expression.NULL;
        }

        /* JADX INFO: renamed from: or */
        public final BooleanExpression m2457or(BooleanExpression booleanExpression, BooleanExpression... booleanExpressionArr) {
            booleanExpression.getClass();
            booleanExpressionArr.getClass();
            return new BooleanFunctionExpression("or", LogicalKt.getEvaluateOr(), (Expression) booleanExpression, Arrays.copyOf(booleanExpressionArr, booleanExpressionArr.length));
        }

        public final Expression parent(Expression expression) {
            expression.getClass();
            return new FunctionExpression("parent", UtilsKt.getNotImplemented(), expression);
        }

        public final Expression pow(String str, Number number) {
            str.getClass();
            number.getClass();
            return new FunctionExpression("pow", ArithmeticKt.getEvaluatePow(), str, constant(number));
        }

        public final Expression rand() {
            return new FunctionExpression("rand", UtilsKt.getNotImplemented());
        }

        public final Expression rawFunction(String str, Expression... expressionArr) {
            str.getClass();
            expressionArr.getClass();
            return new FunctionExpression(str, UtilsKt.getNotImplemented(), expressionArr, null, 8, null);
        }

        public final BooleanExpression regexContains(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new BooleanFunctionExpression("regex_contains", Strings.getEvaluateRegexContains(), str, expression);
        }

        public final Expression regexFind(Expression expression, String str) {
            expression.getClass();
            str.getClass();
            return new FunctionExpression("regex_find", Strings.getEvaluateRegexFind(), expression, str);
        }

        public final Expression regexFindAll(Expression expression, String str) {
            expression.getClass();
            str.getClass();
            return new FunctionExpression("regex_find_all", Strings.getEvaluateRegexFindAll(), expression, str);
        }

        public final BooleanExpression regexMatch(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new BooleanFunctionExpression("regex_match", Strings.getEvaluateRegexMatch(), str, expression);
        }

        public final Expression reverse(Expression expression) {
            expression.getClass();
            return new FunctionExpression("reverse", Strings.getEvaluateReverse(), expression);
        }

        public final Expression round(Expression expression) {
            expression.getClass();
            return new FunctionExpression("round", ArithmeticKt.getEvaluateRound(), expression);
        }

        public final Expression roundToPrecision(String str, int i) {
            str.getClass();
            return new FunctionExpression("round", ArithmeticKt.getEvaluateRoundToPrecision(), str, constant(Integer.valueOf(i)));
        }

        public final Expression rtrim(String str) {
            str.getClass();
            return new FunctionExpression("rtrim", UtilsKt.getNotImplemented(), field(str));
        }

        public final Expression rtrimValue(String str, String str2) {
            str.getClass();
            str2.getClass();
            return new FunctionExpression("rtrim", UtilsKt.getNotImplemented(), field(str), constant(str2));
        }

        public final Expression score() {
            return new FunctionExpression("score", UtilsKt.getNotImplemented());
        }

        public final Expression split(String str, String str2) {
            str.getClass();
            str2.getClass();
            return new FunctionExpression("split", UtilsKt.getNotImplemented(), str, constant(str2));
        }

        public final Expression sqrt(Expression expression) {
            expression.getClass();
            return new FunctionExpression("sqrt", ArithmeticKt.getEvaluateSqrt(), expression);
        }

        public final BooleanExpression startsWith(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new BooleanFunctionExpression("starts_with", Strings.getEvaluateStartsWith(), str, expression);
        }

        public final Expression stringConcat(Expression expression, Expression... expressionArr) {
            expression.getClass();
            expressionArr.getClass();
            return new FunctionExpression("string_concat", Strings.getEvaluateStrConcat(), expression, Arrays.copyOf(expressionArr, expressionArr.length));
        }

        public final BooleanExpression stringContains(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new BooleanFunctionExpression("string_contains", Strings.getEvaluateStrContains(), str, expression);
        }

        public final Expression stringIndexOf(String str, String str2) {
            str.getClass();
            str2.getClass();
            return new FunctionExpression("string_index_of", UtilsKt.getNotImplemented(), field(str), constant(str2));
        }

        public final Expression stringRepeat(String str, int i) {
            str.getClass();
            return new FunctionExpression("string_repeat", UtilsKt.getNotImplemented(), field(str), constant(Integer.valueOf(i)));
        }

        public final Expression stringReplaceAll(String str, String str2, String str3) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            return new FunctionExpression("string_replace_all", UtilsKt.getNotImplemented(), field(str), constant(str2), constant(str3));
        }

        public final Expression stringReplaceOne(String str, String str2, String str3) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            return new FunctionExpression("string_replace_one", UtilsKt.getNotImplemented(), field(str), constant(str2), constant(str3));
        }

        public final Expression stringReverse(Expression expression) {
            expression.getClass();
            return new FunctionExpression("string_reverse", Strings.getEvaluateStringReverse(), expression);
        }

        public final Expression substring(Expression expression, Expression expression2, Expression expression3) {
            expression.getClass();
            expression2.getClass();
            expression3.getClass();
            return new FunctionExpression("substring", Strings.getEvaluateSubstring(), expression, expression2, expression3);
        }

        public final Expression subtract(Expression expression, Number number) {
            expression.getClass();
            number.getClass();
            return new FunctionExpression("subtract", ArithmeticKt.getEvaluateSubtract(), expression, number);
        }

        public final Expression switchOn(BooleanExpression booleanExpression, Object obj, Object... objArr) {
            booleanExpression.getClass();
            obj.getClass();
            objArr.getClass();
            n91 notImplemented = UtilsKt.getNotImplemented();
            Expression exprOrConstant$com_google_firebase_firebase_firestore = toExprOrConstant$com_google_firebase_firebase_firestore(obj);
            Expression[] arrayOfExprOrConstant$com_google_firebase_firebase_firestore = toArrayOfExprOrConstant$com_google_firebase_firebase_firestore(objArr);
            return new FunctionExpression("switch_on", notImplemented, booleanExpression, exprOrConstant$com_google_firebase_firebase_firestore, Arrays.copyOf(arrayOfExprOrConstant$com_google_firebase_firebase_firestore, arrayOfExprOrConstant$com_google_firebase_firebase_firestore.length));
        }

        public final Expression timestampAdd(Expression expression, Expression expression2, Expression expression3) {
            expression.getClass();
            expression2.getClass();
            expression3.getClass();
            return new FunctionExpression("timestamp_add", TimestampKt.getEvaluateTimestampAdd(), expression, expression2, expression3);
        }

        public final Expression timestampDiff(Expression expression, Expression expression2, Expression expression3) {
            expression.getClass();
            expression2.getClass();
            expression3.getClass();
            return new FunctionExpression("timestamp_diff", UtilsKt.getNotImplemented(), expression, expression2, expression3);
        }

        public final Expression timestampExtract(String str, String str2) {
            str.getClass();
            str2.getClass();
            return timestampExtract(field(str), constant(str2));
        }

        public final Expression timestampExtractWithTimezone(Expression expression, Expression expression2, Expression expression3) {
            expression.getClass();
            expression2.getClass();
            expression3.getClass();
            return new FunctionExpression("timestamp_extract", UtilsKt.getNotImplemented(), expression, expression2, expression3);
        }

        public final Expression timestampSubtract(Expression expression, Expression expression2, Expression expression3) {
            expression.getClass();
            expression2.getClass();
            expression3.getClass();
            return new FunctionExpression("timestamp_subtract", TimestampKt.getEvaluateTimestampSub(), expression, expression2, expression3);
        }

        public final Expression timestampToUnixMicros(Expression expression) {
            expression.getClass();
            return new FunctionExpression("timestamp_to_unix_micros", TimestampKt.getEvaluateTimestampToUnixMicros(), expression);
        }

        public final Expression timestampToUnixMillis(Expression expression) {
            expression.getClass();
            return new FunctionExpression("timestamp_to_unix_millis", TimestampKt.getEvaluateTimestampToUnixMillis(), expression);
        }

        public final Expression timestampToUnixSeconds(Expression expression) {
            expression.getClass();
            return new FunctionExpression("timestamp_to_unix_seconds", TimestampKt.getEvaluateTimestampToUnixSeconds(), expression);
        }

        public final Expression timestampTruncate(String str, String str2) {
            str.getClass();
            str2.getClass();
            return new FunctionExpression("timestamp_trunc", UtilsKt.getNotImplemented(), field(str), constant(str2));
        }

        public final Expression timestampTruncateWithTimezone(String str, String str2, String str3) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            return new FunctionExpression("timestamp_trunc", UtilsKt.getNotImplemented(), field(str), constant(str2), constant(str3));
        }

        public final Expression[] toArrayOfExprOrConstant$com_google_firebase_firebase_firestore(Object[] objArr) {
            objArr.getClass();
            ArrayList arrayList = new ArrayList(objArr.length);
            for (Object obj : objArr) {
                arrayList.add(toExprOrConstant$com_google_firebase_firebase_firestore(obj));
            }
            return (Expression[]) arrayList.toArray(new Expression[0]);
        }

        public final Expression toExprOrConstant$com_google_firebase_firebase_firestore(Object obj) {
            Expression pipelineValueExpression;
            if (obj == null) {
                pipelineValueExpression = Expression.NULL;
            } else if (obj instanceof Expression) {
                pipelineValueExpression = (Expression) obj;
            } else if (obj instanceof String) {
                pipelineValueExpression = constant((String) obj);
            } else if (obj instanceof Number) {
                pipelineValueExpression = constant((Number) obj);
            } else if (obj instanceof Date) {
                pipelineValueExpression = constant((Date) obj);
            } else if (obj instanceof gf4) {
                pipelineValueExpression = constant((gf4) obj);
            } else if (obj instanceof Boolean) {
                pipelineValueExpression = constant(((Boolean) obj).booleanValue());
            } else if (obj instanceof GeoPoint) {
                pipelineValueExpression = constant((GeoPoint) obj);
            } else if (obj instanceof Blob) {
                pipelineValueExpression = constant((Blob) obj);
            } else if (obj instanceof DocumentReference) {
                pipelineValueExpression = constant((DocumentReference) obj);
            } else if (obj instanceof byte[]) {
                pipelineValueExpression = constant((byte[]) obj);
            } else if (obj instanceof VectorValue) {
                pipelineValueExpression = constant((VectorValue) obj);
            } else if (obj instanceof Value) {
                pipelineValueExpression = new Constant((Value) obj);
            } else if (obj instanceof Map) {
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    if (!(key instanceof String)) {
                        C0522cg.m1952l("Maps with non-string keys are not supported");
                        return null;
                    }
                    h10.m4392v0(i10.m4763p0(Expression.Companion.constant((String) key), toExprOrConstant$com_google_firebase_firebase_firestore(entry.getValue())), arrayList);
                }
                pipelineValueExpression = map$com_google_firebase_firebase_firestore((Expression[]) arrayList.toArray(new Expression[0]));
            } else if (obj instanceof List) {
                pipelineValueExpression = array((List<? extends Object>) obj);
            } else {
                pipelineValueExpression = obj instanceof Pipeline ? new PipelineValueExpression((Pipeline) obj) : null;
            }
            return pipelineValueExpression == null ? pojoToExprOrConstant(CustomClassMapper.convertToPlainJavaTypes(obj)) : pipelineValueExpression;
        }

        public final Expression toLower(Expression expression) {
            expression.getClass();
            return new FunctionExpression("to_lower", Strings.getEvaluateToLowercase(), expression);
        }

        public final Expression toUpper(Expression expression) {
            expression.getClass();
            return new FunctionExpression("to_upper", Strings.getEvaluateToUppercase(), expression);
        }

        public final Expression trim(Expression expression) {
            expression.getClass();
            return new FunctionExpression("trim", Strings.getEvaluateTrim(), expression);
        }

        public final Expression trimValue(String str, String str2) {
            str.getClass();
            str2.getClass();
            return new FunctionExpression("trim", UtilsKt.getNotImplemented(), str, constant(str2));
        }

        public final Expression trunc(Expression expression) {
            expression.getClass();
            return new FunctionExpression("trunc", UtilsKt.getNotImplemented(), expression);
        }

        public final Expression truncToPrecision(String str, int i) {
            str.getClass();
            return new FunctionExpression("trunc", UtilsKt.getNotImplemented(), str, constant(Integer.valueOf(i)));
        }

        public final Expression type(Expression expression) {
            expression.getClass();
            return new FunctionExpression("type", UtilsKt.getNotImplemented(), expression);
        }

        public final Expression unixMicrosToTimestamp(Expression expression) {
            expression.getClass();
            return new FunctionExpression("unix_micros_to_timestamp", TimestampKt.getEvaluateUnixMicrosToTimestamp(), expression);
        }

        public final Expression unixMillisToTimestamp(Expression expression) {
            expression.getClass();
            return new FunctionExpression("unix_millis_to_timestamp", TimestampKt.getEvaluateUnixMillisToTimestamp(), expression);
        }

        public final Expression unixSecondsToTimestamp(Expression expression) {
            expression.getClass();
            return new FunctionExpression("unix_seconds_to_timestamp", TimestampKt.getEvaluateUnixSecondsToTimestamp(), expression);
        }

        public final Expression variable(String str) {
            str.getClass();
            return new Variable(str);
        }

        public final Expression vector(double[] dArr) {
            dArr.getClass();
            return new Constant(Values.encodeVectorValue(dArr));
        }

        public final Expression vectorLength(Expression expression) {
            expression.getClass();
            return new FunctionExpression("vector_length", VectorKt.getEvaluateVectorLength(), expression);
        }

        public final BooleanExpression xor(BooleanExpression booleanExpression, BooleanExpression... booleanExpressionArr) {
            booleanExpression.getClass();
            booleanExpressionArr.getClass();
            return new BooleanFunctionExpression("xor", LogicalKt.getEvaluateXor(), (Expression) booleanExpression, Arrays.copyOf(booleanExpressionArr, booleanExpressionArr.length));
        }

        private Companion() {
        }

        public final Expression vector(VectorValue vectorValue) {
            vectorValue.getClass();
            return new Constant(Values.encodeValue(vectorValue));
        }

        public final Expression abs(String str) {
            str.getClass();
            return new FunctionExpression("abs", ArithmeticKt.getEvaluateAbs(), str);
        }

        public final Expression arrayFirst(String str) {
            str.getClass();
            return new FunctionExpression("array_first", ArrayKt.getEvaluateArrayFirst(), str);
        }

        public final Expression arrayLast(String str) {
            str.getClass();
            return new FunctionExpression("array_last", ArrayKt.getEvaluateArrayLast(), str);
        }

        public final Expression arrayLength(String str) {
            str.getClass();
            return new FunctionExpression("array_length", ArrayKt.getEvaluateArrayLength(), str);
        }

        public final Expression arrayMaximum(String str) {
            str.getClass();
            return new FunctionExpression("maximum", ArrayKt.getEvaluateArrayMaximum(), str);
        }

        public final Expression arrayMinimum(String str) {
            str.getClass();
            return new FunctionExpression("minimum", ArrayKt.getEvaluateArrayMinimum(), str);
        }

        public final Expression arrayReverse(String str) {
            str.getClass();
            return new FunctionExpression("array_reverse", ArrayKt.getEvaluateArrayReverse(), str);
        }

        public final Expression arraySum(String str) {
            str.getClass();
            return new FunctionExpression("sum", UtilsKt.getNotImplemented(), str);
        }

        public final Expression bitNot(String str) {
            str.getClass();
            return new FunctionExpression("bit_not", UtilsKt.getNotImplemented(), str);
        }

        public final Expression byteLength(String str) {
            str.getClass();
            return new FunctionExpression("byte_length", Strings.getEvaluateByteLength(), str);
        }

        public final Expression ceil(String str) {
            str.getClass();
            return new FunctionExpression("ceil", ArithmeticKt.getEvaluateCeil(), str);
        }

        public final Expression charLength(String str) {
            str.getClass();
            return new FunctionExpression("char_length", Strings.getEvaluateCharLength(), str);
        }

        public final Expression collectionId(String str) {
            str.getClass();
            return collectionId(field(str));
        }

        public final Expression constant(Number number) {
            number.getClass();
            return new Constant(Values.encodeValue(number));
        }

        public final Expression documentId(String str) {
            str.getClass();
            return documentId(constant(str));
        }

        public final BooleanExpression exists(String str) {
            str.getClass();
            return new BooleanFunctionExpression("exists", DebugKt.getEvaluateExists(), str);
        }

        public final Expression exp(String str) {
            str.getClass();
            return new FunctionExpression("exp", ArithmeticKt.getEvaluateExp(), str);
        }

        public final Expression floor(String str) {
            str.getClass();
            return new FunctionExpression("floor", ArithmeticKt.getEvaluateFloor(), str);
        }

        public final BooleanExpression isAbsent(String str) {
            str.getClass();
            return new BooleanFunctionExpression("is_absent", DebugKt.getEvaluateIsAbsent(), str);
        }

        public final Expression length(String str) {
            str.getClass();
            return new FunctionExpression(SessionDescription.ATTR_LENGTH, GenericsKt.getEvaluateLength(), str);
        }

        /* JADX INFO: renamed from: ln */
        public final Expression m2456ln(String str) {
            str.getClass();
            return new FunctionExpression("ln", ArithmeticKt.getEvaluateLn(), str);
        }

        public final Expression log10(String str) {
            str.getClass();
            return new FunctionExpression("log10", ArithmeticKt.getEvaluateLog10(), str);
        }

        public final Expression parent(String str) {
            str.getClass();
            return parent(constant(str));
        }

        public final Expression reverse(String str) {
            str.getClass();
            return new FunctionExpression("reverse", Strings.getEvaluateReverse(), str);
        }

        public final Expression round(String str) {
            str.getClass();
            return new FunctionExpression("round", ArithmeticKt.getEvaluateRound(), str);
        }

        public final Expression sqrt(String str) {
            str.getClass();
            return new FunctionExpression("sqrt", ArithmeticKt.getEvaluateSqrt(), str);
        }

        public final Expression stringReverse(String str) {
            str.getClass();
            return new FunctionExpression("string_reverse", Strings.getEvaluateStringReverse(), str);
        }

        public final Expression timestampToUnixMicros(String str) {
            str.getClass();
            return new FunctionExpression("timestamp_to_unix_micros", TimestampKt.getEvaluateTimestampToUnixMicros(), str);
        }

        public final Expression timestampToUnixMillis(String str) {
            str.getClass();
            return new FunctionExpression("timestamp_to_unix_millis", TimestampKt.getEvaluateTimestampToUnixMillis(), str);
        }

        public final Expression timestampToUnixSeconds(String str) {
            str.getClass();
            return new FunctionExpression("timestamp_to_unix_seconds", TimestampKt.getEvaluateTimestampToUnixSeconds(), str);
        }

        public final Expression toLower(String str) {
            str.getClass();
            return new FunctionExpression("to_lower", Strings.getEvaluateToLowercase(), str);
        }

        public final Expression toUpper(String str) {
            str.getClass();
            return new FunctionExpression("to_upper", Strings.getEvaluateToUppercase(), str);
        }

        public final Expression trim(String str) {
            str.getClass();
            return new FunctionExpression("trim", Strings.getEvaluateTrim(), str);
        }

        public final Expression trunc(String str) {
            str.getClass();
            return new FunctionExpression("trunc", UtilsKt.getNotImplemented(), str);
        }

        public final Expression type(String str) {
            str.getClass();
            return new FunctionExpression("type", UtilsKt.getNotImplemented(), str);
        }

        public final Expression unixMicrosToTimestamp(String str) {
            str.getClass();
            return new FunctionExpression("unix_micros_to_timestamp", TimestampKt.getEvaluateUnixMicrosToTimestamp(), str);
        }

        public final Expression unixMillisToTimestamp(String str) {
            str.getClass();
            return new FunctionExpression("unix_millis_to_timestamp", TimestampKt.getEvaluateUnixMillisToTimestamp(), str);
        }

        public final Expression unixSecondsToTimestamp(String str) {
            str.getClass();
            return new FunctionExpression("unix_seconds_to_timestamp", TimestampKt.getEvaluateUnixSecondsToTimestamp(), str);
        }

        public final Expression vectorLength(String str) {
            str.getClass();
            return new FunctionExpression("vector_length", VectorKt.getEvaluateVectorLength(), str);
        }

        public final Expression constant(Date date) {
            date.getClass();
            return new Constant(Values.encodeValue(date));
        }

        public final Expression documentId(DocumentReference documentReference) {
            documentReference.getClass();
            return documentId(constant(documentReference));
        }

        public final Expression parent(DocumentReference documentReference) {
            documentReference.getClass();
            return parent(constant(documentReference));
        }

        public final Expression constant(gf4 gf4Var) {
            gf4Var.getClass();
            return new Constant(Values.encodeValue(gf4Var));
        }

        public final Expression constant(String str) {
            str.getClass();
            return new Constant(Values.encodeValue(str));
        }

        public final Expression constant(GeoPoint geoPoint) {
            geoPoint.getClass();
            return new Constant(Values.encodeValue(geoPoint));
        }

        public final Expression ltrim(Expression expression) {
            expression.getClass();
            return new FunctionExpression("ltrim", UtilsKt.getNotImplemented(), expression);
        }

        public final Expression mapEntries(Expression expression) {
            expression.getClass();
            return new FunctionExpression("map_entries", UtilsKt.getNotImplemented(), expression);
        }

        public final Expression mapKeys(Expression expression) {
            expression.getClass();
            return new FunctionExpression("map_keys", UtilsKt.getNotImplemented(), expression);
        }

        public final Expression mapValues(Expression expression) {
            expression.getClass();
            return new FunctionExpression("map_values", UtilsKt.getNotImplemented(), expression);
        }

        public final Expression rtrim(Expression expression) {
            expression.getClass();
            return new FunctionExpression("rtrim", UtilsKt.getNotImplemented(), expression);
        }

        public final Expression timestampExtract(Expression expression, String str) {
            expression.getClass();
            str.getClass();
            return timestampExtract(expression, constant(str));
        }

        public final Expression constant(byte[] bArr) {
            bArr.getClass();
            return new Constant(Values.encodeValue(bArr));
        }

        public final Expression timestampExtract(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return timestampExtract(field(str), expression);
        }

        public final Expression constant(Blob blob) {
            blob.getClass();
            return new Constant(Values.encodeValue(blob));
        }

        public final Expression timestampExtract(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("timestamp_extract", UtilsKt.getNotImplemented(), expression, expression2);
        }

        public final Expression add(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("add", ArithmeticKt.getEvaluateAdd(), expression, expression2);
        }

        public final BooleanExpression arrayContains(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new BooleanFunctionExpression("array_contains", ArrayKt.getEvaluateArrayContains(), expression, expression2);
        }

        public final Expression constant(DocumentReference documentReference) {
            documentReference.getClass();
            return new Constant(Values.encodeValue(documentReference));
        }

        public final Expression divide(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("divide", ArithmeticKt.getEvaluateDivide(), expression, expression2);
        }

        public final BooleanExpression endsWith(Expression expression, String str) {
            expression.getClass();
            str.getClass();
            return new BooleanFunctionExpression("ends_with", Strings.getEvaluateEndsWith(), expression, str);
        }

        public final BooleanExpression equal(Expression expression, Object obj) {
            expression.getClass();
            obj.getClass();
            return new BooleanFunctionExpression("equal", ComparisonKt.getEvaluateEq(), expression, obj);
        }

        public final BooleanExpression equalAny(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new BooleanFunctionExpression("equal_any", ArrayKt.getEvaluateEqAny(), expression, expression2);
        }

        public final Expression geoDistance(String str, GeoPoint geoPoint) {
            str.getClass();
            geoPoint.getClass();
            return geoDistance(field(str), geoPoint);
        }

        public final Expression getField(String str, String str2) {
            str.getClass();
            str2.getClass();
            return new FunctionExpression("get_field", UtilsKt.getNotImplemented(), str, str2);
        }

        public final BooleanExpression greaterThan(Expression expression, Object obj) {
            expression.getClass();
            obj.getClass();
            return new BooleanFunctionExpression("greater_than", ComparisonKt.getEvaluateGt(), expression, obj);
        }

        public final BooleanExpression greaterThanOrEqual(Expression expression, Object obj) {
            expression.getClass();
            obj.getClass();
            return new BooleanFunctionExpression("greater_than_or_equal", ComparisonKt.getEvaluateGte(), expression, obj);
        }

        public final Expression ifAbsent(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("if_absent", UtilsKt.getNotImplemented(), expression, expression2);
        }

        public final BooleanExpression ifError(BooleanExpression booleanExpression, BooleanExpression booleanExpression2) {
            booleanExpression.getClass();
            booleanExpression2.getClass();
            return new BooleanFunctionExpression("if_error", UtilsKt.getNotImplemented(), (Expression) booleanExpression, (Expression) booleanExpression2);
        }

        public final Expression ifNull(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("if_null", UtilsKt.getNotImplemented(), expression, expression2);
        }

        public final BooleanExpression lessThan(Expression expression, Object obj) {
            expression.getClass();
            obj.getClass();
            return new BooleanFunctionExpression("less_than", ComparisonKt.getEvaluateLt(), expression, obj);
        }

        public final BooleanExpression lessThanOrEqual(Expression expression, Object obj) {
            expression.getClass();
            obj.getClass();
            return new BooleanFunctionExpression("less_than_or_equal", ComparisonKt.getEvaluateLte(), expression, obj);
        }

        public final BooleanExpression like(Expression expression, String str) {
            expression.getClass();
            str.getClass();
            return new BooleanFunctionExpression("like", Strings.getEvaluateLike(), expression, str);
        }

        public final Expression mapGet(String str, String str2) {
            str.getClass();
            str2.getClass();
            return new FunctionExpression("map_get", MapsKt.getEvaluateMapGet(), str, str2);
        }

        public final Expression mapRemove(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("map_remove", UtilsKt.getNotImplemented(), expression, expression2);
        }

        public final Expression mod(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("mod", ArithmeticKt.getEvaluateMod(), expression, expression2);
        }

        public final Expression multiply(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("multiply", ArithmeticKt.getEvaluateMultiply(), expression, expression2);
        }

        public final BooleanExpression notEqual(Expression expression, Object obj) {
            expression.getClass();
            obj.getClass();
            return new BooleanFunctionExpression("not_equal", ComparisonKt.getEvaluateNeq(), expression, obj);
        }

        public final BooleanExpression notEqualAny(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new BooleanFunctionExpression("not_equal_any", ArrayKt.getEvaluateNotEqAny(), expression, expression2);
        }

        public final BooleanExpression regexContains(Expression expression, String str) {
            expression.getClass();
            str.getClass();
            return new BooleanFunctionExpression("regex_contains", Strings.getEvaluateRegexContains(), expression, str);
        }

        public final Expression regexFind(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("regex_find", Strings.getEvaluateRegexFind(), expression, expression2);
        }

        public final Expression regexFindAll(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("regex_find_all", Strings.getEvaluateRegexFindAll(), expression, expression2);
        }

        public final BooleanExpression regexMatch(Expression expression, String str) {
            expression.getClass();
            str.getClass();
            return new BooleanFunctionExpression("regex_match", Strings.getEvaluateRegexMatch(), expression, str);
        }

        public final BooleanExpression startsWith(Expression expression, String str) {
            expression.getClass();
            str.getClass();
            return new BooleanFunctionExpression("starts_with", Strings.getEvaluateStartsWith(), expression, str);
        }

        public final BooleanExpression stringContains(Expression expression, String str) {
            expression.getClass();
            str.getClass();
            return new BooleanFunctionExpression("string_contains", Strings.getEvaluateStrContains(), expression, str);
        }

        public final Expression subtract(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("subtract", ArithmeticKt.getEvaluateSubtract(), expression, expression2);
        }

        public final Expression add(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("add", ArithmeticKt.getEvaluateAdd(), str, expression);
        }

        public final BooleanExpression arrayContains(Expression expression, Object obj) {
            expression.getClass();
            obj.getClass();
            return new BooleanFunctionExpression("array_contains", ArrayKt.getEvaluateArrayContains(), expression, obj);
        }

        public final Expression arrayIndexOfAll(Expression expression, Object obj) {
            expression.getClass();
            return new FunctionExpression("array_index_of_all", ArrayKt.getEvaluateArrayIndexOfAll(), expression, toExprOrConstant$com_google_firebase_firebase_firestore(obj));
        }

        public final Expression bitLeftShift(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("bit_left_shift", UtilsKt.getNotImplemented(), expression, expression2);
        }

        public final Expression bitRightShift(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("bit_right_shift", UtilsKt.getNotImplemented(), expression, expression2);
        }

        public final Expression constant(VectorValue vectorValue) {
            vectorValue.getClass();
            return new Constant(Values.encodeValue(vectorValue));
        }

        public final Expression divide(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("divide", ArithmeticKt.getEvaluateDivide(), str, expression);
        }

        public final BooleanExpression endsWith(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new BooleanFunctionExpression("ends_with", Strings.getEvaluateEndsWith(), expression, expression2);
        }

        public final BooleanExpression equal(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new BooleanFunctionExpression("equal", ComparisonKt.getEvaluateEq(), expression, expression2);
        }

        public final BooleanExpression equalAny(String str, List<? extends Object> list) {
            str.getClass();
            list.getClass();
            return equalAny(str, array(list));
        }

        public final Expression getField(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("get_field", UtilsKt.getNotImplemented(), expression, expression2);
        }

        public final BooleanExpression greaterThan(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new BooleanFunctionExpression("greater_than", ComparisonKt.getEvaluateGt(), expression, expression2);
        }

        public final BooleanExpression greaterThanOrEqual(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new BooleanFunctionExpression("greater_than_or_equal", ComparisonKt.getEvaluateGte(), expression, expression2);
        }

        public final Expression ifAbsent(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("if_absent", UtilsKt.getNotImplemented(), str, expression);
        }

        public final Expression ifError(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("if_error", UtilsKt.getNotImplemented(), expression, expression2);
        }

        public final Expression ifNull(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("if_null", UtilsKt.getNotImplemented(), str, expression);
        }

        public final BooleanExpression lessThan(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new BooleanFunctionExpression("less_than", ComparisonKt.getEvaluateLt(), expression, expression2);
        }

        public final BooleanExpression lessThanOrEqual(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new BooleanFunctionExpression("less_than_or_equal", ComparisonKt.getEvaluateLte(), expression, expression2);
        }

        public final BooleanExpression like(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new BooleanFunctionExpression("like", Strings.getEvaluateLike(), expression, expression2);
        }

        public final Expression logicalMaximum(String str, Object... objArr) {
            str.getClass();
            objArr.getClass();
            return new FunctionExpression("maximum", LogicalKt.getEvaluateLogicalMaximum(), str, Arrays.copyOf(objArr, objArr.length));
        }

        public final Expression logicalMinimum(String str, Object... objArr) {
            str.getClass();
            objArr.getClass();
            return new FunctionExpression("minimum", LogicalKt.getEvaluateLogicalMinimum(), str, Arrays.copyOf(objArr, objArr.length));
        }

        public final Expression mapGet(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("map_get", MapsKt.getEvaluateMapGet(), expression, expression2);
        }

        public final Expression mapRemove(Expression expression, String str) {
            expression.getClass();
            str.getClass();
            return new FunctionExpression("map_remove", UtilsKt.getNotImplemented(), expression, str);
        }

        public final Expression mod(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("mod", ArithmeticKt.getEvaluateMod(), str, expression);
        }

        public final Expression multiply(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("multiply", ArithmeticKt.getEvaluateMultiply(), str, expression);
        }

        public final BooleanExpression notEqual(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new BooleanFunctionExpression("not_equal", ComparisonKt.getEvaluateNeq(), expression, expression2);
        }

        public final BooleanExpression notEqualAny(String str, List<? extends Object> list) {
            str.getClass();
            list.getClass();
            return notEqualAny(str, array(list));
        }

        public final BooleanExpression regexContains(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new BooleanFunctionExpression("regex_contains", Strings.getEvaluateRegexContains(), expression, expression2);
        }

        public final Expression regexFind(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("regex_find", Strings.getEvaluateRegexFind(), str, expression);
        }

        public final Expression regexFindAll(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("regex_find_all", Strings.getEvaluateRegexFindAll(), str, expression);
        }

        public final BooleanExpression regexMatch(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new BooleanFunctionExpression("regex_match", Strings.getEvaluateRegexMatch(), expression, expression2);
        }

        public final BooleanExpression startsWith(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new BooleanFunctionExpression("starts_with", Strings.getEvaluateStartsWith(), expression, expression2);
        }

        public final Expression stringConcat(Expression expression, Object... objArr) {
            expression.getClass();
            objArr.getClass();
            return new FunctionExpression("string_concat", Strings.getEvaluateStrConcat(), expression, Arrays.copyOf(objArr, objArr.length));
        }

        public final BooleanExpression stringContains(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new BooleanFunctionExpression("string_contains", Strings.getEvaluateStrContains(), expression, expression2);
        }

        public final Expression subtract(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("subtract", ArithmeticKt.getEvaluateSubtract(), str, expression);
        }

        public final Expression add(String str, Number number) {
            str.getClass();
            number.getClass();
            return new FunctionExpression("add", ArithmeticKt.getEvaluateAdd(), str, number);
        }

        public final BooleanExpression arrayContains(String str, Object obj) {
            str.getClass();
            obj.getClass();
            return new BooleanFunctionExpression("array_contains", ArrayKt.getEvaluateArrayContains(), str, obj);
        }

        public final Expression bitLeftShift(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("bit_left_shift", UtilsKt.getNotImplemented(), str, expression);
        }

        public final Expression bitRightShift(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("bit_right_shift", UtilsKt.getNotImplemented(), str, expression);
        }

        public final Expression divide(String str, Number number) {
            str.getClass();
            number.getClass();
            return new FunctionExpression("divide", ArithmeticKt.getEvaluateDivide(), str, number);
        }

        public final BooleanExpression endsWith(String str, String str2) {
            str.getClass();
            str2.getClass();
            return new BooleanFunctionExpression("ends_with", Strings.getEvaluateEndsWith(), str, str2);
        }

        public final BooleanExpression equal(String str, Object obj) {
            str.getClass();
            obj.getClass();
            return new BooleanFunctionExpression("equal", ComparisonKt.getEvaluateEq(), str, obj);
        }

        public final BooleanExpression equalAny(Expression expression, List<? extends Object> list) {
            expression.getClass();
            list.getClass();
            return equalAny(expression, array(list));
        }

        public final Expression getField(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("get_field", UtilsKt.getNotImplemented(), str, expression);
        }

        public final BooleanExpression greaterThan(String str, Object obj) {
            str.getClass();
            obj.getClass();
            return new BooleanFunctionExpression("greater_than", ComparisonKt.getEvaluateGt(), str, obj);
        }

        public final BooleanExpression greaterThanOrEqual(String str, Object obj) {
            str.getClass();
            obj.getClass();
            return new BooleanFunctionExpression("greater_than_or_equal", ComparisonKt.getEvaluateGte(), str, obj);
        }

        public final Expression ifAbsent(String str, Object obj) {
            str.getClass();
            obj.getClass();
            return new FunctionExpression("if_absent", UtilsKt.getNotImplemented(), str, obj);
        }

        public final Expression ifNull(String str, Object obj) {
            str.getClass();
            obj.getClass();
            return new FunctionExpression("if_null", UtilsKt.getNotImplemented(), str, obj);
        }

        public final BooleanExpression lessThan(String str, Object obj) {
            str.getClass();
            obj.getClass();
            return new BooleanFunctionExpression("less_than", ComparisonKt.getEvaluateLt(), str, obj);
        }

        public final BooleanExpression lessThanOrEqual(String str, Object obj) {
            str.getClass();
            obj.getClass();
            return new BooleanFunctionExpression("less_than_or_equal", ComparisonKt.getEvaluateLte(), str, obj);
        }

        public final BooleanExpression like(String str, String str2) {
            str.getClass();
            str2.getClass();
            return new BooleanFunctionExpression("like", Strings.getEvaluateLike(), str, str2);
        }

        public final Expression mapGet(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("map_get", MapsKt.getEvaluateMapGet(), str, expression);
        }

        public final Expression mapRemove(String str, String str2) {
            str.getClass();
            str2.getClass();
            return new FunctionExpression("map_remove", UtilsKt.getNotImplemented(), str, str2);
        }

        public final Expression mod(String str, Number number) {
            str.getClass();
            number.getClass();
            return new FunctionExpression("mod", ArithmeticKt.getEvaluateMod(), str, number);
        }

        public final Expression multiply(String str, Number number) {
            str.getClass();
            number.getClass();
            return new FunctionExpression("multiply", ArithmeticKt.getEvaluateMultiply(), str, number);
        }

        public final BooleanExpression notEqual(String str, Object obj) {
            str.getClass();
            obj.getClass();
            return new BooleanFunctionExpression("not_equal", ComparisonKt.getEvaluateNeq(), str, obj);
        }

        public final BooleanExpression notEqualAny(Expression expression, List<? extends Object> list) {
            expression.getClass();
            list.getClass();
            return notEqualAny(expression, array(list));
        }

        public final BooleanExpression regexContains(String str, String str2) {
            str.getClass();
            str2.getClass();
            return new BooleanFunctionExpression("regex_contains", Strings.getEvaluateRegexContains(), str, str2);
        }

        public final Expression regexFind(String str, String str2) {
            str.getClass();
            str2.getClass();
            return new FunctionExpression("regex_find", Strings.getEvaluateRegexFind(), str, str2);
        }

        public final Expression regexFindAll(String str, String str2) {
            str.getClass();
            str2.getClass();
            return new FunctionExpression("regex_find_all", Strings.getEvaluateRegexFindAll(), str, str2);
        }

        public final BooleanExpression regexMatch(String str, String str2) {
            str.getClass();
            str2.getClass();
            return new BooleanFunctionExpression("regex_match", Strings.getEvaluateRegexMatch(), str, str2);
        }

        public final BooleanExpression startsWith(String str, String str2) {
            str.getClass();
            str2.getClass();
            return new BooleanFunctionExpression("starts_with", Strings.getEvaluateStartsWith(), str, str2);
        }

        public final Expression stringConcat(String str, Expression... expressionArr) {
            str.getClass();
            expressionArr.getClass();
            return new FunctionExpression("string_concat", Strings.getEvaluateStrConcat(), str, Arrays.copyOf(expressionArr, expressionArr.length));
        }

        public final BooleanExpression stringContains(String str, String str2) {
            str.getClass();
            str2.getClass();
            return new BooleanFunctionExpression("string_contains", Strings.getEvaluateStrContains(), str, str2);
        }

        public final Expression subtract(String str, Number number) {
            str.getClass();
            number.getClass();
            return new FunctionExpression("subtract", ArithmeticKt.getEvaluateSubtract(), str, number);
        }

        public final Expression bitLeftShift(String str, int i) {
            str.getClass();
            return new FunctionExpression("bit_left_shift", UtilsKt.getNotImplemented(), str, Integer.valueOf(i));
        }

        public final Expression bitRightShift(String str, int i) {
            str.getClass();
            return new FunctionExpression("bit_right_shift", UtilsKt.getNotImplemented(), str, Integer.valueOf(i));
        }

        public final Expression stringConcat(String str, Object... objArr) {
            str.getClass();
            objArr.getClass();
            return new FunctionExpression("string_concat", Strings.getEvaluateStrConcat(), str, Arrays.copyOf(objArr, objArr.length));
        }

        public final BooleanExpression arrayContainsAll(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new BooleanFunctionExpression("array_contains_all", ArrayKt.getEvaluateArrayContainsAll(), expression, expression2);
        }

        public final BooleanExpression arrayContainsAny(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new BooleanFunctionExpression("array_contains_any", ArrayKt.getEvaluateArrayContainsAny(), expression, expression2);
        }

        public final Expression bitAnd(Expression expression, byte[] bArr) {
            expression.getClass();
            bArr.getClass();
            return new FunctionExpression("bit_and", UtilsKt.getNotImplemented(), expression, constant(bArr));
        }

        public final Expression bitOr(Expression expression, byte[] bArr) {
            expression.getClass();
            bArr.getClass();
            return new FunctionExpression("bit_or", UtilsKt.getNotImplemented(), expression, constant(bArr));
        }

        public final Expression bitXor(Expression expression, byte[] bArr) {
            expression.getClass();
            bArr.getClass();
            return new FunctionExpression("bit_xor", UtilsKt.getNotImplemented(), expression, constant(bArr));
        }

        public final Expression cosineDistance(Expression expression, double[] dArr) {
            expression.getClass();
            dArr.getClass();
            return new FunctionExpression("cosine_distance", VectorKt.getEvaluateCosineDistance(), expression, vector(dArr));
        }

        public final Expression dotProduct(Expression expression, double[] dArr) {
            expression.getClass();
            dArr.getClass();
            return new FunctionExpression("dot_product", VectorKt.getEvaluateDotProductDistance(), expression, vector(dArr));
        }

        public final Expression euclideanDistance(Expression expression, double[] dArr) {
            expression.getClass();
            dArr.getClass();
            return new FunctionExpression("euclidean_distance", VectorKt.getEvaluateEuclideanDistance(), expression, vector(dArr));
        }

        public final BooleanExpression isType(Expression expression, String str) {
            expression.getClass();
            str.getClass();
            return new BooleanFunctionExpression("is_type", UtilsKt.getNotImplemented(), expression, constant(str));
        }

        public final Expression join(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("join", ArrayKt.getEvaluateJoin(), expression, expression2);
        }

        public final Expression log(Expression expression, Number number) {
            expression.getClass();
            number.getClass();
            return new FunctionExpression("log", ArithmeticKt.getEvaluateLog(), expression, constant(number));
        }

        public final Expression ltrimValue(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("ltrim", UtilsKt.getNotImplemented(), expression, expression2);
        }

        public final Expression pow(Expression expression, Number number) {
            expression.getClass();
            number.getClass();
            return new FunctionExpression("pow", ArithmeticKt.getEvaluatePow(), expression, constant(number));
        }

        public final Expression rtrimValue(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("rtrim", UtilsKt.getNotImplemented(), expression, expression2);
        }

        public final Expression split(Expression expression, String str) {
            expression.getClass();
            str.getClass();
            return new FunctionExpression("split", UtilsKt.getNotImplemented(), expression, constant(str));
        }

        public final Expression stringIndexOf(Expression expression, String str) {
            expression.getClass();
            str.getClass();
            return new FunctionExpression("string_index_of", UtilsKt.getNotImplemented(), expression, constant(str));
        }

        public final Expression timestampTruncate(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("timestamp_trunc", UtilsKt.getNotImplemented(), expression, expression2);
        }

        public final Expression trimValue(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("trim", UtilsKt.getNotImplemented(), expression, expression2);
        }

        public final Expression arrayFirstN(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("array_first_n", ArrayKt.getEvaluateArrayFirstN(), expression, expression2);
        }

        public final Expression arrayGet(Expression expression, int i) {
            expression.getClass();
            return new FunctionExpression("array_get", ArrayKt.getEvaluateArrayGet(), expression, constant(Integer.valueOf(i)));
        }

        public final Expression arrayLastN(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("array_last_n", ArrayKt.getEvaluateArrayLastN(), expression, expression2);
        }

        public final Expression arrayMaximumN(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("maximum_n", ArrayKt.getEvaluateArrayMaximumN(), expression, expression2);
        }

        public final Expression arrayMinimumN(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("minimum_n", ArrayKt.getEvaluateArrayMinimumN(), expression, expression2);
        }

        public final Expression arraySliceToEnd(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("array_slice", UtilsKt.getNotImplemented(), expression, toExprOrConstant$com_google_firebase_firebase_firestore(expression2));
        }

        public final Expression bitAnd(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("bit_and", UtilsKt.getNotImplemented(), str, expression);
        }

        public final Expression bitOr(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("bit_or", UtilsKt.getNotImplemented(), str, expression);
        }

        public final Expression bitXor(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("bit_xor", UtilsKt.getNotImplemented(), str, expression);
        }

        public final Expression conditional(BooleanExpression booleanExpression, Object obj, Object obj2) {
            booleanExpression.getClass();
            obj.getClass();
            obj2.getClass();
            return new FunctionExpression("conditional", LogicalKt.getEvaluateCond(), booleanExpression, obj, obj2);
        }

        public final Expression cosineDistance(Expression expression, VectorValue vectorValue) {
            expression.getClass();
            vectorValue.getClass();
            return new FunctionExpression("cosine_distance", VectorKt.getEvaluateCosineDistance(), expression, vectorValue);
        }

        public final Expression dotProduct(Expression expression, VectorValue vectorValue) {
            expression.getClass();
            vectorValue.getClass();
            return new FunctionExpression("dot_product", VectorKt.getEvaluateDotProductDistance(), expression, vectorValue);
        }

        public final Expression euclideanDistance(Expression expression, VectorValue vectorValue) {
            expression.getClass();
            vectorValue.getClass();
            return new FunctionExpression("euclidean_distance", VectorKt.getEvaluateEuclideanDistance(), expression, vectorValue);
        }

        public final Expression join(Expression expression, String str) {
            expression.getClass();
            str.getClass();
            return new FunctionExpression("join", ArrayKt.getEvaluateJoin(), expression, constant(str));
        }

        public final Expression log(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("log", ArithmeticKt.getEvaluateLog(), expression, expression2);
        }

        public final Expression ltrimValue(Expression expression, String str) {
            expression.getClass();
            str.getClass();
            return new FunctionExpression("ltrim", UtilsKt.getNotImplemented(), expression, constant(str));
        }

        public final Expression pow(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("pow", ArithmeticKt.getEvaluatePow(), expression, expression2);
        }

        public final Expression roundToPrecision(Expression expression, int i) {
            expression.getClass();
            return new FunctionExpression("round", ArithmeticKt.getEvaluateRoundToPrecision(), expression, constant(Integer.valueOf(i)));
        }

        public final Expression rtrimValue(Expression expression, String str) {
            expression.getClass();
            str.getClass();
            return new FunctionExpression("rtrim", UtilsKt.getNotImplemented(), expression, constant(str));
        }

        public final Expression split(Expression expression, Blob blob) {
            expression.getClass();
            blob.getClass();
            return new FunctionExpression("split", UtilsKt.getNotImplemented(), expression, constant(blob));
        }

        public final Expression stringIndexOf(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("string_index_of", UtilsKt.getNotImplemented(), field(str), expression);
        }

        public final Expression stringRepeat(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("string_repeat", UtilsKt.getNotImplemented(), expression, expression2);
        }

        public final Expression substring(String str, int i, int i2) {
            str.getClass();
            return new FunctionExpression("substring", Strings.getEvaluateSubstring(), str, Integer.valueOf(i), Integer.valueOf(i2));
        }

        public final Expression timestampAdd(Expression expression, String str, long j) {
            expression.getClass();
            str.getClass();
            return new FunctionExpression("timestamp_add", TimestampKt.getEvaluateTimestampAdd(), expression, str, Long.valueOf(j));
        }

        public final Expression timestampDiff(Expression expression, Expression expression2, String str) {
            expression.getClass();
            expression2.getClass();
            str.getClass();
            return timestampDiff(expression, expression2, constant(str));
        }

        public final Expression timestampExtractWithTimezone(Expression expression, Expression expression2, String str) {
            expression.getClass();
            expression2.getClass();
            str.getClass();
            return timestampExtractWithTimezone(expression, expression2, constant(str));
        }

        public final Expression timestampSubtract(Expression expression, String str, long j) {
            expression.getClass();
            str.getClass();
            return new FunctionExpression("timestamp_subtract", TimestampKt.getEvaluateTimestampSub(), expression, str, Long.valueOf(j));
        }

        public final Expression timestampTruncate(Expression expression, String str) {
            expression.getClass();
            str.getClass();
            return new FunctionExpression("timestamp_trunc", UtilsKt.getNotImplemented(), expression, constant(str));
        }

        public final Expression truncToPrecision(Expression expression, int i) {
            expression.getClass();
            return new FunctionExpression("trunc", UtilsKt.getNotImplemented(), expression, constant(Integer.valueOf(i)));
        }

        public final Expression arrayFirstN(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("array_first_n", ArrayKt.getEvaluateArrayFirstN(), str, expression);
        }

        public final Expression arrayGet(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("array_get", ArrayKt.getEvaluateArrayGet(), str, expression);
        }

        public final Expression arrayLastN(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("array_last_n", ArrayKt.getEvaluateArrayLastN(), str, expression);
        }

        public final Expression arrayMaximumN(Expression expression, int i) {
            expression.getClass();
            return new FunctionExpression("maximum_n", ArrayKt.getEvaluateArrayMaximumN(), expression, constant(Integer.valueOf(i)));
        }

        public final Expression arrayMinimumN(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("minimum_n", ArrayKt.getEvaluateArrayMinimumN(), str, expression);
        }

        public final Expression arraySliceToEnd(Expression expression, int i) {
            expression.getClass();
            return new FunctionExpression("array_slice", UtilsKt.getNotImplemented(), expression, toExprOrConstant$com_google_firebase_firebase_firestore(Integer.valueOf(i)));
        }

        public final Expression bitAnd(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("bit_and", UtilsKt.getNotImplemented(), expression, expression2);
        }

        public final Expression bitOr(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("bit_or", UtilsKt.getNotImplemented(), expression, expression2);
        }

        public final Expression bitXor(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("bit_xor", UtilsKt.getNotImplemented(), expression, expression2);
        }

        public final Expression cosineDistance(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("cosine_distance", VectorKt.getEvaluateCosineDistance(), str, expression);
        }

        public final Expression dotProduct(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("dot_product", VectorKt.getEvaluateDotProductDistance(), str, expression);
        }

        public final Expression euclideanDistance(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("euclidean_distance", VectorKt.getEvaluateEuclideanDistance(), str, expression);
        }

        public final Expression join(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("join", ArrayKt.getEvaluateJoin(), str, expression);
        }

        public final Expression log(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("log", ArithmeticKt.getEvaluateLog(), str, expression);
        }

        public final Expression ltrimValue(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("ltrim", UtilsKt.getNotImplemented(), field(str), expression);
        }

        public final Expression pow(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("pow", ArithmeticKt.getEvaluatePow(), str, expression);
        }

        public final Expression roundToPrecision(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("round", ArithmeticKt.getEvaluateRoundToPrecision(), expression, expression2);
        }

        public final Expression rtrimValue(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("rtrim", UtilsKt.getNotImplemented(), field(str), expression);
        }

        public final Expression split(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("split", UtilsKt.getNotImplemented(), str, expression);
        }

        public final Expression stringIndexOf(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("string_index_of", UtilsKt.getNotImplemented(), expression, expression2);
        }

        public final Expression stringRepeat(Expression expression, int i) {
            expression.getClass();
            return new FunctionExpression("string_repeat", UtilsKt.getNotImplemented(), expression, constant(Integer.valueOf(i)));
        }

        public final Expression timestampAdd(String str, Expression expression, Expression expression2) {
            str.getClass();
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("timestamp_add", TimestampKt.getEvaluateTimestampAdd(), str, expression, expression2);
        }

        public final Expression timestampDiff(String str, String str2, String str3) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            return timestampDiff(field(str), field(str2), constant(str3));
        }

        public final Expression timestampExtractWithTimezone(Expression expression, String str, String str2) {
            expression.getClass();
            str.getClass();
            str2.getClass();
            return timestampExtractWithTimezone(expression, constant(str), constant(str2));
        }

        public final Expression timestampSubtract(String str, Expression expression, Expression expression2) {
            str.getClass();
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("timestamp_subtract", TimestampKt.getEvaluateTimestampSub(), str, expression, expression2);
        }

        public final Expression timestampTruncate(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("timestamp_trunc", UtilsKt.getNotImplemented(), field(str), expression);
        }

        public final Expression truncToPrecision(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("trunc", UtilsKt.getNotImplemented(), expression, expression2);
        }

        public final Expression arrayFirstN(Expression expression, int i) {
            expression.getClass();
            return new FunctionExpression("array_first_n", ArrayKt.getEvaluateArrayFirstN(), expression, constant(Integer.valueOf(i)));
        }

        public final Expression arrayGet(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("array_get", ArrayKt.getEvaluateArrayGet(), expression, expression2);
        }

        public final Expression arrayLastN(Expression expression, int i) {
            expression.getClass();
            return new FunctionExpression("array_last_n", ArrayKt.getEvaluateArrayLastN(), expression, constant(Integer.valueOf(i)));
        }

        public final Expression arrayMaximumN(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("maximum_n", ArrayKt.getEvaluateArrayMaximumN(), str, expression);
        }

        public final Expression arrayMinimumN(Expression expression, int i) {
            expression.getClass();
            return new FunctionExpression("minimum_n", ArrayKt.getEvaluateArrayMinimumN(), expression, constant(Integer.valueOf(i)));
        }

        public final Expression arraySliceToEnd(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("array_slice", UtilsKt.getNotImplemented(), str, toExprOrConstant$com_google_firebase_firebase_firestore(expression));
        }

        public final Expression cosineDistance(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("cosine_distance", VectorKt.getEvaluateCosineDistance(), expression, expression2);
        }

        public final Expression dotProduct(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("dot_product", VectorKt.getEvaluateDotProductDistance(), expression, expression2);
        }

        public final Expression euclideanDistance(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("euclidean_distance", VectorKt.getEvaluateEuclideanDistance(), expression, expression2);
        }

        public final Expression roundToPrecision(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("round", ArithmeticKt.getEvaluateRoundToPrecision(), str, expression);
        }

        public final Expression split(Expression expression, Expression expression2) {
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("split", UtilsKt.getNotImplemented(), expression, expression2);
        }

        public final Expression stringRepeat(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("string_repeat", UtilsKt.getNotImplemented(), field(str), expression);
        }

        public final Expression timestampAdd(String str, String str2, long j) {
            str.getClass();
            str2.getClass();
            return new FunctionExpression("timestamp_add", TimestampKt.getEvaluateTimestampAdd(), str, str2, Long.valueOf(j));
        }

        public final Expression timestampDiff(String str, Expression expression, String str2) {
            str.getClass();
            expression.getClass();
            str2.getClass();
            return timestampDiff(field(str), expression, constant(str2));
        }

        public final Expression timestampExtractWithTimezone(String str, Expression expression, String str2) {
            str.getClass();
            expression.getClass();
            str2.getClass();
            return timestampExtractWithTimezone(field(str), expression, constant(str2));
        }

        public final Expression timestampSubtract(String str, String str2, long j) {
            str.getClass();
            str2.getClass();
            return new FunctionExpression("timestamp_subtract", TimestampKt.getEvaluateTimestampSub(), str, str2, Long.valueOf(j));
        }

        public final Expression truncToPrecision(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new FunctionExpression("trunc", UtilsKt.getNotImplemented(), str, expression);
        }

        public final BooleanExpression arrayContainsAll(Expression expression, List<? extends Object> list) {
            expression.getClass();
            list.getClass();
            return arrayContainsAll(expression, array(list));
        }

        public final BooleanExpression arrayContainsAny(Expression expression, List<? extends Object> list) {
            expression.getClass();
            list.getClass();
            return new BooleanFunctionExpression("array_contains_any", ArrayKt.getEvaluateArrayContainsAny(), expression, array(list));
        }

        public final Expression arrayFilter(String str, String str2, BooleanExpression booleanExpression) {
            str.getClass();
            str2.getClass();
            booleanExpression.getClass();
            return new FunctionExpression("array_filter", UtilsKt.getNotImplemented(), str, constant(str2), booleanExpression);
        }

        public final Expression arrayIndexOf(String str, Object obj) {
            str.getClass();
            return new FunctionExpression("array_index_of", ArrayKt.getEvaluateArrayIndexOf(), str, toExprOrConstant$com_google_firebase_firebase_firestore(obj), constant("first"));
        }

        public final Expression arrayLastIndexOf(String str, Object obj) {
            str.getClass();
            return new FunctionExpression("array_index_of", ArrayKt.getEvaluateArrayIndexOf(), str, toExprOrConstant$com_google_firebase_firebase_firestore(obj), constant("last"));
        }

        public final Expression arrayTransform(String str, String str2, Expression expression) {
            str.getClass();
            str2.getClass();
            expression.getClass();
            return new FunctionExpression("array_transform", UtilsKt.getNotImplemented(), str, constant(str2), expression);
        }

        public final Expression cosineDistance(String str, VectorValue vectorValue) {
            str.getClass();
            vectorValue.getClass();
            return new FunctionExpression("cosine_distance", VectorKt.getEvaluateCosineDistance(), str, vectorValue);
        }

        public final Expression dotProduct(String str, VectorValue vectorValue) {
            str.getClass();
            vectorValue.getClass();
            return new FunctionExpression("dot_product", VectorKt.getEvaluateDotProductDistance(), str, vectorValue);
        }

        public final Expression euclideanDistance(String str, VectorValue vectorValue) {
            str.getClass();
            vectorValue.getClass();
            return new FunctionExpression("euclidean_distance", VectorKt.getEvaluateEuclideanDistance(), str, vectorValue);
        }

        public final Expression split(String str, Blob blob) {
            str.getClass();
            blob.getClass();
            return new FunctionExpression("split", UtilsKt.getNotImplemented(), str, constant(blob));
        }

        public final Expression timestampDiff(Expression expression, String str, String str2) {
            expression.getClass();
            str.getClass();
            str2.getClass();
            return timestampDiff(expression, field(str), constant(str2));
        }

        public final Expression timestampExtractWithTimezone(String str, String str2, String str3) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            return timestampExtractWithTimezone(field(str), constant(str2), constant(str3));
        }

        public final BooleanExpression arrayContainsAll(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new BooleanFunctionExpression("array_contains_all", ArrayKt.getEvaluateArrayContainsAll(), str, expression);
        }

        public final Expression timestampExtractWithTimezone(Expression expression, String str, Expression expression2) {
            expression.getClass();
            str.getClass();
            expression2.getClass();
            return timestampExtractWithTimezone(expression, constant(str), expression2);
        }

        public final Expression timestampExtractWithTimezone(String str, Expression expression, Expression expression2) {
            str.getClass();
            expression.getClass();
            expression2.getClass();
            return timestampExtractWithTimezone(field(str), expression, expression2);
        }

        public final Expression timestampExtractWithTimezone(String str, String str2, Expression expression) {
            str.getClass();
            str2.getClass();
            expression.getClass();
            return timestampExtractWithTimezone(field(str), constant(str2), expression);
        }

        public final BooleanExpression arrayContainsAny(String str, Expression expression) {
            str.getClass();
            expression.getClass();
            return new BooleanFunctionExpression("array_contains_any", ArrayKt.getEvaluateArrayContainsAny(), str, expression);
        }

        public final Expression arraySlice(String str, int i, int i2) {
            str.getClass();
            return new FunctionExpression("array_slice", UtilsKt.getNotImplemented(), str, toExprOrConstant$com_google_firebase_firebase_firestore(Integer.valueOf(i)), toExprOrConstant$com_google_firebase_firebase_firestore(Integer.valueOf(i2)));
        }

        public final Expression arrayTransformWithIndex(String str, String str2, String str3, Expression expression) {
            str.getClass();
            str2.getClass();
            str3.getClass();
            expression.getClass();
            return new FunctionExpression("array_transform", UtilsKt.getNotImplemented(), str, constant(str2), constant(str3), expression);
        }

        public final Expression stringReplaceAll(Expression expression, String str, String str2) {
            expression.getClass();
            str.getClass();
            str2.getClass();
            return new FunctionExpression("string_replace_all", UtilsKt.getNotImplemented(), expression, constant(str), constant(str2));
        }

        public final Expression stringReplaceOne(Expression expression, String str, String str2) {
            expression.getClass();
            str.getClass();
            str2.getClass();
            return new FunctionExpression("string_replace_one", UtilsKt.getNotImplemented(), expression, constant(str), constant(str2));
        }

        public final Expression timestampTruncateWithTimezone(Expression expression, Expression expression2, String str) {
            expression.getClass();
            expression2.getClass();
            str.getClass();
            return new FunctionExpression("timestamp_trunc", UtilsKt.getNotImplemented(), expression, expression2, constant(str));
        }

        public final Expression arraySlice(Expression expression, Expression expression2, Expression expression3) {
            expression.getClass();
            expression2.getClass();
            expression3.getClass();
            return new FunctionExpression("array_slice", UtilsKt.getNotImplemented(), expression, toExprOrConstant$com_google_firebase_firebase_firestore(expression2), toExprOrConstant$com_google_firebase_firebase_firestore(expression3));
        }

        public final Expression timestampTruncateWithTimezone(Expression expression, String str, String str2) {
            expression.getClass();
            str.getClass();
            str2.getClass();
            return new FunctionExpression("timestamp_trunc", UtilsKt.getNotImplemented(), expression, constant(str), constant(str2));
        }

        public final Expression stringReplaceAll(String str, Expression expression, Expression expression2) {
            str.getClass();
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("string_replace_all", UtilsKt.getNotImplemented(), field(str), expression, expression2);
        }

        public final Expression stringReplaceOne(String str, Expression expression, Expression expression2) {
            str.getClass();
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("string_replace_one", UtilsKt.getNotImplemented(), field(str), expression, expression2);
        }

        public final Expression stringReplaceAll(Expression expression, Expression expression2, Expression expression3) {
            expression.getClass();
            expression2.getClass();
            expression3.getClass();
            return new FunctionExpression("string_replace_all", UtilsKt.getNotImplemented(), expression, expression2, expression3);
        }

        public final Expression stringReplaceOne(Expression expression, Expression expression2, Expression expression3) {
            expression.getClass();
            expression2.getClass();
            expression3.getClass();
            return new FunctionExpression("string_replace_one", UtilsKt.getNotImplemented(), expression, expression2, expression3);
        }

        public final Expression arraySlice(String str, Expression expression, Expression expression2) {
            str.getClass();
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("array_slice", UtilsKt.getNotImplemented(), str, toExprOrConstant$com_google_firebase_firebase_firestore(expression), toExprOrConstant$com_google_firebase_firebase_firestore(expression2));
        }

        public final Expression timestampTruncateWithTimezone(String str, Expression expression, String str2) {
            str.getClass();
            expression.getClass();
            str2.getClass();
            return new FunctionExpression("timestamp_trunc", UtilsKt.getNotImplemented(), field(str), expression, constant(str2));
        }

        public final Expression arrayConcat(Expression expression, Expression expression2, Object... objArr) {
            expression.getClass();
            expression2.getClass();
            objArr.getClass();
            return new FunctionExpression("array_concat", ArrayKt.getEvaluateArrayConcat(), expression, expression2, Arrays.copyOf(objArr, objArr.length));
        }

        public final Expression coalesce(String str, Object obj, Object... objArr) {
            str.getClass();
            obj.getClass();
            objArr.getClass();
            n91 notImplemented = UtilsKt.getNotImplemented();
            gr3 gr3Var = new gr3(2);
            gr3Var.m4287m(obj);
            gr3Var.m4288p(objArr);
            ArrayList arrayList = (ArrayList) gr3Var.f6099b;
            return new FunctionExpression("coalesce", notImplemented, str, arrayList.toArray(new Object[arrayList.size()]));
        }

        public final Expression concat(Expression expression, Expression expression2, Object... objArr) {
            expression.getClass();
            expression2.getClass();
            objArr.getClass();
            return new FunctionExpression("concat", GenericsKt.getEvaluateConcat(), expression, expression2, Arrays.copyOf(objArr, objArr.length));
        }

        public final Expression mapMerge(Expression expression, Expression expression2, Expression... expressionArr) {
            expression.getClass();
            expression2.getClass();
            expressionArr.getClass();
            return new FunctionExpression("map_merge", UtilsKt.getNotImplemented(), expression, expression2, Arrays.copyOf(expressionArr, expressionArr.length));
        }

        public final Expression arrayConcat(String str, Expression expression, Object... objArr) {
            str.getClass();
            expression.getClass();
            objArr.getClass();
            n91 evaluateArrayConcat = ArrayKt.getEvaluateArrayConcat();
            gr3 gr3Var = new gr3(2);
            gr3Var.m4287m(expression);
            gr3Var.m4288p(objArr);
            ArrayList arrayList = (ArrayList) gr3Var.f6099b;
            return new FunctionExpression("array_concat", evaluateArrayConcat, str, arrayList.toArray(new Object[arrayList.size()]));
        }

        public final Expression concat(String str, Expression expression, Object... objArr) {
            str.getClass();
            expression.getClass();
            objArr.getClass();
            n91 evaluateConcat = GenericsKt.getEvaluateConcat();
            gr3 gr3Var = new gr3(2);
            gr3Var.m4287m(expression);
            gr3Var.m4288p(objArr);
            ArrayList arrayList = (ArrayList) gr3Var.f6099b;
            return new FunctionExpression("concat", evaluateConcat, str, arrayList.toArray(new Object[arrayList.size()]));
        }

        public final Expression timestampTruncateWithTimezone(Expression expression, String str, Expression expression2) {
            expression.getClass();
            str.getClass();
            expression2.getClass();
            return new FunctionExpression("timestamp_trunc", UtilsKt.getNotImplemented(), expression, constant(str), expression2);
        }

        public final Expression concat(String str, Object obj, Object... objArr) {
            str.getClass();
            obj.getClass();
            objArr.getClass();
            n91 evaluateConcat = GenericsKt.getEvaluateConcat();
            gr3 gr3Var = new gr3(2);
            gr3Var.m4287m(obj);
            gr3Var.m4288p(objArr);
            ArrayList arrayList = (ArrayList) gr3Var.f6099b;
            return new FunctionExpression("concat", evaluateConcat, str, arrayList.toArray(new Object[arrayList.size()]));
        }

        public final Expression arrayConcat(String str, Object obj, Object... objArr) {
            str.getClass();
            obj.getClass();
            objArr.getClass();
            n91 evaluateArrayConcat = ArrayKt.getEvaluateArrayConcat();
            gr3 gr3Var = new gr3(2);
            gr3Var.m4287m(obj);
            gr3Var.m4288p(objArr);
            ArrayList arrayList = (ArrayList) gr3Var.f6099b;
            return new FunctionExpression("array_concat", evaluateArrayConcat, str, arrayList.toArray(new Object[arrayList.size()]));
        }

        public final Expression timestampTruncateWithTimezone(Expression expression, Expression expression2, Expression expression3) {
            expression.getClass();
            expression2.getClass();
            expression3.getClass();
            return new FunctionExpression("timestamp_trunc", UtilsKt.getNotImplemented(), expression, expression2, expression3);
        }

        public final Expression timestampTruncateWithTimezone(String str, String str2, Expression expression) {
            str.getClass();
            str2.getClass();
            expression.getClass();
            return new FunctionExpression("timestamp_trunc", UtilsKt.getNotImplemented(), field(str), constant(str2), expression);
        }

        public final Expression array(Object... objArr) {
            objArr.getClass();
            n91 evaluateArray = ArrayKt.getEvaluateArray();
            ArrayList arrayList = new ArrayList(objArr.length);
            for (Object obj : objArr) {
                arrayList.add(toExprOrConstant$com_google_firebase_firebase_firestore(obj));
            }
            return new FunctionExpression("array", evaluateArray, (Expression[]) arrayList.toArray(new Expression[0]), null, 8, null);
        }

        public final Expression mapSet(Expression expression, String str, Object obj, Object... objArr) {
            expression.getClass();
            str.getClass();
            objArr.getClass();
            n91 notImplemented = UtilsKt.getNotImplemented();
            Expression expressionConstant = constant(str);
            gr3 gr3Var = new gr3(2);
            gr3Var.m4287m(toExprOrConstant$com_google_firebase_firebase_firestore(obj));
            gr3Var.m4288p(toArrayOfExprOrConstant$com_google_firebase_firebase_firestore(objArr));
            ArrayList arrayList = (ArrayList) gr3Var.f6099b;
            return new FunctionExpression("map_set", notImplemented, expression, expressionConstant, arrayList.toArray(new Object[arrayList.size()]));
        }

        public final Expression timestampTruncateWithTimezone(String str, Expression expression, Expression expression2) {
            str.getClass();
            expression.getClass();
            expression2.getClass();
            return new FunctionExpression("timestamp_trunc", UtilsKt.getNotImplemented(), field(str), expression, expression2);
        }

        public final Expression mapSet(String str, Expression expression, Expression expression2, Expression... expressionArr) {
            str.getClass();
            expression.getClass();
            expression2.getClass();
            expressionArr.getClass();
            n91 notImplemented = UtilsKt.getNotImplemented();
            Field field = field(str);
            gr3 gr3Var = new gr3(2);
            gr3Var.m4287m(expression2);
            gr3Var.m4288p(expressionArr);
            ArrayList arrayList = (ArrayList) gr3Var.f6099b;
            return new FunctionExpression("map_set", notImplemented, field, expression, arrayList.toArray(new Object[arrayList.size()]));
        }

        public final Expression mapSet(Expression expression, Expression expression2, Expression expression3, Expression... expressionArr) {
            expression.getClass();
            expression2.getClass();
            expression3.getClass();
            expressionArr.getClass();
            n91 notImplemented = UtilsKt.getNotImplemented();
            gr3 gr3Var = new gr3(2);
            gr3Var.m4287m(expression3);
            gr3Var.m4288p(expressionArr);
            ArrayList arrayList = (ArrayList) gr3Var.f6099b;
            return new FunctionExpression("map_set", notImplemented, expression, expression2, arrayList.toArray(new Object[arrayList.size()]));
        }

        public final Field field(FieldPath fieldPath) {
            fieldPath.getClass();
            com.google.firebase.firestore.model.FieldPath internalPath = fieldPath.getInternalPath();
            internalPath.getClass();
            return new Field(internalPath);
        }
    }

    public static final Expression abs(String str) {
        return Companion.abs(str);
    }

    public static final Expression array(Object... objArr) {
        return Companion.array(objArr);
    }

    public static final Expression arrayFirst(String str) {
        return Companion.arrayFirst(str);
    }

    public static final Expression arrayIndexOf(String str, Object obj) {
        return Companion.arrayIndexOf(str, obj);
    }

    public static final Expression arrayIndexOfAll(String str, Object obj) {
        return Companion.arrayIndexOfAll(str, obj);
    }

    public static final Expression arrayLast(String str) {
        return Companion.arrayLast(str);
    }

    public static final Expression arrayLastIndexOf(String str, Object obj) {
        return Companion.arrayLastIndexOf(str, obj);
    }

    public static final Expression arrayLength(String str) {
        return Companion.arrayLength(str);
    }

    public static final Expression arrayMaximum(String str) {
        return Companion.arrayMaximum(str);
    }

    public static final Expression arrayMinimum(String str) {
        return Companion.arrayMinimum(str);
    }

    public static final Expression arrayReverse(String str) {
        return Companion.arrayReverse(str);
    }

    public static final Expression arraySum(String str) {
        return Companion.arraySum(str);
    }

    public static final Expression bitNot(String str) {
        return Companion.bitNot(str);
    }

    public static final Expression byteLength(String str) {
        return Companion.byteLength(str);
    }

    public static final Expression ceil(String str) {
        return Companion.ceil(str);
    }

    public static final Expression charLength(String str) {
        return Companion.charLength(str);
    }

    public static final Expression collectionId(String str) {
        return Companion.collectionId(str);
    }

    public static final Expression conditional(BooleanExpression booleanExpression, Object obj, Object obj2) {
        return Companion.conditional(booleanExpression, obj, obj2);
    }

    public static final Expression constant(gf4 gf4Var) {
        return Companion.constant(gf4Var);
    }

    public static final Expression documentId(Expression expression) {
        return Companion.documentId(expression);
    }

    public static final BooleanExpression exists(String str) {
        return Companion.exists(str);
    }

    public static final Expression exp(String str) {
        return Companion.exp(str);
    }

    public static final Field field(String str) {
        return Companion.field(str);
    }

    public static final Expression floor(String str) {
        return Companion.floor(str);
    }

    public static final Expression geoDistance(String str, GeoPoint geoPoint) {
        return Companion.geoDistance(str, geoPoint);
    }

    public static final BooleanExpression isAbsent(String str) {
        return Companion.isAbsent(str);
    }

    public static final Expression length(String str) {
        return Companion.length(str);
    }

    /* JADX INFO: renamed from: ln */
    public static final Expression m2452ln(String str) {
        return Companion.m2456ln(str);
    }

    public static final Expression log(Expression expression, Number number) {
        return Companion.log(expression, number);
    }

    public static final Expression log10(String str) {
        return Companion.log10(str);
    }

    public static final Expression ltrim(String str) {
        return Companion.ltrim(str);
    }

    public static final Expression mapEntries(String str) {
        return Companion.mapEntries(str);
    }

    public static final Expression mapKeys(String str) {
        return Companion.mapKeys(str);
    }

    public static final Expression mapValues(String str) {
        return Companion.mapValues(str);
    }

    public static final Expression parent(Expression expression) {
        return Companion.parent(expression);
    }

    public static final Expression regexFind(Expression expression, String str) {
        return Companion.regexFind(expression, str);
    }

    public static final Expression regexFindAll(Expression expression, String str) {
        return Companion.regexFindAll(expression, str);
    }

    public static final Expression reverse(String str) {
        return Companion.reverse(str);
    }

    public static final Expression round(String str) {
        return Companion.round(str);
    }

    public static final Expression rtrim(String str) {
        return Companion.rtrim(str);
    }

    public static final Expression sqrt(String str) {
        return Companion.sqrt(str);
    }

    public static final Expression stringReverse(String str) {
        return Companion.stringReverse(str);
    }

    public static final Expression timestampToUnixMicros(String str) {
        return Companion.timestampToUnixMicros(str);
    }

    public static final Expression timestampToUnixMillis(String str) {
        return Companion.timestampToUnixMillis(str);
    }

    public static final Expression timestampToUnixSeconds(String str) {
        return Companion.timestampToUnixSeconds(str);
    }

    public static final Expression toLower(String str) {
        return Companion.toLower(str);
    }

    public static final Expression toUpper(String str) {
        return Companion.toUpper(str);
    }

    public static final Expression trim(String str) {
        return Companion.trim(str);
    }

    public static final Expression trunc(String str) {
        return Companion.trunc(str);
    }

    public static final Expression type(String str) {
        return Companion.type(str);
    }

    public static final Expression unixMicrosToTimestamp(String str) {
        return Companion.unixMicrosToTimestamp(str);
    }

    public static final Expression unixMillisToTimestamp(String str) {
        return Companion.unixMillisToTimestamp(str);
    }

    public static final Expression unixSecondsToTimestamp(String str) {
        return Companion.unixSecondsToTimestamp(str);
    }

    public static final Expression vector(double[] dArr) {
        return Companion.vector(dArr);
    }

    public static final Expression vectorLength(String str) {
        return Companion.vectorLength(str);
    }

    public final BooleanExpression isError() {
        return Companion.isError(this);
    }

    public static final Expression constant(Blob blob) {
        return Companion.constant(blob);
    }

    public static final Expression documentId(String str) {
        return Companion.documentId(str);
    }

    public static final Expression log(String str, Expression expression) {
        return Companion.log(str, expression);
    }

    public static final Expression parent(String str) {
        return Companion.parent(str);
    }

    public static final Expression regexFind(String str, Expression expression) {
        return Companion.regexFind(str, expression);
    }

    public static final Expression regexFindAll(String str, Expression expression) {
        return Companion.regexFindAll(str, expression);
    }

    public final Expression abs() {
        return Companion.abs(this);
    }

    public final Expression arrayFirst() {
        return Companion.arrayFirst(this);
    }

    public final Expression arrayIndexOf(Object obj) {
        return Companion.arrayIndexOf(this, obj);
    }

    public final Expression arrayIndexOfAll(Object obj) {
        return Companion.arrayIndexOfAll(this, obj);
    }

    public final Expression arrayLast() {
        return Companion.arrayLast(this);
    }

    public final Expression arrayLastIndexOf(Object obj) {
        return Companion.arrayLastIndexOf(this, obj);
    }

    public final Expression arrayLength() {
        return Companion.arrayLength(this);
    }

    public final Expression arrayMaximum() {
        return Companion.arrayMaximum(this);
    }

    public final Expression arrayMinimum() {
        return Companion.arrayMinimum(this);
    }

    public final Expression arrayReverse() {
        return Companion.arrayReverse(this);
    }

    public final Expression arraySum() {
        return Companion.arraySum(this);
    }

    public final Expression bitNot() {
        return Companion.bitNot(this);
    }

    public final Expression byteLength() {
        return Companion.byteLength(this);
    }

    public final Expression ceil() {
        return Companion.ceil(this);
    }

    public final Expression charLength() {
        return Companion.charLength(this);
    }

    public final Expression collectionId() {
        return Companion.collectionId(this);
    }

    public final BooleanExpression exists() {
        return Companion.exists(this);
    }

    public final Expression exp() {
        return Companion.exp(this);
    }

    public final Expression floor() {
        return Companion.floor(this);
    }

    public final BooleanExpression isAbsent() {
        return Companion.isAbsent(this);
    }

    public final Expression length() {
        return Companion.length(this);
    }

    /* JADX INFO: renamed from: ln */
    public final Expression m2454ln() {
        return Companion.m2455ln(this);
    }

    public final Expression log10() {
        return Companion.log10(this);
    }

    public final Expression ltrim() {
        return Companion.ltrim(this);
    }

    public final Expression mapEntries() {
        return Companion.mapEntries(this);
    }

    public final Expression mapKeys() {
        return Companion.mapKeys(this);
    }

    public final Expression mapValues() {
        return Companion.mapValues(this);
    }

    public final Expression reverse() {
        return Companion.reverse(this);
    }

    public final Expression round() {
        return Companion.round(this);
    }

    public final Expression rtrim() {
        return Companion.rtrim(this);
    }

    public final Expression sqrt() {
        return Companion.sqrt(this);
    }

    public final Expression stringReverse() {
        return Companion.stringReverse(this);
    }

    public final Expression timestampToUnixMicros() {
        return Companion.timestampToUnixMicros(this);
    }

    public final Expression timestampToUnixMillis() {
        return Companion.timestampToUnixMillis(this);
    }

    public final Expression timestampToUnixSeconds() {
        return Companion.timestampToUnixSeconds(this);
    }

    public final Expression toLower() {
        return Companion.toLower(this);
    }

    public final Expression toUpper() {
        return Companion.toUpper(this);
    }

    public final Expression trim() {
        return Companion.trim(this);
    }

    public final Expression trunc() {
        return Companion.trunc(this);
    }

    public final Expression type() {
        return Companion.type(this);
    }

    public final Expression unixMicrosToTimestamp() {
        return Companion.unixMicrosToTimestamp(this);
    }

    public final Expression unixMillisToTimestamp() {
        return Companion.unixMillisToTimestamp(this);
    }

    public final Expression unixSecondsToTimestamp() {
        return Companion.unixSecondsToTimestamp(this);
    }

    public final Expression vectorLength() {
        return Companion.vectorLength(this);
    }

    public static final Expression constant(DocumentReference documentReference) {
        return Companion.constant(documentReference);
    }

    public static final Expression log(String str, Number number) {
        return Companion.log(str, number);
    }

    public static final Expression regexFind(String str, String str2) {
        return Companion.regexFind(str, str2);
    }

    public static final Expression regexFindAll(String str, String str2) {
        return Companion.regexFindAll(str, str2);
    }

    public final Expression documentId() {
        return Companion.documentId(this);
    }

    public final Expression parent() {
        return Companion.parent(this);
    }

    public static final Expression add(Expression expression, Number number) {
        return Companion.add(expression, number);
    }

    public static final BooleanExpression arrayContains(Expression expression, Object obj) {
        return Companion.arrayContains(expression, obj);
    }

    public static final BooleanExpression arrayContainsAll(Expression expression, List<? extends Object> list) {
        return Companion.arrayContainsAll(expression, list);
    }

    public static final BooleanExpression arrayContainsAny(Expression expression, List<? extends Object> list) {
        return Companion.arrayContainsAny(expression, list);
    }

    public static final Expression arrayFirstN(Expression expression, Expression expression2) {
        return Companion.arrayFirstN(expression, expression2);
    }

    public static final Expression arrayGet(Expression expression, Expression expression2) {
        return Companion.arrayGet(expression, expression2);
    }

    public static final Expression arrayLastN(Expression expression, Expression expression2) {
        return Companion.arrayLastN(expression, expression2);
    }

    public static final Expression arrayMaximumN(Expression expression, Expression expression2) {
        return Companion.arrayMaximumN(expression, expression2);
    }

    public static final Expression arrayMinimumN(Expression expression, Expression expression2) {
        return Companion.arrayMinimumN(expression, expression2);
    }

    public static final Expression arraySliceToEnd(Expression expression, Expression expression2) {
        return Companion.arraySliceToEnd(expression, expression2);
    }

    public static final Expression bitAnd(Expression expression, byte[] bArr) {
        return Companion.bitAnd(expression, bArr);
    }

    public static final Expression bitLeftShift(Expression expression, Expression expression2) {
        return Companion.bitLeftShift(expression, expression2);
    }

    public static final Expression bitOr(Expression expression, byte[] bArr) {
        return Companion.bitOr(expression, bArr);
    }

    public static final Expression bitRightShift(Expression expression, Expression expression2) {
        return Companion.bitRightShift(expression, expression2);
    }

    public static final Expression bitXor(Expression expression, byte[] bArr) {
        return Companion.bitXor(expression, bArr);
    }

    public static final Expression constant(GeoPoint geoPoint) {
        return Companion.constant(geoPoint);
    }

    public static final Expression cosineDistance(Expression expression, Expression expression2) {
        return Companion.cosineDistance(expression, expression2);
    }

    public static final Expression divide(Expression expression, Number number) {
        return Companion.divide(expression, number);
    }

    public static final Expression dotProduct(Expression expression, Expression expression2) {
        return Companion.dotProduct(expression, expression2);
    }

    public static final BooleanExpression endsWith(Expression expression, String str) {
        return Companion.endsWith(expression, str);
    }

    public static final BooleanExpression equal(Expression expression, Object obj) {
        return Companion.equal(expression, obj);
    }

    public static final BooleanExpression equalAny(Expression expression, List<? extends Object> list) {
        return Companion.equalAny(expression, list);
    }

    public static final Expression euclideanDistance(Expression expression, Expression expression2) {
        return Companion.euclideanDistance(expression, expression2);
    }

    public static final Expression getField(Expression expression, String str) {
        return Companion.getField(expression, str);
    }

    public static final BooleanExpression greaterThan(Expression expression, Object obj) {
        return Companion.greaterThan(expression, obj);
    }

    public static final BooleanExpression greaterThanOrEqual(Expression expression, Object obj) {
        return Companion.greaterThanOrEqual(expression, obj);
    }

    public static final Expression ifAbsent(Expression expression, Object obj) {
        return Companion.ifAbsent(expression, obj);
    }

    public static final Expression ifError(Expression expression, Expression expression2) {
        return Companion.ifError(expression, expression2);
    }

    public static final Expression ifNull(Expression expression, Object obj) {
        return Companion.ifNull(expression, obj);
    }

    public static final BooleanExpression isType(String str, String str2) {
        return Companion.isType(str, str2);
    }

    public static final Expression join(Expression expression, String str) {
        return Companion.join(expression, str);
    }

    public static final BooleanExpression lessThan(Expression expression, Object obj) {
        return Companion.lessThan(expression, obj);
    }

    public static final BooleanExpression lessThanOrEqual(Expression expression, Object obj) {
        return Companion.lessThanOrEqual(expression, obj);
    }

    public static final BooleanExpression like(Expression expression, String str) {
        return Companion.like(expression, str);
    }

    public static final Expression ltrimValue(Expression expression, String str) {
        return Companion.ltrimValue(expression, str);
    }

    public static final Expression mapGet(Expression expression, String str) {
        return Companion.mapGet(expression, str);
    }

    public static final Expression mapRemove(Expression expression, String str) {
        return Companion.mapRemove(expression, str);
    }

    public static final Expression mod(Expression expression, Number number) {
        return Companion.mod(expression, number);
    }

    public static final Expression multiply(Expression expression, Number number) {
        return Companion.multiply(expression, number);
    }

    public static final BooleanExpression notEqual(Expression expression, Object obj) {
        return Companion.notEqual(expression, obj);
    }

    public static final BooleanExpression notEqualAny(Expression expression, List<? extends Object> list) {
        return Companion.notEqualAny(expression, list);
    }

    public static final Expression pow(Expression expression, Number number) {
        return Companion.pow(expression, number);
    }

    public static final BooleanExpression regexContains(Expression expression, String str) {
        return Companion.regexContains(expression, str);
    }

    public static final BooleanExpression regexMatch(Expression expression, String str) {
        return Companion.regexMatch(expression, str);
    }

    public static final Expression roundToPrecision(Expression expression, Expression expression2) {
        return Companion.roundToPrecision(expression, expression2);
    }

    public static final Expression rtrimValue(Expression expression, String str) {
        return Companion.rtrimValue(expression, str);
    }

    public static final Expression split(Expression expression, Expression expression2) {
        return Companion.split(expression, expression2);
    }

    public static final BooleanExpression startsWith(Expression expression, String str) {
        return Companion.startsWith(expression, str);
    }

    public static final BooleanExpression stringContains(Expression expression, String str) {
        return Companion.stringContains(expression, str);
    }

    public static final Expression stringIndexOf(Expression expression, String str) {
        return Companion.stringIndexOf(expression, str);
    }

    public static final Expression stringRepeat(Expression expression, Expression expression2) {
        return Companion.stringRepeat(expression, expression2);
    }

    public static final Expression subtract(Expression expression, Number number) {
        return Companion.subtract(expression, number);
    }

    public static final Expression timestampExtract(Expression expression, String str) {
        return Companion.timestampExtract(expression, str);
    }

    public static final Expression timestampTruncate(Expression expression, String str) {
        return Companion.timestampTruncate(expression, str);
    }

    public static final Expression truncToPrecision(Expression expression, Expression expression2) {
        return Companion.truncToPrecision(expression, expression2);
    }

    public static final Expression add(String str, Expression expression) {
        return Companion.add(str, expression);
    }

    public static final BooleanExpression arrayContains(String str, Expression expression) {
        return Companion.arrayContains(str, expression);
    }

    public static final BooleanExpression arrayContainsAll(String str, Expression expression) {
        return Companion.arrayContainsAll(str, expression);
    }

    public static final BooleanExpression arrayContainsAny(String str, Expression expression) {
        return Companion.arrayContainsAny(str, expression);
    }

    public static final Expression arrayFirstN(String str, int i) {
        return Companion.arrayFirstN(str, i);
    }

    public static final Expression arrayGet(String str, int i) {
        return Companion.arrayGet(str, i);
    }

    public static final Expression arrayLastN(String str, int i) {
        return Companion.arrayLastN(str, i);
    }

    public static final Expression arrayMaximumN(String str, int i) {
        return Companion.arrayMaximumN(str, i);
    }

    public static final Expression arrayMinimumN(String str, int i) {
        return Companion.arrayMinimumN(str, i);
    }

    public static final Expression arraySliceToEnd(String str, int i) {
        return Companion.arraySliceToEnd(str, i);
    }

    public static final Expression bitAnd(String str, Expression expression) {
        return Companion.bitAnd(str, expression);
    }

    public static final Expression bitLeftShift(String str, int i) {
        return Companion.bitLeftShift(str, i);
    }

    public static final Expression bitOr(String str, Expression expression) {
        return Companion.bitOr(str, expression);
    }

    public static final Expression bitRightShift(String str, int i) {
        return Companion.bitRightShift(str, i);
    }

    public static final Expression bitXor(String str, Expression expression) {
        return Companion.bitXor(str, expression);
    }

    public static final Expression constant(VectorValue vectorValue) {
        return Companion.constant(vectorValue);
    }

    public static final Expression cosineDistance(Expression expression, double[] dArr) {
        return Companion.cosineDistance(expression, dArr);
    }

    public static final Expression divide(String str, Expression expression) {
        return Companion.divide(str, expression);
    }

    public static final Expression dotProduct(Expression expression, double[] dArr) {
        return Companion.dotProduct(expression, dArr);
    }

    public static final BooleanExpression endsWith(String str, Expression expression) {
        return Companion.endsWith(str, expression);
    }

    public static final BooleanExpression equal(String str, Expression expression) {
        return Companion.equal(str, expression);
    }

    public static final BooleanExpression equalAny(String str, Expression expression) {
        return Companion.equalAny(str, expression);
    }

    public static final Expression euclideanDistance(Expression expression, double[] dArr) {
        return Companion.euclideanDistance(expression, dArr);
    }

    public static final Expression getField(String str, Expression expression) {
        return Companion.getField(str, expression);
    }

    public static final BooleanExpression greaterThan(String str, Expression expression) {
        return Companion.greaterThan(str, expression);
    }

    public static final BooleanExpression greaterThanOrEqual(String str, Expression expression) {
        return Companion.greaterThanOrEqual(str, expression);
    }

    public static final Expression ifAbsent(String str, Expression expression) {
        return Companion.ifAbsent(str, expression);
    }

    public static final Expression ifError(Expression expression, Object obj) {
        return Companion.ifError(expression, obj);
    }

    public static final Expression ifNull(String str, Expression expression) {
        return Companion.ifNull(str, expression);
    }

    public static final BooleanExpression isType(Expression expression, String str) {
        return Companion.isType(expression, str);
    }

    public static final Expression join(String str, Expression expression) {
        return Companion.join(str, expression);
    }

    public static final BooleanExpression lessThan(String str, Expression expression) {
        return Companion.lessThan(str, expression);
    }

    public static final BooleanExpression lessThanOrEqual(String str, Expression expression) {
        return Companion.lessThanOrEqual(str, expression);
    }

    public static final BooleanExpression like(String str, Expression expression) {
        return Companion.like(str, expression);
    }

    public static final Expression ltrimValue(String str, Expression expression) {
        return Companion.ltrimValue(str, expression);
    }

    public static final Expression mapGet(String str, Expression expression) {
        return Companion.mapGet(str, expression);
    }

    public static final Expression mapRemove(String str, Expression expression) {
        return Companion.mapRemove(str, expression);
    }

    public static final Expression mod(String str, Expression expression) {
        return Companion.mod(str, expression);
    }

    public static final Expression multiply(String str, Expression expression) {
        return Companion.multiply(str, expression);
    }

    public static final BooleanExpression notEqual(String str, Expression expression) {
        return Companion.notEqual(str, expression);
    }

    public static final BooleanExpression notEqualAny(String str, Expression expression) {
        return Companion.notEqualAny(str, expression);
    }

    public static final Expression pow(String str, Expression expression) {
        return Companion.pow(str, expression);
    }

    public static final BooleanExpression regexContains(String str, Expression expression) {
        return Companion.regexContains(str, expression);
    }

    public static final BooleanExpression regexMatch(String str, Expression expression) {
        return Companion.regexMatch(str, expression);
    }

    public static final Expression roundToPrecision(String str, int i) {
        return Companion.roundToPrecision(str, i);
    }

    public static final Expression rtrimValue(String str, Expression expression) {
        return Companion.rtrimValue(str, expression);
    }

    public static final Expression split(Expression expression, String str) {
        return Companion.split(expression, str);
    }

    public static final BooleanExpression startsWith(String str, Expression expression) {
        return Companion.startsWith(str, expression);
    }

    public static final BooleanExpression stringContains(String str, Expression expression) {
        return Companion.stringContains(str, expression);
    }

    public static final Expression stringIndexOf(String str, Expression expression) {
        return Companion.stringIndexOf(str, expression);
    }

    public static final Expression stringRepeat(String str, int i) {
        return Companion.stringRepeat(str, i);
    }

    public static final Expression subtract(String str, Expression expression) {
        return Companion.subtract(str, expression);
    }

    public static final Expression timestampExtract(String str, Expression expression) {
        return Companion.timestampExtract(str, expression);
    }

    public static final Expression timestampTruncate(String str, Expression expression) {
        return Companion.timestampTruncate(str, expression);
    }

    public static final Expression truncToPrecision(String str, int i) {
        return Companion.truncToPrecision(str, i);
    }

    public static final Expression add(String str, Number number) {
        return Companion.add(str, number);
    }

    public static final BooleanExpression arrayContains(String str, Object obj) {
        return Companion.arrayContains(str, obj);
    }

    public static final BooleanExpression arrayContainsAll(String str, List<? extends Object> list) {
        return Companion.arrayContainsAll(str, list);
    }

    public static final BooleanExpression arrayContainsAny(String str, List<? extends Object> list) {
        return Companion.arrayContainsAny(str, list);
    }

    public static final Expression arrayFirstN(String str, Expression expression) {
        return Companion.arrayFirstN(str, expression);
    }

    public static final Expression arrayGet(String str, Expression expression) {
        return Companion.arrayGet(str, expression);
    }

    public static final Expression arrayLastN(String str, Expression expression) {
        return Companion.arrayLastN(str, expression);
    }

    public static final Expression arrayMaximumN(String str, Expression expression) {
        return Companion.arrayMaximumN(str, expression);
    }

    public static final Expression arrayMinimumN(String str, Expression expression) {
        return Companion.arrayMinimumN(str, expression);
    }

    public static final Expression arraySliceToEnd(String str, Expression expression) {
        return Companion.arraySliceToEnd(str, expression);
    }

    public static final Expression bitAnd(String str, byte[] bArr) {
        return Companion.bitAnd(str, bArr);
    }

    public static final Expression bitLeftShift(String str, Expression expression) {
        return Companion.bitLeftShift(str, expression);
    }

    public static final Expression bitOr(String str, byte[] bArr) {
        return Companion.bitOr(str, bArr);
    }

    public static final Expression bitRightShift(String str, Expression expression) {
        return Companion.bitRightShift(str, expression);
    }

    public static final Expression bitXor(String str, byte[] bArr) {
        return Companion.bitXor(str, bArr);
    }

    public static final Expression constant(Number number) {
        return Companion.constant(number);
    }

    public static final Expression cosineDistance(String str, VectorValue vectorValue) {
        return Companion.cosineDistance(str, vectorValue);
    }

    public static final Expression divide(String str, Number number) {
        return Companion.divide(str, number);
    }

    public static final Expression dotProduct(String str, VectorValue vectorValue) {
        return Companion.dotProduct(str, vectorValue);
    }

    public static final BooleanExpression endsWith(String str, String str2) {
        return Companion.endsWith(str, str2);
    }

    public static final BooleanExpression equal(String str, Object obj) {
        return Companion.equal(str, obj);
    }

    public static final BooleanExpression equalAny(String str, List<? extends Object> list) {
        return Companion.equalAny(str, list);
    }

    public static final Expression euclideanDistance(String str, VectorValue vectorValue) {
        return Companion.euclideanDistance(str, vectorValue);
    }

    public static final Expression getField(String str, String str2) {
        return Companion.getField(str, str2);
    }

    public static final BooleanExpression greaterThan(String str, Object obj) {
        return Companion.greaterThan(str, obj);
    }

    public static final BooleanExpression greaterThanOrEqual(String str, Object obj) {
        return Companion.greaterThanOrEqual(str, obj);
    }

    public static final Expression ifAbsent(String str, Object obj) {
        return Companion.ifAbsent(str, obj);
    }

    public static final BooleanExpression ifError(BooleanExpression booleanExpression, BooleanExpression booleanExpression2) {
        return Companion.ifError(booleanExpression, booleanExpression2);
    }

    public static final Expression ifNull(String str, Object obj) {
        return Companion.ifNull(str, obj);
    }

    public static final Expression join(String str, String str2) {
        return Companion.join(str, str2);
    }

    public static final BooleanExpression lessThan(String str, Object obj) {
        return Companion.lessThan(str, obj);
    }

    public static final BooleanExpression lessThanOrEqual(String str, Object obj) {
        return Companion.lessThanOrEqual(str, obj);
    }

    public static final BooleanExpression like(String str, String str2) {
        return Companion.like(str, str2);
    }

    public static final Expression ltrimValue(String str, String str2) {
        return Companion.ltrimValue(str, str2);
    }

    public static final Expression mapGet(String str, String str2) {
        return Companion.mapGet(str, str2);
    }

    public static final Expression mapRemove(String str, String str2) {
        return Companion.mapRemove(str, str2);
    }

    public static final Expression mod(String str, Number number) {
        return Companion.mod(str, number);
    }

    public static final Expression multiply(String str, Number number) {
        return Companion.multiply(str, number);
    }

    public static final BooleanExpression notEqual(String str, Object obj) {
        return Companion.notEqual(str, obj);
    }

    public static final BooleanExpression notEqualAny(String str, List<? extends Object> list) {
        return Companion.notEqualAny(str, list);
    }

    public static final Expression pow(String str, Number number) {
        return Companion.pow(str, number);
    }

    public static final BooleanExpression regexContains(String str, String str2) {
        return Companion.regexContains(str, str2);
    }

    public static final BooleanExpression regexMatch(String str, String str2) {
        return Companion.regexMatch(str, str2);
    }

    public static final Expression roundToPrecision(String str, Expression expression) {
        return Companion.roundToPrecision(str, expression);
    }

    public static final Expression rtrimValue(String str, String str2) {
        return Companion.rtrimValue(str, str2);
    }

    public static final Expression split(String str, Blob blob) {
        return Companion.split(str, blob);
    }

    public static final BooleanExpression startsWith(String str, String str2) {
        return Companion.startsWith(str, str2);
    }

    public static final BooleanExpression stringContains(String str, String str2) {
        return Companion.stringContains(str, str2);
    }

    public static final Expression stringIndexOf(String str, String str2) {
        return Companion.stringIndexOf(str, str2);
    }

    public static final Expression stringRepeat(String str, Expression expression) {
        return Companion.stringRepeat(str, expression);
    }

    public static final Expression subtract(String str, Number number) {
        return Companion.subtract(str, number);
    }

    public static final Expression timestampExtract(String str, String str2) {
        return Companion.timestampExtract(str, str2);
    }

    public static final Expression timestampTruncate(String str, String str2) {
        return Companion.timestampTruncate(str, str2);
    }

    public static final Expression truncToPrecision(String str, Expression expression) {
        return Companion.truncToPrecision(str, expression);
    }

    public static final Expression add(Expression expression, Expression expression2) {
        return Companion.add(expression, expression2);
    }

    public static final BooleanExpression arrayContains(Expression expression, Expression expression2) {
        return Companion.arrayContains(expression, expression2);
    }

    public static final BooleanExpression arrayContainsAll(Expression expression, Expression expression2) {
        return Companion.arrayContainsAll(expression, expression2);
    }

    public static final BooleanExpression arrayContainsAny(Expression expression, Expression expression2) {
        return Companion.arrayContainsAny(expression, expression2);
    }

    public static final Expression arrayFilter(String str, String str2, BooleanExpression booleanExpression) {
        return Companion.arrayFilter(str, str2, booleanExpression);
    }

    public static final Expression arrayGet(Expression expression, int i) {
        return Companion.arrayGet(expression, i);
    }

    public static final Expression arraySlice(Expression expression, Expression expression2, Expression expression3) {
        return Companion.arraySlice(expression, expression2, expression3);
    }

    public static final Expression arrayTransform(String str, String str2, Expression expression) {
        return Companion.arrayTransform(str, str2, expression);
    }

    public static final Expression bitAnd(Expression expression, Expression expression2) {
        return Companion.bitAnd(expression, expression2);
    }

    public static final Expression bitLeftShift(Expression expression, int i) {
        return Companion.bitLeftShift(expression, i);
    }

    public static final Expression bitOr(Expression expression, Expression expression2) {
        return Companion.bitOr(expression, expression2);
    }

    public static final Expression bitRightShift(Expression expression, int i) {
        return Companion.bitRightShift(expression, i);
    }

    public static final Expression bitXor(Expression expression, Expression expression2) {
        return Companion.bitXor(expression, expression2);
    }

    public static final Expression constant(String str) {
        return Companion.constant(str);
    }

    public static final Expression cosineDistance(String str, Expression expression) {
        return Companion.cosineDistance(str, expression);
    }

    public static final Expression divide(Expression expression, Expression expression2) {
        return Companion.divide(expression, expression2);
    }

    public static final Expression dotProduct(String str, Expression expression) {
        return Companion.dotProduct(str, expression);
    }

    public static final BooleanExpression endsWith(Expression expression, Expression expression2) {
        return Companion.endsWith(expression, expression2);
    }

    public static final BooleanExpression equal(Expression expression, Expression expression2) {
        return Companion.equal(expression, expression2);
    }

    public static final BooleanExpression equalAny(Expression expression, Expression expression2) {
        return Companion.equalAny(expression, expression2);
    }

    public static final Expression euclideanDistance(String str, Expression expression) {
        return Companion.euclideanDistance(str, expression);
    }

    public static final Expression getField(Expression expression, Expression expression2) {
        return Companion.getField(expression, expression2);
    }

    public static final BooleanExpression greaterThan(Expression expression, Expression expression2) {
        return Companion.greaterThan(expression, expression2);
    }

    public static final BooleanExpression greaterThanOrEqual(Expression expression, Expression expression2) {
        return Companion.greaterThanOrEqual(expression, expression2);
    }

    public static final Expression ifAbsent(Expression expression, Expression expression2) {
        return Companion.ifAbsent(expression, expression2);
    }

    public static final Expression ifNull(Expression expression, Expression expression2) {
        return Companion.ifNull(expression, expression2);
    }

    public static final Expression join(Expression expression, Expression expression2) {
        return Companion.join(expression, expression2);
    }

    public static final BooleanExpression lessThan(Expression expression, Expression expression2) {
        return Companion.lessThan(expression, expression2);
    }

    public static final BooleanExpression lessThanOrEqual(Expression expression, Expression expression2) {
        return Companion.lessThanOrEqual(expression, expression2);
    }

    public static final BooleanExpression like(Expression expression, Expression expression2) {
        return Companion.like(expression, expression2);
    }

    public static final Expression ltrimValue(Expression expression, Expression expression2) {
        return Companion.ltrimValue(expression, expression2);
    }

    public static final Expression mapGet(Expression expression, Expression expression2) {
        return Companion.mapGet(expression, expression2);
    }

    public static final Expression mapRemove(Expression expression, Expression expression2) {
        return Companion.mapRemove(expression, expression2);
    }

    public static final Expression mod(Expression expression, Expression expression2) {
        return Companion.mod(expression, expression2);
    }

    public static final Expression multiply(Expression expression, Expression expression2) {
        return Companion.multiply(expression, expression2);
    }

    public static final BooleanExpression notEqual(Expression expression, Expression expression2) {
        return Companion.notEqual(expression, expression2);
    }

    public static final BooleanExpression notEqualAny(Expression expression, Expression expression2) {
        return Companion.notEqualAny(expression, expression2);
    }

    public static final Expression pow(Expression expression, Expression expression2) {
        return Companion.pow(expression, expression2);
    }

    public static final BooleanExpression regexContains(Expression expression, Expression expression2) {
        return Companion.regexContains(expression, expression2);
    }

    public static final BooleanExpression regexMatch(Expression expression, Expression expression2) {
        return Companion.regexMatch(expression, expression2);
    }

    public static final Expression rtrimValue(Expression expression, Expression expression2) {
        return Companion.rtrimValue(expression, expression2);
    }

    public static final Expression split(String str, Expression expression) {
        return Companion.split(str, expression);
    }

    public static final BooleanExpression startsWith(Expression expression, Expression expression2) {
        return Companion.startsWith(expression, expression2);
    }

    public static final BooleanExpression stringContains(Expression expression, Expression expression2) {
        return Companion.stringContains(expression, expression2);
    }

    public static final Expression stringIndexOf(Expression expression, Expression expression2) {
        return Companion.stringIndexOf(expression, expression2);
    }

    public static final Expression stringReplaceAll(Expression expression, String str, String str2) {
        return Companion.stringReplaceAll(expression, str, str2);
    }

    public static final Expression stringReplaceOne(Expression expression, String str, String str2) {
        return Companion.stringReplaceOne(expression, str, str2);
    }

    public static final Expression subtract(Expression expression, Expression expression2) {
        return Companion.subtract(expression, expression2);
    }

    public static final Expression timestampAdd(Expression expression, String str, long j) {
        return Companion.timestampAdd(expression, str, j);
    }

    public static final Expression timestampDiff(Expression expression, Expression expression2, String str) {
        return Companion.timestampDiff(expression, expression2, str);
    }

    public static final Expression timestampExtract(Expression expression, Expression expression2) {
        return Companion.timestampExtract(expression, expression2);
    }

    public static final Expression timestampExtractWithTimezone(Expression expression, Expression expression2, String str) {
        return Companion.timestampExtractWithTimezone(expression, expression2, str);
    }

    public static final Expression timestampSubtract(Expression expression, String str, long j) {
        return Companion.timestampSubtract(expression, str, j);
    }

    public static final Expression timestampTruncate(Expression expression, Expression expression2) {
        return Companion.timestampTruncate(expression, expression2);
    }

    public static final Expression timestampTruncateWithTimezone(Expression expression, Expression expression2, String str) {
        return Companion.timestampTruncateWithTimezone(expression, expression2, str);
    }

    public final Expression arrayFirstN(int i) {
        return Companion.arrayFirstN(this, i);
    }

    public final Expression arrayLastN(int i) {
        return Companion.arrayLastN(this, i);
    }

    public final Expression arrayMaximumN(int i) {
        return Companion.arrayMaximumN(this, i);
    }

    public final Expression arrayMinimumN(int i) {
        return Companion.arrayMinimumN(this, i);
    }

    public final Expression arraySliceToEnd(int i) {
        return Companion.arraySliceToEnd(this, i);
    }

    public final Expression ifError(Object obj) {
        obj.getClass();
        return Companion.ifError(this, obj);
    }

    public final Expression roundToPrecision(int i) {
        return Companion.roundToPrecision(this, i);
    }

    public final Expression stringRepeat(int i) {
        return Companion.stringRepeat(this, i);
    }

    public final Expression truncToPrecision(int i) {
        return Companion.truncToPrecision(this, i);
    }

    public static final Expression arrayFilter(Expression expression, String str, BooleanExpression booleanExpression) {
        return Companion.arrayFilter(expression, str, booleanExpression);
    }

    public static final Expression arrayFirstN(Expression expression, int i) {
        return Companion.arrayFirstN(expression, i);
    }

    public static final Expression arrayLastN(Expression expression, int i) {
        return Companion.arrayLastN(expression, i);
    }

    public static final Expression arrayMaximumN(Expression expression, int i) {
        return Companion.arrayMaximumN(expression, i);
    }

    public static final Expression arrayMinimumN(Expression expression, int i) {
        return Companion.arrayMinimumN(expression, i);
    }

    public static final Expression arraySlice(String str, int i, int i2) {
        return Companion.arraySlice(str, i, i2);
    }

    public static final Expression arraySliceToEnd(Expression expression, int i) {
        return Companion.arraySliceToEnd(expression, i);
    }

    public static final Expression arrayTransform(Expression expression, String str, Expression expression2) {
        return Companion.arrayTransform(expression, str, expression2);
    }

    public static final Expression constant(Date date) {
        return Companion.constant(date);
    }

    public static final Expression cosineDistance(String str, double[] dArr) {
        return Companion.cosineDistance(str, dArr);
    }

    public static final Expression dotProduct(String str, double[] dArr) {
        return Companion.dotProduct(str, dArr);
    }

    public static final Expression euclideanDistance(String str, double[] dArr) {
        return Companion.euclideanDistance(str, dArr);
    }

    public static final Expression roundToPrecision(Expression expression, int i) {
        return Companion.roundToPrecision(expression, i);
    }

    public static final Expression split(String str, String str2) {
        return Companion.split(str, str2);
    }

    public static final Expression stringRepeat(Expression expression, int i) {
        return Companion.stringRepeat(expression, i);
    }

    public static final Expression stringReplaceAll(String str, Expression expression, Expression expression2) {
        return Companion.stringReplaceAll(str, expression, expression2);
    }

    public static final Expression stringReplaceOne(String str, Expression expression, Expression expression2) {
        return Companion.stringReplaceOne(str, expression, expression2);
    }

    public static final Expression timestampAdd(String str, Expression expression, Expression expression2) {
        return Companion.timestampAdd(str, expression, expression2);
    }

    public static final Expression timestampDiff(Expression expression, String str, String str2) {
        return Companion.timestampDiff(expression, str, str2);
    }

    public static final Expression timestampExtractWithTimezone(Expression expression, String str, Expression expression2) {
        return Companion.timestampExtractWithTimezone(expression, str, expression2);
    }

    public static final Expression timestampSubtract(String str, Expression expression, Expression expression2) {
        return Companion.timestampSubtract(str, expression, expression2);
    }

    public static final Expression timestampTruncateWithTimezone(Expression expression, String str, Expression expression2) {
        return Companion.timestampTruncateWithTimezone(expression, str, expression2);
    }

    public static final Expression trimValue(String str, String str2) {
        return Companion.trimValue(str, str2);
    }

    public static final Expression truncToPrecision(Expression expression, int i) {
        return Companion.truncToPrecision(expression, i);
    }

    public final Expression add(Number number) {
        number.getClass();
        return Companion.add(this, number);
    }

    public final BooleanExpression arrayContains(Object obj) {
        obj.getClass();
        return Companion.arrayContains(this, obj);
    }

    public final BooleanExpression arrayContainsAll(Expression expression) {
        expression.getClass();
        return Companion.arrayContainsAll(this, expression);
    }

    public final BooleanExpression arrayContainsAny(Expression expression) {
        expression.getClass();
        return Companion.arrayContainsAny(this, expression);
    }

    public final Expression arrayGet(int i) {
        return Companion.arrayGet(this, i);
    }

    public final Expression bitAnd(byte[] bArr) {
        bArr.getClass();
        return Companion.bitAnd(this, bArr);
    }

    public final Expression bitLeftShift(int i) {
        return Companion.bitLeftShift(this, i);
    }

    public final Expression bitOr(byte[] bArr) {
        bArr.getClass();
        return Companion.bitOr(this, bArr);
    }

    public final Expression bitRightShift(int i) {
        return Companion.bitRightShift(this, i);
    }

    public final Expression bitXor(byte[] bArr) {
        bArr.getClass();
        return Companion.bitXor(this, bArr);
    }

    public final Expression divide(Number number) {
        number.getClass();
        return Companion.divide(this, number);
    }

    public final BooleanExpression endsWith(String str) {
        str.getClass();
        return Companion.endsWith(this, str);
    }

    public final BooleanExpression equal(Object obj) {
        obj.getClass();
        return Companion.equal(this, obj);
    }

    public final BooleanExpression equalAny(Expression expression) {
        expression.getClass();
        return Companion.equalAny(this, expression);
    }

    public final Expression getField(Expression expression) {
        expression.getClass();
        return Companion.getField(this, expression);
    }

    public final BooleanExpression greaterThan(Object obj) {
        obj.getClass();
        return Companion.greaterThan(this, obj);
    }

    public final BooleanExpression greaterThanOrEqual(Object obj) {
        obj.getClass();
        return Companion.greaterThanOrEqual(this, obj);
    }

    public final Expression ifAbsent(Object obj) {
        obj.getClass();
        return Companion.ifAbsent(this, obj);
    }

    public final Expression ifNull(Object obj) {
        obj.getClass();
        return Companion.ifNull(this, obj);
    }

    public final Expression join(Expression expression) {
        expression.getClass();
        return Companion.join(this, expression);
    }

    public final BooleanExpression lessThan(Object obj) {
        obj.getClass();
        return Companion.lessThan(this, obj);
    }

    public final BooleanExpression lessThanOrEqual(Object obj) {
        obj.getClass();
        return Companion.lessThanOrEqual(this, obj);
    }

    public final BooleanExpression like(String str) {
        str.getClass();
        return Companion.like(this, str);
    }

    public final Expression ltrimValue(Expression expression) {
        expression.getClass();
        return Companion.ltrimValue(this, expression);
    }

    public final Expression mapGet(String str) {
        str.getClass();
        return Companion.mapGet(this, str);
    }

    public final Expression mapRemove(String str) {
        str.getClass();
        return Companion.mapRemove(this, str);
    }

    public final Expression mod(Number number) {
        number.getClass();
        return Companion.mod(this, number);
    }

    public final Expression multiply(Number number) {
        number.getClass();
        return Companion.multiply(this, number);
    }

    public final BooleanExpression notEqual(Object obj) {
        obj.getClass();
        return Companion.notEqual(this, obj);
    }

    public final BooleanExpression notEqualAny(Expression expression) {
        expression.getClass();
        return Companion.notEqualAny(this, expression);
    }

    public final Expression pow(Expression expression) {
        expression.getClass();
        return Companion.pow(this, expression);
    }

    public final BooleanExpression regexContains(String str) {
        str.getClass();
        return Companion.regexContains(this, str);
    }

    public final BooleanExpression regexMatch(String str) {
        str.getClass();
        return Companion.regexMatch(this, str);
    }

    public final Expression rtrimValue(Expression expression) {
        expression.getClass();
        return Companion.rtrimValue(this, expression);
    }

    public final BooleanExpression startsWith(String str) {
        str.getClass();
        return Companion.startsWith(this, str);
    }

    public final BooleanExpression stringContains(String str) {
        str.getClass();
        return Companion.stringContains(this, str);
    }

    public final Expression stringIndexOf(Expression expression) {
        expression.getClass();
        return Companion.stringIndexOf(this, expression);
    }

    public final Expression subtract(Number number) {
        number.getClass();
        return Companion.subtract(this, number);
    }

    public final Expression timestampExtract(String str) {
        str.getClass();
        return Companion.timestampExtract(this, str);
    }

    public final Expression timestampTruncate(Expression expression) {
        expression.getClass();
        return Companion.timestampTruncate(this, expression);
    }

    public static final Expression arraySlice(String str, Expression expression, Expression expression2) {
        return Companion.arraySlice(str, expression, expression2);
    }

    public static final Expression constant(byte[] bArr) {
        return Companion.constant(bArr);
    }

    public static final Expression cosineDistance(Expression expression, VectorValue vectorValue) {
        return Companion.cosineDistance(expression, vectorValue);
    }

    public static final Expression dotProduct(Expression expression, VectorValue vectorValue) {
        return Companion.dotProduct(expression, vectorValue);
    }

    public static final Expression euclideanDistance(Expression expression, VectorValue vectorValue) {
        return Companion.euclideanDistance(expression, vectorValue);
    }

    public static final Expression logicalMaximum(String str, Object... objArr) {
        return Companion.logicalMaximum(str, objArr);
    }

    public static final Expression logicalMinimum(String str, Object... objArr) {
        return Companion.logicalMinimum(str, objArr);
    }

    public static final Expression split(Expression expression, Blob blob) {
        return Companion.split(expression, blob);
    }

    public static final Expression stringReplaceAll(String str, String str2, String str3) {
        return Companion.stringReplaceAll(str, str2, str3);
    }

    public static final Expression stringReplaceOne(String str, String str2, String str3) {
        return Companion.stringReplaceOne(str, str2, str3);
    }

    public static final Expression timestampAdd(String str, String str2, long j) {
        return Companion.timestampAdd(str, str2, j);
    }

    public static final Expression timestampDiff(String str, Expression expression, String str2) {
        return Companion.timestampDiff(str, expression, str2);
    }

    public static final Expression timestampExtractWithTimezone(Expression expression, String str, String str2) {
        return Companion.timestampExtractWithTimezone(expression, str, str2);
    }

    public static final Expression timestampSubtract(String str, String str2, long j) {
        return Companion.timestampSubtract(str, str2, j);
    }

    public static final Expression timestampTruncateWithTimezone(Expression expression, String str, String str2) {
        return Companion.timestampTruncateWithTimezone(expression, str, str2);
    }

    public static final Expression trimValue(Expression expression, Expression expression2) {
        return Companion.trimValue(expression, expression2);
    }

    public static final Expression arrayTransformWithIndex(String str, String str2, String str3, Expression expression) {
        return Companion.arrayTransformWithIndex(str, str2, str3, expression);
    }

    public static final Expression logicalMaximum(Expression expression, Object... objArr) {
        return Companion.logicalMaximum(expression, objArr);
    }

    public static final Expression logicalMinimum(Expression expression, Object... objArr) {
        return Companion.logicalMinimum(expression, objArr);
    }

    public static final Expression stringReplaceAll(Expression expression, Expression expression2, Expression expression3) {
        return Companion.stringReplaceAll(expression, expression2, expression3);
    }

    public static final Expression stringReplaceOne(Expression expression, Expression expression2, Expression expression3) {
        return Companion.stringReplaceOne(expression, expression2, expression3);
    }

    public static final Expression timestampAdd(Expression expression, Expression expression2, Expression expression3) {
        return Companion.timestampAdd(expression, expression2, expression3);
    }

    public static final Expression timestampDiff(String str, String str2, String str3) {
        return Companion.timestampDiff(str, str2, str3);
    }

    public static final Expression timestampExtractWithTimezone(String str, Expression expression, Expression expression2) {
        return Companion.timestampExtractWithTimezone(str, expression, expression2);
    }

    public static final Expression timestampSubtract(Expression expression, Expression expression2, Expression expression3) {
        return Companion.timestampSubtract(expression, expression2, expression3);
    }

    public static final Expression timestampTruncateWithTimezone(String str, Expression expression, Expression expression2) {
        return Companion.timestampTruncateWithTimezone(str, expression, expression2);
    }

    public final Expression arraySlice(int i, int i2) {
        return Companion.arraySlice(this, i, i2);
    }

    public final Expression cosineDistance(double[] dArr) {
        dArr.getClass();
        return Companion.cosineDistance(this, dArr);
    }

    public final Expression dotProduct(double[] dArr) {
        dArr.getClass();
        return Companion.dotProduct(this, dArr);
    }

    public final Expression euclideanDistance(double[] dArr) {
        dArr.getClass();
        return Companion.euclideanDistance(this, dArr);
    }

    public final Expression split(String str) {
        str.getClass();
        return Companion.split(this, str);
    }

    public final Expression trimValue(Expression expression) {
        expression.getClass();
        return Companion.trimValue(this, expression);
    }

    public static final Expression arraySlice(Expression expression, int i, int i2) {
        return Companion.arraySlice(expression, i, i2);
    }

    public static final Expression arrayTransformWithIndex(Expression expression, String str, String str2, Expression expression2) {
        return Companion.arrayTransformWithIndex(expression, str, str2, expression2);
    }

    public static final Expression stringConcat(Expression expression, Object... objArr) {
        return Companion.stringConcat(expression, objArr);
    }

    public static final Expression timestampDiff(Expression expression, Expression expression2, Expression expression3) {
        return Companion.timestampDiff(expression, expression2, expression3);
    }

    public static final Expression timestampExtractWithTimezone(String str, Expression expression, String str2) {
        return Companion.timestampExtractWithTimezone(str, expression, str2);
    }

    public static final Expression timestampTruncateWithTimezone(String str, Expression expression, String str2) {
        return Companion.timestampTruncateWithTimezone(str, expression, str2);
    }

    public final Expression cosineDistance(VectorValue vectorValue) {
        vectorValue.getClass();
        return Companion.cosineDistance(this, vectorValue);
    }

    public final Expression dotProduct(VectorValue vectorValue) {
        vectorValue.getClass();
        return Companion.dotProduct(this, vectorValue);
    }

    public final Expression euclideanDistance(VectorValue vectorValue) {
        vectorValue.getClass();
        return Companion.euclideanDistance(this, vectorValue);
    }

    public final Expression logicalMaximum(Object... objArr) {
        objArr.getClass();
        return Companion.logicalMaximum(this, Arrays.copyOf(objArr, objArr.length));
    }

    public final Expression logicalMinimum(Object... objArr) {
        objArr.getClass();
        return Companion.logicalMinimum(this, Arrays.copyOf(objArr, objArr.length));
    }

    public final Expression split(Blob blob) {
        blob.getClass();
        return Companion.split(this, blob);
    }

    public final Expression stringReplaceAll(Expression expression, Expression expression2) {
        expression.getClass();
        expression2.getClass();
        return Companion.stringReplaceAll(this, expression, expression2);
    }

    public final Expression stringReplaceOne(Expression expression, Expression expression2) {
        expression.getClass();
        expression2.getClass();
        return Companion.stringReplaceOne(this, expression, expression2);
    }

    public final Expression timestampAdd(String str, long j) {
        str.getClass();
        return Companion.timestampAdd(this, str, j);
    }

    public final Expression timestampSubtract(String str, long j) {
        str.getClass();
        return Companion.timestampSubtract(this, str, j);
    }

    public static final Expression arrayConcat(Expression expression, Object obj, Object... objArr) {
        return Companion.arrayConcat(expression, obj, objArr);
    }

    public static final Expression coalesce(String str, Object obj, Object... objArr) {
        return Companion.coalesce(str, obj, objArr);
    }

    public static final Expression concat(Expression expression, Object obj, Object... objArr) {
        return Companion.concat(expression, obj, objArr);
    }

    public static final Expression stringConcat(String str, Expression... expressionArr) {
        return Companion.stringConcat(str, expressionArr);
    }

    public static final Expression timestampExtractWithTimezone(String str, String str2, Expression expression) {
        return Companion.timestampExtractWithTimezone(str, str2, expression);
    }

    public static final Expression timestampTruncateWithTimezone(String str, String str2, Expression expression) {
        return Companion.timestampTruncateWithTimezone(str, str2, expression);
    }

    public final Expression timestampDiff(Expression expression, String str) {
        expression.getClass();
        str.getClass();
        return Companion.timestampDiff(this, expression, str);
    }

    public static final Expression arrayConcat(String str, Expression expression, Object... objArr) {
        return Companion.arrayConcat(str, expression, objArr);
    }

    public static final Expression coalesce(Expression expression, Object obj, Object... objArr) {
        return Companion.coalesce(expression, obj, objArr);
    }

    public static final Expression concat(String str, Expression expression, Object... objArr) {
        return Companion.concat(str, expression, objArr);
    }

    public static final Expression stringConcat(String str, Object... objArr) {
        return Companion.stringConcat(str, objArr);
    }

    public static final Expression timestampExtractWithTimezone(String str, String str2, String str3) {
        return Companion.timestampExtractWithTimezone(str, str2, str3);
    }

    public static final Expression timestampTruncateWithTimezone(String str, String str2, String str3) {
        return Companion.timestampTruncateWithTimezone(str, str2, str3);
    }

    public final Expression timestampDiff(String str, String str2) {
        str.getClass();
        str2.getClass();
        return Companion.timestampDiff(this, str, str2);
    }

    public static final Expression arrayConcat(String str, Object obj, Object... objArr) {
        return Companion.arrayConcat(str, obj, objArr);
    }

    public static final Expression concat(String str, Object obj, Object... objArr) {
        return Companion.concat(str, obj, objArr);
    }

    public static final Expression mapMerge(String str, Expression expression, Expression... expressionArr) {
        return Companion.mapMerge(str, expression, expressionArr);
    }

    public static final Expression stringConcat(Expression expression, Expression... expressionArr) {
        return Companion.stringConcat(expression, expressionArr);
    }

    public static final Expression timestampExtractWithTimezone(Expression expression, Expression expression2, Expression expression3) {
        return Companion.timestampExtractWithTimezone(expression, expression2, expression3);
    }

    public static final Expression timestampTruncateWithTimezone(Expression expression, Expression expression2, Expression expression3) {
        return Companion.timestampTruncateWithTimezone(expression, expression2, expression3);
    }

    public static final Expression arrayConcat(Expression expression, Expression expression2, Object... objArr) {
        return Companion.arrayConcat(expression, expression2, objArr);
    }

    public static final Expression concat(Expression expression, Expression expression2, Object... objArr) {
        return Companion.concat(expression, expression2, objArr);
    }

    public static final Expression mapMerge(Expression expression, Expression expression2, Expression... expressionArr) {
        return Companion.mapMerge(expression, expression2, expressionArr);
    }

    public final Expression stringConcat(String... strArr) {
        strArr.getClass();
        return Companion.stringConcat(this, Arrays.copyOf(strArr, strArr.length));
    }

    public final Expression timestampExtractWithTimezone(String str, String str2) {
        str.getClass();
        str2.getClass();
        return Companion.timestampExtractWithTimezone(this, str, str2);
    }

    public final Expression timestampTruncateWithTimezone(Expression expression, String str) {
        expression.getClass();
        str.getClass();
        return Companion.timestampTruncateWithTimezone(this, expression, str);
    }

    public final Expression arrayConcat(Object obj, Object... objArr) {
        obj.getClass();
        objArr.getClass();
        return Companion.arrayConcat(this, obj, Arrays.copyOf(objArr, objArr.length));
    }

    public final Expression concat(Object obj, Object... objArr) {
        obj.getClass();
        objArr.getClass();
        return Companion.concat(this, obj, Arrays.copyOf(objArr, objArr.length));
    }

    public final Expression stringConcat(Object... objArr) {
        objArr.getClass();
        return Companion.stringConcat(this, Arrays.copyOf(objArr, objArr.length));
    }

    public final Expression timestampExtractWithTimezone(Expression expression, Expression expression2) {
        expression.getClass();
        expression2.getClass();
        return Companion.timestampExtractWithTimezone(this, expression, expression2);
    }

    public final Expression timestampTruncateWithTimezone(String str, Expression expression) {
        str.getClass();
        expression.getClass();
        return Companion.timestampTruncateWithTimezone(this, str, expression);
    }

    public static final Expression mapSet(Expression expression, String str, Object obj, Object... objArr) {
        return Companion.mapSet(expression, str, obj, objArr);
    }

    public static final Expression substring(String str, int i, int i2) {
        return Companion.substring(str, i, i2);
    }

    public final Expression timestampExtractWithTimezone(String str, Expression expression) {
        str.getClass();
        expression.getClass();
        return Companion.timestampExtractWithTimezone(this, str, expression);
    }

    public final Expression timestampTruncateWithTimezone(Expression expression, Expression expression2) {
        expression.getClass();
        expression2.getClass();
        return Companion.timestampTruncateWithTimezone(this, expression, expression2);
    }

    public static final Expression mapSet(String str, Expression expression, Expression expression2, Expression... expressionArr) {
        return Companion.mapSet(str, expression, expression2, expressionArr);
    }

    public final Expression substring(Expression expression, Expression expression2) {
        expression.getClass();
        expression2.getClass();
        return Companion.substring(this, expression, expression2);
    }

    public static final Expression mapSet(String str, String str2, Object obj, Object... objArr) {
        return Companion.mapSet(str, str2, obj, objArr);
    }

    public static final Expression substring(Expression expression, Expression expression2, Expression expression3) {
        return Companion.substring(expression, expression2, expression3);
    }

    public static final Expression mapSet(Expression expression, Expression expression2, Expression expression3, Expression... expressionArr) {
        return Companion.mapSet(expression, expression2, expression3, expressionArr);
    }

    public final Expression mapSet(String str, Object obj, Object... objArr) {
        str.getClass();
        objArr.getClass();
        return Companion.mapSet(this, str, obj, Arrays.copyOf(objArr, objArr.length));
    }
}
