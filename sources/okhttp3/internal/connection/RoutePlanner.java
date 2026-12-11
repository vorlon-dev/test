package okhttp3.internal.connection;

import okhttp3.Address;
import okhttp3.HttpUrl;
import p000.C2869ud;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface RoutePlanner {

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class DefaultImpls {
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public interface Plan {
        /* JADX INFO: renamed from: a */
        RealConnection mo8346a();

        /* JADX INFO: renamed from: c */
        ConnectResult mo8348c();

        void cancel();

        /* JADX INFO: renamed from: e */
        Plan mo8350e();

        /* JADX INFO: renamed from: g */
        ConnectResult mo8352g();

        boolean isReady();
    }

    /* JADX INFO: renamed from: a */
    boolean mo8371a(RealConnection realConnection);

    /* JADX INFO: renamed from: b */
    boolean mo8372b();

    /* JADX INFO: renamed from: c */
    Address mo8373c();

    /* JADX INFO: renamed from: d */
    C2869ud mo8374d();

    /* JADX INFO: renamed from: e */
    Plan mo8375e();

    /* JADX INFO: renamed from: f */
    boolean mo8376f(HttpUrl httpUrl);

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class ConnectResult {

        /* JADX INFO: renamed from: a */
        public final Plan f12415a;

        /* JADX INFO: renamed from: b */
        public final Plan f12416b;

        /* JADX INFO: renamed from: c */
        public final Throwable f12417c;

        public /* synthetic */ ConnectResult(Plan plan, ConnectPlan connectPlan, Throwable th, int i) {
            this(plan, (i & 2) != 0 ? null : connectPlan, (i & 4) != 0 ? null : th);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ConnectResult)) {
                return false;
            }
            ConnectResult connectResult = (ConnectResult) obj;
            return nz1.m7903b(this.f12415a, connectResult.f12415a) && nz1.m7903b(this.f12416b, connectResult.f12416b) && nz1.m7903b(this.f12417c, connectResult.f12417c);
        }

        public final int hashCode() {
            int iHashCode = this.f12415a.hashCode() * 31;
            Plan plan = this.f12416b;
            int iHashCode2 = (iHashCode + (plan == null ? 0 : plan.hashCode())) * 31;
            Throwable th = this.f12417c;
            return iHashCode2 + (th != null ? th.hashCode() : 0);
        }

        public final String toString() {
            return "ConnectResult(plan=" + this.f12415a + ", nextPlan=" + this.f12416b + ", throwable=" + this.f12417c + ')';
        }

        public ConnectResult(Plan plan, Plan plan2, Throwable th) {
            this.f12415a = plan;
            this.f12416b = plan2;
            this.f12417c = th;
        }
    }
}
