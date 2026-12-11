package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.model.Values;
import com.google.firestore.p005v1.Value;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p000.j10;
import p000.jh2;
import p000.nz1;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class GenericArg {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class AggregateArg extends GenericArg {
        private final AggregateFunction aggregate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AggregateArg(AggregateFunction aggregateFunction) {
            super(null);
            aggregateFunction.getClass();
            this.aggregate = aggregateFunction;
        }

        public static /* synthetic */ AggregateArg copy$default(AggregateArg aggregateArg, AggregateFunction aggregateFunction, int i, Object obj) {
            if ((i & 1) != 0) {
                aggregateFunction = aggregateArg.aggregate;
            }
            return aggregateArg.copy(aggregateFunction);
        }

        public final AggregateFunction component1() {
            return this.aggregate;
        }

        public final AggregateArg copy(AggregateFunction aggregateFunction) {
            aggregateFunction.getClass();
            return new AggregateArg(aggregateFunction);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AggregateArg) && nz1.m7903b(this.aggregate, ((AggregateArg) obj).aggregate);
        }

        public final AggregateFunction getAggregate() {
            return this.aggregate;
        }

        public int hashCode() {
            return this.aggregate.hashCode();
        }

        @Override // com.google.firebase.firestore.pipeline.GenericArg
        public Value toProto(UserDataReader userDataReader) {
            userDataReader.getClass();
            return this.aggregate.toProto$com_google_firebase_firebase_firestore(userDataReader);
        }

        public String toString() {
            return "AggregateArg(aggregate=" + this.aggregate + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class ExprArg extends GenericArg {
        private final Expression expr;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExprArg(Expression expression) {
            super(null);
            expression.getClass();
            this.expr = expression;
        }

        public static /* synthetic */ ExprArg copy$default(ExprArg exprArg, Expression expression, int i, Object obj) {
            if ((i & 1) != 0) {
                expression = exprArg.expr;
            }
            return exprArg.copy(expression);
        }

        public final Expression component1() {
            return this.expr;
        }

        public final ExprArg copy(Expression expression) {
            expression.getClass();
            return new ExprArg(expression);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ExprArg) && nz1.m7903b(this.expr, ((ExprArg) obj).expr);
        }

        public final Expression getExpr() {
            return this.expr;
        }

        public int hashCode() {
            return this.expr.hashCode();
        }

        @Override // com.google.firebase.firestore.pipeline.GenericArg
        public Value toProto(UserDataReader userDataReader) {
            userDataReader.getClass();
            return this.expr.toProto$com_google_firebase_firebase_firestore(userDataReader);
        }

        public String toString() {
            return "ExprArg(expr=" + this.expr + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class ListArg extends GenericArg {
        private final List<GenericArg> args;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ListArg(List<? extends GenericArg> list) {
            super(null);
            list.getClass();
            this.args = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ListArg copy$default(ListArg listArg, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = listArg.args;
            }
            return listArg.copy(list);
        }

        public final List<GenericArg> component1() {
            return this.args;
        }

        public final ListArg copy(List<? extends GenericArg> list) {
            list.getClass();
            return new ListArg(list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ListArg) && nz1.m7903b(this.args, ((ListArg) obj).args);
        }

        public final List<GenericArg> getArgs() {
            return this.args;
        }

        public int hashCode() {
            return this.args.hashCode();
        }

        @Override // com.google.firebase.firestore.pipeline.GenericArg
        public Value toProto(UserDataReader userDataReader) {
            userDataReader.getClass();
            List<GenericArg> list = this.args;
            ArrayList arrayList = new ArrayList(j10.m6215t0(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((GenericArg) it.next()).toProto(userDataReader));
            }
            return Values.encodeValue(arrayList);
        }

        public String toString() {
            return "ListArg(args=" + this.args + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class MapArg extends GenericArg {
        private final Map<String, GenericArg> args;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MapArg(Map<String, ? extends GenericArg> map) {
            super(null);
            map.getClass();
            this.args = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MapArg copy$default(MapArg mapArg, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                map = mapArg.args;
            }
            return mapArg.copy(map);
        }

        public final Map<String, GenericArg> component1() {
            return this.args;
        }

        public final MapArg copy(Map<String, ? extends GenericArg> map) {
            map.getClass();
            return new MapArg(map);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MapArg) && nz1.m7903b(this.args, ((MapArg) obj).args);
        }

        public final Map<String, GenericArg> getArgs() {
            return this.args;
        }

        public int hashCode() {
            return this.args.hashCode();
        }

        @Override // com.google.firebase.firestore.pipeline.GenericArg
        public Value toProto(UserDataReader userDataReader) {
            userDataReader.getClass();
            Map<String, GenericArg> map = this.args;
            LinkedHashMap linkedHashMap = new LinkedHashMap(jh2.m6505K(map.size()));
            Iterator<T> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), ((GenericArg) entry.getValue()).toProto(userDataReader));
            }
            return Values.encodeValue(linkedHashMap);
        }

        public String toString() {
            return "MapArg(args=" + this.args + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class OrderingArg extends GenericArg {
        private final Ordering ordering;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrderingArg(Ordering ordering) {
            super(null);
            ordering.getClass();
            this.ordering = ordering;
        }

        public static /* synthetic */ OrderingArg copy$default(OrderingArg orderingArg, Ordering ordering, int i, Object obj) {
            if ((i & 1) != 0) {
                ordering = orderingArg.ordering;
            }
            return orderingArg.copy(ordering);
        }

        public final Ordering component1() {
            return this.ordering;
        }

        public final OrderingArg copy(Ordering ordering) {
            ordering.getClass();
            return new OrderingArg(ordering);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OrderingArg) && nz1.m7903b(this.ordering, ((OrderingArg) obj).ordering);
        }

        public final Ordering getOrdering() {
            return this.ordering;
        }

        public int hashCode() {
            return this.ordering.hashCode();
        }

        @Override // com.google.firebase.firestore.pipeline.GenericArg
        public Value toProto(UserDataReader userDataReader) {
            userDataReader.getClass();
            return this.ordering.toProto$com_google_firebase_firebase_firestore(userDataReader);
        }

        public String toString() {
            return "OrderingArg(ordering=" + this.ordering + ')';
        }
    }

    public /* synthetic */ GenericArg(si0 si0Var) {
        this();
    }

    public abstract Value toProto(UserDataReader userDataReader);

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final GenericArg from(Object obj) {
            if (obj instanceof AggregateFunction) {
                return new AggregateArg((AggregateFunction) obj);
            }
            if (obj instanceof Ordering) {
                return new OrderingArg((Ordering) obj);
            }
            if (!(obj instanceof Map)) {
                if (!(obj instanceof List)) {
                    return new ExprArg(Expression.Companion.toExprOrConstant$com_google_firebase_firebase_firestore(obj));
                }
                Iterable iterable = (Iterable) obj;
                ArrayList arrayList = new ArrayList(j10.m6215t0(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(from(it.next()));
                }
                return new ListArg(arrayList);
            }
            Set<Map.Entry> setEntrySet = ((Map) obj).entrySet();
            int iM6505K = jh2.m6505K(j10.m6215t0(setEntrySet, 10));
            if (iM6505K < 16) {
                iM6505K = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iM6505K);
            for (Map.Entry entry : setEntrySet) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                key.getClass();
                linkedHashMap.put((String) key, GenericArg.Companion.from(value));
            }
            return new MapArg(linkedHashMap);
        }

        private Companion() {
        }
    }

    private GenericArg() {
    }
}
