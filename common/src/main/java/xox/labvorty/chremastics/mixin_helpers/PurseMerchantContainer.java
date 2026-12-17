package xox.labvorty.chremastics.mixin_helpers;

import xox.labvorty.chremastics.data.currency.PurseTradeHandler;

public interface PurseMerchantContainer {
    PurseTradeHandler.Payment chremastics$getPayment();
    void chremastics$refreshIfNeeded();
    void chremastics$setClientMode(int mode);
}
