package com.yh.yyydream.message;

import static com.yh.yyydream.Yyydream.CHANNEL;

public class ItemAbilityHandler {
    public static void register() {
        CHANNEL.registerMessage(1, TheSanctionChargeMessage.class,
                TheSanctionChargeMessage::write,
                TheSanctionChargeMessage::read,
                TheSanctionChargeMessage.Handler::onMessage);
    }
}