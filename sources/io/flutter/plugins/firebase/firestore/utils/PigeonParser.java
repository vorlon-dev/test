package io.flutter.plugins.firebase.firestore.utils;

import android.util.Log;
import com.google.firebase.firestore.AggregateSource;
import com.google.firebase.firestore.DocumentChange;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FieldPath;
import com.google.firebase.firestore.Filter;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.ListenSource;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.firestore.SnapshotMetadata;
import com.google.firebase.firestore.Source;
import io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p000.a73;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class PigeonParser {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    /* JADX INFO: renamed from: io.flutter.plugins.firebase.firestore.utils.PigeonParser$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static /* synthetic */ class C16991 {
        static final /* synthetic */ int[] $SwitchMap$com$google$firebase$firestore$DocumentChange$Type;

        /* JADX INFO: renamed from: $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$AggregateSource */
        static final /* synthetic */ int[] f7375x8078cce;

        /* JADX INFO: renamed from: $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$ListenSource */
        static final /* synthetic */ int[] f7376x81abc32e;

        /* JADX INFO: renamed from: $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$ServerTimestampBehavior */
        static final /* synthetic */ int[] f7377x900e5a99;

        /* JADX INFO: renamed from: $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$Source */
        static final /* synthetic */ int[] f7378xe36cbb87;

        static {
            int[] iArr = new int[GeneratedAndroidFirebaseFirestore.AggregateSource.values().length];
            f7375x8078cce = iArr;
            try {
                iArr[GeneratedAndroidFirebaseFirestore.AggregateSource.SERVER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            int[] iArr2 = new int[GeneratedAndroidFirebaseFirestore.ListenSource.values().length];
            f7376x81abc32e = iArr2;
            try {
                iArr2[GeneratedAndroidFirebaseFirestore.ListenSource.DEFAULT_SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7376x81abc32e[GeneratedAndroidFirebaseFirestore.ListenSource.CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr3 = new int[DocumentChange.Type.values().length];
            $SwitchMap$com$google$firebase$firestore$DocumentChange$Type = iArr3;
            try {
                iArr3[DocumentChange.Type.ADDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$firebase$firestore$DocumentChange$Type[DocumentChange.Type.MODIFIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$firebase$firestore$DocumentChange$Type[DocumentChange.Type.REMOVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr4 = new int[GeneratedAndroidFirebaseFirestore.ServerTimestampBehavior.values().length];
            f7377x900e5a99 = iArr4;
            try {
                iArr4[GeneratedAndroidFirebaseFirestore.ServerTimestampBehavior.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f7377x900e5a99[GeneratedAndroidFirebaseFirestore.ServerTimestampBehavior.ESTIMATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f7377x900e5a99[GeneratedAndroidFirebaseFirestore.ServerTimestampBehavior.PREVIOUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            int[] iArr5 = new int[GeneratedAndroidFirebaseFirestore.Source.values().length];
            f7378xe36cbb87 = iArr5;
            try {
                iArr5[GeneratedAndroidFirebaseFirestore.Source.CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f7378xe36cbb87[GeneratedAndroidFirebaseFirestore.Source.SERVER_AND_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f7378xe36cbb87[GeneratedAndroidFirebaseFirestore.Source.SERVER.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private static Filter filterFromJson(Map<String, Object> map) {
        if (!map.containsKey("fieldPath")) {
            String str = (String) map.get("op");
            List list = (List) map.get("queries");
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(filterFromJson((Map) it.next()));
            }
            if (str.equals("OR")) {
                return Filter.m2266or((Filter[]) arrayList.toArray(new Filter[0]));
            }
            if (str.equals("AND")) {
                return Filter.and((Filter[]) arrayList.toArray(new Filter[0]));
            }
            throw new Error("Invalid operator");
        }
        String str2 = (String) map.get("op");
        FieldPath fieldPath = (FieldPath) map.get("fieldPath");
        Object obj = map.get("value");
        str2.getClass();
        switch (str2) {
            case "not-in":
                return Filter.notInArray(fieldPath, (List<? extends Object>) obj);
            case "<":
                return Filter.lessThan(fieldPath, obj);
            case ">":
                return Filter.greaterThan(fieldPath, obj);
            case "!=":
                return Filter.notEqualTo(fieldPath, obj);
            case "<=":
                return Filter.lessThanOrEqualTo(fieldPath, obj);
            case "==":
                return Filter.equalTo(fieldPath, obj);
            case ">=":
                return Filter.greaterThanOrEqualTo(fieldPath, obj);
            case "in":
                return Filter.inArray(fieldPath, (List<? extends Object>) obj);
            case "array-contains":
                return Filter.arrayContains(fieldPath, obj);
            case "array-contains-any":
                return Filter.arrayContainsAny(fieldPath, (List<? extends Object>) obj);
            default:
                throw new Error("Invalid operator");
        }
    }

    public static AggregateSource parseAggregateSource(GeneratedAndroidFirebaseFirestore.AggregateSource aggregateSource) {
        if (C16991.f7375x8078cce[aggregateSource.ordinal()] == 1) {
            return AggregateSource.SERVER;
        }
        a73.m208s(aggregateSource, "Unknown AggregateSource value: ");
        return null;
    }

    public static List<FieldPath> parseFieldPath(List<List<String>> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<List<String>> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(FieldPath.m2265of((String[]) it.next().toArray(new String[0])));
        }
        return arrayList;
    }

    public static ListenSource parseListenSource(GeneratedAndroidFirebaseFirestore.ListenSource listenSource) {
        int i = C16991.f7376x81abc32e[listenSource.ordinal()];
        if (i == 1) {
            return ListenSource.DEFAULT;
        }
        if (i == 2) {
            return ListenSource.CACHE;
        }
        a73.m208s(listenSource, "Unknown ListenSource value: ");
        return null;
    }

    public static DocumentSnapshot.ServerTimestampBehavior parsePigeonServerTimestampBehavior(GeneratedAndroidFirebaseFirestore.ServerTimestampBehavior serverTimestampBehavior) {
        if (serverTimestampBehavior == null) {
            return DocumentSnapshot.ServerTimestampBehavior.NONE;
        }
        int i = C16991.f7377x900e5a99[serverTimestampBehavior.ordinal()];
        if (i == 1) {
            return DocumentSnapshot.ServerTimestampBehavior.NONE;
        }
        if (i == 2) {
            return DocumentSnapshot.ServerTimestampBehavior.ESTIMATE;
        }
        if (i == 3) {
            return DocumentSnapshot.ServerTimestampBehavior.PREVIOUS;
        }
        a73.m208s(serverTimestampBehavior, "Unknown server timestamp behavior: ");
        return null;
    }

    public static Source parsePigeonSource(GeneratedAndroidFirebaseFirestore.Source source) {
        int i = C16991.f7378xe36cbb87[source.ordinal()];
        if (i == 1) {
            return Source.CACHE;
        }
        if (i == 2) {
            return Source.DEFAULT;
        }
        if (i == 3) {
            return Source.SERVER;
        }
        a73.m208s(source, "Unknown source: ");
        return null;
    }

    public static Query parseQuery(FirebaseFirestore firebaseFirestore, String str, boolean z, GeneratedAndroidFirebaseFirestore.InternalQueryParameters internalQueryParameters) {
        try {
            Query queryCollectionGroup = z ? firebaseFirestore.collectionGroup(str) : firebaseFirestore.collection(str);
            if (internalQueryParameters == null) {
                return queryCollectionGroup;
            }
            if (internalQueryParameters.getFilters() != null) {
                queryCollectionGroup = queryCollectionGroup.where(filterFromJson(internalQueryParameters.getFilters()));
            }
            List<List<Object>> where = internalQueryParameters.getWhere();
            Objects.requireNonNull(where);
            for (List<Object> list : where) {
                FieldPath fieldPath = (FieldPath) list.get(0);
                String str2 = (String) list.get(1);
                Object obj = list.get(2);
                if ("==".equals(str2)) {
                    queryCollectionGroup = queryCollectionGroup.whereEqualTo(fieldPath, obj);
                } else if ("!=".equals(str2)) {
                    queryCollectionGroup = queryCollectionGroup.whereNotEqualTo(fieldPath, obj);
                } else if ("<".equals(str2)) {
                    queryCollectionGroup = queryCollectionGroup.whereLessThan(fieldPath, obj);
                } else if ("<=".equals(str2)) {
                    queryCollectionGroup = queryCollectionGroup.whereLessThanOrEqualTo(fieldPath, obj);
                } else if (">".equals(str2)) {
                    queryCollectionGroup = queryCollectionGroup.whereGreaterThan(fieldPath, obj);
                } else if (">=".equals(str2)) {
                    queryCollectionGroup = queryCollectionGroup.whereGreaterThanOrEqualTo(fieldPath, obj);
                } else if ("array-contains".equals(str2)) {
                    queryCollectionGroup = queryCollectionGroup.whereArrayContains(fieldPath, obj);
                } else if ("array-contains-any".equals(str2)) {
                    queryCollectionGroup = queryCollectionGroup.whereArrayContainsAny(fieldPath, (List<? extends Object>) obj);
                } else if ("in".equals(str2)) {
                    queryCollectionGroup = queryCollectionGroup.whereIn(fieldPath, (List<? extends Object>) obj);
                } else if ("not-in".equals(str2)) {
                    queryCollectionGroup = queryCollectionGroup.whereNotIn(fieldPath, (List<? extends Object>) obj);
                } else {
                    Log.w("FLTFirestoreMsgCodec", "An invalid query operator " + str2 + " was received but not handled.");
                }
            }
            Long limit = internalQueryParameters.getLimit();
            if (limit != null) {
                queryCollectionGroup = queryCollectionGroup.limit(limit.longValue());
            }
            Long limitToLast = internalQueryParameters.getLimitToLast();
            if (limitToLast != null) {
                queryCollectionGroup = queryCollectionGroup.limitToLast(limitToLast.longValue());
            }
            List<List<Object>> orderBy = internalQueryParameters.getOrderBy();
            if (orderBy == null) {
                return queryCollectionGroup;
            }
            for (List<Object> list2 : orderBy) {
                queryCollectionGroup = queryCollectionGroup.orderBy((FieldPath) list2.get(0), ((Boolean) list2.get(1)).booleanValue() ? Query.Direction.DESCENDING : Query.Direction.ASCENDING);
            }
            List<Object> startAt = internalQueryParameters.getStartAt();
            if (startAt != null) {
                Object[] array = startAt.toArray();
                Objects.requireNonNull(array);
                queryCollectionGroup = queryCollectionGroup.startAt(array);
            }
            List<Object> startAfter = internalQueryParameters.getStartAfter();
            if (startAfter != null) {
                Object[] array2 = startAfter.toArray();
                Objects.requireNonNull(array2);
                queryCollectionGroup = queryCollectionGroup.startAfter(array2);
            }
            List<Object> endAt = internalQueryParameters.getEndAt();
            if (endAt != null) {
                Object[] array3 = endAt.toArray();
                Objects.requireNonNull(array3);
                queryCollectionGroup = queryCollectionGroup.endAt(array3);
            }
            List<Object> endBefore = internalQueryParameters.getEndBefore();
            if (endBefore == null) {
                return queryCollectionGroup;
            }
            Object[] array4 = endBefore.toArray();
            Objects.requireNonNull(array4);
            return queryCollectionGroup.endBefore(array4);
        } catch (Exception e) {
            Log.e("FLTFirestoreMsgCodec", "An error occurred while parsing query arguments, this is most likely an error with this SDK.", e);
            return null;
        }
    }

    public static GeneratedAndroidFirebaseFirestore.InternalDocumentChange toPigeonDocumentChange(DocumentChange documentChange, DocumentSnapshot.ServerTimestampBehavior serverTimestampBehavior) {
        GeneratedAndroidFirebaseFirestore.InternalDocumentChange.Builder builder = new GeneratedAndroidFirebaseFirestore.InternalDocumentChange.Builder();
        builder.setType(toPigeonDocumentChangeType(documentChange.getType()));
        builder.setOldIndex(Long.valueOf(documentChange.getOldIndex()));
        builder.setNewIndex(Long.valueOf(documentChange.getNewIndex()));
        builder.setDocument(toPigeonDocumentSnapshot(documentChange.getDocument(), serverTimestampBehavior));
        return builder.build();
    }

    public static GeneratedAndroidFirebaseFirestore.DocumentChangeType toPigeonDocumentChangeType(DocumentChange.Type type) {
        int i = C16991.$SwitchMap$com$google$firebase$firestore$DocumentChange$Type[type.ordinal()];
        if (i == 1) {
            return GeneratedAndroidFirebaseFirestore.DocumentChangeType.ADDED;
        }
        if (i == 2) {
            return GeneratedAndroidFirebaseFirestore.DocumentChangeType.MODIFIED;
        }
        if (i == 3) {
            return GeneratedAndroidFirebaseFirestore.DocumentChangeType.REMOVED;
        }
        a73.m208s(type, "Unknown change type: ");
        return null;
    }

    public static List<GeneratedAndroidFirebaseFirestore.InternalDocumentChange> toPigeonDocumentChanges(List<DocumentChange> list, DocumentSnapshot.ServerTimestampBehavior serverTimestampBehavior) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<DocumentChange> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(toPigeonDocumentChange(it.next(), serverTimestampBehavior));
        }
        return arrayList;
    }

    public static GeneratedAndroidFirebaseFirestore.InternalDocumentSnapshot toPigeonDocumentSnapshot(DocumentSnapshot documentSnapshot, DocumentSnapshot.ServerTimestampBehavior serverTimestampBehavior) {
        GeneratedAndroidFirebaseFirestore.InternalDocumentSnapshot.Builder builder = new GeneratedAndroidFirebaseFirestore.InternalDocumentSnapshot.Builder();
        builder.setMetadata(toPigeonSnapshotMetadata(documentSnapshot.getMetadata()));
        builder.setData(documentSnapshot.getData(serverTimestampBehavior));
        builder.setPath(documentSnapshot.getReference().getPath());
        return builder.build();
    }

    public static List<GeneratedAndroidFirebaseFirestore.InternalDocumentSnapshot> toPigeonDocumentSnapshots(List<DocumentSnapshot> list, DocumentSnapshot.ServerTimestampBehavior serverTimestampBehavior) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<DocumentSnapshot> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(toPigeonDocumentSnapshot(it.next(), serverTimestampBehavior));
        }
        return arrayList;
    }

    public static GeneratedAndroidFirebaseFirestore.InternalQuerySnapshot toPigeonQuerySnapshot(QuerySnapshot querySnapshot, DocumentSnapshot.ServerTimestampBehavior serverTimestampBehavior) {
        GeneratedAndroidFirebaseFirestore.InternalQuerySnapshot.Builder builder = new GeneratedAndroidFirebaseFirestore.InternalQuerySnapshot.Builder();
        builder.setMetadata(toPigeonSnapshotMetadata(querySnapshot.getMetadata()));
        builder.setDocumentChanges(toPigeonDocumentChanges(querySnapshot.getDocumentChanges(), serverTimestampBehavior));
        builder.setDocuments(toPigeonDocumentSnapshots(querySnapshot.getDocuments(), serverTimestampBehavior));
        return builder.build();
    }

    public static GeneratedAndroidFirebaseFirestore.InternalSnapshotMetadata toPigeonSnapshotMetadata(SnapshotMetadata snapshotMetadata) {
        GeneratedAndroidFirebaseFirestore.InternalSnapshotMetadata.Builder builder = new GeneratedAndroidFirebaseFirestore.InternalSnapshotMetadata.Builder();
        builder.setHasPendingWrites(Boolean.valueOf(snapshotMetadata.hasPendingWrites()));
        builder.setIsFromCache(Boolean.valueOf(snapshotMetadata.isFromCache()));
        return builder.build();
    }
}
