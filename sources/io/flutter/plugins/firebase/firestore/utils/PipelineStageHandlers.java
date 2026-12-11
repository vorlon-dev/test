package io.flutter.plugins.firebase.firestore.utils;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Pipeline;
import com.google.firebase.firestore.pipeline.AggregateStage;
import com.google.firebase.firestore.pipeline.AliasedAggregate;
import com.google.firebase.firestore.pipeline.Expression;
import com.google.firebase.firestore.pipeline.Field;
import com.google.firebase.firestore.pipeline.FindNearestOptions;
import com.google.firebase.firestore.pipeline.FindNearestStage;
import com.google.firebase.firestore.pipeline.Ordering;
import com.google.firebase.firestore.pipeline.SampleStage;
import com.google.firebase.firestore.pipeline.SearchStage;
import com.google.firebase.firestore.pipeline.Selectable;
import com.google.firebase.firestore.pipeline.UnnestOptions;
import java.util.List;
import java.util.Map;
import p000.C0522cg;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
class PipelineStageHandlers {
    private final ExpressionParsers parsers;

    public PipelineStageHandlers(ExpressionParsers expressionParsers) {
        this.parsers = expressionParsers;
    }

    private Pipeline handleAddFields(Pipeline pipeline, Map<String, Object> map) {
        List list = (List) map.get("expressions");
        if (list == null || list.isEmpty()) {
            C0522cg.m1952l("'add_fields' requires at least one expression");
            return null;
        }
        Selectable selectable = this.parsers.parseSelectable((Map) list.get(0));
        if (list.size() == 1) {
            return pipeline.addFields(selectable, new Selectable[0]);
        }
        Selectable[] selectableArr = new Selectable[list.size() - 1];
        for (int i = 1; i < list.size(); i++) {
            selectableArr[i - 1] = this.parsers.parseSelectable((Map) list.get(i));
        }
        return pipeline.addFields(selectable, selectableArr);
    }

    private Pipeline handleAggregate(Pipeline pipeline, Map<String, Object> map) {
        List list = (List) map.get("aggregate_functions");
        if (list == null || list.isEmpty()) {
            C0522cg.m1952l("'aggregate' requires at least one aggregate function");
            return null;
        }
        AliasedAggregate aliasedAggregate = this.parsers.parseAliasedAggregate((Map) list.get(0));
        if (list.size() == 1) {
            return pipeline.aggregate(aliasedAggregate, new AliasedAggregate[0]);
        }
        AliasedAggregate[] aliasedAggregateArr = new AliasedAggregate[list.size() - 1];
        for (int i = 1; i < list.size(); i++) {
            aliasedAggregateArr[i - 1] = this.parsers.parseAliasedAggregate((Map) list.get(i));
        }
        return pipeline.aggregate(aliasedAggregate, aliasedAggregateArr);
    }

    private Pipeline handleAggregateWithOptions(Pipeline pipeline, Map<String, Object> map) {
        AggregateStage aggregateStage = this.parsers.parseAggregateStage((Map) map.get("aggregate_stage"));
        Map<String, Object> map2 = (Map) map.get("options");
        return (map2 == null || map2.isEmpty()) ? pipeline.aggregate(aggregateStage) : pipeline.aggregate(aggregateStage, this.parsers.parseAggregateOptions(map2));
    }

    private Pipeline handleDistinct(Pipeline pipeline, Map<String, Object> map) {
        List list = (List) map.get("expressions");
        if (list == null || list.isEmpty()) {
            C0522cg.m1952l("'distinct' requires at least one expression");
            return null;
        }
        Selectable selectable = this.parsers.parseSelectable((Map) list.get(0));
        if (list.size() == 1) {
            return pipeline.distinct(selectable, new Object[0]);
        }
        Object[] objArr = new Object[list.size() - 1];
        for (int i = 1; i < list.size(); i++) {
            objArr[i - 1] = this.parsers.parseExpression((Map) list.get(i));
        }
        return pipeline.distinct(selectable, objArr);
    }

    private Pipeline handleFindNearest(Pipeline pipeline, Map<String, Object> map) {
        String str = (String) map.get("vector_field");
        List list = (List) map.get("vector_value");
        String str2 = (String) map.get("distance_measure");
        Number number = (Number) map.get("limit");
        if (str2 == null) {
            C0522cg.m1952l("'find_nearest' requires a 'distance_measure' argument");
            return null;
        }
        FindNearestStage.DistanceMeasure distanceMeasure = this.parsers.parseDistanceMeasure(str2);
        double[] dArr = new double[list.size()];
        for (int i = 0; i < list.size(); i++) {
            dArr[i] = ((Number) list.get(i)).doubleValue();
        }
        return number != null ? pipeline.findNearest(str, Expression.vector(dArr), distanceMeasure, new FindNearestOptions().withLimit(number.intValue())) : pipeline.findNearest(Expression.field(str), dArr, distanceMeasure);
    }

