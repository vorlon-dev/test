package com.google.firebase.firestore;

import com.google.firebase.firestore.util.Preconditions;
import com.google.firestore.p005v1.Value;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import p000.C0522cg;
import p000.C2727r2;
import p000.qg1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class AggregateQuerySnapshot {
    private final Map<String, Value> data;
    private final AggregateQuery query;

    public AggregateQuerySnapshot(AggregateQuery aggregateQuery, Map<String, Value> map) {
        Preconditions.checkNotNull(aggregateQuery);
        this.query = aggregateQuery;
        this.data = map;
    }

    private <T> T castTypedValue(Object obj, AggregateField aggregateField, Class<T> cls) {
        if (obj == null) {
            return null;
        }
        if (cls.isInstance(obj)) {
            return cls.cast(obj);
        }
        C2727r2.m9444c("AggregateField '", aggregateField.getAlias(), "' is not a ", cls.getName());
        return null;
    }

    public static AggregateQuerySnapshot createWithCount(AggregateQuery aggregateQuery, long j) {
        return new AggregateQuerySnapshot(aggregateQuery, Collections.singletonMap(AggregateField.count().getAlias(), Value.newBuilder().setIntegerValue(j).build()));
    }

    private Object getInternal(AggregateField aggregateField) {
        if (this.data.containsKey(aggregateField.getAlias())) {
            return new UserDataWriter(this.query.getQuery().firestore, DocumentSnapshot.ServerTimestampBehavior.DEFAULT).convertValue(this.data.get(aggregateField.getAlias()));
        }
        C0522cg.m1950j("'", aggregateField.getOperator(), "(", aggregateField.getFieldPath(), ")' was not requested in the aggregation query.");
        return null;
    }

    private <T> T getTypedValue(AggregateField aggregateField, Class<T> cls) {
        return (T) castTypedValue(getInternal(aggregateField), aggregateField, cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AggregateQuerySnapshot)) {
            return false;
        }
        AggregateQuerySnapshot aggregateQuerySnapshot = (AggregateQuerySnapshot) obj;
        return this.query.equals(aggregateQuerySnapshot.query) && this.data.equals(aggregateQuerySnapshot.data);
    }

    public long get(AggregateField.CountAggregateField countAggregateField) {
        Long l = getLong(countAggregateField);
        if (l != null) {
            return l.longValue();
        }
        qg1.m9208p(countAggregateField.getAlias(), " is null", "RunAggregationQueryResponse alias ");
        return 0L;
    }

    public long getCount() {
        return get(AggregateField.count());
    }

    public Double getDouble(AggregateField aggregateField) {
        Number number = (Number) getTypedValue(aggregateField, Number.class);
        if (number != null) {
            return Double.valueOf(number.doubleValue());
        }
        return null;
    }

    public Long getLong(AggregateField aggregateField) {
        Number number = (Number) getTypedValue(aggregateField, Number.class);
        if (number != null) {
            return Long.valueOf(number.longValue());
        }
        return null;
    }

    public AggregateQuery getQuery() {
        return this.query;
    }

    public int hashCode() {
        return Objects.hash(this.query, this.data);
    }

    public Object get(AggregateField aggregateField) {
        return getInternal(aggregateField);
    }

    public Double get(AggregateField.AverageAggregateField averageAggregateField) {
        return getDouble(averageAggregateField);
    }
}
