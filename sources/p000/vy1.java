package p000;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vy1 {

    /* JADX INFO: renamed from: d */
    public static final AtomicLong f17958d = new AtomicLong();

    /* JADX INFO: renamed from: a */
    public final String f17959a;

    /* JADX INFO: renamed from: b */
    public final String f17960b;

    /* JADX INFO: renamed from: c */
    public final long f17961c;

    public vy1(long j, String str, String str2) {
        jd1.m6443o(!str.isEmpty(), "empty type");
        this.f17959a = str;
        this.f17960b = str2;
        this.f17961c = j;
    }

    /* JADX INFO: renamed from: a */
    public static vy1 m10788a(Class cls, String str) {
        String simpleName = cls.getSimpleName();
        if (simpleName.isEmpty()) {
            simpleName = cls.getName().substring(cls.getPackage().getName().length() + 1);
        }
        return new vy1(f17958d.incrementAndGet(), simpleName, str);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f17959a + "<" + this.f17961c + ">");
        String str = this.f17960b;
        if (str != null) {
            sb.append(": (");
            sb.append(str);
            sb.append(')');
        }
        return sb.toString();
    }
}
