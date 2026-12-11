package p000;

import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;

/* JADX INFO: renamed from: of */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2607of {

    /* JADX INFO: renamed from: c */
    public static final Logger f11782c = Logger.getLogger(C2607of.class.getName());

    /* JADX INFO: renamed from: a */
    public final String f11783a;

    /* JADX INFO: renamed from: b */
    public final AtomicLong f11784b;

    public C2607of(long j) {
        AtomicLong atomicLong = new AtomicLong();
        this.f11784b = atomicLong;
        jd1.m6443o(j > 0, "value must be positive");
        this.f11783a = "keepalive time nanos";
        atomicLong.set(j);
    }
}
