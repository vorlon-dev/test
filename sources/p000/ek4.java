package p000;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.Transaction;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugins.firebase.firestore.streamhandler.TransactionStreamHandler;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ek4 implements Transaction.Function, OnCompleteListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ TransactionStreamHandler f4454a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ EventChannel.EventSink f4455b;

    public /* synthetic */ ek4(TransactionStreamHandler transactionStreamHandler, EventChannel.EventSink eventSink) {
        this.f4454a = transactionStreamHandler;
        this.f4455b = eventSink;
    }

    @Override // com.google.firebase.firestore.Transaction.Function
    public Object apply(Transaction transaction) {
        return this.f4454a.lambda$onListen$1(this.f4455b, transaction);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        this.f4454a.lambda$onListen$3(this.f4455b, task);
    }
}
