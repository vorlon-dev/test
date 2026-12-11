package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.model.Values;
import com.google.firestore.p005v1.Value;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p000.AbstractC2606oe;
import p000.c93;
import p000.jh2;
import p000.lu2;
import p000.nr0;
import p000.nz1;
import p000.qg1;
import p000.qw3;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class AggregateStage extends Stage<AggregateStage> {
    public static final Companion Companion = new Companion(null);
    private final Map<String, AggregateFunction> accumulators;
    private final Map<String, Expression> groups;

    /* JADX WARN: Multi-variable type inference failed */
    private AggregateStage(Map<String, AggregateFunction> map, Map<String, ? extends Expression> map2, InternalOptions internalOptions) {
        super("aggregate", internalOptions, null);
        this.accumulators = map;
        this.groups = map2;
    }

    public static final AggregateStage withAccumulators(AliasedAggregate aliasedAggregate, AliasedAggregate... aliasedAggregateArr) {
        return Companion.withAccumulators(aliasedAggregate, aliasedAggregateArr);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public qw3 args$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        Map<String, AggregateFunction> map = this.accumulators;
        LinkedHashMap linkedHashMap = new LinkedHashMap(jh2.m6505K(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), ((AggregateFunction) entry.getValue()).toProto$com_google_firebase_firebase_firestore(userDataReader));
        }
        Value valueEncodeValue = Values.encodeValue(linkedHashMap);
        Map<String, Expression> map2 = this.groups;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(jh2.m6505K(map2.size()));
        Iterator<T> it2 = map2.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it2.next();
            linkedHashMap2.put(entry2.getKey(), ((Expression) entry2.getValue()).toProto$com_google_firebase_firebase_firestore(userDataReader));
        }
        return AbstractC2606oe.m8078d(new Value[]{valueEncodeValue, Values.encodeValue(linkedHashMap2)});
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public String canonicalId$com_google_firebase_firebase_firestore() {
        throw new lu2("An operation is not implemented: Not yet implemented");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AggregateStage)) {
            return false;
        }
        AggregateStage aggregateStage = (AggregateStage) obj;
        return nz1.m7903b(this.accumulators, aggregateStage.accumulators) && nz1.m7903b(this.groups, aggregateStage.groups) && nz1.m7903b(getOptions$com_google_firebase_firebase_firestore(), aggregateStage.getOptions$com_google_firebase_firebase_firestore());
    }

    public int hashCode() {
        return getOptions$com_google_firebase_firebase_firestore().hashCode() + ((this.groups.hashCode() + (this.accumulators.hashCode() * 31)) * 31);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public AggregateStage self$com_google_firebase_firebase_firestore(InternalOptions internalOptions) {
        internalOptions.getClass();
        return new AggregateStage(this.accumulators, this.groups, internalOptions);
    }

    public final AggregateStage withGroups(Selectable selectable, Object... objArr) {
        selectable.getClass();
        objArr.getClass();
        Selectable.Companion companion = Selectable.Companion;
        ArrayList<Selectable> arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList.add(companion.toSelectable(obj));
        }
        Map mapSingletonMap = Collections.singletonMap(selectable.getAlias$com_google_firebase_firebase_firestore(), selectable.getExpr$com_google_firebase_firebase_firestore());
        mapSingletonMap.getClass();
        for (Selectable selectable2 : arrayList) {
            if (mapSingletonMap.containsKey(selectable2.getAlias$com_google_firebase_firebase_firestore())) {
                qg1.m9211t(selectable2.getAlias$com_google_firebase_firebase_firestore(), "Duplicate alias: '");
                return null;
            }
            mapSingletonMap = jh2.m6509O(mapSingletonMap, new c93(selectable2.getAlias$com_google_firebase_firebase_firestore(), selectable2.getExpr$com_google_firebase_firebase_firestore()));
        }
        return new AggregateStage(this.accumulators, mapSingletonMap, getOptions$com_google_firebase_firebase_firestore());
    }

    public final AggregateStage withOptions$com_google_firebase_firebase_firestore(AggregateOptions aggregateOptions) {
        aggregateOptions.getClass();
        return new AggregateStage(this.accumulators, this.groups, aggregateOptions.getOptions$com_google_firebase_firebase_firestore());
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final AggregateStage withAccumulators(AliasedAggregate aliasedAggregate, AliasedAggregate... aliasedAggregateArr) {
            aliasedAggregate.getClass();
            aliasedAggregateArr.getClass();
            Map mapSingletonMap = Collections.singletonMap(aliasedAggregate.getAlias$com_google_firebase_firebase_firestore(), aliasedAggregate.getExpr$com_google_firebase_firebase_firestore());
            mapSingletonMap.getClass();
            int length = aliasedAggregateArr.length;
            int i = 0;
            while (true) {
                si0 si0Var = null;
                if (i >= length) {
                    return new AggregateStage(mapSingletonMap, si0Var);
                }
                AliasedAggregate aliasedAggregate2 = aliasedAggregateArr[i];
                if (mapSingletonMap.containsKey(aliasedAggregate2.getAlias$com_google_firebase_firebase_firestore())) {
                    qg1.m9211t(aliasedAggregate2.getAlias$com_google_firebase_firebase_firestore(), "Duplicate alias: '");
                    return null;
                }
                mapSingletonMap = jh2.m6509O(mapSingletonMap, new c93(aliasedAggregate2.getAlias$com_google_firebase_firebase_firestore(), aliasedAggregate2.getExpr$com_google_firebase_firebase_firestore()));
                i++;
            }
        }

        private Companion() {
        }
    }

    public /* synthetic */ AggregateStage(Map map, Map map2, InternalOptions internalOptions, int i, si0 si0Var) {
        this(map, map2, (i & 4) != 0 ? InternalOptions.EMPTY : internalOptions);
    }

    public /* synthetic */ AggregateStage(Map map, si0 si0Var) {
        this(map);
    }

    private AggregateStage(Map<String, AggregateFunction> map) {
        this(map, nr0.f11321a, null, 4, null);
    }

    public final AggregateStage withGroups(String str, Object... objArr) {
        str.getClass();
        objArr.getClass();
        return withGroups(Expression.Companion.field(str), Arrays.copyOf(objArr, objArr.length));
    }
}
