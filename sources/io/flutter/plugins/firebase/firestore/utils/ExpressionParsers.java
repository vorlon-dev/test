package io.flutter.plugins.firebase.firestore.utils;

import android.util.Log;
import androidx.media3.container.MdtaMetadataEntry;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.exoplayer.rtsp.SessionDescription;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.extractor.flac.FlacConstants;
import androidx.media3.extractor.p003ts.TsExtractor;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.index.FirestoreIndexValueWriter;
import com.google.firebase.firestore.pipeline.AggregateFunction;
import com.google.firebase.firestore.pipeline.AggregateOptions;
import com.google.firebase.firestore.pipeline.AggregateStage;
import com.google.firebase.firestore.pipeline.AliasedAggregate;
import com.google.firebase.firestore.pipeline.BooleanExpression;
import com.google.firebase.firestore.pipeline.Expression;
import com.google.firebase.firestore.pipeline.FindNearestStage;
import com.google.firebase.firestore.pipeline.Selectable;
import com.google.protobuf.DescriptorProtos;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p000.C0522cg;
import p000.a34;
import p000.a73;
import p000.n32;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
class ExpressionParsers {
    private static final String TAG = "ExpressionParsers";
    private final FirebaseFirestore firestore;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public interface BinaryExpressionOp<R> {
        R apply(Expression expression, Expression expression2);
    }

    public ExpressionParsers(FirebaseFirestore firebaseFirestore) {
        this.firestore = firebaseFirestore;
    }

    private static Map<String, Object> argsOf(Map<String, Object> map) {
        Map<String, Object> map2 = (Map) map.get("args");
        return map2 != null ? map2 : new HashMap();
    }

    private BooleanExpression parseArrayContainsAll(Map<String, Object> map) {
        Expression expression = parseExpression((Map) map.get("array"));
        return map.get("values") != null ? expression.arrayContainsAll(parseExpressionMaps((List) map.get("values"))) : expression.arrayContainsAll(parseExpression((Map) map.get("array_expression")));
    }

    private BooleanExpression parseArrayContainsAny(Map<String, Object> map) {
        return parseExpression((Map) map.get("array")).arrayContainsAny(parseExpressionMaps((List) map.get("values")));
    }

    private BooleanExpression parseArrayContainsElement(Map<String, Object> map) {
        return parseExpression((Map) map.get("array")).arrayContains(parseExpression((Map) map.get("element")));
    }

    private BooleanExpression parseAsBoolean(Map<String, Object> map) {
        return parseChild(map, "expression").asBoolean();
    }

    private BooleanExpression parseBinaryComparison(Map<String, Object> map, BinaryExpressionOp<BooleanExpression> binaryExpressionOp) {
        return binaryExpressionOp.apply(parseExpression((Map) map.get(TtmlNode.LEFT)), parseExpression((Map) map.get(TtmlNode.RIGHT)));
    }

    private BooleanExpression parseBinaryComparisonNamed(String str, Map<String, Object> map) {
        str.getClass();
        int i = 5;
        int i2 = 0;
        switch (str) {
            case "greater_than":
                return parseBinaryComparison(map, new C1700a(6));
            case "equal":
                return parseBinaryComparison(map, new C1700a(i2));
            case "greater_than_or_equal":
                return parseBinaryComparison(map, new C1700a(7));
            case "less_than":
                return parseBinaryComparison(map, new C1700a(8));
            case "less_than_or_equal":
                return parseBinaryComparison(map, new C1700a(9));
            case "not_equal":
                return parseBinaryComparison(map, new C1700a(i));
            default:
                C0522cg.m1952l("Not a binary comparison expression: ".concat(str));
                return null;
        }
    }

    private Expression parseBinaryOperation(Map<String, Object> map, BinaryExpressionOp<Expression> binaryExpressionOp) {
        return binaryExpressionOp.apply(parseExpression((Map) map.get(TtmlNode.LEFT)), parseExpression((Map) map.get(TtmlNode.RIGHT)));
    }

    private Expression parseChild(Map<String, Object> map, String str) {
        return parseExpression((Map) map.get(str));
    }

    private BooleanExpression parseDocumentMatches(Map<String, Object> map) {
        String str = (String) map.get("query");
        if (str != null) {
            return Expression.documentMatches(str);
        }
        C0522cg.m1952l("document_matches requires a 'query' argument");
        return null;
    }

    private BooleanExpression parseEqualAny(Map<String, Object> map) {
        return parseExpression((Map) map.get("value")).equalAny(parseExpressionMaps((List) map.get("values")));
    }

