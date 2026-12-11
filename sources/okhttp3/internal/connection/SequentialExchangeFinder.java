package okhttp3.internal.connection;

import java.io.IOException;
import p000.dc0;
import p000.gu0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class SequentialExchangeFinder implements ExchangeFinder {

    /* JADX INFO: renamed from: a */
    public final RealRoutePlanner f12428a;

    public SequentialExchangeFinder(RealRoutePlanner realRoutePlanner) {
        this.f12428a = realRoutePlanner;
    }

    @Override // okhttp3.internal.connection.ExchangeFinder
    /* JADX INFO: renamed from: a */
    public final RealConnection mo8367a() throws Throwable {
        IOException iOException = null;
        while (true) {
            RealRoutePlanner realRoutePlanner = this.f12428a;
            if (realRoutePlanner.f12408l.mo8322b()) {
                gu0.m4318i("Canceled");
                return null;
            }
            try {
                RoutePlanner.Plan planMo8375e = realRoutePlanner.mo8375e();
                if (!planMo8375e.isReady()) {
                    RoutePlanner.ConnectResult connectResultMo8352g = planMo8375e.mo8352g();
                    if (connectResultMo8352g.f12416b == null && connectResultMo8352g.f12417c == null) {
                        connectResultMo8352g = planMo8375e.mo8348c();
                    }
                    RoutePlanner.Plan plan = connectResultMo8352g.f12416b;
                    Throwable th = connectResultMo8352g.f12417c;
                    if (th != null) {
                        throw th;
                    }
                    if (plan != null) {
                        realRoutePlanner.f12412p.addFirst(plan);
                    }
                }
                return planMo8375e.mo8346a();
            } catch (IOException e) {
                if (iOException == null) {
                    iOException = e;
                } else {
                    dc0.m2966G(iOException, e);
                }
                if (!realRoutePlanner.mo8371a(null)) {
                    throw iOException;
                }
            }
        }
    }

    @Override // okhttp3.internal.connection.ExchangeFinder
    /* JADX INFO: renamed from: b */
    public final RoutePlanner mo8368b() {
        return this.f12428a;
    }
}
