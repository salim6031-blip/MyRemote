package com.sssh.myremotes.ir;

import android.content.Context;

public abstract class ConsumerIrManager {

    public boolean hasIrEmitter() {
        return false;
    }

    public void transmit(int carrierFrequency, int[] pattern) {
    }

    public void transmit(IrCommand command) {
        transmit(command.frequency, command.pattern);
    }

    public android.hardware.ConsumerIrManager.CarrierFrequencyRange[] getCarrierFrequencies() {
        return null;
    }

    public static ConsumerIrManager getSupportConsumerIrManager(Context context) {
        return new ConsumerIrManagerCompat(context);

    }

}


