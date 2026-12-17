package com.yh.yyydream.client;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ClientBossBarData {

    public static final Map<UUID, Integer> map = new HashMap<>();

    public static void setType(UUID id, int type) {
        map.put(id, type);
    }

    public static void remove(UUID id) {
        map.remove(id);
    }
}