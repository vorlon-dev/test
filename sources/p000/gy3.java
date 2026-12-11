package p000;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gy3 implements hx3 {

    /* JADX INFO: renamed from: a */
    public final ry3 f6241a;

    public gy3(ry3 ry3Var) {
        ry3Var.getClass();
        this.f6241a = ry3Var;
    }

    @Override // p000.hx3
    public final Object getDefaultValue() {
        return new fy3(this.f6241a.m9709a(null), null, null);
    }

    @Override // p000.hx3
    /* JADX INFO: renamed from: l */
    public final Object mo4349l(FileInputStream fileInputStream) throws va0 {
        try {
            e22 e22Var = f22.f4743d;
            String strM10595I0 = v74.m10595I0(w95.m10957s(fileInputStream));
            e22Var.getClass();
            return (fy3) e22Var.m3516a(fy3.Companion.serializer(), strM10595I0);
        } catch (Exception e) {
            throw new va0("Cannot parse session data", e);
        }
    }

    @Override // p000.hx3
    /* JADX INFO: renamed from: n */
    public final Unit mo4350n(Object obj, nk2 nk2Var) throws IOException {
        ((FileOutputStream) nk2Var.f11210b).write(v74.m10597K0(f22.f4743d.m3517b(fy3.Companion.serializer(), (fy3) obj)));
        return Unit.INSTANCE;
    }
}
