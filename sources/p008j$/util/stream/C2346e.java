package p008j$.util.stream;

import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;

/* JADX INFO: renamed from: j$.util.stream.e */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2346e implements Collector {

    /* JADX INFO: renamed from: a */
    public final C2342a f8077a;

    /* JADX INFO: renamed from: b */
    public final C2343b f8078b;

    /* JADX INFO: renamed from: c */
    public final C2344c f8079c;

    /* JADX INFO: renamed from: d */
    public final C2345d f8080d;

    /* JADX INFO: renamed from: e */
    public final Set f8081e;

    public C2346e(C2342a c2342a, C2343b c2343b, C2344c c2344c, C2345d c2345d, Set set) {
        this.f8077a = c2342a;
        this.f8078b = c2343b;
        this.f8079c = c2344c;
        this.f8080d = c2345d;
        this.f8081e = set;
    }

    @Override // java.util.stream.Collector
    public final BiConsumer accumulator() {
        return this.f8078b;
    }

    @Override // java.util.stream.Collector
    public final Set characteristics() {
        return this.f8081e;
    }

    @Override // java.util.stream.Collector
    public final BinaryOperator combiner() {
        return this.f8079c;
    }

    @Override // java.util.stream.Collector
    public final Function finisher() {
        return this.f8080d;
    }

    @Override // java.util.stream.Collector
    public final Supplier supplier() {
        return this.f8077a;
    }
}
