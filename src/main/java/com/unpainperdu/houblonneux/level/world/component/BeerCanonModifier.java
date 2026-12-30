package com.unpainperdu.houblonneux.level.world.component;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.StringRepresentable;

public record BeerCanonModifier(
        Part part,
        float projectileSpeedFactor,
        float gravityFactor,
        float capacityFactor,
        boolean canShake
)
{
    public static final Codec<BeerCanonModifier> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                            Part.CODEC.fieldOf("part").forGetter(BeerCanonModifier::part),
                            Codec.FLOAT.fieldOf("projectile_speed_factor").forGetter(BeerCanonModifier::projectileSpeedFactor),
                            Codec.FLOAT.fieldOf("gravity_factor").forGetter(BeerCanonModifier::gravityFactor),
                            Codec.FLOAT.fieldOf("capacity_factor").forGetter(BeerCanonModifier::capacityFactor),
                            Codec.BOOL.fieldOf("can_shake").forGetter(BeerCanonModifier::canShake)
                    )
                    .apply(i, BeerCanonModifier::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, BeerCanonModifier> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.fromCodec(Part.CODEC), BeerCanonModifier::part,
            ByteBufCodecs.FLOAT, BeerCanonModifier::projectileSpeedFactor,
            ByteBufCodecs.FLOAT, BeerCanonModifier::gravityFactor,
            ByteBufCodecs.FLOAT, BeerCanonModifier::capacityFactor,
            ByteBufCodecs.BOOL, BeerCanonModifier::canShake,
            BeerCanonModifier::new
    );

    public static Builder builder()
    {
        return new Builder();
    }

    public static class Builder
    {
        private Part part;
        private float projectileSpeedFactor = 1;
        private float gravityFactor = 1;
        private float capacityFactor = 1;
        private boolean canShake = false;

        public Builder setProjectileSpeedFactor(float factor)
        {
            this.projectileSpeedFactor = factor;
            return this;
        }

        public Builder setGravityFactor(float factor)
        {
            this.gravityFactor = factor;
            return this;
        }

        public Builder setCapacityFactor(float factor)
        {
            this.capacityFactor = factor;
            return this;
        }

        public Builder canShake()
        {
            this.canShake = true;
            return this;
        }

        public Builder part(Part part)
        {
            this.part = part;
            return this;
        }

        public BeerCanonModifier build()
        {
            if (this.part == null)
            {
                throw new IllegalStateException("Part cannot be null");
            }
            return new BeerCanonModifier(part, projectileSpeedFactor, gravityFactor, capacityFactor, canShake);
        }
    }

    public enum Part implements StringRepresentable
    {
        BARREL("barrel"),
        PRESSURIZER("pressurizer"),
        GRIP("grip"),
        INJECTOR("injector"),
        ;

        private final String name;

        public static final StringRepresentable.EnumCodec<Part> CODEC = StringRepresentable.fromEnum(Part::values);

        Part(String name)
        {
            this.name = name;
        }

        @Override
        public String getSerializedName()
        {
            return this.name;
        }
    }
}