    private BooleanExpression parseExists(Map<String, Object> map) {
        return parseChild(map, "expression").exists();
    }

    private List<Expression> parseExpressionMaps(List<Map<String, Object>> list) {
        Expression[] expressionArr = new Expression[list.size()];
        for (int i = 0; i < list.size(); i++) {
            expressionArr[i] = parseExpression(list.get(i));
        }
        return Arrays.asList(expressionArr);
    }

    private BooleanExpression parseIsAbsent(Map<String, Object> map) {
        return parseChild(map, "expression").isAbsent();
    }

    private BooleanExpression parseIsError(Map<String, Object> map) {
        return parseChild(map, "expression").isError();
    }

    private BooleanExpression parseNotEqualAny(Map<String, Object> map) {
        return parseExpression((Map) map.get("value")).notEqualAny(parseExpressionMaps((List) map.get("values")));
    }

    public AggregateFunction parseAggregateFunction(Map<String, Object> map) {
        String str = (String) map.get("function");
        if (str == null) {
            str = (String) map.get("name");
        }
        Map map2 = (Map) map.get("args");
        Expression expression = map2 != null ? parseExpression((Map) map2.get("expression")) : null;
        str.getClass();
        switch (str) {
            case "average":
                return AggregateFunction.average(expression);
            case "sum":
                return AggregateFunction.sum(expression);
            case "count":
                return AggregateFunction.count(expression);
            case "count_distinct":
                return AggregateFunction.countDistinct(expression);
            case "maximum":
                return AggregateFunction.maximum(expression);
            case "minimum":
                return AggregateFunction.minimum(expression);
            case "count_all":
                return AggregateFunction.countAll();
            default:
                C0522cg.m1952l("Unknown aggregate function: ".concat(str));
                return null;
        }
    }

    public AggregateOptions parseAggregateOptions(Map<String, Object> map) {
        return new AggregateOptions();
    }

    public AggregateStage parseAggregateStage(Map<String, Object> map) {
        AggregateStage aggregateStageWithAccumulators;
        List list = (List) map.get("accumulators");
        if (list == null || list.isEmpty()) {
            C0522cg.m1952l("AggregateStage must have at least one accumulator");
            return null;
        }
        int size = list.size();
        AliasedAggregate[] aliasedAggregateArr = new AliasedAggregate[size];
        for (int i = 0; i < list.size(); i++) {
            aliasedAggregateArr[i] = parseAliasedAggregate((Map) list.get(i));
        }
        if (size == 1) {
            aggregateStageWithAccumulators = AggregateStage.withAccumulators(aliasedAggregateArr[0], new AliasedAggregate[0]);
        } else {
            int i2 = size - 1;
            AliasedAggregate[] aliasedAggregateArr2 = new AliasedAggregate[i2];
            System.arraycopy(aliasedAggregateArr, 1, aliasedAggregateArr2, 0, i2);
            aggregateStageWithAccumulators = AggregateStage.withAccumulators(aliasedAggregateArr[0], aliasedAggregateArr2);
        }
        List list2 = (List) map.get("groups");
        if (list2 == null || list2.isEmpty()) {
            return aggregateStageWithAccumulators;
        }
        Selectable selectable = parseSelectable((Map) list2.get(0));
        if (list2.size() == 1) {
            return aggregateStageWithAccumulators.withGroups(selectable, new Object[0]);
        }
        Object[] objArr = new Object[list2.size() - 1];
        for (int i3 = 1; i3 < list2.size(); i3++) {
            objArr[i3 - 1] = parseExpression((Map) list2.get(i3));
        }
        return aggregateStageWithAccumulators.withGroups(selectable, objArr);
    }

    public AliasedAggregate parseAliasedAggregate(Map<String, Object> map) {
        if ("alias".equals((String) map.get("name"))) {
            Map map2 = (Map) map.get("args");
            return parseAggregateFunction((Map) map2.get("aggregate_function")).alias((String) map2.get("alias"));
        }
        String str = (String) map.get("alias");
        if (str != null) {
            return parseAggregateFunction(map).alias(str);
        }
        C0522cg.m1952l("Aggregate function must have an alias. Expected AliasedAggregateFunction format.");
        return null;
    }

