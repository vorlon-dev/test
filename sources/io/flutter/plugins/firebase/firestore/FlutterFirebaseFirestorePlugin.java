package io.flutter.plugins.firebase.firestore;

import android.app.Activity;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.C0618a;
import com.google.firebase.firestore.AggregateField;
import com.google.firebase.firestore.AggregateQuery;
import com.google.firebase.firestore.AggregateQuerySnapshot;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FieldPath;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreSettings;
import com.google.firebase.firestore.MemoryCacheSettings;
import com.google.firebase.firestore.PersistentCacheIndexManager;
import com.google.firebase.firestore.PersistentCacheSettings;
import com.google.firebase.firestore.Pipeline;
import com.google.firebase.firestore.PipelineResult;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.firestore.SetOptions;
import com.google.firebase.firestore.Source;
import com.google.firebase.firestore.Transaction;
import com.google.firebase.firestore.WriteBatch;
import com.google.firebase.firestore.remote.FirestoreChannel;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.StandardMethodCodec;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestorePlugin;
import io.flutter.plugins.firebase.firestore.streamhandler.DocumentSnapshotsStreamHandler;
import io.flutter.plugins.firebase.firestore.streamhandler.LoadBundleStreamHandler;
import io.flutter.plugins.firebase.firestore.streamhandler.OnTransactionResultListener;
import io.flutter.plugins.firebase.firestore.streamhandler.QuerySnapshotsStreamHandler;
import io.flutter.plugins.firebase.firestore.streamhandler.SnapshotsInSyncStreamHandler;
import io.flutter.plugins.firebase.firestore.streamhandler.TransactionStreamHandler;
import io.flutter.plugins.firebase.firestore.utils.ExceptionConverter;
import io.flutter.plugins.firebase.firestore.utils.PigeonParser;
import io.flutter.plugins.firebase.firestore.utils.PipelineParser;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import p000.C2511m7;
import p000.C2608og;
import p000.RunnableC0473bd;
import p000.RunnableC1395eo;
import p000.ba0;
import p000.n41;
import p000.o41;
import p000.tu0;
import p000.xt0;
import p000.z31;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class FlutterFirebaseFirestorePlugin implements FlutterFirebasePlugin, FlutterPlugin, ActivityAware, GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String DEFAULT_ERROR_CODE = "firebase_firestore";
    private static final String METHOD_CHANNEL_NAME = "plugins.flutter.io/firebase_firestore";
    public static final String TAG = "FlutterFirestorePlugin";
    protected static final HashMap<FirebaseFirestore, FlutterFirebaseFirestoreExtension> firestoreInstanceCache = new HashMap<>();
    public static final Map<Integer, DocumentSnapshot.ServerTimestampBehavior> serverTimestampBehaviorHashMap = new HashMap();
    private BinaryMessenger binaryMessenger;
    final StandardMethodCodec MESSAGE_CODEC = new StandardMethodCodec(GeneratedAndroidFirebaseFirestore.PigeonCodec.INSTANCE);
    private final AtomicReference<Activity> activity = new AtomicReference<>(null);
    private final Map<String, Transaction> transactions = new ConcurrentHashMap();
    private final Map<String, EventChannel> eventChannels = new HashMap();
    private final Map<String, EventChannel.StreamHandler> streamHandlers = new HashMap();
    private final Map<String, OnTransactionResultListener> transactionHandlers = new HashMap();

    /* JADX INFO: renamed from: io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestorePlugin$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static /* synthetic */ class C16721 {

        /* JADX INFO: renamed from: $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$AggregateType */
        static final /* synthetic */ int[] f7371x968544ad;

        /* JADX INFO: renamed from: $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$InternalTransactionType */
        static final /* synthetic */ int[] f7372x9ec6a8cf;

        /* JADX INFO: renamed from: $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$PersistenceCacheIndexManagerRequest */
        static final /* synthetic */ int[] f7373x2380ce85;

        static {
            int[] iArr = new int[GeneratedAndroidFirebaseFirestore.PersistenceCacheIndexManagerRequest.values().length];
            f7373x2380ce85 = iArr;
            try {
                iArr[GeneratedAndroidFirebaseFirestore.PersistenceCacheIndexManagerRequest.ENABLE_INDEX_AUTO_CREATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7373x2380ce85[GeneratedAndroidFirebaseFirestore.PersistenceCacheIndexManagerRequest.DISABLE_INDEX_AUTO_CREATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7373x2380ce85[GeneratedAndroidFirebaseFirestore.PersistenceCacheIndexManagerRequest.DELETE_ALL_INDEXES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[GeneratedAndroidFirebaseFirestore.InternalTransactionType.values().length];
            f7372x9ec6a8cf = iArr2;
            try {
                iArr2[GeneratedAndroidFirebaseFirestore.InternalTransactionType.DELETE_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7372x9ec6a8cf[GeneratedAndroidFirebaseFirestore.InternalTransactionType.UPDATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7372x9ec6a8cf[GeneratedAndroidFirebaseFirestore.InternalTransactionType.SET.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[GeneratedAndroidFirebaseFirestore.AggregateType.values().length];
            f7371x968544ad = iArr3;
            try {
                iArr3[GeneratedAndroidFirebaseFirestore.AggregateType.COUNT.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f7371x968544ad[GeneratedAndroidFirebaseFirestore.AggregateType.SUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f7371x968544ad[GeneratedAndroidFirebaseFirestore.AggregateType.AVERAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    private void attachToActivity(ActivityPluginBinding activityPluginBinding) {
        this.activity.set(activityPluginBinding.getActivity());
    }

    private static void destroyCachedFirebaseFirestoreInstanceForKey(FirebaseFirestore firebaseFirestore) {
        HashMap<FirebaseFirestore, FlutterFirebaseFirestoreExtension> map = firestoreInstanceCache;
        synchronized (map) {
            try {
                if (map.get(firebaseFirestore) != null) {
                    map.remove(firebaseFirestore);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void detachToActivity() {
        this.activity.set(null);
    }

    public static FlutterFirebaseFirestoreExtension getCachedFirebaseFirestoreInstanceForKey(FirebaseFirestore firebaseFirestore) {
        FlutterFirebaseFirestoreExtension flutterFirebaseFirestoreExtension;
        HashMap<FirebaseFirestore, FlutterFirebaseFirestoreExtension> map = firestoreInstanceCache;
        synchronized (map) {
            flutterFirebaseFirestoreExtension = map.get(firebaseFirestore);
        }
        return flutterFirebaseFirestoreExtension;
    }

    public static FirebaseFirestore getFirestoreFromPigeon(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp) {
        synchronized (firestoreInstanceCache) {
            try {
                FirebaseFirestore firestoreInstanceByNameAndDatabaseUrl = getFirestoreInstanceByNameAndDatabaseUrl(firestorePigeonFirebaseApp.getAppName(), firestorePigeonFirebaseApp.getDatabaseURL());
                if (firestoreInstanceByNameAndDatabaseUrl != null) {
                    return firestoreInstanceByNameAndDatabaseUrl;
                }
                FirebaseFirestore firebaseFirestore = FirebaseFirestore.getInstance(C0618a.m2197f(firestorePigeonFirebaseApp.getAppName()), firestorePigeonFirebaseApp.getDatabaseURL());
                firebaseFirestore.setFirestoreSettings(getSettingsFromPigeon(firestorePigeonFirebaseApp));
                setCachedFirebaseFirestoreInstanceForKey(firebaseFirestore, firestorePigeonFirebaseApp.getDatabaseURL());
                return firebaseFirestore;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static FirebaseFirestore getFirestoreInstanceByNameAndDatabaseUrl(String str, String str2) {
        HashMap<FirebaseFirestore, FlutterFirebaseFirestoreExtension> map = firestoreInstanceCache;
        synchronized (map) {
            try {
                for (Map.Entry<FirebaseFirestore, FlutterFirebaseFirestoreExtension> entry : map.entrySet()) {
                    if (entry.getValue().getInstance().getApp().getName().equals(str) && entry.getValue().getDatabaseURL().equals(str2)) {
                        return entry.getKey();
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static FirebaseFirestoreSettings getSettingsFromPigeon(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp) {
        FirebaseFirestoreSettings.Builder builder = new FirebaseFirestoreSettings.Builder();
        if (firestorePigeonFirebaseApp.getSettings().getHost() != null) {
            builder.setHost(firestorePigeonFirebaseApp.getSettings().getHost());
        }
        if (firestorePigeonFirebaseApp.getSettings().getSslEnabled() != null) {
            builder.setSslEnabled(firestorePigeonFirebaseApp.getSettings().getSslEnabled().booleanValue());
        }
        if (firestorePigeonFirebaseApp.getSettings().getPersistenceEnabled() != null) {
            if (firestorePigeonFirebaseApp.getSettings().getPersistenceEnabled().booleanValue()) {
                Long cacheSizeBytes = firestorePigeonFirebaseApp.getSettings().getCacheSizeBytes();
                builder.setLocalCacheSettings(PersistentCacheSettings.newBuilder().setSizeBytes((cacheSizeBytes == null || cacheSizeBytes.longValue() == -1) ? 104857600L : cacheSizeBytes.longValue()).build());
            } else {
                builder.setLocalCacheSettings(MemoryCacheSettings.newBuilder().build());
            }
        }
        return builder.build();
    }

    private void initInstance(BinaryMessenger binaryMessenger) {
        this.binaryMessenger = binaryMessenger;
        FlutterFirebasePluginRegistry.registerPlugin(METHOD_CHANNEL_NAME, this);
        GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi.setUp(this.binaryMessenger, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$aggregateQuery$18(AggregateQuery aggregateQuery, GeneratedAndroidFirebaseFirestore.AggregateSource aggregateSource, List list, GeneratedAndroidFirebaseFirestore.Result result) {
        try {
            AggregateQuerySnapshot aggregateQuerySnapshot = (AggregateQuerySnapshot) Tasks.await(aggregateQuery.get(PigeonParser.parseAggregateSource(aggregateSource)));
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                GeneratedAndroidFirebaseFirestore.AggregateQuery aggregateQuery2 = (GeneratedAndroidFirebaseFirestore.AggregateQuery) it.next();
                int i = C16721.f7371x968544ad[aggregateQuery2.getType().ordinal()];
                if (i == 1) {
                    GeneratedAndroidFirebaseFirestore.AggregateQueryResponse.Builder builder = new GeneratedAndroidFirebaseFirestore.AggregateQueryResponse.Builder();
                    builder.setType(GeneratedAndroidFirebaseFirestore.AggregateType.COUNT);
                    builder.setValue(Double.valueOf(aggregateQuerySnapshot.getCount()));
                    arrayList.add(builder.build());
                } else if (i == 2) {
                    GeneratedAndroidFirebaseFirestore.AggregateQueryResponse.Builder builder2 = new GeneratedAndroidFirebaseFirestore.AggregateQueryResponse.Builder();
                    builder2.setType(GeneratedAndroidFirebaseFirestore.AggregateType.SUM);
                    Object obj = aggregateQuerySnapshot.get(AggregateField.sum(aggregateQuery2.getField()));
                    Objects.requireNonNull(obj);
                    builder2.setValue(Double.valueOf(((Number) obj).doubleValue()));
                    builder2.setField(aggregateQuery2.getField());
                    arrayList.add(builder2.build());
                } else if (i == 3) {
                    GeneratedAndroidFirebaseFirestore.AggregateQueryResponse.Builder builder3 = new GeneratedAndroidFirebaseFirestore.AggregateQueryResponse.Builder();
                    builder3.setType(GeneratedAndroidFirebaseFirestore.AggregateType.AVERAGE);
                    builder3.setValue(aggregateQuerySnapshot.get(AggregateField.average(aggregateQuery2.getField())));
                    builder3.setField(aggregateQuery2.getField());
                    arrayList.add(builder3.build());
                }
            }
            result.success(arrayList);
        } catch (Exception e) {
            ExceptionConverter.sendErrorToFlutter(result, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$clearPersistence$3(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.VoidResult voidResult) {
        try {
            Tasks.await(getFirestoreFromPigeon(firestorePigeonFirebaseApp).clearPersistence());
            voidResult.success();
        } catch (Exception e) {
            ExceptionConverter.sendErrorToFlutter(voidResult, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$didReinitializeFirebaseCore$1(TaskCompletionSource taskCompletionSource) {
        try {
            HashMap<FirebaseFirestore, FlutterFirebaseFirestoreExtension> map = firestoreInstanceCache;
            synchronized (map) {
                try {
                    for (FirebaseFirestore firebaseFirestore : new ArrayList(map.keySet())) {
                        Tasks.await(firebaseFirestore.terminate());
                        destroyCachedFirebaseFirestoreInstanceForKey(firebaseFirestore);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            removeEventListeners();
            taskCompletionSource.setResult(null);
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$disableNetwork$4(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.VoidResult voidResult) {
        try {
            Tasks.await(getFirestoreFromPigeon(firestorePigeonFirebaseApp).disableNetwork());
            voidResult.success();
        } catch (Exception e) {
            ExceptionConverter.sendErrorToFlutter(voidResult, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$documentReferenceDelete$16(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.DocumentReferenceRequest documentReferenceRequest, GeneratedAndroidFirebaseFirestore.VoidResult voidResult) {
        try {
            Tasks.await(getFirestoreFromPigeon(firestorePigeonFirebaseApp).document(documentReferenceRequest.getPath()).delete());
            voidResult.success();
        } catch (Exception e) {
            ExceptionConverter.sendErrorToFlutter(voidResult, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$documentReferenceGet$15(GeneratedAndroidFirebaseFirestore.DocumentReferenceRequest documentReferenceRequest, GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.Result result) {
        try {
            result.success(PigeonParser.toPigeonDocumentSnapshot((DocumentSnapshot) Tasks.await(getFirestoreFromPigeon(firestorePigeonFirebaseApp).document(documentReferenceRequest.getPath()).get(PigeonParser.parsePigeonSource(documentReferenceRequest.getSource()))), PigeonParser.parsePigeonServerTimestampBehavior(documentReferenceRequest.getServerTimestampBehavior())));
        } catch (Exception e) {
            ExceptionConverter.sendErrorToFlutter(result, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$documentReferenceSet$13(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.DocumentReferenceRequest documentReferenceRequest, GeneratedAndroidFirebaseFirestore.VoidResult voidResult) {
        Task<Void> task;
        try {
            DocumentReference documentReferenceDocument = getFirestoreFromPigeon(firestorePigeonFirebaseApp).document(documentReferenceRequest.getPath());
            Map<Object, Object> data = documentReferenceRequest.getData();
            Objects.requireNonNull(data);
            Map<Object, Object> map = data;
            if (documentReferenceRequest.getOption().getMerge() != null && documentReferenceRequest.getOption().getMerge().booleanValue()) {
                task = documentReferenceDocument.set(map, SetOptions.merge());
            } else if (documentReferenceRequest.getOption().getMergeFields() != null) {
                List<List<String>> mergeFields = documentReferenceRequest.getOption().getMergeFields();
                Objects.requireNonNull(mergeFields);
                task = documentReferenceDocument.set(map, SetOptions.mergeFieldPaths(PigeonParser.parseFieldPath(mergeFields)));
            } else {
                task = documentReferenceDocument.set(map);
            }
            Tasks.await(task);
            voidResult.success();
        } catch (Exception e) {
            ExceptionConverter.sendErrorToFlutter(voidResult, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$documentReferenceUpdate$14(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.DocumentReferenceRequest documentReferenceRequest, GeneratedAndroidFirebaseFirestore.VoidResult voidResult) {
        try {
            DocumentReference documentReferenceDocument = getFirestoreFromPigeon(firestorePigeonFirebaseApp).document(documentReferenceRequest.getPath());
            Map<Object, Object> data = documentReferenceRequest.getData();
            Objects.requireNonNull(data);
            Map<Object, Object> map = data;
            HashMap map2 = new HashMap();
            for (Object obj : map.keySet()) {
                if (obj instanceof String) {
                    map2.put(FieldPath.m2265of((String) obj), map.get(obj));
                } else {
                    if (!(obj instanceof FieldPath)) {
                        throw new IllegalArgumentException("Invalid key type in update data. Supported types are String and FieldPath.");
                    }
                    map2.put((FieldPath) obj, map.get(obj));
                }
            }
            FieldPath fieldPath = (FieldPath) map2.keySet().iterator().next();
            Object obj2 = map2.get(fieldPath);
            ArrayList arrayList = new ArrayList();
            for (FieldPath fieldPath2 : map2.keySet()) {
                if (!fieldPath2.equals(fieldPath)) {
                    arrayList.add(fieldPath2);
                    arrayList.add(map2.get(fieldPath2));
                }
            }
            Tasks.await(documentReferenceDocument.update(fieldPath, obj2, arrayList.toArray()));
            voidResult.success();
        } catch (Exception e) {
            ExceptionConverter.sendErrorToFlutter(voidResult, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$enableNetwork$5(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.VoidResult voidResult) {
        try {
            Tasks.await(getFirestoreFromPigeon(firestorePigeonFirebaseApp).enableNetwork());
            voidResult.success();
        } catch (Exception e) {
            ExceptionConverter.sendErrorToFlutter(voidResult, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$executePipeline$20(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, List list, Map map, GeneratedAndroidFirebaseFirestore.Result result) {
        try {
            Pipeline.Snapshot snapshotExecutePipeline = PipelineParser.executePipeline(getFirestoreFromPigeon(firestorePigeonFirebaseApp), list, map);
            ArrayList arrayList = new ArrayList();
            for (PipelineResult pipelineResult : snapshotExecutePipeline.getResults()) {
                GeneratedAndroidFirebaseFirestore.InternalPipelineResult.Builder builder = new GeneratedAndroidFirebaseFirestore.InternalPipelineResult.Builder();
                if (pipelineResult.getRef() != null) {
                    builder.setDocumentPath(pipelineResult.getRef().getPath());
                }
                if (pipelineResult.getCreateTime() != null) {
                    builder.setCreateTime(Long.valueOf(pipelineResult.getCreateTime().m4156c().getTime()));
                }
                if (pipelineResult.getUpdateTime() != null) {
                    builder.setUpdateTime(Long.valueOf(pipelineResult.getUpdateTime().m4156c().getTime()));
                }
                Map<String, Object> data = pipelineResult.getData();
                if (data != null) {
                    builder.setData(data);
                }
                arrayList.add(builder.build());
            }
            GeneratedAndroidFirebaseFirestore.InternalPipelineSnapshot.Builder builder2 = new GeneratedAndroidFirebaseFirestore.InternalPipelineSnapshot.Builder();
            builder2.setResults(arrayList);
            if (snapshotExecutePipeline.getExecutionTime() != null) {
                builder2.setExecutionTime(Long.valueOf(snapshotExecutePipeline.getExecutionTime().m4156c().getTime()));
            }
            result.success(builder2.build());
        } catch (Exception e) {
            ExceptionConverter.sendErrorToFlutter(result, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getPluginConstantsForFirebaseApp$0(TaskCompletionSource taskCompletionSource) {
        try {
            taskCompletionSource.setResult(null);
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$namedQueryGet$2(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, GeneratedAndroidFirebaseFirestore.Result result, GeneratedAndroidFirebaseFirestore.InternalGetOptions internalGetOptions) {
        try {
            Query query = (Query) Tasks.await(getFirestoreFromPigeon(firestorePigeonFirebaseApp).getNamedQuery(str));
            if (query == null) {
                result.error(new NullPointerException("Named query has not been found. Please check it has been loaded properly via loadBundle()."));
            } else {
                result.success(PigeonParser.toPigeonQuerySnapshot((QuerySnapshot) Tasks.await(query.get(PigeonParser.parsePigeonSource(internalGetOptions.getSource()))), PigeonParser.parsePigeonServerTimestampBehavior(internalGetOptions.getServerTimestampBehavior())));
            }
        } catch (Exception e) {
            ExceptionConverter.sendErrorToFlutter(result, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$persistenceCacheIndexManagerRequest$9(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.PersistenceCacheIndexManagerRequest persistenceCacheIndexManagerRequest, GeneratedAndroidFirebaseFirestore.VoidResult voidResult) {
        PersistentCacheIndexManager persistentCacheIndexManager = getFirestoreFromPigeon(firestorePigeonFirebaseApp).getPersistentCacheIndexManager();
        if (persistentCacheIndexManager != null) {
            int i = C16721.f7373x2380ce85[persistenceCacheIndexManagerRequest.ordinal()];
            if (i == 1) {
                persistentCacheIndexManager.enableIndexAutoCreation();
            } else if (i == 2) {
                persistentCacheIndexManager.disableIndexAutoCreation();
            } else if (i == 3) {
                persistentCacheIndexManager.deleteAllIndexes();
            }
        } else {
            Log.d(TAG, "`PersistentCacheIndexManager` is not available.");
        }
        voidResult.success();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$queryGet$17(GeneratedAndroidFirebaseFirestore.InternalGetOptions internalGetOptions, GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, Boolean bool, GeneratedAndroidFirebaseFirestore.InternalQueryParameters internalQueryParameters, GeneratedAndroidFirebaseFirestore.Result result) {
        try {
            Source pigeonSource = PigeonParser.parsePigeonSource(internalGetOptions.getSource());
            Query query = PigeonParser.parseQuery(getFirestoreFromPigeon(firestorePigeonFirebaseApp), str, bool.booleanValue(), internalQueryParameters);
            if (query == null) {
                result.error(new GeneratedAndroidFirebaseFirestore.FlutterError("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
            } else {
                result.success(PigeonParser.toPigeonQuerySnapshot((QuerySnapshot) Tasks.await(query.get(pigeonSource)), PigeonParser.parsePigeonServerTimestampBehavior(internalGetOptions.getServerTimestampBehavior())));
            }
        } catch (Exception e) {
            ExceptionConverter.sendErrorToFlutter(result, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setIndexConfiguration$8(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, GeneratedAndroidFirebaseFirestore.VoidResult voidResult) {
        try {
            Tasks.await(getFirestoreFromPigeon(firestorePigeonFirebaseApp).setIndexConfiguration(str));
            voidResult.success();
        } catch (Exception e) {
            ExceptionConverter.sendErrorToFlutter(voidResult, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setLoggingEnabled$10(Boolean bool, GeneratedAndroidFirebaseFirestore.VoidResult voidResult) {
        try {
            FirebaseFirestore.setLoggingEnabled(bool.booleanValue());
            voidResult.success();
        } catch (Exception e) {
            ExceptionConverter.sendErrorToFlutter(voidResult, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$terminate$6(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.VoidResult voidResult) {
        try {
            FirebaseFirestore firestoreFromPigeon = getFirestoreFromPigeon(firestorePigeonFirebaseApp);
            Tasks.await(firestoreFromPigeon.terminate());
            destroyCachedFirebaseFirestoreInstanceForKey(firestoreFromPigeon);
            voidResult.success();
        } catch (Exception e) {
            ExceptionConverter.sendErrorToFlutter(voidResult, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$transactionCreate$11(String str, Transaction transaction) {
        this.transactions.put(str, transaction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$transactionGet$12(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, String str2, GeneratedAndroidFirebaseFirestore.Result result) {
        try {
            DocumentReference documentReferenceDocument = getFirestoreFromPigeon(firestorePigeonFirebaseApp).document(str);
            Transaction transaction = this.transactions.get(str2);
            if (transaction != null) {
                result.success(PigeonParser.toPigeonDocumentSnapshot(transaction.get(documentReferenceDocument), DocumentSnapshot.ServerTimestampBehavior.NONE));
                return;
            }
            result.error(new Exception("Transaction.getDocument(): No transaction handler exists for ID: " + str2));
        } catch (Exception e) {
            ExceptionConverter.sendErrorToFlutter(result, e);
        } catch (Throwable th) {
            ExceptionConverter.sendErrorToFlutter(result, new Exception(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$waitForPendingWrites$7(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.VoidResult voidResult) {
        try {
            Tasks.await(getFirestoreFromPigeon(firestorePigeonFirebaseApp).waitForPendingWrites());
            voidResult.success();
        } catch (Exception e) {
            ExceptionConverter.sendErrorToFlutter(voidResult, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$writeBatchCommit$19(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, List list, GeneratedAndroidFirebaseFirestore.VoidResult voidResult) {
        try {
            FirebaseFirestore firestoreFromPigeon = getFirestoreFromPigeon(firestorePigeonFirebaseApp);
            WriteBatch writeBatchBatch = firestoreFromPigeon.batch();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                GeneratedAndroidFirebaseFirestore.InternalTransactionCommand internalTransactionCommand = (GeneratedAndroidFirebaseFirestore.InternalTransactionCommand) it.next();
                GeneratedAndroidFirebaseFirestore.InternalTransactionType type = internalTransactionCommand.getType();
                Objects.requireNonNull(type);
                String path = internalTransactionCommand.getPath();
                Objects.requireNonNull(path);
                DocumentReference documentReferenceDocument = firestoreFromPigeon.document(path);
                int i = C16721.f7372x9ec6a8cf[type.ordinal()];
                if (i == 1) {
                    writeBatchBatch = writeBatchBatch.delete(documentReferenceDocument);
                } else if (i == 2) {
                    Map<Object, Object> data = internalTransactionCommand.getData();
                    Objects.requireNonNull(data);
                    Map<Object, Object> map = data;
                    HashMap map2 = new HashMap();
                    for (Object obj : map.keySet()) {
                        if (obj instanceof String) {
                            map2.put(FieldPath.m2265of((String) obj), map.get(obj));
                        } else if (obj instanceof FieldPath) {
                            map2.put((FieldPath) obj, map.get(obj));
                        }
                    }
                    FieldPath fieldPath = (FieldPath) map2.keySet().iterator().next();
                    Object obj2 = map2.get(fieldPath);
                    ArrayList arrayList = new ArrayList();
                    for (FieldPath fieldPath2 : map2.keySet()) {
                        if (!fieldPath2.equals(fieldPath)) {
                            arrayList.add(fieldPath2);
                            arrayList.add(map2.get(fieldPath2));
                        }
                    }
                    writeBatchBatch = writeBatchBatch.update(documentReferenceDocument, fieldPath, obj2, arrayList.toArray());
                } else if (i == 3) {
                    Map<Object, Object> data2 = internalTransactionCommand.getData();
                    Objects.requireNonNull(data2);
                    Map<Object, Object> map3 = data2;
                    GeneratedAndroidFirebaseFirestore.InternalDocumentOption option = internalTransactionCommand.getOption();
                    Objects.requireNonNull(option);
                    if (option.getMerge() != null && option.getMerge().booleanValue()) {
                        writeBatchBatch = writeBatchBatch.set(documentReferenceDocument, map3, SetOptions.merge());
                    } else if (option.getMergeFields() != null) {
                        List<List<String>> mergeFields = option.getMergeFields();
                        Objects.requireNonNull(mergeFields);
                        writeBatchBatch = writeBatchBatch.set(documentReferenceDocument, map3, SetOptions.mergeFieldPaths(PigeonParser.parseFieldPath(mergeFields)));
                    } else {
                        writeBatchBatch = writeBatchBatch.set(documentReferenceDocument, map3);
                    }
                }
            }
            Tasks.await(writeBatchBatch.commit());
            voidResult.success();
        } catch (Exception e) {
            ExceptionConverter.sendErrorToFlutter(voidResult, e);
        }
    }

    private String registerEventChannel(String str, String str2, EventChannel.StreamHandler streamHandler) {
        EventChannel eventChannel = new EventChannel(this.binaryMessenger, ba0.m1375n(str, "/", str2), this.MESSAGE_CODEC);
        eventChannel.setStreamHandler(streamHandler);
        this.eventChannels.put(str2, eventChannel);
        this.streamHandlers.put(str2, streamHandler);
        return str2;
    }

    private void removeEventListeners() {
        synchronized (this.eventChannels) {
            try {
                Iterator<String> it = this.eventChannels.keySet().iterator();
                while (it.hasNext()) {
                    EventChannel eventChannel = this.eventChannels.get(it.next());
                    Objects.requireNonNull(eventChannel);
                    eventChannel.setStreamHandler(null);
                }
                this.eventChannels.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.streamHandlers) {
            try {
                Iterator<String> it2 = this.streamHandlers.keySet().iterator();
                while (it2.hasNext()) {
                    EventChannel.StreamHandler streamHandler = this.streamHandlers.get(it2.next());
                    Objects.requireNonNull(streamHandler);
                    streamHandler.onCancel(null);
                }
                this.streamHandlers.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.transactions.clear();
        this.transactionHandlers.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeTransaction(String str) {
        this.transactions.remove(str);
        this.transactionHandlers.remove(str);
        synchronized (this.streamHandlers) {
            this.streamHandlers.remove(str);
        }
        synchronized (this.eventChannels) {
            try {
                EventChannel eventChannelRemove = this.eventChannels.remove(str);
                if (eventChannelRemove != null) {
                    eventChannelRemove.setStreamHandler(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void setCachedFirebaseFirestoreInstanceForKey(FirebaseFirestore firebaseFirestore, String str) {
        HashMap<FirebaseFirestore, FlutterFirebaseFirestoreExtension> map = firestoreInstanceCache;
        synchronized (map) {
            try {
                if (map.get(firebaseFirestore) == null) {
                    map.put(firebaseFirestore, new FlutterFirebaseFirestoreExtension(firebaseFirestore, str));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi
    public void aggregateQuery(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, GeneratedAndroidFirebaseFirestore.InternalQueryParameters internalQueryParameters, GeneratedAndroidFirebaseFirestore.AggregateSource aggregateSource, List<GeneratedAndroidFirebaseFirestore.AggregateQuery> list, Boolean bool, GeneratedAndroidFirebaseFirestore.Result<List<GeneratedAndroidFirebaseFirestore.AggregateQueryResponse>> result) {
        Query query = PigeonParser.parseQuery(getFirestoreFromPigeon(firestorePigeonFirebaseApp), str, bool.booleanValue(), internalQueryParameters);
        ArrayList arrayList = new ArrayList();
        for (GeneratedAndroidFirebaseFirestore.AggregateQuery aggregateQuery : list) {
            int i = C16721.f7371x968544ad[aggregateQuery.getType().ordinal()];
            if (i == 1) {
                arrayList.add(AggregateField.count());
            } else if (i == 2) {
                arrayList.add(AggregateField.sum(aggregateQuery.getField()));
            } else if (i == 3) {
                arrayList.add(AggregateField.average(aggregateQuery.getField()));
            }
        }
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC1395eo(query.aggregate((AggregateField) arrayList.get(0), (AggregateField[]) arrayList.subList(1, arrayList.size()).toArray(new AggregateField[0])), aggregateSource, list, result, 9));
    }

    @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi
    public void clearPersistence(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.VoidResult voidResult) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new n41(firestorePigeonFirebaseApp, voidResult, 0));
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public Task<Void> didReinitializeFirebaseCore() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new tu0(11, this, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi
    public void disableNetwork(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.VoidResult voidResult) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new n41(firestorePigeonFirebaseApp, voidResult, 3));
    }

    @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi
    public void documentReferenceDelete(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.DocumentReferenceRequest documentReferenceRequest, GeneratedAndroidFirebaseFirestore.VoidResult voidResult) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new o41(firestorePigeonFirebaseApp, documentReferenceRequest, voidResult, 1));
    }

    @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi
    public void documentReferenceGet(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.DocumentReferenceRequest documentReferenceRequest, GeneratedAndroidFirebaseFirestore.Result<GeneratedAndroidFirebaseFirestore.InternalDocumentSnapshot> result) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0473bd(documentReferenceRequest, firestorePigeonFirebaseApp, result, 22));
    }

    @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi
    public void documentReferenceSet(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.DocumentReferenceRequest documentReferenceRequest, GeneratedAndroidFirebaseFirestore.VoidResult voidResult) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new o41(firestorePigeonFirebaseApp, documentReferenceRequest, voidResult, 2));
    }

    @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi
    public void documentReferenceSnapshot(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.DocumentReferenceRequest documentReferenceRequest, Boolean bool, GeneratedAndroidFirebaseFirestore.ListenSource listenSource, GeneratedAndroidFirebaseFirestore.Result<String> result) {
        result.success(registerEventChannel("plugins.flutter.io/firebase_firestore/document", new DocumentSnapshotsStreamHandler(getFirestoreFromPigeon(firestorePigeonFirebaseApp), getFirestoreFromPigeon(firestorePigeonFirebaseApp).document(documentReferenceRequest.getPath()), bool, PigeonParser.parsePigeonServerTimestampBehavior(documentReferenceRequest.getServerTimestampBehavior()), PigeonParser.parseListenSource(listenSource))));
    }

    @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi
    public void documentReferenceUpdate(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.DocumentReferenceRequest documentReferenceRequest, GeneratedAndroidFirebaseFirestore.VoidResult voidResult) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new o41(firestorePigeonFirebaseApp, documentReferenceRequest, voidResult, 0));
    }

    @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi
    public void enableNetwork(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.VoidResult voidResult) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new n41(firestorePigeonFirebaseApp, voidResult, 1));
    }

    @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi
    public void executePipeline(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, List<Map<String, Object>> list, Map<String, Object> map, GeneratedAndroidFirebaseFirestore.Result<GeneratedAndroidFirebaseFirestore.InternalPipelineSnapshot> result) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC1395eo(firestorePigeonFirebaseApp, list, map, result, 7));
    }

    @Override // io.flutter.plugins.firebase.core.FlutterFirebasePlugin
    public Task<Map<String, Object>> getPluginConstantsForFirebaseApp(C0618a c0618a) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        FlutterFirebasePlugin.cachedThreadPool.execute(new z31(3, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi
    public void loadBundle(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, byte[] bArr, GeneratedAndroidFirebaseFirestore.Result<String> result) {
        result.success(registerEventChannel("plugins.flutter.io/firebase_firestore/loadBundle", new LoadBundleStreamHandler(getFirestoreFromPigeon(firestorePigeonFirebaseApp), bArr)));
    }

    @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi
    public void namedQueryGet(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, GeneratedAndroidFirebaseFirestore.InternalGetOptions internalGetOptions, GeneratedAndroidFirebaseFirestore.Result<GeneratedAndroidFirebaseFirestore.InternalQuerySnapshot> result) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC1395eo(firestorePigeonFirebaseApp, str, result, internalGetOptions, 8));
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        attachToActivity(activityPluginBinding);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        initInstance(flutterPluginBinding.getBinaryMessenger());
        FirestoreChannel.setClientLanguage("gl-dart/6.10.2");
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        detachToActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        detachToActivity();
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        removeEventListeners();
        this.binaryMessenger = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        attachToActivity(activityPluginBinding);
    }

    @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi
    public void persistenceCacheIndexManagerRequest(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.PersistenceCacheIndexManagerRequest persistenceCacheIndexManagerRequest, GeneratedAndroidFirebaseFirestore.VoidResult voidResult) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0473bd(firestorePigeonFirebaseApp, persistenceCacheIndexManagerRequest, voidResult, 23));
    }

    @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi
    public void queryGet(final GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, final String str, final Boolean bool, final GeneratedAndroidFirebaseFirestore.InternalQueryParameters internalQueryParameters, final GeneratedAndroidFirebaseFirestore.InternalGetOptions internalGetOptions, final GeneratedAndroidFirebaseFirestore.Result<GeneratedAndroidFirebaseFirestore.InternalQuerySnapshot> result) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: p41
            @Override // java.lang.Runnable
            public final void run() {
                FlutterFirebaseFirestorePlugin.lambda$queryGet$17(internalGetOptions, firestorePigeonFirebaseApp, str, bool, internalQueryParameters, result);
            }
        });
    }

    @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi
    public void querySnapshot(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, Boolean bool, GeneratedAndroidFirebaseFirestore.InternalQueryParameters internalQueryParameters, GeneratedAndroidFirebaseFirestore.InternalGetOptions internalGetOptions, Boolean bool2, GeneratedAndroidFirebaseFirestore.ListenSource listenSource, GeneratedAndroidFirebaseFirestore.Result<String> result) {
        Query query = PigeonParser.parseQuery(getFirestoreFromPigeon(firestorePigeonFirebaseApp), str, bool.booleanValue(), internalQueryParameters);
        if (query == null) {
            result.error(new GeneratedAndroidFirebaseFirestore.FlutterError("invalid_query", "An error occurred while parsing query arguments, see native logs for more information. Please report this issue.", null));
        } else {
            result.success(registerEventChannel("plugins.flutter.io/firebase_firestore/query", new QuerySnapshotsStreamHandler(query, bool2, PigeonParser.parsePigeonServerTimestampBehavior(internalGetOptions.getServerTimestampBehavior()), PigeonParser.parseListenSource(listenSource), FlutterFirebasePlugin.cachedThreadPool)));
        }
    }

    @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi
    public void setIndexConfiguration(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, GeneratedAndroidFirebaseFirestore.VoidResult voidResult) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0473bd(firestorePigeonFirebaseApp, str, voidResult, 21));
    }

    @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi
    public void setLoggingEnabled(Boolean bool, GeneratedAndroidFirebaseFirestore.VoidResult voidResult) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new tu0(12, bool, voidResult));
    }

    @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi
    public void snapshotsInSyncSetup(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.Result<String> result) {
        result.success(registerEventChannel("plugins.flutter.io/firebase_firestore/snapshotsInSync", new SnapshotsInSyncStreamHandler(getFirestoreFromPigeon(firestorePigeonFirebaseApp))));
    }

    @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi
    public void terminate(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.VoidResult voidResult) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new n41(firestorePigeonFirebaseApp, voidResult, 2));
    }

    @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi
    public void transactionCreate(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, Long l, Long l2, GeneratedAndroidFirebaseFirestore.Result<String> result) {
        FirebaseFirestore firestoreFromPigeon = getFirestoreFromPigeon(firestorePigeonFirebaseApp);
        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
        TransactionStreamHandler transactionStreamHandler = new TransactionStreamHandler(new C2511m7(17, this, lowerCase), new C2608og(this, 20), firestoreFromPigeon, lowerCase, l, l2);
        registerEventChannel("plugins.flutter.io/firebase_firestore/transaction", lowerCase, transactionStreamHandler);
        this.transactionHandlers.put(lowerCase, transactionStreamHandler);
        result.success(lowerCase);
    }

    @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi
    public void transactionGet(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, String str, String str2, GeneratedAndroidFirebaseFirestore.Result<GeneratedAndroidFirebaseFirestore.InternalDocumentSnapshot> result) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new xt0(this, firestorePigeonFirebaseApp, str2, str, result, 3));
    }

    @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi
    public void transactionStoreResult(String str, GeneratedAndroidFirebaseFirestore.InternalTransactionResult internalTransactionResult, List<GeneratedAndroidFirebaseFirestore.InternalTransactionCommand> list, GeneratedAndroidFirebaseFirestore.VoidResult voidResult) {
        OnTransactionResultListener onTransactionResultListener = this.transactionHandlers.get(str);
        if (onTransactionResultListener == null) {
            voidResult.success();
        } else {
            onTransactionResultListener.receiveTransactionResponse(internalTransactionResult, list);
            voidResult.success();
        }
    }

    @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi
    public void waitForPendingWrites(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, GeneratedAndroidFirebaseFirestore.VoidResult voidResult) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new n41(firestorePigeonFirebaseApp, voidResult, 4));
    }

    @Override // io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore.FirebaseFirestoreHostApi
    public void writeBatchCommit(GeneratedAndroidFirebaseFirestore.FirestorePigeonFirebaseApp firestorePigeonFirebaseApp, List<GeneratedAndroidFirebaseFirestore.InternalTransactionCommand> list, GeneratedAndroidFirebaseFirestore.VoidResult voidResult) {
        FlutterFirebasePlugin.cachedThreadPool.execute(new RunnableC0473bd(firestorePigeonFirebaseApp, list, voidResult, 24));
    }

    private String registerEventChannel(String str, EventChannel.StreamHandler streamHandler) {
        return registerEventChannel(str, UUID.randomUUID().toString().toLowerCase(Locale.US), streamHandler);
    }
}
