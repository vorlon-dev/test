package p000;

import android.os.Looper;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ed0 extends oa1 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4258a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ed0(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, obj, cls, str, str2, i2);
        this.f4258a = i3;
    }

    @Override // p000.l91
    public final Object invoke() {
        switch (this.f4258a) {
            case 0:
                ((fd0) this.receiver).getClass();
                String strM3598a = fd0.m3598a();
                strM3598a.getClass();
                return Boolean.valueOf(o74.m7975V0(strM3598a, "Firebase Background Thread #", false));
            case 1:
                ((fd0) this.receiver).getClass();
                String strM3598a2 = fd0.m3598a();
                strM3598a2.getClass();
                return Boolean.valueOf(o74.m7975V0(strM3598a2, "Firebase Blocking Thread #", false));
            case 2:
                ((fd0) this.receiver).getClass();
                return Boolean.valueOf(!Looper.getMainLooper().isCurrentThread());
            case 3:
                ((c33) this.receiver).m1813e();
                return Unit.INSTANCE;
            default:
                ((c33) this.receiver).m1813e();
                return Unit.INSTANCE;
        }
    }
}
