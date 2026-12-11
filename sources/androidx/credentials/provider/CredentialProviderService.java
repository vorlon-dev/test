package androidx.credentials.provider;

import android.os.CancellationSignal;
import android.p001os.OutcomeReceiver;
import android.service.credentials.BeginCreateCredentialRequest;
import android.service.credentials.BeginGetCredentialRequest;
import android.service.credentials.ClearCredentialStateRequest;
import p000.AbstractC1325dp;
import p000.AbstractC2543mz;
import p000.AbstractC2710qo;
import p000.AbstractC2801so;
import p000.C0488bp;
import p000.C1281cp;
import p000.C2501lz;
import p000.C2753ro;
import p000.u81;
import p000.vd0;
import p000.vh3;
import p000.wd0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class CredentialProviderService extends android.service.credentials.CredentialProviderService {
    private boolean isTestMode;
    private vh3 lastClearRequest;
    private AbstractC2710qo lastCreateRequest;
    private C0488bp lastGetRequest;

    public final vh3 getLastClearRequest() {
        return this.lastClearRequest;
    }

    public final AbstractC2710qo getLastCreateRequest() {
        return this.lastCreateRequest;
    }

    public final C0488bp getLastGetRequest() {
        return this.lastGetRequest;
    }

    public final boolean isTestMode() {
        return this.isTestMode;
    }

    public final void onBeginCreateCredential(BeginCreateCredentialRequest beginCreateCredentialRequest, CancellationSignal cancellationSignal, OutcomeReceiver outcomeReceiver) {
        beginCreateCredentialRequest.getClass();
        cancellationSignal.getClass();
        outcomeReceiver.getClass();
        vd0 vd0Var = new vd0(0);
        AbstractC2801so.Companion.getClass();
        AbstractC2710qo abstractC2710qoM9616a = C2753ro.m9616a(beginCreateCredentialRequest);
        if (this.isTestMode) {
            this.lastCreateRequest = abstractC2710qoM9616a;
        }
        onBeginCreateCredentialRequest(abstractC2710qoM9616a, cancellationSignal, vd0Var);
    }

    public abstract void onBeginCreateCredentialRequest(AbstractC2710qo abstractC2710qo, CancellationSignal cancellationSignal, OutcomeReceiver outcomeReceiver);

    public final void onBeginGetCredential(BeginGetCredentialRequest beginGetCredentialRequest, CancellationSignal cancellationSignal, OutcomeReceiver outcomeReceiver) throws u81 {
        beginGetCredentialRequest.getClass();
        cancellationSignal.getClass();
        outcomeReceiver.getClass();
        AbstractC1325dp.Companion.getClass();
        C0488bp c0488bpM2758a = C1281cp.m2758a(beginGetCredentialRequest);
        vd0 vd0Var = new vd0(1);
        if (this.isTestMode) {
            this.lastGetRequest = c0488bpM2758a;
        }
        onBeginGetCredentialRequest(c0488bpM2758a, cancellationSignal, vd0Var);
    }

    public abstract void onBeginGetCredentialRequest(C0488bp c0488bp, CancellationSignal cancellationSignal, OutcomeReceiver outcomeReceiver);

    public final void onClearCredentialState(ClearCredentialStateRequest clearCredentialStateRequest, CancellationSignal cancellationSignal, OutcomeReceiver outcomeReceiver) {
        clearCredentialStateRequest.getClass();
        cancellationSignal.getClass();
        outcomeReceiver.getClass();
        wd0 wd0Var = new wd0(outcomeReceiver);
        AbstractC2543mz.Companion.getClass();
        vh3 vh3VarM7353a = C2501lz.m7353a(clearCredentialStateRequest);
        if (this.isTestMode) {
            this.lastClearRequest = vh3VarM7353a;
        }
        onClearCredentialStateRequest(vh3VarM7353a, cancellationSignal, wd0Var);
    }

    public abstract void onClearCredentialStateRequest(vh3 vh3Var, CancellationSignal cancellationSignal, OutcomeReceiver outcomeReceiver);

    public final void setLastClearRequest(vh3 vh3Var) {
        this.lastClearRequest = vh3Var;
    }

    public final void setLastCreateRequest(AbstractC2710qo abstractC2710qo) {
        this.lastCreateRequest = abstractC2710qo;
    }

    public final void setLastGetRequest(C0488bp c0488bp) {
        this.lastGetRequest = c0488bp;
    }

    public final void setTestMode(boolean z) {
        this.isTestMode = z;
    }
}
