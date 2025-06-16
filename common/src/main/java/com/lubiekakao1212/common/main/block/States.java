package com.lubiekakao1212.common.main.block;

import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Property;
import net.minecraft.util.math.Direction;
import org.jetbrains.annotations.NotNull;

public class States {

    public static Property<Boolean> NORTH = BooleanProperty.of("north");
    public static Property<Boolean> SOUTH = BooleanProperty.of("south");
    public static Property<Boolean> EAST = BooleanProperty.of("east");
    public static Property<Boolean> WEST = BooleanProperty.of("west");
    public static Property<Boolean> UP = BooleanProperty.of("up");
    public static Property<Boolean> DOWN = BooleanProperty.of("down");

    public static Property<Boolean> fromDirection(@NotNull Direction dir) {
        return switch (dir) {
            case NORTH -> NORTH;
            case SOUTH -> SOUTH;
            case EAST -> EAST;
            case WEST -> WEST;
            case UP -> UP;
            case DOWN -> DOWN;
        };
    }

}
