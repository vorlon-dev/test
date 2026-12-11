package p000;

import io.flutter.plugin.common.EventChannel;
import io.flutter.plugins.firebase.firestore.streamhandler.TransactionStreamHandler;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dk4 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3765a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ EventChannel.EventSink f3766b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ HashMap f3767c;

    public /* synthetic */ dk4(EventChannel.EventSink eventSink, HashMap map, int i) {
        this.f3765a = i;
        this.f3766b = eventSink;
        this.f3767c = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f3765a;
        HashMap map = this.f3767c;
        EventChannel.EventSink eventSink = this.f3766b;
        switch (i) {
            case 0:
                TransactionStreamHandler.lambda$onListen$2(eventSink, map);
                break;
            default:
                eventSink.success(map);
                break;
        }
    }
}
