package net.xiaoyu233.fml.reload.event;

import com.google.common.eventbus.EventBus;
import com.google.common.eventbus.SubscriberExceptionHandler;
import moddedmite.rustedironcore.internal.client.BootstrapClientEvents;
import moddedmite.rustedironcore.internal.event.BootstrapEventBus;
import net.fabricmc.api.EnvType;
import net.xiaoyu233.fml.FishLoader;

public class MITEEvents {
   public static final SubscriberExceptionHandler handler = RegistrationDispatcher::handleException;
   public static final EventBus MITE_EVENT_BUS;

   static {
      BootstrapEventBus bus = new BootstrapEventBus(handler);
      if (FishLoader.getEnvironmentType() == EnvType.CLIENT) {
         BootstrapClientEvents.configure(bus);
      }
      MITE_EVENT_BUS = bus;
   }
}
