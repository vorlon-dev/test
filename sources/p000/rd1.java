package p000;

import android.location.Location;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class rd1 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Location f14698a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd1(Location location) {
        super(1);
        this.f14698a = location;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        ha2 ha2Var = (ha2) obj;
        ha2Var.getClass();
        Location location = this.f14698a;
        location.getClass();
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "LocationController fireCompleteForLocation with location: " + location, null);
        ha2Var.m4457a(location);
        return Unit.INSTANCE;
    }
}