    private Pipeline handleLimit(Pipeline pipeline, Map<String, Object> map) {
        return pipeline.limit(((Number) map.get("limit")).intValue());
    }

    private Pipeline handleOffset(Pipeline pipeline, Map<String, Object> map) {
        return pipeline.offset(((Number) map.get("offset")).intValue());
    }

    private Pipeline handleRemoveFields(Pipeline pipeline, Map<String, Object> map) {
        List list = (List) map.get("field_paths");
        if (list == null || list.isEmpty()) {
            C0522cg.m1952l("'remove_fields' requires at least one field path");
            return null;
        }
        Field field = Expression.field((String) list.get(0));
        if (list.size() == 1) {
            return pipeline.removeFields(field, new Field[0]);
        }
        Field[] fieldArr = new Field[list.size() - 1];
        for (int i = 1; i < list.size(); i++) {
            fieldArr[i - 1] = Expression.field((String) list.get(i));
        }
        return pipeline.removeFields(field, fieldArr);
    }

    private Pipeline handleReplaceWith(Pipeline pipeline, Map<String, Object> map) {
        return pipeline.replaceWith(this.parsers.parseExpression((Map) map.get("expression")));
    }

    private Pipeline handleSample(Pipeline pipeline, Map<String, Object> map) {
        return "percentage".equals((String) map.get("type")) ? pipeline.sample(SampleStage.withPercentage(((Number) map.get("value")).doubleValue())) : pipeline.sample(SampleStage.withDocLimit(((Number) map.get("value")).intValue()));
    }

    private Pipeline handleSearch(Pipeline pipeline, Map<String, Object> map) {
        SearchStage searchStageWithQuery;
        if (map == null) {
            C0522cg.m1952l("'search' requires arguments");
            return null;
        }
        String str = (String) map.get("query_type");
        Object obj = map.get("query");
        if ("string".equals(str)) {
            searchStageWithQuery = SearchStage.withQuery((String) obj);
        } else {
            if (!"expression".equals(str)) {
                C0522cg.m1952l("'search' requires query_type to be either 'string' or 'expression'");
                return null;
            }
            searchStageWithQuery = SearchStage.withQuery(this.parsers.parseBooleanExpression((Map) obj));
        }
        List list = (List) map.get("sort");
        if (list != null && !list.isEmpty()) {
            Ordering ordering = parseOrdering((Map) list.get(0));
            if (list.size() == 1) {
                searchStageWithQuery = searchStageWithQuery.withSort(ordering, new Ordering[0]);
            } else {
                Ordering[] orderingArr = new Ordering[list.size() - 1];
                for (int i = 1; i < list.size(); i++) {
                    orderingArr[i - 1] = parseOrdering((Map) list.get(i));
                }
                searchStageWithQuery = searchStageWithQuery.withSort(ordering, orderingArr);
            }
        }
        List list2 = (List) map.get("add_fields");
        if (list2 != null && !list2.isEmpty()) {
            Selectable selectable = this.parsers.parseSelectable((Map) list2.get(0));
            if (list2.size() == 1) {
                searchStageWithQuery = searchStageWithQuery.withAddFields(selectable, new Selectable[0]);
            } else {
                Selectable[] selectableArr = new Selectable[list2.size() - 1];
                for (int i2 = 1; i2 < list2.size(); i2++) {
                    selectableArr[i2 - 1] = this.parsers.parseSelectable((Map) list2.get(i2));
                }
                searchStageWithQuery = searchStageWithQuery.withAddFields(selectable, selectableArr);
            }
        }
        String str2 = (String) map.get("language_code");
        if (str2 != null) {
            searchStageWithQuery = searchStageWithQuery.withLanguageCode(str2);
        }
        Number number = (Number) map.get("limit");
        if (number != null) {
            searchStageWithQuery = searchStageWithQuery.withLimit(number.longValue());
        }
        Number number2 = (Number) map.get("offset");
        if (number2 != null) {
            searchStageWithQuery = searchStageWithQuery.withOffset(number2.longValue());
        }
        Number number3 = (Number) map.get("retrieval_depth");
        if (number3 != null) {
            searchStageWithQuery = searchStageWithQuery.withRetrievalDepth(number3.longValue());
        }
        return pipeline.search(searchStageWithQuery);
    }