    public BooleanExpression parseBooleanExpression(Map<String, Object> map) {
        String str = (String) map.get("name");
        if (str == null) {
            C0522cg.m1952l("BooleanExpression must have a 'name' field");
            return null;
        }
        Map<String, Object> mapArgsOf = argsOf(map);
        switch (str) {
            case "array_contains_all":
                return parseArrayContainsAll(mapArgsOf);
            case "array_contains_any":
                return parseArrayContainsAny(mapArgsOf);
            case "greater_than":
            case "equal":
            case "greater_than_or_equal":
            case "less_than":
            case "less_than_or_equal":
            case "not_equal":
                return parseBinaryComparisonNamed(str, mapArgsOf);
            case "exists":
                return parseExists(mapArgsOf);
            case "as_boolean":
                return parseAsBoolean(mapArgsOf);
            case "is_absent":
                return parseIsAbsent(mapArgsOf);
            case "array_contains":
                return parseArrayContainsElement(mapArgsOf);
            case "or":
                return ExpressionHelpers.parseOrExpression((List) mapArgsOf.get("expressions"), this);
            case "and":
                return ExpressionHelpers.parseAndExpression((List) mapArgsOf.get("expressions"), this);
            case "nor":
                return ExpressionHelpers.parseNorExpression((List) mapArgsOf.get("expressions"), this);
            case "not":
                return parseBooleanExpression((Map) mapArgsOf.get("expression")).not();
            case "xor":
                return ExpressionHelpers.parseXorExpression((List) mapArgsOf.get("expressions"), this);
            case "is_error":
                return parseIsError(mapArgsOf);
            case "not_equal_any":
                return parseNotEqualAny(mapArgsOf);
            case "equal_any":
                return parseEqualAny(mapArgsOf);
            case "document_matches":
                return parseDocumentMatches(mapArgsOf);
            default:
                Expression expression = parseExpression(map);
                if (expression instanceof BooleanExpression) {
                    return (BooleanExpression) expression;
                }
                Log.w(TAG, "Expression type '" + str + "' is not a BooleanExpression, attempting cast");
                C0522cg.m1952l(n32.m7633i("Expression type '", str, "' cannot be used as a BooleanExpression"));
                return null;
        }
    }

