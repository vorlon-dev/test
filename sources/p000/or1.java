package p000;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class or1 extends mo4 {

    /* JADX INFO: renamed from: b */
    public final mo4 f12861b;

    /* JADX INFO: renamed from: c */
    public Object f12862c;

    /* JADX INFO: renamed from: d */
    public mo4 f12863d;

    public or1(kr1 kr1Var) {
        super(0);
        this.f12861b = kr1Var.f9414e.entrySet().iterator();
        this.f12862c = null;
        this.f12863d = p02.f13045e;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f12863d.hasNext() || this.f12861b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f12863d.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f12861b.next();
            this.f12862c = entry.getKey();
            this.f12863d = ((br1) entry.getValue()).iterator();
        }
        Object obj = this.f12862c;
        Objects.requireNonNull(obj);
        return new cr1(obj, this.f12863d.next());
    }
}
