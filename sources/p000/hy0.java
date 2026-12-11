package p000;

import io.ktor.util.cio.FileChannelsKt;
import java.io.File;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class hy0 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6859a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ File f6860b;

    public /* synthetic */ hy0(File file, int i) {
        this.f6859a = i;
        this.f6860b = file;
    }

    @Override // p000.l91
    public final Object invoke() {
        int i = this.f6859a;
        File file = this.f6860b;
        switch (i) {
            case 0:
                return FileChannelsKt.readChannel$lambda$0(file);
            default:
                synchronized (ez0.f4689e) {
                    ez0.f4688d.remove(file.getAbsolutePath());
                }
                return Unit.INSTANCE;
        }
    }
}