    public FindNearestStage.DistanceMeasure parseDistanceMeasure(String str) {
        str.getClass();
        switch (str) {
            case "cosine":
                return FindNearestStage.DistanceMeasure.COSINE;
            case "dotProduct":
                return FindNearestStage.DistanceMeasure.DOT_PRODUCT;
            case "euclidean":
                return FindNearestStage.DistanceMeasure.EUCLIDEAN;
            default:
                C0522cg.m1952l(n32.m7633i("Unknown distance measure: ", str, ". Expected: cosine, euclidean, or dotProduct"));
                return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public Expression parseExpression(Map<String, Object> map) {
        Object obj;
        Object obj2;
        String str = (String) map.get("name");
        if (str == null) {
            if (map.containsKey("field_name")) {
                return Expression.field((String) map.get("field_name"));
            }
            Map map2 = (Map) map.get("args");
            if (map2 != null && map2.containsKey("field")) {
                return Expression.field((String) map2.get("field"));
            }
            C0522cg.m1952l("Expression must have a 'name' field");
            return null;
        }
        Map<String, Object> mapArgsOf = argsOf(map);
        byte b = -1;
        switch (str.hashCode()) {
            case -2141566821:
                if (str.equals("if_absent")) {
                    b = 0;
                }
                break;
            case -2060248300:
                if (str.equals("subtract")) {
                    b = 1;
                }
                break;
            case -1931279620:
                if (str.equals("array_reverse")) {
                    b = 2;
                }
                break;
            case -1729668166:
                if (str.equals("array_concat")) {
                    b = 3;
                }
                break;
            case -1700123460:
                if (str.equals("bit_left_shift")) {
                    b = 4;
                }
                break;
            case -1665911208:
                if (str.equals("timestamp_extract")) {
                    b = 5;
                }
                break;
            case -1649364962:
                if (str.equals("array_filter")) {
                    b = 6;
                }
                break;
            case -1481236596:
                if (str.equals("array_length")) {
                    b = 7;
                }
                break;
            case -1428469849:
                if (str.equals("array_contains_all")) {
                    b = 8;
                }
                break;
            case -1428469774:
                if (str.equals("array_contains_any")) {
                    b = 9;
                }
                break;
            case -1424585883:
                if (str.equals("array_sum")) {
                    b = 10;
                }
                break;
            case -1388790187:
                if (str.equals("bit_or")) {
                    b = 11;
                }
                break;
            case -1374681402:
                if (str.equals("greater_than")) {
                    b = 12;
                }
                break;
            case -1354795244:
                if (str.equals("concat")) {
                    b = 13;
                }
                break;
            case -1331463047:
                if (str.equals("divide")) {
                    b = 14;
                }
                break;
            case -1289358244:
                if (str.equals("exists")) {
                    b = 15;
                }
                break;
            case -1157837541:
                if (str.equals("as_boolean")) {
                    b = 16;
                }
                break;
            case -1106363674:
                if (str.equals(SessionDescription.ATTR_LENGTH)) {
                    b = 17;
                }
                break;
            case -1068784010:
                if (str.equals("modulo")) {
                    b = 18;
                }
                break;
            case -1049319678:
                if (str.equals("negate")) {
                    b = 19;
                }
                break;
            case -1006839410:
                if (str.equals("timestamp_diff")) {
                    b = 20;
                }
                break;
            case -995424086:
                if (str.equals("parent")) {
                    b = 21;
                }
                break;
            case -959868946:
                if (str.equals("is_absent")) {
                    b = 22;
                }
                break;
            case -946884697:
                if (str.equals("coalesce")) {
                    b = 23;
                }
                break;
            case -821242276:
                if (str.equals("collection_id")) {
                    b = 24;
                }
                break;
            case -736350609:
                if (str.equals("timestamp_truncate")) {
                    b = 25;
                }
                break;
            case -567811164:
                if (str.equals("constant")) {
                    b = 26;
                }
                break;
            case -354616291:
                if (str.equals("timestamp_subtract")) {
                    b = 27;
                }
                break;
            case -211894798:
                if (str.equals("to_lower_case")) {
                    b = 28;
                }
                break;
            case -198165395:
                if (str.equals("bit_right_shift")) {
                    b = 29;
                }
                break;
            case -102836315:
                if (str.equals("bit_and")) {
                    b = 30;
                }
                break;
            case -102823775:
                if (str.equals("bit_not")) {
                    b = 31;
                }
                break;
            case -102814167:
                if (str.equals("bit_xor")) {
                    b = 32;
                }
                break;
            case 3555:
                if (str.equals("or")) {
                    b = 33;
                }
                break;
            case 96370:
                if (str.equals("abs")) {
                    b = 34;
                }
                break;
            case 96417:
                if (str.equals("add")) {
                    b = 35;
                }
                break;
            case 96727:
                if (str.equals("and")) {
                    b = 36;
                }
                break;
            case 107868:
                if (str.equals("map")) {
                    b = 37;
                }
                break;
            case 109265:
                if (str.equals(CmcdConfiguration.KEY_NEXT_OBJECT_REQUEST)) {
                    b = 38;
                }
                break;
            case 109267:
                if (str.equals("not")) {
                    b = 39;
                }
                break;
            case 118875:
                if (str.equals("xor")) {
                    b = 40;
                }
                break;
            case 3267882:
                if (str.equals("join")) {
                    b = 41;
                }
                break;
            case 3392903:
                if (str.equals("null")) {
                    b = 42;
                }
                break;
            case 3568674:
                if (str.equals("trim")) {
                    b = 43;
                }
                break;
            case 92902992:
                if (str.equals("alias")) {
                    b = 44;
                }
                break;
            case 93090393:
                if (str.equals("array")) {
                    b = 45;
                }
                break;
            case 96757556:
                if (str.equals("equal")) {
                    b = 46;
                }
                break;
            case 97427706:
                if (str.equals("field")) {
                    b = 47;
                }
                break;
            case 103308942:
                if (str.equals("ltrim")) {
                    b = 48;
                }
                break;
            case 108850068:
                if (str.equals("rtrim")) {
                    b = 49;
                }
                break;
            case 109648666:
                if (str.equals("split")) {
                    b = 50;
                }
                break;
            case 111753907:
                if (str.equals("is_error")) {
                    b = 51;
                }
                break;
            case 128417030:
                if (str.equals("array_transform")) {
                    b = 52;
                }
                break;
            case 178797303:
                if (str.equals("map_keys")) {
                    b = 53;
                }
                break;
            case 202294665:
                if (str.equals("string_repeat")) {
                    b = 54;
                }
                break;
            case 332598065:
                if (str.equals("greater_than_or_equal")) {
                    b = 55;
                }
                break;
            case 336360805:
                if (str.equals("map_values")) {
                    b = 56;
                }
                break;
            case 365984903:
                if (str.equals("less_than")) {
                    b = 57;
                }
                break;
            case 506676927:
                if (str.equals("document_id")) {
                    b = 58;
                }
                break;
            case 530542161:
                if (str.equals("substring")) {
                    b = 59;
                }
                break;
            case 539262608:
                if (str.equals("less_than_or_equal")) {
                    b = 60;
                }
                break;
            case 554569320:
                if (str.equals("string_replace_all")) {
                    b = 61;
                }
                break;
            case 554582829:
                if (str.equals("string_replace_one")) {
                    b = 62;
                }
                break;
            case 653829668:
                if (str.equals("multiply")) {
                    b = 63;
                }
                break;
            case 837047795:
                if (str.equals("map_get")) {
                    b = 64;
                }
                break;
            case 1016965362:
                if (str.equals("array_transform_with_index")) {
                    b = 65;
                }
                break;
            case 1042361342:
                if (str.equals("document_id_from_ref")) {
                    b = 66;
                }
                break;
            case 1067265068:
                if (str.equals("array_slice")) {
                    b = 67;
                }
                break;
            case 1072237813:
                if (str.equals("array_concat_multiple")) {
                    b = 68;
                }
                break;
            case 1192226033:
                if (str.equals("to_upper_case")) {
                    b = 69;
                }
                break;
            case 1208131206:
                if (str.equals("conditional")) {
                    b = 70;
                }
                break;
            case 1459107942:
                if (str.equals("if_error")) {
                    b = 71;
                }
                break;
            case 1474409999:
                if (str.equals("document_matches")) {
                    b = 72;
                }
                break;
            case 1614662344:
                if (str.equals("not_equal")) {
                    b = 73;
                }
                break;
            case 1651375818:
                if (str.equals("switch_on")) {
                    b = 74;
                }
                break;
            case 1680938194:
                if (str.equals("string_index_of")) {
                    b = 75;
                }
                break;
            case 1709906793:
                if (str.equals("if_null")) {
                    b = 76;
                }
                break;
            case 1812340176:
                if (str.equals("current_timestamp")) {
                    b = 77;
                }
                break;
            case 2045728248:
                if (str.equals("timestamp_add")) {
                    b = 78;
                }
                break;
        }
        Object obj3 = "args";
        Object obj4 = "name";
        switch (b) {
            case 0:
                return Expression.ifAbsent(parseExpression((Map) mapArgsOf.get("expression")), parseExpression((Map) mapArgsOf.get("else")));
            case 1:
                return parseBinaryOperation(mapArgsOf, new C1700a(11));
            case 2:
                return Expression.arrayReverse(parseChild(mapArgsOf, "expression"));
            case 3:
                return Expression.arrayConcat(parseExpression((Map) mapArgsOf.get("first")), parseExpression((Map) mapArgsOf.get("second")), new Object[0]);
            case 4:
                return parseExpression((Map) mapArgsOf.get("expression")).bitLeftShift(parseExpression((Map) mapArgsOf.get("amount")));
            case 5:
                Map<String, Object> map3 = (Map) mapArgsOf.get(Constants.TIMESTAMP);
                Map<String, Object> map4 = (Map) mapArgsOf.get("part");
                Expression expression = parseExpression(map3);
                Expression expression2 = parseExpression(map4);
                if (!mapArgsOf.containsKey("timezone") || mapArgsOf.get("timezone") == null) {
                    return Expression.timestampExtract(expression, expression2);
                }
                Object obj5 = mapArgsOf.get("timezone");
                return obj5 instanceof String ? Expression.timestampExtractWithTimezone(expression, expression2, (String) obj5) : Expression.timestampExtractWithTimezone(expression, expression2, parseExpression((Map) obj5));
            case 6:
                Expression child = parseChild(mapArgsOf, "expression");
                String str2 = (String) mapArgsOf.get("alias");
                Map<String, Object> map5 = (Map) mapArgsOf.get("filter");
                if (str2 != null && map5 != null) {
                    return child.arrayFilter(str2, parseBooleanExpression(map5));
                }
                C0522cg.m1952l("array_filter requires alias and filter");
                return null;
            case 7:
                return Expression.arrayLength(parseChild(mapArgsOf, "expression"));
            case 8:
                return parseArrayContainsAll(mapArgsOf);
            case 9:
                return parseArrayContainsAny(mapArgsOf);
            case 10:
                return Expression.arraySum(parseChild(mapArgsOf, "expression"));
            case 11:
                return parseBinaryOperation(mapArgsOf, new C1700a(3));
            case 12:
            case 46:
            case FirestoreIndexValueWriter.INDEX_TYPE_MAP /* 55 */:
            case 57:
            case FirestoreIndexValueWriter.INDEX_TYPE_REFERENCE_SEGMENT /* 60 */:
            case 73:
                return parseBinaryComparisonNamed(str, mapArgsOf);
            case 13:
                List list = (List) mapArgsOf.get("expressions");
                if (list == null || list.size() < 2) {
                    C0522cg.m1952l("concat requires at least two expressions");
                    return null;
                }
                Expression expression3 = parseExpression((Map) list.get(0));
                Expression expression4 = parseExpression((Map) list.get(1));
                if (list.size() == 2) {
                    return Expression.concat(expression3, expression4, new Object[0]);
                }
                Object[] objArr = new Object[list.size() - 2];
                for (int i = 2; i < list.size(); i++) {
                    objArr[i - 2] = parseExpression((Map) list.get(i));
                }
                return Expression.concat(expression3, expression4, objArr);
            case 14:
                return parseBinaryOperation(mapArgsOf, new C1700a(13));
            case 15:
                return parseExists(mapArgsOf);
            case 16:
                return parseAsBoolean(mapArgsOf);
            case 17:
                return Expression.length(parseChild(mapArgsOf, "expression"));
            case 18:
                return parseBinaryOperation(mapArgsOf, new C1700a(1));
            case 19:
                return Expression.subtract(Expression.constant((Number) 0), parseChild(mapArgsOf, "expression"));
            case 20:
                Map<String, Object> map6 = (Map) mapArgsOf.get(TtmlNode.END);
                Map<String, Object> map7 = (Map) mapArgsOf.get(TtmlNode.START);
                Object obj6 = mapArgsOf.get("unit");
                Expression expression5 = parseExpression(map6);
                Expression expression6 = parseExpression(map7);
                return obj6 instanceof String ? Expression.timestampDiff(expression5, expression6, (String) obj6) : Expression.timestampDiff(expression5, expression6, parseExpression((Map) obj6));
            case 21:
                if (!mapArgsOf.containsKey("doc_ref")) {
                    return Expression.parent(parseChild(mapArgsOf, "expression"));
                }
                String str3 = (String) mapArgsOf.get("doc_ref");
                if (str3 != null) {
                    return Expression.parent(this.firestore.document(str3));
                }
                C0522cg.m1952l("parent requires 'doc_ref' argument");
                return null;
            case 22:
                return parseIsAbsent(mapArgsOf);
            case 23:
                return ExpressionHelpers.parseCoalesceExpression((List) mapArgsOf.get("expressions"), this);
            case 24:
                return Expression.collectionId(parseChild(mapArgsOf, "expression"));
            case 25:
                Map<String, Object> map8 = (Map) mapArgsOf.get(Constants.TIMESTAMP);
                String str4 = (String) mapArgsOf.get("unit");
                if (str4 != null) {
                    return Expression.timestampTruncate(parseExpression(map8), str4);
                }
                C0522cg.m1952l("timestamp_truncate requires 'unit'");
                return null;
            case 26:
                Object obj7 = mapArgsOf.get("value");
                if (obj7 instanceof Map) {
                    return Expression.constant(this.firestore.document((String) ((Map) obj7).get("path")));
                }
                return ExpressionHelpers.parseConstantValue(obj7);
            case 27:
                Map<String, Object> map9 = (Map) mapArgsOf.get(Constants.TIMESTAMP);
                String str5 = (String) mapArgsOf.get("unit");
                Map<String, Object> map10 = (Map) mapArgsOf.get("amount");
                if (str5 != null && map10 != null) {
                    return Expression.timestampSubtract(parseExpression(map9), Expression.constant(str5), parseExpression(map10));
                }
                C0522cg.m1952l("timestamp_subtract requires 'unit' and 'amount'");
                return null;
            case 28:
                return Expression.toLower(parseChild(mapArgsOf, "expression"));
            case 29:
                return parseExpression((Map) mapArgsOf.get("expression")).bitRightShift(parseExpression((Map) mapArgsOf.get("amount")));
            case 30:
                return parseBinaryOperation(mapArgsOf, new C1700a(2));
            case 31:
                return parseChild(mapArgsOf, "expression").bitNot();
            case 32:
                return parseBinaryOperation(mapArgsOf, new C1700a(4));
            case 33:
                return ExpressionHelpers.parseOrExpression((List) mapArgsOf.get("expressions"), this);
            case 34:
                return Expression.abs(parseChild(mapArgsOf, "expression"));
            case 35:
                return parseBinaryOperation(mapArgsOf, new C1700a(10));
            case 36:
                return ExpressionHelpers.parseAndExpression((List) mapArgsOf.get("expressions"), this);
            case 37:
                Map map11 = (Map) mapArgsOf.get("data");
                if (map11 == null) {
                    C0522cg.m1952l("map requires 'data'");
                    return null;
                }
                HashMap map12 = new HashMap();
                for (Map.Entry entry : map11.entrySet()) {
                    Object value = entry.getValue();
                    if (value instanceof Map) {
                        Map<String, Object> map13 = (Map) value;
                        obj2 = obj4;
                        if (map13.containsKey(obj2)) {
                            obj = obj3;
                            if (map13.containsKey(obj)) {
                                map12.put((String) entry.getKey(), parseExpression(map13));
                            }
                        } else {
                            obj = obj3;
                        }
                        map12.put((String) entry.getKey(), value);
                    } else {
                        obj = obj3;
                        obj2 = obj4;
                        map12.put((String) entry.getKey(), ExpressionHelpers.parseConstantValue(value));
                    }
                    obj4 = obj2;
                    obj3 = obj;
                }
                return Expression.map(map12);
            case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                return ExpressionHelpers.parseNorExpression((List) mapArgsOf.get("expressions"), this);
            case 39:
                return Expression.not(parseBooleanExpression((Map) mapArgsOf.get("expression")));
            case 40:
                return ExpressionHelpers.parseXorExpression((List) mapArgsOf.get("expressions"), this);
            case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                return Expression.join(parseExpression((Map) mapArgsOf.get("expression")), parseExpression((Map) mapArgsOf.get(TtmlNode.RUBY_DELIMITER)));
            case 42:
                return Expression.nullValue();
            case 43:
                return Expression.trim(parseChild(mapArgsOf, "expression"));
            case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                return parseExpression((Map) mapArgsOf.get("expression")).alias((String) mapArgsOf.get("alias"));
            case 45:
                List list2 = (List) mapArgsOf.get("elements");
                if (list2 == null) {
                    C0522cg.m1952l("array requires 'elements'");
                    return null;
                }
                Object[] objArr2 = new Object[list2.size()];
                for (int i2 = 0; i2 < list2.size(); i2++) {
                    Object obj8 = list2.get(i2);
                    if (obj8 instanceof Map) {
                        objArr2[i2] = parseExpression((Map) obj8);
                    } else {
                        objArr2[i2] = ExpressionHelpers.parseConstantValue(obj8);
                    }
                }
                return Expression.array((List<? extends Object>) Arrays.asList(objArr2));
            case 47:
                String str6 = (String) mapArgsOf.get("field");
                if (str6 != null) {
                    return Expression.field(str6);
                }
                C0522cg.m1952l("Field expression must have a 'field' argument");
                return null;
            case NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED /* 48 */:
                Expression child2 = parseChild(mapArgsOf, "expression");
                Map<String, Object> map14 = (Map) mapArgsOf.get("value");
                return map14 == null ? child2.ltrim() : child2.ltrimValue(parseExpression(map14));
            case 49:
                Expression child3 = parseChild(mapArgsOf, "expression");
                Map<String, Object> map15 = (Map) mapArgsOf.get("value");
                return map15 == null ? child3.rtrim() : child3.rtrimValue(parseExpression(map15));
            case 50:
                return Expression.split(parseExpression((Map) mapArgsOf.get("expression")), parseExpression((Map) mapArgsOf.get(TtmlNode.RUBY_DELIMITER)));
            case 51:
                return parseIsError(mapArgsOf);
            case 52:
                Expression child4 = parseChild(mapArgsOf, "expression");
                String str7 = (String) mapArgsOf.get("element_alias");
                Map<String, Object> map16 = (Map) mapArgsOf.get("transform");
                if (str7 != null && map16 != null) {
                    return child4.arrayTransform(str7, parseExpression(map16));
                }
                C0522cg.m1952l("array_transform requires element_alias and transform");
                return null;
            case FirestoreIndexValueWriter.INDEX_TYPE_VECTOR /* 53 */:
                return Expression.mapKeys(parseChild(mapArgsOf, "expression"));
            case 54:
                return parseChild(mapArgsOf, "expression").stringRepeat(parseChild(mapArgsOf, "repetitions"));
            case 56:
                return Expression.mapValues(parseChild(mapArgsOf, "expression"));
            case 58:
                return Expression.documentId(parseChild(mapArgsOf, "expression"));
            case 59:
                Map<String, Object> map17 = (Map) mapArgsOf.get("expression");
                Map<String, Object> map18 = (Map) mapArgsOf.get(TtmlNode.START);
                Map<String, Object> map19 = (Map) mapArgsOf.get(TtmlNode.END);
                Expression expression7 = parseExpression(map17);
                Expression expression8 = parseExpression(map18);
                return Expression.substring(expression7, expression8, Expression.subtract(parseExpression(map19), expression8));
            case 61:
                return parseChild(mapArgsOf, "expression").stringReplaceAll(parseChild(mapArgsOf, "find"), parseChild(mapArgsOf, "replacement"));
            case 62:
                return parseChild(mapArgsOf, "expression").stringReplaceOne(parseChild(mapArgsOf, "find"), parseChild(mapArgsOf, "replacement"));
            case 63:
                return parseBinaryOperation(mapArgsOf, new C1700a(12));
            case 64:
                return Expression.mapGet(parseExpression((Map) mapArgsOf.get("map")), parseExpression((Map) mapArgsOf.get(Constants.KEY)));
            case 65:
                Expression child5 = parseChild(mapArgsOf, "expression");
                String str8 = (String) mapArgsOf.get("element_alias");
                String str9 = (String) mapArgsOf.get("index_alias");
                Map<String, Object> map20 = (Map) mapArgsOf.get("transform");
                if (str8 != null && str9 != null && map20 != null) {
                    return child5.arrayTransformWithIndex(str8, str9, parseExpression(map20));
                }
                C0522cg.m1952l("array_transform_with_index requires element_alias, index_alias, and transform");
                return null;
            case 66:
                String str10 = (String) mapArgsOf.get("doc_ref");
                if (str10 != null) {
                    return Expression.documentId(this.firestore.document(str10));
                }
                C0522cg.m1952l("document_id_from_ref requires 'doc_ref' argument");
                return null;
            case MdtaMetadataEntry.TYPE_INDICATOR_INT32 /* 67 */:
                Expression child6 = parseChild(mapArgsOf, "expression");
                Expression child7 = parseChild(mapArgsOf, "offset");
                Map<String, Object> map21 = (Map) mapArgsOf.get(SessionDescription.ATTR_LENGTH);
                return map21 == null ? child6.arraySliceToEnd(child7) : child6.arraySlice(child7, parseExpression(map21));
            case 68:
                List list3 = (List) mapArgsOf.get("arrays");
                if (list3 == null || list3.size() < 2) {
                    C0522cg.m1952l("array_concat_multiple requires at least two arrays");
                    return null;
                }
                int i3 = 0;
                Expression expressionArrayConcat = Expression.arrayConcat(parseExpression((Map) list3.get(0)), parseExpression((Map) list3.get(1)), new Object[0]);
                int i4 = 2;
                while (i4 < list3.size()) {
                    expressionArrayConcat = expressionArrayConcat.arrayConcat(parseExpression((Map) list3.get(i4)), new Object[i3]);
                    i4++;
                    i3 = 0;
                }
                return expressionArrayConcat;
            case 69:
                return Expression.toUpper(parseChild(mapArgsOf, "expression"));
            case 70:
                return Expression.conditional(parseBooleanExpression((Map) mapArgsOf.get("condition")), parseExpression((Map) mapArgsOf.get("then")), parseExpression((Map) mapArgsOf.get("else")));
            case TsExtractor.TS_SYNC_BYTE /* 71 */:
                return Expression.ifError(parseExpression((Map) mapArgsOf.get("expression")), parseExpression((Map) mapArgsOf.get("catch")));
            case 72:
                return parseDocumentMatches(mapArgsOf);
            case 74:
                return ExpressionHelpers.parseSwitchOnExpression((List) mapArgsOf.get("expressions"), this);
            case MdtaMetadataEntry.TYPE_INDICATOR_8_BIT_UNSIGNED_INT /* 75 */:
                return parseChild(mapArgsOf, "expression").stringIndexOf(parseChild(mapArgsOf, "search"));
            case 76:
                return Expression.ifNull(parseExpression((Map) mapArgsOf.get("expression")), parseExpression((Map) mapArgsOf.get("replacement")));
            case 77:
                return Expression.currentTimestamp();
            case MdtaMetadataEntry.TYPE_INDICATOR_UNSIGNED_INT64 /* 78 */:
                Map<String, Object> map22 = (Map) mapArgsOf.get(Constants.TIMESTAMP);
                String str11 = (String) mapArgsOf.get("unit");
                Map<String, Object> map23 = (Map) mapArgsOf.get("amount");
                if (str11 != null && map23 != null) {
                    return Expression.timestampAdd(parseExpression(map22), Expression.constant(str11), parseExpression(map23));
                }
                C0522cg.m1952l("timestamp_add requires 'unit' and 'amount'");
                return null;
            default:
                Log.w(TAG, "Unsupported expression type: ".concat(str));
                a34.m138k("Expression type not yet implemented: ".concat(str));
                return null;
        }
    }

    public Selectable parseSelectable(Map<String, Object> map) {
        Expression expression = parseExpression(map);
        if (expression instanceof Selectable) {
            return (Selectable) expression;
        }
        a73.m205p(map.get("name"), "Expression must be a Selectable (Field or AliasedExpression). Got: ");
        return null;
    }
}
