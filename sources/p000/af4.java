package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class af4 extends CancellationException implements x90 {

    /* JADX INFO: renamed from: a */
    public final transient f12 f266a;

    public af4(String str, f12 f12Var) {
        super(str);
        this.f266a = f12Var;
    }

    @Override // p000.x90
    public final Throwable createCopy() {
        String message = getMessage();
        if (message == null) {
            message = "";
        }
        af4 af4Var = new af4(message, this.f266a);
        af4Var.initCause(this);
        return af4Var;
    }
}
