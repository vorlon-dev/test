package p000;

import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class jg2 {

    /* JADX INFO: renamed from: g */
    public static final C3108zu f8432g = new C3108zu("io.grpc.internal.ManagedChannelServiceConfig.MethodInfo");

    /* JADX INFO: renamed from: a */
    public final Long f8433a;

    /* JADX INFO: renamed from: b */
    public final Boolean f8434b;

    /* JADX INFO: renamed from: c */
    public final Integer f8435c;

    /* JADX INFO: renamed from: d */
    public final Integer f8436d;

    /* JADX INFO: renamed from: e */
    public final lq3 f8437e;

    /* JADX INFO: renamed from: f */
    public final pg1 f8438f;

    public jg2(Map map, boolean z, int i, int i2) {
        long j;
        boolean z2;
        lq3 lq3Var;
        pg1 pg1Var;
        this.f8433a = dc0.m2989e0("timeout", map);
        this.f8434b = dc0.m2979U("waitForReady", map);
        Integer numM2985a0 = dc0.m2985a0("maxResponseMessageBytes", map);
        this.f8435c = numM2985a0;
        if (numM2985a0 != null) {
            jd1.m6437l(numM2985a0, "maxInboundMessageSize %s exceeds bounds", numM2985a0.intValue() >= 0);
        }
        Integer numM2985a1 = dc0.m2985a0("maxRequestMessageBytes", map);
        this.f8436d = numM2985a1;
        if (numM2985a1 != null) {
            jd1.m6437l(numM2985a1, "maxOutboundMessageSize %s exceeds bounds", numM2985a1.intValue() >= 0);
        }
        Map mapM2986b0 = z ? dc0.m2986b0("retryPolicy", map) : null;
        if (mapM2986b0 == null) {
            j = 0;
            lq3Var = null;
            z2 = true;
        } else {
            Integer numM2985a2 = dc0.m2985a0("maxAttempts", mapM2986b0);
            jd1.m6448t(numM2985a2, "maxAttempts cannot be empty");
            int iIntValue = numM2985a2.intValue();
            jd1.m6433j(iIntValue, "maxAttempts must be greater than 1: %s", iIntValue >= 2);
            int iMin = Math.min(iIntValue, i);
            Long lM2989e0 = dc0.m2989e0("initialBackoff", mapM2986b0);
            jd1.m6448t(lM2989e0, "initialBackoff cannot be empty");
            long jLongValue = lM2989e0.longValue();
            jd1.m6435k(jLongValue, "initialBackoffNanos must be greater than 0: %s", jLongValue > 0);
            Long lM2989e1 = dc0.m2989e0("maxBackoff", mapM2986b0);
            jd1.m6448t(lM2989e1, "maxBackoff cannot be empty");
            long jLongValue2 = lM2989e1.longValue();
            j = 0;
            z2 = true;
            jd1.m6435k(jLongValue2, "maxBackoff must be greater than 0: %s", jLongValue2 > 0);
            Double dM2984Z = dc0.m2984Z("backoffMultiplier", mapM2986b0);
            jd1.m6448t(dM2984Z, "backoffMultiplier cannot be empty");
            double dDoubleValue = dM2984Z.doubleValue();
            jd1.m6437l(dM2984Z, "backoffMultiplier must be greater than 0: %s", dDoubleValue > 0.0d);
            Long lM2989e2 = dc0.m2989e0("perAttemptRecvTimeout", mapM2986b0);
            jd1.m6437l(lM2989e2, "perAttemptRecvTimeout cannot be negative: %s", lM2989e2 == null || lM2989e2.longValue() >= 0);
            Set setM10186n = tx3.m10186n("retryableStatusCodes", mapM2986b0);
            oq4.m8579S("retryableStatusCodes", "%s is required in retry policy", setM10186n != null);
            oq4.m8579S("retryableStatusCodes", "%s must not contain OK", !setM10186n.contains(i64.OK));
            jd1.m6443o((lM2989e2 == null && setM10186n.isEmpty()) ? false : true, "retryableStatusCodes cannot be empty without perAttemptRecvTimeout");
            lq3Var = new lq3(iMin, jLongValue, jLongValue2, dDoubleValue, lM2989e2, setM10186n);
        }
        this.f8437e = lq3Var;
        Map mapM2986b1 = z ? dc0.m2986b0("hedgingPolicy", map) : null;
        if (mapM2986b1 == null) {
            pg1Var = null;
        } else {
            Integer numM2985a3 = dc0.m2985a0("maxAttempts", mapM2986b1);
            jd1.m6448t(numM2985a3, "maxAttempts cannot be empty");
            int iIntValue2 = numM2985a3.intValue();
            jd1.m6433j(iIntValue2, "maxAttempts must be greater than 1: %s", iIntValue2 >= 2 ? z2 : false);
            int iMin2 = Math.min(iIntValue2, i2);
            Long lM2989e3 = dc0.m2989e0("hedgingDelay", mapM2986b1);
            jd1.m6448t(lM2989e3, "hedgingDelay cannot be empty");
            long jLongValue3 = lM2989e3.longValue();
            jd1.m6435k(jLongValue3, "hedgingDelay must not be negative: %s", jLongValue3 >= j ? z2 : false);
            Set setM10186n2 = tx3.m10186n("nonFatalStatusCodes", mapM2986b1);
            if (setM10186n2 == null) {
                setM10186n2 = Collections.unmodifiableSet(EnumSet.noneOf(i64.class));
            } else {
                oq4.m8579S("nonFatalStatusCodes", "%s must not contain OK", !setM10186n2.contains(i64.OK));
            }
            pg1Var = new pg1(iMin2, jLongValue3, setM10186n2);
        }
        this.f8438f = pg1Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jg2)) {
            return false;
        }
        jg2 jg2Var = (jg2) obj;
        return tx3.m10184l(this.f8433a, jg2Var.f8433a) && tx3.m10184l(this.f8434b, jg2Var.f8434b) && tx3.m10184l(this.f8435c, jg2Var.f8435c) && tx3.m10184l(this.f8436d, jg2Var.f8436d) && tx3.m10184l(this.f8437e, jg2Var.f8437e) && tx3.m10184l(this.f8438f, jg2Var.f8438f);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8433a, this.f8434b, this.f8435c, this.f8436d, this.f8437e, this.f8438f});
    }

    public final String toString() {
        u11 u11VarM9565A = rl5.m9565A(this);
        u11VarM9565A.m10230b(this.f8433a, "timeoutNanos");
        u11VarM9565A.m10230b(this.f8434b, "waitForReady");
        u11VarM9565A.m10230b(this.f8435c, "maxInboundMessageSize");
        u11VarM9565A.m10230b(this.f8436d, "maxOutboundMessageSize");
        u11VarM9565A.m10230b(this.f8437e, "retryPolicy");
        u11VarM9565A.m10230b(this.f8438f, "hedgingPolicy");
        return u11VarM9565A.toString();
    }
}
