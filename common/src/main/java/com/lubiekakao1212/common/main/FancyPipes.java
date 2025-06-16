package com.lubiekakao1212.common.main;

import com.lubiekakao1212.common.main.platform.IPlatformDataProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class FancyPipes {
    public static final String MOD_ID = "fancy-pipes";
    public static final String MOD_ID_FORGE = "fancypipes";
    public static final Logger LOGGER = LoggerFactory.getLogger("fancy-pipes");

    private static IPlatformDataProvider dataProvider;

    public static void init() {

    }

    public static IPlatformDataProvider getDataProvider() {
        return dataProvider;
    }

    public static void registerDataProvider(IPlatformDataProvider provider) {
        if(dataProvider != null) {
            throw new RuntimeException("Data Provider can only be registered once");
        }
        dataProvider = provider;
    }

}
