package p008j$.nio.file;

import java.util.function.Consumer;
import p008j$.desugar.sun.nio.p009fs.AbstractC2148g;

/* JADX INFO: renamed from: j$.nio.file.q */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2213q implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f7781a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Consumer f7782b;

    public /* synthetic */ C2213q(Consumer consumer, int i) {
        this.f7781a = i;
        this.f7782b = consumer;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.f7781a;
        Consumer consumer = this.f7782b;
        switch (i) {
            case 0:
                consumer.accept(AbstractC2148g.m5833d(obj));
                break;
            default:
                consumer.accept(AbstractC2148g.m5833d(obj));
                break;
        }
    }
}