    private Pipeline handleSelect(Pipeline pipeline, Map<String, Object> map) {
        List list = (List) map.get("expressions");
        if (list == null || list.isEmpty()) {
            C0522cg.m1952l("'select' requires at least one expression");
            return null;
        }
        Selectable selectable = this.parsers.parseSelectable((Map) list.get(0));
        if (list.size() == 1) {
            return pipeline.select(selectable, new Object[0]);
        }
        Object[] objArr = new Object[list.size() - 1];
        for (int i = 1; i < list.size(); i++) {
            objArr[i - 1] = this.parsers.parseExpression((Map) list.get(i));
        }
        return pipeline.select(selectable, objArr);
    }

    private Pipeline handleSort(Pipeline pipeline, Map<String, Object> map) {
        List list = (List) map.get("orderings");
        if (list == null || list.isEmpty()) {
            C0522cg.m1952l("'sort' requires at least one ordering");
            return null;
        }
        Map map2 = (Map) list.get(0);
        Expression expression = this.parsers.parseExpression((Map) map2.get("expression"));
        Ordering orderingAscending = "asc".equals((String) map2.get("order_direction")) ? expression.ascending() : expression.descending();
        if (list.size() == 1) {
            return pipeline.sort(orderingAscending, new Ordering[0]);
        }
        Ordering[] orderingArr = new Ordering[list.size() - 1];
        for (int i = 1; i < list.size(); i++) {
            Map map3 = (Map) list.get(i);
            Expression expression2 = this.parsers.parseExpression((Map) map3.get("expression"));
            orderingArr[i - 1] = "asc".equals((String) map3.get("order_direction")) ? expression2.ascending() : expression2.descending();
        }
        return pipeline.sort(orderingAscending, orderingArr);
    }

    private Pipeline handleUnion(Pipeline pipeline, Map<String, Object> map, FirebaseFirestore firebaseFirestore) {
        List list = (List) map.get("pipeline");
        if (list != null && !list.isEmpty()) {
            return pipeline.union(PipelineParser.buildPipeline(firebaseFirestore, list));
        }
        C0522cg.m1952l("'union' requires a non-empty 'pipeline' argument");
        return null;
    }

    private Pipeline handleUnnest(Pipeline pipeline, Map<String, Object> map) {
        Selectable selectable = this.parsers.parseSelectable((Map) map.get("expression"));
        String str = (String) map.get("index_field");
        return str != null ? pipeline.unnest(selectable, new UnnestOptions().withIndexField(str)) : pipeline.unnest(selectable);
    }

    private Pipeline handleWhere(Pipeline pipeline, Map<String, Object> map) {
        return pipeline.where(this.parsers.parseBooleanExpression((Map) map.get("expression")));
    }

    private Ordering parseOrdering(Map<String, Object> map) {
        Expression expression = this.parsers.parseExpression((Map) map.get("expression"));
        return "asc".equals((String) map.get("order_direction")) ? expression.ascending() : expression.descending();
    }

    public Pipeline applyStage(Pipeline pipeline, String str, Map<String, Object> map, FirebaseFirestore firebaseFirestore) {
        str.getClass();
        switch (str) {
            case "offset":
                return handleOffset(pipeline, map);
            case "sample":
                return handleSample(pipeline, map);
            case "search":
                return handleSearch(pipeline, map);
            case "select":
                return handleSelect(pipeline, map);
            case "unnest":
                return handleUnnest(pipeline, map);
            case "find_nearest":
                return handleFindNearest(pipeline, map);
            case "sort":
                return handleSort(pipeline, map);
            case "limit":
                return handleLimit(pipeline, map);
            case "union":
                return handleUnion(pipeline, map, firebaseFirestore);
            case "where":
                return handleWhere(pipeline, map);
            case "aggregate":
                return handleAggregate(pipeline, map);
            case "distinct":
                return handleDistinct(pipeline, map);
            case "replace_with":
                return handleReplaceWith(pipeline, map);
            case "remove_fields":
                return handleRemoveFields(pipeline, map);
            case "add_fields":
                return handleAddFields(pipeline, map);
            case "aggregate_with_options":
                return handleAggregateWithOptions(pipeline, map);
            default:
                C0522cg.m1952l("Unknown pipeline stage: ".concat(str));
                return null;
        }
    }
}
