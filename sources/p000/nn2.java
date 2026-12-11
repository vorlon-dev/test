package p000;

import java.io.FileInputStream;
import java.nio.channels.FileLock;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class nn2 extends z80 {

    /* JADX INFO: renamed from: a */
    public fr2 f11275a;

    /* JADX INFO: renamed from: b */
    public FileInputStream f11276b;

    /* JADX INFO: renamed from: c */
    public FileLock f11277c;

    /* JADX INFO: renamed from: d */
    public boolean f11278d;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f11279e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ on2 f11280f;

    /* JADX INFO: renamed from: v */
    public int f11281v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nn2(on2 on2Var, z80 z80Var) {
        super(z80Var);
        this.f11280f = on2Var;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f11279e = obj;
        this.f11281v |= Integer.MIN_VALUE;
        return this.f11280f.mo6642c(null, this);
    }
}
