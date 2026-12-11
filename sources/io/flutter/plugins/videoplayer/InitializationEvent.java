package io.flutter.plugins.videoplayer;

import java.util.List;
import p000.ba0;
import p000.i10;
import p000.n32;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class InitializationEvent extends PlatformVideoEvent {
    public static final Companion Companion = new Companion(null);
    private final long duration;
    private final long height;
    private final long rotationCorrection;
    private final long width;

    public InitializationEvent(long j, long j2, long j3, long j4) {
        super(null);
        this.duration = j;
        this.width = j2;
        this.height = j3;
        this.rotationCorrection = j4;
    }

    public static /* synthetic */ InitializationEvent copy$default(InitializationEvent initializationEvent, long j, long j2, long j3, long j4, int i, Object obj) {
        if ((i & 1) != 0) {
            j = initializationEvent.duration;
        }
        long j5 = j;
        if ((i & 2) != 0) {
            j2 = initializationEvent.width;
        }
        long j6 = j2;
        if ((i & 4) != 0) {
            j3 = initializationEvent.height;
        }
        return initializationEvent.copy(j5, j6, j3, (i & 8) != 0 ? initializationEvent.rotationCorrection : j4);
    }

    public final long component1() {
        return this.duration;
    }

    public final long component2() {
        return this.width;
    }

    public final long component3() {
        return this.height;
    }

    public final long component4() {
        return this.rotationCorrection;
    }

    public final InitializationEvent copy(long j, long j2, long j3, long j4) {
        return new InitializationEvent(j, j2, j3, j4);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(InitializationEvent.class)) {
            if (this == obj) {
                return true;
            }
            InitializationEvent initializationEvent = (InitializationEvent) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(Long.valueOf(this.duration), Long.valueOf(initializationEvent.duration)) && messagesPigeonUtils.deepEquals(Long.valueOf(this.width), Long.valueOf(initializationEvent.width)) && messagesPigeonUtils.deepEquals(Long.valueOf(this.height), Long.valueOf(initializationEvent.height)) && messagesPigeonUtils.deepEquals(Long.valueOf(this.rotationCorrection), Long.valueOf(initializationEvent.rotationCorrection))) {
                return true;
            }
        }
        return false;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final long getHeight() {
        return this.height;
    }

    public final long getRotationCorrection() {
        return this.rotationCorrection;
    }

    public final long getWidth() {
        return this.width;
    }

    public int hashCode() {
        int iHashCode = InitializationEvent.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((iHashCode + messagesPigeonUtils.deepHash(Long.valueOf(this.duration))) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.width))) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.height))) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.rotationCorrection));
    }

    public final List<Object> toList() {
        return i10.m4763p0(Long.valueOf(this.duration), Long.valueOf(this.width), Long.valueOf(this.height), Long.valueOf(this.rotationCorrection));
    }

    public String toString() {
        long j = this.duration;
        long j2 = this.width;
        long j3 = this.height;
        long j4 = this.rotationCorrection;
        StringBuilder sbM7640p = n32.m7640p(j, "InitializationEvent(duration=", ", width=");
        sbM7640p.append(j2);
        sbM7640p.append(", height=");
        sbM7640p.append(j3);
        sbM7640p.append(", rotationCorrection=");
        return n32.m7635k(sbM7640p, j4, ")");
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        public final InitializationEvent fromList(List<? extends Object> list) {
            long jLongValue = ((Long) ba0.m1368g(0, list)).longValue();
            Object obj = list.get(1);
            obj.getClass();
            long jLongValue2 = ((Long) obj).longValue();
            Object obj2 = list.get(2);
            obj2.getClass();
            long jLongValue3 = ((Long) obj2).longValue();
            Object obj3 = list.get(3);
            obj3.getClass();
            return new InitializationEvent(jLongValue, jLongValue2, jLongValue3, ((Long) obj3).longValue());
        }

        private Companion() {
        }
    }
}
