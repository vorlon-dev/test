package p000;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.MultiInstanceInvalidationService;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sm1 extends Binder implements IInterface {
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
        }
        if (i == 1598968902) {
            parcel2.writeString("androidx.room.IMultiInstanceInvalidationService");
            return true;
        }
        int i3 = 0;
        rm1 rm1Var = null;
        if (i == 1) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof rm1)) {
                    rm1Var = new rm1();
                    rm1Var.f14890a = strongBinder;
                } else {
                    rm1Var = (rm1) iInterfaceQueryLocalInterface;
                }
            }
            String string = parcel.readString();
            gn2 gn2Var = (gn2) this;
            rm1Var.getClass();
            if (string != null) {
                RemoteCallbackList<rm1> callbackList$room_runtime_release = gn2Var.f6038a.getCallbackList$room_runtime_release();
                MultiInstanceInvalidationService multiInstanceInvalidationService = gn2Var.f6038a;
                synchronized (callbackList$room_runtime_release) {
                    try {
                        multiInstanceInvalidationService.setMaxClientId$room_runtime_release(multiInstanceInvalidationService.getMaxClientId$room_runtime_release() + 1);
                        int maxClientId$room_runtime_release = multiInstanceInvalidationService.getMaxClientId$room_runtime_release();
                        if (multiInstanceInvalidationService.getCallbackList$room_runtime_release().register(rm1Var, Integer.valueOf(maxClientId$room_runtime_release))) {
                            multiInstanceInvalidationService.getClientNames$room_runtime_release().put(Integer.valueOf(maxClientId$room_runtime_release), string);
                            i3 = maxClientId$room_runtime_release;
                        } else {
                            multiInstanceInvalidationService.setMaxClientId$room_runtime_release(multiInstanceInvalidationService.getMaxClientId$room_runtime_release() - 1);
                            multiInstanceInvalidationService.getMaxClientId$room_runtime_release();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            parcel2.writeNoException();
            parcel2.writeInt(i3);
            return true;
        }
        if (i == 2) {
            IBinder strongBinder2 = parcel.readStrongBinder();
            if (strongBinder2 != null) {
                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
                if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof rm1)) {
                    rm1Var = new rm1();
                    rm1Var.f14890a = strongBinder2;
                } else {
                    rm1Var = (rm1) iInterfaceQueryLocalInterface2;
                }
            }
            int i4 = parcel.readInt();
            gn2 gn2Var2 = (gn2) this;
            rm1Var.getClass();
            RemoteCallbackList<rm1> callbackList$room_runtime_release2 = gn2Var2.f6038a.getCallbackList$room_runtime_release();
            MultiInstanceInvalidationService multiInstanceInvalidationService2 = gn2Var2.f6038a;
            synchronized (callbackList$room_runtime_release2) {
                multiInstanceInvalidationService2.getCallbackList$room_runtime_release().unregister(rm1Var);
                multiInstanceInvalidationService2.getClientNames$room_runtime_release().remove(Integer.valueOf(i4));
            }
            parcel2.writeNoException();
            return true;
        }
        if (i != 3) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        int i5 = parcel.readInt();
        String[] strArrCreateStringArray = parcel.createStringArray();
        gn2 gn2Var3 = (gn2) this;
        strArrCreateStringArray.getClass();
        RemoteCallbackList<rm1> callbackList$room_runtime_release3 = gn2Var3.f6038a.getCallbackList$room_runtime_release();
        MultiInstanceInvalidationService multiInstanceInvalidationService3 = gn2Var3.f6038a;
        synchronized (callbackList$room_runtime_release3) {
            String str = multiInstanceInvalidationService3.getClientNames$room_runtime_release().get(Integer.valueOf(i5));
            if (str == null) {
                Log.w("ROOM", "Remote invalidation client ID not registered");
            } else {
                int iBeginBroadcast = multiInstanceInvalidationService3.getCallbackList$room_runtime_release().beginBroadcast();
                while (i3 < iBeginBroadcast) {
                    try {
                        Object broadcastCookie = multiInstanceInvalidationService3.getCallbackList$room_runtime_release().getBroadcastCookie(i3);
                        broadcastCookie.getClass();
                        Integer num = (Integer) broadcastCookie;
                        int iIntValue = num.intValue();
                        String str2 = multiInstanceInvalidationService3.getClientNames$room_runtime_release().get(num);
                        if (i5 != iIntValue && str.equals(str2)) {
                            try {
                                ((rm1) multiInstanceInvalidationService3.getCallbackList$room_runtime_release().getBroadcastItem(i3)).m9605b(strArrCreateStringArray);
                            } catch (RemoteException e) {
                                Log.w("ROOM", "Error invoking a remote callback", e);
                            }
                        }
                        i3++;
                    } catch (Throwable th2) {
                        multiInstanceInvalidationService3.getCallbackList$room_runtime_release().finishBroadcast();
                        throw th2;
                    }
                }
                multiInstanceInvalidationService3.getCallbackList$room_runtime_release().finishBroadcast();
                Unit unit = Unit.INSTANCE;
            }
        }
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
