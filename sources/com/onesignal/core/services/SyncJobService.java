package com.onesignal.core.services;

import android.app.job.JobParameters;
import android.app.job.JobService;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.b43;
import p000.f12;
import p000.fk1;
import p000.gs0;
import p000.hs0;
import p000.n54;
import p000.n91;
import p000.pa4;
import p000.vz1;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class SyncJobService extends JobService {
    private final AtomicReference<C1094a> activeRun = new AtomicReference<>();

    /* JADX INFO: renamed from: com.onesignal.core.services.SyncJobService$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1094a {

        /* JADX INFO: renamed from: a */
        public final JobParameters f3054a;

        /* JADX INFO: renamed from: b */
        public final int f3055b;

        /* JADX INFO: renamed from: c */
        public final AtomicReference f3056c;

        /* JADX INFO: renamed from: d */
        public final AtomicReference f3057d;

        public C1094a(JobParameters jobParameters) {
            jobParameters.getClass();
            this.f3054a = jobParameters;
            this.f3055b = jobParameters.getJobId();
            this.f3056c = new AtomicReference(EnumC1095b.RUNNING);
            this.f3057d = new AtomicReference();
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.onesignal.core.services.SyncJobService$b[], still in use, count: 1, list:
  (r0v1 com.onesignal.core.services.SyncJobService$b[]) from 0x0026: CONSTRUCTOR (r0v1 com.onesignal.core.services.SyncJobService$b[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:39) call: hs0.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: com.onesignal.core.services.SyncJobService$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class EnumC1095b {
        RUNNING,
        STOPPED,
        FINISHED;

        private static final /* synthetic */ gs0 $ENTRIES;

        static {
            $ENTRIES = new hs0(enumC1095bArr);
        }

        private EnumC1095b() {
            super(str, i);
        }

        public static EnumC1095b valueOf(String str) {
            return (EnumC1095b) Enum.valueOf(EnumC1095b.class, str);
        }

        public static EnumC1095b[] values() {
            return (EnumC1095b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: com.onesignal.core.services.SyncJobService$c */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1096c extends z80 {

        /* JADX INFO: renamed from: a */
        public SyncJobService f3058a;

        /* JADX INFO: renamed from: b */
        public C1094a f3059b;

        /* JADX INFO: renamed from: c */
        public fk1 f3060c;

        /* JADX INFO: renamed from: d */
        public int f3061d;

        /* JADX INFO: renamed from: e */
        public /* synthetic */ Object f3062e;

        /* JADX INFO: renamed from: v */
        public int f3064v;

        public C1096c(Continuation<? super C1096c> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.f3062e = obj;
            this.f3064v |= Integer.MIN_VALUE;
            return SyncJobService.this.executeRun(null, this);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.core.services.SyncJobService$d */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1097d extends pa4 implements n91 {

        /* JADX INFO: renamed from: a */
        public int f3065a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C1094a f3067c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1097d(C1094a c1094a, Continuation<? super C1097d> continuation) {
            super(1, continuation);
            this.f3067c = c1094a;
        }

        @Override // p000.AbstractC2620on
        public final Continuation create(Continuation continuation) {
            return SyncJobService.this.new C1097d(this.f3067c, continuation);
        }

        @Override // p000.n91
        public final Object invoke(Object obj) {
            return ((C1097d) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.f3065a;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                this.f3065a = 1;
                if (SyncJobService.this.executeRun(this.f3067c, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:112:0x018f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0199  */
    /* JADX WARN: Code duplicated, block: B:118:0x019e  */
    /* JADX WARN: Code duplicated, block: B:136:0x016f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:? A[LOOP:2: B:88:0x014e->B:138:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x01a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:? A[LOOP:4: B:106:0x0180->B:144:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:? A[LOOP:6: B:41:0x0096->B:150:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x008e A[Catch: all -> 0x00bb, Exception -> 0x00be, CancellationException -> 0x00c4, TRY_LEAVE, TryCatch #7 {CancellationException -> 0x00c4, Exception -> 0x00be, all -> 0x00bb, blocks: (B:66:0x00ee, B:37:0x0086, B:39:0x008e, B:63:0x00ca), top: B:127:0x0086 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00af  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ca A[Catch: all -> 0x00bb, Exception -> 0x00be, CancellationException -> 0x00c4, TRY_ENTER, TryCatch #7 {CancellationException -> 0x00c4, Exception -> 0x00be, all -> 0x00bb, blocks: (B:66:0x00ee, B:37:0x0086, B:39:0x008e, B:63:0x00ca), top: B:127:0x0086 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code duplicated, block: B:94:0x015d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0169  */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00eb, code lost:
    
        if (r3.m417c(r1) == r2) goto L65;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v28 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object executeRun(com.onesignal.core.services.SyncJobService.C1094a r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.services.SyncJobService.executeRun(com.onesignal.core.services.SyncJobService$a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        jobParameters.getClass();
        b43.f1297a.getClass();
        b43.m1329f(this);
        C1094a c1094a = new C1094a(jobParameters);
        C1094a andSet = this.activeRun.getAndSet(c1094a);
        if (andSet != null) {
            AtomicReference atomicReference = andSet.f3056c;
            EnumC1095b enumC1095b = EnumC1095b.RUNNING;
            EnumC1095b enumC1095b2 = EnumC1095b.STOPPED;
            while (!atomicReference.compareAndSet(enumC1095b, enumC1095b2) && atomicReference.get() == enumC1095b) {
            }
            f12 f12Var = (f12) andSet.f3057d.get();
            if (f12Var != null) {
                f12Var.cancel(null);
            }
        }
        b43 b43Var = b43.f1297a;
        C1097d c1097d = new C1097d(c1094a, null);
        b43Var.getClass();
        n54 n54VarM1326c = b43.m1326c(c1097d);
        c1094a.f3057d.set(n54VarM1326c);
        if (c1094a.f3056c.get() == EnumC1095b.STOPPED) {
            n54VarM1326c.cancel(null);
        }
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        boolean z;
        AtomicReference atomicReference;
        f12 f12Var;
        jobParameters.getClass();
        C1094a c1094a = this.activeRun.get();
        if (c1094a == null || c1094a.f3055b != jobParameters.getJobId()) {
            z = false;
            break;
        }
        AtomicReference atomicReference2 = c1094a.f3056c;
        EnumC1095b enumC1095b = EnumC1095b.RUNNING;
        EnumC1095b enumC1095b2 = EnumC1095b.STOPPED;
        while (true) {
            if (atomicReference2.compareAndSet(enumC1095b, enumC1095b2)) {
                z = true;
                break;
            }
            if (atomicReference2.get() != enumC1095b) {
                z = false;
                break;
            }
        }
        if (z) {
            AtomicReference<C1094a> atomicReference3 = this.activeRun;
            while (!atomicReference3.compareAndSet(c1094a, null) && atomicReference3.get() == c1094a) {
            }
            if (c1094a != null && (atomicReference = c1094a.f3057d) != null && (f12Var = (f12) atomicReference.get()) != null) {
                f12Var.cancel(null);
            }
        }
        return z;
    }
}
