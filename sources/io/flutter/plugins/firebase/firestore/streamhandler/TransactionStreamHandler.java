package io.flutter.plugins.firebase.firestore.streamhandler;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FieldPath;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.SetOptions;
import com.google.firebase.firestore.Transaction;
import com.google.firebase.firestore.TransactionOptions;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugins.firebase.auth.Constants;
import io.flutter.plugins.firebase.firestore.FlutterFirebaseFirestoreTransactionResult;
import io.flutter.plugins.firebase.firestore.GeneratedAndroidFirebaseFirestore;
import io.flutter.plugins.firebase.firestore.utils.ExceptionConverter;
import io.flutter.plugins.firebase.firestore.utils.PigeonParser;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import p000.dk4;
import p000.ek4;
import p000.qg1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class TransactionStreamHandler implements OnTransactionResultListener, EventChannel.StreamHandler {
    private List<GeneratedAndroidFirebaseFirestore.InternalTransactionCommand> commands;
    final FirebaseFirestore firestore;
    final Long maxAttempts;
    final OnTransactionCancelledListener onTransactionCancelledListener;
    final OnTransactionStartedListener onTransactionStartedListener;
    private GeneratedAndroidFirebaseFirestore.InternalTransactionResult resultType;
    final Long timeout;
    final String transactionId;
    final Semaphore semaphore = new Semaphore(0);
    final Handler mainLooper = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: io.flutter.plugins.firebase.firestore.streamhandler.TransactionStreamHandler$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static /* synthetic */ class C16981 {

        /* JADX INFO: renamed from: $SwitchMap$io$flutter$plugins$firebase$firestore$GeneratedAndroidFirebaseFirestore$InternalTransactionType */
        static final /* synthetic */ int[] f7374x9ec6a8cf;

        static {
            int[] iArr = new int[GeneratedAndroidFirebaseFirestore.InternalTransactionType.values().length];
            f7374x9ec6a8cf = iArr;
            try {
                iArr[GeneratedAndroidFirebaseFirestore.InternalTransactionType.DELETE_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7374x9ec6a8cf[GeneratedAndroidFirebaseFirestore.InternalTransactionType.UPDATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7374x9ec6a8cf[GeneratedAndroidFirebaseFirestore.InternalTransactionType.SET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public interface OnTransactionCancelledListener {
        void onCancelled(String str);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public interface OnTransactionStartedListener {
        void onStarted(Transaction transaction);
    }

    public TransactionStreamHandler(OnTransactionStartedListener onTransactionStartedListener, OnTransactionCancelledListener onTransactionCancelledListener, FirebaseFirestore firebaseFirestore, String str, Long l, Long l2) {
        this.onTransactionStartedListener = onTransactionStartedListener;
        this.onTransactionCancelledListener = onTransactionCancelledListener;
        this.firestore = firebaseFirestore;
        this.transactionId = str;
        this.timeout = l;
        this.maxAttempts = l2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ FlutterFirebaseFirestoreTransactionResult lambda$onListen$1(EventChannel.EventSink eventSink, Transaction transaction) throws FirebaseFirestoreException {
        SetOptions setOptionsMergeFieldPaths;
        this.onTransactionStartedListener.onStarted(transaction);
        HashMap map = new HashMap();
        map.put(Constants.APP_NAME, this.firestore.getApp().getName());
        this.mainLooper.post(new dk4(eventSink, map, 1));
        try {
            if (!this.semaphore.tryAcquire(this.timeout.longValue(), TimeUnit.MILLISECONDS)) {
                throw new RuntimeException(new FirebaseFirestoreException("timed out", FirebaseFirestoreException.Code.DEADLINE_EXCEEDED));
            }
            if (this.commands.isEmpty()) {
                return FlutterFirebaseFirestoreTransactionResult.complete();
            }
            if (this.resultType == GeneratedAndroidFirebaseFirestore.InternalTransactionResult.FAILURE) {
                return FlutterFirebaseFirestoreTransactionResult.complete();
            }
            for (GeneratedAndroidFirebaseFirestore.InternalTransactionCommand internalTransactionCommand : this.commands) {
                DocumentReference documentReferenceDocument = this.firestore.document(internalTransactionCommand.getPath());
                int i = C16981.f7374x9ec6a8cf[internalTransactionCommand.getType().ordinal()];
                if (i == 1) {
                    transaction.delete(documentReferenceDocument);
                } else if (i == 2) {
                    Map<Object, Object> data = internalTransactionCommand.getData();
                    Objects.requireNonNull(data);
                    HashMap map2 = new HashMap();
                    for (Object obj : data.keySet()) {
                        if (obj instanceof String) {
                            map2.put(FieldPath.m2265of((String) obj), data.get(obj));
                        } else if (obj instanceof FieldPath) {
                            map2.put((FieldPath) obj, data.get(obj));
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
                    transaction.update(documentReferenceDocument, fieldPath, obj2, arrayList.toArray());
                } else if (i == 3) {
                    GeneratedAndroidFirebaseFirestore.InternalDocumentOption option = internalTransactionCommand.getOption();
                    Objects.requireNonNull(option);
                    if (option.getMerge() != null && option.getMerge().booleanValue()) {
                        setOptionsMergeFieldPaths = SetOptions.merge();
                    } else if (option.getMergeFields() != null) {
                        List<List<String>> mergeFields = option.getMergeFields();
                        Objects.requireNonNull(mergeFields);
                        setOptionsMergeFieldPaths = SetOptions.mergeFieldPaths(PigeonParser.parseFieldPath(mergeFields));
                    } else {
                        setOptionsMergeFieldPaths = null;
                    }
                    Map<Object, Object> data2 = internalTransactionCommand.getData();
                    Objects.requireNonNull(data2);
                    if (setOptionsMergeFieldPaths == null) {
                        transaction.set(documentReferenceDocument, data2);
                    } else {
                        transaction.set(documentReferenceDocument, data2, setOptionsMergeFieldPaths);
                    }
                }
            }
            return FlutterFirebaseFirestoreTransactionResult.complete();
        } catch (InterruptedException unused) {
            qg1.m9205m(new FirebaseFirestoreException("interrupted", FirebaseFirestoreException.Code.DEADLINE_EXCEEDED));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onListen$2(EventChannel.EventSink eventSink, HashMap map) {
        eventSink.success(map);
        eventSink.endOfStream();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onListen$3(EventChannel.EventSink eventSink, Task task) {
        HashMap map = new HashMap();
        if (task.getException() != null || ((FlutterFirebaseFirestoreTransactionResult) task.getResult()).exception != null) {
            Exception exception = task.getException() != null ? task.getException() : ((FlutterFirebaseFirestoreTransactionResult) task.getResult()).exception;
            map.put(Constants.APP_NAME, this.firestore.getApp().getName());
            map.put("error", ExceptionConverter.createDetails(exception));
        } else if (task.getResult() != null) {
            map.put("complete", Boolean.TRUE);
        }
        this.mainLooper.post(new dk4(eventSink, map, 0));
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onCancel(Object obj) {
        this.semaphore.release();
        if (obj != null) {
            this.onTransactionCancelledListener.onCancelled(this.transactionId);
        }
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public void onListen(Object obj, EventChannel.EventSink eventSink) {
        this.firestore.runTransaction(new TransactionOptions.Builder().setMaxAttempts(this.maxAttempts.intValue()).build(), new ek4(this, eventSink)).addOnCompleteListener(new ek4(this, eventSink));
    }

    @Override // io.flutter.plugins.firebase.firestore.streamhandler.OnTransactionResultListener
    public void receiveTransactionResponse(GeneratedAndroidFirebaseFirestore.InternalTransactionResult internalTransactionResult, List<GeneratedAndroidFirebaseFirestore.InternalTransactionCommand> list) {
        this.resultType = internalTransactionResult;
        this.commands = list;
        this.semaphore.release();
    }
}
