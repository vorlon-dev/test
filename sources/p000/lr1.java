package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class lr1 {

    /* JADX INFO: renamed from: a */
    public final Object f10147a;

    /* JADX INFO: renamed from: b */
    public final Object f10148b;

    /* JADX INFO: renamed from: c */
    public final Object f10149c;

    public lr1(Object obj, Object obj2, Object obj3) {
        this.f10147a = obj;
        this.f10148b = obj2;
        this.f10149c = obj3;
    }

    /* JADX INFO: renamed from: a */
    public final IllegalArgumentException m7294a() {
        StringBuilder sb = new StringBuilder("Multiple entries with same key: ");
        Object obj = this.f10147a;
        sb.append(obj);
        sb.append("=");
        sb.append(this.f10148b);
        sb.append(" and ");
        sb.append(obj);
        sb.append("=");
        sb.append(this.f10149c);
        return new IllegalArgumentException(sb.toString());
    }
}
