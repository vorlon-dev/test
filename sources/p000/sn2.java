package p000;

import android.os.FileObserver;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sn2 extends FileObserver {
    public static final rn2 Companion = new rn2();

    /* JADX INFO: renamed from: b */
    public static final Object f15596b = new Object();

    /* JADX INFO: renamed from: c */
    public static final LinkedHashMap f15597c = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final CopyOnWriteArrayList f15598a;

    public sn2(String str) {
        super(str, 128);
        this.f15598a = new CopyOnWriteArrayList();
    }

    @Override // android.os.FileObserver
    public final void onEvent(int i, String str) {
        Iterator it = this.f15598a.iterator();
        while (it.hasNext()) {
            ((n91) it.next()).invoke(str);
        }
    }
}
