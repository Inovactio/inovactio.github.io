package com.example.mymod;

import com.inovactio.akumalib.util.AkumaRoom;
import net.minecraft.server.level.ServerPlayer;

public class CellExample {

    static boolean open(ServerPlayer prisoner) {
        // --8<-- [start:main]
        // a cell of his size has about 200 places: with 600, he is out
        return AkumaRoom.getsOut(prisoner.level(), prisoner.blockPosition(), 600);
        // --8<-- [end:main]
    }
}
