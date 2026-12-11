package okhttp3.internal.http2;

import java.io.IOException;
import java.util.List;
import kotlin.Unit;
import p000.l91;

/* JADX INFO: renamed from: okhttp3.internal.http2.b */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2616b implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12619a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Http2Connection f12620b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f12621c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ List f12622d;

    public /* synthetic */ C2616b(Http2Connection http2Connection, int i, List list) {
        this.f12620b = http2Connection;
        this.f12621c = i;
        this.f12622d = list;
    }

    @Override // p000.l91
    public final Object invoke() {
        switch (this.f12619a) {
            case 0:
                Http2Connection http2Connection = this.f12620b;
                int i = this.f12621c;
                ((PushObserver.Companion.PushObserverCancel) http2Connection.f12543z).getClass();
                try {
                    http2Connection.f12530M.m8473Q(i, ErrorCode.CANCEL);
                    synchronized (http2Connection) {
                        http2Connection.f12532O.remove(Integer.valueOf(i));
                        Unit unit = Unit.INSTANCE;
                    }
                } catch (IOException unused) {
                }
                return Unit.INSTANCE;
            default:
                Http2Connection http2Connection2 = this.f12620b;
                int i2 = this.f12621c;
                ((PushObserver.Companion.PushObserverCancel) http2Connection2.f12543z).getClass();
                try {
                    http2Connection2.f12530M.m8473Q(i2, ErrorCode.CANCEL);
                    synchronized (http2Connection2) {
                        http2Connection2.f12532O.remove(Integer.valueOf(i2));
                        Unit unit2 = Unit.INSTANCE;
                    }
                } catch (IOException unused2) {
                }
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ C2616b(Http2Connection http2Connection, int i, List list, boolean z) {
        this.f12620b = http2Connection;
        this.f12621c = i;
        this.f12622d = list;
    }
}
