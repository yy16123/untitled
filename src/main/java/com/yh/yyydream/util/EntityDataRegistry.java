package com.yh.yyydream.util;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.world.phys.Vec3;
import java.util.Optional;

public class EntityDataRegistry {
    public static final EntityDataSerializer<Optional<Vec3>> OPTIONAL_VEC3 = new EntityDataSerializer<>() {
        @Override
        public void write(FriendlyByteBuf buf, Optional<Vec3> value) {
            buf.writeBoolean(value.isPresent());
            value.ifPresent(vec -> {
                buf.writeDouble(vec.x);
                buf.writeDouble(vec.y);
                buf.writeDouble(vec.z);
            });
        }

        @Override
        public Optional<Vec3> read(FriendlyByteBuf buf) {
            if (!buf.readBoolean()) {
                return Optional.empty();
            }
            double x = buf.readDouble();
            double y = buf.readDouble();
            double z = buf.readDouble();
            return Optional.of(new Vec3(x, y, z));
        }

        @Override
        public Optional<Vec3> copy(Optional<Vec3> value) {
            return value.map(v -> new Vec3(v.x, v.y, v.z));
        }
    };
}