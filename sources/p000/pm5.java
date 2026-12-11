package p000;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.flac.FlacConstants;
import com.google.firebase.firestore.index.FirestoreIndexValueWriter;
import com.google.protobuf.DescriptorProtos;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pm5 extends wk5 implements qm5 {
    public static qm5 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return iInterfaceQueryLocalInterface instanceof qm5 ? (qm5) iInterfaceQueryLocalInterface : new nm5(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService", 4);
    }

    @Override // p000.wk5
    /* JADX INFO: renamed from: b */
    public final boolean mo3494b(int i, Parcel parcel, Parcel parcel2) {
        boolean z = false;
        tm5 sm5Var = null;
        wm5 vm5Var = null;
        tm5 sm5Var2 = null;
        tm5 sm5Var3 = null;
        tm5 sm5Var4 = null;
        tm5 sm5Var5 = null;
        an5 ym5Var = null;
        an5 ym5Var2 = null;
        an5 ym5Var3 = null;
        tm5 sm5Var6 = null;
        tm5 sm5Var7 = null;
        tm5 sm5Var8 = null;
        tm5 sm5Var9 = null;
        tm5 sm5Var10 = null;
        tm5 sm5Var11 = null;
        pn5 cn5Var = null;
        tm5 sm5Var12 = null;
        tm5 sm5Var13 = null;
        tm5 sm5Var14 = null;
        tm5 sm5Var15 = null;
        tm5 sm5Var16 = null;
        switch (i) {
            case 1:
                yn1 yn1VarM7942T = o13.m7942T(parcel.readStrongBinder());
                qn5 qn5Var = (qn5) zk5.m12011a(parcel, qn5.CREATOR);
                long j = parcel.readLong();
                zk5.m12014d(parcel);
                initialize(yn1VarM7942T, qn5Var, j);
                break;
            case 2:
                String string = parcel.readString();
                String string2 = parcel.readString();
                Bundle bundle = (Bundle) zk5.m12011a(parcel, Bundle.CREATOR);
                boolean z2 = parcel.readInt() != 0;
                boolean z3 = parcel.readInt() != 0;
                long j2 = parcel.readLong();
                zk5.m12014d(parcel);
                logEvent(string, string2, bundle, z2, z3, j2);
                break;
            case 3:
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                Bundle bundle2 = (Bundle) zk5.m12011a(parcel, Bundle.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    sm5Var = iInterfaceQueryLocalInterface instanceof tm5 ? (tm5) iInterfaceQueryLocalInterface : new sm5(strongBinder);
                }
                tm5 tm5Var = sm5Var;
                long j3 = parcel.readLong();
                zk5.m12014d(parcel);
                logEventAndBundle(string3, string4, bundle2, tm5Var, j3);
                break;
            case 4:
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                yn1 yn1VarM7942T2 = o13.m7942T(parcel.readStrongBinder());
                ClassLoader classLoader = zk5.f20603a;
                boolean z4 = parcel.readInt() != 0;
                long j4 = parcel.readLong();
                zk5.m12014d(parcel);
                setUserProperty(string5, string6, yn1VarM7942T2, z4, j4);
                break;
            case 5:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                ClassLoader classLoader2 = zk5.f20603a;
                boolean z5 = parcel.readInt() != 0;
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    sm5Var16 = iInterfaceQueryLocalInterface2 instanceof tm5 ? (tm5) iInterfaceQueryLocalInterface2 : new sm5(strongBinder2);
                }
                zk5.m12014d(parcel);
                getUserProperties(string7, string8, z5, sm5Var16);
                break;
            case 6:
                String string9 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    sm5Var15 = iInterfaceQueryLocalInterface3 instanceof tm5 ? (tm5) iInterfaceQueryLocalInterface3 : new sm5(strongBinder3);
                }
                zk5.m12014d(parcel);
                getMaxUserProperties(string9, sm5Var15);
                break;
            case 7:
                String string10 = parcel.readString();
                long j5 = parcel.readLong();
                zk5.m12014d(parcel);
                setUserId(string10, j5);
                break;
            case 8:
                Bundle bundle3 = (Bundle) zk5.m12011a(parcel, Bundle.CREATOR);
                long j6 = parcel.readLong();
                zk5.m12014d(parcel);
                setConditionalUserProperty(bundle3, j6);
                break;
            case 9:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                Bundle bundle4 = (Bundle) zk5.m12011a(parcel, Bundle.CREATOR);
                zk5.m12014d(parcel);
                clearConditionalUserProperty(string11, string12, bundle4);
                break;
            case 10:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    sm5Var14 = iInterfaceQueryLocalInterface4 instanceof tm5 ? (tm5) iInterfaceQueryLocalInterface4 : new sm5(strongBinder4);
                }
                zk5.m12014d(parcel);
                getConditionalUserProperties(string13, string14, sm5Var14);
                break;
            case 11:
                ClassLoader classLoader3 = zk5.f20603a;
                boolean z6 = parcel.readInt() != 0;
                long j7 = parcel.readLong();
                zk5.m12014d(parcel);
                setMeasurementEnabled(z6, j7);
                break;
            case 12:
                long j8 = parcel.readLong();
                zk5.m12014d(parcel);
                resetAnalyticsData(j8);
                break;
            case 13:
                long j9 = parcel.readLong();
                zk5.m12014d(parcel);
                setMinimumSessionDuration(j9);
                break;
            case 14:
                long j10 = parcel.readLong();
                zk5.m12014d(parcel);
                setSessionTimeoutDuration(j10);
                break;
            case 15:
                yn1 yn1VarM7942T3 = o13.m7942T(parcel.readStrongBinder());
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                long j11 = parcel.readLong();
                zk5.m12014d(parcel);
                setCurrentScreen(yn1VarM7942T3, string15, string16, j11);
                break;
            case 16:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    sm5Var13 = iInterfaceQueryLocalInterface5 instanceof tm5 ? (tm5) iInterfaceQueryLocalInterface5 : new sm5(strongBinder5);
                }
                zk5.m12014d(parcel);
                getCurrentScreenName(sm5Var13);
                break;
            case 17:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    sm5Var12 = iInterfaceQueryLocalInterface6 instanceof tm5 ? (tm5) iInterfaceQueryLocalInterface6 : new sm5(strongBinder6);
                }
                zk5.m12014d(parcel);
                getCurrentScreenClass(sm5Var12);
                break;
            case 18:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    cn5Var = iInterfaceQueryLocalInterface7 instanceof pn5 ? (pn5) iInterfaceQueryLocalInterface7 : new cn5(strongBinder7, "com.google.android.gms.measurement.api.internal.IStringProvider", 4);
                }
                zk5.m12014d(parcel);
                setInstanceIdProvider(cn5Var);
                break;
            case 19:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    sm5Var11 = iInterfaceQueryLocalInterface8 instanceof tm5 ? (tm5) iInterfaceQueryLocalInterface8 : new sm5(strongBinder8);
                }
                zk5.m12014d(parcel);
                getCachedAppInstanceId(sm5Var11);
                break;
            case 20:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    sm5Var10 = iInterfaceQueryLocalInterface9 instanceof tm5 ? (tm5) iInterfaceQueryLocalInterface9 : new sm5(strongBinder9);
                }
                zk5.m12014d(parcel);
                getAppInstanceId(sm5Var10);
                break;
            case 21:
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    sm5Var9 = iInterfaceQueryLocalInterface10 instanceof tm5 ? (tm5) iInterfaceQueryLocalInterface10 : new sm5(strongBinder10);
                }
                zk5.m12014d(parcel);
                getGmpAppId(sm5Var9);
                break;
            case 22:
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 != null) {
                    IInterface iInterfaceQueryLocalInterface11 = strongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    sm5Var8 = iInterfaceQueryLocalInterface11 instanceof tm5 ? (tm5) iInterfaceQueryLocalInterface11 : new sm5(strongBinder11);
                }
                zk5.m12014d(parcel);
                generateEventId(sm5Var8);
                break;
            case 23:
                String string17 = parcel.readString();
                long j12 = parcel.readLong();
                zk5.m12014d(parcel);
                beginAdUnitExposure(string17, j12);
                break;
            case 24:
                String string18 = parcel.readString();
                long j13 = parcel.readLong();
                zk5.m12014d(parcel);
                endAdUnitExposure(string18, j13);
                break;
            case 25:
                yn1 yn1VarM7942T4 = o13.m7942T(parcel.readStrongBinder());
                long j14 = parcel.readLong();
                zk5.m12014d(parcel);
                onActivityStarted(yn1VarM7942T4, j14);
                break;
            case 26:
                yn1 yn1VarM7942T5 = o13.m7942T(parcel.readStrongBinder());
                long j15 = parcel.readLong();
                zk5.m12014d(parcel);
                onActivityStopped(yn1VarM7942T5, j15);
                break;
            case 27:
                yn1 yn1VarM7942T6 = o13.m7942T(parcel.readStrongBinder());
                Bundle bundle5 = (Bundle) zk5.m12011a(parcel, Bundle.CREATOR);
                long j16 = parcel.readLong();
                zk5.m12014d(parcel);
                onActivityCreated(yn1VarM7942T6, bundle5, j16);
                break;
            case 28:
                yn1 yn1VarM7942T7 = o13.m7942T(parcel.readStrongBinder());
                long j17 = parcel.readLong();
                zk5.m12014d(parcel);
                onActivityDestroyed(yn1VarM7942T7, j17);
                break;
            case 29:
                yn1 yn1VarM7942T8 = o13.m7942T(parcel.readStrongBinder());
                long j18 = parcel.readLong();
                zk5.m12014d(parcel);
                onActivityPaused(yn1VarM7942T8, j18);
                break;
            case 30:
                yn1 yn1VarM7942T9 = o13.m7942T(parcel.readStrongBinder());
                long j19 = parcel.readLong();
                zk5.m12014d(parcel);
                onActivityResumed(yn1VarM7942T9, j19);
                break;
            case 31:
                yn1 yn1VarM7942T10 = o13.m7942T(parcel.readStrongBinder());
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface12 = strongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    sm5Var7 = iInterfaceQueryLocalInterface12 instanceof tm5 ? (tm5) iInterfaceQueryLocalInterface12 : new sm5(strongBinder12);
                }
                long j20 = parcel.readLong();
                zk5.m12014d(parcel);
                onActivitySaveInstanceState(yn1VarM7942T10, sm5Var7, j20);
                break;
            case 32:
                Bundle bundle6 = (Bundle) zk5.m12011a(parcel, Bundle.CREATOR);
                IBinder strongBinder13 = parcel.readStrongBinder();
                if (strongBinder13 != null) {
                    IInterface iInterfaceQueryLocalInterface13 = strongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    sm5Var6 = iInterfaceQueryLocalInterface13 instanceof tm5 ? (tm5) iInterfaceQueryLocalInterface13 : new sm5(strongBinder13);
                }
                long j21 = parcel.readLong();
                zk5.m12014d(parcel);
                performAction(bundle6, sm5Var6, j21);
                break;
            case 33:
                int i2 = parcel.readInt();
                String string19 = parcel.readString();
                yn1 yn1VarM7942T11 = o13.m7942T(parcel.readStrongBinder());
                yn1 yn1VarM7942T12 = o13.m7942T(parcel.readStrongBinder());
                yn1 yn1VarM7942T13 = o13.m7942T(parcel.readStrongBinder());
                zk5.m12014d(parcel);
                logHealthData(i2, string19, yn1VarM7942T11, yn1VarM7942T12, yn1VarM7942T13);
                break;
            case 34:
                IBinder strongBinder14 = parcel.readStrongBinder();
                if (strongBinder14 != null) {
                    IInterface iInterfaceQueryLocalInterface14 = strongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    ym5Var3 = iInterfaceQueryLocalInterface14 instanceof an5 ? (an5) iInterfaceQueryLocalInterface14 : new ym5(strongBinder14);
                }
                zk5.m12014d(parcel);
                setEventInterceptor(ym5Var3);
                break;
            case 35:
                IBinder strongBinder15 = parcel.readStrongBinder();
                if (strongBinder15 != null) {
                    IInterface iInterfaceQueryLocalInterface15 = strongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    ym5Var2 = iInterfaceQueryLocalInterface15 instanceof an5 ? (an5) iInterfaceQueryLocalInterface15 : new ym5(strongBinder15);
                }
                zk5.m12014d(parcel);
                registerOnMeasurementEventListener(ym5Var2);
                break;
            case 36:
                IBinder strongBinder16 = parcel.readStrongBinder();
                if (strongBinder16 != null) {
                    IInterface iInterfaceQueryLocalInterface16 = strongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    ym5Var = iInterfaceQueryLocalInterface16 instanceof an5 ? (an5) iInterfaceQueryLocalInterface16 : new ym5(strongBinder16);
                }
                zk5.m12014d(parcel);
                unregisterOnMeasurementEventListener(ym5Var);
                break;
            case 37:
                HashMap hashMap = parcel.readHashMap(zk5.f20603a);
                zk5.m12014d(parcel);
                initForTests(hashMap);
                break;
            case FlacConstants.STREAM_INFO_BLOCK_SIZE /* 38 */:
                IBinder strongBinder17 = parcel.readStrongBinder();
                if (strongBinder17 != null) {
                    IInterface iInterfaceQueryLocalInterface17 = strongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    sm5Var5 = iInterfaceQueryLocalInterface17 instanceof tm5 ? (tm5) iInterfaceQueryLocalInterface17 : new sm5(strongBinder17);
                }
                int i3 = parcel.readInt();
                zk5.m12014d(parcel);
                getTestFlag(sm5Var5, i3);
                break;
            case 39:
                ClassLoader classLoader4 = zk5.f20603a;
                boolean z7 = parcel.readInt() != 0;
                zk5.m12014d(parcel);
                setDataCollectionEnabled(z7);
                break;
            case 40:
                IBinder strongBinder18 = parcel.readStrongBinder();
                if (strongBinder18 != null) {
                    IInterface iInterfaceQueryLocalInterface18 = strongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    sm5Var4 = iInterfaceQueryLocalInterface18 instanceof tm5 ? (tm5) iInterfaceQueryLocalInterface18 : new sm5(strongBinder18);
                }
                zk5.m12014d(parcel);
                isDataCollectionEnabled(sm5Var4);
                break;
            case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
            case 47:
            case 49:
            default:
                return false;
            case 42:
                Bundle bundle7 = (Bundle) zk5.m12011a(parcel, Bundle.CREATOR);
                zk5.m12014d(parcel);
                setDefaultEventParameters(bundle7);
                break;
            case 43:
                long j22 = parcel.readLong();
                zk5.m12014d(parcel);
                clearMeasurementEnabled(j22);
                break;
            case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                Bundle bundle8 = (Bundle) zk5.m12011a(parcel, Bundle.CREATOR);
                long j23 = parcel.readLong();
                zk5.m12014d(parcel);
                setConsent(bundle8, j23);
                break;
            case 45:
                Bundle bundle9 = (Bundle) zk5.m12011a(parcel, Bundle.CREATOR);
                long j24 = parcel.readLong();
                zk5.m12014d(parcel);
                setConsentThirdParty(bundle9, j24);
                break;
            case 46:
                IBinder strongBinder19 = parcel.readStrongBinder();
                if (strongBinder19 != null) {
                    IInterface iInterfaceQueryLocalInterface19 = strongBinder19.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    sm5Var3 = iInterfaceQueryLocalInterface19 instanceof tm5 ? (tm5) iInterfaceQueryLocalInterface19 : new sm5(strongBinder19);
                }
                zk5.m12014d(parcel);
                getSessionId(sm5Var3);
                break;
            case NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED /* 48 */:
                Intent intent = (Intent) zk5.m12011a(parcel, Intent.CREATOR);
                zk5.m12014d(parcel);
                setSgtmDebugInfo(intent);
                break;
            case 50:
                tn5 tn5Var = (tn5) zk5.m12011a(parcel, tn5.CREATOR);
                String string20 = parcel.readString();
                String string21 = parcel.readString();
                long j25 = parcel.readLong();
                zk5.m12014d(parcel);
                setCurrentScreenByScionActivityInfo(tn5Var, string20, string21, j25);
                break;
            case 51:
                tn5 tn5Var2 = (tn5) zk5.m12011a(parcel, tn5.CREATOR);
                long j26 = parcel.readLong();
                zk5.m12014d(parcel);
                onActivityStartedByScionActivityInfo(tn5Var2, j26);
                break;
            case 52:
                tn5 tn5Var3 = (tn5) zk5.m12011a(parcel, tn5.CREATOR);
                long j27 = parcel.readLong();
                zk5.m12014d(parcel);
                onActivityStoppedByScionActivityInfo(tn5Var3, j27);
                break;
            case FirestoreIndexValueWriter.INDEX_TYPE_VECTOR /* 53 */:
                tn5 tn5Var4 = (tn5) zk5.m12011a(parcel, tn5.CREATOR);
                Bundle bundle10 = (Bundle) zk5.m12011a(parcel, Bundle.CREATOR);
                long j28 = parcel.readLong();
                zk5.m12014d(parcel);
                onActivityCreatedByScionActivityInfo(tn5Var4, bundle10, j28);
                break;
            case 54:
                tn5 tn5Var5 = (tn5) zk5.m12011a(parcel, tn5.CREATOR);
                long j29 = parcel.readLong();
                zk5.m12014d(parcel);
                onActivityDestroyedByScionActivityInfo(tn5Var5, j29);
                break;
            case FirestoreIndexValueWriter.INDEX_TYPE_MAP /* 55 */:
                tn5 tn5Var6 = (tn5) zk5.m12011a(parcel, tn5.CREATOR);
                long j30 = parcel.readLong();
                zk5.m12014d(parcel);
                onActivityPausedByScionActivityInfo(tn5Var6, j30);
                break;
            case 56:
                tn5 tn5Var7 = (tn5) zk5.m12011a(parcel, tn5.CREATOR);
                long j31 = parcel.readLong();
                zk5.m12014d(parcel);
                onActivityResumedByScionActivityInfo(tn5Var7, j31);
                break;
            case 57:
                tn5 tn5Var8 = (tn5) zk5.m12011a(parcel, tn5.CREATOR);
                IBinder strongBinder20 = parcel.readStrongBinder();
                if (strongBinder20 != null) {
                    IInterface iInterfaceQueryLocalInterface20 = strongBinder20.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    sm5Var2 = iInterfaceQueryLocalInterface20 instanceof tm5 ? (tm5) iInterfaceQueryLocalInterface20 : new sm5(strongBinder20);
                }
                long j32 = parcel.readLong();
                zk5.m12014d(parcel);
                onActivitySaveInstanceStateByScionActivityInfo(tn5Var8, sm5Var2, j32);
                break;
            case 58:
                IBinder strongBinder21 = parcel.readStrongBinder();
                if (strongBinder21 != null) {
                    IInterface iInterfaceQueryLocalInterface21 = strongBinder21.queryLocalInterface("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
                    vm5Var = iInterfaceQueryLocalInterface21 instanceof wm5 ? (wm5) iInterfaceQueryLocalInterface21 : new vm5(strongBinder21, "com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback", 4);
                }
                zk5.m12014d(parcel);
                retrieveAndUploadBatches(vm5Var);
                break;
            case 59:
                String string22 = parcel.readString();
                String string23 = parcel.readString();
                Bundle bundle11 = (Bundle) zk5.m12011a(parcel, Bundle.CREATOR);
                if (parcel.readInt() != 0) {
                    z = true;
                }
                boolean z8 = parcel.readInt() != 0;
                long j33 = parcel.readLong();
                long j34 = parcel.readLong();
                zk5.m12014d(parcel);
                logEventWithElapsedTime(string22, string23, bundle11, z, z8, j33, j34);
                break;
            case FirestoreIndexValueWriter.INDEX_TYPE_REFERENCE_SEGMENT /* 60 */:
                yn1 yn1VarM7942T14 = o13.m7942T(parcel.readStrongBinder());
                qn5 qn5Var2 = (qn5) zk5.m12011a(parcel, qn5.CREATOR);
                long j35 = parcel.readLong();
                long j36 = parcel.readLong();
                zk5.m12014d(parcel);
                initializeWithElapsedTime(yn1VarM7942T14, qn5Var2, j35, j36);
                break;
            case 61:
                long j37 = parcel.readLong();
                long j38 = parcel.readLong();
                zk5.m12014d(parcel);
                resetAnalyticsDataWithElapsedTime(j37, j38);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
