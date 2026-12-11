package p000;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class py1 {

    /* JADX INFO: renamed from: d */
    public static final Logger f13755d = Logger.getLogger(py1.class.getName());

    /* JADX INFO: renamed from: e */
    public static final py1 f13756e = new py1();

    /* JADX INFO: renamed from: a */
    public final ConcurrentSkipListMap f13757a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f13758b;

    /* JADX INFO: renamed from: c */
    public final ConcurrentHashMap f13759c;

    public py1() {
        new ConcurrentSkipListMap();
        this.f13757a = new ConcurrentSkipListMap();
        this.f13758b = new ConcurrentHashMap();
        this.f13759c = new ConcurrentHashMap();
        new ConcurrentHashMap();
    }
}
